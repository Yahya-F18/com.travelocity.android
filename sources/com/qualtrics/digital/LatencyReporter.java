package com.qualtrics.digital;

import java.util.Calendar;

/* loaded from: classes11.dex */
class LatencyReporter {
    private static final String LOG_TAG = "Qualtrics";
    private String mID;
    private long mStartTime = getCurrentTimeInMillis();
    private String mURL;

    public LatencyReporter(String str, String str2) {
        this.mID = str;
        this.mURL = str2;
    }

    private long getCurrentTimeInMillis() {
        return Calendar.getInstance().getTimeInMillis();
    }

    public void resetTimer() {
        this.mStartTime = -1L;
    }

    public void startTimer() {
        if (this.mStartTime < 0) {
            this.mStartTime = getCurrentTimeInMillis();
        }
    }

    public void stopTimerAndReport() {
        try {
            LatencyReportingService.instance().reportLatency(this.mID, this.mURL, getCurrentTimeInMillis() - this.mStartTime);
        } catch (Exception e14) {
            SiteInterceptService.instance().postErrorLog(e14);
        }
    }
}
