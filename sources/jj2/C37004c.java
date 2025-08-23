package jj2;

import af1.VideoFavouriteRemoved;
import bf1.VideoFavouriteSelected;
import cf1.VideoImageSelected;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df1.VideoImmersiveViewItemViewed;
import ef1.VideoLikeSelected;
import ff1.VideoMoreOptionsSelected;
import gf1.VideoMuteSelected;
import if1.VideoNavSelected;
import jf1.VideoPauseSelected;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mf1.VideoPlaySelected;
import org.jetbrains.annotations.NotNull;
import re1.Event;
import re1.Experience;
import re1.VideoAvatarSelected;
import te1.VideoCallToActionSelected;
import tf1.VideoReviewSelected;
import tz2.InterfaceC74590v;
import ue1.VideoCarouselItemSelected;
import ve1.VideoCarouselNavSelected;
import vf1.VideoShareSelected;
import we1.VideoCarouselPresented;
import wf1.VideoUnlikeSelected;
import xe1.VideoCarouselWatchAllSelected;
import xf1.VideoUnmuteSelected;
import ye1.VideoClosedSelected;

/* compiled from: VideoExperienceAnalyticsImpl.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000bJ!\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ!\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ!\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ!\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ!\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u000bJ!\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u000bJ!\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u000bJ!\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u000bJ!\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u000bJ!\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u000bJ!\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u000bJ!\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u000bJ!\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ!\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u000bJ!\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u000bJ!\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u000bJ!\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u000bJ!\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 ¨\u0006!"}, m122960d2 = {"Ljj2/c;", "", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "", "pageName", "payload", "", "e", "(Ljava/lang/String;Ljava/lang/String;)V", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "k", "u", "n", "q", "p", "o", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "s", "i", "h", "r", "j", "l", "t", "m", "Ltz2/v;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj2.c */
/* loaded from: classes2.dex */
public final class C37004c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    public C37004c(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
    }

    /* renamed from: a */
    public void m110549a(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoAvatarSelected(new Event(null, null, null, null, 15, null), new Experience(pageName)), payload);
    }

    /* renamed from: b */
    public void m110550b(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoCallToActionSelected(new te1.Event(null, null, null, null, 15, null), new te1.Experience(pageName)), payload);
    }

    /* renamed from: c */
    public void m110551c(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoCarouselItemSelected(new ue1.Event(null, null, null, null, 15, null), new ue1.Experience(pageName)), payload);
    }

    /* renamed from: d */
    public void m110552d(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoCarouselNavSelected(new ve1.Event(null, null, null, null, 15, null), new ve1.Experience(pageName)), payload);
    }

    /* renamed from: e */
    public void m110553e(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoCarouselPresented(new we1.Event(null, null, null, null, 15, null), new we1.Experience(pageName)), payload);
    }

    /* renamed from: f */
    public void m110554f(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoCarouselWatchAllSelected(new xe1.Event(null, null, null, null, 15, null), new xe1.Experience(pageName)), payload);
    }

    /* renamed from: g */
    public void m110555g(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoClosedSelected(new ye1.Event(null, null, null, null, 15, null), new ye1.Experience(pageName)), payload);
    }

    /* renamed from: h */
    public void m110556h(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoFavouriteRemoved(new af1.Event(null, null, null, null, 15, null), new af1.Experience(pageName)), payload);
    }

    /* renamed from: i */
    public void m110557i(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoFavouriteSelected(new bf1.Event(null, null, null, null, 15, null), new bf1.Experience(pageName)), payload);
    }

    /* renamed from: j */
    public void m110558j(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoImageSelected(new cf1.Event(null, null, null, null, 15, null), new cf1.Experience(pageName)), payload);
    }

    /* renamed from: k */
    public void m110559k(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoImmersiveViewItemViewed(new df1.Event(null, null, null, null, 15, null), new df1.Experience(pageName)), payload);
    }

    /* renamed from: l */
    public void m110560l(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoLikeSelected(new ef1.Event(null, null, null, null, 15, null), new ef1.Experience(pageName)), payload);
    }

    /* renamed from: m */
    public void m110561m(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoMoreOptionsSelected(new ff1.Event(null, null, null, null, 15, null), new ff1.Experience(pageName)), payload);
    }

    /* renamed from: n */
    public void m110562n(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoMuteSelected(new gf1.Event(null, null, null, null, 15, null), new gf1.Experience(pageName)), payload);
    }

    /* renamed from: o */
    public void m110563o(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoNavSelected(new if1.Event(null, null, null, null, 15, null), new if1.Experience(pageName)), payload);
    }

    /* renamed from: p */
    public void m110564p(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoPauseSelected(new jf1.Event(null, null, null, null, 15, null), new jf1.Experience(pageName)), payload);
    }

    /* renamed from: q */
    public void m110565q(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoPlaySelected(new mf1.Event(null, null, null, null, 15, null), new mf1.Experience(pageName)), payload);
    }

    /* renamed from: r */
    public void m110566r(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoReviewSelected(new tf1.Event(null, null, null, null, 15, null), new tf1.Experience(pageName)), payload);
    }

    /* renamed from: s */
    public void m110567s(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoShareSelected(new vf1.Event(null, null, null, null, 15, null), new vf1.Experience(pageName)), payload);
    }

    /* renamed from: t */
    public void m110568t(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoUnlikeSelected(new wf1.Event(null, null, null, null, 15, null), new wf1.Experience(pageName)), payload);
    }

    /* renamed from: u */
    public void m110569u(@NotNull String pageName, String payload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.tracking.track(new VideoUnmuteSelected(new xf1.Event(null, null, null, null, 15, null), new xf1.Experience(pageName)), payload);
    }
}
