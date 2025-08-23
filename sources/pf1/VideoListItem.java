package pf1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoListItem.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0005¨\u0006\u0016"}, m122960d2 = {"Lpf1/d;", "", "", "videoPercentage", "<init>", "(Ljava/lang/Number;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Number;", "getVideoPercentage", "()Ljava/lang/Number;", "setVideoPercentage", "b", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pf1.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class VideoListItem {

    /* renamed from: c */
    public static final int f238452c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("video_percentage")
    @NotNull
    public Number videoPercentage;

    public VideoListItem(@NotNull Number videoPercentage) {
        Intrinsics.checkNotNullParameter(videoPercentage, "videoPercentage");
        this.videoPercentage = videoPercentage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VideoListItem) && Intrinsics.m123810e(this.videoPercentage, ((VideoListItem) other).videoPercentage);
    }

    public int hashCode() {
        return this.videoPercentage.hashCode();
    }

    @NotNull
    public String toString() {
        return "VideoListItem(videoPercentage=" + this.videoPercentage + ")";
    }
}
