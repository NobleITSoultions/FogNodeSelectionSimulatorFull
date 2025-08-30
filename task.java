//Define the Java source code for Task.java
task_java_code = "";

package org.fog.entities;

import org.cloudbus.cloudsim.Cloudlet;

public class Task extends Cloudlet {

    private int appId;
    private int userId;
    private int fogDeviceId;
    private double deadline;
    private double trustScore;

    public Task(
        int cloudletId,
        long cloudletLength,
        int pesNumber,
        long fileSize,
        long outputSize,
        double deadline,
        double trustScore,
        int appId,
        int userId,
        int fogDeviceId
    ) {
        super(cloudletId, cloudletLength, pesNumber, fileSize, outputSize, null, null);
        this.deadline = deadline;
        this.trustScore = trustScore;
        this.appId = appId;
        this.userId = userId;
        this.fogDeviceId = fogDeviceId;
    }

    public double getDeadline() {
        return deadline;
    }

    public void setDeadline(double deadline) {
        this.deadline = deadline;
    }

    public double getTrustScore() {
        return trustScore;
    }

    public void setTrustScore(double trustScore) {
        this.trustScore = trustScore;
    }

    public int getAppId() {
        return appId;
    }

    public int getUserId() {
        return userId;
    }

    public int getFogDeviceId() {
        return fogDeviceId;
    }

    public void setFogDeviceId(int fogDeviceId) {
        this.fogDeviceId = fogDeviceId;
    }
}

