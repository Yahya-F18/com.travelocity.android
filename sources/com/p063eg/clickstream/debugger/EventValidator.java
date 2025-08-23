package com.p063eg.clickstream.debugger;

import aw3.InterfaceC5625s0;
import com.google.gson.AbstractC19433k;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventValidator.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m122960d2 = {"Lcom/eg/clickstream/debugger/EventValidator;", "", "Lcom/google/gson/k;", "event", "", "validate", "(Lcom/google/gson/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/s0;", "", "Lcom/eg/clickstream/debugger/ValidatedEvent;", "getValidatedEvents", "()Law3/s0;", "validatedEvents", "", "getEventCountMax", "()I", "eventCountMax", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public interface EventValidator {
    Object clearAll(@NotNull Continuation<? super Unit> continuation);

    int getEventCountMax();

    @NotNull
    InterfaceC5625s0<List<ValidatedEvent>> getValidatedEvents();

    Object validate(@NotNull AbstractC19433k abstractC19433k, @NotNull Continuation<? super Unit> continuation);
}
