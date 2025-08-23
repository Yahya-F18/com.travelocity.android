package com.expedia.performance.rum.utils;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.telephony.TelephonyManager;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.socialshare.data.GrowthConstants;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.storefront.action.StorefrontActionHandlerImpl;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.performance.rum.utils.GeoLocator;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import du3.C23268a;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: GeoLocator.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR(\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d8F@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010 R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R#\u0010,\u001a\n '*\u0004\u0018\u00010\u00070\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Lcom/expedia/performance/rum/utils/GeoLocator;", "", "Landroid/content/Context;", "context", "Lxv3/k0;", "coroutineDispatcher", "Lmr3/a;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "locationProvider", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "permissionsCheckSource", "<init>", "(Landroid/content/Context;Lxv3/k0;Lmr3/a;Lcom/expedia/bookings/androidcommon/location/LocationProvider;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;)V", "", "refreshLocationIfNeeded", "()V", "getFromNetwork", "updateLocationFromTelephonyManager", "getFromGeoLocation", "Landroid/content/Context;", "Lxv3/k0;", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "", "", "continentMap", "Ljava/util/Map;", "Lcom/expedia/performance/rum/utils/GeoLocationResult;", "value", "lastLocation", "Lcom/expedia/performance/rum/utils/GeoLocationResult;", "getLastLocation", "()Lcom/expedia/performance/rum/utils/GeoLocationResult;", "_lastLocation", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "kotlin.jvm.PlatformType", "tnlEvaluator$delegate", "Lkotlin/Lazy;", "getTnlEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class GeoLocator {
    private volatile GeoLocationResult _lastLocation;

    @NotNull
    private final Context context;

    @NotNull
    private final Map<String, String> continentMap;

    @NotNull
    private final AbstractC84087k0 coroutineDispatcher;

    @NotNull
    private AtomicBoolean isInitialized;
    private GeoLocationResult lastLocation;

    @NotNull
    private final LocationProvider locationProvider;

    @NotNull
    private final PermissionsCheckSource permissionsCheckSource;

    /* renamed from: tnlEvaluator$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tnlEvaluator;

    /* compiled from: GeoLocator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.performance.rum.utils.GeoLocator$getFromGeoLocation$1", m123675f = "GeoLocator.kt", m123676l = {330}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.performance.rum.utils.GeoLocator$getFromGeoLocation$1 */
    public static final class C171771 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: GeoLocator.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.performance.rum.utils.GeoLocator$getFromGeoLocation$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ GeoLocator this$0;

            public AnonymousClass1(GeoLocator geoLocator) {
                this.this$0 = geoLocator;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$1$lambda$0(GeoLocator geoLocator, List addresses) {
                Intrinsics.checkNotNullParameter(addresses, "addresses");
                Address address = (Address) CollectionsKt.firstOrNull(addresses);
                String countryCode = address != null ? address.getCountryCode() : null;
                String str = (String) geoLocator.continentMap.get(countryCode);
                Address address2 = (Address) CollectionsKt.firstOrNull(addresses);
                geoLocator._lastLocation = new GeoLocationResult(countryCode, address2 != null ? address2.getPostalCode() : null, str);
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((Location) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(Location location, Continuation<? super Unit> continuation) throws IOException {
                Address address;
                Address address2;
                if (location != null) {
                    final GeoLocator geoLocator = this.this$0;
                    Geocoder geocoder = new Geocoder(geoLocator.context, Locale.getDefault());
                    if (geoLocator.permissionsCheckSource.versionReturn()) {
                        geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1, new Geocoder.GeocodeListener() { // from class: com.expedia.performance.rum.utils.c
                            @Override // android.location.Geocoder.GeocodeListener
                            public final void onGeocode(List list) {
                                GeoLocator.C171771.AnonymousClass1.emit$lambda$1$lambda$0(geoLocator, list);
                            }
                        });
                    } else {
                        List<Address> fromLocation = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                        String postalCode = null;
                        String countryCode = (fromLocation == null || (address2 = (Address) CollectionsKt.firstOrNull(fromLocation)) == null) ? null : address2.getCountryCode();
                        String str = (String) geoLocator.continentMap.get(countryCode);
                        if (fromLocation != null && (address = (Address) CollectionsKt.firstOrNull(fromLocation)) != null) {
                            postalCode = address.getPostalCode();
                        }
                        geoLocator._lastLocation = new GeoLocationResult(countryCode, postalCode, str);
                    }
                    geoLocator.getFromNetwork();
                }
                return Unit.f159932a;
            }
        }

        public C171771(Continuation<? super C171771> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeoLocator.this.new C171771(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5625s0<Location> lastLocation = GeoLocator.this.locationProvider.getLastLocation();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(GeoLocator.this);
                    this.label = 1;
                    if (lastLocation.collect(anonymousClass1, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                throw new KotlinNothingValueException();
            } catch (Exception unused) {
                GeoLocator.this.getFromNetwork();
                return Unit.f159932a;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C171771) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public GeoLocator(@NotNull Context context, @NotNull AbstractC84087k0 coroutineDispatcher, @NotNull final InterfaceC53109a<TnLEvaluator> tnLEvaluator, @NotNull LocationProvider locationProvider, @NotNull PermissionsCheckSource permissionsCheckSource) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "permissionsCheckSource");
        this.context = context;
        this.coroutineDispatcher = coroutineDispatcher;
        this.locationProvider = locationProvider;
        this.permissionsCheckSource = permissionsCheckSource;
        this.continentMap = C41077t.m123594n(TuplesKt.m122991a("AO", "Africa"), TuplesKt.m122991a("BF", "Africa"), TuplesKt.m122991a("BI", "Africa"), TuplesKt.m122991a("BJ", "Africa"), TuplesKt.m122991a("BW", "Africa"), TuplesKt.m122991a("CD", "Africa"), TuplesKt.m122991a("CF", "Africa"), TuplesKt.m122991a("CG", "Africa"), TuplesKt.m122991a("CI", "Africa"), TuplesKt.m122991a("CM", "Africa"), TuplesKt.m122991a("CV", "Africa"), TuplesKt.m122991a("DJ", "Africa"), TuplesKt.m122991a("DZ", "Africa"), TuplesKt.m122991a("EG", "Africa"), TuplesKt.m122991a("EH", "Africa"), TuplesKt.m122991a("ER", "Africa"), TuplesKt.m122991a("ET", "Africa"), TuplesKt.m122991a("GA", "Africa"), TuplesKt.m122991a("GH", "Africa"), TuplesKt.m122991a("GM", "Africa"), TuplesKt.m122991a("GN", "Africa"), TuplesKt.m122991a("GQ", "Africa"), TuplesKt.m122991a("GW", "Africa"), TuplesKt.m122991a("KE", "Africa"), TuplesKt.m122991a("KM", "Africa"), TuplesKt.m122991a("LR", "Africa"), TuplesKt.m122991a(StorefrontActionHandlerImpl.RAF_HOME_PAGE_LOCATION, "Africa"), TuplesKt.m122991a("LY", "Africa"), TuplesKt.m122991a("MA", "Africa"), TuplesKt.m122991a("MG", "Africa"), TuplesKt.m122991a("ML", "Africa"), TuplesKt.m122991a("MR", "Africa"), TuplesKt.m122991a("MU", "Africa"), TuplesKt.m122991a("MW", "Africa"), TuplesKt.m122991a("MZ", "Africa"), TuplesKt.m122991a("NA", "Africa"), TuplesKt.m122991a("NE", "Africa"), TuplesKt.m122991a("NG", "Africa"), TuplesKt.m122991a("RE", "Africa"), TuplesKt.m122991a("RW", "Africa"), TuplesKt.m122991a("SC", "Africa"), TuplesKt.m122991a("SD", "Africa"), TuplesKt.m122991a("SH", "Africa"), TuplesKt.m122991a("SL", "Africa"), TuplesKt.m122991a("SN", "Africa"), TuplesKt.m122991a("SO", "Africa"), TuplesKt.m122991a("SS", "Africa"), TuplesKt.m122991a("ST", "Africa"), TuplesKt.m122991a("SZ", "Africa"), TuplesKt.m122991a(GrowthConstants.TID_TRIP_SHARE_PREFIX, "Africa"), TuplesKt.m122991a("TG", "Africa"), TuplesKt.m122991a("TN", "Africa"), TuplesKt.m122991a("TZ", "Africa"), TuplesKt.m122991a("UG", "Africa"), TuplesKt.m122991a("YT", "Africa"), TuplesKt.m122991a("ZA", "Africa"), TuplesKt.m122991a("ZM", "Africa"), TuplesKt.m122991a("ZW", "Africa"), TuplesKt.m122991a("AQ", "Antarctica"), TuplesKt.m122991a("AE", "Asia"), TuplesKt.m122991a("AF", "Asia"), TuplesKt.m122991a("AM", "Asia"), TuplesKt.m122991a("AZ", "Asia"), TuplesKt.m122991a("BD", "Asia"), TuplesKt.m122991a("BH", "Asia"), TuplesKt.m122991a("BN", "Asia"), TuplesKt.m122991a("BT", "Asia"), TuplesKt.m122991a("CC", "Asia"), TuplesKt.m122991a("CN", "Asia"), TuplesKt.m122991a("CX", "Asia"), TuplesKt.m122991a("CY", "Asia"), TuplesKt.m122991a("GE", "Asia"), TuplesKt.m122991a("HK", "Asia"), TuplesKt.m122991a("ID", "Asia"), TuplesKt.m122991a("IL", "Asia"), TuplesKt.m122991a("IN", "Asia"), TuplesKt.m122991a("IO", "Asia"), TuplesKt.m122991a("IQ", "Asia"), TuplesKt.m122991a("IR", "Asia"), TuplesKt.m122991a("JO", "Asia"), TuplesKt.m122991a("JP", "Asia"), TuplesKt.m122991a("KG", "Asia"), TuplesKt.m122991a("KH", "Asia"), TuplesKt.m122991a("KP", "Asia"), TuplesKt.m122991a("KR", "Asia"), TuplesKt.m122991a("KW", "Asia"), TuplesKt.m122991a("KZ", "Asia"), TuplesKt.m122991a("LA", "Asia"), TuplesKt.m122991a("LB", "Asia"), TuplesKt.m122991a("LK", "Asia"), TuplesKt.m122991a("MM", "Asia"), TuplesKt.m122991a("MN", "Asia"), TuplesKt.m122991a("MO", "Asia"), TuplesKt.m122991a("MV", "Asia"), TuplesKt.m122991a("MY", "Asia"), TuplesKt.m122991a("NP", "Asia"), TuplesKt.m122991a("OM", "Asia"), TuplesKt.m122991a("PH", "Asia"), TuplesKt.m122991a("PK", "Asia"), TuplesKt.m122991a("PS", "Asia"), TuplesKt.m122991a("QA", "Asia"), TuplesKt.m122991a("RU", "Asia"), TuplesKt.m122991a("SA", "Asia"), TuplesKt.m122991a("SG", "Asia"), TuplesKt.m122991a("SY", "Asia"), TuplesKt.m122991a("TH", "Asia"), TuplesKt.m122991a("TJ", "Asia"), TuplesKt.m122991a("TL", "Asia"), TuplesKt.m122991a("TM", "Asia"), TuplesKt.m122991a("TR", "Asia"), TuplesKt.m122991a("TW", "Asia"), TuplesKt.m122991a("UZ", "Asia"), TuplesKt.m122991a("VN", "Asia"), TuplesKt.m122991a("YE", "Asia"), TuplesKt.m122991a("AD", "Europe"), TuplesKt.m122991a("AL", "Europe"), TuplesKt.m122991a("AT", "Europe"), TuplesKt.m122991a("AX", "Europe"), TuplesKt.m122991a("BA", "Europe"), TuplesKt.m122991a("BE", "Europe"), TuplesKt.m122991a("BG", "Europe"), TuplesKt.m122991a("BY", "Europe"), TuplesKt.m122991a("CH", "Europe"), TuplesKt.m122991a("CZ", "Europe"), TuplesKt.m122991a("DE", "Europe"), TuplesKt.m122991a("DK", "Europe"), TuplesKt.m122991a("EE", "Europe"), TuplesKt.m122991a("ES", "Europe"), TuplesKt.m122991a("FI", "Europe"), TuplesKt.m122991a("FO", "Europe"), TuplesKt.m122991a("FR", "Europe"), TuplesKt.m122991a("GB", "Europe"), TuplesKt.m122991a("GG", "Europe"), TuplesKt.m122991a("GI", "Europe"), TuplesKt.m122991a("GR", "Europe"), TuplesKt.m122991a("HR", "Europe"), TuplesKt.m122991a("HU", "Europe"), TuplesKt.m122991a("IE", "Europe"), TuplesKt.m122991a("IM", "Europe"), TuplesKt.m122991a("IS", "Europe"), TuplesKt.m122991a("IT", "Europe"), TuplesKt.m122991a("JE", "Europe"), TuplesKt.m122991a("LI", "Europe"), TuplesKt.m122991a("LT", "Europe"), TuplesKt.m122991a("LU", "Europe"), TuplesKt.m122991a("LV", "Europe"), TuplesKt.m122991a("MC", "Europe"), TuplesKt.m122991a("MD", "Europe"), TuplesKt.m122991a("ME", "Europe"), TuplesKt.m122991a("MK", "Europe"), TuplesKt.m122991a("MT", "Europe"), TuplesKt.m122991a("NL", "Europe"), TuplesKt.m122991a("NO", "Europe"), TuplesKt.m122991a("PL", "Europe"), TuplesKt.m122991a("PT", "Europe"), TuplesKt.m122991a("RO", "Europe"), TuplesKt.m122991a("RS", "Europe"), TuplesKt.m122991a("SE", "Europe"), TuplesKt.m122991a("SI", "Europe"), TuplesKt.m122991a("SJ", "Europe"), TuplesKt.m122991a("SK", "Europe"), TuplesKt.m122991a("SM", "Europe"), TuplesKt.m122991a("TR", "Europe"), TuplesKt.m122991a("UA", "Europe"), TuplesKt.m122991a("VA", "Europe"), TuplesKt.m122991a("XK", "Europe"), TuplesKt.m122991a("AG", "North America"), TuplesKt.m122991a("AI", "North America"), TuplesKt.m122991a("AW", "North America"), TuplesKt.m122991a("BB", "North America"), TuplesKt.m122991a("BL", "North America"), TuplesKt.m122991a("BM", "North America"), TuplesKt.m122991a("BQ", "North America"), TuplesKt.m122991a("BS", "North America"), TuplesKt.m122991a("BZ", "North America"), TuplesKt.m122991a("CA", "North America"), TuplesKt.m122991a("CR", "North America"), TuplesKt.m122991a("CU", "North America"), TuplesKt.m122991a("CW", "North America"), TuplesKt.m122991a("DM", "North America"), TuplesKt.m122991a("DO", "North America"), TuplesKt.m122991a("GD", "North America"), TuplesKt.m122991a("GL", "North America"), TuplesKt.m122991a("GP", "North America"), TuplesKt.m122991a("GT", "North America"), TuplesKt.m122991a("HN", "North America"), TuplesKt.m122991a("HT", "North America"), TuplesKt.m122991a("JM", "North America"), TuplesKt.m122991a("KN", "North America"), TuplesKt.m122991a("KY", "North America"), TuplesKt.m122991a("LC", "North America"), TuplesKt.m122991a("MF", "North America"), TuplesKt.m122991a("MQ", "North America"), TuplesKt.m122991a("MS", "North America"), TuplesKt.m122991a("MX", "North America"), TuplesKt.m122991a("NI", "North America"), TuplesKt.m122991a("PA", "North America"), TuplesKt.m122991a("PM", "North America"), TuplesKt.m122991a("PR", "North America"), TuplesKt.m122991a("SV", "North America"), TuplesKt.m122991a("SX", "North America"), TuplesKt.m122991a("TC", "North America"), TuplesKt.m122991a("TT", "North America"), TuplesKt.m122991a("US", "North America"), TuplesKt.m122991a("VC", "North America"), TuplesKt.m122991a("VG", "North America"), TuplesKt.m122991a("VI", "North America"), TuplesKt.m122991a("AS", "Oceania"), TuplesKt.m122991a("AU", "Oceania"), TuplesKt.m122991a("CK", "Oceania"), TuplesKt.m122991a("FJ", "Oceania"), TuplesKt.m122991a("FM", "Oceania"), TuplesKt.m122991a("GU", "Oceania"), TuplesKt.m122991a("KI", "Oceania"), TuplesKt.m122991a("MH", "Oceania"), TuplesKt.m122991a("MP", "Oceania"), TuplesKt.m122991a("NC", "Oceania"), TuplesKt.m122991a("NF", "Oceania"), TuplesKt.m122991a("NR", "Oceania"), TuplesKt.m122991a("NU", "Oceania"), TuplesKt.m122991a("NZ", "Oceania"), TuplesKt.m122991a("PF", "Oceania"), TuplesKt.m122991a("PG", "Oceania"), TuplesKt.m122991a("PN", "Oceania"), TuplesKt.m122991a("PW", "Oceania"), TuplesKt.m122991a("SB", "Oceania"), TuplesKt.m122991a("TK", "Oceania"), TuplesKt.m122991a("TO", "Oceania"), TuplesKt.m122991a("TV", "Oceania"), TuplesKt.m122991a("UM", "Oceania"), TuplesKt.m122991a("VU", "Oceania"), TuplesKt.m122991a("WF", "Oceania"), TuplesKt.m122991a("WS", "Oceania"), TuplesKt.m122991a("AR", "South America"), TuplesKt.m122991a("BO", "South America"), TuplesKt.m122991a("BR", "South America"), TuplesKt.m122991a("CL", "South America"), TuplesKt.m122991a("CO", "South America"), TuplesKt.m122991a("EC", "South America"), TuplesKt.m122991a("FK", "South America"), TuplesKt.m122991a("GF", "South America"), TuplesKt.m122991a("GY", "South America"), TuplesKt.m122991a("PE", "South America"), TuplesKt.m122991a("PY", "South America"), TuplesKt.m122991a("SR", "South America"), TuplesKt.m122991a("UY", "South America"), TuplesKt.m122991a("VE", "South America"));
        this.isInitialized = new AtomicBoolean(false);
        this.tnlEvaluator = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.performance.rum.utils.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GeoLocator.tnlEvaluator_delegate$lambda$0(tnLEvaluator);
            }
        });
    }

    private final void getFromGeoLocation() {
        C84086k.m264625d(C84107p0.m264714a(this.coroutineDispatcher), null, null, new C171771(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getFromNetwork() {
        try {
            if (this.permissionsCheckSource.checkTelephonyRadioAccessPermission() && !GenericExtensionKt.isNotNull(this._lastLocation)) {
                GeoLocationResult geoLocationResult = this._lastLocation;
                String countryCode = geoLocationResult != null ? geoLocationResult.getCountryCode() : null;
                if (countryCode != null && countryCode.length() != 0) {
                    return;
                }
                updateLocationFromTelephonyManager();
            }
        } catch (Exception unused) {
        }
    }

    private final TnLEvaluator getTnlEvaluator() {
        return (TnLEvaluator) this.tnlEvaluator.getValue();
    }

    private final void refreshLocationIfNeeded() {
        if (TnLEvaluator.DefaultImpls.isVariant$default(getTnlEvaluator(), TnLMVTValue.DATADOG_APM_GEOLOCATION, false, 2, null)) {
            if (!this.isInitialized.getAndSet(true)) {
                getFromGeoLocation();
            }
            getFromNetwork();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TnLEvaluator tnlEvaluator_delegate$lambda$0(InterfaceC53109a interfaceC53109a) {
        return (TnLEvaluator) interfaceC53109a.get();
    }

    private final void updateLocationFromTelephonyManager() {
        String upperCase;
        String upperCase2;
        Object systemService = this.context.getSystemService(ULScreensKt.PHONE);
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        if (telephonyManager == null || telephonyManager.isNetworkRoaming() || telephonyManager.getPhoneType() == 2) {
            return;
        }
        String networkCountryIso = telephonyManager.getNetworkCountryIso();
        if (networkCountryIso != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            upperCase = networkCountryIso.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        Map<String, String> map = this.continentMap;
        String networkCountryIso2 = telephonyManager.getNetworkCountryIso();
        if (networkCountryIso2 != null) {
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            upperCase2 = networkCountryIso2.toUpperCase(locale2);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        } else {
            upperCase2 = null;
        }
        this._lastLocation = new GeoLocationResult(upperCase, null, map.get(upperCase2));
    }

    public final GeoLocationResult getLastLocation() {
        refreshLocationIfNeeded();
        return this._lastLocation;
    }
}
