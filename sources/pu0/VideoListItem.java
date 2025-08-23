package pu0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoListItem.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0002\u0010\u0015B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\u0014R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\u0014¨\u0006\u0019"}, m122960d2 = {"Lpu0/d;", "", "", "videoType", "videoDimensions", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getVideoType", "setVideoType", "(Ljava/lang/String;)V", "b", "getVideoDimensions", "setVideoDimensions", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pu0.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class VideoListItem {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f242742d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("video_type")
    public String videoType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("video_dimensions")
    public String videoDimensions;

    /* compiled from: VideoListItem.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\u0007J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lpu0/d$a;", "", "<init>", "()V", "", "videoType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lpu0/d$a;", "videoDimensions", "b", "Lpu0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpu0/d;", "Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu0.d$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public String videoType;

        /* renamed from: b, reason: from kotlin metadata */
        public String videoDimensions;

        @NotNull
        /* renamed from: a */
        public final VideoListItem m190560a() {
            return new VideoListItem(this.videoType, this.videoDimensions);
        }

        @NotNull
        /* renamed from: b */
        public final a m190561b(String videoDimensions) {
            this.videoDimensions = videoDimensions;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m190562c(String videoType) {
            this.videoType = videoType;
            return this;
        }
    }

    /* compiled from: VideoListItem.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lpu0/d$b;", "", "<init>", "()V", "Lpu0/d$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpu0/d$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu0.d$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m190563a() {
            return new a();
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoListItem() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoListItem)) {
            return false;
        }
        VideoListItem videoListItem = (VideoListItem) other;
        return Intrinsics.m123810e(this.videoType, videoListItem.videoType) && Intrinsics.m123810e(this.videoDimensions, videoListItem.videoDimensions);
    }

    public int hashCode() {
        String str = this.videoType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.videoDimensions;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VideoListItem(videoType=" + this.videoType + ", videoDimensions=" + this.videoDimensions + ")";
    }

    public VideoListItem(String str, String str2) {
        this.videoType = str;
        this.videoDimensions = str2;
    }

    public /* synthetic */ VideoListItem(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2);
    }
}
