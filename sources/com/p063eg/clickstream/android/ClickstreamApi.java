package com.p063eg.clickstream.android;

import com.google.gson.AbstractC19433k;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* compiled from: ClickstreamApi.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0013\b\u0001\u0010\u0005\u001a\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00040\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, m122960d2 = {"Lcom/eg/clickstream/android/ClickstreamApi;", "", "", "Lcom/google/gson/k;", "Lkotlin/jvm/JvmSuppressWildcards;", "eventBody", "Lretrofit2/Response;", "", "postEvent", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public interface ClickstreamApi {
    @POST("/egcs/v2/collect")
    Object postEvent(@Body @NotNull List<AbstractC19433k> list, @NotNull Continuation<? super Response<Unit>> continuation);
}
