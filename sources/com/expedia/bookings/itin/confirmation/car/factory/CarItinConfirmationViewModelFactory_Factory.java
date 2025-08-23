package com.expedia.bookings.itin.confirmation.car.factory;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.SpacingViewModel;
import com.expedia.bookings.itin.confirmation.car.CollisionProtectionViewModel;
import com.expedia.bookings.itin.confirmation.car.onlineCheckin.CarOnlineCheckinViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationDividerViewModel;
import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModelFactory;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarItinConfirmationViewModelFactory_Factory implements InterfaceC86007c<CarItinConfirmationViewModelFactory> {
    private final InterfaceC83974a<Function0<CarOnlineCheckinViewModel>> carCheckinFactoryProvider;
    private final InterfaceC83974a<Function0<CollisionProtectionViewModel>> collisionProtectionViewModelFactoryProvider;
    private final InterfaceC83974a<ItinConfirmationType> confirmationTypeProvider;
    private final InterfaceC83974a<ItinConfirmationDividerViewModel> dividerViewModelProvider;
    private final InterfaceC83974a<Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel>> pricingRewardsLinkViewModelFactoryProvider;
    private final InterfaceC83974a<ProductTitleViewModelFactory> productTitleViewModelFactoryProvider;
    private final InterfaceC83974a<Function1<Integer, SpacingViewModel>> spacingViewModelFactoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<Function1<ItinCar, ItinConfirmationTimingInfoViewModel>> timingInfoViewModelFactoryProvider;
    private final InterfaceC83974a<TripsFeatureEligibilityChecker> tripsFeatureEligibilityCheckerProvider;

    public CarItinConfirmationViewModelFactory_Factory(InterfaceC83974a<Function1<ItinCar, ItinConfirmationTimingInfoViewModel>> interfaceC83974a, InterfaceC83974a<Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel>> interfaceC83974a2, InterfaceC83974a<ItinConfirmationDividerViewModel> interfaceC83974a3, InterfaceC83974a<Function1<Integer, SpacingViewModel>> interfaceC83974a4, InterfaceC83974a<ItinConfirmationType> interfaceC83974a5, InterfaceC83974a<ProductTitleViewModelFactory> interfaceC83974a6, InterfaceC83974a<StringSource> interfaceC83974a7, InterfaceC83974a<Function0<CollisionProtectionViewModel>> interfaceC83974a8, InterfaceC83974a<Function0<CarOnlineCheckinViewModel>> interfaceC83974a9, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a10) {
        this.timingInfoViewModelFactoryProvider = interfaceC83974a;
        this.pricingRewardsLinkViewModelFactoryProvider = interfaceC83974a2;
        this.dividerViewModelProvider = interfaceC83974a3;
        this.spacingViewModelFactoryProvider = interfaceC83974a4;
        this.confirmationTypeProvider = interfaceC83974a5;
        this.productTitleViewModelFactoryProvider = interfaceC83974a6;
        this.stringSourceProvider = interfaceC83974a7;
        this.collisionProtectionViewModelFactoryProvider = interfaceC83974a8;
        this.carCheckinFactoryProvider = interfaceC83974a9;
        this.tripsFeatureEligibilityCheckerProvider = interfaceC83974a10;
    }

    public static CarItinConfirmationViewModelFactory_Factory create(InterfaceC83974a<Function1<ItinCar, ItinConfirmationTimingInfoViewModel>> interfaceC83974a, InterfaceC83974a<Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel>> interfaceC83974a2, InterfaceC83974a<ItinConfirmationDividerViewModel> interfaceC83974a3, InterfaceC83974a<Function1<Integer, SpacingViewModel>> interfaceC83974a4, InterfaceC83974a<ItinConfirmationType> interfaceC83974a5, InterfaceC83974a<ProductTitleViewModelFactory> interfaceC83974a6, InterfaceC83974a<StringSource> interfaceC83974a7, InterfaceC83974a<Function0<CollisionProtectionViewModel>> interfaceC83974a8, InterfaceC83974a<Function0<CarOnlineCheckinViewModel>> interfaceC83974a9, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a10) {
        return new CarItinConfirmationViewModelFactory_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static CarItinConfirmationViewModelFactory newInstance(Function1<ItinCar, ItinConfirmationTimingInfoViewModel> function1, Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel> function2, ItinConfirmationDividerViewModel itinConfirmationDividerViewModel, Function1<Integer, SpacingViewModel> function12, ItinConfirmationType itinConfirmationType, ProductTitleViewModelFactory productTitleViewModelFactory, StringSource stringSource, Function0<CollisionProtectionViewModel> function0, Function0<CarOnlineCheckinViewModel> function02, TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker) {
        return new CarItinConfirmationViewModelFactory(function1, function2, itinConfirmationDividerViewModel, function12, itinConfirmationType, productTitleViewModelFactory, stringSource, function0, function02, tripsFeatureEligibilityChecker);
    }

    @Override // xt3.InterfaceC83974a
    public CarItinConfirmationViewModelFactory get() {
        return newInstance(this.timingInfoViewModelFactoryProvider.get(), this.pricingRewardsLinkViewModelFactoryProvider.get(), this.dividerViewModelProvider.get(), this.spacingViewModelFactoryProvider.get(), this.confirmationTypeProvider.get(), this.productTitleViewModelFactoryProvider.get(), this.stringSourceProvider.get(), this.collisionProtectionViewModelFactoryProvider.get(), this.carCheckinFactoryProvider.get(), this.tripsFeatureEligibilityCheckerProvider.get());
    }
}
