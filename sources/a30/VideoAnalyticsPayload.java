package a30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoAnalyticsPayload.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b\u001d\u0010\r¨\u0006!"}, m122960d2 = {"La30/q0;", "Lma/m0;", "", "videoBufferingAnalytics", "videoMuteAnalytics", "videoPauseAnalytics", "videoPlayAnalytics", "videoPresentedAnalytics", "videoProgressAnalytics", "videoUnmuteAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "i", "j", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a30.q0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class VideoAnalyticsPayload implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String videoBufferingAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String videoMuteAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String videoPauseAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String videoPlayAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String videoPresentedAnalytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String videoProgressAnalytics;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String videoUnmuteAnalytics;

    public VideoAnalyticsPayload(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.videoBufferingAnalytics = str;
        this.videoMuteAnalytics = str2;
        this.videoPauseAnalytics = str3;
        this.videoPlayAnalytics = str4;
        this.videoPresentedAnalytics = str5;
        this.videoProgressAnalytics = str6;
        this.videoUnmuteAnalytics = str7;
    }

    /* renamed from: a, reason: from getter */
    public final String getVideoBufferingAnalytics() {
        return this.videoBufferingAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getVideoMuteAnalytics() {
        return this.videoMuteAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final String getVideoPauseAnalytics() {
        return this.videoPauseAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final String getVideoPlayAnalytics() {
        return this.videoPlayAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final String getVideoPresentedAnalytics() {
        return this.videoPresentedAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoAnalyticsPayload)) {
            return false;
        }
        VideoAnalyticsPayload videoAnalyticsPayload = (VideoAnalyticsPayload) other;
        return Intrinsics.m123810e(this.videoBufferingAnalytics, videoAnalyticsPayload.videoBufferingAnalytics) && Intrinsics.m123810e(this.videoMuteAnalytics, videoAnalyticsPayload.videoMuteAnalytics) && Intrinsics.m123810e(this.videoPauseAnalytics, videoAnalyticsPayload.videoPauseAnalytics) && Intrinsics.m123810e(this.videoPlayAnalytics, videoAnalyticsPayload.videoPlayAnalytics) && Intrinsics.m123810e(this.videoPresentedAnalytics, videoAnalyticsPayload.videoPresentedAnalytics) && Intrinsics.m123810e(this.videoProgressAnalytics, videoAnalyticsPayload.videoProgressAnalytics) && Intrinsics.m123810e(this.videoUnmuteAnalytics, videoAnalyticsPayload.videoUnmuteAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final String getVideoProgressAnalytics() {
        return this.videoProgressAnalytics;
    }

    /* renamed from: g, reason: from getter */
    public final String getVideoUnmuteAnalytics() {
        return this.videoUnmuteAnalytics;
    }

    public int hashCode() {
        String str = this.videoBufferingAnalytics;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.videoMuteAnalytics;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.videoPauseAnalytics;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.videoPlayAnalytics;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.videoPresentedAnalytics;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.videoProgressAnalytics;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.videoUnmuteAnalytics;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VideoAnalyticsPayload(videoBufferingAnalytics=" + this.videoBufferingAnalytics + ", videoMuteAnalytics=" + this.videoMuteAnalytics + ", videoPauseAnalytics=" + this.videoPauseAnalytics + ", videoPlayAnalytics=" + this.videoPlayAnalytics + ", videoPresentedAnalytics=" + this.videoPresentedAnalytics + ", videoProgressAnalytics=" + this.videoProgressAnalytics + ", videoUnmuteAnalytics=" + this.videoUnmuteAnalytics + ")";
    }
}
