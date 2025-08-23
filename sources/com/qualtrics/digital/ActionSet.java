package com.qualtrics.digital;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.google.gson.C19435m;
import com.qualtrics.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* compiled from: InterceptJsonClasses.java */
/* loaded from: classes11.dex */
class ActionSet {
    private ActionOptions ActionOptions;
    String Creative;
    private ArrayList<EmbeddedData> EmbeddedData;

    /* renamed from: ID */
    String f66485ID;
    protected String InterceptID;
    private Logic Logic;
    protected Target Target;
    protected Map<String, String> embeddedDataMap = new HashMap();
    protected Creative mCreative;
    String mSurveyBaseUrl;

    private Uri.Builder appendEmbeddedData(Uri.Builder builder) {
        EmbeddedData next;
        String string;
        if (ClientSideInterceptUtils.instance().getQTouchpoint(this.InterceptID) != null) {
            builder.appendQueryParameter("Q_Touchpoint", ClientSideInterceptUtils.instance().getQTouchpoint(this.InterceptID));
        }
        builder.appendQueryParameter("Q_CHL", "si_appsdk");
        this.embeddedDataMap.put("Q_CHL", "si_appsdk");
        ArrayList<EmbeddedData> arrayList = this.EmbeddedData;
        if (arrayList != null) {
            Iterator<EmbeddedData> it = arrayList.iterator();
            while (it.hasNext()) {
                next = it.next();
                String lowerCase = next.type.toLowerCase();
                lowerCase.getClass();
                switch (lowerCase) {
                    case "mobilepagecounttotal":
                        String str = ViewCounter.instance().getTotalViewsVisited() + "";
                        builder.appendQueryParameter(next.name, str);
                        this.embeddedDataMap.put(next.name, str);
                        break;
                    case "mobiletimespentvisitingsite":
                        String str2 = DurationTimer.instance().getElapsedSeconds() + "";
                        builder.appendQueryParameter(next.name, str2);
                        this.embeddedDataMap.put(next.name, str2);
                        break;
                    case "mobilecustomproperty":
                        Properties propertiesInstance = Properties.instance(null);
                        if (propertiesInstance != null && (string = propertiesInstance.getString(next.value)) != null) {
                            builder.appendQueryParameter(next.name, string);
                            this.embeddedDataMap.put(next.name, string);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "mobilepagecountpage":
                        String str3 = ViewCounter.instance().getUniqueViewsVisited() + "";
                        builder.appendQueryParameter(next.name, str3);
                        this.embeddedDataMap.put(next.name, str3);
                        break;
                    case "mobilestaticval":
                        builder.appendQueryParameter(next.name, next.value);
                        this.embeddedDataMap.put(next.name, next.value);
                        break;
                }
            }
        }
        return builder;
    }

    private Callback<C19435m> getCreativeDefinitionCallback(final IQualtricsCallback iQualtricsCallback, int i14) {
        Locale locale = Locale.US;
        final LatencyReporter latencyReporter = new LatencyReporter(String.format(locale, "creativeDefinition.%s", this.Creative), String.format(locale, "/WRSiteInterceptEngine/Asset.php?Module=%s&Version=%d&Q_InterceptID=%s", this.Creative, Integer.valueOf(i14), this.InterceptID));
        return new Callback<C19435m>() { // from class: com.qualtrics.digital.ActionSet.1
            @Override // retrofit2.Callback
            public void onFailure(Call<C19435m> call, Throwable th4) {
                latencyReporter.stopTimerAndReport();
                Log.e("Qualtrics", "Unexpected response getting creative");
                Log.e("Qualtrics", th4.getMessage());
                iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.error, null, new Exception(th4)));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<C19435m> call, Response<C19435m> response) {
                latencyReporter.stopTimerAndReport();
                String creativeType = DecoderUtils.getCreativeType(response);
                ActionSet.this.mCreative = DecoderUtils.getDecodedCreativeDefinition(response);
                ActionSet actionSet = ActionSet.this;
                Creative creative = actionSet.mCreative;
                if (creative == null) {
                    Log.e("Qualtrics", "Creative JSON contains invalid type");
                    iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.error, null, new Exception("Creative JSON contains invalid type")));
                    return;
                }
                creative.setSurveyUrl(actionSet.getTargetUrl());
                IQualtricsCallback iQualtricsCallback2 = iQualtricsCallback;
                TargetingResultStatus targetingResultStatus = TargetingResultStatus.passed;
                String targetUrl = ActionSet.this.getTargetUrl();
                ActionSet actionSet2 = ActionSet.this;
                iQualtricsCallback2.run(new TargetingResult(targetingResultStatus, targetUrl, null, actionSet2.InterceptID, actionSet2.Creative, actionSet2.f66485ID, CreativeTypes.getCreativeTypeFromName(creativeType)));
            }
        };
    }

    public boolean display(Context context, int i14, boolean z14) {
        Creative creative = this.mCreative;
        if (creative == null) {
            return false;
        }
        boolean zDisplay = creative.display(context, getTargetUrl(), this.InterceptID, this.Creative, this.f66485ID, i14, this.Target.PrimaryElement, this.mSurveyBaseUrl, this.embeddedDataMap, z14);
        if (zDisplay) {
            SiteInterceptService.instance().recordImpression(this.InterceptID, this.Creative, this.f66485ID);
            return zDisplay;
        }
        Log.e("Qualtrics", "Failed to display creative");
        return zDisplay;
    }

    public boolean evaluate() {
        Logic logic = this.Logic;
        return logic != null && logic.evaluate() && SamplingUtil.checkSampling(this.ActionOptions.getActionSetSampleRate());
    }

    public String getTargetUrl() {
        Uri.Builder builderBuildUpon;
        if (!this.Target.getType().toLowerCase().equals("survey")) {
            if (this.Target.getType().toLowerCase().equals("userdefined")) {
                return appendEmbeddedData(Uri.parse(this.Target.getPrimaryElement()).buildUpon()).build().toString();
            }
            Log.e("Qualtrics", "Unexpected target type: " + this.Target.getType());
            return null;
        }
        String str = this.mSurveyBaseUrl;
        if (str == null) {
            builderBuildUpon = new Uri.Builder();
            builderBuildUpon.scheme(CarSearchUrlQueryParams.SCHEME_HTTPS);
            builderBuildUpon.authority(BuildConfig.SURVEY_BASE_URL);
        } else {
            builderBuildUpon = Uri.parse(str).buildUpon();
        }
        if (builderBuildUpon == null) {
            Log.e("Qualtrics", "Unable to build survey url");
            return null;
        }
        builderBuildUpon.appendPath("jfe").appendPath("form").appendPath(this.Target.getPrimaryElement());
        return appendEmbeddedData(builderBuildUpon).build().toString();
    }

    public void loadCreative(IQualtricsCallback iQualtricsCallback, InterceptAssetVersions interceptAssetVersions, String str, String str2) {
        this.mSurveyBaseUrl = str2;
        this.InterceptID = str;
        Properties.instance(null).setLastDisplayTime();
        if (this.mCreative != null) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.passed, getTargetUrl(), null));
        } else {
            int creativeVersion = interceptAssetVersions.getCreativeVersion(this.Creative);
            SiteInterceptService.instance().getCreativeDefinition(this.Creative, creativeVersion, str, getCreativeDefinitionCallback(iQualtricsCallback, creativeVersion));
        }
    }
}
