package com.expedia.performance.analytics.collector.p134v1.api;

import com.expedia.performance.analytics.collector.p134v1.model.DataStreamCollectorRequest;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* compiled from: DataStreamCollectorApi.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/performance/analytics/collector/v1/api/DataStreamCollectorApi;", "", "collectNativePerformanceMetrics", "Lretrofit2/Call;", "Lokhttp3/ResponseBody;", "body", "Lcom/expedia/performance/analytics/collector/v1/model/DataStreamCollectorRequest;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface DataStreamCollectorApi {
    @POST("cl/data/native_performance")
    @NotNull
    Call<ResponseBody> collectNativePerformanceMetrics(@Body @NotNull DataStreamCollectorRequest body);
}
