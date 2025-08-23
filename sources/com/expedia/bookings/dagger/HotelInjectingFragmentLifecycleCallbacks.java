package com.expedia.bookings.dagger;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.infosite.etp.ETPBottomSheetFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelInjectingFragmentLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/dagger/HotelInjectingFragmentLifecycleCallbacks;", "Landroidx/fragment/app/FragmentManager$l;", "Lcom/expedia/bookings/dagger/AppComponent;", "appComponent", "Lcom/expedia/bookings/dagger/HotelComponent;", "hotelComponent", "<init>", "(Lcom/expedia/bookings/dagger/AppComponent;Lcom/expedia/bookings/dagger/HotelComponent;)V", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", PhoneLaunchActivity.TAG, "Landroid/os/Bundle;", "savedInstanceState", "", "onFragmentPreCreated", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/os/Bundle;)V", "Lcom/expedia/bookings/dagger/AppComponent;", "Lcom/expedia/bookings/dagger/HotelComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelInjectingFragmentLifecycleCallbacks extends FragmentManager.AbstractC3984l {
    public static final int $stable = 8;

    @NotNull
    private final AppComponent appComponent;

    @NotNull
    private final HotelComponent hotelComponent;

    public HotelInjectingFragmentLifecycleCallbacks(@NotNull AppComponent appComponent, @NotNull HotelComponent hotelComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        Intrinsics.checkNotNullParameter(hotelComponent, "hotelComponent");
        this.appComponent = appComponent;
        this.hotelComponent = hotelComponent;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentPreCreated(@NotNull FragmentManager fm4, @NotNull Fragment f14, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        super.onFragmentPreCreated(fm4, f14, savedInstanceState);
        if (f14 instanceof ETPBottomSheetFragment) {
            this.appComponent.inject((ETPBottomSheetFragment) f14);
        } else if (f14 instanceof SortAndFilterFragment) {
            this.hotelComponent.inject((SortAndFilterFragment) f14);
        }
    }
}
