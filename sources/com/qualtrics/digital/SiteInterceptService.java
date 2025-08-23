package com.qualtrics.digital;

import android.os.Build;
import com.expedia.p125lx.common.MapConstants;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.google.gson.C19435m;
import com.qualtrics.BuildConfig;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* loaded from: classes11.dex */
class SiteInterceptService {
    private static final String CANNOT_BE_PERFORMED = " cannot be performed";
    private static final String FLUTTER_PROPERTY = "Qualtrics_IS_FLUTTER";
    private static String INTERCEPT_TYPE = "intercept";
    private static final String LOG_TAG = "Qualtrics";
    private static final String REACT_NATIVE_PROPERTY = "Qualtrics_IS_REACT_NATIVE";
    private static final String SERVICE_NOT_INITIALIZED = "Service not initialized, ";
    private static String ZONE_TYPE = "zone";
    private static String ZONE_TYPE_REGEX = "Q_ZN(.*)";
    private static String clientType = "MobileAndroid";
    private static SiteInterceptService mInstance;
    private String mAppName;
    private String mBrandId;
    private Double mErrorLogSampling = Double.valueOf(MapConstants.DEFAULT_COORDINATE);
    private ISiteInterceptService mService;
    private String mZoneID;

    public static SiteInterceptService instance() {
        if (mInstance == null) {
            mInstance = new SiteInterceptService();
        }
        return mInstance;
    }

    private void logUninitializedError(String str) {
        QualtricsLog.logError(String.format(Locale.US, "%s %s %s", SERVICE_NOT_INITIALIZED, str, CANNOT_BE_PERFORMED));
    }

    private String stacktraceToString(Throwable th4) {
        try {
            StringWriter stringWriter = new StringWriter();
            th4.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public void getAssetVersions(String str, Callback<ProjectAssetVersions> callback) {
        ISiteInterceptService iSiteInterceptService = this.mService;
        if (iSiteInterceptService == null) {
            logUninitializedError("get asset versions");
            return;
        }
        iSiteInterceptService.getAssetVersions(str, clientType, BuildConfig.VERSION_NAME, Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT, Build.MANUFACTURER + "_" + Build.MODEL).enqueue(callback);
    }

    public void getCreativeDefinition(String str, int i14, String str2, Callback<C19435m> callback) {
        ISiteInterceptService iSiteInterceptService = this.mService;
        if (iSiteInterceptService == null) {
            logUninitializedError("get creative definition");
            return;
        }
        iSiteInterceptService.getCreativeDefinition(str, i14, str2, clientType, BuildConfig.VERSION_NAME, Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT, Build.MANUFACTURER + "_" + Build.MODEL).enqueue(callback);
    }

    public void getInterceptDefinition(String str, int i14, Callback<Intercept> callback) {
        ISiteInterceptService iSiteInterceptService = this.mService;
        if (iSiteInterceptService == null) {
            logUninitializedError("get intercept definition");
            return;
        }
        iSiteInterceptService.getInterceptDefinition(str, i14, true, clientType, BuildConfig.VERSION_NAME, Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT, Build.MANUFACTURER + "_" + Build.MODEL).enqueue(callback);
    }

    public void getMobileTargeting(String str, String str2, Callback<TargetingResponse> callback) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        String strHashSHA256;
        if (this.mService == null) {
            logUninitializedError("get mobile targeting");
            return;
        }
        String strEncode = "";
        if (str2 == null) {
            str2 = "";
        }
        try {
            strHashSHA256 = hashSHA256(str2);
        } catch (NoSuchAlgorithmException e14) {
            QualtricsLog.logError("Error hashing extRefId for mobile targeting request: " + e14.getMessage());
            strHashSHA256 = "";
        }
        try {
            strEncode = URLEncoder.encode(str2, StandardCharsets.UTF_8.toString());
        } catch (UnsupportedEncodingException e15) {
            QualtricsLog.logError("Error encoding extRefId for mobile targeting request: " + e15.getMessage());
        }
        String str3 = strEncode;
        this.mService.getMobileTargeting(str, str3, strHashSHA256, clientType, BuildConfig.VERSION_NAME, Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT, Build.MANUFACTURER + "_" + Build.MODEL).enqueue(callback);
    }

    public String hashSHA256(String str) throws NoSuchAlgorithmException {
        StringBuilder sb4 = new StringBuilder(new BigInteger(1, MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8))).toString(16));
        while (sb4.length() < 32) {
            sb4.insert(0, '0');
        }
        return sb4.toString();
    }

    public void initialize(String str, String str2, String str3) {
        this.mAppName = str3;
        this.mBrandId = str;
        this.mZoneID = str2;
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        if (QualtricsLog.mLogLevel == QualtricsLogLevel.INFO) {
            httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        }
        C19428f c19428f = new C19428f();
        c19428f.m53937e(Logic.class, new LogicDeserializer());
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(String.format(Locale.US, "https://%s-%s.%s", str2, str, BuildConfig.SI_ENDPOINT_URL)).client(new OkHttpClient.Builder().addInterceptor(new ServiceInterceptor(this.mAppName)).addInterceptor(httpLoggingInterceptor).addInterceptor(new RequestInterceptor()).build()).addConverterFactory(GsonConverterFactory.create(c19428f.m53935c())).addConverterFactory(ScalarsConverterFactory.create()).build();
        String string = Qualtrics.instance().properties.getString(REACT_NATIVE_PROPERTY);
        String string2 = Qualtrics.instance().properties.getString(FLUTTER_PROPERTY);
        if (string != null && string.equals(InterfaceC20301b.a.f69438p)) {
            clientType = "MobileAndroidReactNative";
        } else if (string2 != null && string2.equals(InterfaceC20301b.a.f69438p)) {
            clientType = "MobileAndroidFlutter";
        }
        this.mService = (ISiteInterceptService) retrofitBuild.create(ISiteInterceptService.class);
    }

    public void postErrorLog(Throwable th4) {
        postErrorLog(null, false, th4);
    }

    public void postResponse(String str, String str2, String str3, String str4, String str5) {
        this.mService.postSurveyResponse(str, str3, str2, str4, str5).enqueue(new Callback<ResponseBody>() { // from class: com.qualtrics.digital.SiteInterceptService.6
            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable th4) {
                QualtricsLog.logError("Qualtrics: Error recording response:" + th4.getMessage());
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                QualtricsLog.logInfo("Qualtrics: Response saved");
            }
        });
    }

    public void recordClick(String str, String str2, String str3) {
        if (this.mService == null) {
            logUninitializedError("record click");
            return;
        }
        QualtricsLog.logInfo("Recording click...");
        this.mService.recordClick(1, str, str2, str3, this.mAppName, (System.currentTimeMillis() / 1000) + "", clientType, BuildConfig.VERSION_NAME, Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT, Build.MANUFACTURER + "_" + Build.MODEL, this.mZoneID, this.mBrandId).enqueue(new Callback<Void>() { // from class: com.qualtrics.digital.SiteInterceptService.5
            @Override // retrofit2.Callback
            public void onFailure(Call<Void> call, Throwable th4) {
                QualtricsLog.logError("Error recording click: " + th4.getMessage());
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<Void> call, Response<Void> response) {
                QualtricsLog.logInfo("Click recorded");
            }
        });
    }

    public void recordImpression(final String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        if (this.mService == null) {
            logUninitializedError("record impression");
            return;
        }
        ClientSideInterceptUtils clientSideInterceptUtilsInstance = ClientSideInterceptUtils.instance();
        String strEncode = null;
        if (clientSideInterceptUtilsInstance.passingActionSetXmdAttributes.containsKey(str)) {
            XmdAttributes xmdAttributes = clientSideInterceptUtilsInstance.passingActionSetXmdAttributes.get(str);
            XMDUtils xMDUtils = XMDUtils.getInstance();
            String str10 = xMDUtils.extRefId;
            String str11 = xMDUtils.brandDC;
            String str12 = xmdAttributes.SurveyId;
            String str13 = xmdAttributes.DistributionId;
            String str14 = xmdAttributes.ContactId;
            String str15 = xmdAttributes.DirectoryId;
            try {
                strEncode = URLEncoder.encode(str10, StandardCharsets.UTF_8.toString());
            } catch (UnsupportedEncodingException e14) {
                e14.printStackTrace();
            }
            str4 = str11;
            str5 = strEncode;
            str9 = str12;
            str6 = str13;
            str7 = str14;
            str8 = str15;
        } else {
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
            str9 = null;
        }
        QualtricsLog.logInfo("Recording impression...");
        this.mService.recordImpression(1, str, str2, str3, this.mAppName, (System.currentTimeMillis() / 1000) + "", clientType, BuildConfig.VERSION_NAME, Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT, Build.MANUFACTURER + "_" + Build.MODEL, str4, str5, str6, str7, str8, str9, this.mZoneID, this.mBrandId).enqueue(new Callback<Void>() { // from class: com.qualtrics.digital.SiteInterceptService.4
            @Override // retrofit2.Callback
            public void onFailure(Call<Void> call, Throwable th4) {
                QualtricsLog.logError("Error recording impression for " + str + ": " + th4.getMessage());
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<Void> call, Response<Void> response) {
                QualtricsLog.logInfo("Impression recorded for " + str);
            }
        });
    }

    public void recordPageView(String str, String str2, String str3) {
        if (this.mService == null) {
            logUninitializedError("record page view");
            return;
        }
        String str4 = str.matches(ZONE_TYPE_REGEX) ? ZONE_TYPE : INTERCEPT_TYPE;
        QualtricsLog.logInfo("Recording page view...");
        if (str4.equals("zone")) {
            this.mService.zoneRecordPageView(1, str, this.mAppName, (System.currentTimeMillis() / 1000) + "", clientType, BuildConfig.VERSION_NAME, Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT, Build.MANUFACTURER + "_" + Build.MODEL, this.mBrandId, this.mZoneID).enqueue(new Callback<Void>() { // from class: com.qualtrics.digital.SiteInterceptService.2
                @Override // retrofit2.Callback
                public void onFailure(Call<Void> call, Throwable th4) {
                    QualtricsLog.logError("Error recording page view: " + th4.getMessage());
                }

                @Override // retrofit2.Callback
                public void onResponse(Call<Void> call, Response<Void> response) {
                    QualtricsLog.logInfo("Zone page view recorded");
                }
            });
            return;
        }
        this.mService.interceptRecordPageView(1, str, str2, str3, this.mAppName, (System.currentTimeMillis() / 1000) + "", clientType, BuildConfig.VERSION_NAME, Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT, Build.MANUFACTURER + "_" + Build.MODEL, this.mBrandId, this.mZoneID).enqueue(new Callback<Void>() { // from class: com.qualtrics.digital.SiteInterceptService.3
            @Override // retrofit2.Callback
            public void onFailure(Call<Void> call, Throwable th4) {
                QualtricsLog.logError("Error recording page view: " + th4.getMessage());
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<Void> call, Response<Void> response) {
                QualtricsLog.logInfo("Intercept page view recorded");
            }
        });
    }

    public void requestXMDContactFrequency(String str, String str2, Map<String, String> map, Callback<ContactFrequencyResponse> callback) {
        if (this.mService == null) {
            logUninitializedError("get XMD contact frequency results");
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("{");
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            sb4.append("\"" + next + "\":\"" + map.get(next) + "\"");
            if (it.hasNext()) {
                sb4.append(",");
            }
        }
        sb4.append("}");
        String string = sb4.toString();
        this.mService.requestXMDContactFrequency(str, str2, string, clientType, BuildConfig.VERSION_NAME, Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT, Build.MANUFACTURER + "_" + Build.MODEL).enqueue(callback);
    }

    public void setErrorLogSampling(Double d14) {
        this.mErrorLogSampling = d14;
    }

    public void startSurveySession(String str, Map map, Callback<C19435m> callback) {
        this.mService.startSurveySession(str, (C19435m) new C19427e().m53906l(new JSONObject(map).toString(), C19435m.class)).enqueue(callback);
    }

    public void updateSurveySession(String str, Map map) {
        this.mService.updateSurveySession(str, (C19435m) new C19427e().m53906l(new JSONObject(map).toString(), C19435m.class)).enqueue(new Callback<ResponseBody>() { // from class: com.qualtrics.digital.SiteInterceptService.7
            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable th4) {
                QualtricsLog.logError("Qualtrics: Error recording survey response:" + th4.getMessage());
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                QualtricsLog.logInfo("Qualtrics: Survey Response saved");
            }
        });
    }

    public void postErrorLog(String str, boolean z14, Throwable th4) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("QualtricsAndroidSDKError");
        sb4.append("\\n");
        if (str != null) {
            sb4.append(str);
            sb4.append("\\n");
        }
        if (th4 != null) {
            sb4.append(th4.getMessage() != null ? th4.getMessage() : "");
            sb4.append("\\n");
            sb4.append(stacktraceToString(th4));
        }
        QualtricsLog.logError(sb4.toString());
        if (this.mService == null) {
            logUninitializedError("post error");
            return;
        }
        if (z14 || SamplingUtil.checkSampling(this.mErrorLogSampling)) {
            this.mService.postErrorLog("error", sb4.toString(), "ClientLog", clientType, BuildConfig.VERSION_NAME, Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT, Build.MANUFACTURER + "_" + Build.MODEL).enqueue(new Callback<Void>() { // from class: com.qualtrics.digital.SiteInterceptService.1
                @Override // retrofit2.Callback
                public void onFailure(Call<Void> call, Throwable th5) {
                    QualtricsLog.logError("Post error log onFailure: " + th5.getMessage(), th5);
                }

                @Override // retrofit2.Callback
                public void onResponse(Call<Void> call, Response<Void> response) {
                    QualtricsLog.logInfo("Post error log onResponse: " + response.code());
                }
            });
        }
    }
}
