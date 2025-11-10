package com.littlebug.mypicture.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 空间
 * @TableName space
 */
@TableName(value ="space")
@Data
public class Space {
    /**
     * id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 空间名称
     */
    private String spacename;

    /**
     * 空间级别：0-普通版 1-专业版 2-旗舰版
     */
    private Integer spacelevel;

    /**
     * 空间图片的最大总大小
     */
    private Long maxsize;

    /**
     * 空间图片的最大数量
     */
    private Long maxcount;

    /**
     * 当前空间下图片的总大小
     */
    private Long totalsize;

    /**
     * 当前空间下的图片数量
     */
    private Long totalcount;

    /**
     * 创建用户 id
     */
    private Long userid;

    /**
     * 创建时间
     */
    private Date createtime;

    /**
     * 编辑时间
     */
    private Date edittime;

    /**
     * 更新时间
     */
    private Date updatetime;

    /**
     * 是否删除
     */
    private Integer isdelete;

    /**
     * 空间类型：0-私有 1-团队
     */
    private Integer spacetype;

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        Space other = (Space) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getSpacename() == null ? other.getSpacename() == null : this.getSpacename().equals(other.getSpacename()))
            && (this.getSpacelevel() == null ? other.getSpacelevel() == null : this.getSpacelevel().equals(other.getSpacelevel()))
            && (this.getMaxsize() == null ? other.getMaxsize() == null : this.getMaxsize().equals(other.getMaxsize()))
            && (this.getMaxcount() == null ? other.getMaxcount() == null : this.getMaxcount().equals(other.getMaxcount()))
            && (this.getTotalsize() == null ? other.getTotalsize() == null : this.getTotalsize().equals(other.getTotalsize()))
            && (this.getTotalcount() == null ? other.getTotalcount() == null : this.getTotalcount().equals(other.getTotalcount()))
            && (this.getUserid() == null ? other.getUserid() == null : this.getUserid().equals(other.getUserid()))
            && (this.getCreatetime() == null ? other.getCreatetime() == null : this.getCreatetime().equals(other.getCreatetime()))
            && (this.getEdittime() == null ? other.getEdittime() == null : this.getEdittime().equals(other.getEdittime()))
            && (this.getUpdatetime() == null ? other.getUpdatetime() == null : this.getUpdatetime().equals(other.getUpdatetime()))
            && (this.getIsdelete() == null ? other.getIsdelete() == null : this.getIsdelete().equals(other.getIsdelete()))
            && (this.getSpacetype() == null ? other.getSpacetype() == null : this.getSpacetype().equals(other.getSpacetype()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getSpacename() == null) ? 0 : getSpacename().hashCode());
        result = prime * result + ((getSpacelevel() == null) ? 0 : getSpacelevel().hashCode());
        result = prime * result + ((getMaxsize() == null) ? 0 : getMaxsize().hashCode());
        result = prime * result + ((getMaxcount() == null) ? 0 : getMaxcount().hashCode());
        result = prime * result + ((getTotalsize() == null) ? 0 : getTotalsize().hashCode());
        result = prime * result + ((getTotalcount() == null) ? 0 : getTotalcount().hashCode());
        result = prime * result + ((getUserid() == null) ? 0 : getUserid().hashCode());
        result = prime * result + ((getCreatetime() == null) ? 0 : getCreatetime().hashCode());
        result = prime * result + ((getEdittime() == null) ? 0 : getEdittime().hashCode());
        result = prime * result + ((getUpdatetime() == null) ? 0 : getUpdatetime().hashCode());
        result = prime * result + ((getIsdelete() == null) ? 0 : getIsdelete().hashCode());
        result = prime * result + ((getSpacetype() == null) ? 0 : getSpacetype().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", spacename=").append(spacename);
        sb.append(", spacelevel=").append(spacelevel);
        sb.append(", maxsize=").append(maxsize);
        sb.append(", maxcount=").append(maxcount);
        sb.append(", totalsize=").append(totalsize);
        sb.append(", totalcount=").append(totalcount);
        sb.append(", userid=").append(userid);
        sb.append(", createtime=").append(createtime);
        sb.append(", edittime=").append(edittime);
        sb.append(", updatetime=").append(updatetime);
        sb.append(", isdelete=").append(isdelete);
        sb.append(", spacetype=").append(spacetype);
        sb.append("]");
        return sb.toString();
    }
}