package com.expedia.bookings.androidcommon.map;

import com.expedia.android.design.C9671R;
import com.google.android.gms.maps.model.MapStyleOptions;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapStyleProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;", "", "getMapStyle", "Lcom/google/android/gms/maps/model/MapStyleOptions;", "style", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface MapStyleProvider {

    /* compiled from: MapStyleProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ MapStyleOptions getMapStyle$default(MapStyleProvider mapStyleProvider, int i14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMapStyle");
            }
            if ((i15 & 1) != 0) {
                i14 = C9671R.raw.map_style;
            }
            return mapStyleProvider.getMapStyle(i14);
        }
    }

    @NotNull
    MapStyleOptions getMapStyle(int style);
}
