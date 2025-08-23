package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelStoryVideoData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u0019\u0010!¨\u0006\""}, m122960d2 = {"Lv12/o0;", "", "Lv12/a;", "closeIcon", "Lv12/j;", "travelStoryButton", "Lv12/y0;", "travelStoryVideo", "Lke/l;", "swipeAnalytics", "<init>", "(Lv12/a;Lv12/j;Lv12/y0;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv12/a;", "()Lv12/a;", "b", "Lv12/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lv12/j;", "Lv12/y0;", "d", "()Lv12/y0;", "Lke/l;", "()Lke/l;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v12.o0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TravelStoryFullScreenVideoData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloseIconData closeIcon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TravelStoryButtonData travelStoryButton;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final TravelStoryVideoData travelStoryVideo;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics swipeAnalytics;

    public TravelStoryFullScreenVideoData(@NotNull CloseIconData closeIcon, @NotNull TravelStoryButtonData travelStoryButton, @NotNull TravelStoryVideoData travelStoryVideo, @NotNull ClientSideAnalytics swipeAnalytics) {
        Intrinsics.checkNotNullParameter(closeIcon, "closeIcon");
        Intrinsics.checkNotNullParameter(travelStoryButton, "travelStoryButton");
        Intrinsics.checkNotNullParameter(travelStoryVideo, "travelStoryVideo");
        Intrinsics.checkNotNullParameter(swipeAnalytics, "swipeAnalytics");
        this.closeIcon = closeIcon;
        this.travelStoryButton = travelStoryButton;
        this.travelStoryVideo = travelStoryVideo;
        this.swipeAnalytics = swipeAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CloseIconData getCloseIcon() {
        return this.closeIcon;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getSwipeAnalytics() {
        return this.swipeAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TravelStoryButtonData getTravelStoryButton() {
        return this.travelStoryButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TravelStoryVideoData getTravelStoryVideo() {
        return this.travelStoryVideo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelStoryFullScreenVideoData)) {
            return false;
        }
        TravelStoryFullScreenVideoData travelStoryFullScreenVideoData = (TravelStoryFullScreenVideoData) other;
        return Intrinsics.m123810e(this.closeIcon, travelStoryFullScreenVideoData.closeIcon) && Intrinsics.m123810e(this.travelStoryButton, travelStoryFullScreenVideoData.travelStoryButton) && Intrinsics.m123810e(this.travelStoryVideo, travelStoryFullScreenVideoData.travelStoryVideo) && Intrinsics.m123810e(this.swipeAnalytics, travelStoryFullScreenVideoData.swipeAnalytics);
    }

    public int hashCode() {
        return (((((this.closeIcon.hashCode() * 31) + this.travelStoryButton.hashCode()) * 31) + this.travelStoryVideo.hashCode()) * 31) + this.swipeAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelStoryFullScreenVideoData(closeIcon=" + this.closeIcon + ", travelStoryButton=" + this.travelStoryButton + ", travelStoryVideo=" + this.travelStoryVideo + ", swipeAnalytics=" + this.swipeAnalytics + ")";
    }
}
