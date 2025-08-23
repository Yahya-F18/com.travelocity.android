package com.expedia.bookings.deviceRegistry;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: PushTokenService.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/deviceRegistry/PushTokenService;", "", "fetchToken", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteToken", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface PushTokenService {
    Object deleteToken(@NotNull Continuation<? super Unit> continuation);

    Object fetchToken(@NotNull Continuation<? super String> continuation);
}
