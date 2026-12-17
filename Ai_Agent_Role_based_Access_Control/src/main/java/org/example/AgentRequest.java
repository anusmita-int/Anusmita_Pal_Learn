
package org.example;

public class AgentRequest {

    private String requesterAgentId;
    private String requesterOwnerId;

    private String targetAgentId;
    private String targetOwnerId;

    private String action;
    private String resource;
    private  String passkey;

    public String getRequesterAgentId() {
        return requesterAgentId;
    }

    public void setRequesterAgentId(String requesterAgentId) {
        this.requesterAgentId = requesterAgentId;
    }


    public String getRequesterOwnerId() {
        return requesterOwnerId;
    }

    public void setRequesterOwnerId(String requesterOwnerId) {
        this.requesterOwnerId = requesterOwnerId;
    }


    public String getTargetAgentId() {
        return targetAgentId;
    }

    public void setTargetAgentId(String targetAgentId) {
        this.targetAgentId = targetAgentId;
    }


    public String getTargetOwnerId() {
        return targetOwnerId;
    }

    public void setTargetOwnerId(String targetOwnerId) {
        this.targetOwnerId = targetOwnerId;
    }


    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }


    public String getResource() {
        return resource;
    }

    public void setResource(String resource) {
        this.resource = resource;
    }

    public String getPasskey() {
        return passkey;
    }

    public void setPasskey(String passkey) {
        this.passkey = passkey;
    }
}
