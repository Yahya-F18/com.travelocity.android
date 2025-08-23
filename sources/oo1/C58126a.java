package oo1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import jm1.ValidationError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import mo1.AbstractC52655i;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p513pi.PaymentInstrumentMessagingCard;
import p658v0.C76975c;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;

/* compiled from: PayPalPaymentForm.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Loo1/a;", "Lmo1/i;", "Lpi/y3$a;", "payPalContent", "<init>", "(Lpi/y3$a;)V", "", "Ljm1/b2;", "k", "()Ljava/util/List;", "Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "g", "Lpi/y3$a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo1.a */
/* loaded from: classes18.dex */
public final class C58126a extends AbstractC52655i {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final PaymentInstrumentMessagingCard.Content payPalContent;

    /* compiled from: PayPalPaymentForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oo1.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {
        public a() {
        }

        /* renamed from: a */
        public final void m181857a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1891439617, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.fop.paypal.PayPalPaymentForm.Content.<anonymous> (PayPalPaymentForm.kt:38)");
            }
            String primary = C58126a.this.payPalContent.getPrimary();
            if (primary != null) {
                C18465v0.m46468a(primary, new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7348k(C3519q2.m15206a(Modifier.INSTANCE, "PayPalText"), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m181857a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C58126a(@NotNull PaymentInstrumentMessagingCard.Content payPalContent) {
        super(true, null, 2, null);
        Intrinsics.checkNotNullParameter(payPalContent, "payPalContent");
        this.payPalContent = payPalContent;
    }

    @Override // mo1.AbstractC52655i
    /* renamed from: a */
    public void mo165393a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(787894222);
        if (C3049b.m12463J()) {
            C3049b.m12472S(787894222, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.fop.paypal.PayPalPaymentForm.Content (PayPalPaymentForm.kt:25)");
        }
        super.mo165393a(modifier, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-1891439617, true, new a(), interfaceC3048a, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "PayPalPaymentForm"), null, interfaceC3048a, EGDSCardAttributes.f272704i, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // mo1.AbstractC52655i
    @NotNull
    /* renamed from: k */
    public List<ValidationError> mo165394k() {
        return C41063f.m123527n();
    }
}
