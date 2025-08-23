package com.expedia.bookings.androidcommon.utils;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PersistenceProvider.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H&J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\fH&J\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\fH&J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000fH&J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000fH&J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0012H&J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0012H&J(\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00152\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015H&J\u001e\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H&J\u001a\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H&J\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H&J\b\u0010\u001b\u001a\u00020\tH&J\b\u0010\u001c\u001a\u00020\tH&J\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u001fH&J\u0014\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001fH&¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "", "contains", "", Element.JSON_PROPERTY_KEY, "", "getBoolean", "defValue", "putBoolean", "", "value", "getInt", "", "putInt", "getLong", "", "putLong", "getFloat", "", "putFloat", "getStringSet", "", "defValues", "putStringSet", "values", "getString", "putString", "clear", "close", "removeKey", "getAllBooleanEntries", "", "getAllStringEntries", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface PersistenceProvider {

    /* compiled from: PersistenceProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ String getString$default(PersistenceProvider persistenceProvider, String str, String str2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getString");
            }
            if ((i14 & 2) != 0) {
                str2 = "";
            }
            return persistenceProvider.getString(str, str2);
        }
    }

    void clear();

    void close();

    boolean contains(@NotNull String key);

    @NotNull
    Map<String, Boolean> getAllBooleanEntries();

    @NotNull
    Map<String, String> getAllStringEntries();

    boolean getBoolean(@NotNull String key, boolean defValue);

    float getFloat(@NotNull String key, float defValue);

    int getInt(@NotNull String key, int defValue);

    long getLong(@NotNull String key, long defValue);

    @NotNull
    String getString(@NotNull String key, @NotNull String defValue);

    Set<String> getStringSet(@NotNull String key, Set<String> defValues);

    void putBoolean(@NotNull String key, boolean value);

    void putFloat(@NotNull String key, float value);

    void putInt(@NotNull String key, int value);

    void putLong(@NotNull String key, long value);

    void putString(@NotNull String key, @NotNull String value);

    void putStringSet(@NotNull String key, @NotNull Set<String> values);

    void removeKey(@NotNull String key);
}
