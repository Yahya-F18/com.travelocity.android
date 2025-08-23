package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ListenersAndCallbacks.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/api/EGMapLogger;", "", "log", "", GrowthMobileProviderImpl.MESSAGE, "", "eventData", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGMapLogger {

    /* compiled from: ListenersAndCallbacks.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void log$default(EGMapLogger eGMapLogger, String str, Map map, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
            }
            if ((i14 & 2) != 0) {
                map = null;
            }
            eGMapLogger.log(str, map);
        }
    }

    void log(@NotNull String message, Map<String, String> eventData);
}
