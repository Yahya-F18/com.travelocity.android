package com.expedia.performance.analytics.collector.p136v2.api;

import com.expedia.performance.analytics.collector.p136v2.model.DataStreamCollectorRequestV2;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* compiled from: DataStreamCollectorApiV2.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/performance/analytics/collector/v2/api/DataStreamCollectorApiV2;", "", "collectNativePerformanceMetricsV2", "Lretrofit2/Call;", "Lokhttp3/ResponseBody;", "body", "Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorRequestV2;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface DataStreamCollectorApiV2 {
    @POST("cl/data/native_performance_v2")
    @NotNull
    Call<ResponseBody> collectNativePerformanceMetricsV2(@Body @NotNull DataStreamCollectorRequestV2 body);
}
