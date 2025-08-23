package qt1;

import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import re.CreditCardInactivityAndTimeout;

/* compiled from: CreditCardSessionTimeoutHandler.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bR\u001c\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\f¨\u0006\u0013"}, m122960d2 = {"Lqt1/a;", "", "Lre/oo;", "data", "", "onSessionStart", "(Lre/oo;)V", "onSessionRestart", "()V", "onSessionTerminate", "Law3/s0;", "getData", "()Law3/s0;", "", "isTimeoutState", "isInactiveState", "", "getTimeoutTimerState", "timeoutTimerState", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qt1.a */
/* loaded from: classes18.dex */
public interface InterfaceC63068a {
    @NotNull
    InterfaceC5625s0<CreditCardInactivityAndTimeout> getData();

    @NotNull
    InterfaceC5625s0<String> getTimeoutTimerState();

    @NotNull
    InterfaceC5625s0<Boolean> isInactiveState();

    @NotNull
    InterfaceC5625s0<Boolean> isTimeoutState();

    void onSessionRestart();

    void onSessionStart(@NotNull CreditCardInactivityAndTimeout data);

    void onSessionTerminate();
}
