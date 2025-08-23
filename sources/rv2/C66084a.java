package rv2;

import android.location.Location;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ex2.TypeaheadItem;
import k50.TripsUIClickstreamAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lo0.Event;
import lo0.LocationSharingPresented;
import ma.AbstractC46506w0;
import md0.CoordinatesInput;
import md0.TripsUIRideShareLocationInput;
import mo0.AdditionalContext;
import mo0.LocationSharingSelected;
import mo0.UserInterface;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIButton;
import v80.TripsUITripItemRideShareSummaryResponse;

/* compiled from: Extensions.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\n*\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f\"\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u0000*\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"\u0015\u0010\u0017\u001a\u00020\u0014*\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\"\u0015\u0010\u001c\u001a\u00020\u0019*\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0015\u0010\u001e\u001a\u00020\u0019*\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, m122960d2 = {"Lk50/c;", "Llo0/b;", "e", "(Lk50/c;)Llo0/b;", "", "permissionType", "Lmo0/c;", PhoneLaunchActivity.TAG, "(Lk50/c;Ljava/lang/String;)Lmo0/c;", "Landroid/location/Location;", "Lmd0/ak4;", "g", "(Landroid/location/Location;)Lmd0/ak4;", "Lex2/n;", "h", "(Lex2/n;)Lmd0/ak4;", "Lv80/r0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv80/r0$c;)Lk50/c;", "analytics", "Lt50/c1;", "b", "(Lv80/r0$c;)Lt50/c1;", "button", "Lv80/r0$b;", "Ln10/a;", "d", "(Lv80/r0$b;)Ln10/a;", "pickupField", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dropoffField", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rv2.a */
/* loaded from: classes2.dex */
public final class C66084a {
    /* renamed from: a */
    public static final TripsUIClickstreamAnalytics m207302a(@NotNull TripsUITripItemRideShareSummaryResponse.RequestLocation requestLocation) {
        Intrinsics.checkNotNullParameter(requestLocation, "<this>");
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = m207303b(requestLocation).getClickstreamAnalytics();
        if (clickstreamAnalytics != null) {
            return clickstreamAnalytics.getTripsUIClickstreamAnalytics();
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final TripsUIButton m207303b(@NotNull TripsUITripItemRideShareSummaryResponse.RequestLocation requestLocation) {
        Intrinsics.checkNotNullParameter(requestLocation, "<this>");
        return requestLocation.getTripsUITripItemRideShareRequestLocationContent().getButton().getButton().getTripsUIButton();
    }

    @NotNull
    /* renamed from: c */
    public static final EgdsSearchFormLocationField m207304c(@NotNull TripsUITripItemRideShareSummaryResponse.LocationSelectorGroup locationSelectorGroup) {
        Intrinsics.checkNotNullParameter(locationSelectorGroup, "<this>");
        return locationSelectorGroup.getTripsUILocationSelectorGroup().getDropoffLocationSelector().getEgdsSearchFormLocationField();
    }

    @NotNull
    /* renamed from: d */
    public static final EgdsSearchFormLocationField m207305d(@NotNull TripsUITripItemRideShareSummaryResponse.LocationSelectorGroup locationSelectorGroup) {
        Intrinsics.checkNotNullParameter(locationSelectorGroup, "<this>");
        return locationSelectorGroup.getTripsUILocationSelectorGroup().getPickupLocationSelector().getEgdsSearchFormLocationField();
    }

    @NotNull
    /* renamed from: e */
    public static final LocationSharingPresented m207306e(@NotNull TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(tripsUIClickstreamAnalytics, "<this>");
        return new LocationSharingPresented(new Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    @NotNull
    /* renamed from: f */
    public static final LocationSharingSelected m207307f(@NotNull TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics, @NotNull String permissionType) {
        Intrinsics.checkNotNullParameter(tripsUIClickstreamAnalytics, "<this>");
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        return new LocationSharingSelected(new mo0.Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null), new AdditionalContext(new UserInterface(permissionType)));
    }

    @NotNull
    /* renamed from: g */
    public static final TripsUIRideShareLocationInput m207308g(@NotNull Location location) {
        Intrinsics.checkNotNullParameter(location, "<this>");
        return new TripsUIRideShareLocationInput(AbstractC46506w0.INSTANCE.m146519c(new CoordinatesInput(location.getLatitude(), location.getLongitude())), null, 2, null);
    }

    @NotNull
    /* renamed from: h */
    public static final TripsUIRideShareLocationInput m207309h(@NotNull TypeaheadItem typeaheadItem) {
        Intrinsics.checkNotNullParameter(typeaheadItem, "<this>");
        return new TripsUIRideShareLocationInput(null, AbstractC46506w0.INSTANCE.m146519c(typeaheadItem.getId()), 1, null);
    }
}
