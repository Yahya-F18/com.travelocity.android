package com.expedia.bookings.itin.tracking;

import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinPackage;
import com.expedia.bookings.itin.tripstore.data.TripFolderLOB;
import com.expedia.bookings.itin.tripstore.data.TripProducts;
import com.expedia.bookings.itin.tripstore.data.extensions.ItinAllLobsStartAndEndTime;
import com.expedia.bookings.itin.tripstore.data.extensions.ItinLobStartAndEndTimeFromNow;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.tripstore.utils.InMemoryItins;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.Strings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripTrackingUtils.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0006\u0010\n\u001a\u00020\tJb\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2B\u0010\u0010\u001a>\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00140\u0011j\u001e\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u0014`\u00152\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u001c\u0010\u0016\u001a\u0004\u0018\u00010\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\tH\u0002J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/itin/tracking/TripTrackingUtils;", "", "inMemoryItins", "Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;Lcom/expedia/bookings/utils/DateTimeSource;)V", "getProp75String", "", "getUserTripEventString", "getItinsStartAndEndTimeFromNow", "", "itins", "", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinsAllLobsStartAndEndTime", "Ljava/util/HashMap;", "Ljava/util/ArrayList;", "Lcom/expedia/bookings/itin/tripstore/data/extensions/ItinLobStartAndEndTimeFromNow;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/HashMap;", "get75StringByLob", "itinStartAndEndTimeFromNow", "tripType", "setTripComponentTypeCode", "tripFolderLOB", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOB;", "setTripComponentEventNumber", "tripProducts", "Lcom/expedia/bookings/itin/tripstore/data/TripProducts;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripTrackingUtils {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final InMemoryItins inMemoryItins;

    /* compiled from: TripTrackingUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TripFolderLOB.values().length];
            try {
                iArr[TripFolderLOB.HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripFolderLOB.AIR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TripFolderLOB.CAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TripFolderLOB.ACTIVITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TripFolderLOB.RAIL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TripFolderLOB.CRUISE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TripProducts.values().length];
            try {
                iArr2[TripProducts.HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[TripProducts.FLIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[TripProducts.CAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[TripProducts.f48576LX.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[TripProducts.RAIL.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[TripProducts.CRUISE.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public TripTrackingUtils(@NotNull InMemoryItins inMemoryItins, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(inMemoryItins, "inMemoryItins");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        this.inMemoryItins = inMemoryItins;
        this.dateTimeSource = dateTimeSource;
    }

    private final String get75StringByLob(ItinLobStartAndEndTimeFromNow itinStartAndEndTimeFromNow, String tripType) {
        if (itinStartAndEndTimeFromNow == null) {
            return null;
        }
        String str = tripType + ":" + itinStartAndEndTimeFromNow.getTimeTripStartsFromNow() + ":" + itinStartAndEndTimeFromNow.getTimeTripEndsFromNow();
        if (str == null) {
            return null;
        }
        return str;
    }

    private final void getItinsStartAndEndTimeFromNow(List<Itin> itins, HashMap<String, ArrayList<ItinLobStartAndEndTimeFromNow>> itinsAllLobsStartAndEndTime, DateTimeSource dateTimeSource) {
        Iterator<T> it = itins.iterator();
        while (it.hasNext()) {
            ItinAllLobsStartAndEndTime allLOBsStartAndEndDateFromNow = TripExtensionsKt.getAllLOBsStartAndEndDateFromNow((Itin) it.next(), dateTimeSource);
            ((ArrayList) C41077t.m123591k(itinsAllLobsStartAndEndTime, setTripComponentTypeCode(TripFolderLOB.HOTEL))).addAll(allLOBsStartAndEndDateFromNow.getHotelsStartAndEndTimeFromNow());
            ((ArrayList) C41077t.m123591k(itinsAllLobsStartAndEndTime, setTripComponentTypeCode(TripFolderLOB.AIR))).addAll(allLOBsStartAndEndDateFromNow.getFlightsStartAndEndTimeFromNow());
            ((ArrayList) C41077t.m123591k(itinsAllLobsStartAndEndTime, setTripComponentTypeCode(TripFolderLOB.CAR))).addAll(allLOBsStartAndEndDateFromNow.getCarsStartAndEndTimeFromNow());
            ((ArrayList) C41077t.m123591k(itinsAllLobsStartAndEndTime, setTripComponentTypeCode(TripFolderLOB.ACTIVITY))).addAll(allLOBsStartAndEndDateFromNow.getLxsStartAndEndTimeFromNow());
            ((ArrayList) C41077t.m123591k(itinsAllLobsStartAndEndTime, setTripComponentTypeCode(TripFolderLOB.RAIL))).addAll(allLOBsStartAndEndDateFromNow.getRailsStartAndEndTimeFromNow());
            ((ArrayList) C41077t.m123591k(itinsAllLobsStartAndEndTime, setTripComponentTypeCode(TripFolderLOB.CRUISE))).addAll(allLOBsStartAndEndDateFromNow.getCruisesStartAndEndTimeFromNow());
        }
    }

    private final String setTripComponentEventNumber(TripProducts tripProducts) {
        switch (WhenMappings.$EnumSwitchMapping$1[tripProducts.ordinal()]) {
            case 1:
                return "event250";
            case 2:
                return "event251";
            case 3:
                return "event252";
            case 4:
                return "event253";
            case 5:
                return "event254";
            case 6:
                return "event256";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String setTripComponentTypeCode(TripFolderLOB tripFolderLOB) {
        switch (WhenMappings.$EnumSwitchMapping$0[tripFolderLOB.ordinal()]) {
            case 1:
                return Constants.ITIN_CONFIRMATION_HOTEL_LOB;
            case 2:
                return "AIR";
            case 3:
                return "CAR";
            case 4:
                return "LX";
            case 5:
                return "RAIL";
            case 6:
                return "CRUISE";
            default:
                return tripFolderLOB.toString();
        }
    }

    public final String getProp75String() {
        List listE1;
        List<Itin> upcomingOrCurrentItins = this.inMemoryItins.getUpcomingOrCurrentItins();
        HashMap<String, ArrayList<ItinLobStartAndEndTimeFromNow>> mapM123592l = C41077t.m123592l(TuplesKt.m122991a(setTripComponentTypeCode(TripFolderLOB.HOTEL), new ArrayList()), TuplesKt.m122991a(setTripComponentTypeCode(TripFolderLOB.AIR), new ArrayList()), TuplesKt.m122991a(setTripComponentTypeCode(TripFolderLOB.CAR), new ArrayList()), TuplesKt.m122991a(setTripComponentTypeCode(TripFolderLOB.ACTIVITY), new ArrayList()), TuplesKt.m122991a(setTripComponentTypeCode(TripFolderLOB.RAIL), new ArrayList()), TuplesKt.m122991a(setTripComponentTypeCode(TripFolderLOB.CRUISE), new ArrayList()));
        getItinsStartAndEndTimeFromNow(upcomingOrCurrentItins, mapM123592l, this.dateTimeSource);
        ArrayList arrayList = new ArrayList();
        TripFolderLOB[] tripFolderLOBArrValues = TripFolderLOB.values();
        int length = tripFolderLOBArrValues.length;
        int i14 = 0;
        while (true) {
            ItinLobStartAndEndTimeFromNow itinLobStartAndEndTimeFromNow = null;
            if (i14 >= length) {
                break;
            }
            String tripComponentTypeCode = setTripComponentTypeCode(tripFolderLOBArrValues[i14]);
            ArrayList<ItinLobStartAndEndTimeFromNow> arrayList2 = mapM123592l.get(tripComponentTypeCode);
            if (arrayList2 != null && (listE1 = CollectionsKt.m123328e1(arrayList2)) != null) {
                itinLobStartAndEndTimeFromNow = (ItinLobStartAndEndTimeFromNow) CollectionsKt.firstOrNull(listE1);
            }
            String str = get75StringByLob(itinLobStartAndEndTimeFromNow, tripComponentTypeCode);
            if (str != null) {
                arrayList.add(str);
            }
            i14++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return Strings.joinWithoutEmpties("|", arrayList);
    }

    @NotNull
    public final String getUserTripEventString() {
        List<TripProducts> listListOfTripProducts;
        List<Itin> upcomingOrCurrentItins = this.inMemoryItins.getUpcomingOrCurrentItins();
        HashSet hashSet = new HashSet();
        for (Itin itin : upcomingOrCurrentItins) {
            if (TripExtensionsKt.isPackage(itin)) {
                List<ItinPackage> packages = itin.getPackages();
                ItinPackage itinPackage = packages != null ? (ItinPackage) CollectionsKt.firstOrNull(packages) : null;
                listListOfTripProducts = itinPackage != null ? itinPackage.listOfTripProducts() : null;
                if (listListOfTripProducts == null) {
                    listListOfTripProducts = C41063f.m123527n();
                }
            } else {
                listListOfTripProducts = itin.listOfTripProducts();
            }
            Iterator<T> it = listListOfTripProducts.iterator();
            while (it.hasNext()) {
                hashSet.add(setTripComponentEventNumber((TripProducts) it.next()));
            }
        }
        if (hashSet.isEmpty()) {
            return "";
        }
        String strJoinWithoutEmpties = Strings.joinWithoutEmpties(",", hashSet);
        Intrinsics.m123812g(strJoinWithoutEmpties);
        return strJoinWithoutEmpties;
    }
}
