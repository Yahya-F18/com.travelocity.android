package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFj1qSDK;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.cars.utils.ReqResponseLog;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes12.dex */
public class AFi1aSDK extends AFi1dSDK {
    public final Map<String, Object> getCurrencyIso4217Code;

    @NonNull
    final ExecutorService getMonetizationNetwork;

    /* renamed from: com.appsflyer.internal.AFi1aSDK$2 */
    public class C87202 implements InstallReferrerStateListener {
        final /* synthetic */ Context val$context;
        final /* synthetic */ InstallReferrerClient val$referrerClient;

        public C87202(InstallReferrerClient installReferrerClient, Context context) {
            this.val$referrerClient = installReferrerClient;
            this.val$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onInstallReferrerSetupFinished$0(InstallReferrerClient installReferrerClient, Context context, int i14) {
            AFi1aSDK.this.getRevenue(installReferrerClient, context, i14);
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public final void onInstallReferrerServiceDisconnected() {
            AFLogger.INSTANCE.m35063d(AFg1cSDK.REFERRER, "Install Referrer service disconnected");
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public final void onInstallReferrerSetupFinished(final int i14) {
            ExecutorService executorService = AFi1aSDK.this.getMonetizationNetwork;
            final InstallReferrerClient installReferrerClient = this.val$referrerClient;
            final Context context = this.val$context;
            executorService.execute(new Runnable() { // from class: com.appsflyer.internal.b0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f43874d.lambda$onInstallReferrerSetupFinished$0(installReferrerClient, context, i14);
                }
            });
        }
    }

    public AFi1aSDK(@NonNull Runnable runnable, @NonNull ExecutorService executorService, @NonNull AFc1pSDK aFc1pSDK) {
        super(PlaceTypes.STORE, OTVendorListMode.GOOGLE, aFc1pSDK, runnable);
        this.getCurrencyIso4217Code = new HashMap();
        this.getMonetizationNetwork = executorService;
    }

    private boolean AFAdRevenueData(@NonNull Context context) {
        if (!getRevenue()) {
            return false;
        }
        try {
            if (AFj1iSDK.getMonetizationNetwork(context, "com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE")) {
                AFLogger.INSTANCE.m35063d(AFg1cSDK.REFERRER, "Install referrer is allowed");
                return true;
            }
            AFLogger.INSTANCE.m35063d(AFg1cSDK.REFERRER, "Install referrer is not allowed");
            return false;
        } catch (ClassNotFoundException e14) {
            AFLogger.afErrorLogForExcManagerOnly("InstallReferrerClient not found", e14);
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1cSDK aFg1cSDK = AFg1cSDK.REFERRER;
            StringBuilder sb4 = new StringBuilder("Class ");
            sb4.append("com.android.installreferrer.api.InstallReferrerClient");
            sb4.append(" not found");
            aFLogger.m35069v(aFg1cSDK, sb4.toString());
            return false;
        } catch (Throwable th4) {
            AFLogger.INSTANCE.m35064e(AFg1cSDK.REFERRER, "An error occurred while trying to verify manifest : ".concat("com.android.installreferrer.api.InstallReferrerClient"), th4);
            return false;
        }
    }

    @Override // com.appsflyer.internal.AFj1qSDK
    public final void getRevenue(Context context) {
        if (AFAdRevenueData(context)) {
            this.component1 = System.currentTimeMillis();
            this.component4 = AFj1qSDK.AFa1ySDK.STARTED;
            addObserver(new AFj1qSDK.C87295());
            try {
                InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(context).build();
                AFLogger.INSTANCE.m35063d(AFg1cSDK.REFERRER, "Connecting to Install Referrer Library...");
                installReferrerClientBuild.startConnection(new C87202(installReferrerClientBuild, context));
            } catch (Throwable th4) {
                AFLogger.INSTANCE.m35064e(AFg1cSDK.REFERRER, "referrerClient -> startConnection", th4);
            }
        }
    }

    public final void getRevenue(InstallReferrerClient installReferrerClient, Context context, int i14) {
        this.getCurrencyIso4217Code.put(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, String.valueOf(i14));
        this.AFAdRevenueData.put("api_ver", Long.valueOf(AFj1iSDK.AFAdRevenueData(context, "com.android.vending")));
        this.AFAdRevenueData.put("api_ver_name", AFj1iSDK.getMediationNetwork(context, "com.android.vending"));
        if (i14 == -1) {
            AFLogger.INSTANCE.m35070w(AFg1cSDK.REFERRER, "InstallReferrer SERVICE_DISCONNECTED");
            this.AFAdRevenueData.put(ReqResponseLog.KEY_RESPONSE, "SERVICE_DISCONNECTED");
        } else if (i14 == 0) {
            this.AFAdRevenueData.put(ReqResponseLog.KEY_RESPONSE, "OK");
            try {
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFg1cSDK aFg1cSDK = AFg1cSDK.REFERRER;
                aFLogger.m35063d(aFg1cSDK, "InstallReferrer connected");
                if (installReferrerClient.isReady()) {
                    ReferrerDetails installReferrer = installReferrerClient.getInstallReferrer();
                    String installReferrer2 = installReferrer.getInstallReferrer();
                    if (installReferrer2 != null) {
                        this.getCurrencyIso4217Code.put("val", installReferrer2);
                        this.AFAdRevenueData.put("referrer", installReferrer2);
                    }
                    long referrerClickTimestampSeconds = installReferrer.getReferrerClickTimestampSeconds();
                    this.getCurrencyIso4217Code.put("clk", Long.toString(referrerClickTimestampSeconds));
                    this.AFAdRevenueData.put("click_ts", Long.valueOf(referrerClickTimestampSeconds));
                    long installBeginTimestampSeconds = installReferrer.getInstallBeginTimestampSeconds();
                    this.getCurrencyIso4217Code.put("install", Long.toString(installBeginTimestampSeconds));
                    this.AFAdRevenueData.put("install_begin_ts", Long.valueOf(installBeginTimestampSeconds));
                    HashMap map = new HashMap();
                    try {
                        boolean googlePlayInstantParam = installReferrer.getGooglePlayInstantParam();
                        this.getCurrencyIso4217Code.put("instant", Boolean.valueOf(googlePlayInstantParam));
                        map.put("instant", Boolean.valueOf(googlePlayInstantParam));
                    } catch (NoSuchMethodError e14) {
                        AFLogger.afErrorLogForExcManagerOnly("getGooglePlayInstantParam not exist", e14);
                    }
                    try {
                        map.put("click_server_ts", Long.valueOf(installReferrer.getReferrerClickTimestampServerSeconds()));
                        map.put("install_begin_server_ts", Long.valueOf(installReferrer.getInstallBeginTimestampServerSeconds()));
                        map.put("install_version", installReferrer.getInstallVersion());
                    } catch (NoSuchMethodError e15) {
                        AFLogger.INSTANCE.m35066e(AFg1cSDK.REFERRER, "some method not exist", e15, false, false);
                    }
                    if (!map.isEmpty()) {
                        this.AFAdRevenueData.put("google_custom", map);
                    }
                    installReferrerClient.endConnection();
                } else {
                    aFLogger.m35070w(aFg1cSDK, "ReferrerClient: InstallReferrer is not ready");
                    this.getCurrencyIso4217Code.put("err", "ReferrerClient: InstallReferrer is not ready");
                }
            } catch (Throwable th4) {
                AFLogger aFLogger2 = AFLogger.INSTANCE;
                AFg1cSDK aFg1cSDK2 = AFg1cSDK.REFERRER;
                StringBuilder sb4 = new StringBuilder("Failed to get install referrer: ");
                sb4.append(th4.getMessage());
                aFLogger2.m35070w(aFg1cSDK2, sb4.toString());
                this.getCurrencyIso4217Code.put("err", th4.getMessage());
                aFLogger2.m35066e(aFg1cSDK2, "Failed to get install referrer", th4, false, false);
            }
        } else if (i14 == 1) {
            this.AFAdRevenueData.put(ReqResponseLog.KEY_RESPONSE, "SERVICE_UNAVAILABLE");
            AFLogger.INSTANCE.m35070w(AFg1cSDK.REFERRER, "InstallReferrer not supported");
        } else if (i14 == 2) {
            AFLogger.INSTANCE.m35070w(AFg1cSDK.REFERRER, "InstallReferrer FEATURE_NOT_SUPPORTED");
            this.AFAdRevenueData.put(ReqResponseLog.KEY_RESPONSE, "FEATURE_NOT_SUPPORTED");
        } else if (i14 != 3) {
            AFLogger.INSTANCE.m35070w(AFg1cSDK.REFERRER, "responseCode not found.");
        } else {
            AFLogger.INSTANCE.m35070w(AFg1cSDK.REFERRER, "InstallReferrer DEVELOPER_ERROR");
            this.AFAdRevenueData.put(ReqResponseLog.KEY_RESPONSE, "DEVELOPER_ERROR");
        }
        AFLogger.INSTANCE.m35063d(AFg1cSDK.REFERRER, "Install Referrer collected locally");
        getMediationNetwork();
    }
}
