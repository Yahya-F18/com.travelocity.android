package com.expedia.bookingservicing;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.view.C4095g1;
import com.expedia.bookingservicing.databinding.ActivityBookingServicingBinding;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel;
import com.expedia.flights.shared.navigation.FlightsNavigationProvider;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProvider;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import kotlin.C33720b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingActivity.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookingservicing/BookingServicingActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProvider;", "<init>", "()V", "binding", "Lcom/expedia/bookingservicing/databinding/ActivityBookingServicingBinding;", "flightViewModelFactory", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "getFlightViewModelFactory", "()Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "setFlightViewModelFactory", "(Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getNavigationSource", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "Companion", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BookingServicingActivity extends Hilt_BookingServicingActivity implements FlightsNavigationSourceProvider {

    @NotNull
    public static final String NAV_DESTINATION_EXTRA = "navigation_destination";

    @NotNull
    public static final String SERVICING_URL_EXTRA = "servicing_url";
    private ActivityBookingServicingBinding binding;
    public FlightViewModelFactory flightViewModelFactory;
    public static final int $stable = 8;

    @NotNull
    public final FlightViewModelFactory getFlightViewModelFactory() {
        FlightViewModelFactory flightViewModelFactory = this.flightViewModelFactory;
        if (flightViewModelFactory != null) {
            return flightViewModelFactory;
        }
        Intrinsics.m123828w("flightViewModelFactory");
        return null;
    }

    @Override // com.expedia.bookingservicing.Hilt_BookingServicingActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        ActivityBookingServicingBinding activityBookingServicingBinding = null;
        super.onCreate(null);
        ActivityBookingServicingBinding activityBookingServicingBindingInflate = ActivityBookingServicingBinding.inflate(getLayoutInflater());
        this.binding = activityBookingServicingBindingInflate;
        if (activityBookingServicingBindingInflate == null) {
            Intrinsics.m123828w("binding");
        } else {
            activityBookingServicingBinding = activityBookingServicingBindingInflate;
        }
        setContentView(activityBookingServicingBinding.getRoot());
        new C4095g1(this, getFlightViewModelFactory()).m18687a(FlightDetailSideSheetViewModel.class);
        Fragment fragmentM18174n0 = getSupportFragmentManager().m18174n0(C12979R.id.fragment_nav_host);
        Intrinsics.m123813h(fragmentM18174n0, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        ((NavHostFragment) fragmentM18174n0).getNavController().m100303v0(C12979R.navigation.navigation_booking_servicing, getIntent().getExtras());
    }

    public final void setFlightViewModelFactory(@NotNull FlightViewModelFactory flightViewModelFactory) {
        Intrinsics.checkNotNullParameter(flightViewModelFactory, "<set-?>");
        this.flightViewModelFactory = flightViewModelFactory;
    }

    @Override // com.expedia.bookings.androidcommon.navigation.NavigationSourceProvider
    @NotNull
    public FlightsNavigationSource getNavigationSource() {
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new FlightsNavigationProvider(applicationContext, C33720b.m100019a(this, C12979R.id.fragment_nav_host));
    }
}
