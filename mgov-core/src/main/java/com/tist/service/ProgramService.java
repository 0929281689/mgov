package com.tist.service;

import java.util.List;

import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import com.tist.bean.SimpleRequestMap;
import com.tist.bean.menu.Menu;
import com.tist.bean.tree.Node;
import com.tist.domain.Program;
import com.tist.domain.Role;
import com.tist.domain.User;

/**
 * 選單處理
 * 
 * @author Franky
 *
 */
public interface ProgramService extends CrudService<Program, String> {

    /**
     * 找到最上層的選單
     * 
     * @return
     */
    List<Program> findByParentIsNullOrderBySortAsc();

    /**
     * 更名
     * 
     * @param id
     * @param name
     * @return
     */
    boolean rename(String id, String name);

    /**
     * 移動
     * 
     * @param id
     * @param parentId
     * @param sort
     * @return
     */
    boolean move(String id, String parentId, Integer sort);

    /**
     * 取得所有 request mapping rules
     * 
     * @param handler
     * @return
     */
    List<SimpleRequestMap> getRequestMappings(RequestMappingHandlerMapping handler);

    /**
     * 找出tree view專用的節點資訊
     * 
     * @return
     */
    List<Node> findAllNodes();

    /**
     * 找出屬於 指定角色的tree view專用的節點資訊
     * 
     * @param role
     * @return
     */
    List<Node> findRoleAllNodes(Role role);

    /**
     * 找出指定使用者的後台選單
     * 
     * @param user
     *            使用者
     * @return
     */
    List<Menu> findMenus(User user);

    /**
     * 找出指定使用者的後台選單
     * 
     * @param user
     *            使用者
     * @param currentUrl
     *            目前網址
     * @return
     */
    List<Menu> findMenus(User user, String currentUrl);

    /**
     * 取得所有有效的後台網址規則
     * 
     * @return
     */
    List<String> findActiveUrlPatterns();
}
