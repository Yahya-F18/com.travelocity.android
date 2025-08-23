package com.expedia.bookings.loyalty.onboarding;

import av0.AppOnboardingSigninSelected;
import bv0.AppOnboardingUniversalLoginViewed;
import bv0.Experience;
import com.expedia.bookings.data.SuggestionResultType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import cv0.AppOnboardingViewed;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import zu0.AppOnboardingDismissSelected;
import zu0.Event;

/* compiled from: OnboardingClickstreamTrackingProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\f\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/OnboardingClickstreamTrackingProvider;", "", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "", "reportAppOnboardingViewedEvent", "(Ljava/lang/String;)V", "reportAppOnboardingSignInSelected", "reportAppOnboardingDismissSelected", "reportAppOnboardingUniversalLoginViewed", "Ltz2/v;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OnboardingClickstreamTrackingProvider {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC74590v tracking;

    public OnboardingClickstreamTrackingProvider(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
    }

    public static /* synthetic */ void reportAppOnboardingDismissSelected$default(OnboardingClickstreamTrackingProvider onboardingClickstreamTrackingProvider, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        onboardingClickstreamTrackingProvider.reportAppOnboardingDismissSelected(str);
    }

    public static /* synthetic */ void reportAppOnboardingSignInSelected$default(OnboardingClickstreamTrackingProvider onboardingClickstreamTrackingProvider, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        onboardingClickstreamTrackingProvider.reportAppOnboardingSignInSelected(str);
    }

    public static /* synthetic */ void reportAppOnboardingUniversalLoginViewed$default(OnboardingClickstreamTrackingProvider onboardingClickstreamTrackingProvider, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        onboardingClickstreamTrackingProvider.reportAppOnboardingUniversalLoginViewed(str);
    }

    public static /* synthetic */ void reportAppOnboardingViewedEvent$default(OnboardingClickstreamTrackingProvider onboardingClickstreamTrackingProvider, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        onboardingClickstreamTrackingProvider.reportAppOnboardingViewedEvent(str);
    }

    public final void reportAppOnboardingDismissSelected(String serverPayload) {
        this.tracking.track(new AppOnboardingDismissSelected(new Event(null, null, null, null, 15, null)), serverPayload);
    }

    public final void reportAppOnboardingSignInSelected(String serverPayload) {
        this.tracking.track(new AppOnboardingSigninSelected(new av0.Event(null, null, null, null, 15, null)), serverPayload);
    }

    public final void reportAppOnboardingUniversalLoginViewed(String serverPayload) {
        this.tracking.track(new AppOnboardingUniversalLoginViewed(new bv0.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new Experience(OnboardingClickstreamTrackingProviderKt.UNIVERSAL_LOGIN_PAGE_NAME)), serverPayload);
    }

    public final void reportAppOnboardingViewedEvent(String serverPayload) {
        this.tracking.track(new AppOnboardingViewed(new cv0.Event(null, null, null, null, 15, null)), serverPayload);
    }
}
