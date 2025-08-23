package com.expedia.legacy.utils;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.IoUtils;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.data.packages.PackageSearchParamsForSaving;
import com.expedia.bookings.deeplink.PackageDeepLink;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.cars.utils.Navigation;
import du3.C23268a;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: PackagesSearchParamsHistoryUtil.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000eJ\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0005H\u0002J\n\u0010\u0011\u001a\u00020\f*\u00020\u0012J&\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b\u0018\u00010\u000eJ\u0018\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J&\u0010\u0017\u001a\u00020\f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\fJ\u0012\u0010\u001c\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/legacy/utils/PackagesSearchParamsHistoryUtil;", "", "<init>", "()V", "PACKAGE_SEARCH_PARAMS_HISTORY_FILE", "", "CAR_SEARCH_PARAMS_HISTORY_FILE", "savePackageParams", "", "context", "Landroid/content/Context;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "saveSuccess", "Lkotlin/Function1;", "(Landroid/content/Context;Lcom/expedia/bookings/data/packages/PackageSearchParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPackagesSearchHistoryParamsFileName", "toPackageSearch", "Lcom/expedia/bookings/deeplink/PackageDeepLink;", "loadPreviousPackageSearchParams", "loadSuccess", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCachedSearchParams", "loadAirportParams", "origin", "Lcom/expedia/bookings/data/SuggestionV4;", "destination", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "airportHierarchyInfo", "setPackageSearchParams", "getPackageSearchParams", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackagesSearchParamsHistoryUtil {
    public static final int $stable = 0;

    @NotNull
    private static final String CAR_SEARCH_PARAMS_HISTORY_FILE = "car-search-params-history.dat";

    @NotNull
    public static final PackagesSearchParamsHistoryUtil INSTANCE = new PackagesSearchParamsHistoryUtil();

    @NotNull
    private static final String PACKAGE_SEARCH_PARAMS_HISTORY_FILE = "package-search-params-history-v2.dat";

    /* compiled from: PackagesSearchParamsHistoryUtil.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "<anonymous>", "(Lxv3/o0;)Lcom/expedia/bookings/data/packages/PackageSearchParams;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil$loadPreviousPackageSearchParams$3", m123675f = "PackagesSearchParamsHistoryUtil.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil$loadPreviousPackageSearchParams$3 */
    public static final class C160033 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super PackageSearchParams>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C160033(Context context, Continuation<? super C160033> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C160033(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            try {
                return PackagesSearchParamsHistoryUtil.INSTANCE.getPackageSearchParams(this.$context);
            } catch (IOException e14) {
                Log.m40558e("Error reading package search params history", e14);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super PackageSearchParams> continuation) {
            return ((C160033) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesSearchParamsHistoryUtil.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil$savePackageParams$3", m123675f = "PackagesSearchParamsHistoryUtil.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil$savePackageParams$3 */
    public static final class C160043 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Object>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ PackageSearchParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C160043(PackageSearchParams packageSearchParams, Context context, Continuation<? super C160043> continuation) {
            super(2, continuation);
            this.$params = packageSearchParams;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C160043(this.$params, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Object> continuation) {
            return invoke2(interfaceC84103o0, (Continuation<Object>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            try {
                PackagesSearchParamsHistoryUtil.INSTANCE.setPackageSearchParams(this.$params, this.$context);
                return Unit.f159932a;
            } catch (IOException e14) {
                return Boxing.m123672d(Log.m40558e("Save Package search params Error: ", e14));
            }
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<Object> continuation) {
            return ((C160043) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    private PackagesSearchParamsHistoryUtil() {
    }

    private final SuggestionV4 airportHierarchyInfo(SuggestionV4 origin) {
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4.Airport airport;
        SuggestionV4.HierarchyInfo hierarchyInfo2;
        SuggestionV4.Airport airport2;
        SuggestionV4.HierarchyInfo hierarchyInfo3;
        SuggestionV4.Airport airport3;
        SuggestionV4.Airport airport4 = new SuggestionV4.Airport();
        String str = null;
        airport4.airportCode = (origin == null || (hierarchyInfo3 = origin.hierarchyInfo) == null || (airport3 = hierarchyInfo3.airport) == null) ? null : airport3.airportCode;
        airport4.multicity = (origin == null || (hierarchyInfo2 = origin.hierarchyInfo) == null || (airport2 = hierarchyInfo2.airport) == null) ? null : airport2.multicity;
        if (origin != null && (hierarchyInfo = origin.hierarchyInfo) != null && (airport = hierarchyInfo.airport) != null) {
            str = airport.regionId;
        }
        airport4.regionId = str;
        SuggestionV4.HierarchyInfo hierarchyInfo4 = new SuggestionV4.HierarchyInfo();
        hierarchyInfo4.airport = airport4;
        SuggestionV4 suggestionV4 = new SuggestionV4();
        suggestionV4.hierarchyInfo = hierarchyInfo4;
        return suggestionV4;
    }

    @JvmStatic
    public static final void deleteCachedSearchParams(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String[] strArr = {PACKAGE_SEARCH_PARAMS_HISTORY_FILE, CAR_SEARCH_PARAMS_HISTORY_FILE};
        for (int i14 = 0; i14 < 2; i14++) {
            String str = strArr[i14];
            File fileStreamPath = context.getFileStreamPath(str);
            boolean zExists = fileStreamPath.exists();
            boolean zDelete = fileStreamPath.delete();
            if (zExists && !zDelete) {
                Log.m40555e("Unable to delete flight search params history in " + str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PackageSearchParams getPackageSearchParams(Context context) throws IOException {
        PackageSearchParamsForSaving packageSearchParamsForSaving = (PackageSearchParamsForSaving) PackagesDataUtil.INSTANCE.generateGson().m53906l(IoUtils.readStringFromFile(getPackagesSearchHistoryParamsFileName(), context), PackageSearchParamsForSaving.class);
        SuggestionV4 origin = packageSearchParamsForSaving.getOrigin();
        SuggestionV4 destination = packageSearchParamsForSaving.getDestination();
        LocalDate startDate = packageSearchParamsForSaving.getStartDate();
        LocalDate endDate = packageSearchParamsForSaving.getEndDate();
        LocalDate hotelCheckInDate = packageSearchParamsForSaving.getHotelCheckInDate();
        LocalDate hotelCheckOutDate = packageSearchParamsForSaving.getHotelCheckOutDate();
        int adults = packageSearchParamsForSaving.getAdults();
        List<Integer> children = packageSearchParamsForSaving.getChildren();
        PackageSearchParams.PackageType packageType = packageSearchParamsForSaving.getPackageType();
        if (packageType == null) {
            packageType = PackageSearchParams.PackageType.FLIGHT_HOTEL;
        }
        PackageSearchParams.PackageType packageType2 = packageType;
        boolean infantSeatingInLap = packageSearchParamsForSaving.getInfantSeatingInLap();
        String flightCabinClass = packageSearchParamsForSaving.getFlightCabinClass();
        Map<Integer, Integer> multiRoomAdults = packageSearchParamsForSaving.getMultiRoomAdults();
        if (multiRoomAdults == null) {
            multiRoomAdults = C41077t.m123590j();
        }
        Map<Integer, Integer> map = multiRoomAdults;
        Map<Integer, List<Integer>> multiRoomChildren = packageSearchParamsForSaving.getMultiRoomChildren();
        if (multiRoomChildren == null) {
            multiRoomChildren = C41077t.m123590j();
        }
        PackageSearchParams packageSearchParams = new PackageSearchParams(origin, destination, startDate, endDate, adults, children, infantSeatingInLap, false, false, hotelCheckInDate, hotelCheckOutDate, flightCabinClass, map, multiRoomChildren, false, packageType2, null, null, null, 475520, null);
        packageSearchParams.setHotelPartialDatesEnabled(packageSearchParamsForSaving.isHotelPartialDatesEnabled());
        packageSearchParams.setDriverCheckboxEnabled(packageSearchParamsForSaving.getDriverCheckboxEnabled());
        packageSearchParams.setDriverAge(packageSearchParamsForSaving.getDriverAge());
        return packageSearchParams;
    }

    private final String getPackagesSearchHistoryParamsFileName() {
        return PACKAGE_SEARCH_PARAMS_HISTORY_FILE;
    }

    public static /* synthetic */ PackageSearchParams loadAirportParams$default(PackagesSearchParamsHistoryUtil packagesSearchParamsHistoryUtil, SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, PackageSearchParams packageSearchParams, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            suggestionV4 = null;
        }
        if ((i14 & 2) != 0) {
            suggestionV42 = null;
        }
        return packagesSearchParamsHistoryUtil.loadAirportParams(suggestionV4, suggestionV42, packageSearchParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadPreviousPackageSearchParams$default(PackagesSearchParamsHistoryUtil packagesSearchParamsHistoryUtil, Context context, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function1 = null;
        }
        packagesSearchParamsHistoryUtil.loadPreviousPackageSearchParams(context, (Function1<? super PackageSearchParams, Unit>) function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadPreviousPackageSearchParams$lambda$5(Context context, Function1 function1) {
        try {
            PackageSearchParams packageSearchParams = INSTANCE.getPackageSearchParams(context);
            if (function1 != null) {
                function1.invoke(packageSearchParams);
            }
        } catch (IOException e14) {
            Log.m40558e("Error reading package search params history", e14);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void savePackageParams$default(PackagesSearchParamsHistoryUtil packagesSearchParamsHistoryUtil, Context context, PackageSearchParams packageSearchParams, Function1 function1, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            function1 = null;
        }
        packagesSearchParamsHistoryUtil.savePackageParams(context, packageSearchParams, (Function1<? super Unit, Unit>) function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void savePackageParams$lambda$0(PackageSearchParams packageSearchParams, Context context, Function1 function1) {
        try {
            INSTANCE.setPackageSearchParams(packageSearchParams, context);
            if (function1 != null) {
                function1.invoke(Unit.f159932a);
            }
        } catch (IOException e14) {
            Log.m40558e("Save Package search params Error: ", e14);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPackageSearchParams(PackageSearchParams params, Context context) throws IOException {
        SuggestionV4 origin = params.getOrigin();
        SuggestionV4 destination = params.getDestination();
        LocalDate startDate = params.getStartDate();
        Intrinsics.m123812g(startDate);
        LocalDate endDate = params.getEndDate();
        Intrinsics.m123812g(endDate);
        IoUtils.writeStringToFile(getPackagesSearchHistoryParamsFileName(), PackagesDataUtil.INSTANCE.generateGson().m53917x(new PackageSearchParamsForSaving(origin, destination, startDate, endDate, params.getHotelCheckInDate(), params.getHotelCheckOutDate(), params.getIsHotelPartialDatesEnabled(), params.getAdults(), params.getChildren(), params.getPackageType(), params.getInfantSeatingInLap(), params.getFlightCabinClass(), params.getMultiRoomAdults(), params.getMultiRoomChildren(), params.getDriverCheckboxEnabled(), params.getDriverAge())), context);
    }

    @NotNull
    public final PackageSearchParams loadAirportParams(SuggestionV4 origin, SuggestionV4 destination, @NotNull PackageSearchParams packageSearchParams) {
        Intrinsics.checkNotNullParameter(packageSearchParams, "packageSearchParams");
        SuggestionV4 suggestionV4AirportHierarchyInfo = airportHierarchyInfo(origin);
        SuggestionV4 origin2 = packageSearchParams.getOrigin();
        if (origin2 != null) {
            origin2.gaiaId = origin != null ? origin.gaiaId : null;
        }
        SuggestionV4 origin3 = packageSearchParams.getOrigin();
        if (origin3 != null) {
            origin3.regionNames = origin != null ? origin.regionNames : null;
        }
        SuggestionV4 origin4 = packageSearchParams.getOrigin();
        if (origin4 != null) {
            origin4.hierarchyInfo = suggestionV4AirportHierarchyInfo.hierarchyInfo;
        }
        SuggestionV4 origin5 = packageSearchParams.getOrigin();
        if (origin5 != null) {
            origin5.type = suggestionV4AirportHierarchyInfo.type;
        }
        SuggestionV4 suggestionV4AirportHierarchyInfo2 = airportHierarchyInfo(destination);
        SuggestionV4 destination2 = packageSearchParams.getDestination();
        if (destination2 != null) {
            destination2.regionNames = destination != null ? destination.regionNames : null;
        }
        SuggestionV4 destination3 = packageSearchParams.getDestination();
        if (destination3 != null) {
            destination3.gaiaId = destination != null ? destination.gaiaId : null;
        }
        SuggestionV4 destination4 = packageSearchParams.getDestination();
        if (destination4 != null) {
            destination4.hierarchyInfo = suggestionV4AirportHierarchyInfo2.hierarchyInfo;
        }
        SuggestionV4 destination5 = packageSearchParams.getDestination();
        if (destination5 != null) {
            destination5.type = suggestionV4AirportHierarchyInfo2.type;
        }
        return packageSearchParams;
    }

    public final void loadPreviousPackageSearchParams(@NotNull final Context context, final Function1<? super PackageSearchParams, Unit> loadSuccess) {
        Intrinsics.checkNotNullParameter(context, "context");
        new Thread(new Runnable() { // from class: com.expedia.legacy.utils.b
            @Override // java.lang.Runnable
            public final void run() {
                PackagesSearchParamsHistoryUtil.loadPreviousPackageSearchParams$lambda$5(context, loadSuccess);
            }
        }).start();
    }

    public final void savePackageParams(@NotNull final Context context, @NotNull final PackageSearchParams params, final Function1<? super Unit, Unit> saveSuccess) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        new Thread(new Runnable() { // from class: com.expedia.legacy.utils.a
            @Override // java.lang.Runnable
            public final void run() {
                PackagesSearchParamsHistoryUtil.savePackageParams$lambda$0(params, context, saveSuccess);
            }
        }).start();
    }

    @NotNull
    public final PackageSearchParams toPackageSearch(@NotNull PackageDeepLink packageDeepLink) {
        Intrinsics.checkNotNullParameter(packageDeepLink, "<this>");
        String hotelId = packageDeepLink.getHotelId();
        if (hotelId == null) {
            hotelId = packageDeepLink.getPinnedHotelId();
        }
        String origin = packageDeepLink.getOrigin();
        String destination = packageDeepLink.getDestination();
        PackageSearchParams.PackageType packageTypeByIdentifier = PackageSearchParams.PackageType.INSTANCE.getPackageTypeByIdentifier(packageDeepLink.getPackageType());
        SuggestionV4.RegionNames regionNames = new SuggestionV4.RegionNames();
        regionNames.fullName = origin;
        regionNames.displayName = origin;
        SuggestionV4.RegionNames regionNames2 = new SuggestionV4.RegionNames();
        regionNames2.fullName = destination;
        regionNames2.displayName = destination;
        SuggestionV4 suggestionV4 = new SuggestionV4();
        suggestionV4.regionNames = regionNames;
        suggestionV4.hotelId = hotelId;
        SuggestionV4 suggestionV42 = new SuggestionV4();
        suggestionV42.regionNames = regionNames2;
        suggestionV42.hotelId = hotelId;
        List listM123538A = C41064g.m123538A(packageDeepLink.getMultiRoomChildren().values());
        LocalDate endDate = packageDeepLink.getEndDate();
        LocalDate startDate = packageDeepLink.getStartDate();
        if (startDate == null) {
            startDate = new LocalDate();
        }
        LocalDate localDate = startDate;
        Boolean infantSeatingInLap = packageDeepLink.getInfantSeatingInLap();
        boolean zBooleanValue = infantSeatingInLap != null ? infantSeatingInLap.booleanValue() : false;
        boolean z14 = true;
        boolean z15 = false;
        PackageSearchParams packageSearchParams = new PackageSearchParams(suggestionV4, suggestionV42, localDate, endDate, CollectionsKt.m123334h1(packageDeepLink.getMultiRoomAdults().values()), listM123538A, zBooleanValue, z14, z15, packageDeepLink.getHotelCheckInDate(), packageDeepLink.getHotelCheckOutDate(), packageDeepLink.getFlightCabinClass(), packageDeepLink.getMultiRoomAdults(), packageDeepLink.getMultiRoomChildren(), false, packageTypeByIdentifier, null, packageDeepLink.getMisID(), packageDeepLink.getHotelBrand(), 82176, null);
        Boolean partialStay = packageDeepLink.getPartialStay();
        if (partialStay == null) {
            partialStay = Boolean.FALSE;
        }
        packageSearchParams.setHotelPartialDatesEnabled(partialStay);
        return packageSearchParams;
    }

    public final Object loadPreviousPackageSearchParams(@NotNull Context context, @NotNull Continuation<? super PackageSearchParams> continuation) {
        return C84078i.m264606g(C84060e1.m264495b(), new C160033(context, null), continuation);
    }

    public final Object savePackageParams(@NotNull Context context, @NotNull PackageSearchParams packageSearchParams, @NotNull Continuation<? super Unit> continuation) {
        Object objM264606g = C84078i.m264606g(C84060e1.m264495b(), new C160043(packageSearchParams, context, null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }
}
