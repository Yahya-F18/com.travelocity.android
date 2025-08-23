package as2;

import a30.VideoAnalyticsPayload;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jf3.AbstractC36591b;
import jf3.EnumC36592c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rs2.AbstractC65936k;
import rs2.InterfaceC65938m;
import tz2.InterfaceC74590v;

/* compiled from: MarqueeVideoEventsTracker.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0014B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Las2/b;", "Lrs2/m;", "Ltz2/v;", "tracking", "", "pageName", "La30/q0;", "videoAnalyticsPayload", "Lkotlin/Function0;", "", "getCompletedLoops", "<init>", "(Ltz2/v;Ljava/lang/String;La30/q0;Lkotlin/jvm/functions/Function0;)V", "Ljf3/b$a;", "clickAction", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljf3/b$a;)V", "Lrs2/k;", "playbackUpdateMessage", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrs2/k;)V", "", "playedMs", "b", "(J)V", "Ltz2/v;", "Ljava/lang/String;", "La30/q0;", "d", "Lkotlin/jvm/functions/Function0;", "e", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as2.b */
/* loaded from: classes2.dex */
public final class C5362b implements InterfaceC65938m {

    /* renamed from: f */
    public static final int f29027f = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String pageName;

    /* renamed from: c, reason: from kotlin metadata */
    public final VideoAnalyticsPayload videoAnalyticsPayload;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Integer> getCompletedLoops;

    public C5362b(@NotNull InterfaceC74590v tracking, @NotNull String pageName, VideoAnalyticsPayload videoAnalyticsPayload, @NotNull Function0<Integer> getCompletedLoops) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(getCompletedLoops, "getCompletedLoops");
        this.tracking = tracking;
        this.pageName = pageName;
        this.videoAnalyticsPayload = videoAnalyticsPayload;
        this.getCompletedLoops = getCompletedLoops;
    }

    @Override // rs2.InterfaceC65938m
    /* renamed from: a */
    public void mo25007a(@NotNull AbstractC65936k playbackUpdateMessage) {
        Intrinsics.checkNotNullParameter(playbackUpdateMessage, "playbackUpdateMessage");
        int iIntValue = this.getCompletedLoops.invoke().intValue();
        boolean z14 = playbackUpdateMessage instanceof AbstractC65936k.OnVideoComplete;
        if (z14) {
            if (iIntValue != 1) {
                return;
            }
        } else if (iIntValue != 0) {
            return;
        }
        if (playbackUpdateMessage instanceof AbstractC65936k.b) {
            InterfaceC74590v interfaceC74590v = this.tracking;
            String str = this.pageName;
            VideoAnalyticsPayload videoAnalyticsPayload = this.videoAnalyticsPayload;
            C5361a.m25005i(interfaceC74590v, str, videoAnalyticsPayload != null ? videoAnalyticsPayload.getVideoPresentedAnalytics() : null);
            return;
        }
        boolean z15 = playbackUpdateMessage instanceof AbstractC65936k.a;
        if (!z15 && !z14) {
            throw new NoWhenBranchMatchedException();
        }
        double percentage = z15 ? ((AbstractC65936k.a) playbackUpdateMessage).getPercentage() : 100.0d;
        InterfaceC74590v interfaceC74590v2 = this.tracking;
        String str2 = this.pageName;
        VideoAnalyticsPayload videoAnalyticsPayload2 = this.videoAnalyticsPayload;
        C5361a.m25004h(interfaceC74590v2, str2, videoAnalyticsPayload2 != null ? videoAnalyticsPayload2.getVideoProgressAnalytics() : null, percentage);
    }

    @Override // rs2.InterfaceC65938m
    /* renamed from: b */
    public void mo25008b(long playedMs) {
        double d14 = playedMs / 1000;
        InterfaceC74590v interfaceC74590v = this.tracking;
        String str = this.pageName;
        VideoAnalyticsPayload videoAnalyticsPayload = this.videoAnalyticsPayload;
        C5361a.m25000d(interfaceC74590v, str, videoAnalyticsPayload != null ? videoAnalyticsPayload.getVideoBufferingAnalytics() : null, d14);
    }

    /* renamed from: c */
    public void m25009c(@NotNull AbstractC36591b.OnClick clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        if (clickAction.getActionOrigin() == EnumC36592c.f140384e) {
            return;
        }
        C5361a.m24997a(clickAction.getElementType(), this.tracking, this.pageName, this.videoAnalyticsPayload);
    }
}
