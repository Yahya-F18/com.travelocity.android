package lj2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jj2.C37003b;
import jj2.C37004c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import od0.VideoExperienceCarousalQuery;
import org.jetbrains.annotations.NotNull;
import qd0.VideoExperienceAnalyticEventV2Fragment;
import qd0.VideoExperienceCarousalImpressesionAnalyticsV2Fragment;
import qd0.VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
import qd0.VideoExperienceImpressionAnalyticEventV2Fragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import ve3.InterfaceC77729e;

/* compiled from: PlayerEventCallback.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Llj2/p;", "Lve3/e;", "Ltz2/v;", "tracking", "Lod0/a$u0;", "videoData", "<init>", "(Ltz2/v;Lod0/a$u0;)V", "", "h", "()V", "g", "l", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "j", "b", "e", "k", PhoneLaunchActivity.TAG, "Ltz2/v;", "Lod0/a$u0;", "Ljj2/c;", "Ljj2/c;", "videoExperienceAnalyticProvider", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lj2.p */
/* loaded from: classes2.dex */
public final class C44108p implements InterfaceC77729e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final VideoExperienceCarousalQuery.VideoElement videoData;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C37004c videoExperienceAnalyticProvider;

    public C44108p(@NotNull InterfaceC74590v tracking, @NotNull VideoExperienceCarousalQuery.VideoElement videoData) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        this.tracking = tracking;
        this.videoData = videoData;
        this.videoExperienceAnalyticProvider = new C37004c(tracking);
    }

    @Override // ve3.InterfaceC77729e
    /* renamed from: a */
    public void mo138620a() {
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemUnmute immersiveViewItemUnmute;
        C68042r.m213549l(this.tracking, C37003b.m110542b(this.videoData.m179091b(), "VideoExperienceVideoUnmute"));
        VideoExperienceCarousalQuery.InteractionAnalyticsV21 interactionAnalyticsV2 = this.videoData.getInteractionAnalyticsV2();
        VideoExperienceAnalyticEventV2Fragment videoExperienceAnalyticEventV2Fragment = (interactionAnalyticsV2 == null || (videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment = interactionAnalyticsV2.getVideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment()) == null || (immersiveViewItemUnmute = videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.getImmersiveViewItemUnmute()) == null) ? null : immersiveViewItemUnmute.getVideoExperienceAnalyticEventV2Fragment();
        if (videoExperienceAnalyticEventV2Fragment != null) {
            this.videoExperienceAnalyticProvider.m110569u("Travel Video", videoExperienceAnalyticEventV2Fragment.getPayload());
        }
    }

    @Override // ve3.InterfaceC77729e
    /* renamed from: b */
    public void mo138621b() {
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment videoExperienceCarousalImpressesionAnalyticsV2Fragment;
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedFullQuartile immersiveViewItemViewedFullQuartile;
        C68042r.m213549l(this.tracking, C37003b.m110541a(this.videoData.m179094e(), "VideoExperienceImmersiveVideoFull"));
        VideoExperienceCarousalQuery.ImpressionAnalyticsV21 impressionAnalyticsV2 = this.videoData.getImpressionAnalyticsV2();
        VideoExperienceImpressionAnalyticEventV2Fragment videoExperienceImpressionAnalyticEventV2Fragment = (impressionAnalyticsV2 == null || (videoExperienceCarousalImpressesionAnalyticsV2Fragment = impressionAnalyticsV2.getVideoExperienceCarousalImpressesionAnalyticsV2Fragment()) == null || (immersiveViewItemViewedFullQuartile = videoExperienceCarousalImpressesionAnalyticsV2Fragment.getImmersiveViewItemViewedFullQuartile()) == null) ? null : immersiveViewItemViewedFullQuartile.getVideoExperienceImpressionAnalyticEventV2Fragment();
        if (videoExperienceImpressionAnalyticEventV2Fragment != null) {
            this.videoExperienceAnalyticProvider.m110559k("Travel Video", videoExperienceImpressionAnalyticEventV2Fragment.getPayload());
        }
    }

    @Override // ve3.InterfaceC77729e
    /* renamed from: c */
    public void mo138622c() {
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment videoExperienceCarousalImpressesionAnalyticsV2Fragment;
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedFirstQuartile immersiveViewItemViewedFirstQuartile;
        C68042r.m213549l(this.tracking, C37003b.m110541a(this.videoData.m179094e(), "VideoExperienceImmersiveVideoFirstQuartile"));
        VideoExperienceCarousalQuery.ImpressionAnalyticsV21 impressionAnalyticsV2 = this.videoData.getImpressionAnalyticsV2();
        VideoExperienceImpressionAnalyticEventV2Fragment videoExperienceImpressionAnalyticEventV2Fragment = (impressionAnalyticsV2 == null || (videoExperienceCarousalImpressesionAnalyticsV2Fragment = impressionAnalyticsV2.getVideoExperienceCarousalImpressesionAnalyticsV2Fragment()) == null || (immersiveViewItemViewedFirstQuartile = videoExperienceCarousalImpressesionAnalyticsV2Fragment.getImmersiveViewItemViewedFirstQuartile()) == null) ? null : immersiveViewItemViewedFirstQuartile.getVideoExperienceImpressionAnalyticEventV2Fragment();
        if (videoExperienceImpressionAnalyticEventV2Fragment != null) {
            this.videoExperienceAnalyticProvider.m110559k("Travel Video", videoExperienceImpressionAnalyticEventV2Fragment.getPayload());
        }
    }

    @Override // ve3.InterfaceC77729e
    /* renamed from: d */
    public void mo138623d() {
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment videoExperienceCarousalImpressesionAnalyticsV2Fragment;
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedMidQuartile immersiveViewItemViewedMidQuartile;
        C68042r.m213549l(this.tracking, C37003b.m110541a(this.videoData.m179094e(), "VideoExperienceImmersiveVideoMidPoint"));
        VideoExperienceCarousalQuery.ImpressionAnalyticsV21 impressionAnalyticsV2 = this.videoData.getImpressionAnalyticsV2();
        VideoExperienceImpressionAnalyticEventV2Fragment videoExperienceImpressionAnalyticEventV2Fragment = (impressionAnalyticsV2 == null || (videoExperienceCarousalImpressesionAnalyticsV2Fragment = impressionAnalyticsV2.getVideoExperienceCarousalImpressesionAnalyticsV2Fragment()) == null || (immersiveViewItemViewedMidQuartile = videoExperienceCarousalImpressesionAnalyticsV2Fragment.getImmersiveViewItemViewedMidQuartile()) == null) ? null : immersiveViewItemViewedMidQuartile.getVideoExperienceImpressionAnalyticEventV2Fragment();
        if (videoExperienceImpressionAnalyticEventV2Fragment != null) {
            this.videoExperienceAnalyticProvider.m110559k("Travel Video", videoExperienceImpressionAnalyticEventV2Fragment.getPayload());
        }
    }

    @Override // ve3.InterfaceC77729e
    /* renamed from: e */
    public void mo138624e() {
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ScrollDown scrollDown;
        C68042r.m213549l(this.tracking, C37003b.m110542b(this.videoData.m179091b(), "VideoExperienceVideoNextSwipe"));
        VideoExperienceCarousalQuery.InteractionAnalyticsV21 interactionAnalyticsV2 = this.videoData.getInteractionAnalyticsV2();
        VideoExperienceAnalyticEventV2Fragment videoExperienceAnalyticEventV2Fragment = (interactionAnalyticsV2 == null || (videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment = interactionAnalyticsV2.getVideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment()) == null || (scrollDown = videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.getScrollDown()) == null) ? null : scrollDown.getVideoExperienceAnalyticEventV2Fragment();
        if (videoExperienceAnalyticEventV2Fragment != null) {
            this.videoExperienceAnalyticProvider.m110563o("Travel Video", videoExperienceAnalyticEventV2Fragment.getPayload());
        }
    }

    @Override // ve3.InterfaceC77729e
    /* renamed from: f */
    public void mo138625f() {
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.MoreOptions moreOptions;
        C68042r.m213549l(this.tracking, C37003b.m110542b(this.videoData.m179091b(), "VideoExperienceVideoMoreOptions"));
        VideoExperienceCarousalQuery.InteractionAnalyticsV21 interactionAnalyticsV2 = this.videoData.getInteractionAnalyticsV2();
        VideoExperienceAnalyticEventV2Fragment videoExperienceAnalyticEventV2Fragment = (interactionAnalyticsV2 == null || (videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment = interactionAnalyticsV2.getVideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment()) == null || (moreOptions = videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.getMoreOptions()) == null) ? null : moreOptions.getVideoExperienceAnalyticEventV2Fragment();
        if (videoExperienceAnalyticEventV2Fragment != null) {
            this.videoExperienceAnalyticProvider.m110561m("Travel Video", videoExperienceAnalyticEventV2Fragment.getPayload());
        }
    }

    @Override // ve3.InterfaceC77729e
    /* renamed from: g */
    public void mo138626g() {
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemPaused immersiveViewItemPaused;
        C68042r.m213549l(this.tracking, C37003b.m110542b(this.videoData.m179091b(), "VideoExperienceVideoPause"));
        VideoExperienceCarousalQuery.InteractionAnalyticsV21 interactionAnalyticsV2 = this.videoData.getInteractionAnalyticsV2();
        VideoExperienceAnalyticEventV2Fragment videoExperienceAnalyticEventV2Fragment = (interactionAnalyticsV2 == null || (videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment = interactionAnalyticsV2.getVideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment()) == null || (immersiveViewItemPaused = videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.getImmersiveViewItemPaused()) == null) ? null : immersiveViewItemPaused.getVideoExperienceAnalyticEventV2Fragment();
        if (videoExperienceAnalyticEventV2Fragment != null) {
            this.videoExperienceAnalyticProvider.m110564p("Travel Video", videoExperienceAnalyticEventV2Fragment.getPayload());
        }
    }

    @Override // ve3.InterfaceC77729e
    /* renamed from: h */
    public void mo138627h() {
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemPlay immersiveViewItemPlay;
        C68042r.m213549l(this.tracking, C37003b.m110542b(this.videoData.m179091b(), "VideoExperienceVideoPlay"));
        VideoExperienceCarousalQuery.InteractionAnalyticsV21 interactionAnalyticsV2 = this.videoData.getInteractionAnalyticsV2();
        VideoExperienceAnalyticEventV2Fragment videoExperienceAnalyticEventV2Fragment = (interactionAnalyticsV2 == null || (videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment = interactionAnalyticsV2.getVideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment()) == null || (immersiveViewItemPlay = videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.getImmersiveViewItemPlay()) == null) ? null : immersiveViewItemPlay.getVideoExperienceAnalyticEventV2Fragment();
        if (videoExperienceAnalyticEventV2Fragment != null) {
            this.videoExperienceAnalyticProvider.m110565q("Travel Video", videoExperienceAnalyticEventV2Fragment.getPayload());
        }
    }

    @Override // ve3.InterfaceC77729e
    /* renamed from: i */
    public void mo138628i() {
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment videoExperienceCarousalImpressesionAnalyticsV2Fragment;
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedStartQuartile immersiveViewItemViewedStartQuartile;
        C68042r.m213549l(this.tracking, C37003b.m110541a(this.videoData.m179094e(), "VideoExperienceImmersiveVideo"));
        VideoExperienceCarousalQuery.ImpressionAnalyticsV21 impressionAnalyticsV2 = this.videoData.getImpressionAnalyticsV2();
        VideoExperienceImpressionAnalyticEventV2Fragment videoExperienceImpressionAnalyticEventV2Fragment = (impressionAnalyticsV2 == null || (videoExperienceCarousalImpressesionAnalyticsV2Fragment = impressionAnalyticsV2.getVideoExperienceCarousalImpressesionAnalyticsV2Fragment()) == null || (immersiveViewItemViewedStartQuartile = videoExperienceCarousalImpressesionAnalyticsV2Fragment.getImmersiveViewItemViewedStartQuartile()) == null) ? null : immersiveViewItemViewedStartQuartile.getVideoExperienceImpressionAnalyticEventV2Fragment();
        if (videoExperienceImpressionAnalyticEventV2Fragment != null) {
            this.videoExperienceAnalyticProvider.m110559k("Travel Video", videoExperienceImpressionAnalyticEventV2Fragment.getPayload());
        }
    }

    @Override // ve3.InterfaceC77729e
    /* renamed from: j */
    public void mo138629j() {
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment videoExperienceCarousalImpressesionAnalyticsV2Fragment;
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedThirdQuartile immersiveViewItemViewedThirdQuartile;
        C68042r.m213549l(this.tracking, C37003b.m110541a(this.videoData.m179094e(), "VideoExperienceImmersiveVideoThirdQuartile"));
        VideoExperienceCarousalQuery.ImpressionAnalyticsV21 impressionAnalyticsV2 = this.videoData.getImpressionAnalyticsV2();
        VideoExperienceImpressionAnalyticEventV2Fragment videoExperienceImpressionAnalyticEventV2Fragment = (impressionAnalyticsV2 == null || (videoExperienceCarousalImpressesionAnalyticsV2Fragment = impressionAnalyticsV2.getVideoExperienceCarousalImpressesionAnalyticsV2Fragment()) == null || (immersiveViewItemViewedThirdQuartile = videoExperienceCarousalImpressesionAnalyticsV2Fragment.getImmersiveViewItemViewedThirdQuartile()) == null) ? null : immersiveViewItemViewedThirdQuartile.getVideoExperienceImpressionAnalyticEventV2Fragment();
        if (videoExperienceImpressionAnalyticEventV2Fragment != null) {
            this.videoExperienceAnalyticProvider.m110559k("Travel Video", videoExperienceImpressionAnalyticEventV2Fragment.getPayload());
        }
    }

    @Override // ve3.InterfaceC77729e
    /* renamed from: k */
    public void mo138630k() {
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ScrollUp scrollUp;
        C68042r.m213549l(this.tracking, C37003b.m110542b(this.videoData.m179091b(), "VideoExperienceVideoPreviousSwipe"));
        VideoExperienceCarousalQuery.InteractionAnalyticsV21 interactionAnalyticsV2 = this.videoData.getInteractionAnalyticsV2();
        VideoExperienceAnalyticEventV2Fragment videoExperienceAnalyticEventV2Fragment = (interactionAnalyticsV2 == null || (videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment = interactionAnalyticsV2.getVideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment()) == null || (scrollUp = videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.getScrollUp()) == null) ? null : scrollUp.getVideoExperienceAnalyticEventV2Fragment();
        if (videoExperienceAnalyticEventV2Fragment != null) {
            this.videoExperienceAnalyticProvider.m110563o("Travel Video", videoExperienceAnalyticEventV2Fragment.getPayload());
        }
    }

    @Override // ve3.InterfaceC77729e
    /* renamed from: l */
    public void mo138631l() {
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemMute immersiveViewItemMute;
        C68042r.m213549l(this.tracking, C37003b.m110542b(this.videoData.m179091b(), "VideoExperienceVideoMute"));
        VideoExperienceCarousalQuery.InteractionAnalyticsV21 interactionAnalyticsV2 = this.videoData.getInteractionAnalyticsV2();
        VideoExperienceAnalyticEventV2Fragment videoExperienceAnalyticEventV2Fragment = (interactionAnalyticsV2 == null || (videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment = interactionAnalyticsV2.getVideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment()) == null || (immersiveViewItemMute = videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.getImmersiveViewItemMute()) == null) ? null : immersiveViewItemMute.getVideoExperienceAnalyticEventV2Fragment();
        if (videoExperienceAnalyticEventV2Fragment != null) {
            this.videoExperienceAnalyticProvider.m110562n("Travel Video", videoExperienceAnalyticEventV2Fragment.getPayload());
        }
    }
}
