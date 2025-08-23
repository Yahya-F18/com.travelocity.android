package nt1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import pt1.C60962e;
import pt1.C60966i;
import pt1.C60969l;
import pt1.InterfaceC60963f;
import pt1.InterfaceC60965h;
import pt1.InterfaceC60970m;
import qt1.C63070c;
import qt1.C63072e;
import qt1.InterfaceC63069b;
import qt1.InterfaceC63071d;
import re.CreditCardInactivityAndTimeout;
import tt1.C74131a;
import tt1.InterfaceC74132b;

/* compiled from: ApplicationHandlersFactory.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lnt1/a;", "Lnt1/b;", "<init>", "()V", "Lre/oo;", "creditCardInactivityAndTimeout", "Lqt1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lre/oo;)Lqt1/b;", "Lpt1/m;", "b", "()Lpt1/m;", "Lpt1/f;", "d", "()Lpt1/f;", "Lqt1/d;", "e", "()Lqt1/d;", "Ltt1/b;", PhoneLaunchActivity.TAG, "()Ltt1/b;", "", "startCountDownTimerFromInSeconds", "Lpt1/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Integer;)Lpt1/h;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nt1.a */
/* loaded from: classes18.dex */
public final class C56022a implements InterfaceC56023b {
    @Override // nt1.InterfaceC56023b
    /* renamed from: a */
    public InterfaceC63069b mo174815a(CreditCardInactivityAndTimeout creditCardInactivityAndTimeout) {
        if (creditCardInactivityAndTimeout != null) {
            return new C63070c(creditCardInactivityAndTimeout.getInactivityWarningSeconds() + creditCardInactivityAndTimeout.getExpiringSessionTimerSeconds(), creditCardInactivityAndTimeout.getExpiringSessionTimerSeconds());
        }
        return null;
    }

    @Override // nt1.InterfaceC56023b
    @NotNull
    /* renamed from: b */
    public InterfaceC60970m mo174816b() {
        return new C60962e();
    }

    @Override // nt1.InterfaceC56023b
    /* renamed from: c */
    public InterfaceC60965h mo174817c(Integer startCountDownTimerFromInSeconds) {
        if (startCountDownTimerFromInSeconds != null) {
            return new C60966i(startCountDownTimerFromInSeconds.intValue());
        }
        return null;
    }

    @Override // nt1.InterfaceC56023b
    @NotNull
    /* renamed from: d */
    public InterfaceC60963f mo174818d() {
        return new C60969l();
    }

    @Override // nt1.InterfaceC56023b
    @NotNull
    /* renamed from: e */
    public InterfaceC63071d mo174819e() {
        return new C63072e(m174820f());
    }

    @NotNull
    /* renamed from: f */
    public InterfaceC74132b m174820f() {
        return new C74131a();
    }
}
