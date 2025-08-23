package pf1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoPlaybackUpdated.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000212B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, m122960d2 = {"Lpf1/e;", "Lcom/eg/clickstream/schema_v5/Event;", "Lpf1/a;", "event", "Lpf1/b;", "experience", "", "Lpf1/d;", "videoList", "Lpf1/c;", "productList", "<init>", "(Lpf1/a;Lpf1/b;[Lpf1/d;[Lpf1/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lpf1/a;", "getEvent", "()Lpf1/a;", "setEvent", "(Lpf1/a;)V", "e", "Lpf1/b;", "getExperience", "()Lpf1/b;", "setExperience", "(Lpf1/b;)V", PhoneLaunchActivity.TAG, "[Lpf1/d;", "getVideoList", "()[Lpf1/d;", "setVideoList", "([Lpf1/d;)V", "g", "[Lpf1/c;", "getProductList", "()[Lpf1/c;", "setProductList", "([Lpf1/c;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pf1.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class VideoPlaybackUpdated implements Event {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f238455i = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("video_list")
    @NotNull
    public VideoListItem[] videoList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_list")
    public ProductListItem[] productList;

    /* compiled from: VideoPlaybackUpdated.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\u00002\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lpf1/e$a;", "", "Lpf1/a;", "event", "Lpf1/b;", "experience", "", "Lpf1/d;", "videoList", "<init>", "(Lpf1/a;Lpf1/b;[Lpf1/d;)V", "Lpf1/c;", "productList", "b", "([Lpf1/c;)Lpf1/e$a;", "Lpf1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpf1/e;", "Lpf1/a;", "Lpf1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[Lpf1/d;", "d", "[Lpf1/c;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pf1.e$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Event event;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Experience experience;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public VideoListItem[] videoList;

        /* renamed from: d, reason: from kotlin metadata */
        public ProductListItem[] productList;

        public a(@NotNull Event event, @NotNull Experience experience, @NotNull VideoListItem[] videoList) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(videoList, "videoList");
            this.event = event;
            this.experience = experience;
            this.videoList = videoList;
        }

        @NotNull
        /* renamed from: a */
        public final VideoPlaybackUpdated m187366a() {
            return new VideoPlaybackUpdated(this.event, this.experience, this.videoList, this.productList);
        }

        @NotNull
        /* renamed from: b */
        public final a m187367b(ProductListItem[] productList) {
            this.productList = productList;
            return this;
        }
    }

    /* compiled from: VideoPlaybackUpdated.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lpf1/e$b;", "", "<init>", "()V", "Lpf1/a;", "event", "Lpf1/b;", "experience", "", "Lpf1/d;", "videoList", "Lpf1/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpf1/a;Lpf1/b;[Lpf1/d;)Lpf1/e$a;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pf1.e$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m187368a(@NotNull Event event, @NotNull Experience experience, @NotNull VideoListItem[] videoList) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(videoList, "videoList");
            return new a(event, experience, videoList);
        }

        public Companion() {
        }
    }

    public VideoPlaybackUpdated(@NotNull Event event, @NotNull Experience experience, @NotNull VideoListItem[] videoList, ProductListItem[] productListItemArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        this.event = event;
        this.experience = experience;
        this.videoList = videoList;
        this.productList = productListItemArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoPlaybackUpdated)) {
            return false;
        }
        VideoPlaybackUpdated videoPlaybackUpdated = (VideoPlaybackUpdated) other;
        return Intrinsics.m123810e(this.event, videoPlaybackUpdated.event) && Intrinsics.m123810e(this.experience, videoPlaybackUpdated.experience) && Intrinsics.m123810e(this.videoList, videoPlaybackUpdated.videoList) && Intrinsics.m123810e(this.productList, videoPlaybackUpdated.productList);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + Arrays.hashCode(this.videoList)) * 31;
        ProductListItem[] productListItemArr = this.productList;
        return iHashCode + (productListItemArr == null ? 0 : Arrays.hashCode(productListItemArr));
    }

    @NotNull
    public String toString() {
        return "VideoPlaybackUpdated(event=" + this.event + ", experience=" + this.experience + ", videoList=" + Arrays.toString(this.videoList) + ", productList=" + Arrays.toString(this.productList) + ")";
    }
}
