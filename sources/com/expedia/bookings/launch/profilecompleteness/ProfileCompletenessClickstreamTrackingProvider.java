package com.expedia.bookings.launch.profilecompleteness;

import com.p063eg.clickstream.Tracker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sd1.UserAccountCommunicationsClosed;
import td1.UserAccountCommunicationsFailed;
import ud1.UserAccountCommunicationsModuleClosed;
import vd1.UserAccountCommunicationsPresented;
import wd1.UserAccountCommunicationsSelected;
import yd1.UserAccountCommunicationsSucceeded;

/* compiled from: ProfileCompletenessClickstreamTrackingProvider.kt */
@kotlin.Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessClickstreamTrackingProvider;", "", "tracker", "Lcom/eg/clickstream/Tracker;", "payloadProvider", "Lcom/expedia/bookings/launch/profilecompleteness/LoyaltyProfileCompletenessPayloadProvider;", "<init>", "(Lcom/eg/clickstream/Tracker;Lcom/expedia/bookings/launch/profilecompleteness/LoyaltyProfileCompletenessPayloadProvider;)V", "trackImpressionEvent", "", "trackDismissEvent", "trackPostponedEvent", "trackPrimaryButtonClicked", "trackSuccessfulMutation", "trackFailedMutation", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileCompletenessClickstreamTrackingProvider {
    public static final int $stable = 8;

    @NotNull
    private final LoyaltyProfileCompletenessPayloadProvider payloadProvider;

    @NotNull
    private final Tracker tracker;

    public ProfileCompletenessClickstreamTrackingProvider(@NotNull Tracker tracker, @NotNull LoyaltyProfileCompletenessPayloadProvider payloadProvider) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(payloadProvider, "payloadProvider");
        this.tracker = tracker;
        this.payloadProvider = payloadProvider;
    }

    public final void trackDismissEvent() {
        ud1.Event event = new ud1.Event(null, null, null, "Get Emails (onboarding)", null, 23, null);
        this.tracker.track(new UserAccountCommunicationsModuleClosed(event, new ud1.Experience("Home")), this.payloadProvider.createJsonFromPayloadData(this.payloadProvider.createPayloadData(event.getEventName(), event.getEventType(), event.getEventVersion())));
    }

    public final void trackFailedMutation() {
        td1.Event event = new td1.Event(null, null, null, "Get Emails (onboarding)", null, 23, null);
        this.tracker.track(new UserAccountCommunicationsFailed(event, new td1.Experience("Home")), this.payloadProvider.createJsonFromPayloadData(this.payloadProvider.createPayloadData(event.getEventName(), event.getEventType(), event.getEventVersion())));
    }

    public final void trackImpressionEvent() {
        vd1.Event event = new vd1.Event(null, null, null, "Get Emails (onboarding)", null, 23, null);
        this.tracker.track(new UserAccountCommunicationsPresented(event, new vd1.Experience("Home")), this.payloadProvider.createJsonFromPayloadData(this.payloadProvider.createPayloadData(event.getEventName(), event.getEventType(), event.getEventVersion())));
    }

    public final void trackPostponedEvent() {
        sd1.Event event = new sd1.Event(null, null, null, "Get Emails (onboarding)", null, 23, null);
        this.tracker.track(new UserAccountCommunicationsClosed(event, new sd1.Experience("Home")), this.payloadProvider.createJsonFromPayloadData(this.payloadProvider.createPayloadData(event.getEventName(), event.getEventType(), event.getEventVersion())));
    }

    public final void trackPrimaryButtonClicked() {
        wd1.Event event = new wd1.Event(null, null, null, "Get Emails (onboarding)", null, 23, null);
        this.tracker.track(new UserAccountCommunicationsSelected(event, new wd1.Experience("Home")), this.payloadProvider.createJsonFromPayloadData(this.payloadProvider.createPayloadData(event.getEventName(), event.getEventType(), event.getEventVersion())));
    }

    public final void trackSuccessfulMutation() {
        yd1.Event event = new yd1.Event(null, null, null, "Get Emails (onboarding)", null, 23, null);
        this.tracker.track(new UserAccountCommunicationsSucceeded(event, new yd1.Experience("Home")), this.payloadProvider.createJsonFromPayloadData(this.payloadProvider.createPayloadData(event.getEventName(), event.getEventType(), event.getEventVersion())));
    }
}
