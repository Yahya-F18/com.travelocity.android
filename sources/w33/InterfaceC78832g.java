package w33;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import kotlin.InterfaceC7551p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lw33/g;", "Lc53/p;", "Lcom/google/android/gms/maps/GoogleMap;", "map", "", "onMapReady", "(Lcom/google/android/gms/maps/GoogleMap;)V", "Lcom/google/android/gms/maps/MapView;", "mapView", "onMapClick", "(Lcom/google/android/gms/maps/MapView;)V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w33.g */
/* loaded from: classes3.dex */
public interface InterfaceC78832g extends InterfaceC7551p {

    /* compiled from: EGMapViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w33.g$a */
    public static final class a {
        /* renamed from: a */
        public static void m247555a(@NotNull InterfaceC78832g interfaceC78832g, @NotNull GoogleMap map, LatLngBounds latLngBounds) {
            Intrinsics.checkNotNullParameter(map, "map");
        }

        /* renamed from: b */
        public static void m247556b(@NotNull InterfaceC78832g interfaceC78832g, @NotNull GoogleMap map, @NotNull LatLng position) {
            Intrinsics.checkNotNullParameter(map, "map");
            Intrinsics.checkNotNullParameter(position, "position");
        }
    }

    void onMapClick(@NotNull MapView mapView);

    void onMapReady(@NotNull GoogleMap map);
}
