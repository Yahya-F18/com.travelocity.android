package com.qualtrics.digital;

import android.content.Context;
import com.google.gson.C19435m;
import retrofit2.Callback;

/* loaded from: classes11.dex */
public class SDKUtils {
    private static SDKUtils mInstance;
    String mAppName;
    private String mBrandId;
    private String mZoneId;
    private boolean useHeadlessApis = false;
    SiteInterceptService mSiteInterceptService = SiteInterceptService.instance();
    LatencyReportingService mLatencyReportingService = LatencyReportingService.instance();

    public SDKUtils() {
    }

    private String getApplicationName(Context context) {
        return context.getPackageName();
    }

    public static SDKUtils instance() {
        if (mInstance == null) {
            mInstance = new SDKUtils();
        }
        return mInstance;
    }

    public String getBrandId() {
        return this.mBrandId;
    }

    public void getCreativeDefinition(String str, int i14, String str2, Callback<C19435m> callback) {
        this.mSiteInterceptService.getCreativeDefinition(str, i14, str2, callback);
    }

    public void getInterceptDefinition(String str, int i14, Callback<Intercept> callback) {
        this.mSiteInterceptService.getInterceptDefinition(str, i14, callback);
    }

    public boolean getUseHeadlessApis() {
        return this.useHeadlessApis;
    }

    public void initialize(String str, String str2, String str3, String str4) {
        this.mBrandId = str;
        this.mZoneId = str2;
        this.mAppName = str4;
        this.mSiteInterceptService.initialize(str, str2.replace("_", "").toLowerCase(), this.mAppName);
        this.mLatencyReportingService.initialize(this.mAppName, str, str2, str3);
    }

    public void postErrorLog(Throwable th4) {
        this.mSiteInterceptService.postErrorLog(th4);
    }

    public void recordPageView(String str, String str2, String str3) {
        this.mSiteInterceptService.recordPageView(str, str2, str3);
    }

    public void setBenchmarkSampleRate(Double d14) {
        this.mLatencyReportingService.setBenchmarkSampleRate(d14.doubleValue());
    }

    public void setErrorLogSampling(Double d14) {
        this.mSiteInterceptService.setErrorLogSampling(d14);
    }

    public void setUseHeadlessApis(boolean z14) {
        this.useHeadlessApis = z14;
    }

    public void postErrorLog(String str, Throwable th4) {
        this.mSiteInterceptService.postErrorLog(str, false, th4);
    }

    public void postErrorLog(String str, Throwable th4, boolean z14) {
        this.mSiteInterceptService.postErrorLog(str, z14, th4);
    }

    public SDKUtils(SiteInterceptService siteInterceptService, LatencyReportingService latencyReportingService) {
    }
}
