package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerLoyaltyAmount.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, m122960d2 = {"Lo03/ga;", "Lma/m0;", "", "__typename", "amount", "currencyCode", "formattedPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.ga, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class TravelerLoyaltyAmount implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String amount;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String currencyCode;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String formattedPrice;

    public TravelerLoyaltyAmount(@NotNull String __typename, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.amount = str;
        this.currencyCode = str2;
        this.formattedPrice = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* renamed from: b, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    /* renamed from: c, reason: from getter */
    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerLoyaltyAmount)) {
            return false;
        }
        TravelerLoyaltyAmount travelerLoyaltyAmount = (TravelerLoyaltyAmount) other;
        return Intrinsics.m123810e(this.__typename, travelerLoyaltyAmount.__typename) && Intrinsics.m123810e(this.amount, travelerLoyaltyAmount.amount) && Intrinsics.m123810e(this.currencyCode, travelerLoyaltyAmount.currencyCode) && Intrinsics.m123810e(this.formattedPrice, travelerLoyaltyAmount.formattedPrice);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.amount;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.currencyCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.formattedPrice;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TravelerLoyaltyAmount(__typename=" + this.__typename + ", amount=" + this.amount + ", currencyCode=" + this.currencyCode + ", formattedPrice=" + this.formattedPrice + ")";
    }
}
