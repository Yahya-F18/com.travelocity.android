package p513pi;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.xp2;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentMetaInfoParameters.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0014\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lpi/e4;", "Lma/m0;", "", "cardOnFile", "hasStoredCards", "insuranceDueNow", "Lmd0/xp2;", "paymentPayType", "<init>", "(ZZZLmd0/xp2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lmd0/xp2;", "()Lmd0/xp2;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.e4, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PaymentMetaInfoParameters implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean cardOnFile;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean hasStoredCards;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean insuranceDueNow;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final xp2 paymentPayType;

    public PaymentMetaInfoParameters(boolean z14, boolean z15, boolean z16, @NotNull xp2 paymentPayType) {
        Intrinsics.checkNotNullParameter(paymentPayType, "paymentPayType");
        this.cardOnFile = z14;
        this.hasStoredCards = z15;
        this.insuranceDueNow = z16;
        this.paymentPayType = paymentPayType;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getCardOnFile() {
        return this.cardOnFile;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getHasStoredCards() {
        return this.hasStoredCards;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getInsuranceDueNow() {
        return this.insuranceDueNow;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final xp2 getPaymentPayType() {
        return this.paymentPayType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMetaInfoParameters)) {
            return false;
        }
        PaymentMetaInfoParameters paymentMetaInfoParameters = (PaymentMetaInfoParameters) other;
        return this.cardOnFile == paymentMetaInfoParameters.cardOnFile && this.hasStoredCards == paymentMetaInfoParameters.hasStoredCards && this.insuranceDueNow == paymentMetaInfoParameters.insuranceDueNow && this.paymentPayType == paymentMetaInfoParameters.paymentPayType;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.cardOnFile) * 31) + Boolean.hashCode(this.hasStoredCards)) * 31) + Boolean.hashCode(this.insuranceDueNow)) * 31) + this.paymentPayType.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentMetaInfoParameters(cardOnFile=" + this.cardOnFile + ", hasStoredCards=" + this.hasStoredCards + ", insuranceDueNow=" + this.insuranceDueNow + ", paymentPayType=" + this.paymentPayType + ")";
    }
}
