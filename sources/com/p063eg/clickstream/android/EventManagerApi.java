package com.p063eg.clickstream.android;

import com.google.gson.AbstractC19433k;
import com.p063eg.clickstream.debugger.EventValidationResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* compiled from: EventManagerApi.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m122960d2 = {"Lcom/eg/clickstream/android/EventManagerApi;", "", "Lcom/google/gson/k;", "eventBody", "Lretrofit2/Response;", "Lcom/eg/clickstream/debugger/EventValidationResult;", "validateEvent", "(Lcom/google/gson/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public interface EventManagerApi {
    @POST("/api/v1/event-validator/validate")
    Object validateEvent(@Body @NotNull AbstractC19433k abstractC19433k, @NotNull Continuation<? super Response<EventValidationResult>> continuation);
}
