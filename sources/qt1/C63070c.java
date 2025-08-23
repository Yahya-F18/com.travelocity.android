package qt1;

import android.os.CountDownTimer;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import lt1.C45276i;
import org.jetbrains.annotations.NotNull;
import rt1.AbstractC65965b;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: SessionTimeoutHandler.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0018R \u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u0016\u0010'\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020 0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R \u0010*\u001a\b\u0012\u0004\u0012\u00020 0\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010\u001c\u001a\u0004\b%\u0010\u001eR\u001a\u0010.\u001a\u00020+8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b#\u0010,\u001a\u0004\b)\u0010-¨\u0006/"}, m122960d2 = {"Lqt1/c;", "Lrt1/b;", "Lqt1/b;", "", "startCountDownTimerFromInSeconds", "expiringSessionTimerSeconds", "<init>", "(II)V", "", "delayDuration", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V", "cancelTimer", "()V", "k", PhoneLaunchActivity.TAG, "I", "getStartCountDownTimerFromInSeconds", "()I", "g", "m", "Law3/e0;", "h", "Law3/e0;", "_timerState", "Law3/s0;", "i", "Law3/s0;", "getTimerState", "()Law3/s0;", "timerState", "", "j", "_warningState", "o", "warningState", "l", "Z", "warningDirty", "_expiredState", "n", "expiredState", "Landroid/os/CountDownTimer;", "Landroid/os/CountDownTimer;", "()Landroid/os/CountDownTimer;", "timer", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qt1.c */
/* loaded from: classes18.dex */
public final class C63070c extends AbstractC65965b implements InterfaceC63069b {

    /* renamed from: f, reason: from kotlin metadata */
    public final int startCountDownTimerFromInSeconds;

    /* renamed from: g, reason: from kotlin metadata */
    public final int expiringSessionTimerSeconds;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Long> _timerState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Long> timerState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _warningState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> warningState;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean warningDirty;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _expiredState;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> expiredState;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final CountDownTimer timer;

    /* compiled from: SessionTimeoutHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.domain.handlers.common.SessionTimeoutHandler$startNewTimer$1", m123675f = "SessionTimeoutHandler.kt", m123676l = {Constants.MERCH_WEB_VIEW_REQUEST_CODE}, m123677m = "invokeSuspend")
    /* renamed from: qt1.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f251657d;

        /* renamed from: e */
        public final /* synthetic */ long f251658e;

        /* renamed from: f */
        public final /* synthetic */ C63070c f251659f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j14, C63070c c63070c, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f251658e = j14;
            this.f251659f = c63070c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f251658e, this.f251659f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f251657d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                long j14 = this.f251658e;
                this.f251657d = 1;
                if (C84143y0.m264760b(j14, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f251659f.getTimer().start();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SessionTimeoutHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"qt1/c$b", "Landroid/os/CountDownTimer;", "", "onFinish", "()V", "", "millisUntilFinished", "onTick", "(J)V", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qt1.c$b */
    public static final class b extends CountDownTimer {
        public b(long j14, long j15) {
            super(j14, j15);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            C63070c.this.m196309k();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            if (C45276i.m142995a(millisUntilFinished, C63070c.this.getExpiringSessionTimerSeconds()) && !C63070c.this.warningDirty) {
                C63070c.this._warningState.setValue(Boolean.TRUE);
                C63070c.this.warningDirty = true;
            }
            if (C63070c.this.m196313o().getValue().booleanValue()) {
                C63070c.this._timerState.setValue(Long.valueOf(millisUntilFinished));
            }
        }
    }

    public C63070c(int i14, int i15) {
        super(i14);
        this.startCountDownTimerFromInSeconds = i14;
        this.expiringSessionTimerSeconds = i15;
        InterfaceC5597e0<Long> interfaceC5597e0M25784a = C5629u0.m25784a(Long.valueOf(getInitialTime()));
        this._timerState = interfaceC5597e0M25784a;
        this.timerState = C5608k.m25678b(interfaceC5597e0M25784a);
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(bool);
        this._warningState = interfaceC5597e0M25784a2;
        this.warningState = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(bool);
        this._expiredState = interfaceC5597e0M25784a3;
        this.expiredState = C5608k.m25678b(interfaceC5597e0M25784a3);
        this.timer = new b(getInitialTime(), getCountDownInterval());
    }

    @Override // qt1.InterfaceC63069b
    /* renamed from: a */
    public void mo196303a(long delayDuration) {
        if (m196310l().getValue().booleanValue()) {
            return;
        }
        m207017f(C84086k.m264625d(getCoroutineScope(), null, null, new a(delayDuration, this, null), 3, null));
    }

    @Override // rt1.InterfaceC65966c
    public void cancelTimer() {
        this.warningDirty = false;
        this._warningState.setValue(Boolean.FALSE);
        InterfaceC84046b2 timerJob = getTimerJob();
        if (timerJob != null) {
            InterfaceC84046b2.a.m264439a(timerJob, null, 1, null);
        }
        getTimer().cancel();
    }

    /* renamed from: k */
    public void m196309k() {
        cancelTimer();
        this._expiredState.setValue(Boolean.TRUE);
    }

    @NotNull
    /* renamed from: l */
    public InterfaceC5625s0<Boolean> m196310l() {
        return this.expiredState;
    }

    /* renamed from: m, reason: from getter */
    public int getExpiringSessionTimerSeconds() {
        return this.expiringSessionTimerSeconds;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public CountDownTimer getTimer() {
        return this.timer;
    }

    @NotNull
    /* renamed from: o */
    public InterfaceC5625s0<Boolean> m196313o() {
        return this.warningState;
    }
}
