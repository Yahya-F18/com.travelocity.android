package sq2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialShareButtonData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001b\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0017\u0010!¨\u0006\""}, m122960d2 = {"Lsq2/j0;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "disabled", "primary", "Lsq2/k0;", IconElement.JSON_PROPERTY_ICON, "Lsq2/f;", "analyticsData", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lsq2/k0;Lsq2/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Z", "getDisabled", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lsq2/k0;", "()Lsq2/k0;", "e", "Lsq2/f;", "()Lsq2/f;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sq2.j0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SocialShareEGDSButtonData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean disabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final SocialShareIcon icon;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SocialShareButtonAnalyticsData analyticsData;

    public SocialShareEGDSButtonData(String str, boolean z14, String str2, SocialShareIcon socialShareIcon, SocialShareButtonAnalyticsData socialShareButtonAnalyticsData) {
        this.accessibility = str;
        this.disabled = z14;
        this.primary = str2;
        this.icon = socialShareIcon;
        this.analyticsData = socialShareButtonAnalyticsData;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final SocialShareButtonAnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    /* renamed from: c, reason: from getter */
    public final SocialShareIcon getIcon() {
        return this.icon;
    }

    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialShareEGDSButtonData)) {
            return false;
        }
        SocialShareEGDSButtonData socialShareEGDSButtonData = (SocialShareEGDSButtonData) other;
        return Intrinsics.m123810e(this.accessibility, socialShareEGDSButtonData.accessibility) && this.disabled == socialShareEGDSButtonData.disabled && Intrinsics.m123810e(this.primary, socialShareEGDSButtonData.primary) && Intrinsics.m123810e(this.icon, socialShareEGDSButtonData.icon) && Intrinsics.m123810e(this.analyticsData, socialShareEGDSButtonData.analyticsData);
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.disabled)) * 31;
        String str2 = this.primary;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        SocialShareIcon socialShareIcon = this.icon;
        int iHashCode3 = (iHashCode2 + (socialShareIcon == null ? 0 : socialShareIcon.hashCode())) * 31;
        SocialShareButtonAnalyticsData socialShareButtonAnalyticsData = this.analyticsData;
        return iHashCode3 + (socialShareButtonAnalyticsData != null ? socialShareButtonAnalyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SocialShareEGDSButtonData(accessibility=" + this.accessibility + ", disabled=" + this.disabled + ", primary=" + this.primary + ", icon=" + this.icon + ", analyticsData=" + this.analyticsData + ")";
    }
}
