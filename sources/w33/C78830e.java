package w33;

import android.content.Context;
import android.view.View;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapViewHolder.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lw33/e;", "Lj23/o;", "Lw33/g;", "Landroid/view/View;", "view", "Lcom/google/android/gms/maps/MapView;", "mapView", "<init>", "(Landroid/view/View;Lcom/google/android/gms/maps/MapView;)V", "viewModel", "", "e", "(Lw33/g;)V", "onViewRecycled", "()V", "d", "Landroid/view/View;", "Lcom/google/android/gms/maps/MapView;", "Lcom/google/android/gms/maps/GoogleMap;", PhoneLaunchActivity.TAG, "Lcom/google/android/gms/maps/GoogleMap;", "map", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w33.e */
/* loaded from: classes3.dex */
public final class C78830e extends AbstractC36073o<InterfaceC78832g> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final MapView mapView;

    /* renamed from: f, reason: from kotlin metadata */
    public GoogleMap map;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C78830e(@NotNull View view, @NotNull MapView mapView) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mapView, "mapView");
        this.view = view;
        this.mapView = mapView;
        mapView.onCreate(null);
    }

    /* renamed from: f */
    public static final void m247551f(final C78830e c78830e, final InterfaceC78832g interfaceC78832g, GoogleMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        c78830e.map = map;
        Context applicationContext = c78830e.mapView.getContext().getApplicationContext();
        C78826a c78826a = C78826a.f323484a;
        Intrinsics.m123812g(applicationContext);
        c78826a.mo247547a(applicationContext);
        interfaceC78832g.onMapReady(map);
        map.setOnMapClickListener(new GoogleMap.OnMapClickListener() { // from class: w33.d
            @Override // com.google.android.gms.maps.GoogleMap.OnMapClickListener
            public final void onMapClick(LatLng latLng) {
                C78830e.m247552g(interfaceC78832g, c78830e, latLng);
            }
        });
    }

    /* renamed from: g */
    public static final void m247552g(InterfaceC78832g interfaceC78832g, C78830e c78830e, LatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC78832g.onMapClick(c78830e.mapView);
    }

    @Override // j23.AbstractC36073o
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull final InterfaceC78832g viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.mapView.getMapAsync(new OnMapReadyCallback() { // from class: w33.c
            @Override // com.google.android.gms.maps.OnMapReadyCallback
            public final void onMapReady(GoogleMap googleMap) {
                C78830e.m247551f(this.f323488d, viewModel, googleMap);
            }
        });
        this.view.setTag(viewModel.getTag());
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        GoogleMap googleMap = this.map;
        if (googleMap != null) {
            googleMap.clear();
            googleMap.setMapType(0);
        }
    }
}
