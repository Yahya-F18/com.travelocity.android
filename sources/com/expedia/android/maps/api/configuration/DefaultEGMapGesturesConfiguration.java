package com.expedia.android.maps.api.configuration;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapGesturesConfiguration.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/DefaultEGMapGesturesConfiguration;", "", "<init>", "()V", "rotationEnabled", "", "scrollEnabled", "tiltEnabled", "zoomEnabled", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultEGMapGesturesConfiguration {
    public static final int $stable = 0;

    @NotNull
    public static final DefaultEGMapGesturesConfiguration INSTANCE = new DefaultEGMapGesturesConfiguration();
    public static final boolean rotationEnabled = true;
    public static final boolean scrollEnabled = true;
    public static final boolean tiltEnabled = true;
    public static final boolean zoomEnabled = true;

    private DefaultEGMapGesturesConfiguration() {
    }
}
