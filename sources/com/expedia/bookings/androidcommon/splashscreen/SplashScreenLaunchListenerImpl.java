package com.expedia.bookings.androidcommon.splashscreen;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.bookings.utils.Constants;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: SplashScreenLaunchListener.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/splashscreen/SplashScreenLaunchListenerImpl;", "Lcom/expedia/bookings/androidcommon/splashscreen/SplashScreenLaunchListener;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "", "onSplashScreenLaunched", "()V", "Lkotlin/coroutines/CoroutineContext;", "Law3/d0;", "_splashScreenLaunched", "Law3/d0;", "Law3/i0;", "getSplashScreenLaunched", "()Law3/i0;", "splashScreenLaunched", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SplashScreenLaunchListenerImpl implements SplashScreenLaunchListener {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<Unit> _splashScreenLaunched;

    @NotNull
    private final CoroutineContext coroutineContext;

    /* compiled from: SplashScreenLaunchListener.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.splashscreen.SplashScreenLaunchListenerImpl$onSplashScreenLaunched$1", m123675f = "SplashScreenLaunchListener.kt", m123676l = {Constants.MAX_NUMBER_OF_DAYS_SELECTED}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.splashscreen.SplashScreenLaunchListenerImpl$onSplashScreenLaunched$1 */
    public static final class C105871 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C105871(Continuation<? super C105871> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SplashScreenLaunchListenerImpl.this.new C105871(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = SplashScreenLaunchListenerImpl.this._splashScreenLaunched;
                Unit unit = Unit.f159932a;
                this.label = 1;
                if (interfaceC5595d0.emit(unit, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C105871) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public SplashScreenLaunchListenerImpl(@BexDispatcher(BexDispatchers.MAIN) @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.coroutineContext = coroutineContext;
        this._splashScreenLaunched = C5609k0.m25715b(0, 0, null, 7, null);
    }

    @NotNull
    public final InterfaceC5605i0<Unit> getSplashScreenLaunched() {
        return this._splashScreenLaunched;
    }

    @Override // com.expedia.bookings.androidcommon.splashscreen.SplashScreenLaunchListener
    public void onSplashScreenLaunched() {
        C84086k.m264625d(C84107p0.m264714a(this.coroutineContext), null, null, new C105871(null), 3, null);
    }
}
