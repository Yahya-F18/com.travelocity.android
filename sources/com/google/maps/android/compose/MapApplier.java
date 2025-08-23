package com.google.maps.android.compose;

import androidx.compose.runtime.AbstractApplier;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.GroundOverlay;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.Polygon;
import com.google.android.gms.maps.model.Polyline;
import com.google.maps.android.compose.MapApplier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import wp3.C80148a0;
import wp3.C80154b2;
import wp3.C80158c2;
import wp3.C80171g;
import wp3.C80178i;
import wp3.C80185k0;
import wp3.C80196o;
import wp3.C80202q;
import wp3.C80228y1;
import wp3.EnumC80184k;
import wp3.InterfaceC80182j0;

/* compiled from: MapApplier.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010!\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J'\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001b\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/google/maps/android/compose/MapApplier;", "Landroidx/compose/runtime/AbstractApplier;", "Lwp3/j0;", "Lcom/google/android/gms/maps/GoogleMap;", "map", "Lcom/google/android/gms/maps/MapView;", "mapView", "Lwp3/a0;", "mapClickListeners", "<init>", "(Lcom/google/android/gms/maps/GoogleMap;Lcom/google/android/gms/maps/MapView;Lwp3/a0;)V", "", "onClear", "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "instance", "insertBottomUp", "(ILwp3/j0;)V", "insertTopDown", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "count", "move", "(III)V", "remove", "(II)V", "attachClickListeners$maps_compose_release", "attachClickListeners", "Lcom/google/android/gms/maps/GoogleMap;", "getMap", "()Lcom/google/android/gms/maps/GoogleMap;", "Lcom/google/android/gms/maps/MapView;", "getMapView$maps_compose_release", "()Lcom/google/android/gms/maps/MapView;", "Lwp3/a0;", "getMapClickListeners", "()Lwp3/a0;", "", "decorations", "Ljava/util/List;", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes10.dex */
public final class MapApplier extends AbstractApplier<InterfaceC80182j0> {
    public static final int $stable = 8;

    @NotNull
    private final List<InterfaceC80182j0> decorations;

    @NotNull
    private final GoogleMap map;

    @NotNull
    private final C80148a0 mapClickListeners;

    @NotNull
    private final MapView mapView;

    /* compiled from: MapApplier.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcom/google/android/gms/maps/model/Marker;", "marker", "Lwp3/y1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/android/gms/maps/model/Marker;)Lwp3/y1;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.google.maps.android.compose.MapApplier$a */
    public static final class C19447a extends Lambda implements Function1<Marker, C80228y1> {
        public C19447a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C80228y1 invoke(@NotNull Marker marker) {
            Object next;
            Intrinsics.checkNotNullParameter(marker, "marker");
            Iterator it = MapApplier.this.decorations.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                InterfaceC80182j0 interfaceC80182j0 = (InterfaceC80182j0) next;
                if ((interfaceC80182j0 instanceof C80228y1) && Intrinsics.m123810e(((C80228y1) interfaceC80182j0).getMarker(), marker)) {
                    break;
                }
            }
            return (C80228y1) next;
        }
    }

    /* compiled from: MapApplier.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m122960d2 = {"com/google/maps/android/compose/MapApplier$b", "Lcom/google/android/gms/maps/GoogleMap$OnMarkerDragListener;", "Lcom/google/android/gms/maps/model/Marker;", "marker", "", "onMarkerDragStart", "(Lcom/google/android/gms/maps/model/Marker;)V", "onMarkerDrag", "onMarkerDragEnd", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.google.maps.android.compose.MapApplier$b */
    public static final class C19448b implements GoogleMap.OnMarkerDragListener {

        /* compiled from: MapApplier.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcom/google/android/gms/maps/model/Marker;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/android/gms/maps/model/Marker;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.google.maps.android.compose.MapApplier$b$a */
        public static final class a extends Lambda implements Function1<Marker, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C80228y1 f64312d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C80228y1 c80228y1) {
                super(1);
                this.f64312d = c80228y1;
            }

            /* renamed from: a */
            public final void m53998a(@NotNull Marker it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LatLng position = it.getPosition();
                Intrinsics.checkNotNullExpressionValue(position, "getPosition(...)");
                this.f64312d.getMarkerState().m253557d(true);
                this.f64312d.getMarkerState().m253559f(position);
                this.f64312d.getMarkerState().m253556c(EnumC80184k.f331311e);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
                m53998a(marker);
                return Unit.f159932a;
            }
        }

        /* compiled from: MapApplier.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcom/google/android/gms/maps/model/Marker;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/android/gms/maps/model/Marker;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.google.maps.android.compose.MapApplier$b$b */
        public static final class b extends Lambda implements Function1<Marker, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C80228y1 f64313d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C80228y1 c80228y1) {
                super(1);
                this.f64313d = c80228y1;
            }

            /* renamed from: a */
            public final void m53999a(@NotNull Marker it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LatLng position = it.getPosition();
                Intrinsics.checkNotNullExpressionValue(position, "getPosition(...)");
                this.f64313d.getMarkerState().m253557d(true);
                this.f64313d.getMarkerState().m253559f(position);
                this.f64313d.getMarkerState().m253557d(false);
                this.f64313d.getMarkerState().m253556c(EnumC80184k.f331312f);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
                m53999a(marker);
                return Unit.f159932a;
            }
        }

        /* compiled from: MapApplier.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcom/google/android/gms/maps/model/Marker;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/android/gms/maps/model/Marker;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.google.maps.android.compose.MapApplier$b$c */
        public static final class c extends Lambda implements Function1<Marker, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C80228y1 f64314d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C80228y1 c80228y1) {
                super(1);
                this.f64314d = c80228y1;
            }

            /* renamed from: a */
            public final void m54000a(@NotNull Marker it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LatLng position = it.getPosition();
                Intrinsics.checkNotNullExpressionValue(position, "getPosition(...)");
                this.f64314d.getMarkerState().m253557d(true);
                this.f64314d.getMarkerState().m253559f(position);
                this.f64314d.getMarkerState().m253556c(EnumC80184k.f331310d);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Marker marker) {
                m54000a(marker);
                return Unit.f159932a;
            }
        }

        public C19448b() {
        }

        @Override // com.google.android.gms.maps.GoogleMap.OnMarkerDragListener
        public void onMarkerDrag(@NotNull Marker marker) {
            Intrinsics.checkNotNullParameter(marker, "marker");
            for (InterfaceC80182j0 interfaceC80182j0 : MapApplier.this.decorations) {
                if (interfaceC80182j0 instanceof C80228y1) {
                    C80228y1 c80228y1 = (C80228y1) interfaceC80182j0;
                    if (Intrinsics.m123810e(c80228y1.getMarker(), marker)) {
                        if (Intrinsics.m123810e(new a(c80228y1).invoke(marker), Boolean.TRUE)) {
                            return;
                        }
                    }
                }
                if (interfaceC80182j0 instanceof C80202q) {
                    Function1<Marker, Unit> function1M253431j = ((C80202q) interfaceC80182j0).m253431j();
                    if (function1M253431j != null ? Intrinsics.m123810e(function1M253431j.invoke(marker), Boolean.TRUE) : false) {
                        return;
                    }
                } else {
                    continue;
                }
            }
        }

        @Override // com.google.android.gms.maps.GoogleMap.OnMarkerDragListener
        public void onMarkerDragEnd(@NotNull Marker marker) {
            Intrinsics.checkNotNullParameter(marker, "marker");
            for (InterfaceC80182j0 interfaceC80182j0 : MapApplier.this.decorations) {
                if (interfaceC80182j0 instanceof C80228y1) {
                    C80228y1 c80228y1 = (C80228y1) interfaceC80182j0;
                    if (Intrinsics.m123810e(c80228y1.getMarker(), marker)) {
                        if (Intrinsics.m123810e(new b(c80228y1).invoke(marker), Boolean.TRUE)) {
                            return;
                        }
                    }
                }
                if (interfaceC80182j0 instanceof C80202q) {
                    Function1<Marker, Unit> function1M253432k = ((C80202q) interfaceC80182j0).m253432k();
                    if (function1M253432k != null ? Intrinsics.m123810e(function1M253432k.invoke(marker), Boolean.TRUE) : false) {
                        return;
                    }
                } else {
                    continue;
                }
            }
        }

        @Override // com.google.android.gms.maps.GoogleMap.OnMarkerDragListener
        public void onMarkerDragStart(@NotNull Marker marker) {
            Intrinsics.checkNotNullParameter(marker, "marker");
            for (InterfaceC80182j0 interfaceC80182j0 : MapApplier.this.decorations) {
                if (interfaceC80182j0 instanceof C80228y1) {
                    C80228y1 c80228y1 = (C80228y1) interfaceC80182j0;
                    if (Intrinsics.m123810e(c80228y1.getMarker(), marker)) {
                        if (Intrinsics.m123810e(new c(c80228y1).invoke(marker), Boolean.TRUE)) {
                            return;
                        }
                    }
                }
                if (interfaceC80182j0 instanceof C80202q) {
                    Function1<Marker, Unit> function1M253433l = ((C80202q) interfaceC80182j0).m253433l();
                    if (function1M253433l != null ? Intrinsics.m123810e(function1M253433l.invoke(marker), Boolean.TRUE) : false) {
                        return;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapApplier(@NotNull GoogleMap map, @NotNull MapView mapView, @NotNull C80148a0 mapClickListeners) {
        super(C80185k0.f331315a);
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(mapView, "mapView");
        Intrinsics.checkNotNullParameter(mapClickListeners, "mapClickListeners");
        this.map = map;
        this.mapView = mapView;
        this.mapClickListeners = mapClickListeners;
        this.decorations = new ArrayList();
        attachClickListeners$maps_compose_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachClickListeners$lambda$13(MapApplier this$0, Polygon polygon) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(polygon, "polygon");
        for (InterfaceC80182j0 interfaceC80182j0 : this$0.decorations) {
            if (interfaceC80182j0 instanceof C80154b2) {
                C80154b2 c80154b2 = (C80154b2) interfaceC80182j0;
                if (Intrinsics.m123810e(c80154b2.getPolygon(), polygon)) {
                    Function1<Polygon, Unit> function1M253297d = c80154b2.m253297d();
                    if (function1M253297d != null ? Intrinsics.m123810e(function1M253297d.invoke(polygon), Boolean.TRUE) : false) {
                        return;
                    }
                }
            }
            if (interfaceC80182j0 instanceof C80202q) {
                Function1<Polygon, Unit> function1M253434m = ((C80202q) interfaceC80182j0).m253434m();
                if (function1M253434m != null ? Intrinsics.m123810e(function1M253434m.invoke(polygon), Boolean.TRUE) : false) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachClickListeners$lambda$17(MapApplier this$0, Polyline polyline) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(polyline, "polyline");
        for (InterfaceC80182j0 interfaceC80182j0 : this$0.decorations) {
            if (interfaceC80182j0 instanceof C80158c2) {
                C80158c2 c80158c2 = (C80158c2) interfaceC80182j0;
                if (Intrinsics.m123810e(c80158c2.getPolyline(), polyline)) {
                    Function1<Polyline, Unit> function1M253302d = c80158c2.m253302d();
                    if (function1M253302d != null ? Intrinsics.m123810e(function1M253302d.invoke(polyline), Boolean.TRUE) : false) {
                        return;
                    }
                }
            }
            if (interfaceC80182j0 instanceof C80202q) {
                Function1<Polyline, Unit> function1M253435n = ((C80202q) interfaceC80182j0).m253435n();
                if (function1M253435n != null ? Intrinsics.m123810e(function1M253435n.invoke(polyline), Boolean.TRUE) : false) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean attachClickListeners$lambda$21(MapApplier this$0, Marker marker) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(marker, "marker");
        Iterator<T> it = this$0.decorations.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            InterfaceC80182j0 interfaceC80182j0 = (InterfaceC80182j0) it.next();
            if (interfaceC80182j0 instanceof C80228y1) {
                C80228y1 c80228y1 = (C80228y1) interfaceC80182j0;
                if (Intrinsics.m123810e(c80228y1.getMarker(), marker)) {
                    Function1<Marker, Boolean> function1M253545l = c80228y1.m253545l();
                    if (function1M253545l != null ? Intrinsics.m123810e(function1M253545l.invoke(marker), Boolean.TRUE) : false) {
                        return true;
                    }
                }
            }
            if (interfaceC80182j0 instanceof C80202q) {
                Function1<Marker, Boolean> function1M253430i = ((C80202q) interfaceC80182j0).m253430i();
                if (function1M253430i != null ? Intrinsics.m123810e(function1M253430i.invoke(marker), Boolean.TRUE) : false) {
                    return true;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachClickListeners$lambda$25(MapApplier this$0, Marker marker) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(marker, "marker");
        for (InterfaceC80182j0 interfaceC80182j0 : this$0.decorations) {
            if (interfaceC80182j0 instanceof C80228y1) {
                C80228y1 c80228y1 = (C80228y1) interfaceC80182j0;
                if (Intrinsics.m123810e(c80228y1.getMarker(), marker)) {
                    Function1<Marker, Unit> function1M253542i = c80228y1.m253542i();
                    if (function1M253542i != null ? Intrinsics.m123810e(function1M253542i.invoke(marker), Boolean.TRUE) : false) {
                        return;
                    }
                }
            }
            if (interfaceC80182j0 instanceof C80202q) {
                Function1<Marker, Unit> function1M253427f = ((C80202q) interfaceC80182j0).m253427f();
                if (function1M253427f != null ? Intrinsics.m123810e(function1M253427f.invoke(marker), Boolean.TRUE) : false) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachClickListeners$lambda$29(MapApplier this$0, Marker marker) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(marker, "marker");
        for (InterfaceC80182j0 interfaceC80182j0 : this$0.decorations) {
            if (interfaceC80182j0 instanceof C80228y1) {
                C80228y1 c80228y1 = (C80228y1) interfaceC80182j0;
                if (Intrinsics.m123810e(c80228y1.getMarker(), marker)) {
                    Function1<Marker, Unit> function1M253543j = c80228y1.m253543j();
                    if (function1M253543j != null ? Intrinsics.m123810e(function1M253543j.invoke(marker), Boolean.TRUE) : false) {
                        return;
                    }
                }
            }
            if (interfaceC80182j0 instanceof C80202q) {
                Function1<Marker, Unit> function1M253428g = ((C80202q) interfaceC80182j0).m253428g();
                if (function1M253428g != null ? Intrinsics.m123810e(function1M253428g.invoke(marker), Boolean.TRUE) : false) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachClickListeners$lambda$33(MapApplier this$0, Marker marker) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(marker, "marker");
        for (InterfaceC80182j0 interfaceC80182j0 : this$0.decorations) {
            if (interfaceC80182j0 instanceof C80228y1) {
                C80228y1 c80228y1 = (C80228y1) interfaceC80182j0;
                if (Intrinsics.m123810e(c80228y1.getMarker(), marker)) {
                    Function1<Marker, Unit> function1M253544k = c80228y1.m253544k();
                    if (function1M253544k != null ? Intrinsics.m123810e(function1M253544k.invoke(marker), Boolean.TRUE) : false) {
                        return;
                    }
                }
            }
            if (interfaceC80182j0 instanceof C80202q) {
                Function1<Marker, Unit> function1M253429h = ((C80202q) interfaceC80182j0).m253429h();
                if (function1M253429h != null ? Intrinsics.m123810e(function1M253429h.invoke(marker), Boolean.TRUE) : false) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachClickListeners$lambda$5(MapApplier this$0, Circle circle) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(circle, "circle");
        for (InterfaceC80182j0 interfaceC80182j0 : this$0.decorations) {
            if (interfaceC80182j0 instanceof C80171g) {
                C80171g c80171g = (C80171g) interfaceC80182j0;
                if (Intrinsics.m123810e(c80171g.getCircle(), circle)) {
                    Function1<Circle, Unit> function1M253341e = c80171g.m253341e();
                    if (function1M253341e != null ? Intrinsics.m123810e(function1M253341e.invoke(circle), Boolean.TRUE) : false) {
                        return;
                    }
                }
            }
            if (interfaceC80182j0 instanceof C80202q) {
                Function1<Circle, Unit> function1M253425d = ((C80202q) interfaceC80182j0).m253425d();
                if (function1M253425d != null ? Intrinsics.m123810e(function1M253425d.invoke(circle), Boolean.TRUE) : false) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachClickListeners$lambda$9(MapApplier this$0, GroundOverlay groundOverlay) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(groundOverlay, "groundOverlay");
        for (InterfaceC80182j0 interfaceC80182j0 : this$0.decorations) {
            if (interfaceC80182j0 instanceof C80196o) {
                C80196o c80196o = (C80196o) interfaceC80182j0;
                if (Intrinsics.m123810e(c80196o.getGroundOverlay(), groundOverlay)) {
                    Function1<GroundOverlay, Unit> function1M253420e = c80196o.m253420e();
                    if (function1M253420e != null ? Intrinsics.m123810e(function1M253420e.invoke(groundOverlay), Boolean.TRUE) : false) {
                        return;
                    }
                }
            }
            if (interfaceC80182j0 instanceof C80202q) {
                Function1<GroundOverlay, Unit> function1M253426e = ((C80202q) interfaceC80182j0).m253426e();
                if (function1M253426e != null ? Intrinsics.m123810e(function1M253426e.invoke(groundOverlay), Boolean.TRUE) : false) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    public final void attachClickListeners$maps_compose_release() {
        this.map.setOnCircleClickListener(new GoogleMap.OnCircleClickListener() { // from class: wp3.r
            @Override // com.google.android.gms.maps.GoogleMap.OnCircleClickListener
            public final void onCircleClick(Circle circle) {
                MapApplier.attachClickListeners$lambda$5(this.f331436a, circle);
            }
        });
        this.map.setOnGroundOverlayClickListener(new GoogleMap.OnGroundOverlayClickListener() { // from class: wp3.s
            @Override // com.google.android.gms.maps.GoogleMap.OnGroundOverlayClickListener
            public final void onGroundOverlayClick(GroundOverlay groundOverlay) {
                MapApplier.attachClickListeners$lambda$9(this.f331443a, groundOverlay);
            }
        });
        this.map.setOnPolygonClickListener(new GoogleMap.OnPolygonClickListener() { // from class: wp3.t
            @Override // com.google.android.gms.maps.GoogleMap.OnPolygonClickListener
            public final void onPolygonClick(Polygon polygon) {
                MapApplier.attachClickListeners$lambda$13(this.f331453a, polygon);
            }
        });
        this.map.setOnPolylineClickListener(new GoogleMap.OnPolylineClickListener() { // from class: wp3.u
            @Override // com.google.android.gms.maps.GoogleMap.OnPolylineClickListener
            public final void onPolylineClick(Polyline polyline) {
                MapApplier.attachClickListeners$lambda$17(this.f331466a, polyline);
            }
        });
        this.map.setOnMarkerClickListener(new GoogleMap.OnMarkerClickListener() { // from class: wp3.v
            @Override // com.google.android.gms.maps.GoogleMap.OnMarkerClickListener
            public final boolean onMarkerClick(Marker marker) {
                return MapApplier.attachClickListeners$lambda$21(this.f331469d, marker);
            }
        });
        this.map.setOnInfoWindowClickListener(new GoogleMap.OnInfoWindowClickListener() { // from class: wp3.w
            @Override // com.google.android.gms.maps.GoogleMap.OnInfoWindowClickListener
            public final void onInfoWindowClick(Marker marker) {
                MapApplier.attachClickListeners$lambda$25(this.f331472d, marker);
            }
        });
        this.map.setOnInfoWindowCloseListener(new GoogleMap.OnInfoWindowCloseListener() { // from class: wp3.x
            @Override // com.google.android.gms.maps.GoogleMap.OnInfoWindowCloseListener
            public final void onInfoWindowClose(Marker marker) {
                MapApplier.attachClickListeners$lambda$29(this.f331479a, marker);
            }
        });
        this.map.setOnInfoWindowLongClickListener(new GoogleMap.OnInfoWindowLongClickListener() { // from class: wp3.y
            @Override // com.google.android.gms.maps.GoogleMap.OnInfoWindowLongClickListener
            public final void onInfoWindowLongClick(Marker marker) {
                MapApplier.attachClickListeners$lambda$33(this.f331680a, marker);
            }
        });
        this.map.setOnMarkerDragListener(new C19448b());
        this.map.setInfoWindowAdapter(new C80178i(this.mapView, new C19447a()));
    }

    @NotNull
    public final GoogleMap getMap() {
        return this.map;
    }

    @NotNull
    public final C80148a0 getMapClickListeners() {
        return this.mapClickListeners;
    }

    @NotNull
    /* renamed from: getMapView$maps_compose_release, reason: from getter */
    public final MapView getMapView() {
        return this.mapView;
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void insertTopDown(int index, @NotNull InterfaceC80182j0 instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void move(int from, int to4, int count) {
        move(this.decorations, from, to4, count);
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public /* bridge */ /* synthetic */ void onBeginChanges() {
        super.onBeginChanges();
    }

    @Override // androidx.compose.runtime.AbstractApplier
    public void onClear() {
        this.map.clear();
        Iterator<T> it = this.decorations.iterator();
        while (it.hasNext()) {
            ((InterfaceC80182j0) it.next()).mo253294a();
        }
        this.decorations.clear();
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public /* bridge */ /* synthetic */ void onEndChanges() {
        super.onEndChanges();
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void remove(int index, int count) {
        for (int i14 = 0; i14 < count; i14++) {
            this.decorations.get(index + i14).mo253295b();
        }
        remove(this.decorations, index, count);
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void insertBottomUp(int index, @NotNull InterfaceC80182j0 instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.decorations.add(index, instance);
        instance.mo253296c();
    }
}
