package com.expedia.trips.legacy;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.expedia.android.trips.databinding.LegacyTripsFabFragmentBinding;
import com.expedia.bookings.androidcommon.utils.DebugUtils;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.sdui.TripsFabViewModel;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.yd1;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegacyTripsFabFragment.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u000fH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/trips/legacy/LegacyTripsFabFragment;", "Lcom/expedia/trips/legacy/AbstractLegacyTripsFragment;", "<init>", "()V", "binding", "Lcom/expedia/android/trips/databinding/LegacyTripsFabFragmentBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setupFab", "fab", "Lcom/expedia/bookings/sdui/TripsFabViewModel;", "showRightCircleFloatiingActionButton", "onDestroyView", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LegacyTripsFabFragment extends AbstractLegacyTripsFragment {
    public static final int $stable = 8;
    private LegacyTripsFabFragmentBinding binding;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(LegacyTripsFabFragment legacyTripsFabFragment, List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                legacyTripsFabFragment.setupFab((TripsFabViewModel) it.next());
                arrayList.add(Unit.f159932a);
            }
        }
        return Unit.f159932a;
    }

    private final void setupFab(TripsFabViewModel fab) {
        FloatingActionButton floatingActionButton;
        if ((fab != null ? fab.getFloatingButtonType() : null) == yd1.f206689g) {
            showRightCircleFloatiingActionButton(fab);
            return;
        }
        LegacyTripsFabFragmentBinding legacyTripsFabFragmentBinding = this.binding;
        if (legacyTripsFabFragmentBinding == null || (floatingActionButton = legacyTripsFabFragmentBinding.legacyTripsFab) == null) {
            return;
        }
        floatingActionButton.m50853l();
    }

    private final void showRightCircleFloatiingActionButton(TripsFabViewModel fab) {
        FloatingActionButton floatingActionButton;
        Context context = getContext();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        BuildConfigProvider buildConfigProvider = applicationContext instanceof BuildConfigProvider ? (BuildConfigProvider) applicationContext : null;
        boolean zIsLegacyBrand = buildConfigProvider != null ? DebugUtils.isLegacyBrand(buildConfigProvider) : false;
        LegacyTripsFabFragmentBinding legacyTripsFabFragmentBinding = this.binding;
        if (legacyTripsFabFragmentBinding == null || (floatingActionButton = legacyTripsFabFragmentBinding.legacyTripsFab) == null) {
            return;
        }
        if (zIsLegacyBrand) {
            floatingActionButton.setBackgroundTintList(requireContext().getColorStateList(C18515R.color.button__floating__default__background_color));
            floatingActionButton.setImageTintList(requireContext().getColorStateList(C18515R.color.button__floating__active__icon__fill_color));
        } else {
            DrawableResource.ResIdHolder icon = fab.getIcon();
            if (icon != null) {
                floatingActionButton.setImageResource(icon.getId());
            }
        }
        DrawableResource.ResIdHolder icon2 = fab.getIcon();
        floatingActionButton.setContentDescription(icon2 != null ? icon2.getContentDescription() : null);
        floatingActionButton.m50860s();
        floatingActionButton.setOnClickListener(fab);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LegacyTripsFabFragmentBinding legacyTripsFabFragmentBindingInflate = LegacyTripsFabFragmentBinding.inflate(inflater, container, false);
        this.binding = legacyTripsFabFragmentBindingInflate;
        if (legacyTripsFabFragmentBindingInflate != null) {
            return legacyTripsFabFragmentBindingInflate.getRoot();
        }
        return null;
    }

    @Override // com.expedia.trips.legacy.AbstractLegacyTripsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // com.expedia.trips.legacy.AbstractLegacyTripsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getViewModel().onViewCreated();
        getViewModel().getFab().m18669j(getViewLifecycleOwner(), new LegacyTripsFabFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyTripsFabFragment.onViewCreated$lambda$1(this.f55084d, (List) obj);
            }
        }));
    }
}
