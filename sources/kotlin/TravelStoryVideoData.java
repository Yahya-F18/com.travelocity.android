package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelStoryVideoData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u001f\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b \u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001a\u0010#¨\u0006$"}, m122960d2 = {"Lv12/y0;", "", "", "url", "description", "Lke/l;", "playPauseAnalytics", "thumbnail", "thumbnailClickAnalytics", "actionResource", "Lv12/u0;", "overlayData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lke/l;Ljava/lang/String;Lke/l;Ljava/lang/String;Lv12/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "getDescription", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/l;", "()Lke/l;", "d", "e", "g", "Lv12/u0;", "()Lv12/u0;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v12.y0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TravelStoryVideoData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String url;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics playPauseAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String thumbnail;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics thumbnailClickAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String actionResource;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final TravelStoryOverlayData overlayData;

    public TravelStoryVideoData(@NotNull String url, @NotNull String description, ClientSideAnalytics clientSideAnalytics, String str, ClientSideAnalytics clientSideAnalytics2, String str2, @NotNull TravelStoryOverlayData overlayData) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        this.url = url;
        this.description = description;
        this.playPauseAnalytics = clientSideAnalytics;
        this.thumbnail = str;
        this.thumbnailClickAnalytics = clientSideAnalytics2;
        this.actionResource = str2;
        this.overlayData = overlayData;
    }

    /* renamed from: a, reason: from getter */
    public final String getActionResource() {
        return this.actionResource;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TravelStoryOverlayData getOverlayData() {
        return this.overlayData;
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getPlayPauseAnalytics() {
        return this.playPauseAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final String getThumbnail() {
        return this.thumbnail;
    }

    /* renamed from: e, reason: from getter */
    public final ClientSideAnalytics getThumbnailClickAnalytics() {
        return this.thumbnailClickAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelStoryVideoData)) {
            return false;
        }
        TravelStoryVideoData travelStoryVideoData = (TravelStoryVideoData) other;
        return Intrinsics.m123810e(this.url, travelStoryVideoData.url) && Intrinsics.m123810e(this.description, travelStoryVideoData.description) && Intrinsics.m123810e(this.playPauseAnalytics, travelStoryVideoData.playPauseAnalytics) && Intrinsics.m123810e(this.thumbnail, travelStoryVideoData.thumbnail) && Intrinsics.m123810e(this.thumbnailClickAnalytics, travelStoryVideoData.thumbnailClickAnalytics) && Intrinsics.m123810e(this.actionResource, travelStoryVideoData.actionResource) && Intrinsics.m123810e(this.overlayData, travelStoryVideoData.overlayData);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((this.url.hashCode() * 31) + this.description.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.playPauseAnalytics;
        int iHashCode2 = (iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        String str = this.thumbnail;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.thumbnailClickAnalytics;
        int iHashCode4 = (iHashCode3 + (clientSideAnalytics2 == null ? 0 : clientSideAnalytics2.hashCode())) * 31;
        String str2 = this.actionResource;
        return ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.overlayData.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelStoryVideoData(url=" + this.url + ", description=" + this.description + ", playPauseAnalytics=" + this.playPauseAnalytics + ", thumbnail=" + this.thumbnail + ", thumbnailClickAnalytics=" + this.thumbnailClickAnalytics + ", actionResource=" + this.actionResource + ", overlayData=" + this.overlayData + ")";
    }
}
