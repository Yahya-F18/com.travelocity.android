package com.expedia.shopping.flights.dependency;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookingservicing.BookingServicingFragment;
import com.expedia.shopping.flights.dagger.FlightComponent;
import com.expedia.shopping.flights.rateDetails.view.FlightWebcheckoutFragment;
import com.expedia.shopping.flights.search.multiDestSearch.SuggestionFragment;
import com.expedia.shopping.flights.search.view.FlightSearchFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightInjectingFragmentLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/shopping/flights/dependency/FlightInjectingFragmentLifecycleCallbacks;", "Landroidx/fragment/app/FragmentManager$l;", "Lcom/expedia/shopping/flights/dagger/FlightComponent;", "flightComponent", "<init>", "(Lcom/expedia/shopping/flights/dagger/FlightComponent;)V", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "fragment", "Landroid/content/Context;", "context", "", "onFragmentPreAttached", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/content/Context;)V", "Lcom/expedia/shopping/flights/dagger/FlightComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightInjectingFragmentLifecycleCallbacks extends FragmentManager.AbstractC3984l {
    public static final int $stable = 8;

    @NotNull
    private final FlightComponent flightComponent;

    public FlightInjectingFragmentLifecycleCallbacks(@NotNull FlightComponent flightComponent) {
        Intrinsics.checkNotNullParameter(flightComponent, "flightComponent");
        this.flightComponent = flightComponent;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentPreAttached(@NotNull FragmentManager fm4, @NotNull Fragment fragment, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        super.onFragmentPreAttached(fm4, fragment, context);
        if (fragment instanceof FlightSearchFragment) {
            this.flightComponent.inject((FlightSearchFragment) fragment);
            return;
        }
        if (fragment instanceof SuggestionFragment) {
            ((SuggestionFragment) fragment).setSuggestionFragmentViewModel(this.flightComponent.suggestionFragmentViewModel());
        } else if (fragment instanceof FlightWebcheckoutFragment) {
            this.flightComponent.inject((FlightWebcheckoutFragment) fragment);
        } else if (fragment instanceof BookingServicingFragment) {
            this.flightComponent.inject((BookingServicingFragment) fragment);
        }
    }
}
