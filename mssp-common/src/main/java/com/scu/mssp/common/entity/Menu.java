package com.scu.mssp.common.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 菜单权限实体类
 */
public class Menu implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 菜单ID
     */
    private Integer id;

    /**
     * 父级ID
     */
    private Integer pid;

    /**
     * 类型 0:目录 1:菜单 2:按钮
     */
    private Integer type;

    /**
     * 图标
     */
    private String icon;

    /**
     * 系统ID
     */
    private Integer sysId;

    /**
     * 菜单名称
     */
    private String name;

    /**
     * 英文名称
     */
    private String nameEn;

    /**
     * 简称
     */
    private String shortName;

    /**
     * 描述
     */
    private String description;

    /**
     * 权限标识
     */
    private String permission;

    /**
     * 访问URL
     */
    private String visitUrl;

    /**
     * URL参数
     */
    private String visitUrlParams;

    /**
     * 排序号
     */
    private Integer sortNum;

    /**
     * 是否新窗口打开
     */
    private Boolean newBlank;

    /**
     * 是否外链
     */
    private Boolean outerLink;

    /**
     * 是否隐藏
     */
    private Boolean hide;

    /**
     * 是否删除
     */
    private Boolean del;

    /**
     * 创建人
     */
    private Integer createBy;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新人
     */
    private Integer updateBy;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 子菜单列表
     */
    private List<Menu> children;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getPid() {
        return pid;
    }

    public void setPid(Integer pid) {
        this.pid = pid;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public Integer getSysId() {
        return sysId;
    }

    public void setSysId(Integer sysId) {
        this.sysId = sysId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNameEn() {
        return nameEn;
    }

    public void setNameEn(String nameEn) {
        this.nameEn = nameEn;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPermission() {
        return permission;
    }

    public void setPermission(String permission) {
        this.permission = permission;
    }

    public String getVisitUrl() {
        return visitUrl;
    }

    public void setVisitUrl(String visitUrl) {
        this.visitUrl = visitUrl;
    }

    public String getVisitUrlParams() {
        return visitUrlParams;
    }

    public void setVisitUrlParams(String visitUrlParams) {
        this.visitUrlParams = visitUrlParams;
    }

    public Integer getSortNum() {
        return sortNum;
    }

    public void setSortNum(Integer sortNum) {
        this.sortNum = sortNum;
    }

    public Boolean getNewBlank() {
        return newBlank;
    }

    public void setNewBlank(Boolean newBlank) {
        this.newBlank = newBlank;
    }

    public Boolean getOuterLink() {
        return outerLink;
    }

    public void setOuterLink(Boolean outerLink) {
        this.outerLink = outerLink;
    }

    public Boolean getHide() {
        return hide;
    }

    public void setHide(Boolean hide) {
        this.hide = hide;
    }

    public Boolean getDel() {
        return del;
    }

    public void setDel(Boolean del) {
        this.del = del;
    }

    public Integer getCreateBy() {
        return createBy;
    }

    public void setCreateBy(Integer createBy) {
        this.createBy = createBy;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Integer getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(Integer updateBy) {
        this.updateBy = updateBy;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public List<Menu> getChildren() {
        return children;
    }

    public void setChildren(List<Menu> children) {
        this.children = children;
    }
}