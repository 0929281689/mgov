package com.tist.web.admin;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.validation.Valid;

import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.AppStatus;
import com.tist.domain.Movie;
import com.tist.service.MovieService;

/**
 * 影音故事
 * 
 * @author Andy
 */
@Controller("adminMovieController")
@RequestMapping("/admin/movie")
public class MovieController {
    private static final String VIEW_INDEX = "/admin/movie/movie-index";
    private static final String VIEW_EDIT = "/admin/movie/movie-update";
    private static final String VIEW_ADD = "/admin/movie/movie-add";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource(name = "movieService")
    MovieService movieService;

    private Map<String, String> disables = null;

    @ModelAttribute("disables")
    public Map<String, String> getDisables() {
        if (null == disables) {
            disables = new LinkedHashMap<String, String>();
            disables.put("true", "是");
        }
        return disables;
    }

    @RequestMapping(value = { UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model) {
        if (null == queryContext) {
            queryContext = new QueryContext();
        }
        // 預設排序
        if (StringUtils.isEmpty(queryContext.getSorts().get("sort"))) {
            Map<String, String> conditions = new HashMap<>();
            conditions.put("sort", "asc");
            queryContext.setSorts(conditions);
        }

        Page<Movie> page = movieService.queryAll(queryContext);
        model.addAttribute("page", page);

        return VIEW_INDEX;
    }

    @RequestMapping(value = UrlPattern.EDIT, method = RequestMethod.GET)
    public String edit(Movie movie, Model model) {
        model.addAttribute("movie", movieService.findOne(movie.getId()));
        return VIEW_EDIT;
    }

    @RequestMapping(value = UrlPattern.UPDATE, method = RequestMethod.POST)
    public String doUpdate(@Valid Movie movie, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("movie", movie);
            return VIEW_EDIT;
        }
        movie.setStatus(AppStatus.待審中);
        movieService.save(movie);
        return REDIRECT_INDEX;
    }

    @RequestMapping(value = UrlPattern.ADD, method = RequestMethod.GET)
    public String add(Movie movie, Model model) {
        model.addAttribute("movie", movie);
        return VIEW_ADD;
    }

    @RequestMapping(value = UrlPattern.SAVE, method = RequestMethod.POST)
    public String doAdd(@Valid Movie movie, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("movie", movie);
            return VIEW_ADD;
        }
        movie.setStatus(AppStatus.待審中);
        movieService.save(movie);
        return REDIRECT_INDEX;
    }

    /**
     * 刪除
     * 
     * @param id
     *            主檔識別碼
     * @return
     */
    @RequestMapping(value = UrlPattern.DELETE, method = RequestMethod.GET)
    @ResponseBody
    public boolean delete(@PathVariable("id") String id) {
        Movie target = movieService.delete(id);
        return target != null;
    }

}
