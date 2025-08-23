package com.expedia.bookings.trace.services;

import com.expedia.bookings.trace.data.DebugTraceToken;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.GET;
import ws3.AbstractC80849q;

/* compiled from: ServerDebugTracingApi.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/trace/services/ServerDebugTracingApi;", "", "Lws3/q;", "Lcom/expedia/bookings/trace/data/DebugTraceToken;", "getDebugTraceToken", "()Lws3/q;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ServerDebugTracingApi {
    @GET("api/v1/debug-trace-token/")
    @NotNull
    AbstractC80849q<DebugTraceToken> getDebugTraceToken();
}
