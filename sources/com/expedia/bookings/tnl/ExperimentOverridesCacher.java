package com.expedia.bookings.tnl;

import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.google.gson.C19427e;
import com.google.gson.JsonIOException;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tp3.C73923a;

/* compiled from: ExperimentOverridesCacher.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/tnl/ExperimentOverridesCacher;", "", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "Lcom/google/gson/e;", "gson", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lcom/google/gson/e;)V", "", "", "overrides", "", "cacheOverrides", "(Ljava/util/Map;)V", Element.JSON_PROPERTY_KEY, "value", "setOverride", "(Ljava/lang/String;Ljava/lang/String;)V", "removeOverride", "(Ljava/lang/String;)V", "fetchOverrides", "()Ljava/util/Map;", "clearAllOverrides", "()V", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "Lcom/google/gson/e;", "cacheKey", "Ljava/lang/String;", "Ljava/lang/reflect/Type;", "kotlin.jvm.PlatformType", "overridesType", "Ljava/lang/reflect/Type;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ExperimentOverridesCacher {

    @NotNull
    private final String cacheKey;

    @NotNull
    private final C19427e gson;
    private final Type overridesType;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    public ExperimentOverridesCacher(@NotNull PersistenceProvider persistenceProvider, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.persistenceProvider = persistenceProvider;
        this.gson = gson;
        this.cacheKey = "EGTNLOverridesCache";
        this.overridesType = new C73923a<Map<String, ? extends String>>() { // from class: com.expedia.bookings.tnl.ExperimentOverridesCacher$overridesType$1
        }.getType();
    }

    public final void cacheOverrides(@NotNull Map<String, String> overrides) throws JsonIOException {
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        String strM53918y = this.gson.m53918y(overrides, this.overridesType);
        PersistenceProvider persistenceProvider = this.persistenceProvider;
        String str = this.cacheKey;
        Intrinsics.m123812g(strM53918y);
        persistenceProvider.putString(str, strM53918y);
        Log.m40552d("EGTNL_SAVE_OVERRIDES", "save EGTNL tests: " + overrides.values());
    }

    public final void clearAllOverrides() throws JsonIOException {
        PersistenceProvider persistenceProvider = this.persistenceProvider;
        String str = this.cacheKey;
        String strM53918y = this.gson.m53918y(C41077t.m123590j(), this.overridesType);
        Intrinsics.checkNotNullExpressionValue(strM53918y, "toJson(...)");
        persistenceProvider.putString(str, strM53918y);
    }

    @NotNull
    public final Map<String, String> fetchOverrides() {
        Map<String, String> mapM123590j = (Map) this.gson.m53907m(this.persistenceProvider.getString(this.cacheKey, ""), this.overridesType);
        if (mapM123590j == null) {
            mapM123590j = C41077t.m123590j();
        }
        Log.m40552d("EGTNL_FETCH_OVERRIDES", "fetch EGTNL tests: " + mapM123590j.values());
        return mapM123590j;
    }

    public final void removeOverride(@NotNull String key) throws JsonIOException {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, String> mapM123589B = C41077t.m123589B(fetchOverrides());
        mapM123589B.remove(key);
        cacheOverrides(mapM123589B);
    }

    public final void setOverride(@NotNull String key, @NotNull String value) throws JsonIOException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map<String, String> mapM123589B = C41077t.m123589B(fetchOverrides());
        mapM123589B.put(key, value);
        cacheOverrides(mapM123589B);
    }
}
