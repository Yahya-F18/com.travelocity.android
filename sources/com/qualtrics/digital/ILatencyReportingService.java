package com.qualtrics.digital;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes11.dex */
interface ILatencyReportingService {
    @POST("/rum/global")
    Call<Void> recordLatency(@Body LatencyReportBody latencyReportBody);
}
