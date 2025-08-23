package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.trips.TripsRemoteDataSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.trips.common.navigation.TripsNavigator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripsAttachSavingsViewModel_Factory implements InterfaceC86007c<TripsAttachSavingsViewModel> {
    private final InterfaceC83974a<ItinConfirmationTracking> confirmationTrackingProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;
    private final InterfaceC83974a<TripsNavigator> tripsNavigatorProvider;
    private final InterfaceC83974a<TripsRemoteDataSource> tripsRemoteDataSourceProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public TripsAttachSavingsViewModel_Factory(InterfaceC83974a<TripsRemoteDataSource> interfaceC83974a, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<UserState> interfaceC83974a4, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a5, InterfaceC83974a<TripsNavigator> interfaceC83974a6) {
        this.tripsRemoteDataSourceProvider = interfaceC83974a;
        this.repositoryProvider = interfaceC83974a2;
        this.tnlEvaluatorProvider = interfaceC83974a3;
        this.userStateProvider = interfaceC83974a4;
        this.confirmationTrackingProvider = interfaceC83974a5;
        this.tripsNavigatorProvider = interfaceC83974a6;
    }

    public static TripsAttachSavingsViewModel_Factory create(InterfaceC83974a<TripsRemoteDataSource> interfaceC83974a, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<UserState> interfaceC83974a4, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a5, InterfaceC83974a<TripsNavigator> interfaceC83974a6) {
        return new TripsAttachSavingsViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static TripsAttachSavingsViewModel newInstance(TripsRemoteDataSource tripsRemoteDataSource, ItinConfirmationRepository itinConfirmationRepository, TnLEvaluator tnLEvaluator, UserState userState, ItinConfirmationTracking itinConfirmationTracking, TripsNavigator tripsNavigator) {
        return new TripsAttachSavingsViewModel(tripsRemoteDataSource, itinConfirmationRepository, tnLEvaluator, userState, itinConfirmationTracking, tripsNavigator);
    }

    @Override // xt3.InterfaceC83974a
    public TripsAttachSavingsViewModel get() {
        return newInstance(this.tripsRemoteDataSourceProvider.get(), this.repositoryProvider.get(), this.tnlEvaluatorProvider.get(), this.userStateProvider.get(), this.confirmationTrackingProvider.get(), this.tripsNavigatorProvider.get());
    }
}
