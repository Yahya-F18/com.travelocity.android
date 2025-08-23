package com.expedia.android.maps.logger;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LogEvents.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/android/maps/logger/LogExceptionEvents;", "", "<init>", "()V", LogExceptionEvents.EXCEPTION_MESSAGE, "", LogExceptionEvents.IS_MAP_LOADED, LogExceptionEvents.RETRY_COUNT, LogExceptionEvents.MAP_WIDTH, LogExceptionEvents.MAP_HEIGHT, LogExceptionEvents.CAMERA_STATE, LogExceptionEvents.VISIBLE_MARKERS, LogExceptionEvents.MAP_PROVIDER, LogExceptionEvents.GOOGLE_PROVIDER, LogExceptionEvents.MAPBOX_PROVIDER, LogExceptionEvents.IS_MAP_DARK_MODE, LogExceptionEvents.SDK_VERSION, LogExceptionEvents.MANUFACTURER, LogExceptionEvents.DEVICE_MODEL, BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LogExceptionEvents {
    public static final int $stable = 0;

    @NotNull
    public static final String CAMERA_STATE = "CAMERA_STATE";

    @NotNull
    public static final String DEVICE_MODEL = "DEVICE_MODEL";

    @NotNull
    public static final String EXCEPTION_MESSAGE = "EXCEPTION_MESSAGE";

    @NotNull
    public static final String GOOGLE_PROVIDER = "GOOGLE_PROVIDER";

    @NotNull
    public static final LogExceptionEvents INSTANCE = new LogExceptionEvents();

    @NotNull
    public static final String IS_MAP_DARK_MODE = "IS_MAP_DARK_MODE";

    @NotNull
    public static final String IS_MAP_LOADED = "IS_MAP_LOADED";

    @NotNull
    public static final String MANUFACTURER = "MANUFACTURER";

    @NotNull
    public static final String MAPBOX_PROVIDER = "MAPBOX_PROVIDER";

    @NotNull
    public static final String MAP_HEIGHT = "MAP_HEIGHT";

    @NotNull
    public static final String MAP_PROVIDER = "MAP_PROVIDER";

    @NotNull
    public static final String MAP_WIDTH = "MAP_WIDTH";

    @NotNull
    public static final String RETRY_COUNT = "RETRY_COUNT";

    @NotNull
    public static final String SDK_VERSION = "SDK_VERSION";

    @NotNull
    public static final String VISIBLE_MARKERS = "VISIBLE_MARKERS";

    private LogExceptionEvents() {
    }
}
