package com.expedia.android.maps.viewmodel;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.BoundsExhaustive;
import com.expedia.android.maps.api.EGLatLng;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CameraStateProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0005H&J\n\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/android/maps/viewmodel/CameraStateProvider;", "", "getCameraCenter", "Lcom/expedia/android/maps/api/EGLatLng;", "getCameraBearing", "", "getCameraTilt", "getCameraZoom", "getBounds", "Lcom/expedia/android/maps/api/BoundsExhaustive;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface CameraStateProvider {
    BoundsExhaustive getBounds();

    float getCameraBearing();

    @NotNull
    EGLatLng getCameraCenter();

    float getCameraTilt();

    float getCameraZoom();
}
