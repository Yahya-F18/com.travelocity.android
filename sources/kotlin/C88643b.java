package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileAdditionalTravelerViewAction;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileCheckboxAnalyticEvent;
import tm.UniversalProfileCloseAction;
import tm.UniversalProfileCloseButton;
import tm.UniversalProfileErrorResponse;
import tm.UniversalProfileImpressionAnalyticEvent;
import tm.UniversalProfileInteractionAnalyticEvent;
import tm.UniversalProfilePageViewAnalyticEvent;
import tm.UniversalProfileSuccessResponse;
import tz2.InterfaceC74590v;

/* compiled from: ClickStreamCommon.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000b\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000e\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0011\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a'\u0010 \u001a\u00020\u00042\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b \u0010!\u001a\u001d\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Ltm/u1;", "analytics", "Ltz2/v;", "tracking", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltm/u1;Ltz2/v;)V", "Ltm/s3;", "b", "(Ltm/s3;Ltz2/v;)V", "Ltm/o9;", "e", "(Ltm/o9;Ltz2/v;)V", "Ltm/n8;", "d", "(Ltm/n8;Ltz2/v;)V", "Ltm/za;", PhoneLaunchActivity.TAG, "(Ltm/za;Ltz2/v;)V", "Ltm/x3$a;", "action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltm/x3$a;Ltz2/v;)V", "", "expandedState", "collapsedAnalytics", "expandedAnalytics", "g", "(ZLtm/u1;Ltm/u1;Ltz2/v;)V", "", "Ltm/a1$a;", "analyticsList", "j", "(Ljava/util/List;Ltz2/v;)V", "Ltm/jd;", "successResponse", "i", "(Ltm/jd;Ltz2/v;)V", "Ltm/r7;", "errorResponse", "h", "(Ltm/r7;Ltz2/v;)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zv1.b */
/* loaded from: classes18.dex */
public final class C88643b {
    /* renamed from: a */
    public static final void m278525a(UniversalProfileAnalyticEvent universalProfileAnalyticEvent, @NotNull InterfaceC74590v tracking) {
        Event eventM278536b;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (universalProfileAnalyticEvent == null || (eventM278536b = C88646c.m278536b(universalProfileAnalyticEvent)) == null) {
            return;
        }
        tracking.track(eventM278536b, universalProfileAnalyticEvent.getPayload().toString());
    }

    /* renamed from: b */
    public static final void m278526b(@NotNull UniversalProfileCheckboxAnalyticEvent analytics, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Event eventM278537c = C88646c.m278537c(analytics);
        if (eventM278537c != null) {
            tracking.track(eventM278537c, analytics.getPayload().toString());
        }
    }

    /* renamed from: c */
    public static final void m278527c(UniversalProfileCloseButton.Action action, @NotNull InterfaceC74590v tracking) {
        UniversalProfileCloseAction.Analytic analytic;
        UniversalProfileCloseAction universalProfileCloseAction;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        UniversalProfileAnalyticEvent universalProfileAnalyticEvent = null;
        List<UniversalProfileCloseAction.Analytic> listM231931a = (action == null || (universalProfileCloseAction = action.getUniversalProfileCloseAction()) == null) ? null : universalProfileCloseAction.m231931a();
        if (listM231931a != null && (analytic = (UniversalProfileCloseAction.Analytic) CollectionsKt.m123361v0(listM231931a)) != null) {
            universalProfileAnalyticEvent = analytic.getUniversalProfileAnalyticEvent();
        }
        if (universalProfileAnalyticEvent != null) {
            m278525a(universalProfileAnalyticEvent, tracking);
        }
    }

    /* renamed from: d */
    public static final void m278528d(UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent, @NotNull InterfaceC74590v tracking) {
        Event eventM278538d;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (universalProfileImpressionAnalyticEvent == null || (eventM278538d = C88646c.m278538d(universalProfileImpressionAnalyticEvent)) == null) {
            return;
        }
        tracking.track(eventM278538d, universalProfileImpressionAnalyticEvent.getPayload().toString());
    }

    /* renamed from: e */
    public static final void m278529e(UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent, @NotNull InterfaceC74590v tracking) {
        Event eventM278539e;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (universalProfileInteractionAnalyticEvent == null || (eventM278539e = C88646c.m278539e(universalProfileInteractionAnalyticEvent)) == null) {
            return;
        }
        tracking.track(eventM278539e, universalProfileInteractionAnalyticEvent.getPayload().toString());
    }

    /* renamed from: f */
    public static final void m278530f(UniversalProfilePageViewAnalyticEvent universalProfilePageViewAnalyticEvent, @NotNull InterfaceC74590v tracking) {
        Event eventM278540f;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (universalProfilePageViewAnalyticEvent == null || (eventM278540f = C88646c.m278540f(universalProfilePageViewAnalyticEvent)) == null) {
            return;
        }
        tracking.track(eventM278540f, universalProfilePageViewAnalyticEvent.getPayload().toString());
    }

    /* renamed from: g */
    public static final void m278531g(boolean z14, UniversalProfileAnalyticEvent universalProfileAnalyticEvent, UniversalProfileAnalyticEvent universalProfileAnalyticEvent2, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (z14) {
            universalProfileAnalyticEvent = universalProfileAnalyticEvent2;
        }
        if (universalProfileAnalyticEvent != null) {
            m278525a(universalProfileAnalyticEvent, tracking);
        }
    }

    /* renamed from: h */
    public static final void m278532h(@NotNull UniversalProfileErrorResponse errorResponse, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        UniversalProfileErrorResponse.ClickstreamAnalytic clickstreamAnalytic = (UniversalProfileErrorResponse.ClickstreamAnalytic) CollectionsKt.firstOrNull(errorResponse.m231789c());
        UniversalProfileAnalyticEvent universalProfileAnalyticEvent = clickstreamAnalytic != null ? clickstreamAnalytic.getUniversalProfileAnalyticEvent() : null;
        if (universalProfileAnalyticEvent != null) {
            m278525a(universalProfileAnalyticEvent, tracking);
        }
    }

    /* renamed from: i */
    public static final void m278533i(@NotNull UniversalProfileSuccessResponse successResponse, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(successResponse, "successResponse");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        UniversalProfileSuccessResponse.ClickstreamAnalytic clickstreamAnalytic = (UniversalProfileSuccessResponse.ClickstreamAnalytic) CollectionsKt.firstOrNull(successResponse.m231405b());
        UniversalProfileAnalyticEvent universalProfileAnalyticEvent = clickstreamAnalytic != null ? clickstreamAnalytic.getUniversalProfileAnalyticEvent() : null;
        if (universalProfileAnalyticEvent != null) {
            m278525a(universalProfileAnalyticEvent, tracking);
        }
    }

    /* renamed from: j */
    public static final void m278534j(List<UniversalProfileAdditionalTravelerViewAction.Analytic> list, @NotNull InterfaceC74590v tracking) {
        UniversalProfileAdditionalTravelerViewAction.Analytic analytic;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        UniversalProfileAnalyticEvent universalProfileAnalyticEvent = (list == null || (analytic = (UniversalProfileAdditionalTravelerViewAction.Analytic) CollectionsKt.firstOrNull(list)) == null) ? null : analytic.getUniversalProfileAnalyticEvent();
        if (universalProfileAnalyticEvent != null) {
            m278525a(universalProfileAnalyticEvent, tracking);
        }
    }
}
