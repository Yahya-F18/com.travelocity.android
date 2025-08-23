package com.expedia.bookings.androidcommon.utils;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AsynchronousPersistenceSource.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0010H\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0013H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0016H\u0016J(\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0019H\u0016J\u001e\u0010\u001b\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u0019H\u0016J\u0018\u0010\u001d\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u0018\u0010\u001e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016J\b\u0010\u001f\u001a\u00020\rH\u0016J\b\u0010 \u001a\u00020\rH\u0017J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0014\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070#H\u0016J\u0014\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0#H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/AsynchronousPersistenceSource;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "prefs", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "contains", "", Element.JSON_PROPERTY_KEY, "", "getBoolean", "defValue", "putBoolean", "", "value", "getInt", "", "putInt", "getLong", "", "putLong", "getFloat", "", "putFloat", "getStringSet", "", "defValues", "putStringSet", "values", "getString", "putString", "clear", "close", "removeKey", "getAllBooleanEntries", "", "getAllStringEntries", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AsynchronousPersistenceSource implements PersistenceProvider {
    public static final int $stable = 8;

    @NotNull
    private final SharedPreferences prefs;

    public AsynchronousPersistenceSource(@NotNull SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.prefs = prefs;
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    public void clear() {
        this.prefs.edit().clear().apply();
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    @SuppressLint({"ApplySharedPref"})
    public void close() {
        this.prefs.edit().commit();
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    public boolean contains(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.prefs.contains(key);
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    @NotNull
    public Map<String, Boolean> getAllBooleanEntries() {
        Map<String, ?> all = this.prefs.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getValue() instanceof Boolean) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41076s.m123583e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            Intrinsics.m123813h(value, "null cannot be cast to non-null type kotlin.Boolean");
            Boolean bool = (Boolean) value;
            bool.booleanValue();
            linkedHashMap2.put(key, bool);
        }
        return linkedHashMap2;
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    @NotNull
    public Map<String, String> getAllStringEntries() {
        Map<String, ?> all = this.prefs.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getValue() instanceof String) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41076s.m123583e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            Intrinsics.m123813h(value, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap2.put(key, (String) value);
        }
        return linkedHashMap2;
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    public boolean getBoolean(@NotNull String key, boolean defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.prefs.getBoolean(key, defValue);
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    public float getFloat(@NotNull String key, float defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.prefs.getFloat(key, defValue);
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    public int getInt(@NotNull String key, int defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.prefs.getInt(key, defValue);
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    public long getLong(@NotNull String key, long defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.prefs.getLong(key, defValue);
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    @NotNull
    public String getString(@NotNull String key, @NotNull String defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        String string = this.prefs.getString(key, defValue);
        if (string != null) {
            return string;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    public Set<String> getStringSet(@NotNull String key, Set<String> defValues) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.prefs.getStringSet(key, defValues);
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    public void putBoolean(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.prefs.edit().putBoolean(key, value).apply();
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    public void putFloat(@NotNull String key, float value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.prefs.edit().putFloat(key, value).apply();
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    public void putInt(@NotNull String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.prefs.edit().putInt(key, value).apply();
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    public void putLong(@NotNull String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.prefs.edit().putLong(key, value).apply();
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    public void putString(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.prefs.edit().putString(key, value).apply();
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    public void putStringSet(@NotNull String key, @NotNull Set<String> values) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(values, "values");
        this.prefs.edit().putStringSet(key, values).apply();
    }

    @Override // com.expedia.bookings.androidcommon.utils.PersistenceProvider
    public void removeKey(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.prefs.edit().remove(key).apply();
    }
}
