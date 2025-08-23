package com.expedia.packages.error;

import android.os.Bundle;
import com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel;
import com.expedia.flights.error.FlightsErrorFragmentViewModel;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.shared.PkgScreen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: PackagesErrorFragmentViewModelManager.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/packages/error/PackagesErrorFragmentViewModelManager;", "", "Lxt3/a;", "Lcom/expedia/flights/error/FlightsErrorFragmentViewModel;", "flightsErrorFragmentViewModel", "Lcom/expedia/packages/error/PackagesErrorFragmentViewModel;", "packagesErrorFragmentViewModel", "<init>", "(Lxt3/a;Lxt3/a;)V", "Landroid/os/Bundle;", "args", "Lcom/expedia/bookings/androidcommon/error/ErrorFragmentViewModel;", "getViewModel", "(Landroid/os/Bundle;)Lcom/expedia/bookings/androidcommon/error/ErrorFragmentViewModel;", "Lxt3/a;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesErrorFragmentViewModelManager {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC83974a<FlightsErrorFragmentViewModel> flightsErrorFragmentViewModel;

    @NotNull
    private final InterfaceC83974a<PackagesErrorFragmentViewModel> packagesErrorFragmentViewModel;

    /* compiled from: PackagesErrorFragmentViewModelManager.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PkgScreen.values().length];
            try {
                iArr[PkgScreen.FSR1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PkgScreen.FSR2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PackagesErrorFragmentViewModelManager(@NotNull InterfaceC83974a<FlightsErrorFragmentViewModel> flightsErrorFragmentViewModel, @NotNull InterfaceC83974a<PackagesErrorFragmentViewModel> packagesErrorFragmentViewModel) {
        Intrinsics.checkNotNullParameter(flightsErrorFragmentViewModel, "flightsErrorFragmentViewModel");
        Intrinsics.checkNotNullParameter(packagesErrorFragmentViewModel, "packagesErrorFragmentViewModel");
        this.flightsErrorFragmentViewModel = flightsErrorFragmentViewModel;
        this.packagesErrorFragmentViewModel = packagesErrorFragmentViewModel;
    }

    @NotNull
    public final ErrorFragmentViewModel getViewModel(Bundle args) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[PkgScreen.values()[args != null ? args.getInt(PackagesConstants.PACKAGES_SCREEN) : PkgScreen.HSR.ordinal()].ordinal()];
        if (i14 == 1 || i14 == 2) {
            FlightsErrorFragmentViewModel flightsErrorFragmentViewModel = this.flightsErrorFragmentViewModel.get();
            Intrinsics.checkNotNullExpressionValue(flightsErrorFragmentViewModel, "get(...)");
            return flightsErrorFragmentViewModel;
        }
        PackagesErrorFragmentViewModel packagesErrorFragmentViewModel = this.packagesErrorFragmentViewModel.get();
        Intrinsics.checkNotNullExpressionValue(packagesErrorFragmentViewModel, "get(...)");
        return packagesErrorFragmentViewModel;
    }
}
