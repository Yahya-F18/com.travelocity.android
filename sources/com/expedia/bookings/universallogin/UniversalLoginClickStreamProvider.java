package com.expedia.bookings.universallogin;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.legacy.omnitureData.AppAnalyticsFactory;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.p063eg.clickstream.schema_v4.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import v03.InterfaceC76997c;
import yp0.FormPresented;

/* compiled from: UniversalLoginClickStreamProvider.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/UniversalLoginClickStreamProvider;", "Lv03/c;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/analytics/legacy/omnitureData/AppAnalyticsFactory;", "appAnalyticsFactory", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/analytics/legacy/omnitureData/AppAnalyticsFactory;)V", "Lcom/expedia/analytics/legacy/AppAnalytics;", "getFreshTrackingObject", "()Lcom/expedia/analytics/legacy/AppAnalytics;", "", "isTurnedOn", "()Z", "Lcom/eg/clickstream/schema_v4/Event;", "event", "", "payload", "", "sendV4ClickStreamEvent", "(Lcom/eg/clickstream/schema_v4/Event;Ljava/lang/String;)V", "sendV4ClickStreamEventWithoutTNLCheck", "sendV4FormPresented", "(Ljava/lang/String;)V", "eventName", "sendV4EmptyClickStreamEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/eg/clickstream/schema_v5/Event;", "sendV5ClickStreamEvent", "(Lcom/eg/clickstream/schema_v5/Event;Ljava/lang/String;)V", "sendV5ClickStreamEventWithoutTNLCheck", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/analytics/legacy/omnitureData/AppAnalyticsFactory;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UniversalLoginClickStreamProvider implements InterfaceC76997c {
    public static final int $stable = 8;

    @NotNull
    private final AppAnalyticsFactory appAnalyticsFactory;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public UniversalLoginClickStreamProvider(@NotNull TnLEvaluator tnLEvaluator, @NotNull AppAnalyticsFactory appAnalyticsFactory) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(appAnalyticsFactory, "appAnalyticsFactory");
        this.tnLEvaluator = tnLEvaluator;
        this.appAnalyticsFactory = appAnalyticsFactory;
    }

    private final AppAnalytics getFreshTrackingObject() {
        return this.appAnalyticsFactory.build();
    }

    private final boolean isTurnedOn() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.UNIVERSAL_LOGIN_CLICKSTREAM, false, 2, null);
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @Override // v03.InterfaceC76997c
    public void sendV4ClickStreamEvent(Event event, String payload) {
        if (isTurnedOn()) {
            getFreshTrackingObject().trackClickStream(event, payload);
        }
    }

    @Override // v03.InterfaceC76997c
    public void sendV4ClickStreamEventWithoutTNLCheck(Event event, String payload) {
        getFreshTrackingObject().trackClickStream(event, payload);
    }

    @Override // v03.InterfaceC76997c
    public void sendV4EmptyClickStreamEvent(String eventName, String payload) {
        if (isTurnedOn() && C41405k.m130399B(eventName, "form.presented", false, 2, null)) {
            getFreshTrackingObject().trackClickStream(new FormPresented(new yp0.Event(null, null, null, 7, null)), payload);
        }
    }

    @Override // v03.InterfaceC76997c
    public void sendV4FormPresented(String payload) {
        getFreshTrackingObject().trackClickStream(new FormPresented(new yp0.Event(null, null, null, 7, null)), payload);
    }

    @Override // v03.InterfaceC76997c
    public void sendV5ClickStreamEvent(com.p063eg.clickstream.schema_v5.Event event, String payload) {
        if (isTurnedOn()) {
            getFreshTrackingObject().trackClickStream(event, payload);
        }
    }

    @Override // v03.InterfaceC76997c
    public void sendV5ClickStreamEventWithoutTNLCheck(com.p063eg.clickstream.schema_v5.Event event, String payload) {
        getFreshTrackingObject().trackClickStream(event, payload);
    }
}
