package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ListenersAndCallbacks.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/api/EGMapCameraMoveEndedListener;", "", "onCameraMoveEnded", "", "endCameraState", "Lcom/expedia/android/maps/api/EGCameraState;", "reason", "Lcom/expedia/android/maps/api/CameraMoveReason;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGMapCameraMoveEndedListener {
    void onCameraMoveEnded(@NotNull EGCameraState endCameraState, @NotNull CameraMoveReason reason);
}
