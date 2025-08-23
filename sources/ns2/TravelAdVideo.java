package ns2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z20.AdTransparencyTrigger;
import z20.SponsoredContentAdBadge;

/* compiled from: TravelAdsVideoData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0019\u0010!¨\u0006\""}, m122960d2 = {"Lns2/a;", "", "", "actionId", "description", "url", "thumbnail", "Lz20/x1;", "adBadge", "Lz20/d;", "adButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz20/x1;Lz20/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getActionId", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "Lz20/x1;", "()Lz20/x1;", PhoneLaunchActivity.TAG, "Lz20/d;", "()Lz20/d;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ns2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TravelAdVideo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String actionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String url;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String thumbnail;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SponsoredContentAdBadge adBadge;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AdTransparencyTrigger adButton;

    public TravelAdVideo(@NotNull String actionId, String str, @NotNull String url, String str2, SponsoredContentAdBadge sponsoredContentAdBadge, AdTransparencyTrigger c86548d) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(url, "url");
        this.actionId = actionId;
        this.description = str;
        this.url = url;
        this.thumbnail = str2;
        this.adBadge = sponsoredContentAdBadge;
        this.adButton = c86548d;
    }

    /* renamed from: a, reason: from getter */
    public final SponsoredContentAdBadge getAdBadge() {
        return this.adBadge;
    }

    /* renamed from: b, reason: from getter */
    public final AdTransparencyTrigger getAdButton() {
        return this.adButton;
    }

    /* renamed from: c, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: d, reason: from getter */
    public final String getThumbnail() {
        return this.thumbnail;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelAdVideo)) {
            return false;
        }
        TravelAdVideo travelAdVideo = (TravelAdVideo) other;
        return Intrinsics.m123810e(this.actionId, travelAdVideo.actionId) && Intrinsics.m123810e(this.description, travelAdVideo.description) && Intrinsics.m123810e(this.url, travelAdVideo.url) && Intrinsics.m123810e(this.thumbnail, travelAdVideo.thumbnail) && Intrinsics.m123810e(this.adBadge, travelAdVideo.adBadge) && Intrinsics.m123810e(this.adButton, travelAdVideo.adButton);
    }

    public int hashCode() {
        int iHashCode = this.actionId.hashCode() * 31;
        String str = this.description;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.url.hashCode()) * 31;
        String str2 = this.thumbnail;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SponsoredContentAdBadge sponsoredContentAdBadge = this.adBadge;
        int iHashCode4 = (iHashCode3 + (sponsoredContentAdBadge == null ? 0 : sponsoredContentAdBadge.hashCode())) * 31;
        AdTransparencyTrigger c86548d = this.adButton;
        return iHashCode4 + (c86548d != null ? c86548d.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TravelAdVideo(actionId=" + this.actionId + ", description=" + this.description + ", url=" + this.url + ", thumbnail=" + this.thumbnail + ", adBadge=" + this.adBadge + ", adButton=" + this.adButton + ")";
    }
}
