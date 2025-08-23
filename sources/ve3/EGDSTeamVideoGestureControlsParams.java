package ve3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamVideoGestureControlsParams.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lve3/b;", "", "", "videoURL", "", "autoPlayVideo", "", "playerVolume", "<init>", "(Ljava/lang/String;ZF)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Z", "()Z", "F", "()F", "one-graph_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ve3.b, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class EGDSTeamVideoGestureControlsParams {

    /* renamed from: d */
    public static final int f317124d = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String videoURL;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean autoPlayVideo;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float playerVolume;

    public EGDSTeamVideoGestureControlsParams(@NotNull String videoURL, boolean z14, float f14) {
        Intrinsics.checkNotNullParameter(videoURL, "videoURL");
        this.videoURL = videoURL;
        this.autoPlayVideo = z14;
        this.playerVolume = f14;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAutoPlayVideo() {
        return this.autoPlayVideo;
    }

    /* renamed from: b, reason: from getter */
    public final float getPlayerVolume() {
        return this.playerVolume;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getVideoURL() {
        return this.videoURL;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamVideoGestureControlsParams)) {
            return false;
        }
        EGDSTeamVideoGestureControlsParams eGDSTeamVideoGestureControlsParams = (EGDSTeamVideoGestureControlsParams) other;
        return Intrinsics.m123810e(this.videoURL, eGDSTeamVideoGestureControlsParams.videoURL) && this.autoPlayVideo == eGDSTeamVideoGestureControlsParams.autoPlayVideo && Float.compare(this.playerVolume, eGDSTeamVideoGestureControlsParams.playerVolume) == 0;
    }

    public int hashCode() {
        return (((this.videoURL.hashCode() * 31) + Boolean.hashCode(this.autoPlayVideo)) * 31) + Float.hashCode(this.playerVolume);
    }

    @NotNull
    public String toString() {
        return "EGDSTeamVideoGestureControlsParams(videoURL=" + this.videoURL + ", autoPlayVideo=" + this.autoPlayVideo + ", playerVolume=" + this.playerVolume + ")";
    }

    public /* synthetic */ EGDSTeamVideoGestureControlsParams(String str, boolean z14, float f14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? 1.0f : f14);
    }
}
