package no1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import jm1.ValidationError;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import mo1.AbstractC52655i;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p513pi.AffirmCheckoutDetails;
import p513pi.PaymentAffirmDetailsMessageCard;
import p662v4.C77246a;

/* compiled from: AffirmPaymentForm.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lno1/a;", "Lmo1/i;", "Lpi/c0$a;", "content", "Lpi/a;", "affirmDetails", "<init>", "(Lpi/c0$a;Lpi/a;)V", "", "Ljm1/b2;", "k", "()Ljava/util/List;", "Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "g", "Lpi/c0$a;", "getContent", "()Lpi/c0$a;", "h", "Lpi/a;", "getAffirmDetails", "()Lpi/a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: no1.a */
/* loaded from: classes18.dex */
public final class C55739a extends AbstractC52655i {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final PaymentAffirmDetailsMessageCard.Content content;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AffirmCheckoutDetails affirmDetails;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55739a(@NotNull PaymentAffirmDetailsMessageCard.Content content, @NotNull AffirmCheckoutDetails affirmDetails) {
        super(true, null, 2, null);
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(affirmDetails, "affirmDetails");
        this.content = content;
        this.affirmDetails = affirmDetails;
    }

    @Override // mo1.AbstractC52655i
    /* renamed from: a */
    public void mo165393a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(245264062);
        if (C3049b.m12463J()) {
            C3049b.m12472S(245264062, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.fop.affirm.AffirmPaymentForm.Content (AffirmPaymentForm.kt:30)");
        }
        super.mo165393a(modifier, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        C55741c.m173913b(modifier, (AffirmPromotionalMessagingProcessedData) C77246a.m242494b(C55752n.f220955a.m173940c(this.affirmDetails), null, null, null, null, interfaceC3048a, 48, 14).getValue(), this.content, this.affirmDetails, interfaceC3048a, i14 & 14, 0);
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
