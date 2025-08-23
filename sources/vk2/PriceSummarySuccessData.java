package vk2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p755xw.MishopUIText;

/* compiled from: AppShellPriceSummary.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\"R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u0018\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b\u001d\u0010$¨\u0006%"}, m122960d2 = {"Lvk2/t0;", "", "", "priceText", "strikethroughPrice", "subtext", "priceSummaryLink", "Lke/l;", "priceSummaryAnalytics", "checkoutText", "checkoutAnalytics", "Lxw/h2;", "priceDetailsErrorData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lke/l;Ljava/lang/String;Lke/l;Lxw/h2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "d", "e", "Lke/l;", "()Lke/l;", "Lxw/h2;", "()Lxw/h2;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vk2.t0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PriceSummarySuccessData {

    /* renamed from: i */
    public static final int f319355i = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String priceText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String strikethroughPrice;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subtext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String priceSummaryLink;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics priceSummaryAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkoutText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics checkoutAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final MishopUIText priceDetailsErrorData;

    public PriceSummarySuccessData(@NotNull String priceText, String str, @NotNull String subtext, @NotNull String priceSummaryLink, ClientSideAnalytics clientSideAnalytics, @NotNull String checkoutText, ClientSideAnalytics clientSideAnalytics2, MishopUIText mishopUIText) {
        Intrinsics.checkNotNullParameter(priceText, "priceText");
        Intrinsics.checkNotNullParameter(subtext, "subtext");
        Intrinsics.checkNotNullParameter(priceSummaryLink, "priceSummaryLink");
        Intrinsics.checkNotNullParameter(checkoutText, "checkoutText");
        this.priceText = priceText;
        this.strikethroughPrice = str;
        this.subtext = subtext;
        this.priceSummaryLink = priceSummaryLink;
        this.priceSummaryAnalytics = clientSideAnalytics;
        this.checkoutText = checkoutText;
        this.checkoutAnalytics = clientSideAnalytics2;
        this.priceDetailsErrorData = mishopUIText;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getCheckoutAnalytics() {
        return this.checkoutAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCheckoutText() {
        return this.checkoutText;
    }

    /* renamed from: c, reason: from getter */
    public final MishopUIText getPriceDetailsErrorData() {
        return this.priceDetailsErrorData;
    }

    /* renamed from: d, reason: from getter */
    public final ClientSideAnalytics getPriceSummaryAnalytics() {
        return this.priceSummaryAnalytics;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPriceSummaryLink() {
        return this.priceSummaryLink;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSummarySuccessData)) {
            return false;
        }
        PriceSummarySuccessData priceSummarySuccessData = (PriceSummarySuccessData) other;
        return Intrinsics.m123810e(this.priceText, priceSummarySuccessData.priceText) && Intrinsics.m123810e(this.strikethroughPrice, priceSummarySuccessData.strikethroughPrice) && Intrinsics.m123810e(this.subtext, priceSummarySuccessData.subtext) && Intrinsics.m123810e(this.priceSummaryLink, priceSummarySuccessData.priceSummaryLink) && Intrinsics.m123810e(this.priceSummaryAnalytics, priceSummarySuccessData.priceSummaryAnalytics) && Intrinsics.m123810e(this.checkoutText, priceSummarySuccessData.checkoutText) && Intrinsics.m123810e(this.checkoutAnalytics, priceSummarySuccessData.checkoutAnalytics) && Intrinsics.m123810e(this.priceDetailsErrorData, priceSummarySuccessData.priceDetailsErrorData);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPriceText() {
        return this.priceText;
    }

    /* renamed from: g, reason: from getter */
    public final String getStrikethroughPrice() {
        return this.strikethroughPrice;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getSubtext() {
        return this.subtext;
    }

    public int hashCode() {
        int iHashCode = this.priceText.hashCode() * 31;
        String str = this.strikethroughPrice;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.subtext.hashCode()) * 31) + this.priceSummaryLink.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.priceSummaryAnalytics;
        int iHashCode3 = (((iHashCode2 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31) + this.checkoutText.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.checkoutAnalytics;
        int iHashCode4 = (iHashCode3 + (clientSideAnalytics2 == null ? 0 : clientSideAnalytics2.hashCode())) * 31;
        MishopUIText mishopUIText = this.priceDetailsErrorData;
        return iHashCode4 + (mishopUIText != null ? mishopUIText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceSummarySuccessData(priceText=" + this.priceText + ", strikethroughPrice=" + this.strikethroughPrice + ", subtext=" + this.subtext + ", priceSummaryLink=" + this.priceSummaryLink + ", priceSummaryAnalytics=" + this.priceSummaryAnalytics + ", checkoutText=" + this.checkoutText + ", checkoutAnalytics=" + this.checkoutAnalytics + ", priceDetailsErrorData=" + this.priceDetailsErrorData + ")";
    }
}
