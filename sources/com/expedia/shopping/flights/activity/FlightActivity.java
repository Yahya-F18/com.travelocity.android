package com.expedia.shopping.flights.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel;
import com.expedia.flights.search.params.FlightSearchParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationProvider;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProvider;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import com.expedia.legacy.data.FlightSearchLeg;
import com.expedia.legacy.utils.FlightsDataUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.C33720b;
import kotlin.C33725d0;
import kotlin.C33747p;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightActivity.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0002J\u0016\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u001c\u0010\"\u001a\u00020\u00182\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010%\u001a\u00020\u0018H\u0014J\b\u0010&\u001a\u00020\u0018H\u0017J\b\u0010'\u001a\u00020\u001eH\u0002J\"\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010-H\u0015J\b\u0010.\u001a\u00020\u0018H\u0014J\b\u0010/\u001a\u000200H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u00061"}, m122960d2 = {"Lcom/expedia/shopping/flights/activity/FlightActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProvider;", "<init>", "()V", "flightActivityViewModel", "Lcom/expedia/shopping/flights/activity/FlightActivityViewModel;", "getFlightActivityViewModel", "()Lcom/expedia/shopping/flights/activity/FlightActivityViewModel;", "setFlightActivityViewModel", "(Lcom/expedia/shopping/flights/activity/FlightActivityViewModel;)V", "flightViewModelFactory", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "getFlightViewModelFactory", "()Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "setFlightViewModelFactory", "(Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;)V", "loggingProvider", "Lcom/expedia/bookings/services/NonFatalLogger;", "getLoggingProvider", "()Lcom/expedia/bookings/services/NonFatalLogger;", "setLoggingProvider", "(Lcom/expedia/bookings/services/NonFatalLogger;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "logDeeplinkData", "extras", "isLegInvalid", "", "queryLegs", "", "Lcom/expedia/legacy/data/FlightSearchLeg;", "convertFISDeeplinkToUri", "builder", "Landroid/net/Uri$Builder;", "onPause", "onBackPressed", "onBackPressedForLastFragmentInStack", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onDestroy", "getNavigationSource", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class FlightActivity extends AbstractAppCompatActivity implements FlightsNavigationSourceProvider {
    public static final int $stable = 8;
    public FlightActivityViewModel flightActivityViewModel;
    public FlightViewModelFactory flightViewModelFactory;
    public NonFatalLogger loggingProvider;

    private final void convertFISDeeplinkToUri(Uri.Builder builder, Bundle extras) {
        String[] strArr = {Codes.SEARCH_PARAMS, Codes.RATE_DETAIL_META_PARAMS, Codes.SEARCH_META_PARAMS};
        for (int i14 = 0; i14 < 3; i14++) {
            String str = strArr[i14];
            if (builder != null) {
                builder.appendQueryParameter(str, extras != null ? extras.getString(str) : null);
            }
        }
    }

    private final boolean isLegInvalid(List<FlightSearchLeg> queryLegs) {
        Iterator<T> it = queryLegs.iterator();
        if (!it.hasNext()) {
            return false;
        }
        FlightSearchLeg flightSearchLeg = (FlightSearchLeg) it.next();
        return (GenericExtensionKt.isNotNull(flightSearchLeg.getDepartureDate()) && GenericExtensionKt.isNotNull(flightSearchLeg.getDepartureLocation()) && GenericExtensionKt.isNotNull(flightSearchLeg.getArrivalLocation())) ? false : true;
    }

    private final void logDeeplinkData(Bundle extras) {
        if (!getIntent().hasExtra(Codes.SEARCH_PARAMS)) {
            getLoggingProvider().log("Search Params are missing from the FlightActivity bundle. FlightActivity bundle data = " + extras);
            return;
        }
        Bundle extras2 = getIntent().getExtras();
        FlightSearchParams flightSearchParamsFromJSON = FlightsDataUtil.INSTANCE.getFlightSearchParamsFromJSON(extras2 != null ? extras2.getString(Codes.SEARCH_PARAMS) : null);
        if (flightSearchParamsFromJSON != null) {
            if (!flightSearchParamsFromJSON.getQueryLegs().isEmpty()) {
                List<FlightSearchLeg> queryLegs = flightSearchParamsFromJSON.getQueryLegs();
                Intrinsics.checkNotNullExpressionValue(queryLegs, "getQueryLegs(...)");
                if (!isLegInvalid(queryLegs)) {
                    return;
                }
            }
            NonFatalLogger loggingProvider = getLoggingProvider();
            List<FlightSearchLeg> queryLegs2 = flightSearchParamsFromJSON.getQueryLegs();
            Intrinsics.checkNotNullExpressionValue(queryLegs2, "getQueryLegs(...)");
            Iterator<T> it = queryLegs2.iterator();
            while (it.hasNext()) {
                ((FlightSearchLeg) it.next()).toString();
            }
            loggingProvider.log("Deeplink is containing Invalid Leg info in Search Params: " + Unit.f159932a);
        }
    }

    private final boolean onBackPressedForLastFragmentInStack() {
        InterfaceC4149x interfaceC4149x = (Fragment) getSupportFragmentManager().m18090D0().get(0).getChildFragmentManager().m18090D0().get(0);
        if (interfaceC4149x instanceof FragmentBackPress) {
            return ((FragmentBackPress) interfaceC4149x).onBackPressed();
        }
        return true;
    }

    @NotNull
    public final FlightActivityViewModel getFlightActivityViewModel() {
        FlightActivityViewModel flightActivityViewModel = this.flightActivityViewModel;
        if (flightActivityViewModel != null) {
            return flightActivityViewModel;
        }
        Intrinsics.m123828w("flightActivityViewModel");
        return null;
    }

    @NotNull
    public final FlightViewModelFactory getFlightViewModelFactory() {
        FlightViewModelFactory flightViewModelFactory = this.flightViewModelFactory;
        if (flightViewModelFactory != null) {
            return flightViewModelFactory;
        }
        Intrinsics.m123828w("flightViewModelFactory");
        return null;
    }

    @NotNull
    public final NonFatalLogger getLoggingProvider() {
        NonFatalLogger nonFatalLogger = this.loggingProvider;
        if (nonFatalLogger != null) {
            return nonFatalLogger;
        }
        Intrinsics.m123828w("loggingProvider");
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 105 && resultCode == -1) {
            finish();
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    public void onBackPressed() {
        if (onBackPressedForLastFragmentInStack()) {
            super.onBackPressed();
        }
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(null);
        setContentView(C9869R.layout.flight_activity);
        new C4095g1(this, getFlightViewModelFactory()).m18687a(FlightsSharedViewModel.class);
        new C4095g1(this, getFlightViewModelFactory()).m18687a(FlightDetailSideSheetViewModel.class);
        String stringExtra = getIntent().getStringExtra("TRIP_ID");
        C33747p c33747pM100019a = C33720b.m100019a(this, C9869R.id.nav_host_fragment);
        logDeeplinkData(getIntent().getExtras());
        if (getFlightActivityViewModel().isFISDeeplinkDirectLaunchEnabled() && getIntent().hasExtra(Codes.RATE_DETAIL_META_PARAMS)) {
            C10637Ui.showTransparentStatusBar(this);
            C33720b.m100019a(this, C9869R.id.nav_host_fragment).m100303v0(C9869R.navigation.flight_navigation_controller, getIntent().getExtras());
            if (getFlightActivityViewModel().isNewFISEnabled()) {
                C33747p c33747pM100019a2 = C33720b.m100019a(this, C9869R.id.nav_host_fragment);
                Uri.Builder builderBuildUpon = Uri.parse(FlightsConstants.FLIGHTS_INFO_SITE_DEEPLINK_URL).buildUpon();
                convertFISDeeplinkToUri(builderBuildUpon, getIntent().getExtras());
                Uri uriBuild = builderBuildUpon.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                c33747pM100019a2.m100271S(uriBuild);
                return;
            }
            C33747p c33747pM100019a3 = C33720b.m100019a(this, C9869R.id.nav_host_fragment);
            Uri.Builder builderBuildUpon2 = Uri.parse(FlightsConstants.FIS_DEEPLINK_URL).buildUpon();
            convertFISDeeplinkToUri(builderBuildUpon2, getIntent().getExtras());
            Uri uriBuild2 = builderBuildUpon2.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild2, "build(...)");
            c33747pM100019a3.m100271S(uriBuild2);
            return;
        }
        if (stringExtra == null || stringExtra.length() == 0) {
            C10637Ui.showTransparentStatusBar(this);
            C33720b.m100019a(this, C9869R.id.nav_host_fragment).m100303v0(C9869R.navigation.flight_navigation_controller, getIntent().getExtras());
            return;
        }
        C33725d0 c33725d0M100072a = C33725d0.a.m100070i(new C33725d0.a(), C9869R.id.flightSearchFragment, true, false, 4, null).m100072a();
        c33747pM100019a.m100303v0(C9869R.navigation.flight_navigation_controller, getIntent().getExtras());
        getLoggingProvider().log("Navigating to postAncillary TripId: " + stringExtra);
        NonFatalLogger loggingProvider = getLoggingProvider();
        Bundle extras = getIntent().getExtras();
        loggingProvider.log("Navigating to postAncillary TripInfo: " + (extras != null ? extras.getString(Codes.FLIGHTS_TRIP_INFO_INPUT) : null));
        Uri.Builder builderBuildUpon3 = Uri.parse(FlightsConstants.POST_ANCILLARY_DEEPLINK + stringExtra).buildUpon();
        if (builderBuildUpon3 != null) {
            Bundle extras2 = getIntent().getExtras();
            builderBuildUpon3.appendQueryParameter(Codes.FLIGHTS_TRIP_INFO_INPUT, extras2 != null ? extras2.getString(Codes.FLIGHTS_TRIP_INFO_INPUT) : null);
        }
        Uri uriBuild3 = builderBuildUpon3.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild3, "build(...)");
        c33747pM100019a.m100272T(uriBuild3, c33725d0M100072a);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.flightActivityViewModel != null) {
            getFlightActivityViewModel().getFlightResultsMapper().getFlightResultMapperCompositeDisposable().dispose();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            return;
        }
        C10637Ui.hideKeyboard(this);
    }

    public final void setFlightActivityViewModel(@NotNull FlightActivityViewModel flightActivityViewModel) {
        Intrinsics.checkNotNullParameter(flightActivityViewModel, "<set-?>");
        this.flightActivityViewModel = flightActivityViewModel;
    }

    public final void setFlightViewModelFactory(@NotNull FlightViewModelFactory flightViewModelFactory) {
        Intrinsics.checkNotNullParameter(flightViewModelFactory, "<set-?>");
        this.flightViewModelFactory = flightViewModelFactory;
    }

    public final void setLoggingProvider(@NotNull NonFatalLogger nonFatalLogger) {
        Intrinsics.checkNotNullParameter(nonFatalLogger, "<set-?>");
        this.loggingProvider = nonFatalLogger;
    }

    @Override // com.expedia.bookings.androidcommon.navigation.NavigationSourceProvider
    @NotNull
    public FlightsNavigationSource getNavigationSource() {
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new FlightsNavigationProvider(applicationContext, C33720b.m100019a(this, C9869R.id.nav_host_fragment));
    }
}
