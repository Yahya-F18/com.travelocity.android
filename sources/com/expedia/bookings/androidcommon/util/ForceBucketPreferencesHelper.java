package com.expedia.bookings.androidcommon.util;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ForceBucketPreferencesHelper.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/util/ForceBucketPreferencesHelper;", "", "forceBucketPersistence", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "isForceBucketed", "", "setUserForceBucketed", "", "saveForceBucketedTestKeyValue", Element.JSON_PROPERTY_KEY, "", "value", "getForceBucketedTestValue", "defaultValue", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ForceBucketPreferencesHelper {

    @NotNull
    private static final String PREF_FORCE_BUCKETED = "PREF_FORCE_BUCKETED";

    @NotNull
    private final PersistenceProvider forceBucketPersistence;
    public static final int $stable = 8;

    public ForceBucketPreferencesHelper(@NotNull PersistenceProvider forceBucketPersistence) {
        Intrinsics.checkNotNullParameter(forceBucketPersistence, "forceBucketPersistence");
        this.forceBucketPersistence = forceBucketPersistence;
    }

    public final int getForceBucketedTestValue(int key, int defaultValue) {
        return this.forceBucketPersistence.getInt(String.valueOf(key), defaultValue);
    }

    public final boolean isForceBucketed() {
        return this.forceBucketPersistence.getBoolean(PREF_FORCE_BUCKETED, false);
    }

    public final void saveForceBucketedTestKeyValue(int key, int value) {
        if (isForceBucketed()) {
            this.forceBucketPersistence.putInt(String.valueOf(key), value);
        }
    }

    public final void setUserForceBucketed(boolean isForceBucketed) {
        if (!isForceBucketed) {
            this.forceBucketPersistence.clear();
        }
        this.forceBucketPersistence.putBoolean(PREF_FORCE_BUCKETED, isForceBucketed);
    }
}
