package com.expedia.packages.hotels.details;

import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.tnl.TnLSdkAdapter;
import com.expedia.hotels.dagger.HotelScope;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: PackagesHotelDetailFragmentComponent.kt */
@HotelScope
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0001\u0011J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/hotels/details/PackagesHotelDetailFragmentComponent;", "", "Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragment;", "hotelDetailsFragment", "", "inject", "(Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragment;)V", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModeFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "Lxt3/a;", "Lcom/expedia/packages/hotels/details/PackageHotelDetailsFragmentViewModelImpl;", "hotelDetailFragmentViewModel", "()Lxt3/a;", "Lcom/expedia/bookings/tnl/TnLSdkAdapter;", "provideTnLSDKAdapter", "()Lcom/expedia/bookings/tnl/TnLSdkAdapter;", "Builder", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesHotelDetailFragmentComponent {

    /* compiled from: PackagesHotelDetailFragmentComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/hotels/details/PackagesHotelDetailFragmentComponent$Builder;", "", "packagesHotelDetailFragmentModule", "module", "Lcom/expedia/packages/hotels/details/PackagesHotelDetailFragmentModule;", "build", "Lcom/expedia/packages/hotels/details/PackagesHotelDetailFragmentComponent;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Builder {
        @NotNull
        PackagesHotelDetailFragmentComponent build();

        @NotNull
        Builder packagesHotelDetailFragmentModule(@NotNull PackagesHotelDetailFragmentModule module);
    }

    @NotNull
    InterfaceC83974a<PackageHotelDetailsFragmentViewModelImpl> hotelDetailFragmentViewModel();

    void inject(@NotNull PackagesHotelDetailsFragment hotelDetailsFragment);

    @NotNull
    TnLSdkAdapter provideTnLSDKAdapter();

    @NotNull
    ViewModelFactory viewModeFactory();
}
