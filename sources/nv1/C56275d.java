package nv1;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import fu1.InterfaceC28019b;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nt1.InterfaceC56023b;
import org.jetbrains.annotations.NotNull;
import ov1.InterfaceC58411a;
import pt1.InterfaceC60965h;
import qt1.InterfaceC63069b;
import qt1.InterfaceC63071d;
import re.C65047uk;
import re.CreditCardInactivityAndTimeout;

/* compiled from: CreditCardApplicationViewModel.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\"\u001a\u0004\u0018\u00010\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010'\u001a\u0004\u0018\u00010#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R \u00102\u001a\b\u0012\u0004\u0012\u00020)0-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u001f\u001a\u0004\b5\u00106R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b9\u0010:¨\u0006;"}, m122960d2 = {"Lnv1/d;", "Lov1/a;", "Landroidx/lifecycle/d1;", "Lnt1/b;", "handlersFactory", "Lre/oo;", "inactivityAndTimeout", "Lre/uk;", "loadingDialog", "<init>", "(Lnt1/b;Lre/oo;Lre/uk;)V", "Lfu1/b;", "event", "", "s", "(Lfu1/b;)V", "onCleared", "()V", "z3", "s3", "r3", "d", "Lnt1/b;", "getHandlersFactory", "()Lnt1/b;", "e", "Lre/oo;", "t3", "()Lre/oo;", "Lqt1/b;", PhoneLaunchActivity.TAG, "Lkotlin/Lazy;", "w3", "()Lqt1/b;", "sessionTimeoutHandler", "Lpt1/h;", "g", "v3", "()Lpt1/h;", "loadingTimeoutHandler", "Law3/e0;", "", "h", "Law3/e0;", "_submitLoadingState", "Law3/s0;", "i", "Law3/s0;", "getSubmitLoadingState", "()Law3/s0;", "submitLoadingState", "Lqt1/d;", "j", "getTextFormatter", "()Lqt1/d;", "textFormatter", "Lre/uk;", "u3", "()Lre/uk;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nv1.d */
/* loaded from: classes18.dex */
public class C56275d extends AbstractC4086d1 implements InterfaceC58411a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC56023b handlersFactory;

    /* renamed from: e, reason: from kotlin metadata */
    public final CreditCardInactivityAndTimeout inactivityAndTimeout;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy sessionTimeoutHandler;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy loadingTimeoutHandler;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _submitLoadingState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> submitLoadingState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy textFormatter;

    public /* synthetic */ C56275d(InterfaceC56023b interfaceC56023b, CreditCardInactivityAndTimeout creditCardInactivityAndTimeout, C65047uk c65047uk, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC56023b, creditCardInactivityAndTimeout, (i14 & 4) != 0 ? null : c65047uk);
    }

    /* renamed from: A3 */
    public static final InterfaceC63071d m175367A3(C56275d c56275d) {
        return c56275d.handlersFactory.mo174819e();
    }

    /* renamed from: x3 */
    public static final InterfaceC60965h m175371x3(C56275d c56275d) {
        InterfaceC56023b interfaceC56023b = c56275d.handlersFactory;
        c56275d.m175376u3();
        return interfaceC56023b.mo174817c(null);
    }

    /* renamed from: y3 */
    public static final InterfaceC63069b m175372y3(C56275d c56275d) {
        return c56275d.handlersFactory.mo174815a(c56275d.getInactivityAndTimeout());
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        m175374s3();
        m175373r3();
    }

    /* renamed from: r3 */
    public final void m175373r3() {
        InterfaceC60965h interfaceC60965hM175377v3 = m175377v3();
        if (interfaceC60965hM175377v3 != null) {
            interfaceC60965hM175377v3.cancelTimer();
        }
    }

    /* renamed from: s */
    public void mo167032s(@NotNull InterfaceC28019b event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    /* renamed from: s3 */
    public final void m175374s3() {
        InterfaceC63069b interfaceC63069bM175378w3 = m175378w3();
        if (interfaceC63069bM175378w3 != null) {
            interfaceC63069bM175378w3.cancelTimer();
        }
    }

    /* renamed from: t3, reason: from getter */
    public CreditCardInactivityAndTimeout getInactivityAndTimeout() {
        return this.inactivityAndTimeout;
    }

    /* renamed from: u3 */
    public C65047uk m175376u3() {
        return null;
    }

    /* renamed from: v3 */
    public final InterfaceC60965h m175377v3() {
        return (InterfaceC60965h) this.loadingTimeoutHandler.getValue();
    }

    /* renamed from: w3 */
    public InterfaceC63069b m175378w3() {
        return (InterfaceC63069b) this.sessionTimeoutHandler.getValue();
    }

    /* renamed from: z3 */
    public final void m175379z3() {
        InterfaceC63069b interfaceC63069bM175378w3 = m175378w3();
        if (interfaceC63069bM175378w3 != null) {
            InterfaceC63069b.a.m196304a(interfaceC63069bM175378w3, 0L, 1, null);
        }
    }

    public C56275d(@NotNull InterfaceC56023b handlersFactory, CreditCardInactivityAndTimeout creditCardInactivityAndTimeout, C65047uk c65047uk) {
        Intrinsics.checkNotNullParameter(handlersFactory, "handlersFactory");
        this.handlersFactory = handlersFactory;
        this.inactivityAndTimeout = creditCardInactivityAndTimeout;
        this.sessionTimeoutHandler = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: nv1.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C56275d.m175372y3(this.f223172d);
            }
        });
        this.loadingTimeoutHandler = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: nv1.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C56275d.m175371x3(this.f223173d);
            }
        });
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._submitLoadingState = interfaceC5597e0M25784a;
        this.submitLoadingState = C5608k.m25678b(interfaceC5597e0M25784a);
        this.textFormatter = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: nv1.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C56275d.m175367A3(this.f223174d);
            }
        });
        m175379z3();
    }
}
