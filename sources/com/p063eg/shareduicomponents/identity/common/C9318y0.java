package com.p063eg.shareduicomponents.identity.common;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p251fw.DeletePhoneNumberAnalyticEvent;
import p251fw.IdentityAnalyticsOutcomeEvent;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import tz2.InterfaceC74590v;

/* compiled from: IdentityClickStreamTracking.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\r\u001a\u00020\u0003*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u000f\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\b¨\u0006\u0010"}, m122960d2 = {"Lfw/t7;", "Ltz2/v;", "tracking", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lfw/t7;Ltz2/v;)V", "Lfw/v7;", "d", "(Lfw/v7;Ltz2/v;)V", "Lfw/u0;", "b", "(Lfw/u0;Ltz2/v;)V", "Lfw/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfw/h;Ltz2/v;)V", "e", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.identity.common.y0 */
/* loaded from: classes19.dex */
public final class C9318y0 {
    /* renamed from: a */
    public static final void m36581a(@NotNull DeletePhoneNumberAnalyticEvent deletePhoneNumberAnalyticEvent, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(deletePhoneNumberAnalyticEvent, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Event eventM36575a = C9314w0.m36575a(deletePhoneNumberAnalyticEvent);
        if (eventM36575a != null) {
            tracking.track(eventM36575a, deletePhoneNumberAnalyticEvent.getPayload());
        }
    }

    /* renamed from: b */
    public static final void m36582b(@NotNull IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(identityAnalyticsOutcomeEvent, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Event eventM36576b = C9314w0.m36576b(identityAnalyticsOutcomeEvent);
        if (eventM36576b != null) {
            tracking.track(eventM36576b, identityAnalyticsOutcomeEvent.getPayload());
        }
    }

    /* renamed from: c */
    public static final void m36583c(@NotNull LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(loginAnalyticsImpressionEvent, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Event eventM36577c = C9314w0.m36577c(loginAnalyticsImpressionEvent);
        if (eventM36577c != null) {
            tracking.track(eventM36577c, loginAnalyticsImpressionEvent.getPayload());
        }
    }

    /* renamed from: d */
    public static final void m36584d(@NotNull LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(loginAnalyticsInteractionEvent, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Event eventM36578d = C9314w0.m36578d(loginAnalyticsInteractionEvent);
        if (eventM36578d != null) {
            tracking.track(eventM36578d, loginAnalyticsInteractionEvent.getPayload());
        }
    }

    /* renamed from: e */
    public static final void m36585e(@NotNull LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(loginAnalyticsInteractionEvent, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Event eventM36579e = C9314w0.m36579e(loginAnalyticsInteractionEvent);
        if (eventM36579e != null) {
            tracking.track(eventM36579e, loginAnalyticsInteractionEvent.getPayload());
        }
    }
}
