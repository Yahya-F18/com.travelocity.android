package pu2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cp0.ResendConfirmationSelected;
import jn0.BookingSummaryPresented;
import jn0.Event;
import k50.TripsUIEGClickstreamEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wn0.CopyBookingInformationSelected;

/* compiled from: BookingSummaryEventUtil.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lk50/g;", "Lwn0/a;", "b", "(Lk50/g;)Lwn0/a;", "Lcp0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lk50/g;)Lcp0/b;", "Ljn0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lk50/g;)Ljn0/a;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pu2.m */
/* loaded from: classes2.dex */
public final class C61032m {
    @NotNull
    /* renamed from: a */
    public static final BookingSummaryPresented m190683a(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        String eventType = tripsUIEGClickstreamEvent.getEventType();
        String eventName = tripsUIEGClickstreamEvent.getEventName();
        String eventVersion = tripsUIEGClickstreamEvent.getEventVersion();
        String eventCategory = tripsUIEGClickstreamEvent.getEventCategory();
        String actionLocation = tripsUIEGClickstreamEvent.getActionLocation();
        if (actionLocation == null) {
            actionLocation = "";
        }
        return new BookingSummaryPresented(new Event(eventType, eventCategory, eventName, eventVersion, actionLocation, null, null, null, 224, null));
    }

    @NotNull
    /* renamed from: b */
    public static final CopyBookingInformationSelected m190684b(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        String eventType = tripsUIEGClickstreamEvent.getEventType();
        String eventName = tripsUIEGClickstreamEvent.getEventName();
        String eventVersion = tripsUIEGClickstreamEvent.getEventVersion();
        String eventCategory = tripsUIEGClickstreamEvent.getEventCategory();
        String actionLocation = tripsUIEGClickstreamEvent.getActionLocation();
        if (actionLocation == null) {
            actionLocation = "";
        }
        return new CopyBookingInformationSelected(new wn0.Event(eventType, eventCategory, eventName, eventVersion, actionLocation, null, null, null, 224, null));
    }

    @NotNull
    /* renamed from: c */
    public static final ResendConfirmationSelected m190685c(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        String eventType = tripsUIEGClickstreamEvent.getEventType();
        String eventName = tripsUIEGClickstreamEvent.getEventName();
        String eventVersion = tripsUIEGClickstreamEvent.getEventVersion();
        String eventCategory = tripsUIEGClickstreamEvent.getEventCategory();
        String actionLocation = tripsUIEGClickstreamEvent.getActionLocation();
        if (actionLocation == null) {
            actionLocation = "";
        }
        return new ResendConfirmationSelected(new cp0.Event(eventType, eventCategory, eventName, eventVersion, actionLocation, null, null, null, 224, null));
    }
}
