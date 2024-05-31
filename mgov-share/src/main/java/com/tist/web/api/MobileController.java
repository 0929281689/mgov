package com.tist.web.api;

import java.io.File;
import java.util.Objects;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.core.io.FileSystemResource;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.bean.api.AppResult;
import com.tist.bean.gcm.Content;
import com.tist.config.TistAdminConfig;
import com.tist.constant.Code;
import com.tist.domain.MobileApp;
import com.tist.domain.MobileDevice;
import com.tist.domain.PublicServant;
import com.tist.service.FcmService;
import com.tist.service.MobileAppService;
import com.tist.service.MobileDeviceService;

/**
 * 行動裝置相關
 * 
 * @author Franky
 */
@RestController("com.tist.web.api.MobileController")
@RequestMapping("/api/mobile")
public class MobileController {

    @Resource
    private MobileAppService mobileAppService;

    @Resource
    private MobileDeviceService mobileDeviceService;

    @Resource
    private TistAdminConfig config;

    @Resource
    private FcmService fcmService;

    /**
     * 取得最新版本號
     * 
     * @param packageName
     *            APP的package name
     * @return
     */
    @GetMapping("{packageName:[\\w\\.\\w]+}}/version/last")
    public String getLastVersionByPackageName(
        @PathVariable("packageName") String packageName) {
        return mobileAppService.findLastVersionByPackageName(packageName);
    }

    /**
     * 下載最新的APK檔
     * 
     * @param packageName
     *            APP的package name
     * @return
     */
    @GetMapping("download-current-apk/{packageName:[\\w\\.\\w]+}")
    public FileSystemResource downloadCurrentApk(
        @PathVariable("packageName") String packageName,
        HttpServletResponse response) {
        MobileApp app = mobileAppService.findLastByPackageName(packageName);
        Objects.requireNonNull(app);
        File appFile = new File(config.getUpload(), app.getAppFile().getPath());
        FileSystemResource fsr = new FileSystemResource(appFile);
        response.setContentType("application/octet-stream");
        response.setHeader(
            "Content-Disposition",
            "attachment; filename=\"" + app.getPackageName() + ".apk\"");
        return fsr;
    }

    /**
     * 更新裝置資訊
     * 
     * @param device
     * @return
     */
    @PostMapping("device-info/update")
    public AppResult updateDeviceInfo(
        @Valid @ModelAttribute("device") MobileDevice device,
        BindingResult bindingResult) {
        AppResult result = new AppResult();
        if (bindingResult.hasErrors()) {
            result.setCode(Code.BEAN_VALIDATION_FAIL);
            String message = bindingResult
                .getAllErrors()
                .stream()
                .map(ObjectError::getDefaultMessage)
                .collect(Collectors.joining(","));
            result.setMessage(message);
        } else {
            MobileDevice target = mobileDeviceService.save(device);
            if (target != null) {
                result.setCode(Code.OK);
                result.setMessage("成功");
                result.setAppNo(target.getId());

                Content content = new Content();
                content.getRegistrationIds().add(target.getRegId());
                content.getData().put("title", "今日通行碼");
                if (target.getOwner() instanceof PublicServant) {
                    PublicServant owner = (PublicServant) target.getOwner();
                    content.getData().put("message", owner.getOtp());
                } else {
                    content.getData().put("message", "");
                }
                fcmService.send(content);
            } else {
                result.setCode(Code.SAVE_FAIL);
                result.setMessage("儲存失敗");
            }
        }

        return result;
    }

}
