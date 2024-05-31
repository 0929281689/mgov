package com.tist.util;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.tist.bean.tree.Node;

/**
 * Tree Node工具
 * 
 * @author Franky
 */
public class NodeUtils {
    private NodeUtils() {
    }

    /**
     * 更新節點的所有left與right
     * 
     * @param nodes
     */
    public static void updateLeftAndRight(List<Node> nodes) {
        List<Node> tops = findChildrenByParent(nodes, Node.ROOT_ID);
        updateNodesLeftAndRight(nodes, tops, 0);
    }

    private static int updateNodesLeftAndRight(List<Node> all, List<Node> nodes, int startLeft) {
        int idx = startLeft;
        for (Node node : nodes) {
            node.setLeft(++idx);
            List<Node> children = findChildrenByParent(all, node.getId());
            idx = updateNodesLeftAndRight(all, children, idx);
            node.setRight(++idx);
        }
        return idx;
    }

    private static List<Node> findChildrenByParent(List<Node> nodes, String parent) {
        return nodes.stream().filter(node -> StringUtils.equals(node.getParent(), parent)).collect(
            Collectors.toList());
    }
}
