package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SettingUtilsWrapper.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\rJ\u0016\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bJ\u000e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/SettingUtilsWrapper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "save", "", "keyResId", "", "value", "", Element.JSON_PROPERTY_KEY, "", "saveSynchronously", "get", "defValue", "remove", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SettingUtilsWrapper {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public SettingUtilsWrapper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final boolean get(@NotNull String key, boolean defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return SettingUtils.get(this.context, key, defValue);
    }

    public final void remove(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        SettingUtils.remove(this.context, key);
    }

    public final void save(int keyResId, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SettingUtils.save(this.context, keyResId, value);
    }

    public final void saveSynchronously(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SettingUtils.saveSynchronously(this.context, key, value);
    }

    @NotNull
    public final String get(@NotNull String key, @NotNull String defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        String str = SettingUtils.get(this.context, key, defValue);
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return str;
    }

    public final void save(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        SettingUtils.save(this.context, key, value);
    }
}
