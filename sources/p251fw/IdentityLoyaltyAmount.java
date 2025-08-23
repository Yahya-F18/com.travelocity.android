package p251fw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityLoyaltyAmount.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lfw/v3;", "Lma/m0;", "", "amount", "currencyCode", "formattedPrice", "formattedWholePrice", "roundedAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fw.v3, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityLoyaltyAmount implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String amount;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String currencyCode;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String formattedPrice;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String formattedWholePrice;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String roundedAmount;

    public IdentityLoyaltyAmount(String str, String str2, String str3, String str4, String str5) {
        this.amount = str;
        this.currencyCode = str2;
        this.formattedPrice = str3;
        this.formattedWholePrice = str4;
        this.roundedAmount = str5;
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

    /* renamed from: d, reason: from getter */
    public final String getFormattedWholePrice() {
        return this.formattedWholePrice;
    }

    /* renamed from: e, reason: from getter */
    public final String getRoundedAmount() {
        return this.roundedAmount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityLoyaltyAmount)) {
            return false;
        }
        IdentityLoyaltyAmount identityLoyaltyAmount = (IdentityLoyaltyAmount) other;
        return Intrinsics.m123810e(this.amount, identityLoyaltyAmount.amount) && Intrinsics.m123810e(this.currencyCode, identityLoyaltyAmount.currencyCode) && Intrinsics.m123810e(this.formattedPrice, identityLoyaltyAmount.formattedPrice) && Intrinsics.m123810e(this.formattedWholePrice, identityLoyaltyAmount.formattedWholePrice) && Intrinsics.m123810e(this.roundedAmount, identityLoyaltyAmount.roundedAmount);
    }

    public int hashCode() {
        String str = this.amount;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.currencyCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.formattedPrice;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.formattedWholePrice;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.roundedAmount;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityLoyaltyAmount(amount=" + this.amount + ", currencyCode=" + this.currencyCode + ", formattedPrice=" + this.formattedPrice + ", formattedWholePrice=" + this.formattedWholePrice + ", roundedAmount=" + this.roundedAmount + ")";
    }
}
