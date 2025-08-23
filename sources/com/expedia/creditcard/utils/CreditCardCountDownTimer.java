package com.expedia.creditcard.utils;

import android.os.CountDownTimer;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardCountDownTimer.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016J \u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007R&\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/creditcard/utils/CreditCardCountDownTimer;", "Lcom/expedia/creditcard/utils/CreditCardTimer;", "<init>", "()V", "timer", "Landroid/os/CountDownTimer;", "getTimer$annotations", "getTimer", "()Landroid/os/CountDownTimer;", "setTimer", "(Landroid/os/CountDownTimer;)V", "initTimer", "", "intervalMs", "", "timeMs", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/creditcard/utils/CreditCardTimerListener;", "startTimer", "cancelTimer", "resetTimer", "createCountDownTimer", "countDownIntervalMs", "countDownTimeMs", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardCountDownTimer implements CreditCardTimer {
    public static final int $stable = 8;
    private CountDownTimer timer;

    @Override // com.expedia.creditcard.utils.CreditCardTimer
    public void cancelTimer() {
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @NotNull
    public final CountDownTimer createCountDownTimer(long countDownIntervalMs, long countDownTimeMs, @NotNull final CreditCardTimerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new CountDownTimer(countDownTimeMs, countDownIntervalMs) { // from class: com.expedia.creditcard.utils.CreditCardCountDownTimer.createCountDownTimer.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
                listener.onFinish();
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                listener.onTick(millisUntilFinished);
            }
        };
    }

    public final CountDownTimer getTimer() {
        return this.timer;
    }

    @Override // com.expedia.creditcard.utils.CreditCardTimer
    public void initTimer(long intervalMs, long timeMs, @NotNull CreditCardTimerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.timer = createCountDownTimer(intervalMs, timeMs, listener);
    }

    @Override // com.expedia.creditcard.utils.CreditCardTimer
    public void resetTimer() {
        cancelTimer();
        startTimer();
    }

    public final void setTimer(CountDownTimer countDownTimer) {
        this.timer = countDownTimer;
    }

    @Override // com.expedia.creditcard.utils.CreditCardTimer
    public void startTimer() {
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            countDownTimer.start();
        }
    }

    public static /* synthetic */ void getTimer$annotations() {
    }
}
