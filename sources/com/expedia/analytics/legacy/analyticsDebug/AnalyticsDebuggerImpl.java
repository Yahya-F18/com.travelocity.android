package com.expedia.analytics.legacy.analyticsDebug;

import com.expedia.analytics.C9653R;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.IToaster;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsDebuggerImpl.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001(B+\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ2\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u001e\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a0\u0019H\u0016J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\rH\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\rH\u0016J\b\u0010\u001f\u001a\u00020\u0016H\u0016J:\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c0\u001a0\r2\u001e\u0010!\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a0\u0019H\u0002J.\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u001a2\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c0\u001a0\rH\u0002JB\u0010$\u001a\u00020\u00162\b\u0010%\u001a\u0004\u0018\u00010\u000e2\u001e\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a0\u00192\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, m122960d2 = {"Lcom/expedia/analytics/legacy/analyticsDebug/AnalyticsDebuggerImpl;", "Lcom/expedia/analytics/legacy/analyticsDebug/AnalyticsDebugger;", "toaster", "Lcom/expedia/bookings/utils/IToaster;", "preference", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "<init>", "(Lcom/expedia/bookings/utils/IToaster;Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/utils/DateTimeSource;)V", "commonAnalytics", "", "", "analyticsList", "", "Lcom/expedia/analytics/legacy/analyticsDebug/DebuggingAnalyticsObject;", "filteredList", "preferenceToastOmniture", "", "trackState", "", "appState", "cData", "", "Lkotlin/Pair;", "", "", "getList", "getFilteredList", "clearList", "sortMapEntryList", "map", "createMapAndFilteredMapString", "list", "track", "appStateOrLinkName", "stateOrAction", "type", "AnalyticsType", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AnalyticsDebuggerImpl implements AnalyticsDebugger {

    @NotNull
    private final List<DebuggingAnalyticsObject> analyticsList;

    @NotNull
    private final List<String> commonAnalytics;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final List<DebuggingAnalyticsObject> filteredList;
    private final boolean preferenceToastOmniture;

    @NotNull
    private final IToaster toaster;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AnalyticsDebuggerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/analytics/legacy/analyticsDebug/AnalyticsDebuggerImpl$AnalyticsType;", "", "typeString", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "STATE", "ACTION", "valueString", "value", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class AnalyticsType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AnalyticsType[] $VALUES;

        @NotNull
        private final String typeString;
        public static final AnalyticsType STATE = new AnalyticsType("STATE", 0, "State");
        public static final AnalyticsType ACTION = new AnalyticsType("ACTION", 1, "Action");

        private static final /* synthetic */ AnalyticsType[] $values() {
            return new AnalyticsType[]{STATE, ACTION};
        }

        static {
            AnalyticsType[] analyticsTypeArr$values = $values();
            $VALUES = analyticsTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(analyticsTypeArr$values);
        }

        private AnalyticsType(String str, int i14, String str2) {
            this.typeString = str2;
        }

        @NotNull
        public static EnumEntries<AnalyticsType> getEntries() {
            return $ENTRIES;
        }

        public static AnalyticsType valueOf(String str) {
            return (AnalyticsType) Enum.valueOf(AnalyticsType.class, str);
        }

        public static AnalyticsType[] values() {
            return (AnalyticsType[]) $VALUES.clone();
        }

        @NotNull
        public final String valueString(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return this.typeString + ": " + value;
        }
    }

    public AnalyticsDebuggerImpl(@NotNull IToaster toaster, @NotNull PersistenceProvider preference, @NotNull StringSource stringSource, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(toaster, "toaster");
        Intrinsics.checkNotNullParameter(preference, "preference");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        this.toaster = toaster;
        this.dateTimeSource = dateTimeSource;
        this.commonAnalytics = C41063f.m123530q("&&c11", "&&c12", "&&c13", "&&c14", "&&c23", "&&c35", "&&c37", "&&c39", "&&c40", "&&v31", "&&v50", "&&v55", "&&v56", "&&v60", "&&v61", "&&v65");
        this.analyticsList = new ArrayList();
        this.filteredList = new ArrayList();
        this.preferenceToastOmniture = preference.getBoolean(stringSource.fetch(C9653R.string.preference_toast_omniture), false);
    }

    private final Pair<String, String> createMapAndFilteredMapString(List<? extends Pair<String, ? extends Object>> list) {
        StringBuilder sb4 = new StringBuilder();
        StringBuilder sb5 = new StringBuilder();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = pair.m122970e() + " = " + pair.m122971f() + "\n";
            sb4.append(str);
            if (!this.commonAnalytics.contains(pair.m122970e())) {
                sb5.append(str);
            }
        }
        return new Pair<>(sb4.toString(), sb5.toString());
    }

    private final List<Pair<String, Object>> sortMapEntryList(Map<String, ? extends Pair<Integer, ? extends Object>> map) {
        Set<Map.Entry<String, ? extends Pair<Integer, ? extends Object>>> setEntrySet = map.entrySet();
        final Comparator comparator = new Comparator() { // from class: com.expedia.analytics.legacy.analyticsDebug.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AnalyticsDebuggerImpl.sortMapEntryList$lambda$0((Map.Entry) obj, (Map.Entry) obj2);
            }
        };
        List<Map.Entry> listF1 = CollectionsKt.m123330f1(setEntrySet, new Comparator() { // from class: com.expedia.analytics.legacy.analyticsDebug.AnalyticsDebuggerImpl$sortMapEntryList$$inlined$thenBy$1
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                int iCompare = comparator.compare(t14, t15);
                return iCompare != 0 ? iCompare : C20691b.m60631d((Comparable) ((Map.Entry) t14).getKey(), (Comparable) ((Map.Entry) t15).getKey());
            }
        });
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listF1, 10));
        for (Map.Entry entry : listF1) {
            arrayList.add(new Pair(entry.getKey(), ((Pair) entry.getValue()).m122971f()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortMapEntryList$lambda$0(Map.Entry entry, Map.Entry entry2) {
        return ((Number) ((Pair) entry.getValue()).m122970e()).intValue() - ((Number) ((Pair) entry2.getValue()).m122970e()).intValue();
    }

    private final void track(String appStateOrLinkName, Map<String, ? extends Pair<Integer, ? extends Object>> cData, String stateOrAction, String type) {
        Pair<String, String> pairCreateMapAndFilteredMapString = createMapAndFilteredMapString(sortMapEntryList(cData));
        String strM122967a = pairCreateMapAndFilteredMapString.m122967a();
        String strM122968b = pairCreateMapAndFilteredMapString.m122968b();
        if (this.preferenceToastOmniture) {
            try {
                Result.Companion companion = Result.INSTANCE;
                this.toaster.toastContentLongAndCopy(stateOrAction + ": " + appStateOrLinkName + " : data:\n" + strM122967a);
                Result.m122974b(Unit.f159932a);
            } catch (Throwable th4) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m122974b(ResultKt.m122983a(th4));
            }
        }
        this.analyticsList.add(new DebuggingAnalyticsObject(type, strM122967a, this.dateTimeSource.now()));
        this.filteredList.add(new DebuggingAnalyticsObject(type, strM122968b, this.dateTimeSource.now()));
    }

    @Override // com.expedia.analytics.legacy.analyticsDebug.AnalyticsDebugger
    public void clearList() {
        this.analyticsList.clear();
        this.filteredList.clear();
    }

    @Override // com.expedia.analytics.legacy.analyticsDebug.AnalyticsDebugger
    @NotNull
    public List<DebuggingAnalyticsObject> getFilteredList() {
        return this.filteredList;
    }

    @Override // com.expedia.analytics.legacy.analyticsDebug.AnalyticsDebugger
    @NotNull
    public List<DebuggingAnalyticsObject> getList() {
        return this.analyticsList;
    }

    @Override // com.expedia.analytics.legacy.analyticsDebug.AnalyticsDebugger
    public void trackState(String appState, @NotNull Map<String, ? extends Pair<Integer, ? extends Object>> cData) {
        Intrinsics.checkNotNullParameter(cData, "cData");
        track(appState, cData, "state", AnalyticsType.STATE.valueString(appState == null ? "" : appState));
    }
}
