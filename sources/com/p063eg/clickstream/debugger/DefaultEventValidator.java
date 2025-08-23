package com.p063eg.clickstream.debugger;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.p063eg.clickstream.android.EventManagerApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventValidator.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R&\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00130\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, m122960d2 = {"Lcom/eg/clickstream/debugger/DefaultEventValidator;", "Lcom/eg/clickstream/debugger/EventValidator;", "Lcom/eg/clickstream/android/EventManagerApi;", "api", "<init>", "(Lcom/eg/clickstream/android/EventManagerApi;)V", "Lcom/eg/clickstream/debugger/ValidatedEvent;", "result", "", "addEventToValidatedEventsList", "(Lcom/eg/clickstream/debugger/ValidatedEvent;)V", "Lcom/google/gson/k;", "event", "validate", "(Lcom/google/gson/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/eg/clickstream/android/EventManagerApi;", "Law3/e0;", "", "_validatedEvents", "Law3/e0;", "Law3/s0;", "validatedEvents", "Law3/s0;", "getValidatedEvents", "()Law3/s0;", "", "eventCountMax", "I", "getEventCountMax", "()I", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes13.dex */
public final class DefaultEventValidator implements EventValidator {

    @NotNull
    private final InterfaceC5597e0<List<ValidatedEvent>> _validatedEvents;

    @NotNull
    private final EventManagerApi api;
    private final int eventCountMax;

    @NotNull
    private final InterfaceC5625s0<List<ValidatedEvent>> validatedEvents;

    /* compiled from: EventValidator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.clickstream.debugger.DefaultEventValidator", m123675f = "EventValidator.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "validate")
    /* renamed from: com.eg.clickstream.debugger.DefaultEventValidator$validate$1 */
    public static final class C89791 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C89791(Continuation<? super C89791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultEventValidator.this.validate(null, this);
        }
    }

    public DefaultEventValidator(@NotNull EventManagerApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
        InterfaceC5597e0<List<ValidatedEvent>> interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
        this._validatedEvents = interfaceC5597e0M25784a;
        this.validatedEvents = C5608k.m25678b(interfaceC5597e0M25784a);
        this.eventCountMax = 50;
    }

    private final void addEventToValidatedEventsList(ValidatedEvent result) {
        List<ValidatedEvent> value;
        List listM123516c;
        if (result != null) {
            InterfaceC5597e0<List<ValidatedEvent>> interfaceC5597e0 = this._validatedEvents;
            do {
                value = interfaceC5597e0.getValue();
                listM123516c = C41062e.m123516c();
                listM123516c.add(result);
                listM123516c.addAll(value);
            } while (!interfaceC5597e0.compareAndSet(value, CollectionsKt.m123336i1(C41062e.m123514a(listM123516c), getEventCountMax())));
        }
    }

    @Override // com.p063eg.clickstream.debugger.EventValidator
    public Object clearAll(@NotNull Continuation<? super Unit> continuation) {
        this._validatedEvents.setValue(C41063f.m123527n());
        return Unit.f159932a;
    }

    @Override // com.p063eg.clickstream.debugger.EventValidator
    public int getEventCountMax() {
        return this.eventCountMax;
    }

    @Override // com.p063eg.clickstream.debugger.EventValidator
    @NotNull
    public InterfaceC5625s0<List<ValidatedEvent>> getValidatedEvents() {
        return this.validatedEvents;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.p063eg.clickstream.debugger.EventValidator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object validate(@org.jetbrains.annotations.NotNull com.google.gson.AbstractC19433k r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.debugger.DefaultEventValidator.validate(com.google.gson.k, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
