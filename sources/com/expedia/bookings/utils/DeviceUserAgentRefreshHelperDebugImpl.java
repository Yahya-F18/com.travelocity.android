package com.expedia.bookings.utils;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentRefreshHelper;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceUserAgentRefreshHelperDebugImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/utils/DeviceUserAgentRefreshHelperDebugImpl;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentRefreshHelper;", "persistenceProvider", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "lock", "", "duaidPersistenceKey", "", "_duaid", "refreshDuaid", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "setUpId", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DeviceUserAgentRefreshHelperDebugImpl implements DeviceUserAgentRefreshHelper {
    public static final int $stable = 8;

    @NotNull
    private String _duaid;

    @NotNull
    private final String duaidPersistenceKey;

    @NotNull
    private final Object lock;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    public DeviceUserAgentRefreshHelperDebugImpl(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        this.persistenceProvider = persistenceProvider;
        this.lock = new Object();
        this.duaidPersistenceKey = "PREF_DEVICE_ID";
        this._duaid = "";
    }

    private final void setUpId() {
        String string = this.persistenceProvider.getString(this.duaidPersistenceKey, "");
        if (StringsKt.m130339n0(string)) {
            string = UUID.randomUUID().toString();
            this.persistenceProvider.putString(this.duaidPersistenceKey, string);
        }
        this._duaid = string;
    }

    @Override // com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentRefreshHelper
    @NotNull
    public String refreshDuaid(@NotNull String duaid) {
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        synchronized (this.lock) {
            try {
                if (!Intrinsics.m123810e(duaid, this.persistenceProvider.getString(this.duaidPersistenceKey, ""))) {
                    this._duaid = duaid;
                    setUpId();
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return this._duaid;
    }
}
