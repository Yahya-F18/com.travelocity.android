package com.expedia.creditcard.utils;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qt1.InterfaceC63068a;
import re.CreditCardInactivityAndTimeout;

/* compiled from: CreditCardApplicationSessionTimeoutHandler.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u000fJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u000fJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010#R\"\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010)\u001a\u0004\b*\u0010+R \u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b,\u0010+R \u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b-\u0010+R \u0010.\u001a\b\u0012\u0004\u0012\u00020&0(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+¨\u00060"}, m122960d2 = {"Lcom/expedia/creditcard/utils/CreditCardApplicationSessionTimeoutHandler;", "Lqt1/a;", "Lcom/expedia/creditcard/utils/CreditCardTimerFormatter;", "timerFormatter", "Lcom/expedia/creditcard/utils/CreditCardTimer;", "timer", "<init>", "(Lcom/expedia/creditcard/utils/CreditCardTimerFormatter;Lcom/expedia/creditcard/utils/CreditCardTimer;)V", "", "timeLeftMs", "timeoutTimeMs", "", "onTimerTick", "(JJ)V", "onTimerFinish", "()V", "", "value", "toggleInactiveState", "(Z)V", "toggleTimeoutState", "updateTimerState", "(J)V", "Lre/oo;", "data", "initSession", "(Lre/oo;)V", "onSessionStart", "onSessionRestart", "onSessionTimeout", "onSessionTerminate", "Lcom/expedia/creditcard/utils/CreditCardTimerFormatter;", "Lcom/expedia/creditcard/utils/CreditCardTimer;", "Law3/e0;", "_data", "Law3/e0;", "_isTimeoutState", "_isInactiveState", "", "_timeoutTimerState", "Law3/s0;", "Law3/s0;", "getData", "()Law3/s0;", "isTimeoutState", "isInactiveState", "timeoutTimerState", "getTimeoutTimerState", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardApplicationSessionTimeoutHandler implements InterfaceC63068a {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<CreditCardInactivityAndTimeout> _data;

    @NotNull
    private final InterfaceC5597e0<Boolean> _isInactiveState;

    @NotNull
    private final InterfaceC5597e0<Boolean> _isTimeoutState;

    @NotNull
    private final InterfaceC5597e0<String> _timeoutTimerState;

    @NotNull
    private final InterfaceC5625s0<CreditCardInactivityAndTimeout> data;

    @NotNull
    private final InterfaceC5625s0<Boolean> isInactiveState;

    @NotNull
    private final InterfaceC5625s0<Boolean> isTimeoutState;

    @NotNull
    private final InterfaceC5625s0<String> timeoutTimerState;

    @NotNull
    private final CreditCardTimer timer;

    @NotNull
    private final CreditCardTimerFormatter timerFormatter;

    public CreditCardApplicationSessionTimeoutHandler(@NotNull CreditCardTimerFormatter timerFormatter, @NotNull CreditCardTimer timer) {
        Intrinsics.checkNotNullParameter(timerFormatter, "timerFormatter");
        Intrinsics.checkNotNullParameter(timer, "timer");
        this.timerFormatter = timerFormatter;
        this.timer = timer;
        InterfaceC5597e0<CreditCardInactivityAndTimeout> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._data = interfaceC5597e0M25784a;
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(bool);
        this._isTimeoutState = interfaceC5597e0M25784a2;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(bool);
        this._isInactiveState = interfaceC5597e0M25784a3;
        InterfaceC5597e0<String> interfaceC5597e0M25784a4 = C5629u0.m25784a("");
        this._timeoutTimerState = interfaceC5597e0M25784a4;
        this.data = C5608k.m25678b(interfaceC5597e0M25784a);
        this.isTimeoutState = C5608k.m25678b(interfaceC5597e0M25784a2);
        this.isInactiveState = C5608k.m25678b(interfaceC5597e0M25784a3);
        this.timeoutTimerState = C5608k.m25678b(interfaceC5597e0M25784a4);
    }

    private final void initSession(CreditCardInactivityAndTimeout data) {
        this._data.setValue(data);
        int inactivityWarningSeconds = data.getInactivityWarningSeconds();
        long j14 = (inactivityWarningSeconds + r9) * 1000;
        final long expiringSessionTimerSeconds = data.getExpiringSessionTimerSeconds() * 1000;
        this.timer.initTimer(1000L, j14, new CreditCardTimerListener() { // from class: com.expedia.creditcard.utils.CreditCardApplicationSessionTimeoutHandler$initSession$timerListener$1
            @Override // com.expedia.creditcard.utils.CreditCardTimerListener
            public void onFinish() {
                this.this$0.onTimerFinish();
            }

            @Override // com.expedia.creditcard.utils.CreditCardTimerListener
            public void onTick(long timeLeftMs) {
                this.this$0.onTimerTick(timeLeftMs, expiringSessionTimerSeconds);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTimerFinish() {
        onSessionTimeout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTimerTick(long timeLeftMs, long timeoutTimeMs) {
        if (timeLeftMs <= timeoutTimeMs && !this._isInactiveState.getValue().booleanValue()) {
            toggleInactiveState(true);
        }
        if (this._isInactiveState.getValue().booleanValue()) {
            updateTimerState(timeLeftMs);
        }
    }

    private final void toggleInactiveState(boolean value) {
        this._isInactiveState.setValue(Boolean.valueOf(value));
    }

    private final void toggleTimeoutState(boolean value) {
        this._isTimeoutState.setValue(Boolean.valueOf(value));
    }

    private final void updateTimerState(long value) {
        this._timeoutTimerState.setValue(this.timerFormatter.format(value));
    }

    @Override // qt1.InterfaceC63068a
    @NotNull
    public InterfaceC5625s0<CreditCardInactivityAndTimeout> getData() {
        return this.data;
    }

    @Override // qt1.InterfaceC63068a
    @NotNull
    public InterfaceC5625s0<String> getTimeoutTimerState() {
        return this.timeoutTimerState;
    }

    @Override // qt1.InterfaceC63068a
    @NotNull
    public InterfaceC5625s0<Boolean> isInactiveState() {
        return this.isInactiveState;
    }

    @Override // qt1.InterfaceC63068a
    @NotNull
    public InterfaceC5625s0<Boolean> isTimeoutState() {
        return this.isTimeoutState;
    }

    @Override // qt1.InterfaceC63068a
    public void onSessionRestart() {
        toggleInactiveState(false);
        toggleTimeoutState(false);
        this.timer.resetTimer();
    }

    @Override // qt1.InterfaceC63068a
    public void onSessionStart(@NotNull CreditCardInactivityAndTimeout data) {
        Intrinsics.checkNotNullParameter(data, "data");
        toggleInactiveState(false);
        toggleTimeoutState(false);
        this.timer.cancelTimer();
        initSession(data);
        this.timer.startTimer();
    }

    @Override // qt1.InterfaceC63068a
    public void onSessionTerminate() {
        toggleInactiveState(false);
        toggleTimeoutState(false);
        this.timer.cancelTimer();
    }

    public void onSessionTimeout() {
        toggleInactiveState(false);
        toggleTimeoutState(true);
        this.timer.cancelTimer();
    }
}
