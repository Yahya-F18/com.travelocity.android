package com.expedia.flights.rateDetails.priceSummary.priceSummaryModal;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignInModBannerItem.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u001a\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b\u0018\u00010\u0007HÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR.\u0010\u0006\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\""}, m122960d2 = {"Lcom/expedia/flights/rateDetails/priceSummary/priceSummaryModal/SignInModBannerItem;", "", MJExtensionShareKt.SHARE_TRIP_ICON_DESCRIPTION, "", "subheading", "linkHeading", "priceSummaryAnalytics", "", "Lkotlin/Pair;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getIconDescription", "()Ljava/lang/String;", "setIconDescription", "(Ljava/lang/String;)V", "getSubheading", "setSubheading", "getLinkHeading", "setLinkHeading", "getPriceSummaryAnalytics", "()Ljava/util/List;", "setPriceSummaryAnalytics", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SignInModBannerItem {
    public static final int $stable = 8;

    @NotNull
    private String iconDescription;
    private String linkHeading;
    private List<Pair<String, String>> priceSummaryAnalytics;

    @NotNull
    private String subheading;

    public SignInModBannerItem(@NotNull String iconDescription, @NotNull String subheading, String str, List<Pair<String, String>> list) {
        Intrinsics.checkNotNullParameter(iconDescription, "iconDescription");
        Intrinsics.checkNotNullParameter(subheading, "subheading");
        this.iconDescription = iconDescription;
        this.subheading = subheading;
        this.linkHeading = str;
        this.priceSummaryAnalytics = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SignInModBannerItem copy$default(SignInModBannerItem signInModBannerItem, String str, String str2, String str3, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = signInModBannerItem.iconDescription;
        }
        if ((i14 & 2) != 0) {
            str2 = signInModBannerItem.subheading;
        }
        if ((i14 & 4) != 0) {
            str3 = signInModBannerItem.linkHeading;
        }
        if ((i14 & 8) != 0) {
            list = signInModBannerItem.priceSummaryAnalytics;
        }
        return signInModBannerItem.copy(str, str2, str3, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getIconDescription() {
        return this.iconDescription;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSubheading() {
        return this.subheading;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLinkHeading() {
        return this.linkHeading;
    }

    public final List<Pair<String, String>> component4() {
        return this.priceSummaryAnalytics;
    }

    @NotNull
    public final SignInModBannerItem copy(@NotNull String iconDescription, @NotNull String subheading, String linkHeading, List<Pair<String, String>> priceSummaryAnalytics) {
        Intrinsics.checkNotNullParameter(iconDescription, "iconDescription");
        Intrinsics.checkNotNullParameter(subheading, "subheading");
        return new SignInModBannerItem(iconDescription, subheading, linkHeading, priceSummaryAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignInModBannerItem)) {
            return false;
        }
        SignInModBannerItem signInModBannerItem = (SignInModBannerItem) other;
        return Intrinsics.m123810e(this.iconDescription, signInModBannerItem.iconDescription) && Intrinsics.m123810e(this.subheading, signInModBannerItem.subheading) && Intrinsics.m123810e(this.linkHeading, signInModBannerItem.linkHeading) && Intrinsics.m123810e(this.priceSummaryAnalytics, signInModBannerItem.priceSummaryAnalytics);
    }

    @NotNull
    public final String getIconDescription() {
        return this.iconDescription;
    }

    public final String getLinkHeading() {
        return this.linkHeading;
    }

    public final List<Pair<String, String>> getPriceSummaryAnalytics() {
        return this.priceSummaryAnalytics;
    }

    @NotNull
    public final String getSubheading() {
        return this.subheading;
    }

    public int hashCode() {
        int iHashCode = ((this.iconDescription.hashCode() * 31) + this.subheading.hashCode()) * 31;
        String str = this.linkHeading;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<Pair<String, String>> list = this.priceSummaryAnalytics;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setIconDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconDescription = str;
    }

    public final void setLinkHeading(String str) {
        this.linkHeading = str;
    }

    public final void setPriceSummaryAnalytics(List<Pair<String, String>> list) {
        this.priceSummaryAnalytics = list;
    }

    public final void setSubheading(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subheading = str;
    }

    @NotNull
    public String toString() {
        return "SignInModBannerItem(iconDescription=" + this.iconDescription + ", subheading=" + this.subheading + ", linkHeading=" + this.linkHeading + ", priceSummaryAnalytics=" + this.priceSummaryAnalytics + ")";
    }
}
