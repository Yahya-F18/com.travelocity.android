package ko1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p513pi.PaymentInstrumentElement;
import ug1.CardDetails;

/* compiled from: PaymentCtaData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012 \b\u0002\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJH\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022 \b\u0002\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R/\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m122960d2 = {"Lko1/c;", "", "Lpi/t3;", "paymentInstrumentElement", "", "", "paymentFormInfo", "Lug1/a;", "paymentCardDetails", "<init>", "(Lpi/t3;Ljava/util/Map;Lug1/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpi/t3;Ljava/util/Map;Lug1/a;)Lko1/c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lpi/t3;", "e", "()Lpi/t3;", "b", "Ljava/util/Map;", "d", "()Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lug1/a;", "()Lug1/a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ko1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PaymentCtaData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PaymentInstrumentElement paymentInstrumentElement;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, Map<String, String>> paymentFormInfo;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final CardDetails paymentCardDetails;

    /* JADX WARN: Multi-variable type inference failed */
    public PaymentCtaData(@NotNull PaymentInstrumentElement paymentInstrumentElement, @NotNull Map<String, ? extends Map<String, String>> paymentFormInfo, CardDetails cardDetails) {
        Intrinsics.checkNotNullParameter(paymentInstrumentElement, "paymentInstrumentElement");
        Intrinsics.checkNotNullParameter(paymentFormInfo, "paymentFormInfo");
        this.paymentInstrumentElement = paymentInstrumentElement;
        this.paymentFormInfo = paymentFormInfo;
        this.paymentCardDetails = cardDetails;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ PaymentCtaData m122878b(PaymentCtaData paymentCtaData, PaymentInstrumentElement paymentInstrumentElement, Map map, CardDetails cardDetails, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            paymentInstrumentElement = paymentCtaData.paymentInstrumentElement;
        }
        if ((i14 & 2) != 0) {
            map = paymentCtaData.paymentFormInfo;
        }
        if ((i14 & 4) != 0) {
            cardDetails = paymentCtaData.paymentCardDetails;
        }
        return paymentCtaData.m122879a(paymentInstrumentElement, map, cardDetails);
    }

    @NotNull
    /* renamed from: a */
    public final PaymentCtaData m122879a(@NotNull PaymentInstrumentElement paymentInstrumentElement, @NotNull Map<String, ? extends Map<String, String>> paymentFormInfo, CardDetails paymentCardDetails) {
        Intrinsics.checkNotNullParameter(paymentInstrumentElement, "paymentInstrumentElement");
        Intrinsics.checkNotNullParameter(paymentFormInfo, "paymentFormInfo");
        return new PaymentCtaData(paymentInstrumentElement, paymentFormInfo, paymentCardDetails);
    }

    /* renamed from: c, reason: from getter */
    public final CardDetails getPaymentCardDetails() {
        return this.paymentCardDetails;
    }

    @NotNull
    /* renamed from: d */
    public final Map<String, Map<String, String>> m122881d() {
        return this.paymentFormInfo;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final PaymentInstrumentElement getPaymentInstrumentElement() {
        return this.paymentInstrumentElement;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentCtaData)) {
            return false;
        }
        PaymentCtaData paymentCtaData = (PaymentCtaData) other;
        return Intrinsics.m123810e(this.paymentInstrumentElement, paymentCtaData.paymentInstrumentElement) && Intrinsics.m123810e(this.paymentFormInfo, paymentCtaData.paymentFormInfo) && Intrinsics.m123810e(this.paymentCardDetails, paymentCtaData.paymentCardDetails);
    }

    public int hashCode() {
        int iHashCode = ((this.paymentInstrumentElement.hashCode() * 31) + this.paymentFormInfo.hashCode()) * 31;
        CardDetails cardDetails = this.paymentCardDetails;
        return iHashCode + (cardDetails == null ? 0 : cardDetails.hashCode());
    }

    @NotNull
    public String toString() {
        return "PaymentCtaData(paymentInstrumentElement=" + this.paymentInstrumentElement + ", paymentFormInfo=" + this.paymentFormInfo + ", paymentCardDetails=" + this.paymentCardDetails + ")";
    }

    public /* synthetic */ PaymentCtaData(PaymentInstrumentElement paymentInstrumentElement, Map map, CardDetails cardDetails, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(paymentInstrumentElement, (i14 & 2) != 0 ? C41077t.m123590j() : map, (i14 & 4) != 0 ? null : cardDetails);
    }
}
