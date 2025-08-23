package com.expedia.bookings.hmac;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.salesforce.marketingcloud.config.C20116a;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: ServerDateClient.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/hmac/ServerDateClient;", "", C20116a.f68531i, "", "<init>", "(Ljava/lang/String;)V", "getResponse", "Lokhttp3/Response;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ServerDateClient {

    @NotNull
    private final String endpoint;

    public ServerDateClient(@NotNull String endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.endpoint = endpoint;
    }

    @NotNull
    public final Response getResponse() throws IllegalStateException, IOException, IllegalArgumentException {
        return FirebasePerfOkHttpClient.execute(new OkHttpClient.Builder().callTimeout(3L, TimeUnit.SECONDS).build().newCall(new Request.Builder().url(this.endpoint).head().build()));
    }
}
