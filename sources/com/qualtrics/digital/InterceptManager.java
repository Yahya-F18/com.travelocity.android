package com.qualtrics.digital;

import android.content.Context;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes11.dex */
class InterceptManager {
    static final int NEW_API = 2;
    static final int OLD_API = 1;
    static final int UNEVALUATED = -1;
    private String mBrandId;
    ClientCallbackUtils mClientCallbackUtils;
    ClientSideInterceptUtils mClientSideInterceptUtils;
    private boolean mEnabled;
    private LatencyReporter mEvaluateProjectLatencyReporter;
    protected String mExtRefId;
    private Intercept mIntercept;
    private InterceptAssetVersions mInterceptAssetVersions;
    private String mInterceptId;
    int mLastEvaluateVersion;
    SDKUtils mSDKUtils;
    SiteInterceptService mSiteInterceptService;
    private String mSurveyBaseUrl;
    private LatencyReporter mTargetingResponseLatencyReporter;
    private String mZoneId;
    boolean mobileEmbeddedFeedbackEnabled;
    boolean useHeadlessApis;

    /* renamed from: com.qualtrics.digital.InterceptManager$2 */
    public class C198692 implements Callback<TargetingResponse> {
        public C198692() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<TargetingResponse> call, Throwable th4) {
            if (!(th4 instanceof IOException)) {
                InterceptManager.this.postErrorLog("Error calling loadProject", th4);
            }
            InterceptManager.this.mTargetingResponseLatencyReporter.stopTimerAndReport();
            QualtricsLog.logError("Unexpected response getting asset versions");
            QualtricsLog.logError(th4);
            InterceptManager.this.callProjectInitializationCallback("Error", false, th4);
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<TargetingResponse> call, Response<TargetingResponse> response) throws NumberFormatException {
            try {
                TargetingResponse targetingResponseBody = response.body();
                String str = targetingResponseBody.Message;
                if (str != null && str.equals(XMDUtils.xmdRetryResponseKey)) {
                    XMDUtils.getInstance().targetingRetrier.backOffAndRetry(new IBackOffRetrierCallback() { // from class: com.qualtrics.digital.i
                        @Override // com.qualtrics.digital.IBackOffRetrierCallback
                        public final void run() throws NoSuchAlgorithmException, UnsupportedEncodingException {
                            InterceptManager.this.loadProject();
                        }
                    });
                } else {
                    InterceptManager interceptManager = InterceptManager.this;
                    interceptManager.handleTargetingResponse(targetingResponseBody, interceptManager.mTargetingResponseLatencyReporter);
                }
            } catch (Exception e14) {
                InterceptManager.this.logProjectCancelInitialization(e14.getMessage() + ", mobileTargeting Error calling Targeting, initialization cancelled");
                InterceptManager.this.postErrorLog("Error loading project", true, e14);
            }
        }
    }

    public InterceptManager(String str, String str2, String str3, Context context, SDKUtils sDKUtils, ClientCallbackUtils clientCallbackUtils, ClientSideInterceptUtils clientSideInterceptUtils) {
        this.mEnabled = false;
        this.mInterceptId = str3;
        this.mBrandId = str;
        this.mZoneId = str2;
        String applicationName = getApplicationName(context);
        this.mSDKUtils = sDKUtils;
        this.mClientCallbackUtils = clientCallbackUtils;
        this.mClientSideInterceptUtils = clientSideInterceptUtils;
        this.mLastEvaluateVersion = -1;
        LatencyReporter latencyReporter = new LatencyReporter("targetingResponse", "/WRSiteInterceptEngine/MobileTargeting?Q_ZoneID=" + this.mZoneId);
        this.mTargetingResponseLatencyReporter = latencyReporter;
        latencyReporter.resetTimer();
        LatencyReporter latencyReporter2 = new LatencyReporter("evaluateProject", "/WRSiteInterceptEngine/MobileXmdDcfEval?Q_ZoneID=" + this.mZoneId);
        this.mEvaluateProjectLatencyReporter = latencyReporter2;
        latencyReporter2.resetTimer();
        initializeDependentServices(str, str2, str3, applicationName);
    }

    /* renamed from: a */
    public static /* synthetic */ void m56142a(InterceptManager interceptManager, Map map) {
        interceptManager.getClass();
        interceptManager.mSiteInterceptService.requestXMDContactFrequency(interceptManager.mZoneId, interceptManager.mExtRefId, map, new Callback<ContactFrequencyResponse>() { // from class: com.qualtrics.digital.InterceptManager.4
            @Override // retrofit2.Callback
            public void onFailure(Call<ContactFrequencyResponse> call, Throwable th4) {
                if (!(th4 instanceof IOException)) {
                    InterceptManager.this.postErrorLog("Unexpected response getting contact frequency response", th4);
                }
                InterceptManager.this.mEvaluateProjectLatencyReporter.stopTimerAndReport();
                QualtricsLog.logError("Unexpected response getting contact frequency response");
                QualtricsLog.logError(th4);
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<ContactFrequencyResponse> call, Response<ContactFrequencyResponse> response) throws InterruptedException, NumberFormatException {
                InterceptManager.this.handleContactFrequencyResponse(response.body(), InterceptManager.this.mEvaluateProjectLatencyReporter);
            }
        });
    }

    /* renamed from: c */
    public static /* synthetic */ void m56144c(InterceptManager interceptManager, final LatencyReporter latencyReporter, Map map) {
        interceptManager.getClass();
        interceptManager.mSiteInterceptService.requestXMDContactFrequency(interceptManager.mZoneId, interceptManager.mExtRefId, map, new Callback<ContactFrequencyResponse>() { // from class: com.qualtrics.digital.InterceptManager.5
            @Override // retrofit2.Callback
            public void onFailure(Call<ContactFrequencyResponse> call, Throwable th4) {
                if (!(th4 instanceof IOException)) {
                    InterceptManager.this.postErrorLog("Unexpected response getting contact frequency response", th4);
                }
                latencyReporter.stopTimerAndReport();
                QualtricsLog.logError("Unexpected response getting contact frequency response");
                QualtricsLog.logError(th4);
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<ContactFrequencyResponse> call, Response<ContactFrequencyResponse> response) throws InterruptedException, NumberFormatException {
                InterceptManager.this.handleContactFrequencyResponse(response.body(), latencyReporter);
            }
        });
    }

    private void callInterceptInitializationCallback(boolean z14, String str) {
        this.mClientCallbackUtils.callLoadCallback(new InitializationResult(Boolean.valueOf(z14), str));
    }

    private void callProjectInitializationCallback(String str, boolean z14, String str2) {
        HashMap map = new HashMap();
        map.put(str, new InitializationResult(Boolean.valueOf(z14), str2));
        this.mClientCallbackUtils.callLoadProjectCallback(map);
    }

    private String getApplicationName(Context context) {
        return context.getPackageName();
    }

    private String getApplicationVersion(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return "0";
        }
    }

    private void getInterceptDefinition() {
        final LatencyReporter latencyReporter = new LatencyReporter("interceptDefinition", String.format(Locale.US, "/WRSiteInterceptEngine/Asset.php?Module=%s&Version=%d&Q_FULL_DEFINITION=true", this.mInterceptId, Integer.valueOf(this.mInterceptAssetVersions.getVersion())));
        this.mSiteInterceptService.getInterceptDefinition(this.mInterceptId, this.mInterceptAssetVersions.getVersion(), new Callback<Intercept>() { // from class: com.qualtrics.digital.InterceptManager.3
            @Override // retrofit2.Callback
            public void onFailure(Call<Intercept> call, Throwable th4) {
                if (!(th4 instanceof IOException)) {
                    InterceptManager.this.postErrorLog("Error calling getInterceptDefinition", th4);
                }
                latencyReporter.stopTimerAndReport();
                QualtricsLog.logError("Unexpected response getting intercept");
                QualtricsLog.logError(th4);
                InterceptManager.this.callInterceptInitializationCallback(false, th4);
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<Intercept> call, Response<Intercept> response) {
                latencyReporter.stopTimerAndReport();
                InterceptManager.this.mIntercept = response.body();
                InterceptManager.this.decodeInterceptDefinition();
            }
        });
    }

    private void logCancelInitialization(String str) {
        QualtricsLog.logError(str + ", aborting SDK initialization...");
        this.mClientCallbackUtils.callLoadCallback(new InitializationResult(Boolean.FALSE, str));
    }

    private void logMessage(String str) {
        QualtricsLog.logInfo(str);
    }

    private void logProjectCancelEvaluation(String str) {
        QualtricsLog.logError(str + ", aborting SDK evaluation...");
        HashMap map = new HashMap();
        map.put("Error", new TargetingResult(TargetingResultStatus.error, str + ", aborting SDK project evaluation...", new Exception("Qualtrics: " + str + ", evaluation cancelled")));
        this.mClientCallbackUtils.callMasterEvaluateCallback(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logProjectCancelInitialization(String str) {
        QualtricsLog.logError(str + ", aborting SDK initialization...");
        HashMap map = new HashMap();
        map.put("Error", new InitializationResult(Boolean.FALSE, str + ", aborting SDK project initialization..."));
        this.mClientCallbackUtils.callLoadProjectCallback(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postErrorLog(String str, boolean z14, Throwable th4) {
        this.mSiteInterceptService.postErrorLog(String.format("%s zoneId=%s", str, this.mZoneId), z14, th4);
    }

    public void decodeAssetVersions(ProjectAssetVersions projectAssetVersions, LatencyReporter latencyReporter) {
        if (projectAssetVersions == null) {
            logCancelInitialization("Could not deserialize asset versions");
            return;
        }
        Double d14 = projectAssetVersions.ClientBenchmarkSampleRate;
        if (d14 != null) {
            this.mSDKUtils.setBenchmarkSampleRate(d14);
            latencyReporter.stopTimerAndReport();
        }
        Boolean bool = projectAssetVersions.ExecutionEnabled;
        if (bool == null) {
            logCancelInitialization("Expected ExecutionEnabled field not present for intercept");
            return;
        }
        if (!bool.booleanValue()) {
            logCancelInitialization("Mobile SDK ExecutionEnabled not enabled");
            return;
        }
        Map<String, InterceptAssetVersions> map = projectAssetVersions.Intercepts;
        if (map == null || !map.containsKey(this.mInterceptId)) {
            logCancelInitialization("Unexpected intercept asset version received from server");
            return;
        }
        if (!projectAssetVersions.Intercepts.get(this.mInterceptId).Active) {
            logCancelInitialization("Intercept " + this.mInterceptId + " is not active");
            return;
        }
        Double d15 = projectAssetVersions.ClientLogSampleRate;
        if (d15 != null) {
            this.mSDKUtils.setErrorLogSampling(d15);
        }
        String str = projectAssetVersions.BrandBaseUrl;
        if (str != null) {
            this.mSurveyBaseUrl = str;
        }
        Map<String, Boolean> map2 = projectAssetVersions.FeatureFlippers;
        if (map2 != null) {
            Boolean bool2 = map2.get("DX.EmbeddedFeedback_NewAPIs");
            if (bool2 == null) {
                this.useHeadlessApis = false;
            } else {
                this.useHeadlessApis = bool2.booleanValue();
            }
            this.mSDKUtils.setUseHeadlessApis(this.useHeadlessApis);
        }
        this.mInterceptAssetVersions = projectAssetVersions.Intercepts.get(this.mInterceptId);
        getInterceptDefinition();
    }

    public void decodeInterceptDefinition() {
        this.mEnabled = true;
        if (this.mIntercept.getInterceptDefinition() != null) {
            this.mIntercept.getInterceptDefinition().setSurveyBaseUrl(this.mSurveyBaseUrl);
            callInterceptInitializationCallback(true, "Qualtrics: Intercept has been loaded");
        }
    }

    public boolean display(Context context, int i14, boolean z14) {
        boolean zDisplayAllPassingIntercepts;
        boolean zDisplay;
        Intercept intercept;
        logMessage("Displaying...");
        int i15 = this.mLastEvaluateVersion;
        if (i15 == 2) {
            zDisplayAllPassingIntercepts = this.mClientSideInterceptUtils.displayAllPassingIntercepts(context, i14, z14);
            zDisplay = false;
        } else if (i15 == 1 && this.mEnabled && (intercept = this.mIntercept) != null) {
            zDisplay = intercept.getInterceptDefinition().display(context, i14, z14);
            zDisplayAllPassingIntercepts = false;
        } else {
            zDisplayAllPassingIntercepts = false;
            zDisplay = false;
        }
        return zDisplayAllPassingIntercepts || zDisplay;
    }

    public boolean displayIntercept(Context context, String str, int i14, boolean z14) {
        return this.mClientSideInterceptUtils.displayIntercept(context, str, i14, z14);
    }

    public void evaluateIntercept(final String str) throws NumberFormatException {
        SiteInterceptService.instance().recordPageView(str, null, null);
        final LatencyReporter latencyReporter = new LatencyReporter("evaluateIntercept", "/WRSiteInterceptEngine/MobileXmdDcfEval?Q_ZoneID=" + this.mZoneId + " interceptId: " + str);
        this.mClientCallbackUtils.setMasterEvaluateCallback(new IQualtricsProjectEvaluationCallback() { // from class: com.qualtrics.digital.e
            @Override // com.qualtrics.digital.IQualtricsProjectEvaluationCallback
            public final void run(Map map) {
                this.f66496a.mClientCallbackUtils.callEvaluateInterceptCallback((TargetingResult) map.get(str));
            }
        });
        if (this.mExtRefId == null || !this.mClientSideInterceptUtils.cstInterceptsWithDCFEnabled.contains(str)) {
            this.mClientSideInterceptUtils.evaluateClientSideIntercept(str, null);
        } else {
            this.mClientSideInterceptUtils.evaluateClientSideIntercept(str, new IMakeDCFRequestCallback() { // from class: com.qualtrics.digital.f
                @Override // com.qualtrics.digital.IMakeDCFRequestCallback
                public final void run(Map map) {
                    InterceptManager.m56144c(this.f66498a, latencyReporter, map);
                }
            });
        }
    }

    public void evaluateProject() throws NumberFormatException {
        SiteInterceptService.instance().recordPageView(this.mZoneId, null, null);
        this.mClientCallbackUtils.setMasterEvaluateCallback(new IQualtricsProjectEvaluationCallback() { // from class: com.qualtrics.digital.g
            @Override // com.qualtrics.digital.IQualtricsProjectEvaluationCallback
            public final void run(Map map) {
                this.f66500a.mClientCallbackUtils.runEvaluateProjectCallbackIfAllEvaluated(map);
            }
        });
        if (this.mExtRefId == null || !this.mClientSideInterceptUtils.doAnyInterceptsHaveDCFEnabled()) {
            this.mClientSideInterceptUtils.evaluateAllClientSideIntercepts(null);
        } else {
            this.mEvaluateProjectLatencyReporter.startTimer();
            this.mClientSideInterceptUtils.evaluateAllClientSideIntercepts(new IMakeDCFRequestCallback() { // from class: com.qualtrics.digital.h
                @Override // com.qualtrics.digital.IMakeDCFRequestCallback
                public final void run(Map map) {
                    InterceptManager.m56142a(this.f66501a, map);
                }
            });
        }
        this.mLastEvaluateVersion = 2;
    }

    public void evaluateTargetingLogic(IQualtricsCallback iQualtricsCallback) {
        Intercept intercept;
        if (!this.mEnabled || (intercept = this.mIntercept) == null) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.error, null, null));
        } else {
            intercept.getInterceptDefinition().evaluateAndExecuteCallback(iQualtricsCallback, this.mInterceptAssetVersions);
        }
        this.mLastEvaluateVersion = 1;
    }

    public ArrayList<String> getInitializedIntercepts() {
        return new ArrayList<>(this.mClientSideInterceptUtils.mInterceptDefinitions.keySet());
    }

    public ArrayList<String> getPassingIntercepts() {
        return new ArrayList<>(this.mClientSideInterceptUtils.mPassingActionSets.keySet());
    }

    public void handleContactFrequencyResponse(ContactFrequencyResponse contactFrequencyResponse, LatencyReporter latencyReporter) throws InterruptedException, NumberFormatException {
        if (contactFrequencyResponse == null) {
            logProjectCancelEvaluation("Error calling Contact Frequency");
            postErrorLog("Received null contact frequency response", false, null);
            return;
        }
        String str = contactFrequencyResponse.Message;
        if (str != null && str.equals(XMDUtils.xmdRetryResponseKey)) {
            XMDUtils.getInstance().contactFrequencyRetrier.backOffAndRetry(new IBackOffRetrierCallback() { // from class: com.qualtrics.digital.d
                @Override // com.qualtrics.digital.IBackOffRetrierCallback
                public final void run() {
                    this.f66495a.mClientSideInterceptUtils.contactFrequencyRequest.run();
                }
            });
            return;
        }
        XMDUtils.getInstance().contactFrequencyRetrier.resetRetryCount();
        this.mClientSideInterceptUtils.setContactFrequencyRequest(null);
        Map<String, Boolean> map = contactFrequencyResponse.ContactFrequencyIntercepts;
        for (String str2 : map.keySet()) {
            Boolean bool = map.get(str2);
            boolean zContains = this.mClientSideInterceptUtils.cstInterceptsWithDCFEnabled.contains(str2);
            if (XMDUtils.getInstance().isXMDContactAnonymous || bool.booleanValue() || !zContains) {
                this.mClientSideInterceptUtils.fetchCreativeDefinition(str2);
            } else {
                this.mClientSideInterceptUtils.targetingResults.put(str2, new TargetingResult(TargetingResultStatus.contactFrequencyFailed, null, null, str2, null, null, null));
                this.mClientCallbackUtils.callMasterEvaluateCallback(this.mClientSideInterceptUtils.targetingResults);
            }
        }
        latencyReporter.stopTimerAndReport();
    }

    public void handleTargetingResponse(TargetingResponse targetingResponse, LatencyReporter latencyReporter) throws NumberFormatException {
        Map<String, Boolean> map;
        if (targetingResponse == null || (map = targetingResponse.FeatureFlags) == null) {
            logProjectCancelInitialization("Error calling Targeting");
            postErrorLog("Received null targetingResponse or null feature flags", true, null);
            return;
        }
        Boolean bool = map.get("DX.MobileTargeting");
        if (bool == null) {
            logProjectCancelInitialization("Error calling Targeting");
            return;
        }
        Boolean bool2 = targetingResponse.FeatureFlags.get("DX.MobileEmbeddedFeedbackVisitor");
        if (bool2 == null) {
            this.mobileEmbeddedFeedbackEnabled = false;
        } else {
            this.mobileEmbeddedFeedbackEnabled = bool2.booleanValue();
        }
        Boolean bool3 = targetingResponse.FeatureFlags.get("DX.EmbeddedFeedback_NewAPIs");
        if (bool3 == null) {
            this.useHeadlessApis = false;
        } else {
            this.useHeadlessApis = bool3.booleanValue();
        }
        if (!bool.booleanValue()) {
            logProjectCancelInitialization("Project level APIs not enabled for this brand");
            return;
        }
        Targeting targeting = targetingResponse.Targeting;
        if (targeting == null) {
            logProjectCancelInitialization("Unexpected Targeting response received from server");
            postErrorLog("Unable to decode targeting object", true, null);
            return;
        }
        this.mClientSideInterceptUtils.setInitializedClientSideIntercepts(targeting.ClientSideIntercepts);
        this.mClientSideInterceptUtils.setSurveyBaseUrl(targeting.BrandBaseUrl);
        this.mClientSideInterceptUtils.findClientSideInterceptsWithDCF();
        if (this.mExtRefId != null) {
            XMDUtils.getInstance().setXMDImpressionTouchpointParams(this.mExtRefId, targeting.BrandID, targeting.BrandDC);
        }
        this.mSDKUtils.setErrorLogSampling(targeting.ClientLogSampleRate);
        this.mSDKUtils.setBenchmarkSampleRate(targeting.ClientBenchmarkSampleRate);
        this.mSDKUtils.setUseHeadlessApis(this.useHeadlessApis);
        latencyReporter.stopTimerAndReport();
        this.mClientSideInterceptUtils.fetchAllInterceptDefinitions();
        this.mSiteInterceptService.recordPageView(this.mZoneId, null, null);
    }

    public void hide() {
        logMessage("hiding");
    }

    public void initializeDependentServices(String str, String str2, String str3, String str4) {
        this.mSDKUtils.initialize(str, str2, str3, str4);
        this.mSiteInterceptService = SiteInterceptService.instance();
    }

    public void loadIntercept(IQualtricsInitializationCallback iQualtricsInitializationCallback) {
        this.mClientCallbackUtils.setLoadInterceptCallback(iQualtricsInitializationCallback);
        loadIntercept();
    }

    public void loadProject(IQualtricsProjectInitializationCallback iQualtricsProjectInitializationCallback) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        this.mClientCallbackUtils.setLoadProjectCallback(iQualtricsProjectInitializationCallback);
        loadProject();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callInterceptInitializationCallback(boolean z14, Throwable th4) {
        callInterceptInitializationCallback(z14, (th4 == null || th4.toString() == null) ? "Unexpected error during initialization" : th4.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postErrorLog(String str, Throwable th4) {
        this.mSDKUtils.postErrorLog(String.format("%s-%s-%s-%s", this.mBrandId, this.mZoneId, this.mIntercept, str), th4, true);
    }

    public void loadIntercept() {
        try {
            final LatencyReporter latencyReporter = new LatencyReporter("assetVersions", "/WRSiteInterceptEngine/AssetVersions.php?Q_InterceptID=" + this.mInterceptId);
            this.mSiteInterceptService.getAssetVersions(this.mInterceptId, new Callback<ProjectAssetVersions>() { // from class: com.qualtrics.digital.InterceptManager.1
                @Override // retrofit2.Callback
                public void onFailure(Call<ProjectAssetVersions> call, Throwable th4) {
                    if (!(th4 instanceof IOException)) {
                        InterceptManager.this.postErrorLog("Error calling initialize endpoint", th4);
                    }
                    latencyReporter.stopTimerAndReport();
                    QualtricsLog.logError("Unexpected response getting asset versions");
                    QualtricsLog.logError(th4);
                    InterceptManager.this.callInterceptInitializationCallback(false, th4);
                }

                @Override // retrofit2.Callback
                public void onResponse(Call<ProjectAssetVersions> call, Response<ProjectAssetVersions> response) {
                    InterceptManager interceptManager = InterceptManager.this;
                    interceptManager.mSDKUtils.recordPageView(interceptManager.mInterceptId, null, null);
                    InterceptManager.this.decodeAssetVersions(response.body(), latencyReporter);
                }
            });
        } catch (Exception e14) {
            if (!(e14 instanceof IOException)) {
                postErrorLog("Error calling initialize endpoint", e14);
            }
            callInterceptInitializationCallback(false, (Throwable) e14);
        }
    }

    public void loadProject() throws NoSuchAlgorithmException, UnsupportedEncodingException {
        this.mTargetingResponseLatencyReporter.startTimer();
        this.mSiteInterceptService.getMobileTargeting(this.mZoneId, this.mExtRefId, new C198692());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callProjectInitializationCallback(String str, boolean z14, Throwable th4) {
        callProjectInitializationCallback(str, z14, (th4 == null || th4.toString() == null) ? "Unexpected error during initialization" : th4.toString());
    }

    public InterceptManager(String str, String str2, Context context, SDKUtils sDKUtils, ClientCallbackUtils clientCallbackUtils, ClientSideInterceptUtils clientSideInterceptUtils, String str3) {
        this.mInterceptId = "";
        this.mEnabled = false;
        this.mZoneId = str2;
        this.mExtRefId = str3;
        this.mBrandId = str;
        String str4 = getApplicationName(context) + "_" + getApplicationVersion(context);
        this.mSDKUtils = sDKUtils;
        this.mClientCallbackUtils = clientCallbackUtils;
        this.mClientSideInterceptUtils = clientSideInterceptUtils;
        this.mLastEvaluateVersion = -1;
        LatencyReporter latencyReporter = new LatencyReporter("targetingResponse", "/WRSiteInterceptEngine/MobileTargeting?Q_ZoneID=" + this.mZoneId);
        this.mTargetingResponseLatencyReporter = latencyReporter;
        latencyReporter.resetTimer();
        LatencyReporter latencyReporter2 = new LatencyReporter("evaluateProject", "/WRSiteInterceptEngine/MobileXmdDcfEval?Q_ZoneID=" + this.mZoneId);
        this.mEvaluateProjectLatencyReporter = latencyReporter2;
        latencyReporter2.resetTimer();
        initializeDependentServices(str, str2, null, str4);
    }
}
