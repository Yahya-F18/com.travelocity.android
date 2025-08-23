package com.qualtrics.digital;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.google.gson.C19435m;
import com.qualtrics.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes11.dex */
class EmbeddedFeedbackResponseManager {
    static final String BASE_URL = "baseUrl";
    static final String EMBEDDED_DATA = "embeddedData";
    static final String SURVEY_ID = "surveyId";
    final String baseUrl;
    final Map<String, String> embeddedData;
    HeadlessStartResponse headlessStartResponse;
    final String interceptId;
    final SDKUtils mSDKUtils;
    final SiteInterceptService siteInterceptService;
    final String surveyId;
    final String surveyVersionId;
    final boolean useHeadlessApi;
    Map<String, Object> responses = new HashMap();
    Map<String, String> questionTypes = new HashMap();

    public EmbeddedFeedbackResponseManager(String str, String str2, String str3, Map<String, String> map, String str4, SDKUtils sDKUtils, SiteInterceptService siteInterceptService) {
        this.interceptId = str;
        this.baseUrl = str2;
        this.siteInterceptService = siteInterceptService;
        this.surveyId = str3;
        this.surveyVersionId = str4;
        this.mSDKUtils = sDKUtils;
        this.embeddedData = map;
        this.useHeadlessApi = sDKUtils.getUseHeadlessApis();
    }

    private Map<String, Object> createManipulatedMultipleChoiceAnswer(Object obj) {
        if (obj instanceof String) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map2.put("selected", Boolean.TRUE);
            map.put((String) obj, map2);
            return map;
        }
        ArrayList arrayList = (ArrayList) obj;
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        map4.put("selected", Boolean.TRUE);
        map4.put(TextNodeElement.JSON_PROPERTY_TEXT, ((Map) arrayList.get(0)).get("Text"));
        map3.put(((Map) arrayList.get(0)).get("Value"), map4);
        return map3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> createSurveyResponse() {
        HashMap map = new HashMap();
        for (String str : this.responses.keySet()) {
            Object obj = this.responses.get(str);
            String str2 = this.questionTypes.get(str);
            str2.getClass();
            if (str2.equals("mc")) {
                map.put(str, createManipulatedMultipleChoiceAnswer(obj));
            } else {
                map.put(str, obj);
            }
        }
        return map;
    }

    public void addMultipleChoiceTextResponse(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("Text", str3);
        map.put("Value", str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        this.responses.put(str, arrayList);
    }

    public void addToResponse(String str, String str2) {
        this.responses.put(str, str2);
    }

    public String getStringifiedEmbeddedData() {
        return new C19427e().m53917x(this.embeddedData);
    }

    public String getStringifiedResponse() {
        return new C19428f().m53936d().m53935c().m53917x(this.responses);
    }

    public void postHeadlessResponse() {
        String str = this.surveyVersionId;
        String str2 = BuildConfig.HEADLESS_SURVEY_START_TEMPLATE;
        if (str != null) {
            str2 = BuildConfig.HEADLESS_SURVEY_START_TEMPLATE + "?Q_SurveyVersionID=" + this.surveyVersionId;
        }
        HashMap map = new HashMap();
        map.put(EMBEDDED_DATA, this.embeddedData);
        this.siteInterceptService.startSurveySession(String.format(str2, this.surveyId), map, new Callback<C19435m>() { // from class: com.qualtrics.digital.EmbeddedFeedbackResponseManager.1
            @Override // retrofit2.Callback
            public void onFailure(Call<C19435m> call, Throwable th4) {
                QualtricsLog.logError("Qualtrics: Error starting survey session: " + th4.getMessage());
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<C19435m> call, Response<C19435m> response) {
                try {
                    EmbeddedFeedbackResponseManager.this.headlessStartResponse = (HeadlessStartResponse) new C19427e().m53901g(response.body(), HeadlessStartResponse.class);
                    QualtricsLog.logInfo("Qualtrics: Survey SessionId is " + EmbeddedFeedbackResponseManager.this.headlessStartResponse.sessionId);
                    Iterator<Question> it = EmbeddedFeedbackResponseManager.this.headlessStartResponse.questions.iterator();
                    while (it.hasNext()) {
                        Question next = it.next();
                        EmbeddedFeedbackResponseManager.this.questionTypes.put(next.questionId, next.type);
                    }
                    EmbeddedFeedbackResponseManager.this.updateSurveySession(EmbeddedFeedbackResponseManager.this.createSurveyResponse());
                } catch (Exception e14) {
                    QualtricsLog.logError("Qualtrics: Error reading start survey session response: " + e14.getMessage());
                }
            }
        });
    }

    public void postResponse() {
        if (this.responses.size() == 0) {
            return;
        }
        if (ClientSideInterceptUtils.instance().getQTouchpoint(this.interceptId) != null) {
            this.embeddedData.put("Q_Touchpoint", ClientSideInterceptUtils.instance().getQTouchpoint(this.interceptId));
        }
        if (this.useHeadlessApi) {
            postHeadlessResponse();
        } else {
            this.siteInterceptService.postResponse(String.format("%s%s", this.baseUrl, "/DX/PostResponse"), this.interceptId, this.surveyId, getStringifiedResponse(), getStringifiedEmbeddedData());
        }
    }

    public void updateSurveySession(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        map2.put("sessionId", this.headlessStartResponse.sessionId);
        map2.put(EMBEDDED_DATA, this.embeddedData);
        map2.put("responses", map);
        map2.put("advance", Boolean.TRUE);
        this.siteInterceptService.updateSurveySession(this.headlessStartResponse.apiUrls.get("sessionUpdateUrl"), map2);
    }
}
