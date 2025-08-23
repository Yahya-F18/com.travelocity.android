package com.expedia.bookings.itin.confirmation.common;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4103j0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.trips.TripsRemoteDataSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.trips.common.navigation.TripsNavigator;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46469e;
import md0.l34;
import md0.mt0;
import md0.xx1;
import o30.TripsAttachSavingsQuery;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsAttachSavingsViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J/\u0010#\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0001¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0001¢\u0006\u0004\b$\u0010\u0017J\u0019\u0010'\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0001¢\u0006\u0004\b&\u0010\u0017J\u0019\u0010,\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0010H\u0001¢\u0006\u0004\b*\u0010+J\u0017\u0010/\u001a\u00020\u00122\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b1\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b7\u00108R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010?\u001a\u0004\b@\u0010AR\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020 0B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR#\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0G0B8\u0006¢\u0006\f\n\u0004\bH\u0010D\u001a\u0004\bI\u0010FR\u001f\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0B8\u0006¢\u0006\f\n\u0004\bK\u0010D\u001a\u0004\bL\u0010F¨\u0006M"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/services/trips/TripsRemoteDataSource;", "tripsRemoteDataSource", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "repository", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "confirmationTracking", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "tripsNavigator", "<init>", "(Lcom/expedia/bookings/services/trips/TripsRemoteDataSource;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;Lcom/expedia/trips/common/navigation/TripsNavigator;)V", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itin", "", "addTripsAttachSavingsBanners", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)V", "", "checkFlightsAttachSavingsCriteria", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)Z", "isFlightsLOB", "Lmd0/mt0;", "lob", "Lmd0/l34;", "variant", "", MJExtensionShareKt.SHARE_TRIP_TRIPID, "orderID", "Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsInput;", "getTripsAttachSavingsInput$trips_release", "(Lmd0/mt0;Lmd0/l34;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsInput;", "getTripsAttachSavingsInput", "checkHotelsAttachSavingsCriteria$trips_release", "checkHotelsAttachSavingsCriteria", "isLodgingLOB$trips_release", "isLodgingLOB", "itinObject", "Lmd0/xx1;", "getLineOfBusiness$trips_release", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)Lmd0/xx1;", "getLineOfBusiness", "Lke/l;", "clientSideAnalytics", "trackBottomSheetDismiss", "(Lke/l;)V", "fetchLodgingAttachBannerData", "Lcom/expedia/bookings/services/trips/TripsRemoteDataSource;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "getRepository", "()Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnlEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "getConfirmationTracking", "()Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "getTripsNavigator", "()Lcom/expedia/trips/common/navigation/TripsNavigator;", "Landroidx/lifecycle/j0;", "loadBottomSheet", "Landroidx/lifecycle/j0;", "getLoadBottomSheet", "()Landroidx/lifecycle/j0;", "", "tripAttachSavingsBanners", "getTripAttachSavingsBanners", "Lo30/g$c;", "tripsAttachLodgingBanner", "getTripsAttachLodgingBanner", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripsAttachSavingsViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final ItinConfirmationTracking confirmationTracking;

    @NotNull
    private final C4103j0<TripsAttachSavingsInput> loadBottomSheet;

    @NotNull
    private final ItinConfirmationRepository repository;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    @NotNull
    private final C4103j0<List<TripsAttachSavingsInput>> tripAttachSavingsBanners;

    @NotNull
    private final C4103j0<TripsAttachSavingsQuery.Data> tripsAttachLodgingBanner;

    @NotNull
    private final TripsNavigator tripsNavigator;

    @NotNull
    private final TripsRemoteDataSource tripsRemoteDataSource;

    @NotNull
    private final UserState userState;

    /* compiled from: TripsAttachSavingsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.confirmation.common.TripsAttachSavingsViewModel$fetchLodgingAttachBannerData$1", m123675f = "TripsAttachSavingsViewModel.kt", m123676l = {157}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.confirmation.common.TripsAttachSavingsViewModel$fetchLodgingAttachBannerData$1 */
    public static final class C114171 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Itin $itinObject;
        int label;
        final /* synthetic */ TripsAttachSavingsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C114171(Itin itin, TripsAttachSavingsViewModel tripsAttachSavingsViewModel, Continuation<? super C114171> continuation) {
            super(2, continuation);
            this.$itinObject = itin;
            this.this$0 = tripsAttachSavingsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C114171(this.$itinObject, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String tripId;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Itin itin = this.$itinObject;
                InterfaceC5604i<C46469e<TripsAttachSavingsQuery.Data>> interfaceC5604iTripsAttachSavingsBanner = (itin == null || (tripId = itin.getTripId()) == null) ? null : this.this$0.tripsRemoteDataSource.tripsAttachSavingsBanner(tripId, mt0.f195970l, l34.f194784g, this.$itinObject.getOrderId());
                if (interfaceC5604iTripsAttachSavingsBanner != null) {
                    final TripsAttachSavingsViewModel tripsAttachSavingsViewModel = this.this$0;
                    InterfaceC5606j<? super C46469e<TripsAttachSavingsQuery.Data>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.itin.confirmation.common.TripsAttachSavingsViewModel.fetchLodgingAttachBannerData.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((C46469e<TripsAttachSavingsQuery.Data>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object emit(C46469e<TripsAttachSavingsQuery.Data> c46469e, Continuation<? super Unit> continuation) {
                            tripsAttachSavingsViewModel.getTripsAttachLodgingBanner().mo18673n(c46469e.data);
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (interfaceC5604iTripsAttachSavingsBanner.collect(interfaceC5606j, this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C114171) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TripsAttachSavingsViewModel(@NotNull TripsRemoteDataSource tripsRemoteDataSource, @NotNull ItinConfirmationRepository repository, @NotNull TnLEvaluator tnlEvaluator, @NotNull UserState userState, @NotNull ItinConfirmationTracking confirmationTracking, @NotNull TripsNavigator tripsNavigator) {
        Itin itin;
        String tripId;
        Itin itin2;
        String tripId2;
        Intrinsics.checkNotNullParameter(tripsRemoteDataSource, "tripsRemoteDataSource");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(confirmationTracking, "confirmationTracking");
        Intrinsics.checkNotNullParameter(tripsNavigator, "tripsNavigator");
        this.tripsRemoteDataSource = tripsRemoteDataSource;
        this.repository = repository;
        this.tnlEvaluator = tnlEvaluator;
        this.userState = userState;
        this.confirmationTracking = confirmationTracking;
        this.tripsNavigator = tripsNavigator;
        C4103j0<TripsAttachSavingsInput> c4103j0 = new C4103j0<>();
        this.loadBottomSheet = c4103j0;
        this.tripAttachSavingsBanners = new C4103j0<>();
        this.tripsAttachLodgingBanner = new C4103j0<>();
        Itin itin3 = repository.getItin();
        addTripsAttachSavingsBanners(itin3);
        if (checkFlightsAttachSavingsCriteria(itin3) && TnLEvaluator.DefaultImpls.isVariantTwo$default(tnlEvaluator, TnLMVTValue.TRIPS_ATTACH_SAVINGS_CONFIRMATION_TEST, false, 2, null) && (itin2 = repository.getItin()) != null && (tripId2 = itin2.getTripId()) != null) {
            mt0 mt0Var = mt0.f195968j;
            l34 l34Var = l34.f194785h;
            Intrinsics.m123812g(itin3);
            c4103j0.mo18673n(getTripsAttachSavingsInput$trips_release(mt0Var, l34Var, tripId2, itin3.getOrderId()));
        }
        if (!checkHotelsAttachSavingsCriteria$trips_release(itin3) || (itin = repository.getItin()) == null || (tripId = itin.getTripId()) == null) {
            return;
        }
        mt0 mt0Var2 = mt0.f195970l;
        l34 l34Var2 = l34.f194785h;
        Intrinsics.m123812g(itin3);
        c4103j0.mo18673n(getTripsAttachSavingsInput$trips_release(mt0Var2, l34Var2, tripId, itin3.getOrderId()));
    }

    private final void addTripsAttachSavingsBanners(Itin itin) {
        String tripId;
        ArrayList arrayList = new ArrayList();
        if (checkFlightsAttachSavingsCriteria(itin) && this.tnlEvaluator.isVariant(TnLMVTValue.TRIPS_ATTACH_SAVINGS_CONFIRMATION_TEST, true) && itin != null && (tripId = itin.getTripId()) != null) {
            arrayList.add(getTripsAttachSavingsInput$trips_release(mt0.f195968j, l34.f194784g, tripId, itin.getOrderId()));
        }
        this.tripAttachSavingsBanners.mo18673n(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean checkFlightsAttachSavingsCriteria(com.expedia.bookings.itin.tripstore.data.Itin r6) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            if (r6 == 0) goto L34
            java.util.List r2 = r6.getFlights()
            if (r2 == 0) goto L34
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r3 = r2 instanceof java.util.Collection
            if (r3 == 0) goto L1a
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L1a
            goto L34
        L1a:
            java.util.Iterator r2 = r2.iterator()
        L1e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L34
            java.lang.Object r3 = r2.next()
            com.expedia.bookings.itin.tripstore.data.ItinFlight r3 = (com.expedia.bookings.itin.tripstore.data.ItinFlight) r3
            com.expedia.bookings.itin.tripstore.data.FlightType r3 = r3.getFlightType()
            com.expedia.bookings.itin.tripstore.data.FlightType r4 = com.expedia.bookings.itin.tripstore.data.FlightType.MULTI_DESTINATION
            if (r3 != r4) goto L1e
            r2 = r0
            goto L35
        L34:
            r2 = r1
        L35:
            boolean r6 = r5.isFlightsLOB(r6)
            if (r6 == 0) goto L46
            com.expedia.bookings.platformfeatures.user.UserState r5 = r5.userState
            boolean r5 = r5.isUserAuthenticated()
            if (r5 == 0) goto L46
            if (r2 != 0) goto L46
            return r0
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.confirmation.common.TripsAttachSavingsViewModel.checkFlightsAttachSavingsCriteria(com.expedia.bookings.itin.tripstore.data.Itin):boolean");
    }

    private final boolean isFlightsLOB(Itin itin) {
        return getLineOfBusiness$trips_release(itin) == xx1.f206406j;
    }

    public final boolean checkHotelsAttachSavingsCriteria$trips_release(Itin itin) {
        return isLodgingLOB$trips_release(itin) && this.userState.isUserAuthenticated();
    }

    public final void fetchLodgingAttachBannerData(Itin itinObject) {
        List<ItinHotel> hotels;
        boolean z14 = ((itinObject == null || (hotels = itinObject.getHotels()) == null) ? null : (ItinHotel) CollectionsKt.firstOrNull(hotels)) != null;
        if (this.tnlEvaluator.getEvaluationData(TnLMVTValue.TRIPS_ATTACH_SAVINGS_BANNER_CONFIRMATION, true).getBucketValue() == 1 && z14) {
            C84086k.m264625d(C4089e1.m18680a(this), C84060e1.m264495b(), null, new C114171(itinObject, this, null), 2, null);
        } else {
            this.tripsAttachLodgingBanner.mo18673n(null);
        }
    }

    @NotNull
    public final ItinConfirmationTracking getConfirmationTracking() {
        return this.confirmationTracking;
    }

    @NotNull
    public final xx1 getLineOfBusiness$trips_release(Itin itinObject) {
        xx1 xx1Var = xx1.f206411o;
        if (itinObject == null) {
            return xx1Var;
        }
        List<ItinFlight> flights = itinObject.getFlights();
        if (flights != null) {
            List<ItinFlight> list = flights;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((ItinFlight) it.next()).getBookingStatus() == BookingStatus.BOOKED) {
                        return xx1.f206406j;
                    }
                }
            }
        }
        List<ItinHotel> hotels = itinObject.getHotels();
        if (hotels == null) {
            return xx1Var;
        }
        List<ItinHotel> list2 = hotels;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return xx1Var;
        }
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            if (((ItinHotel) it4.next()).getBookingStatus() == BookingStatus.BOOKED) {
                return xx1.f206408l;
            }
        }
        return xx1Var;
    }

    @NotNull
    public final C4103j0<TripsAttachSavingsInput> getLoadBottomSheet() {
        return this.loadBottomSheet;
    }

    @NotNull
    public final ItinConfirmationRepository getRepository() {
        return this.repository;
    }

    @NotNull
    public final TnLEvaluator getTnlEvaluator() {
        return this.tnlEvaluator;
    }

    @NotNull
    public final C4103j0<List<TripsAttachSavingsInput>> getTripAttachSavingsBanners() {
        return this.tripAttachSavingsBanners;
    }

    @NotNull
    public final C4103j0<TripsAttachSavingsQuery.Data> getTripsAttachLodgingBanner() {
        return this.tripsAttachLodgingBanner;
    }

    @NotNull
    public final TripsAttachSavingsInput getTripsAttachSavingsInput$trips_release(@NotNull mt0 lob, @NotNull l34 variant, @NotNull String tripID, @NotNull String orderID) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(tripID, "tripID");
        Intrinsics.checkNotNullParameter(orderID, "orderID");
        return new TripsAttachSavingsInput(lob, variant, tripID, orderID, 0L, 16, null);
    }

    @NotNull
    public final TripsNavigator getTripsNavigator() {
        return this.tripsNavigator;
    }

    @NotNull
    public final UserState getUserState() {
        return this.userState;
    }

    public final boolean isLodgingLOB$trips_release(Itin itin) {
        return getLineOfBusiness$trips_release(itin) == xx1.f206408l;
    }

    public final void trackBottomSheetDismiss(ClientSideAnalytics clientSideAnalytics) {
        if (clientSideAnalytics != null) {
            this.confirmationTracking.trackTripAttachSavingsSheetDismiss(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId());
        }
    }
}
