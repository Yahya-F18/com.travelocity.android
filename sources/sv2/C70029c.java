package sv2;

import android.location.Location;
import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.shareduicomponents.trips.C9483R;
import ex2.AbstractC25960k;
import ex2.TypeaheadData;
import ex2.TypeaheadItem;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.TripsUIRideShareLocationInput;
import n10.EgdsSearchFormLocationField;
import n10.OpenTypeaheadActionFragment;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;
import qv2.EnumC63245b;
import qv2.EnumC63246c;
import qv2.InterfaceC63244a;
import qv2.RideShareLocationSelector;
import qv2.RideShareSummaryState;
import rv2.C66084a;
import tv2.C74235e0;
import ut2.C76442d;
import v80.TripsUILocationSelectorGroup;
import v80.TripsUISearchLocationAnalytics;
import v80.TripsUITripItemRideShareSummaryResponse;
import vj0.InterfaceC77835d;

/* compiled from: RideShareSummaryViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 V2\u00020\u0001:\u0001WB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0016\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010%\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00112\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 ¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0014H\u0014¢\u0006\u0004\b)\u0010\u001dJ\u000f\u0010*\u001a\u00020\u0014H\u0002¢\u0006\u0004\b*\u0010\u001dJ\u001f\u0010-\u001a\u00020\u00142\u0006\u0010,\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b/\u00100J!\u00103\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J+\u00105\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u00112\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;JC\u0010@\u001a\u00020$2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\"2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0002¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010ER\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020J0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020J0I8\u0006¢\u0006\f\n\u0004\bN\u0010L\u001a\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006X"}, m122960d2 = {"Lsv2/c;", "Landroidx/lifecycle/d1;", "Lv80/r0;", OTUXParamsKeys.OT_UX_SUMMARY, "Lmd0/ak4;", "pickupLocationInput", "dropOffLocationInput", "Lvj0/d;", "egSignalProvider", "<init>", "(Lv80/r0;Lmd0/ak4;Lmd0/ak4;Lvj0/d;)V", "Lex2/k;", "action", "Lqv2/b;", "fromScreen", "Lut2/d;", "locationRequesterHelper", "", "locationPermissionGranted", "Lkotlin/Function0;", "", "launchPermissionRequest", "A3", "(Lex2/k;Lqv2/b;Lut2/d;ZLkotlin/jvm/functions/Function0;)V", "Lqv2/c;", "inputField", "w3", "(Lqv2/c;)V", "z3", "()V", "fullScreenComponentState", "isLocationGranted", "Lkotlin/Function1;", "", "", "stringProvider", "Lex2/l;", "u3", "(Lqv2/b;ZLkotlin/jvm/functions/Function1;)Lex2/l;", "x3", "(Lut2/d;)V", "onCleared", "E3", "Lex2/n;", "suggestion", "D3", "(Lex2/n;Lqv2/b;)V", "B3", "(Lut2/d;Lqv2/b;)V", "Landroid/location/Location;", "location", "v3", "(Lqv2/c;Landroid/location/Location;)V", "q3", "(ZLkotlin/jvm/functions/Function1;)Ljava/lang/String;", "F3", "(Lqv2/b;)Z", "Ltv2/e0;", "r3", "()Ltv2/e0;", "Ln10/a;", "searchField", "isDestination", "input", "t3", "(Ln10/a;ZZLjava/lang/String;Lkotlin/jvm/functions/Function1;)Lex2/l;", "d", "Lv80/r0;", "e", "Lmd0/ak4;", PhoneLaunchActivity.TAG, "g", "Lvj0/d;", "Law3/e0;", "Lqv2/e;", "h", "Law3/e0;", "_state", "i", "s3", "()Law3/e0;", "state", "Lcom/google/android/gms/tasks/CancellationTokenSource;", "j", "Lcom/google/android/gms/tasks/CancellationTokenSource;", "cancellationToken", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sv2.c */
/* loaded from: classes2.dex */
public final class C70029c extends AbstractC4086d1 {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: l */
    public static final int f280342l = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TripsUITripItemRideShareSummaryResponse summary;

    /* renamed from: e, reason: from kotlin metadata */
    public TripsUIRideShareLocationInput pickupLocationInput;

    /* renamed from: f, reason: from kotlin metadata */
    public TripsUIRideShareLocationInput dropOffLocationInput;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d egSignalProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<RideShareSummaryState> _state;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<RideShareSummaryState> state;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final CancellationTokenSource cancellationToken;

    /* compiled from: RideShareSummaryViewModel.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lsv2/c$a;", "", "<init>", "()V", "Lv80/r0;", "Lmd0/ak4;", "pickupLocationInput", "dropOffLocationInput", "Lqv2/e;", "b", "(Lv80/r0;Lmd0/ak4;Lmd0/ak4;)Lqv2/e;", "", "value", "locationInput", "Lqv2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lmd0/ak4;)Lqv2/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv2.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final InterfaceC63244a m218525a(String value, TripsUIRideShareLocationInput locationInput) {
            if (value != null) {
                return new InterfaceC63244a.StringValue(value);
            }
            if (locationInput != null) {
                return new InterfaceC63244a.ResourceValue(C9483R.string.typeahead_current_location);
            }
            return null;
        }

        @NotNull
        /* renamed from: b */
        public final RideShareSummaryState m218526b(@NotNull TripsUITripItemRideShareSummaryResponse tripsUITripItemRideShareSummaryResponse, TripsUIRideShareLocationInput tripsUIRideShareLocationInput, TripsUIRideShareLocationInput tripsUIRideShareLocationInput2) {
            Intrinsics.checkNotNullParameter(tripsUITripItemRideShareSummaryResponse, "<this>");
            TripsUILocationSelectorGroup tripsUILocationSelectorGroup = tripsUITripItemRideShareSummaryResponse.getLocationSelectorGroup().getTripsUILocationSelectorGroup();
            EgdsSearchFormLocationField egdsSearchFormLocationField = tripsUILocationSelectorGroup.getPickupLocationSelector().getEgdsSearchFormLocationField();
            Companion companion = C70029c.INSTANCE;
            RideShareLocationSelector rideShareLocationSelector = new RideShareLocationSelector(companion.m218525a(egdsSearchFormLocationField.getValue(), tripsUIRideShareLocationInput), egdsSearchFormLocationField.getValue());
            EgdsSearchFormLocationField egdsSearchFormLocationField2 = tripsUILocationSelectorGroup.getDropoffLocationSelector().getEgdsSearchFormLocationField();
            return new RideShareSummaryState(rideShareLocationSelector, new RideShareLocationSelector(companion.m218525a(egdsSearchFormLocationField2.getValue(), tripsUIRideShareLocationInput2), egdsSearchFormLocationField2.getValue()), tripsUITripItemRideShareSummaryResponse.getRequestLocation() != null, null, 8, null);
        }

        public Companion() {
        }
    }

    public C70029c(@NotNull TripsUITripItemRideShareSummaryResponse summary, TripsUIRideShareLocationInput tripsUIRideShareLocationInput, TripsUIRideShareLocationInput tripsUIRideShareLocationInput2, @NotNull InterfaceC77835d egSignalProvider) {
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        this.summary = summary;
        this.pickupLocationInput = tripsUIRideShareLocationInput;
        this.dropOffLocationInput = tripsUIRideShareLocationInput2;
        this.egSignalProvider = egSignalProvider;
        InterfaceC5597e0<RideShareSummaryState> interfaceC5597e0M25784a = C5629u0.m25784a(INSTANCE.m218526b(summary, tripsUIRideShareLocationInput, tripsUIRideShareLocationInput2));
        this._state = interfaceC5597e0M25784a;
        this.state = interfaceC5597e0M25784a;
        this.cancellationToken = new CancellationTokenSource();
    }

    /* renamed from: C3 */
    public static final Unit m218507C3(C70029c c70029c, EnumC63245b enumC63245b, Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        c70029c.m218521v3(enumC63245b.getInputField(), location);
        c70029c.m218514E3();
        return Unit.f159932a;
    }

    /* renamed from: y3 */
    public static final Unit m218510y3(C70029c c70029c, Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        c70029c.m218521v3(c70029c._state.getValue().getPickUpSelector().getDisplayValue() == null ? EnumC63246c.f252237d : EnumC63246c.f252238e, location);
        return Unit.f159932a;
    }

    /* renamed from: A3 */
    public final void m218511A3(@NotNull AbstractC25960k action, @NotNull EnumC63245b fromScreen, @NotNull C76442d locationRequesterHelper, boolean locationPermissionGranted, @NotNull Function0<Unit> launchPermissionRequest) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(fromScreen, "fromScreen");
        Intrinsics.checkNotNullParameter(locationRequesterHelper, "locationRequesterHelper");
        Intrinsics.checkNotNullParameter(launchPermissionRequest, "launchPermissionRequest");
        if (action instanceof AbstractC25960k.a) {
            TypeaheadItem selectedSuggestion = ((AbstractC25960k.a) action).getSelectedSuggestion();
            if (selectedSuggestion != null) {
                m218513D3(selectedSuggestion, fromScreen);
                return;
            }
            return;
        }
        if (!(action instanceof AbstractC25960k.b)) {
            m218514E3();
        } else if (locationPermissionGranted) {
            m218512B3(locationRequesterHelper, fromScreen);
        } else {
            launchPermissionRequest.invoke();
        }
    }

    /* renamed from: B3 */
    public final void m218512B3(C76442d locationRequesterHelper, final EnumC63245b fromScreen) {
        CancellationToken token = this.cancellationToken.getToken();
        Intrinsics.checkNotNullExpressionValue(token, "getToken(...)");
        C76442d.m239491f(locationRequesterHelper, token, new Function1() { // from class: sv2.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C70029c.m218507C3(this.f280339d, fromScreen, (Location) obj);
            }
        }, null, 4, null);
    }

    /* renamed from: D3 */
    public final void m218513D3(TypeaheadItem suggestion, EnumC63245b fromScreen) {
        if (fromScreen == EnumC63245b.f252231e) {
            this.pickupLocationInput = C66084a.m207309h(suggestion);
        } else if (fromScreen == EnumC63245b.f252232f) {
            this.dropOffLocationInput = C66084a.m207309h(suggestion);
        }
        this.egSignalProvider.publish(m218517r3());
        m218514E3();
    }

    /* renamed from: E3 */
    public final void m218514E3() {
        RideShareSummaryState value;
        InterfaceC5597e0<RideShareSummaryState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, RideShareSummaryState.m196671b(value, null, null, false, EnumC63245b.f252233g, 7, null)));
    }

    /* renamed from: F3 */
    public final boolean m218515F3(EnumC63245b fullScreenComponentState) {
        return fullScreenComponentState == EnumC63245b.f252232f;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.cancellationToken.cancel();
    }

    /* renamed from: q3 */
    public final String m218516q3(boolean isLocationGranted, Function1<? super Integer, String> stringProvider) {
        return !isLocationGranted ? stringProvider.invoke(Integer.valueOf(C9483R.string.typeahead_location_sharing_disabled)) : stringProvider.invoke(Integer.valueOf(C9483R.string.typeahead_current_location));
    }

    /* renamed from: r3 */
    public final C74235e0 m218517r3() {
        return new C74235e0(new C74235e0.Payload(this.pickupLocationInput, this.dropOffLocationInput));
    }

    @NotNull
    /* renamed from: s3 */
    public final InterfaceC5597e0<RideShareSummaryState> m218518s3() {
        return this.state;
    }

    /* renamed from: t3 */
    public final TypeaheadData m218519t3(EgdsSearchFormLocationField searchField, boolean isDestination, boolean isLocationGranted, String input, Function1<? super Integer, String> stringProvider) {
        OpenTypeaheadActionFragment openTypeaheadActionFragment;
        OpenTypeaheadActionFragment.Info info;
        TypeaheadInfoFragment typeaheadInfoFragment;
        OpenTypeaheadActionFragment openTypeaheadActionFragment2;
        OpenTypeaheadActionFragment.Info info2;
        TypeaheadInfoFragment typeaheadInfoFragment2;
        String placeholder = searchField.getPlaceholder();
        EgdsSearchFormLocationField.Action action = searchField.getAction();
        String emptyResultsPlaceholder = (action == null || (openTypeaheadActionFragment2 = action.getOpenTypeaheadActionFragment()) == null || (info2 = openTypeaheadActionFragment2.getInfo()) == null || (typeaheadInfoFragment2 = info2.getTypeaheadInfoFragment()) == null) ? null : typeaheadInfoFragment2.getEmptyResultsPlaceholder();
        EgdsSearchFormLocationField.Action action2 = searchField.getAction();
        String emptyResultsPlaceholder2 = (action2 == null || (openTypeaheadActionFragment = action2.getOpenTypeaheadActionFragment()) == null || (info = openTypeaheadActionFragment.getInfo()) == null || (typeaheadInfoFragment = info.getTypeaheadInfoFragment()) == null) ? null : typeaheadInfoFragment.getEmptyResultsPlaceholder();
        TripsUISearchLocationAnalytics tripsUISearchLocationAnalytics = this.summary.getLocationSelectorGroup().getTripsUILocationSelectorGroup().getAnalytics().getTripsUISearchLocationAnalytics();
        return new TypeaheadData(isDestination, placeholder, input, searchField.getDebounceRate() != null ? Long.valueOf(r0.intValue()) : null, m218516q3(isLocationGranted, stringProvider), true, null, emptyResultsPlaceholder, emptyResultsPlaceholder2, null, null, true, tripsUISearchLocationAnalytics, false, 9792, null);
    }

    @NotNull
    /* renamed from: u3 */
    public final TypeaheadData m218520u3(@NotNull EnumC63245b fullScreenComponentState, boolean isLocationGranted, @NotNull Function1<? super Integer, String> stringProvider) {
        Pair pair;
        Intrinsics.checkNotNullParameter(fullScreenComponentState, "fullScreenComponentState");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        boolean zM218515F3 = m218515F3(fullScreenComponentState);
        if (zM218515F3) {
            EgdsSearchFormLocationField egdsSearchFormLocationFieldM207304c = C66084a.m207304c(this.summary.getLocationSelectorGroup());
            String inputValue = this._state.getValue().getDropOffSelector().getInputValue();
            pair = new Pair(egdsSearchFormLocationFieldM207304c, inputValue != null ? inputValue : "");
        } else {
            EgdsSearchFormLocationField egdsSearchFormLocationFieldM207305d = C66084a.m207305d(this.summary.getLocationSelectorGroup());
            String inputValue2 = this._state.getValue().getPickUpSelector().getInputValue();
            pair = new Pair(egdsSearchFormLocationFieldM207305d, inputValue2 != null ? inputValue2 : "");
        }
        return m218519t3((EgdsSearchFormLocationField) pair.m122967a(), zM218515F3, isLocationGranted, (String) pair.m122968b(), stringProvider);
    }

    /* renamed from: v3 */
    public final void m218521v3(EnumC63246c inputField, Location location) {
        RideShareSummaryState value;
        RideShareSummaryState rideShareSummaryState;
        RideShareSummaryState value2;
        RideShareSummaryState rideShareSummaryState2;
        if (inputField == EnumC63246c.f252237d) {
            this.pickupLocationInput = C66084a.m207308g(location);
            InterfaceC5597e0<RideShareSummaryState> interfaceC5597e0 = this._state;
            do {
                value2 = interfaceC5597e0.getValue();
                rideShareSummaryState2 = value2;
            } while (!interfaceC5597e0.compareAndSet(value2, RideShareSummaryState.m196671b(rideShareSummaryState2, RideShareLocationSelector.m196667b(rideShareSummaryState2.getPickUpSelector(), new InterfaceC63244a.ResourceValue(C9483R.string.typeahead_current_location), null, 2, null), null, false, null, 14, null)));
        } else if (inputField == EnumC63246c.f252238e) {
            this.dropOffLocationInput = C66084a.m207308g(location);
            InterfaceC5597e0<RideShareSummaryState> interfaceC5597e02 = this._state;
            do {
                value = interfaceC5597e02.getValue();
                rideShareSummaryState = value;
            } while (!interfaceC5597e02.compareAndSet(value, RideShareSummaryState.m196671b(rideShareSummaryState, null, RideShareLocationSelector.m196667b(rideShareSummaryState.getDropOffSelector(), new InterfaceC63244a.ResourceValue(C9483R.string.typeahead_current_location), null, 2, null), false, null, 13, null)));
        }
        this.egSignalProvider.publish(m218517r3());
    }

    /* renamed from: w3 */
    public final void m218522w3(@NotNull EnumC63246c inputField) {
        RideShareSummaryState value;
        Intrinsics.checkNotNullParameter(inputField, "inputField");
        InterfaceC5597e0<RideShareSummaryState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, RideShareSummaryState.m196671b(value, null, null, false, inputField.m196666b(), 7, null)));
    }

    /* renamed from: x3 */
    public final void m218523x3(@NotNull C76442d locationRequesterHelper) {
        Intrinsics.checkNotNullParameter(locationRequesterHelper, "locationRequesterHelper");
        CancellationToken token = this.cancellationToken.getToken();
        Intrinsics.checkNotNullExpressionValue(token, "getToken(...)");
        C76442d.m239491f(locationRequesterHelper, token, new Function1() { // from class: sv2.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C70029c.m218510y3(this.f280338d, (Location) obj);
            }
        }, null, 4, null);
    }

    /* renamed from: z3 */
    public final void m218524z3() {
        RideShareSummaryState value;
        RideShareSummaryState rideShareSummaryState;
        InterfaceC5597e0<RideShareSummaryState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            rideShareSummaryState = value;
        } while (!interfaceC5597e0.compareAndSet(value, RideShareSummaryState.m196671b(rideShareSummaryState, rideShareSummaryState.getPickUpSelector().m196668a(rideShareSummaryState.getDropOffSelector().getDisplayValue(), rideShareSummaryState.getDropOffSelector().getInputValue()), rideShareSummaryState.getDropOffSelector().m196668a(rideShareSummaryState.getPickUpSelector().getDisplayValue(), rideShareSummaryState.getPickUpSelector().getInputValue()), false, null, 12, null)));
        TripsUIRideShareLocationInput tripsUIRideShareLocationInput = this.dropOffLocationInput;
        this.dropOffLocationInput = this.pickupLocationInput;
        this.pickupLocationInput = tripsUIRideShareLocationInput;
        this.egSignalProvider.publish(m218517r3());
    }
}
