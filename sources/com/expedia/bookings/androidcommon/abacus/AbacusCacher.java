package com.expedia.bookings.androidcommon.abacus;

import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.androidcommon.util.ForceBucketPreferencesHelper;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.data.abacus.AbacusDetails;
import com.expedia.bookings.data.abacus.AbacusResponse;
import com.expedia.bookings.data.abacus.AbacusVariant;
import com.google.gson.C19427e;
import com.google.gson.JsonIOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tp3.C73923a;

/* compiled from: AbacusCacher.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001BM\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\u000e\b\u0001\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0017\u001a\u00020\u00162\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140\u00130\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ7\u0010\u001e\u001a\u00020\u00162(\u0010\u0015\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140\u001cj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0014`\u001d0\u000e¢\u0006\u0004\b\u001e\u0010\u0018J\u001f\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140\u00130\u000e¢\u0006\u0004\b\u001f\u0010 J'\u0010!\u001a\u00020\u00162\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140\u00130\u000e¢\u0006\u0004\b!\u0010\u0018J\u001f\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140\u00130\u000e¢\u0006\u0004\b\"\u0010 J'\u0010#\u001a\u00020\f2\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140\u00130\u000e¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010*R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010+R6\u0010,\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140\u0013\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010+\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\u0018¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/abacus/AbacusCacher;", "", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "Lcom/google/gson/e;", "gson", "Lcom/expedia/bookings/androidcommon/data/Db;", "db", "Lcom/expedia/bookings/androidcommon/abacus/AbacusResponseUtil;", "abacusResponseUtil", "Lcom/expedia/bookings/androidcommon/util/ForceBucketPreferencesHelper;", "forceBucketPreferencesHelper", "", "isDebugMode", "", "", "abTests", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lcom/google/gson/e;Lcom/expedia/bookings/androidcommon/data/Db;Lcom/expedia/bookings/androidcommon/abacus/AbacusResponseUtil;Lcom/expedia/bookings/androidcommon/util/ForceBucketPreferencesHelper;ZLjava/util/List;)V", "", "Lcom/expedia/bookings/data/abacus/AbacusDetails;", "abacusDetails", "", "updateAbacusResponseInDb", "(Ljava/util/List;)V", "updateForceBucketedTestsInDb", "()V", "updateABTestsForDebugModeInDb", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "cacheAbacusDetails", "reloadCachedAbacusTestAfterTimeout", "()Ljava/util/List;", "updateAbacusInDb", "getCachedAbacusDetails", "hasAbacusDetails", "(Ljava/util/List;)Z", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "Lcom/google/gson/e;", "Lcom/expedia/bookings/androidcommon/data/Db;", "Lcom/expedia/bookings/androidcommon/abacus/AbacusResponseUtil;", "Lcom/expedia/bookings/androidcommon/util/ForceBucketPreferencesHelper;", "Z", "Ljava/util/List;", "abacusDetailList", "getAbacusDetailList", "setAbacusDetailList", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AbacusCacher {
    public static final int $stable = 8;

    @NotNull
    private final List<Integer> abTests;
    private List<? extends Map<Integer, AbacusDetails>> abacusDetailList;

    @NotNull
    private final AbacusResponseUtil abacusResponseUtil;

    @NotNull
    private final C10185Db db;

    @NotNull
    private final ForceBucketPreferencesHelper forceBucketPreferencesHelper;

    @NotNull
    private final C19427e gson;
    private final boolean isDebugMode;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    public AbacusCacher(@NotNull PersistenceProvider persistenceProvider, @NotNull C19427e gson, @NotNull C10185Db db4, @NotNull AbacusResponseUtil abacusResponseUtil, @NotNull ForceBucketPreferencesHelper forceBucketPreferencesHelper, boolean z14, @NotNull List<Integer> abTests) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(db4, "db");
        Intrinsics.checkNotNullParameter(abacusResponseUtil, "abacusResponseUtil");
        Intrinsics.checkNotNullParameter(forceBucketPreferencesHelper, "forceBucketPreferencesHelper");
        Intrinsics.checkNotNullParameter(abTests, "abTests");
        this.persistenceProvider = persistenceProvider;
        this.gson = gson;
        this.db = db4;
        this.abacusResponseUtil = abacusResponseUtil;
        this.forceBucketPreferencesHelper = forceBucketPreferencesHelper;
        this.isDebugMode = z14;
        this.abTests = abTests;
    }

    private final void updateABTestsForDebugModeInDb() throws NumberFormatException {
        if (this.isDebugMode) {
            Iterator<T> it = this.abTests.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                this.db.getAbacusResponse().updateABTestForDebug(iIntValue, Integer.parseInt(this.persistenceProvider.getString(String.valueOf(iIntValue), String.valueOf(AbacusVariant.DEBUG.getValue()))));
            }
        }
    }

    private final void updateAbacusResponseInDb(List<? extends Map<Integer, AbacusDetails>> abacusDetails) {
        AbacusResponse abacusResponseCreateAbacusResponse = this.abacusResponseUtil.createAbacusResponse(abacusDetails);
        if (this.db.getAbacusResponse() == null) {
            this.db.setAbacusResponse(abacusResponseCreateAbacusResponse);
        } else {
            this.db.getAbacusResponse().updateFrom(abacusResponseCreateAbacusResponse);
        }
    }

    private final void updateForceBucketedTestsInDb() {
        if (this.forceBucketPreferencesHelper.isForceBucketed()) {
            Iterator<T> it = this.abTests.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                int value = AbacusVariant.DEBUG.getValue();
                int forceBucketedTestValue = this.forceBucketPreferencesHelper.getForceBucketedTestValue(iIntValue, value);
                if (forceBucketedTestValue != value) {
                    this.db.getAbacusResponse().forceUpdateABTest(iIntValue, forceBucketedTestValue);
                }
            }
        }
    }

    public final void cacheAbacusDetails(@NotNull List<? extends HashMap<Integer, AbacusDetails>> abacusDetails) throws JsonIOException {
        Intrinsics.checkNotNullParameter(abacusDetails, "abacusDetails");
        Type type = new C73923a<List<? extends Map<Integer, ? extends AbacusDetails>>>() { // from class: com.expedia.bookings.androidcommon.abacus.AbacusCacher$cacheAbacusDetails$abacusDetailsType$1
        }.getType();
        PersistenceProvider persistenceProvider = this.persistenceProvider;
        String strM53918y = this.gson.m53918y(abacusDetails, type);
        Intrinsics.checkNotNullExpressionValue(strM53918y, "toJson(...)");
        persistenceProvider.putString("abacusCache", strM53918y);
        HashMap map = (HashMap) CollectionsKt.m123365x0(abacusDetails, 0);
        Log.m40552d("ABACUS_DOWNLOAD", "save abacus tests: " + (map != null ? Integer.valueOf(map.size()) : null));
        this.abacusDetailList = abacusDetails;
    }

    public final List<Map<Integer, AbacusDetails>> getAbacusDetailList() {
        return this.abacusDetailList;
    }

    @NotNull
    public final List<Map<Integer, AbacusDetails>> getCachedAbacusDetails() {
        Map map;
        if (this.abacusDetailList == null) {
            List<? extends Map<Integer, AbacusDetails>> listM123527n = (List) this.gson.m53907m(this.persistenceProvider.getString("abacusCache", ""), new C73923a<List<? extends Map<Integer, ? extends AbacusDetails>>>() { // from class: com.expedia.bookings.androidcommon.abacus.AbacusCacher$getCachedAbacusDetails$abacusDetailsType$1
            }.getType());
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            this.abacusDetailList = listM123527n;
            Log.m40552d("ABACUS_DOWNLOAD", "Use cached abacus tests: " + ((listM123527n == null || (map = (Map) CollectionsKt.m123365x0(listM123527n, 0)) == null) ? null : Integer.valueOf(map.size())));
        }
        List list = this.abacusDetailList;
        return list == null ? C41063f.m123527n() : list;
    }

    public final boolean hasAbacusDetails(@NotNull List<? extends Map<Integer, AbacusDetails>> abacusDetails) {
        Intrinsics.checkNotNullParameter(abacusDetails, "abacusDetails");
        if (((Map) CollectionsKt.firstOrNull(abacusDetails)) != null) {
            return !r0.isEmpty();
        }
        return false;
    }

    @NotNull
    public final List<Map<Integer, AbacusDetails>> reloadCachedAbacusTestAfterTimeout() {
        Map map;
        List<? extends Map<Integer, AbacusDetails>> listM123527n = (List) this.gson.m53907m(this.persistenceProvider.getString("abacusCache", ""), new C73923a<List<? extends Map<Integer, ? extends AbacusDetails>>>() { // from class: com.expedia.bookings.androidcommon.abacus.AbacusCacher$reloadCachedAbacusTestAfterTimeout$abacusDetailsType$1
        }.getType());
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        this.abacusDetailList = listM123527n;
        Log.m40552d("ABACUS_DOWNLOAD", "reloadCachedAbacusDetails: " + ((listM123527n == null || (map = (Map) CollectionsKt.m123365x0(listM123527n, 0)) == null) ? null : Integer.valueOf(map.size())));
        List list = this.abacusDetailList;
        return list == null ? C41063f.m123527n() : list;
    }

    public final void setAbacusDetailList(List<? extends Map<Integer, AbacusDetails>> list) {
        this.abacusDetailList = list;
    }

    public final void updateAbacusInDb(@NotNull List<? extends Map<Integer, AbacusDetails>> abacusDetails) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(abacusDetails, "abacusDetails");
        updateAbacusResponseInDb(abacusDetails);
        updateForceBucketedTestsInDb();
        updateABTestsForDebugModeInDb();
    }
}
