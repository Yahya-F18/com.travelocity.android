package com.expedia.bookings.androidcommon.uilistitem;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MarqueeItem.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/MarqueeQueryParams;", "", "pageName", "", "sponsoredContentId", "isPrivacyTrackingEnabled", "", "variant", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getPageName", "()Ljava/lang/String;", "getSponsoredContentId", "()Z", "getVariant", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MarqueeQueryParams {
    public static final int $stable = 0;
    private final boolean isPrivacyTrackingEnabled;

    @NotNull
    private final String pageName;

    @NotNull
    private final String sponsoredContentId;
    private final String variant;

    public MarqueeQueryParams(@NotNull String pageName, @NotNull String sponsoredContentId, boolean z14, String str) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(sponsoredContentId, "sponsoredContentId");
        this.pageName = pageName;
        this.sponsoredContentId = sponsoredContentId;
        this.isPrivacyTrackingEnabled = z14;
        this.variant = str;
    }

    public static /* synthetic */ MarqueeQueryParams copy$default(MarqueeQueryParams marqueeQueryParams, String str, String str2, boolean z14, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = marqueeQueryParams.pageName;
        }
        if ((i14 & 2) != 0) {
            str2 = marqueeQueryParams.sponsoredContentId;
        }
        if ((i14 & 4) != 0) {
            z14 = marqueeQueryParams.isPrivacyTrackingEnabled;
        }
        if ((i14 & 8) != 0) {
            str3 = marqueeQueryParams.variant;
        }
        return marqueeQueryParams.copy(str, str2, z14, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSponsoredContentId() {
        return this.sponsoredContentId;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsPrivacyTrackingEnabled() {
        return this.isPrivacyTrackingEnabled;
    }

    /* renamed from: component4, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }

    @NotNull
    public final MarqueeQueryParams copy(@NotNull String pageName, @NotNull String sponsoredContentId, boolean isPrivacyTrackingEnabled, String variant) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(sponsoredContentId, "sponsoredContentId");
        return new MarqueeQueryParams(pageName, sponsoredContentId, isPrivacyTrackingEnabled, variant);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarqueeQueryParams)) {
            return false;
        }
        MarqueeQueryParams marqueeQueryParams = (MarqueeQueryParams) other;
        return Intrinsics.m123810e(this.pageName, marqueeQueryParams.pageName) && Intrinsics.m123810e(this.sponsoredContentId, marqueeQueryParams.sponsoredContentId) && this.isPrivacyTrackingEnabled == marqueeQueryParams.isPrivacyTrackingEnabled && Intrinsics.m123810e(this.variant, marqueeQueryParams.variant);
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    public final String getSponsoredContentId() {
        return this.sponsoredContentId;
    }

    public final String getVariant() {
        return this.variant;
    }

    public int hashCode() {
        int iHashCode = ((((this.pageName.hashCode() * 31) + this.sponsoredContentId.hashCode()) * 31) + Boolean.hashCode(this.isPrivacyTrackingEnabled)) * 31;
        String str = this.variant;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isPrivacyTrackingEnabled() {
        return this.isPrivacyTrackingEnabled;
    }

    @NotNull
    public String toString() {
        return "MarqueeQueryParams(pageName=" + this.pageName + ", sponsoredContentId=" + this.sponsoredContentId + ", isPrivacyTrackingEnabled=" + this.isPrivacyTrackingEnabled + ", variant=" + this.variant + ")";
    }

    public /* synthetic */ MarqueeQueryParams(String str, String str2, boolean z14, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? null : str3);
    }
}
