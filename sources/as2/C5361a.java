package as2;

import a30.VideoAnalyticsPayload;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hf1.VideoMuteSelected;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lf1.VideoPauseSelected;
import lf3.AbstractC43826c;
import of1.VideoPlaySelected;
import org.jetbrains.annotations.NotNull;
import pf1.VideoPlaybackUpdated;
import qr2.EnumC62975a;
import rf1.VideoPresented;
import s91.Event;
import s91.Experience;
import s91.PublisherAdPresented;
import se1.VideoBufferingInitiated;
import se1.VideoListItem;
import t91.PublisherAdSelected;
import tz2.InterfaceC74590v;
import yf1.VideoUnmuteSelected;

/* compiled from: MarqueeClickStreamUtils.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a)\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\r\u001a)\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\r\u001a'\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\r\u001a1\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0015\u001a'\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\r\u001a/\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Llf3/c;", "egdsTeamControlElementType", "Ltz2/v;", "tracking", "", "pageName", "La30/q0;", "videoAnalyticsPayload", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llf3/c;Ltz2/v;Ljava/lang/String;La30/q0;)V", "analyticsPayload", PhoneLaunchActivity.TAG, "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;)V", "g", "e", "j", "b", "", "percentage", "h", "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;D)V", "d", "i", "Lqr2/a;", "actionLocation", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Lqr2/a;)V", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as2.a */
/* loaded from: classes2.dex */
public final class C5361a {
    /* renamed from: a */
    public static final void m24997a(@NotNull AbstractC43826c egdsTeamControlElementType, @NotNull InterfaceC74590v tracking, @NotNull String pageName, VideoAnalyticsPayload videoAnalyticsPayload) {
        Intrinsics.checkNotNullParameter(egdsTeamControlElementType, "egdsTeamControlElementType");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (egdsTeamControlElementType instanceof AbstractC43826c.Pause) {
            m25002f(tracking, pageName, videoAnalyticsPayload != null ? videoAnalyticsPayload.getVideoPauseAnalytics() : null);
            return;
        }
        if (egdsTeamControlElementType instanceof AbstractC43826c.Play) {
            m25003g(tracking, pageName, videoAnalyticsPayload != null ? videoAnalyticsPayload.getVideoPlayAnalytics() : null);
        } else if (egdsTeamControlElementType instanceof AbstractC43826c.Mute) {
            m25001e(tracking, pageName, videoAnalyticsPayload != null ? videoAnalyticsPayload.getVideoMuteAnalytics() : null);
        } else if (egdsTeamControlElementType instanceof AbstractC43826c.UnMute) {
            m25006j(tracking, pageName, videoAnalyticsPayload != null ? videoAnalyticsPayload.getVideoUnmuteAnalytics() : null);
        }
    }

    /* renamed from: b */
    public static final void m24998b(@NotNull InterfaceC74590v tracking, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        tracking.track(PublisherAdPresented.INSTANCE.m213716a(new Event(null, null, null, null, null, 31, null), new Experience(pageName)).m213715a(), str);
    }

    /* renamed from: c */
    public static final void m24999c(@NotNull InterfaceC74590v tracking, @NotNull String pageName, String str, @NotNull EnumC62975a actionLocation) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(actionLocation, "actionLocation");
        tracking.track(PublisherAdSelected.INSTANCE.m224509a(new t91.Event(null, null, null, null, actionLocation.name(), null, 47, null), new t91.Experience(pageName)).m224508a(), str);
    }

    /* renamed from: d */
    public static final void m25000d(@NotNull InterfaceC74590v tracking, @NotNull String pageName, String str, double d14) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        VideoBufferingInitiated videoBufferingInitiatedM214538a = VideoBufferingInitiated.INSTANCE.m214541a(new se1.Event(null, null, null, null, null, 31, null), new se1.Experience(pageName)).m214538a();
        videoBufferingInitiatedM214538a.m214537a(new VideoListItem[]{new VideoListItem(Double.valueOf(d14))});
        tracking.track(videoBufferingInitiatedM214538a, str);
    }

    /* renamed from: e */
    public static final void m25001e(InterfaceC74590v interfaceC74590v, String str, String str2) {
        interfaceC74590v.track(VideoMuteSelected.INSTANCE.m94815a(new hf1.Event(null, null, null, null, null, 31, null), new hf1.Experience(str)).m94813a(), str2);
    }

    /* renamed from: f */
    public static final void m25002f(InterfaceC74590v interfaceC74590v, String str, String str2) {
        interfaceC74590v.track(VideoPauseSelected.INSTANCE.m137462a(new lf1.Event(null, null, null, null, null, 31, null), new lf1.Experience(str)).m137460a(), str2);
    }

    /* renamed from: g */
    public static final void m25003g(InterfaceC74590v interfaceC74590v, String str, String str2) {
        interfaceC74590v.track(VideoPlaySelected.INSTANCE.m179509a(new of1.Event(null, null, null, null, null, 31, null), new of1.Experience(str)).m179507a(), str2);
    }

    /* renamed from: h */
    public static final void m25004h(@NotNull InterfaceC74590v tracking, @NotNull String pageName, String str, double d14) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        tracking.track(VideoPlaybackUpdated.INSTANCE.m187368a(new pf1.Event(null, null, null, null, null, 31, null), new pf1.Experience(pageName), new pf1.VideoListItem[]{new pf1.VideoListItem(Double.valueOf(d14))}).m187366a(), str);
    }

    /* renamed from: i */
    public static final void m25005i(@NotNull InterfaceC74590v tracking, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        tracking.track(VideoPresented.INSTANCE.m204464a(new rf1.Event(null, null, null, null, null, 31, null), new rf1.Experience(pageName)).m204463a(), str);
    }

    /* renamed from: j */
    public static final void m25006j(InterfaceC74590v interfaceC74590v, String str, String str2) {
        interfaceC74590v.track(VideoUnmuteSelected.INSTANCE.m268165a(new yf1.Event(null, null, null, null, null, 31, null), new yf1.Experience(str)).m268163a(), str2);
    }
}
