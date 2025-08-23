package ve3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamVideoGestureAccessibilityData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0016\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lve3/h;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "videoPlayingAccessibility", "videoPausedAccessibility", "soundOnAccessibility", "soundOffAccessibility", "moreOptionsAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "one-graph_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ve3.h, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class VideoControls {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String videoPlayingAccessibility;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String videoPausedAccessibility;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String soundOnAccessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String soundOffAccessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String moreOptionsAccessibility;

    public VideoControls(@NotNull String accessibility, @NotNull String videoPlayingAccessibility, @NotNull String videoPausedAccessibility, @NotNull String soundOnAccessibility, @NotNull String soundOffAccessibility, @NotNull String moreOptionsAccessibility) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(videoPlayingAccessibility, "videoPlayingAccessibility");
        Intrinsics.checkNotNullParameter(videoPausedAccessibility, "videoPausedAccessibility");
        Intrinsics.checkNotNullParameter(soundOnAccessibility, "soundOnAccessibility");
        Intrinsics.checkNotNullParameter(soundOffAccessibility, "soundOffAccessibility");
        Intrinsics.checkNotNullParameter(moreOptionsAccessibility, "moreOptionsAccessibility");
        this.accessibility = accessibility;
        this.videoPlayingAccessibility = videoPlayingAccessibility;
        this.videoPausedAccessibility = videoPausedAccessibility;
        this.soundOnAccessibility = soundOnAccessibility;
        this.soundOffAccessibility = soundOffAccessibility;
        this.moreOptionsAccessibility = moreOptionsAccessibility;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getMoreOptionsAccessibility() {
        return this.moreOptionsAccessibility;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSoundOffAccessibility() {
        return this.soundOffAccessibility;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getSoundOnAccessibility() {
        return this.soundOnAccessibility;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getVideoPausedAccessibility() {
        return this.videoPausedAccessibility;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoControls)) {
            return false;
        }
        VideoControls videoControls = (VideoControls) other;
        return Intrinsics.m123810e(this.accessibility, videoControls.accessibility) && Intrinsics.m123810e(this.videoPlayingAccessibility, videoControls.videoPlayingAccessibility) && Intrinsics.m123810e(this.videoPausedAccessibility, videoControls.videoPausedAccessibility) && Intrinsics.m123810e(this.soundOnAccessibility, videoControls.soundOnAccessibility) && Intrinsics.m123810e(this.soundOffAccessibility, videoControls.soundOffAccessibility) && Intrinsics.m123810e(this.moreOptionsAccessibility, videoControls.moreOptionsAccessibility);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getVideoPlayingAccessibility() {
        return this.videoPlayingAccessibility;
    }

    public int hashCode() {
        return (((((((((this.accessibility.hashCode() * 31) + this.videoPlayingAccessibility.hashCode()) * 31) + this.videoPausedAccessibility.hashCode()) * 31) + this.soundOnAccessibility.hashCode()) * 31) + this.soundOffAccessibility.hashCode()) * 31) + this.moreOptionsAccessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "VideoControls(accessibility=" + this.accessibility + ", videoPlayingAccessibility=" + this.videoPlayingAccessibility + ", videoPausedAccessibility=" + this.videoPausedAccessibility + ", soundOnAccessibility=" + this.soundOnAccessibility + ", soundOffAccessibility=" + this.soundOffAccessibility + ", moreOptionsAccessibility=" + this.moreOptionsAccessibility + ")";
    }
}
