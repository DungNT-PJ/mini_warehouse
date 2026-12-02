package dungnt.entity;

import dungnt.enums.AuditAction;
import dungnt.util.ValidationUtils;

import java.time.LocalDateTime;

public class AuditLog {
    private int id;
    private User user;
    private String username;     // snapshot để truy vết khi user bị xoá
    private AuditAction action;
    private String entityType;
    private Integer entityId;
    private String entityCode;
    private String details;
    private String ipAddress;
    private LocalDateTime createdAt = LocalDateTime.now();

    public AuditLog(int id, User user, String username, AuditAction action, String entityType, Integer entityId, String entityCode, String details, String ipAddress, LocalDateTime createdAt) {
        this.id = ValidationUtils.requirePositive(id, "ID");
        this.user = user;
        this.username = username;
        this.action = action;
        this.entityType = entityType;
        this.entityId = entityId;
        this.entityCode = entityCode;
        this.details = details;
        this.ipAddress = ipAddress;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public String getUsername() {
        return username;
    }

    public AuditAction getAction() {
        return action;
    }

    public String getEntityType() {
        return entityType;
    }

    public Integer getEntityId() {
        return entityId;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getDetails() {
        return details;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "AuditLog{" + "id=" + id + ", user=" + user.getId() + ", username='" + username + '\'' + ", action=" + action + ", entityType='" + entityType + '\'' + ", entityId=" + entityId + ", entityCode='" + entityCode + '\'' + ", details='" + details + '\'' + ", ipAddress='" + ipAddress + '\'' + ", createdAt=" + createdAt + '}';
    }

}
