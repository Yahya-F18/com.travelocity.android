package com.expedia.performance.rum.exception;

import au3.C5427b;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.performance.rum.utils.RumPerformanceTrackerErrorLoggerEvent;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84091l0;

/* compiled from: RumPerformanceTrackerProviderExceptionHandler.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/performance/rum/exception/RumPerformanceTrackerProviderExceptionHandler;", "Lxv3/l0;", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lmr3/a;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "Lmr3/a;", "Lxv3/l0$b;", Element.JSON_PROPERTY_KEY, "Lxv3/l0$b;", "getKey", "()Lxv3/l0$b;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class RumPerformanceTrackerProviderExceptionHandler implements InterfaceC84091l0 {

    @NotNull
    private final InterfaceC84091l0.Companion key;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> systemEventLogger;

    public RumPerformanceTrackerProviderExceptionHandler(@NotNull InterfaceC53109a<SystemEventLogger> systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.systemEventLogger = systemEventLogger;
        this.key = InterfaceC84091l0.INSTANCE;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r14, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) InterfaceC84091l0.a.m264645a(this, r14, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.Key<E> key) {
        return (E) InterfaceC84091l0.a.m264646b(this, key);
    }

    @Override // xv3.InterfaceC84091l0
    public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exception, "exception");
        SystemEventLogger systemEventLogger = this.systemEventLogger.get();
        if (systemEventLogger != null) {
            SystemEventLogger.DefaultImpls.log$default(systemEventLogger, RumPerformanceTrackerErrorLoggerEvent.INSTANCE, C41076s.m123584f(TuplesKt.m122991a("Message", "[RumPerformanceTracker]: An error occurred: " + C5427b.m25158c(exception))), null, 4, null);
        }
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.Key<?> key) {
        return InterfaceC84091l0.a.m264647c(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return InterfaceC84091l0.a.m264648d(this, coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public InterfaceC84091l0.Companion getKey() {
        return this.key;
    }
}
