package com.expedia.bookings.utils;

import android.content.Context;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.IoUtils;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.data.GaiaSuggestion;
import com.expedia.bookings.data.SuggestionBuilder;
import com.expedia.bookings.data.SuggestionV4;
import com.google.gson.C19427e;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tp3.C73923a;
import vt3.C78332b;

/* compiled from: SuggestionV4Utils.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00142\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/utils/SuggestionV4Utils;", "Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "allSuggestionsHaveAirportCode", "Lcom/expedia/bookings/data/SuggestionV4;", "suggestion", "", "getSuggestionCondition", "(ZLcom/expedia/bookings/data/SuggestionV4;)Ljava/lang/Object;", "", "file", "shouldSaveSuggestionHierarchyChildInfo", "", "saveSuggestionHistory", "(Lcom/expedia/bookings/data/SuggestionV4;Ljava/lang/String;Z)V", "suggestionToFilter", "", "loadSuggestionHistory", "(Ljava/lang/String;Lcom/expedia/bookings/data/SuggestionV4;)Ljava/util/List;", "deleteCachedSuggestions", "()V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lvt3/b;", "testSuggestionSavedSubject", "Lvt3/b;", "getTestSuggestionSavedSubject", "()Lvt3/b;", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SuggestionV4Utils implements ISuggestionV4Utils {

    @NotNull
    private final Context context;

    @NotNull
    private final C78332b<Unit> testSuggestionSavedSubject;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    public static final String RECENT_HOTEL_SUGGESTIONS_FILE = "recent-hotel-suggest-list.dat";

    @NotNull
    public static final String RECENT_PACKAGE_DEPARTURE_SUGGESTIONS_FILE = "recent-package-departure-suggest-list-v2.dat";

    @NotNull
    public static final String RECENT_PACKAGE_ARRIVAL_SUGGESTIONS_FILE = "recent-package-arrival-suggest-list-v2.dat";

    @NotNull
    public static final String RECENT_AIRPORT_SUGGESTIONS_FILE = "recent-airport-suggest-list.dat";

    @NotNull
    public static final String RECENT_LX_SUGGESTIONS_FILE = "recent-lx-city-list-v4.dat";

    @NotNull
    public static final String RECENT_CAR_SUGGESTIONS_FILE = "recent-car-suggest-list.dat";

    @NotNull
    public static final String RECENT_CITY_SUGGESTIONS_FILE = "recent-city-suggest-list.dat";

    @NotNull
    public static final String RECENT_CAR_SEARCH_OFFLINE_FILE = "recent_searches.dat";

    @NotNull
    private static final String[] locationFiles = {RECENT_HOTEL_SUGGESTIONS_FILE, RECENT_PACKAGE_DEPARTURE_SUGGESTIONS_FILE, RECENT_PACKAGE_ARRIVAL_SUGGESTIONS_FILE, RECENT_AIRPORT_SUGGESTIONS_FILE, RECENT_LX_SUGGESTIONS_FILE, RECENT_CAR_SUGGESTIONS_FILE, RECENT_CITY_SUGGESTIONS_FILE, RECENT_CAR_SEARCH_OFFLINE_FILE};

    /* compiled from: SuggestionV4Utils.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/utils/SuggestionV4Utils$Companion;", "", "<init>", "()V", "RECENT_HOTEL_SUGGESTIONS_FILE", "", "RECENT_CITY_SUGGESTIONS_FILE", "RECENT_PACKAGE_DEPARTURE_SUGGESTIONS_FILE", "RECENT_PACKAGE_ARRIVAL_SUGGESTIONS_FILE", "RECENT_AIRPORT_SUGGESTIONS_FILE", "RECENT_LX_SUGGESTIONS_FILE", "RECENT_CAR_SUGGESTIONS_FILE", "RECENT_CAR_SEARCH_OFFLINE_FILE", "locationFiles", "", "[Ljava/lang/String;", "convertToSuggestionV4", "", "Lcom/expedia/bookings/data/SuggestionV4;", "gaiaSuggestions", "", "Lcom/expedia/bookings/data/GaiaSuggestion;", "getDisplayNameForGaiaNearby", "friendlyName", "airportName", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String getDisplayNameForGaiaNearby(String friendlyName, String airportName) {
            if (Strings.isEmpty(airportName)) {
                return friendlyName;
            }
            return friendlyName + " (" + airportName + ")";
        }

        @NotNull
        public final List<SuggestionV4> convertToSuggestionV4(@NotNull List<GaiaSuggestion> gaiaSuggestions) {
            GaiaSuggestion.RegionId regionId;
            Intrinsics.checkNotNullParameter(gaiaSuggestions, "gaiaSuggestions");
            ArrayList arrayList = new ArrayList();
            for (GaiaSuggestion gaiaSuggestion : gaiaSuggestions) {
                GaiaSuggestion.LocalizedName localizedName = gaiaSuggestion.getLocalizedNames()[0];
                String id4 = null;
                SuggestionBuilder suggestionBuilderFullName = new SuggestionBuilder().gaiaId(gaiaSuggestion.getGaiaID()).type(gaiaSuggestion.getType()).cityId(null).lat(Double.valueOf(gaiaSuggestion.getLatLong().getLatitude())).lng(Double.valueOf(gaiaSuggestion.getLatLong().getLongitude())).fullName(localizedName.getFullName());
                Companion companion = SuggestionV4Utils.INSTANCE;
                String friendlyName = localizedName.getFriendlyName();
                String airportName = localizedName.getAirportName();
                if (airportName == null) {
                    airportName = "";
                }
                String airportName2 = SuggestionStrUtils.formatAirportName(airportName);
                Intrinsics.checkNotNullExpressionValue(airportName2, "formatAirportName(...)");
                SuggestionBuilder suggestionBuilderAirportCode = suggestionBuilderFullName.displayName(companion.getDisplayNameForGaiaNearby(friendlyName, airportName2)).shortName(localizedName.getShortName()).name(gaiaSuggestion.getCountry().getName()).countryCode(gaiaSuggestion.getCountry().getCode()).airportCode(gaiaSuggestion.getAirportCode());
                GaiaSuggestion.RegionId[] regionId2 = gaiaSuggestion.getRegionId();
                if (regionId2 != null && (regionId = (GaiaSuggestion.RegionId) ArraysKt___ArraysKt.m123235V(regionId2)) != null) {
                    id4 = regionId.getId();
                }
                arrayList.add(suggestionBuilderAirportCode.multicity(id4).isMinorAirport(Boolean.valueOf(!gaiaSuggestion.getIsMajorAirport())).build());
            }
            return CollectionsKt.m123358t1(arrayList);
        }

        private Companion() {
        }
    }

    public SuggestionV4Utils(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.testSuggestionSavedSubject = c78332bM246056c;
    }

    private final Object getSuggestionCondition(boolean allSuggestionsHaveAirportCode, SuggestionV4 suggestion) {
        if (!allSuggestionsHaveAirportCode) {
            return Double.valueOf(suggestion.coordinates.lat);
        }
        SuggestionV4.HierarchyInfo hierarchyInfo = suggestion.hierarchyInfo;
        Intrinsics.m123812g(hierarchyInfo);
        SuggestionV4.Airport airport = hierarchyInfo.airport;
        Intrinsics.m123812g(airport);
        return airport.airportCode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveSuggestionHistory$lambda$2(SuggestionV4 suggestionV4, SuggestionV4Utils suggestionV4Utils, boolean z14, String str) {
        SuggestionV4.Airport airport;
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4 suggestionV4Copy = suggestionV4.copy();
        if (Intrinsics.m123810e(suggestionV4Copy.regionNames.displayName, suggestionV4Utils.context.getString(C10001R.string.current_location))) {
            SuggestionV4.RegionNames regionNames = suggestionV4Copy.regionNames;
            regionNames.displayName = regionNames.shortName;
        }
        boolean z15 = false;
        if (!z14 && (hierarchyInfo = suggestionV4Copy.hierarchyInfo) != null) {
            hierarchyInfo.isChild = false;
        }
        List listV0 = CollectionsKt.m123319V0(C41062e.m123518e(suggestionV4Copy), ISuggestionV4Utils.DefaultImpls.loadSuggestionHistory$default(suggestionV4Utils, str, null, 2, null));
        if ((listV0 instanceof Collection) && listV0.isEmpty()) {
            z15 = true;
        } else {
            Iterator it = listV0.iterator();
            while (it.hasNext()) {
                SuggestionV4.HierarchyInfo hierarchyInfo2 = ((SuggestionV4) it.next()).hierarchyInfo;
                if (((hierarchyInfo2 == null || (airport = hierarchyInfo2.airport) == null) ? null : airport.airportCode) == null) {
                    break;
                }
            }
            z15 = true;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV0) {
            SuggestionV4 suggestionV42 = (SuggestionV4) obj;
            Intrinsics.m123812g(suggestionV42);
            if (hashSet.add(suggestionV4Utils.getSuggestionCondition(z15, suggestionV42))) {
                arrayList.add(obj);
            }
        }
        try {
            IoUtils.writeStringToFile(str, new C19427e().m53918y(arrayList, new C73923a<List<? extends SuggestionV4>>() { // from class: com.expedia.bookings.utils.SuggestionV4Utils$saveSuggestionHistory$1$type$1
            }.getType()), suggestionV4Utils.context);
            suggestionV4Utils.testSuggestionSavedSubject.onNext(Unit.f159932a);
        } catch (IOException e14) {
            Log.m40558e("Save History Error: ", e14);
        }
    }

    @Override // com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils
    public void deleteCachedSuggestions() {
        for (String str : locationFiles) {
            File fileStreamPath = this.context.getFileStreamPath(str);
            boolean zExists = fileStreamPath.exists();
            boolean zDelete = fileStreamPath.delete();
            if (zExists && !zDelete) {
                Log.m40555e("Unable to delete suggestion history in " + str);
            }
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final C78332b<Unit> getTestSuggestionSavedSubject() {
        return this.testSuggestionSavedSubject;
    }

    @Override // com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils
    @NotNull
    public List<SuggestionV4> loadSuggestionHistory(@NotNull String file, SuggestionV4 suggestionToFilter) {
        SuggestionV4.Airport airport;
        SuggestionV4.Airport airport2;
        SuggestionV4.Airport airport3;
        SuggestionV4.Airport airport4;
        Intrinsics.checkNotNullParameter(file, "file");
        List listM123527n = C41063f.m123527n();
        try {
            listM123527n = (List) new C19427e().m53907m(IoUtils.readStringFromFile(file, this.context), new C73923a<List<? extends SuggestionV4>>() { // from class: com.expedia.bookings.utils.SuggestionV4Utils$loadSuggestionHistory$type$1
            }.getType());
        } catch (IOException e14) {
            Log.m40558e("Error reading suggestion history", e14);
        }
        List list = listM123527n;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((SuggestionV4) it.next()).iconType = SuggestionV4.IconType.HISTORY_ICON;
        }
        if (suggestionToFilter != null) {
            listM123527n = new ArrayList();
            for (Object obj : list) {
                SuggestionV4.HierarchyInfo hierarchyInfo = ((SuggestionV4) obj).hierarchyInfo;
                String str = null;
                if (((hierarchyInfo == null || (airport4 = hierarchyInfo.airport) == null) ? null : airport4.airportCode) != null) {
                    SuggestionV4.HierarchyInfo hierarchyInfo2 = suggestionToFilter.hierarchyInfo;
                    if (((hierarchyInfo2 == null || (airport3 = hierarchyInfo2.airport) == null) ? null : airport3.airportCode) != null) {
                        String str2 = (hierarchyInfo == null || (airport2 = hierarchyInfo.airport) == null) ? null : airport2.airportCode;
                        if (hierarchyInfo2 != null && (airport = hierarchyInfo2.airport) != null) {
                            str = airport.airportCode;
                        }
                        if (!Intrinsics.m123810e(str2, str)) {
                            listM123527n.add(obj);
                        }
                    }
                }
            }
        }
        return CollectionsKt.m123358t1(listM123527n);
    }

    @Override // com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils
    public void saveSuggestionHistory(@NotNull final SuggestionV4 suggestion, @NotNull final String file, final boolean shouldSaveSuggestionHierarchyChildInfo) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        Intrinsics.checkNotNullParameter(file, "file");
        new Thread(new Runnable() { // from class: com.expedia.bookings.utils.k0
            @Override // java.lang.Runnable
            public final void run() {
                SuggestionV4Utils.saveSuggestionHistory$lambda$2(suggestion, this, shouldSaveSuggestionHierarchyChildInfo, file);
            }
        }).start();
    }
}
