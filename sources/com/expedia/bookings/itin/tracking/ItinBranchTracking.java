package com.expedia.bookings.itin.tracking;

import com.expedia.analytics.legacy.branch.BranchEventSource;
import com.expedia.analytics.legacy.branch.BranchEventTrackingUtils;
import com.expedia.analytics.legacy.branch.BranchTracking;
import com.expedia.analytics.legacy.branch.data.BranchFlightPurchaseData;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.egTrueValue.EGTrueValueResponse;
import com.expedia.bookings.egTrueValue.EGTrueValueService;
import com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking;
import com.expedia.bookings.itin.tripstore.data.Address;
import com.expedia.bookings.itin.tripstore.data.AirportInfo;
import com.expedia.bookings.itin.tripstore.data.CarCategory;
import com.expedia.bookings.itin.tripstore.data.CarLocation;
import com.expedia.bookings.itin.tripstore.data.CarVendor;
import com.expedia.bookings.itin.tripstore.data.Flight;
import com.expedia.bookings.itin.tripstore.data.HotelPropertyInfo;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.ItinLeg;
import com.expedia.bookings.itin.tripstore.data.ItinLx;
import com.expedia.bookings.itin.tripstore.data.ItinTime;
import com.expedia.bookings.itin.tripstore.data.LxItinLocation;
import com.expedia.bookings.itin.tripstore.data.Passengers;
import com.expedia.bookings.itin.tripstore.data.TotalPriceDetails;
import com.expedia.bookings.itin.tripstore.data.TotalTripPrice;
import com.expedia.bookings.itin.tripstore.data.Traveler;
import com.expedia.bookings.utils.Constants;
import com.expedia.p125lx.common.MapConstants;
import ds3.C23110c;
import ds3.EnumC23111d;
import du3.C23268a;
import io.branch.indexing.BranchUniversalObject;
import io.branch.referral.util.ContentMetadata;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41404j;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.Days;
import org.json.JSONException;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ItinBranchTracking.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020!2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b0\u0010/J\u0017\u00101\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b1\u0010/J\u0017\u00102\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b2\u0010/J\u0017\u00103\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b3\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00107R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00108¨\u00069"}, m122960d2 = {"Lcom/expedia/bookings/itin/tracking/ItinBranchTracking;", "Lcom/expedia/bookings/itin/confirmation/tracking/PurchaseTracking;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/analytics/legacy/branch/BranchTracking;", "branchTracking", "Lcom/expedia/analytics/legacy/branch/BranchEventSource;", "branchEventSource", "Lcom/expedia/bookings/egTrueValue/EGTrueValueService;", "egTrueValueService", "Lxv3/o0;", "coroutineScope", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/analytics/legacy/branch/BranchTracking;Lcom/expedia/analytics/legacy/branch/BranchEventSource;Lcom/expedia/bookings/egTrueValue/EGTrueValueService;Lxv3/o0;)V", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itin", "", "grossBookingValue", "", "currency", "Lcom/expedia/bookings/egTrueValue/EGTrueValueResponse$Data;", "fetchTrueValue", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;DLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFlightNumberFromFirstLegFirstSegment", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)Ljava/lang/String;", "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", Constants.PRODUCT_HOTEL, "Ljava/util/Date;", "getHotelCheckOutDate", "(Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;)Ljava/util/Date;", "getHotelCheckInDate", "getRevenue", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)D", "", "getStayDuration", "(Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;)I", "getItinHotel", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "Lcom/expedia/bookings/itin/tripstore/data/ItinCar;", "car", "getNumDaysRented", "(Lcom/expedia/bookings/itin/tripstore/data/ItinCar;)I", "itinNumber", "getAdvertiserRefId", "(Ljava/lang/String;)Ljava/lang/String;", "", "trackLxConfirmation", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)V", "trackHotelConfirmation", "trackFlightConfirmation", "trackBundleConfirmation", "trackCarConfirmation", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/analytics/legacy/branch/BranchTracking;", "Lcom/expedia/analytics/legacy/branch/BranchEventSource;", "Lcom/expedia/bookings/egTrueValue/EGTrueValueService;", "Lxv3/o0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinBranchTracking implements PurchaseTracking {
    public static final int $stable = 8;

    @NotNull
    private final BranchEventSource branchEventSource;

    @NotNull
    private final BranchTracking branchTracking;

    @NotNull
    private final InterfaceC84103o0 coroutineScope;

    @NotNull
    private final EGTrueValueService egTrueValueService;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    /* compiled from: ItinBranchTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tracking.ItinBranchTracking", m123675f = "ItinBranchTracking.kt", m123676l = {248}, m123677m = "fetchTrueValue")
    /* renamed from: com.expedia.bookings.itin.tracking.ItinBranchTracking$fetchTrueValue$1 */
    public static final class C115321 extends ContinuationImpl {
        double D$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C115321(Continuation<? super C115321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ItinBranchTracking.this.fetchTrueValue(null, MapConstants.DEFAULT_COORDINATE, null, this);
        }
    }

    /* compiled from: ItinBranchTracking.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tracking.ItinBranchTracking$trackBundleConfirmation$1", m123675f = "ItinBranchTracking.kt", m123676l = {171}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.tracking.ItinBranchTracking$trackBundleConfirmation$1 */
    public static final class C115331 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Itin $itin;
        double D$0;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C115331(Itin itin, Continuation<? super C115331> continuation) {
            super(2, continuation);
            this.$itin = itin;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItinBranchTracking.this.new C115331(this.$itin, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            double d14;
            Object objFetchTrueValue;
            ItinHotel itinHotel;
            String str;
            int i14;
            String str2;
            HotelPropertyInfo hotelPropertyInfo;
            Address address;
            HotelPropertyInfo hotelPropertyInfo2;
            Object objM68194g = C23268a.m68194g();
            int i15 = this.label;
            String name = null;
            if (i15 == 0) {
                ResultKt.m122984b(obj);
                ItinHotel itinHotel2 = ItinBranchTracking.this.getItinHotel(this.$itin);
                String city = (itinHotel2 == null || (hotelPropertyInfo = itinHotel2.getHotelPropertyInfo()) == null || (address = hotelPropertyInfo.getAddress()) == null) ? null : address.getCity();
                String str3 = city == null ? "" : city;
                int stayDuration = ItinBranchTracking.this.getStayDuration(itinHotel2);
                double revenue = ItinBranchTracking.this.getRevenue(this.$itin);
                d14 = revenue / stayDuration;
                String flightNumberFromFirstLegFirstSegment = ItinBranchTracking.this.getFlightNumberFromFirstLegFirstSegment(this.$itin);
                TotalTripPrice totalTripPrice = this.$itin.getTotalTripPrice();
                String currency = totalTripPrice != null ? totalTripPrice.getCurrency() : null;
                String str4 = currency != null ? currency : "";
                ItinBranchTracking itinBranchTracking = ItinBranchTracking.this;
                Itin itin = this.$itin;
                this.L$0 = itinHotel2;
                this.L$1 = str3;
                this.L$2 = flightNumberFromFirstLegFirstSegment;
                this.I$0 = stayDuration;
                this.D$0 = d14;
                this.label = 1;
                objFetchTrueValue = itinBranchTracking.fetchTrueValue(itin, revenue, str4, this);
                if (objFetchTrueValue == objM68194g) {
                    return objM68194g;
                }
                itinHotel = itinHotel2;
                str = str3;
                i14 = stayDuration;
                str2 = flightNumberFromFirstLegFirstSegment;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                double d15 = this.D$0;
                i14 = this.I$0;
                str2 = (String) this.L$2;
                str = (String) this.L$1;
                itinHotel = (ItinHotel) this.L$0;
                ResultKt.m122984b(obj);
                d14 = d15;
                objFetchTrueValue = obj;
            }
            EGTrueValueResponse.Data data = (EGTrueValueResponse.Data) objFetchTrueValue;
            BranchUniversalObject branchUniversalObject = ItinBranchTracking.this.branchEventSource.getBranchUniversalObject("package_confirmation_item");
            ContentMetadata contentMetadataM104758c = branchUniversalObject.m104758c();
            contentMetadataM104758c.m105234e(Boxing.m123670b(i14));
            contentMetadataM104758c.m105230a("sub1", str);
            contentMetadataM104758c.m105230a("sub2", str2);
            contentMetadataM104758c.m105232c(Boxing.m123670b(d14), null);
            contentMetadataM104758c.m105230a("revenue", String.valueOf(data.getEgTrueValueAmountLocal()));
            contentMetadataM104758c.m105230a("currency", data.getCurrency());
            C23110c branchEvent = ItinBranchTracking.this.branchEventSource.getBranchEvent("PURCHASE");
            ItinBranchTracking itinBranchTracking2 = ItinBranchTracking.this;
            Itin itin2 = this.$itin;
            branchEvent.m67663h("package_confirmation");
            branchEvent.m67666k(itinBranchTracking2.getAdvertiserRefId(itin2.getTripNumber()));
            branchEvent.m67657b("quantity", String.valueOf(i14));
            branchEvent.m67657b("contentId", itinHotel != null ? itinHotel.getHotelId() : null);
            if (itinHotel != null && (hotelPropertyInfo2 = itinHotel.getHotelPropertyInfo()) != null) {
                name = hotelPropertyInfo2.getName();
            }
            branchEvent.m67657b("contentType", name);
            branchEvent.m67657b("date1", String.valueOf(itinBranchTracking2.getHotelCheckInDate(itinHotel)));
            branchEvent.m67657b("date2", String.valueOf(itinBranchTracking2.getHotelCheckOutDate(itinHotel)));
            branchEvent.m67664i(data.getEgTrueValueAmountLocal());
            branchEvent.m67662g(EnumC23111d.m67670b(data.getCurrency()));
            branchEvent.m67656a(branchUniversalObject);
            ItinBranchTracking.this.branchTracking.measureEvent(branchEvent);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C115331) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ItinBranchTracking.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tracking.ItinBranchTracking$trackCarConfirmation$1", m123675f = "ItinBranchTracking.kt", m123676l = {214}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.tracking.ItinBranchTracking$trackCarConfirmation$1 */
    public static final class C115341 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Itin $itin;
        double D$0;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        final /* synthetic */ ItinBranchTracking this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C115341(Itin itin, ItinBranchTracking itinBranchTracking, Continuation<? super C115341> continuation) {
            super(2, continuation);
            this.$itin = itin;
            this.this$0 = itinBranchTracking;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C115341(this.$itin, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            String str;
            Date date;
            Date date2;
            String str2;
            int i14;
            Object objFetchTrueValue;
            double d14;
            String str3;
            String str4;
            String str5;
            CarCategory carCategory;
            CarLocation dropOffLocation;
            CarLocation pickupLocation;
            ItinTime dropOffTime;
            DateTime dateTime;
            ItinTime pickupTime;
            DateTime dateTime2;
            CarVendor carVendor;
            Object objM68194g = C23268a.m68194g();
            int i15 = this.label;
            if (i15 == 0) {
                ResultKt.m122984b(obj);
                List<ItinCar> cars = this.$itin.getCars();
                ItinCar itinCar = cars != null ? (ItinCar) CollectionsKt.firstOrNull(cars) : null;
                String longName = (itinCar == null || (carVendor = itinCar.getCarVendor()) == null) ? null : carVendor.getLongName();
                str = longName == null ? "" : longName;
                date = (itinCar == null || (pickupTime = itinCar.getPickupTime()) == null || (dateTime2 = pickupTime.getDateTime()) == null) ? null : dateTime2.toDate();
                date2 = (itinCar == null || (dropOffTime = itinCar.getDropOffTime()) == null || (dateTime = dropOffTime.getDateTime()) == null) ? null : dateTime.toDate();
                String locationCode = (itinCar == null || (pickupLocation = itinCar.getPickupLocation()) == null) ? null : pickupLocation.getLocationCode();
                str2 = locationCode == null ? "" : locationCode;
                String locationCode2 = (itinCar == null || (dropOffLocation = itinCar.getDropOffLocation()) == null) ? null : dropOffLocation.getLocationCode();
                String str6 = locationCode2 == null ? "" : locationCode2;
                String strName = (itinCar == null || (carCategory = itinCar.getCarCategory()) == null) ? null : carCategory.name();
                String str7 = strName == null ? "" : strName;
                double revenue = this.this$0.getRevenue(this.$itin);
                TotalTripPrice totalTripPrice = this.$itin.getTotalTripPrice();
                String currency = totalTripPrice != null ? totalTripPrice.getCurrency() : null;
                String str8 = currency == null ? "" : currency;
                ItinBranchTracking itinBranchTracking = this.this$0;
                String tripNumber = this.$itin.getTripNumber();
                String advertiserRefId = itinBranchTracking.getAdvertiserRefId(tripNumber != null ? tripNumber : "");
                int numDaysRented = this.this$0.getNumDaysRented(itinCar);
                ItinBranchTracking itinBranchTracking2 = this.this$0;
                Itin itin = this.$itin;
                this.L$0 = str;
                this.L$1 = date;
                this.L$2 = date2;
                this.L$3 = str2;
                this.L$4 = str6;
                this.L$5 = str7;
                this.L$6 = advertiserRefId;
                this.D$0 = revenue;
                this.I$0 = numDaysRented;
                this.label = 1;
                i14 = numDaysRented;
                objFetchTrueValue = itinBranchTracking2.fetchTrueValue(itin, revenue, str8, this);
                if (objFetchTrueValue == objM68194g) {
                    return objM68194g;
                }
                d14 = revenue;
                str3 = advertiserRefId;
                str4 = str6;
                str5 = str7;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i16 = this.I$0;
                d14 = this.D$0;
                str3 = (String) this.L$6;
                str5 = (String) this.L$5;
                str4 = (String) this.L$4;
                str2 = (String) this.L$3;
                date2 = (Date) this.L$2;
                date = (Date) this.L$1;
                str = (String) this.L$0;
                ResultKt.m122984b(obj);
                i14 = i16;
                objFetchTrueValue = obj;
            }
            EGTrueValueResponse.Data data = (EGTrueValueResponse.Data) objFetchTrueValue;
            BranchUniversalObject branchUniversalObject = this.this$0.branchEventSource.getBranchUniversalObject("car_confirmation_item");
            ContentMetadata contentMetadataM104758c = branchUniversalObject.m104758c();
            contentMetadataM104758c.m105234e(Boxing.m123670b(1.0d));
            contentMetadataM104758c.m105230a("revenue", String.valueOf(data.getEgTrueValueAmountLocal()));
            contentMetadataM104758c.m105230a("currency", data.getCurrency());
            contentMetadataM104758c.m105232c(Boxing.m123670b(d14 / i14), null);
            contentMetadataM104758c.m105230a("sub1", str);
            contentMetadataM104758c.m105230a("sub2", str2);
            contentMetadataM104758c.m105230a("sub3", str4);
            contentMetadataM104758c.m105230a("sub4", str5);
            C23110c branchEvent = this.this$0.branchEventSource.getBranchEvent("PURCHASE");
            branchEvent.m67663h("car_confirmation");
            branchEvent.m67664i(data.getEgTrueValueAmountLocal());
            branchEvent.m67662g(EnumC23111d.m67670b(data.getCurrency()));
            branchEvent.m67666k(str3);
            branchEvent.m67657b("date1", String.valueOf(date));
            branchEvent.m67657b("date2", String.valueOf(date2));
            branchEvent.m67656a(branchUniversalObject);
            this.this$0.branchTracking.measureEvent(branchEvent);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C115341) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ItinBranchTracking.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tracking.ItinBranchTracking$trackFlightConfirmation$1", m123675f = "ItinBranchTracking.kt", m123676l = {132}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.tracking.ItinBranchTracking$trackFlightConfirmation$1 */
    public static final class C115351 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Itin $itin;
        double D$0;
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ ItinBranchTracking this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C115351(Itin itin, ItinBranchTracking itinBranchTracking, Continuation<? super C115351> continuation) {
            super(2, continuation);
            this.$itin = itin;
            this.this$0 = itinBranchTracking;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C115351(this.$itin, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objFetchTrueValue;
            List<ItinFlight> list;
            ItinFlight itinFlight;
            int i14;
            double d14;
            List<Passengers> passengers;
            Double total;
            String str;
            List<Flight> segments;
            Flight flight;
            ItinTime arrivalTime;
            AirportInfo arrivalAirport;
            List<ItinLeg> legs;
            ItinTime departureTime;
            List<ItinLeg> legs2;
            ItinLeg itinLeg;
            List<Flight> segments2;
            AirportInfo departingAirport;
            List<ItinLeg> legs3;
            Object objM68194g = C23268a.m68194g();
            int i15 = this.label;
            if (i15 == 0) {
                ResultKt.m122984b(obj);
                List<ItinFlight> flights = this.$itin.getFlights();
                ItinFlight itinFlight2 = flights != null ? (ItinFlight) CollectionsKt.firstOrNull(flights) : null;
                TotalTripPrice totalTripPrice = this.$itin.getTotalTripPrice();
                double dDoubleValue = (totalTripPrice == null || (total = totalTripPrice.getTotal()) == null) ? MapConstants.DEFAULT_COORDINATE : total.doubleValue();
                String currency = totalTripPrice != null ? totalTripPrice.getCurrency() : null;
                String str2 = currency == null ? "" : currency;
                int size = (itinFlight2 == null || (passengers = itinFlight2.getPassengers()) == null) ? 1 : passengers.size();
                double d15 = dDoubleValue / size;
                ItinBranchTracking itinBranchTracking = this.this$0;
                Itin itin = this.$itin;
                this.L$0 = flights;
                this.L$1 = itinFlight2;
                this.I$0 = size;
                this.D$0 = d15;
                this.label = 1;
                objFetchTrueValue = itinBranchTracking.fetchTrueValue(itin, dDoubleValue, str2, this);
                if (objFetchTrueValue == objM68194g) {
                    return objM68194g;
                }
                list = flights;
                itinFlight = itinFlight2;
                i14 = size;
                d14 = d15;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                double d16 = this.D$0;
                int i16 = this.I$0;
                itinFlight = (ItinFlight) this.L$1;
                list = (List) this.L$0;
                ResultKt.m122984b(obj);
                d14 = d16;
                i14 = i16;
                objFetchTrueValue = obj;
            }
            EGTrueValueResponse.Data data = (EGTrueValueResponse.Data) objFetchTrueValue;
            ItinLeg itinLeg2 = (itinFlight == null || (legs3 = itinFlight.getLegs()) == null) ? null : (ItinLeg) CollectionsKt.firstOrNull(legs3);
            String airportID = (itinLeg2 == null || (departingAirport = itinLeg2.getDepartingAirport()) == null) ? null : departingAirport.getAirportID();
            String str3 = airportID == null ? "" : airportID;
            Flight flight2 = (itinFlight == null || (legs2 = itinFlight.getLegs()) == null || (itinLeg = (ItinLeg) CollectionsKt.firstOrNull(legs2)) == null || (segments2 = itinLeg.getSegments()) == null) ? null : (Flight) CollectionsKt.firstOrNull(segments2);
            String airlineCode = flight2 != null ? flight2.getAirlineCode() : null;
            String str4 = airlineCode == null ? "" : airlineCode;
            Date date = new DateTime((flight2 == null || (departureTime = flight2.getDepartureTime()) == null) ? null : departureTime.getRaw()).toDate();
            ItinFlight itinFlight3 = list != null ? (ItinFlight) CollectionsKt.m123306I0(list) : null;
            ItinLeg itinLeg3 = (itinFlight3 == null || (legs = itinFlight3.getLegs()) == null) ? null : (ItinLeg) CollectionsKt.m123306I0(legs);
            String airportID2 = (itinLeg3 == null || (arrivalAirport = itinLeg3.getArrivalAirport()) == null) ? null : arrivalAirport.getAirportID();
            String str5 = airportID2 == null ? "" : airportID2;
            Date date2 = new DateTime((itinLeg3 == null || (segments = itinLeg3.getSegments()) == null || (flight = (Flight) CollectionsKt.m123306I0(segments)) == null || (arrivalTime = flight.getArrivalTime()) == null) ? null : arrivalTime.getRaw()).toDate();
            String tripNumber = this.$itin.getTripNumber();
            if (tripNumber != null) {
                str = tripNumber;
            } else {
                String orderNumber = itinFlight != null ? itinFlight.getOrderNumber() : null;
                if (orderNumber == null) {
                    tripNumber = "-1";
                    str = tripNumber;
                } else {
                    str = orderNumber;
                }
            }
            Intrinsics.m123812g(date);
            Intrinsics.m123812g(date2);
            BranchEventTrackingUtils.trackFlightBooked(new BranchFlightPurchaseData(i14, d14, str3, str5, str4, date, date2, data.getEgTrueValueAmountLocal(), data.getCurrency(), str));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C115351) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ItinBranchTracking.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tracking.ItinBranchTracking$trackHotelConfirmation$1", m123675f = "ItinBranchTracking.kt", m123676l = {93}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.tracking.ItinBranchTracking$trackHotelConfirmation$1 */
    public static final class C115361 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Itin $itin;
        double D$0;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C115361(Itin itin, Continuation<? super C115361> continuation) {
            super(2, continuation);
            this.$itin = itin;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItinBranchTracking.this.new C115361(this.$itin, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            double d14;
            Object objFetchTrueValue;
            ItinHotel itinHotel;
            Date date;
            Date date2;
            int i14;
            TotalPriceDetails totalPriceDetails;
            TotalPriceDetails totalPriceDetails2;
            String total;
            Double dM130396m;
            HotelPropertyInfo hotelPropertyInfo;
            HotelPropertyInfo hotelPropertyInfo2;
            Address address;
            Object objM68194g = C23268a.m68194g();
            int i15 = this.label;
            String name = null;
            if (i15 == 0) {
                ResultKt.m122984b(obj);
                ItinHotel itinHotel2 = ItinBranchTracking.this.getItinHotel(this.$itin);
                Date hotelCheckInDate = ItinBranchTracking.this.getHotelCheckInDate(itinHotel2);
                Date hotelCheckOutDate = ItinBranchTracking.this.getHotelCheckOutDate(itinHotel2);
                int stayDuration = ItinBranchTracking.this.getStayDuration(itinHotel2);
                double dDoubleValue = (itinHotel2 == null || (totalPriceDetails2 = itinHotel2.getTotalPriceDetails()) == null || (total = totalPriceDetails2.getTotal()) == null || (dM130396m = C41404j.m130396m(total)) == null) ? MapConstants.DEFAULT_COORDINATE : dM130396m.doubleValue();
                d14 = dDoubleValue / stayDuration;
                String strValueOf = String.valueOf((itinHotel2 == null || (totalPriceDetails = itinHotel2.getTotalPriceDetails()) == null) ? null : totalPriceDetails.getPrimaryCurrencyCode());
                ItinBranchTracking itinBranchTracking = ItinBranchTracking.this;
                Itin itin = this.$itin;
                this.L$0 = itinHotel2;
                this.L$1 = hotelCheckInDate;
                this.L$2 = hotelCheckOutDate;
                this.I$0 = stayDuration;
                this.D$0 = d14;
                this.label = 1;
                objFetchTrueValue = itinBranchTracking.fetchTrueValue(itin, dDoubleValue, strValueOf, this);
                if (objFetchTrueValue == objM68194g) {
                    return objM68194g;
                }
                itinHotel = itinHotel2;
                date = hotelCheckInDate;
                date2 = hotelCheckOutDate;
                i14 = stayDuration;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                double d15 = this.D$0;
                i14 = this.I$0;
                date2 = (Date) this.L$2;
                date = (Date) this.L$1;
                itinHotel = (ItinHotel) this.L$0;
                ResultKt.m122984b(obj);
                d14 = d15;
                objFetchTrueValue = obj;
            }
            EGTrueValueResponse.Data data = (EGTrueValueResponse.Data) objFetchTrueValue;
            BranchUniversalObject branchUniversalObject = ItinBranchTracking.this.branchEventSource.getBranchUniversalObject("hotel_confirmation_item");
            ContentMetadata contentMetadataM104758c = branchUniversalObject.m104758c();
            contentMetadataM104758c.m105234e(Boxing.m123670b(i14));
            String city = (itinHotel == null || (hotelPropertyInfo2 = itinHotel.getHotelPropertyInfo()) == null || (address = hotelPropertyInfo2.getAddress()) == null) ? null : address.getCity();
            if (city == null) {
                city = "";
            }
            contentMetadataM104758c.m105230a("sub1", city);
            contentMetadataM104758c.m105232c(Boxing.m123670b(d14), null);
            contentMetadataM104758c.m105230a("revenue", String.valueOf(data.getEgTrueValueAmountLocal()));
            contentMetadataM104758c.m105230a("currency", data.getCurrency());
            C23110c branchEvent = ItinBranchTracking.this.branchEventSource.getBranchEvent("PURCHASE");
            ItinBranchTracking itinBranchTracking2 = ItinBranchTracking.this;
            Itin itin2 = this.$itin;
            branchEvent.m67663h("hotel_confirmation");
            branchEvent.m67666k(itinBranchTracking2.getAdvertiserRefId(itin2.getTripNumber()));
            branchEvent.m67657b("quantity", String.valueOf(i14));
            branchEvent.m67657b("contentId", itinHotel != null ? itinHotel.getHotelId() : null);
            if (itinHotel != null && (hotelPropertyInfo = itinHotel.getHotelPropertyInfo()) != null) {
                name = hotelPropertyInfo.getName();
            }
            branchEvent.m67657b("contentType", name);
            branchEvent.m67657b("date1", String.valueOf(date));
            branchEvent.m67657b("date2", String.valueOf(date2));
            branchEvent.m67664i(data.getEgTrueValueAmountLocal());
            branchEvent.m67662g(EnumC23111d.m67670b(data.getCurrency()));
            branchEvent.m67656a(branchUniversalObject);
            BranchEventTrackingUtils.trackEvent(branchEvent);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C115361) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ItinBranchTracking.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tracking.ItinBranchTracking$trackLxConfirmation$1", m123675f = "ItinBranchTracking.kt", m123676l = {57}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.tracking.ItinBranchTracking$trackLxConfirmation$1 */
    public static final class C115371 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Itin $itin;
        double D$0;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ ItinBranchTracking this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C115371(Itin itin, ItinBranchTracking itinBranchTracking, Continuation<? super C115371> continuation) {
            super(2, continuation);
            this.$itin = itin;
            this.this$0 = itinBranchTracking;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C115371(this.$itin, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            String str;
            String str2;
            double d14;
            List<Traveler> travelers;
            Object objFetchTrueValue;
            String str3;
            String str4;
            int i14;
            Date date;
            String travelerCount;
            Integer intOrNull;
            ItinTime startTime;
            DateTime dateTime;
            Double total;
            LxItinLocation activityLocation;
            Object objM68194g = C23268a.m68194g();
            int i15 = this.label;
            if (i15 == 0) {
                ResultKt.m122984b(obj);
                List<ItinLx> activities = this.$itin.getActivities();
                ItinLx itinLx = activities != null ? (ItinLx) CollectionsKt.firstOrNull(activities) : null;
                String tripNumber = this.$itin.getTripNumber();
                str = tripNumber == null ? "" : tripNumber;
                String activityId = itinLx != null ? itinLx.getActivityId() : null;
                str2 = activityId == null ? "" : activityId;
                String city = (itinLx == null || (activityLocation = itinLx.getActivityLocation()) == null) ? null : activityLocation.getCity();
                String str5 = city == null ? "" : city;
                TotalTripPrice totalTripPrice = this.$itin.getTotalTripPrice();
                d14 = MapConstants.DEFAULT_COORDINATE;
                double dDoubleValue = (totalTripPrice == null || (total = totalTripPrice.getTotal()) == null) ? 0.0d : total.doubleValue();
                TotalTripPrice totalTripPrice2 = this.$itin.getTotalTripPrice();
                String currency = totalTripPrice2 != null ? totalTripPrice2.getCurrency() : null;
                String str6 = currency == null ? "" : currency;
                Date date2 = (itinLx == null || (startTime = itinLx.getStartTime()) == null || (dateTime = startTime.getDateTime()) == null) ? null : dateTime.toDate();
                String activityTitle = itinLx != null ? itinLx.getActivityTitle() : null;
                if (activityTitle == null) {
                    activityTitle = "";
                }
                int size = (itinLx == null || (travelerCount = itinLx.getTravelerCount()) == null || (intOrNull = StringsKt.toIntOrNull(travelerCount)) == null) ? (itinLx == null || (travelers = itinLx.getTravelers()) == null) ? 0 : travelers.size() : intOrNull.intValue();
                if (size > 0) {
                    d14 = dDoubleValue / size;
                }
                ItinBranchTracking itinBranchTracking = this.this$0;
                Itin itin = this.$itin;
                this.L$0 = str;
                this.L$1 = str2;
                this.L$2 = str5;
                this.L$3 = date2;
                this.L$4 = activityTitle;
                this.I$0 = size;
                this.D$0 = d14;
                this.label = 1;
                String str7 = activityTitle;
                double d15 = dDoubleValue;
                int i16 = size;
                objFetchTrueValue = itinBranchTracking.fetchTrueValue(itin, d15, str6, this);
                if (objFetchTrueValue == objM68194g) {
                    return objM68194g;
                }
                str3 = str7;
                str4 = str5;
                i14 = i16;
                date = date2;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                double d16 = this.D$0;
                i14 = this.I$0;
                str3 = (String) this.L$4;
                date = (Date) this.L$3;
                str4 = (String) this.L$2;
                str2 = (String) this.L$1;
                str = (String) this.L$0;
                ResultKt.m122984b(obj);
                d14 = d16;
                objFetchTrueValue = obj;
            }
            EGTrueValueResponse.Data data = (EGTrueValueResponse.Data) objFetchTrueValue;
            BranchUniversalObject branchUniversalObject = this.this$0.branchEventSource.getBranchUniversalObject("lx_confirmation_item");
            ContentMetadata contentMetadataM104758c = branchUniversalObject.m104758c();
            contentMetadataM104758c.m105234e(Boxing.m123670b(i14));
            contentMetadataM104758c.m105230a("revenue", String.valueOf(data.getEgTrueValueAmountLocal()));
            contentMetadataM104758c.m105230a("currency", data.getCurrency());
            contentMetadataM104758c.m105232c(Boxing.m123670b(d14), null);
            contentMetadataM104758c.m105230a("sub2", str4);
            contentMetadataM104758c.m105230a("sub3", str3);
            C23110c branchEvent = this.this$0.branchEventSource.getBranchEvent("PURCHASE");
            ItinBranchTracking itinBranchTracking2 = this.this$0;
            branchEvent.m67663h("lx_confirmation");
            branchEvent.m67664i(data.getEgTrueValueAmountLocal());
            branchEvent.m67662g(EnumC23111d.m67670b(data.getCurrency()));
            branchEvent.m67657b("quantity", String.valueOf(i14));
            branchEvent.m67657b("contentId", str2);
            branchEvent.m67666k(itinBranchTracking2.getAdvertiserRefId(str));
            branchEvent.m67657b("date1", String.valueOf(date));
            branchEvent.m67656a(branchUniversalObject);
            this.this$0.branchTracking.measureEvent(branchEvent);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C115371) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ItinBranchTracking(@NotNull PointOfSaleSource pointOfSaleSource, @NotNull BranchTracking branchTracking, @NotNull BranchEventSource branchEventSource, @NotNull EGTrueValueService egTrueValueService, @NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(branchTracking, "branchTracking");
        Intrinsics.checkNotNullParameter(branchEventSource, "branchEventSource");
        Intrinsics.checkNotNullParameter(egTrueValueService, "egTrueValueService");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.pointOfSaleSource = pointOfSaleSource;
        this.branchTracking = branchTracking;
        this.branchEventSource = branchEventSource;
        this.egTrueValueService = egTrueValueService;
        this.coroutineScope = coroutineScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchTrueValue(com.expedia.bookings.itin.tripstore.data.Itin r10, double r11, java.lang.String r13, kotlin.coroutines.Continuation<? super com.expedia.bookings.egTrueValue.EGTrueValueResponse.Data> r14) {
        /*
            r9 = this;
            boolean r0 = r14 instanceof com.expedia.bookings.itin.tracking.ItinBranchTracking.C115321
            if (r0 == 0) goto L14
            r0 = r14
            com.expedia.bookings.itin.tracking.ItinBranchTracking$fetchTrueValue$1 r0 = (com.expedia.bookings.itin.tracking.ItinBranchTracking.C115321) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r8 = r0
            goto L1a
        L14:
            com.expedia.bookings.itin.tracking.ItinBranchTracking$fetchTrueValue$1 r0 = new com.expedia.bookings.itin.tracking.ItinBranchTracking$fetchTrueValue$1
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r8.result
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r8.label
            r2 = 1
            if (r1 == 0) goto L3a
            if (r1 != r2) goto L32
            double r11 = r8.D$0
            java.lang.Object r9 = r8.L$0
            r13 = r9
            java.lang.String r13 = (java.lang.String) r13
            kotlin.ResultKt.m122984b(r14)
            goto L73
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            kotlin.ResultKt.m122984b(r14)
            r14 = r2
            java.lang.String r2 = r10.getTripNumber()
            if (r2 == 0) goto L79
            com.expedia.bookings.egTrueValue.EGTrueValueService r1 = r9.egTrueValueService
            com.expedia.bookings.androidcommon.pos.PointOfSaleSource r9 = r9.pointOfSaleSource
            com.expedia.bookings.androidcommon.pos.IPointOfSale r9 = r9.getPointOfSale()
            int r9 = r9.getSiteId()
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r9)
            com.expedia.bookings.itin.tripstore.data.Email r9 = r10.getEmail()
            if (r9 == 0) goto L60
            java.lang.String r9 = r9.getMEmail()
        L5e:
            r4 = r9
            goto L62
        L60:
            r9 = 0
            goto L5e
        L62:
            r8.L$0 = r13
            r8.D$0 = r11
            r8.label = r14
            r5 = r11
            r7 = r13
            java.lang.Object r14 = r1.getEstimatedGrossProfit(r2, r3, r4, r5, r7, r8)
            if (r14 != r0) goto L71
            return r0
        L71:
            r11 = r5
            r13 = r7
        L73:
            com.expedia.bookings.egTrueValue.EGTrueValueResponse$Data r14 = (com.expedia.bookings.egTrueValue.EGTrueValueResponse.Data) r14
            if (r14 != 0) goto L78
            goto L7b
        L78:
            return r14
        L79:
            r5 = r11
            r7 = r13
        L7b:
            com.expedia.bookings.egTrueValue.EGTrueValueResponse$Data r9 = new com.expedia.bookings.egTrueValue.EGTrueValueResponse$Data
            r9.<init>(r11, r13)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.tracking.ItinBranchTracking.fetchTrueValue(com.expedia.bookings.itin.tripstore.data.Itin, double, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAdvertiserRefId(String itinNumber) {
        return itinNumber + ":" + this.pointOfSaleSource.getPointOfSale().getTpid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getFlightNumberFromFirstLegFirstSegment(Itin itin) {
        ItinFlight itinFlight;
        List<ItinLeg> legs;
        ItinLeg itinLeg;
        Flight flight;
        List<ItinFlight> flights = itin.getFlights();
        String flightNumber = null;
        if (flights != null && (itinFlight = (ItinFlight) CollectionsKt.firstOrNull(flights)) != null && (legs = itinFlight.getLegs()) != null && (itinLeg = (ItinLeg) CollectionsKt.firstOrNull(legs)) != null && (flight = (Flight) CollectionsKt.firstOrNull(itinLeg.getSegments())) != null) {
            flightNumber = flight.getFlightNumber();
        }
        return flightNumber == null ? "" : flightNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Date getHotelCheckInDate(ItinHotel hotel) {
        ItinTime checkInDateTime;
        DateTime dateTime;
        if (hotel == null || (checkInDateTime = hotel.getCheckInDateTime()) == null || (dateTime = checkInDateTime.getDateTime()) == null) {
            return null;
        }
        return dateTime.toDate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Date getHotelCheckOutDate(ItinHotel hotel) {
        ItinTime checkOutDateTime;
        DateTime dateTime;
        if (hotel == null || (checkOutDateTime = hotel.getCheckOutDateTime()) == null || (dateTime = checkOutDateTime.getDateTime()) == null) {
            return null;
        }
        return dateTime.toDate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ItinHotel getItinHotel(Itin itin) {
        List<ItinHotel> hotels = itin.getHotels();
        if (hotels != null) {
            return (ItinHotel) CollectionsKt.firstOrNull(hotels);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getNumDaysRented(ItinCar car) {
        int days;
        ItinTime dropOffTime;
        ItinTime pickupTime;
        DateTime dateTime = null;
        DateTime dateTime2 = (car == null || (pickupTime = car.getPickupTime()) == null) ? null : pickupTime.getDateTime();
        if (car != null && (dropOffTime = car.getDropOffTime()) != null) {
            dateTime = dropOffTime.getDateTime();
        }
        if (dateTime2 == null || dateTime == null || (days = Days.daysBetween(dateTime2, dateTime).getDays()) == 0) {
            return 1;
        }
        return days;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double getRevenue(Itin itin) {
        Double total;
        TotalTripPrice totalTripPrice = itin.getTotalTripPrice();
        return (totalTripPrice == null || (total = totalTripPrice.getTotal()) == null) ? MapConstants.DEFAULT_COORDINATE : total.doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getStayDuration(ItinHotel hotel) {
        String numberOfNights;
        if (hotel == null || (numberOfNights = hotel.getNumberOfNights()) == null) {
            return 1;
        }
        return Integer.parseInt(numberOfNights);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking
    public void trackBundleConfirmation(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        C84086k.m264625d(this.coroutineScope, null, null, new C115331(itin, null), 3, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking
    public void trackCarConfirmation(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        C84086k.m264625d(this.coroutineScope, null, null, new C115341(itin, this, null), 3, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking
    public void trackFlightConfirmation(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        C84086k.m264625d(this.coroutineScope, null, null, new C115351(itin, this, null), 3, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking
    public void trackHotelConfirmation(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        C84086k.m264625d(this.coroutineScope, null, null, new C115361(itin, null), 3, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking
    public void trackLxConfirmation(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        C84086k.m264625d(this.coroutineScope, null, null, new C115371(itin, this, null), 3, null);
    }
}
