package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CalculateAwardInput.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0011\u0010\u0004R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0013\u0010\u0004R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0015\u0010\u0004R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0017\u0010\u0004¨\u0006\u0019"}, m122960d2 = {"Lmd0/su;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "siteFees", "b", "sitePrice", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "siteTaxes", "d", "transactionCurrency", "e", "tripEndDate", PhoneLaunchActivity.TAG, "tripStartDate", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.su, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CalculateAwardInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String siteFees;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sitePrice;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String siteTaxes;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String transactionCurrency;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripEndDate;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripStartDate;

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getSiteFees() {
        return this.siteFees;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSitePrice() {
        return this.sitePrice;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSiteTaxes() {
        return this.siteTaxes;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTransactionCurrency() {
        return this.transactionCurrency;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTripEndDate() {
        return this.tripEndDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalculateAwardInput)) {
            return false;
        }
        CalculateAwardInput calculateAwardInput = (CalculateAwardInput) other;
        return Intrinsics.m123810e(this.siteFees, calculateAwardInput.siteFees) && Intrinsics.m123810e(this.sitePrice, calculateAwardInput.sitePrice) && Intrinsics.m123810e(this.siteTaxes, calculateAwardInput.siteTaxes) && Intrinsics.m123810e(this.transactionCurrency, calculateAwardInput.transactionCurrency) && Intrinsics.m123810e(this.tripEndDate, calculateAwardInput.tripEndDate) && Intrinsics.m123810e(this.tripStartDate, calculateAwardInput.tripStartDate);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getTripStartDate() {
        return this.tripStartDate;
    }

    public int hashCode() {
        return (((((((((this.siteFees.hashCode() * 31) + this.sitePrice.hashCode()) * 31) + this.siteTaxes.hashCode()) * 31) + this.transactionCurrency.hashCode()) * 31) + this.tripEndDate.hashCode()) * 31) + this.tripStartDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "CalculateAwardInput(siteFees=" + this.siteFees + ", sitePrice=" + this.sitePrice + ", siteTaxes=" + this.siteTaxes + ", transactionCurrency=" + this.transactionCurrency + ", tripEndDate=" + this.tripEndDate + ", tripStartDate=" + this.tripStartDate + ")";
    }
}
