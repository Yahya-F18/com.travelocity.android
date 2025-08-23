package com.expedia.android.maps.logger;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LogEvents.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/maps/logger/LogMarkerEvents;", "", "<init>", "()V", LogMarkerEvents.TRIM_MEMORY_RUNNING_LOW, "", LogMarkerEvents.TRIM_MEMORY_RUNNING_CRITICAL, "REPLACE_FEATURE_DATA", "REMOVE_FEATURE_DATA", "CLEAR_FEATURE_DATA", "UPDATE_FEATURE_DATA", "ADD_FEATURE_DATA", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LogMarkerEvents {
    public static final int $stable = 0;

    @NotNull
    public static final String ADD_FEATURE_DATA = "addFeatureData";

    @NotNull
    public static final String CLEAR_FEATURE_DATA = "clearFeatureData";

    @NotNull
    public static final LogMarkerEvents INSTANCE = new LogMarkerEvents();

    @NotNull
    public static final String REMOVE_FEATURE_DATA = "removeFeatureData";

    @NotNull
    public static final String REPLACE_FEATURE_DATA = "replaceFeatureData";

    @NotNull
    public static final String TRIM_MEMORY_RUNNING_CRITICAL = "TRIM_MEMORY_RUNNING_CRITICAL";

    @NotNull
    public static final String TRIM_MEMORY_RUNNING_LOW = "TRIM_MEMORY_RUNNING_LOW";

    @NotNull
    public static final String UPDATE_FEATURE_DATA = "updateFeatureData";

    private LogMarkerEvents() {
    }
}
