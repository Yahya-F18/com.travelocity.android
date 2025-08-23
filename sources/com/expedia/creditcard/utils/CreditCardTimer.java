package com.expedia.creditcard.utils;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardTimer.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\f"}, m122960d2 = {"Lcom/expedia/creditcard/utils/CreditCardTimer;", "", "initTimer", "", "intervalMs", "", "timeMs", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/creditcard/utils/CreditCardTimerListener;", "startTimer", "cancelTimer", "resetTimer", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CreditCardTimer {
    void cancelTimer();

    void initTimer(long intervalMs, long timeMs, @NotNull CreditCardTimerListener listener);

    void resetTimer();

    void startTimer();
}
