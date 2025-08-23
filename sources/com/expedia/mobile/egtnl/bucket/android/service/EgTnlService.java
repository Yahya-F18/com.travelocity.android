package com.expedia.mobile.egtnl.bucket.android.service;

import android.util.Log;
import androidx.annotation.NonNull;
import com.expedia.mobile.egtnl.bucket.EvaluatedExperimentV2;
import com.expedia.mobile.egtnl.bucket.android.ResponseConverter;
import com.expedia.mobile.egtnl.bucket.android.p128db.EvaluatedExperimentDao;
import com.expedia.mobile.egtnl.bucket.android.p128db.EvaluatedExperimentDbEntity;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.List;
import java.util.Map;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* loaded from: classes6.dex */
public class EgTnlService {
    private static final String TAG = "EgTnlService";
    private final String clientId;
    private final EvaluatedExperimentDao evaluatedExperimentDao;
    private final EgTnlRetrofitClient retrofitClient;
    private final String userAgent;

    public EgTnlService(boolean z14, int i14, int i15, String str, String str2, EvaluatedExperimentDao evaluatedExperimentDao, String str3) {
        this.clientId = str;
        this.userAgent = str + AgentHeaderCreator.AGENT_DIVIDER + str2;
        this.retrofitClient = createClient(i14, i15, z14, str3);
        this.evaluatedExperimentDao = evaluatedExperimentDao;
    }

    private EgTnlRetrofitClient createClient(int i14, int i15, boolean z14, String str) {
        return (EgTnlRetrofitClient) new Retrofit.Builder().baseUrl(HttpClientFactory.baseUrl(z14, str)).addConverterFactory(GsonConverterFactory.create()).client(HttpClientFactory.getClient(i14, i15, z14)).build().create(EgTnlRetrofitClient.class);
    }

    public List<EvaluatedExperimentDbEntity> downloadToDb(Map<String, List<Long>> map, Map<String, String> map2, String str, @NonNull String str2) throws Exception {
        String strString;
        Response<Map<String, Map<String, List<EvaluatedExperimentV2>>>> responseExecute = this.retrofitClient.getEvaluationResult(this.userAgent, new EgTnlServiceRequest(this.clientId, map, map2, str)).execute();
        if (responseExecute.isSuccessful() && responseExecute.body() != null) {
            List<EvaluatedExperimentDbEntity> listConvertResponseToDbEntities = ResponseConverter.convertResponseToDbEntities(responseExecute.body(), map, str2);
            this.evaluatedExperimentDao.upsert(listConvertResponseToDbEntities);
            Log.d(TAG, "evaluatedExperimentDao.upsert done");
            return listConvertResponseToDbEntities;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Unexpected service response: ");
        if (responseExecute.errorBody() == null) {
            strString = "code: " + responseExecute.code();
        } else {
            strString = responseExecute.errorBody().string();
        }
        sb4.append(strString);
        throw new Exception(sb4.toString());
    }
}
