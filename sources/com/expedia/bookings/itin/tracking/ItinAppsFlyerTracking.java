package com.expedia.bookings.itin.tracking;

import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.analytics.appsflyer.AppsFlyerEventTracking;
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
import com.expedia.p125lx.common.MapConstants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.quantummetric.instrument.BuildConfig;
import ds3.EnumC23111d;
import du3.C23268a;
import java.util.Date;
import java.util.HashMap;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41404j;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.Days;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ItinAppsFlyerTracking.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J(\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010 J\u0017\u0010#\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010 J\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/itin/tracking/ItinAppsFlyerTracking;", "Lcom/expedia/bookings/itin/confirmation/tracking/PurchaseTracking;", "Lcom/expedia/analytics/appsflyer/AppsFlyerEventTracking;", "appsFlyerEventTracking", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/egTrueValue/EGTrueValueService;", "egTrueValueService", "Lxv3/o0;", "coroutineScope", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "<init>", "(Lcom/expedia/analytics/appsflyer/AppsFlyerEventTracking;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/egTrueValue/EGTrueValueService;Lxv3/o0;Lcom/expedia/account/user/IUserStateManager;)V", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itin", "", "getFlightNumberFromFirstLegFirstSegment", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)Ljava/lang/String;", "Lcom/expedia/bookings/itin/tripstore/data/ItinCar;", "car", "", "getNumDaysRented", "(Lcom/expedia/bookings/itin/tripstore/data/ItinCar;)I", "", "grossBookingValue", "currency", "Lcom/expedia/bookings/egTrueValue/EGTrueValueResponse$Data;", "fetchTrueValue", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;DLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "trackHotelConfirmation", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)V", "trackFlightConfirmation", "trackLxConfirmation", "trackBundleConfirmation", "trackCarConfirmation", "Lcom/expedia/analytics/appsflyer/AppsFlyerEventTracking;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/egTrueValue/EGTrueValueService;", "Lxv3/o0;", "Lcom/expedia/account/user/IUserStateManager;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinAppsFlyerTracking implements PurchaseTracking {
    public static final int $stable = 8;

    @NotNull
    private final AppsFlyerEventTracking appsFlyerEventTracking;

    @NotNull
    private final InterfaceC84103o0 coroutineScope;

    @NotNull
    private final EGTrueValueService egTrueValueService;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final IUserStateManager userStateManager;

    /* compiled from: ItinAppsFlyerTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking", m123675f = "ItinAppsFlyerTracking.kt", m123676l = {247}, m123677m = "fetchTrueValue")
    /* renamed from: com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking$fetchTrueValue$1 */
    public static final class C115261 extends ContinuationImpl {
        double D$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C115261(Continuation<? super C115261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ItinAppsFlyerTracking.this.fetchTrueValue(null, MapConstants.DEFAULT_COORDINATE, null, this);
        }
    }

    /* compiled from: ItinAppsFlyerTracking.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking$trackBundleConfirmation$1", m123675f = "ItinAppsFlyerTracking.kt", m123676l = {166}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking$trackBundleConfirmation$1 */
    public static final class C115271 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Itin $itin;
        double D$0;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ ItinAppsFlyerTracking this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C115271(Itin itin, ItinAppsFlyerTracking itinAppsFlyerTracking, Continuation<? super C115271> continuation) {
            super(2, continuation);
            this.$itin = itin;
            this.this$0 = itinAppsFlyerTracking;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C115271(this.$itin, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            HashMap<String, Object> map;
            double d14;
            Object objFetchTrueValue;
            ItinHotel itinHotel;
            String str;
            int i14;
            String str2;
            Double total;
            String numberOfNights;
            HotelPropertyInfo hotelPropertyInfo;
            Address address;
            ItinTime checkOutDateTime;
            DateTime dateTime;
            ItinTime checkInDateTime;
            DateTime dateTime2;
            HotelPropertyInfo hotelPropertyInfo2;
            String name;
            String hotelId;
            Object objM68194g = C23268a.m68194g();
            int i15 = this.label;
            Date date = null;
            if (i15 == 0) {
                ResultKt.m122984b(obj);
                map = new HashMap<>();
                List<ItinHotel> hotels = this.$itin.getHotels();
                ItinHotel itinHotel2 = hotels != null ? (ItinHotel) CollectionsKt.firstOrNull(hotels) : null;
                String city = (itinHotel2 == null || (hotelPropertyInfo = itinHotel2.getHotelPropertyInfo()) == null || (address = hotelPropertyInfo.getAddress()) == null) ? null : address.getCity();
                String str3 = city == null ? "" : city;
                int i16 = (itinHotel2 == null || (numberOfNights = itinHotel2.getNumberOfNights()) == null) ? 1 : Integer.parseInt(numberOfNights);
                TotalTripPrice totalTripPrice = this.$itin.getTotalTripPrice();
                double dDoubleValue = (totalTripPrice == null || (total = totalTripPrice.getTotal()) == null) ? MapConstants.DEFAULT_COORDINATE : total.doubleValue();
                d14 = dDoubleValue / i16;
                String flightNumberFromFirstLegFirstSegment = this.this$0.getFlightNumberFromFirstLegFirstSegment(this.$itin);
                TotalTripPrice totalTripPrice2 = this.$itin.getTotalTripPrice();
                String currency = totalTripPrice2 != null ? totalTripPrice2.getCurrency() : null;
                String str4 = currency != null ? currency : "";
                ItinAppsFlyerTracking itinAppsFlyerTracking = this.this$0;
                Itin itin = this.$itin;
                this.L$0 = map;
                this.L$1 = itinHotel2;
                this.L$2 = str3;
                this.L$3 = flightNumberFromFirstLegFirstSegment;
                this.I$0 = i16;
                this.D$0 = d14;
                this.label = 1;
                objFetchTrueValue = itinAppsFlyerTracking.fetchTrueValue(itin, dDoubleValue, str4, this);
                if (objFetchTrueValue == objM68194g) {
                    return objM68194g;
                }
                itinHotel = itinHotel2;
                str = str3;
                i14 = i16;
                str2 = flightNumberFromFirstLegFirstSegment;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                double d15 = this.D$0;
                i14 = this.I$0;
                str2 = (String) this.L$3;
                str = (String) this.L$2;
                itinHotel = (ItinHotel) this.L$1;
                map = (HashMap) this.L$0;
                ResultKt.m122984b(obj);
                d14 = d15;
                objFetchTrueValue = obj;
            }
            EGTrueValueResponse.Data data = (EGTrueValueResponse.Data) objFetchTrueValue;
            ItinAppsFlyerTracking itinAppsFlyerTracking2 = this.this$0;
            Itin itin2 = this.$itin;
            map.put("quantity", Boxing.m123670b(i14));
            map.put("sub1", str);
            map.put("sub2", str2);
            map.put(AppsFlyerConstants.UNIT_PRICE, Boxing.m123670b(d14));
            map.put("revenue", String.valueOf(data.getEgTrueValueAmountLocal()));
            int tpid = itinAppsFlyerTracking2.pointOfSaleSource.getPointOfSale().getTpid();
            map.put(AppsFlyerConstants.ADVERTISER_REF_ID, itin2.getTripNumber() + ":" + tpid + "}");
            if (itinHotel != null && (hotelId = itinHotel.getHotelId()) != null) {
                map.put("contentId", hotelId);
            }
            if (itinHotel != null && (hotelPropertyInfo2 = itinHotel.getHotelPropertyInfo()) != null && (name = hotelPropertyInfo2.getName()) != null) {
                map.put("contentType", name);
            }
            map.put("date1", String.valueOf((itinHotel == null || (checkInDateTime = itinHotel.getCheckInDateTime()) == null || (dateTime2 = checkInDateTime.getDateTime()) == null) ? null : dateTime2.toDate()));
            if (itinHotel != null && (checkOutDateTime = itinHotel.getCheckOutDateTime()) != null && (dateTime = checkOutDateTime.getDateTime()) != null) {
                date = dateTime.toDate();
            }
            map.put("date2", String.valueOf(date));
            map.put(AppsFlyerConstants.TRUE_VALUE_AMOUNT, Boxing.m123670b(data.getEgTrueValueAmountLocal()));
            map.put("currency", EnumC23111d.m67670b(data.getCurrency()).name());
            map.put("lob", "package_confirmation");
            this.this$0.appsFlyerEventTracking.trackSuccessfulPurchaseEvent(map);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C115271) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ItinAppsFlyerTracking.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking$trackCarConfirmation$1", m123675f = "ItinAppsFlyerTracking.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking$trackCarConfirmation$1 */
    public static final class C115281 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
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
        Object L$7;
        int label;
        final /* synthetic */ ItinAppsFlyerTracking this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C115281(Itin itin, ItinAppsFlyerTracking itinAppsFlyerTracking, Continuation<? super C115281> continuation) {
            super(2, continuation);
            this.$itin = itin;
            this.this$0 = itinAppsFlyerTracking;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C115281(this.$itin, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            HashMap<String, Object> map;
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
            Double total;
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
                map = new HashMap<>();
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
                TotalTripPrice totalTripPrice = this.$itin.getTotalTripPrice();
                double dDoubleValue = (totalTripPrice == null || (total = totalTripPrice.getTotal()) == null) ? MapConstants.DEFAULT_COORDINATE : total.doubleValue();
                TotalTripPrice totalTripPrice2 = this.$itin.getTotalTripPrice();
                String currency = totalTripPrice2 != null ? totalTripPrice2.getCurrency() : null;
                String str8 = currency != null ? currency : "";
                int tpid = this.this$0.pointOfSaleSource.getPointOfSale().getTpid();
                String str9 = this.$itin.getTripNumber() + ":" + tpid + "}";
                int numDaysRented = this.this$0.getNumDaysRented(itinCar);
                ItinAppsFlyerTracking itinAppsFlyerTracking = this.this$0;
                Itin itin = this.$itin;
                this.L$0 = map;
                this.L$1 = str;
                this.L$2 = date;
                this.L$3 = date2;
                this.L$4 = str2;
                this.L$5 = str6;
                this.L$6 = str7;
                this.L$7 = str9;
                this.D$0 = dDoubleValue;
                this.I$0 = numDaysRented;
                this.label = 1;
                double d15 = dDoubleValue;
                i14 = numDaysRented;
                objFetchTrueValue = itinAppsFlyerTracking.fetchTrueValue(itin, d15, str8, this);
                if (objFetchTrueValue == objM68194g) {
                    return objM68194g;
                }
                d14 = d15;
                str3 = str6;
                str4 = str7;
                str5 = str9;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i16 = this.I$0;
                d14 = this.D$0;
                str5 = (String) this.L$7;
                str4 = (String) this.L$6;
                str3 = (String) this.L$5;
                str2 = (String) this.L$4;
                date2 = (Date) this.L$3;
                date = (Date) this.L$2;
                str = (String) this.L$1;
                map = (HashMap) this.L$0;
                ResultKt.m122984b(obj);
                i14 = i16;
                objFetchTrueValue = obj;
            }
            EGTrueValueResponse.Data data = (EGTrueValueResponse.Data) objFetchTrueValue;
            map.put("quantity", Boxing.m123670b(1.0d));
            map.put("revenue", String.valueOf(data.getEgTrueValueAmountLocal()));
            map.put(AppsFlyerConstants.PRICE, Boxing.m123670b(d14 / i14));
            map.put("sub1", str);
            map.put("sub2", str2);
            map.put("sub3", str3);
            map.put("sub4", str4);
            map.put(AppsFlyerConstants.TRUE_VALUE_AMOUNT, Boxing.m123670b(data.getEgTrueValueAmountLocal()));
            map.put("currency", EnumC23111d.m67670b(data.getCurrency()).name());
            map.put(AppsFlyerConstants.ADVERTISER_REF_ID, str5);
            map.put("date1", String.valueOf(date));
            map.put("date2", String.valueOf(date2));
            map.put("lob", "car_confirmation");
            this.this$0.appsFlyerEventTracking.trackSuccessfulPurchaseEvent(map);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C115281) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ItinAppsFlyerTracking.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking$trackFlightConfirmation$1", m123675f = "ItinAppsFlyerTracking.kt", m123676l = {88}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking$trackFlightConfirmation$1 */
    public static final class C115291 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Itin $itin;
        double D$0;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ ItinAppsFlyerTracking this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C115291(Itin itin, ItinAppsFlyerTracking itinAppsFlyerTracking, Continuation<? super C115291> continuation) {
            super(2, continuation);
            this.$itin = itin;
            this.this$0 = itinAppsFlyerTracking;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C115291(this.$itin, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            double d14;
            Object objFetchTrueValue;
            HashMap<String, Object> map;
            List<ItinFlight> list;
            ItinFlight itinFlight;
            int i14;
            List<Passengers> passengers;
            Double total;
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
                HashMap<String, Object> map2 = new HashMap<>();
                List<ItinFlight> flights = this.$itin.getFlights();
                ItinFlight itinFlight2 = flights != null ? (ItinFlight) CollectionsKt.firstOrNull(flights) : null;
                TotalTripPrice totalTripPrice = this.$itin.getTotalTripPrice();
                double dDoubleValue = (totalTripPrice == null || (total = totalTripPrice.getTotal()) == null) ? MapConstants.DEFAULT_COORDINATE : total.doubleValue();
                String currency = totalTripPrice != null ? totalTripPrice.getCurrency() : null;
                String str = currency == null ? "" : currency;
                int size = (itinFlight2 == null || (passengers = itinFlight2.getPassengers()) == null) ? 1 : passengers.size();
                d14 = dDoubleValue / size;
                ItinAppsFlyerTracking itinAppsFlyerTracking = this.this$0;
                Itin itin = this.$itin;
                this.L$0 = map2;
                this.L$1 = flights;
                this.L$2 = itinFlight2;
                this.I$0 = size;
                this.D$0 = d14;
                this.label = 1;
                objFetchTrueValue = itinAppsFlyerTracking.fetchTrueValue(itin, dDoubleValue, str, this);
                if (objFetchTrueValue == objM68194g) {
                    return objM68194g;
                }
                map = map2;
                list = flights;
                itinFlight = itinFlight2;
                i14 = size;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                double d15 = this.D$0;
                i14 = this.I$0;
                itinFlight = (ItinFlight) this.L$2;
                list = (List) this.L$1;
                map = (HashMap) this.L$0;
                ResultKt.m122984b(obj);
                d14 = d15;
                objFetchTrueValue = obj;
            }
            EGTrueValueResponse.Data data = (EGTrueValueResponse.Data) objFetchTrueValue;
            ItinLeg itinLeg2 = (itinFlight == null || (legs3 = itinFlight.getLegs()) == null) ? null : (ItinLeg) CollectionsKt.firstOrNull(legs3);
            String airportID = (itinLeg2 == null || (departingAirport = itinLeg2.getDepartingAirport()) == null) ? null : departingAirport.getAirportID();
            if (airportID == null) {
                airportID = "";
            }
            Flight flight2 = (itinFlight == null || (legs2 = itinFlight.getLegs()) == null || (itinLeg = (ItinLeg) CollectionsKt.firstOrNull(legs2)) == null || (segments2 = itinLeg.getSegments()) == null) ? null : (Flight) CollectionsKt.firstOrNull(segments2);
            String airlineCode = flight2 != null ? flight2.getAirlineCode() : null;
            if (airlineCode == null) {
                airlineCode = "";
            }
            Date date = new DateTime((flight2 == null || (departureTime = flight2.getDepartureTime()) == null) ? null : departureTime.getRaw()).toDate();
            ItinFlight itinFlight3 = list != null ? (ItinFlight) CollectionsKt.m123306I0(list) : null;
            ItinLeg itinLeg3 = (itinFlight3 == null || (legs = itinFlight3.getLegs()) == null) ? null : (ItinLeg) CollectionsKt.m123306I0(legs);
            String airportID2 = (itinLeg3 == null || (arrivalAirport = itinLeg3.getArrivalAirport()) == null) ? null : arrivalAirport.getAirportID();
            String str2 = airportID2 != null ? airportID2 : "";
            Date date2 = new DateTime((itinLeg3 == null || (segments = itinLeg3.getSegments()) == null || (flight = (Flight) CollectionsKt.m123306I0(segments)) == null || (arrivalTime = flight.getArrivalTime()) == null) ? null : arrivalTime.getRaw()).toDate();
            String tripNumber = this.$itin.getTripNumber();
            if (tripNumber == null) {
                String orderNumber = itinFlight != null ? itinFlight.getOrderNumber() : null;
                tripNumber = orderNumber == null ? "-1" : orderNumber;
            }
            ItinAppsFlyerTracking itinAppsFlyerTracking2 = this.this$0;
            map.put(AppsFlyerConstants.TOTAL_GUESTS, Boxing.m123670b(i14));
            map.put("revenue", String.valueOf(data.getEgTrueValueAmountLocal()));
            map.put(AppsFlyerConstants.AVERAGE_PRICE, Boxing.m123670b(d14));
            map.put("sub2", airportID);
            map.put("sub3", str2);
            map.put("sub4", airlineCode);
            map.put("sub1", Boxing.m123669a(itinAppsFlyerTracking2.userStateManager.isUserAuthenticated()));
            map.put("date2", date2.toString());
            map.put(AppsFlyerConstants.TRUE_VALUE_AMOUNT, Boxing.m123670b(data.getEgTrueValueAmountLocal()));
            map.put("currency", EnumC23111d.m67670b(data.getCurrency()).name());
            map.put("quantity", String.valueOf(i14));
            map.put(AppsFlyerConstants.ADVERTISER_REF_ID, tripNumber + ":" + itinAppsFlyerTracking2.pointOfSaleSource.getPointOfSale().getTpid() + "}");
            map.put("date1", date.toString());
            map.put("lob", "flight_confirmation");
            this.this$0.appsFlyerEventTracking.trackSuccessfulPurchaseEvent(map);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C115291) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ItinAppsFlyerTracking.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking$trackHotelConfirmation$1", m123675f = "ItinAppsFlyerTracking.kt", m123676l = {58}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking$trackHotelConfirmation$1 */
    public static final class C115301 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Itin $itin;
        double D$0;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ ItinAppsFlyerTracking this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C115301(Itin itin, ItinAppsFlyerTracking itinAppsFlyerTracking, Continuation<? super C115301> continuation) {
            super(2, continuation);
            this.$itin = itin;
            this.this$0 = itinAppsFlyerTracking;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C115301(this.$itin, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            HashMap<String, Object> map;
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
            String numberOfNights;
            ItinTime checkOutDateTime;
            DateTime dateTime;
            ItinTime checkInDateTime;
            DateTime dateTime2;
            HotelPropertyInfo hotelPropertyInfo;
            String name;
            String hotelId;
            HotelPropertyInfo hotelPropertyInfo2;
            Address address;
            Object objM68194g = C23268a.m68194g();
            int i15 = this.label;
            String city = null;
            if (i15 == 0) {
                ResultKt.m122984b(obj);
                map = new HashMap<>();
                List<ItinHotel> hotels = this.$itin.getHotels();
                ItinHotel itinHotel2 = hotels != null ? (ItinHotel) CollectionsKt.firstOrNull(hotels) : null;
                Date date3 = (itinHotel2 == null || (checkInDateTime = itinHotel2.getCheckInDateTime()) == null || (dateTime2 = checkInDateTime.getDateTime()) == null) ? null : dateTime2.toDate();
                Date date4 = (itinHotel2 == null || (checkOutDateTime = itinHotel2.getCheckOutDateTime()) == null || (dateTime = checkOutDateTime.getDateTime()) == null) ? null : dateTime.toDate();
                int i16 = (itinHotel2 == null || (numberOfNights = itinHotel2.getNumberOfNights()) == null) ? 1 : Integer.parseInt(numberOfNights);
                double dDoubleValue = (itinHotel2 == null || (totalPriceDetails2 = itinHotel2.getTotalPriceDetails()) == null || (total = totalPriceDetails2.getTotal()) == null || (dM130396m = C41404j.m130396m(total)) == null) ? MapConstants.DEFAULT_COORDINATE : dM130396m.doubleValue();
                d14 = dDoubleValue / i16;
                String strValueOf = String.valueOf((itinHotel2 == null || (totalPriceDetails = itinHotel2.getTotalPriceDetails()) == null) ? null : totalPriceDetails.getPrimaryCurrencyCode());
                ItinAppsFlyerTracking itinAppsFlyerTracking = this.this$0;
                Itin itin = this.$itin;
                this.L$0 = map;
                this.L$1 = itinHotel2;
                this.L$2 = date3;
                this.L$3 = date4;
                this.I$0 = i16;
                this.D$0 = d14;
                this.label = 1;
                objFetchTrueValue = itinAppsFlyerTracking.fetchTrueValue(itin, dDoubleValue, strValueOf, this);
                if (objFetchTrueValue == objM68194g) {
                    return objM68194g;
                }
                itinHotel = itinHotel2;
                date = date3;
                date2 = date4;
                i14 = i16;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                double d15 = this.D$0;
                i14 = this.I$0;
                date2 = (Date) this.L$3;
                date = (Date) this.L$2;
                itinHotel = (ItinHotel) this.L$1;
                map = (HashMap) this.L$0;
                ResultKt.m122984b(obj);
                d14 = d15;
                objFetchTrueValue = obj;
            }
            EGTrueValueResponse.Data data = (EGTrueValueResponse.Data) objFetchTrueValue;
            ItinAppsFlyerTracking itinAppsFlyerTracking2 = this.this$0;
            Itin itin2 = this.$itin;
            if (itinHotel != null && (hotelPropertyInfo2 = itinHotel.getHotelPropertyInfo()) != null && (address = hotelPropertyInfo2.getAddress()) != null) {
                city = address.getCity();
            }
            if (city == null) {
                city = "";
            }
            map.put("sub1", city);
            map.put(AppsFlyerConstants.UNIT_PRICE, Boxing.m123670b(d14));
            map.put("revenue", String.valueOf(data.getEgTrueValueAmountLocal()));
            int tpid = itinAppsFlyerTracking2.pointOfSaleSource.getPointOfSale().getTpid();
            map.put(AppsFlyerConstants.ADVERTISER_REF_ID, itin2.getTripNumber() + ":" + tpid + "}");
            map.put("quantity", String.valueOf(i14));
            if (itinHotel != null && (hotelId = itinHotel.getHotelId()) != null) {
                map.put("contentId", hotelId);
            }
            if (itinHotel != null && (hotelPropertyInfo = itinHotel.getHotelPropertyInfo()) != null && (name = hotelPropertyInfo.getName()) != null) {
                map.put("contentType", name);
            }
            map.put("date1", String.valueOf(date));
            map.put("date2", String.valueOf(date2));
            map.put("currency", EnumC23111d.m67670b(data.getCurrency()).name());
            map.put("lob", "hotel_confirmation");
            this.this$0.appsFlyerEventTracking.trackSuccessfulPurchaseEvent(map);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C115301) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ItinAppsFlyerTracking.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking$trackLxConfirmation$1", m123675f = "ItinAppsFlyerTracking.kt", m123676l = {BuildConfig.VERSION_CODE}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking$trackLxConfirmation$1 */
    public static final class C115311 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Itin $itin;
        double D$0;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        final /* synthetic */ ItinAppsFlyerTracking this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C115311(Itin itin, ItinAppsFlyerTracking itinAppsFlyerTracking, Continuation<? super C115311> continuation) {
            super(2, continuation);
            this.$itin = itin;
            this.this$0 = itinAppsFlyerTracking;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C115311(this.$itin, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            HashMap<String, Object> map;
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
                map = new HashMap<>();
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
                if (currency == null) {
                    currency = "";
                }
                Date date2 = (itinLx == null || (startTime = itinLx.getStartTime()) == null || (dateTime = startTime.getDateTime()) == null) ? null : dateTime.toDate();
                String activityTitle = itinLx != null ? itinLx.getActivityTitle() : null;
                if (activityTitle == null) {
                    activityTitle = "";
                }
                int size = (itinLx == null || (travelerCount = itinLx.getTravelerCount()) == null || (intOrNull = StringsKt.toIntOrNull(travelerCount)) == null) ? (itinLx == null || (travelers = itinLx.getTravelers()) == null) ? 0 : travelers.size() : intOrNull.intValue();
                if (size > 0) {
                    d14 = dDoubleValue / size;
                }
                ItinAppsFlyerTracking itinAppsFlyerTracking = this.this$0;
                Itin itin = this.$itin;
                this.L$0 = map;
                this.L$1 = str;
                this.L$2 = str2;
                this.L$3 = str5;
                this.L$4 = date2;
                this.L$5 = activityTitle;
                this.I$0 = size;
                this.D$0 = d14;
                int i16 = size;
                this.label = 1;
                double d15 = dDoubleValue;
                String str6 = activityTitle;
                objFetchTrueValue = itinAppsFlyerTracking.fetchTrueValue(itin, d15, currency, this);
                if (objFetchTrueValue == objM68194g) {
                    return objM68194g;
                }
                str3 = str5;
                str4 = str6;
                i14 = i16;
                date = date2;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                double d16 = this.D$0;
                i14 = this.I$0;
                str4 = (String) this.L$5;
                date = (Date) this.L$4;
                str3 = (String) this.L$3;
                str2 = (String) this.L$2;
                str = (String) this.L$1;
                map = (HashMap) this.L$0;
                ResultKt.m122984b(obj);
                d14 = d16;
                objFetchTrueValue = obj;
            }
            EGTrueValueResponse.Data data = (EGTrueValueResponse.Data) objFetchTrueValue;
            ItinAppsFlyerTracking itinAppsFlyerTracking2 = this.this$0;
            map.put(AppsFlyerConstants.TRAVELER_COUNT, Boxing.m123670b(i14));
            map.put("revenue", String.valueOf(data.getEgTrueValueAmountLocal()));
            map.put(AppsFlyerConstants.AVERAGE_TICKET_PRICE, Boxing.m123670b(d14));
            map.put("sub2", str3);
            map.put("sub3", str4);
            map.put(AppsFlyerConstants.TRUE_VALUE_AMOUNT, Boxing.m123670b(data.getEgTrueValueAmountLocal()));
            map.put("currency", EnumC23111d.m67670b(data.getCurrency()).name());
            map.put("quantity", String.valueOf(i14));
            map.put("contentId", str2);
            map.put(AppsFlyerConstants.ADVERTISER_REF_ID, str + ":" + itinAppsFlyerTracking2.pointOfSaleSource.getPointOfSale().getTpid() + "}");
            map.put("date1", String.valueOf(date));
            map.put("lob", "lx_confirmation");
            this.this$0.appsFlyerEventTracking.trackSuccessfulPurchaseEvent(map);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C115311) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ItinAppsFlyerTracking(@NotNull AppsFlyerEventTracking appsFlyerEventTracking, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull EGTrueValueService egTrueValueService, @NotNull InterfaceC84103o0 coroutineScope, @NotNull IUserStateManager userStateManager) {
        Intrinsics.checkNotNullParameter(appsFlyerEventTracking, "appsFlyerEventTracking");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(egTrueValueService, "egTrueValueService");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        this.appsFlyerEventTracking = appsFlyerEventTracking;
        this.pointOfSaleSource = pointOfSaleSource;
        this.egTrueValueService = egTrueValueService;
        this.coroutineScope = coroutineScope;
        this.userStateManager = userStateManager;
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
            boolean r0 = r14 instanceof com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking.C115261
            if (r0 == 0) goto L14
            r0 = r14
            com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking$fetchTrueValue$1 r0 = (com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking.C115261) r0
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
            com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking$fetchTrueValue$1 r0 = new com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking$fetchTrueValue$1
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
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking.fetchTrueValue(com.expedia.bookings.itin.tripstore.data.Itin, double, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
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

    @Override // com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking
    public void trackBundleConfirmation(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        C84086k.m264625d(this.coroutineScope, null, null, new C115271(itin, this, null), 3, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking
    public void trackCarConfirmation(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        C84086k.m264625d(this.coroutineScope, null, null, new C115281(itin, this, null), 3, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking
    public void trackFlightConfirmation(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        C84086k.m264625d(this.coroutineScope, null, null, new C115291(itin, this, null), 3, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking
    public void trackHotelConfirmation(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        C84086k.m264625d(this.coroutineScope, null, null, new C115301(itin, this, null), 3, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking
    public void trackLxConfirmation(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        C84086k.m264625d(this.coroutineScope, null, null, new C115311(itin, this, null), 3, null);
    }
}
