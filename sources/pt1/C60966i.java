package pt1;

import android.os.CountDownTimer;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import rt1.AbstractC65965b;
import xv3.InterfaceC84046b2;

/* compiled from: SubmitLoadingHandler.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001d\u001a\u00020\u00198\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lpt1/i;", "Lrt1/b;", "Lpt1/h;", "", "startCountDownTimerFromInSeconds", "<init>", "(I)V", "", "cancelTimer", "()V", "g", PhoneLaunchActivity.TAG, "I", "getStartCountDownTimerFromInSeconds", "()I", "Law3/e0;", "", "Law3/e0;", "_timeoutState", "Law3/s0;", "h", "Law3/s0;", "getTimeoutState", "()Law3/s0;", "timeoutState", "Landroid/os/CountDownTimer;", "i", "Landroid/os/CountDownTimer;", "()Landroid/os/CountDownTimer;", "timer", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pt1.i */
/* loaded from: classes18.dex */
public final class C60966i extends AbstractC65965b implements InterfaceC60965h {

    /* renamed from: f, reason: from kotlin metadata */
    public final int startCountDownTimerFromInSeconds;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _timeoutState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> timeoutState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CountDownTimer timer;

    public C60966i(int i14) {
        super(i14);
        this.startCountDownTimerFromInSeconds = i14;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._timeoutState = interfaceC5597e0M25784a;
        this.timeoutState = C5608k.m25678b(interfaceC5597e0M25784a);
        this.timer = new a(getInitialTime(), getCountDownInterval());
    }

    @Override // rt1.InterfaceC65966c
    public void cancelTimer() {
        InterfaceC84046b2 timerJob = getTimerJob();
        if (timerJob != null) {
            InterfaceC84046b2.a.m264439a(timerJob, null, 1, null);
        }
        getTimer().cancel();
        this._timeoutState.setValue(Boolean.FALSE);
    }

    /* renamed from: g */
    public void m190415g() {
        cancelTimer();
        this._timeoutState.setValue(Boolean.TRUE);
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public CountDownTimer getTimer() {
        return this.timer;
    }

    /* compiled from: SubmitLoadingHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"pt1/i$a", "Landroid/os/CountDownTimer;", "", "onFinish", "()V", "", "millisUntilFinished", "onTick", "(J)V", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pt1.i$a */
    public static final class a extends CountDownTimer {
        public a(long j14, long j15) {
            super(j14, j15);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            C60966i.this.m190415g();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
        }
    }
}
