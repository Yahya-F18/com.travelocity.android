package wp3;

import android.location.Location;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.IndoorBuilding;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PointOfInterest;
import com.google.maps.android.compose.MapApplier;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53427e;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KMutableProperty0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapClickListeners.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001aR\u0010\f\u001a\u00020\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00032\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\u001f\u0010\n\u001a\u001b\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00000\u0007¢\u0006\u0002\b\t2\u0006\u0010\u000b\u001a\u00028\u0000H\u0003¢\u0006\u0004\b\f\u0010\r\u001a1\u0010\u0010\u001a\u00020\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\u0005H\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "i", "(Landroidx/compose/runtime/a;I)V", "", "L", "Lkotlin/Function0;", "callback", "Lkotlin/Function2;", "Lcom/google/android/gms/maps/GoogleMap;", "Lkotlin/ExtensionFunctionType;", "setter", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "h", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Landroidx/compose/runtime/a;I)V", "Lwp3/z;", "factory", "g", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "maps-compose_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wp3.h0 */
/* loaded from: classes10.dex */
public final class C80176h0 {

    /* compiled from: Composables.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "T", "Ln0/e;", "E", "invoke", "()Ljava/lang/Object;", "androidx/compose/runtime/ComposablesKt$ComposeNode$1", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: wp3.h0$a */
    public static final class a extends Lambda implements Function0<C80229z<?>> {

        /* renamed from: d */
        public final /* synthetic */ Function0 f331277d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0 function0) {
            super(0);
            this.f331277d = function0;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, wp3.z<?>] */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C80229z<?> invoke() {
            return this.f331277d.invoke();
        }
    }

    /* compiled from: MapClickListeners.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "L", "Lwp3/z;", "g", "()Lwp3/z;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.h0$b */
    public static final class b extends Lambda implements Function0<C80229z<?>> {

        /* renamed from: d */
        public final /* synthetic */ MapApplier f331278d;

        /* renamed from: e */
        public final /* synthetic */ Function2<GoogleMap, L, Unit> f331279e;

        /* renamed from: f */
        public final /* synthetic */ L f331280f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(MapApplier mapApplier, Function2<? super GoogleMap, ? super L, Unit> function2, L l14) {
            super(0);
            this.f331278d = mapApplier;
            this.f331279e = function2;
            this.f331280f = l14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C80229z<?> invoke() {
            return new C80229z<>(this.f331278d.getMap(), this.f331279e, this.f331280f);
        }
    }

    /* compiled from: MapClickListeners.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.h0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Object> f331281d;

        /* renamed from: e */
        public final /* synthetic */ Function0<C80229z<?>> f331282e;

        /* renamed from: f */
        public final /* synthetic */ int f331283f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function0<? extends Object> function0, Function0<? extends C80229z<?>> function02, int i14) {
            super(2);
            this.f331281d = function0;
            this.f331282e = function02;
            this.f331283f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C80176h0.m253352g(this.f331281d, this.f331282e, interfaceC3048a, C53512x1.m167679a(this.f331283f | 1));
        }
    }

    /* compiled from: MapClickListeners.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.h0$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function2<GoogleMap, GoogleMap.OnMyLocationButtonClickListener, Unit> {

        /* renamed from: d */
        public static final d f331284d = new d();

        public d() {
            super(2, GoogleMap.class, "setOnMyLocationButtonClickListener", "setOnMyLocationButtonClickListener(Lcom/google/android/gms/maps/GoogleMap$OnMyLocationButtonClickListener;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(GoogleMap googleMap, GoogleMap.OnMyLocationButtonClickListener onMyLocationButtonClickListener) {
            m253363r(googleMap, onMyLocationButtonClickListener);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m253363r(@NotNull GoogleMap p04, GoogleMap.OnMyLocationButtonClickListener onMyLocationButtonClickListener) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            p04.setOnMyLocationButtonClickListener(onMyLocationButtonClickListener);
        }
    }

    /* compiled from: MapClickListeners.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.h0$f */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function2<GoogleMap, GoogleMap.OnMyLocationClickListener, Unit> {

        /* renamed from: d */
        public static final f f331285d = new f();

        public f() {
            super(2, GoogleMap.class, "setOnMyLocationClickListener", "setOnMyLocationClickListener(Lcom/google/android/gms/maps/GoogleMap$OnMyLocationClickListener;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(GoogleMap googleMap, GoogleMap.OnMyLocationClickListener onMyLocationClickListener) {
            m253364r(googleMap, onMyLocationClickListener);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m253364r(@NotNull GoogleMap p04, GoogleMap.OnMyLocationClickListener onMyLocationClickListener) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            p04.setOnMyLocationClickListener(onMyLocationClickListener);
        }
    }

    /* compiled from: MapClickListeners.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.h0$h */
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function2<GoogleMap, GoogleMap.OnPoiClickListener, Unit> {

        /* renamed from: d */
        public static final h f331286d = new h();

        public h() {
            super(2, GoogleMap.class, "setOnPoiClickListener", "setOnPoiClickListener(Lcom/google/android/gms/maps/GoogleMap$OnPoiClickListener;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(GoogleMap googleMap, GoogleMap.OnPoiClickListener onPoiClickListener) {
            m253365r(googleMap, onPoiClickListener);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m253365r(@NotNull GoogleMap p04, GoogleMap.OnPoiClickListener onPoiClickListener) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            p04.setOnPoiClickListener(onPoiClickListener);
        }
    }

    /* compiled from: MapClickListeners.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.h0$j */
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function2<GoogleMap, GoogleMap.OnIndoorStateChangeListener, Unit> {

        /* renamed from: d */
        public static final j f331287d = new j();

        public j() {
            super(2, GoogleMap.class, "setOnIndoorStateChangeListener", "setOnIndoorStateChangeListener(Lcom/google/android/gms/maps/GoogleMap$OnIndoorStateChangeListener;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(GoogleMap googleMap, GoogleMap.OnIndoorStateChangeListener onIndoorStateChangeListener) {
            m253366r(googleMap, onIndoorStateChangeListener);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m253366r(@NotNull GoogleMap p04, GoogleMap.OnIndoorStateChangeListener onIndoorStateChangeListener) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            p04.setOnIndoorStateChangeListener(onIndoorStateChangeListener);
        }
    }

    /* compiled from: MapClickListeners.kt */
    @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"wp3/h0$k", "Lcom/google/android/gms/maps/GoogleMap$OnIndoorStateChangeListener;", "", "onIndoorBuildingFocused", "()V", "Lcom/google/android/gms/maps/model/IndoorBuilding;", "building", "onIndoorLevelActivated", "(Lcom/google/android/gms/maps/model/IndoorBuilding;)V", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.h0$k */
    public static final class k implements GoogleMap.OnIndoorStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ KMutableProperty0<InterfaceC80199p> f331288a;

        public k(KMutableProperty0<InterfaceC80199p> kMutableProperty0) {
            this.f331288a = kMutableProperty0;
        }

        @Override // com.google.android.gms.maps.GoogleMap.OnIndoorStateChangeListener
        public void onIndoorBuildingFocused() {
            this.f331288a.invoke().onIndoorBuildingFocused();
        }

        @Override // com.google.android.gms.maps.GoogleMap.OnIndoorStateChangeListener
        public void onIndoorLevelActivated(@NotNull IndoorBuilding building) {
            Intrinsics.checkNotNullParameter(building, "building");
            this.f331288a.invoke().onIndoorLevelActivated(building);
        }
    }

    /* compiled from: MapClickListeners.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.h0$m */
    public /* synthetic */ class m extends FunctionReferenceImpl implements Function2<GoogleMap, GoogleMap.OnMapClickListener, Unit> {

        /* renamed from: d */
        public static final m f331289d = new m();

        public m() {
            super(2, GoogleMap.class, "setOnMapClickListener", "setOnMapClickListener(Lcom/google/android/gms/maps/GoogleMap$OnMapClickListener;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(GoogleMap googleMap, GoogleMap.OnMapClickListener onMapClickListener) {
            m253367r(googleMap, onMapClickListener);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m253367r(@NotNull GoogleMap p04, GoogleMap.OnMapClickListener onMapClickListener) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            p04.setOnMapClickListener(onMapClickListener);
        }
    }

    /* compiled from: MapClickListeners.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.h0$o */
    public /* synthetic */ class o extends FunctionReferenceImpl implements Function2<GoogleMap, GoogleMap.OnMapLongClickListener, Unit> {

        /* renamed from: d */
        public static final o f331290d = new o();

        public o() {
            super(2, GoogleMap.class, "setOnMapLongClickListener", "setOnMapLongClickListener(Lcom/google/android/gms/maps/GoogleMap$OnMapLongClickListener;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(GoogleMap googleMap, GoogleMap.OnMapLongClickListener onMapLongClickListener) {
            m253368r(googleMap, onMapLongClickListener);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m253368r(@NotNull GoogleMap p04, GoogleMap.OnMapLongClickListener onMapLongClickListener) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            p04.setOnMapLongClickListener(onMapLongClickListener);
        }
    }

    /* compiled from: MapClickListeners.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.h0$q */
    public /* synthetic */ class q extends FunctionReferenceImpl implements Function2<GoogleMap, GoogleMap.OnMapLoadedCallback, Unit> {

        /* renamed from: d */
        public static final q f331291d = new q();

        public q() {
            super(2, GoogleMap.class, "setOnMapLoadedCallback", "setOnMapLoadedCallback(Lcom/google/android/gms/maps/GoogleMap$OnMapLoadedCallback;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(GoogleMap googleMap, GoogleMap.OnMapLoadedCallback onMapLoadedCallback) {
            m253369r(googleMap, onMapLoadedCallback);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m253369r(@NotNull GoogleMap p04, GoogleMap.OnMapLoadedCallback onMapLoadedCallback) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            p04.setOnMapLoadedCallback(onMapLoadedCallback);
        }
    }

    /* compiled from: MapClickListeners.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.h0$s */
    public static final class s extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f331292d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(int i14) {
            super(2);
            this.f331292d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C80176h0.m253354i(interfaceC3048a, C53512x1.m167679a(this.f331292d | 1));
        }
    }

    /* renamed from: g */
    public static final void m253352g(Function0<? extends Object> function0, Function0<? extends C80229z<?>> function02, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1042600347);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1042600347, i15, -1, "com.google.maps.android.compose.MapClickListenerComposeNode (MapClickListeners.kt:187)");
            }
            if (function0.invoke() != null) {
                interfaceC3048aMo12172C.mo12197N(1886828752);
                if (!(interfaceC3048aMo12172C.mo12178E() instanceof MapApplier)) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12183G();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(new a(function02));
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                C53451i3.m167455a(interfaceC3048aMo12172C);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12221Z();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(function0, function02, i14));
        }
    }

    /* renamed from: h */
    public static final <L> void m253353h(Function0<? extends Object> function0, Function2<? super GoogleMap, ? super L, Unit> function2, L l14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-649632125);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-649632125, i14, -1, "com.google.maps.android.compose.MapClickListenerComposeNode (MapClickListeners.kt:176)");
        }
        InterfaceC53427e<?> interfaceC53427eMo12178E = interfaceC3048a.mo12178E();
        Intrinsics.m123813h(interfaceC53427eMo12178E, "null cannot be cast to non-null type com.google.maps.android.compose.MapApplier");
        m253352g(function0, new b((MapApplier) interfaceC53427eMo12178E, function2, l14), interfaceC3048a, i14 & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
    }

    /* renamed from: i */
    public static final void m253354i(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1792062778);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1792062778, i14, -1, "com.google.maps.android.compose.MapClickListenerUpdater (MapClickListeners.kt:88)");
            }
            InterfaceC53427e<?> interfaceC53427eMo12178E = interfaceC3048aMo12172C.mo12178E();
            Intrinsics.m123813h(interfaceC53427eMo12178E, "null cannot be cast to non-null type com.google.maps.android.compose.MapApplier");
            C80148a0 mapClickListeners = ((MapApplier) interfaceC53427eMo12178E).getMapClickListeners();
            interfaceC3048aMo12172C.mo12197N(-918933839);
            MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(mapClickListeners) { // from class: wp3.h0.i
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((C80148a0) this.receiver).m253228a();
                }
            };
            m253353h(mutablePropertyReference0Impl, j.f331287d, new k(mutablePropertyReference0Impl), interfaceC3048aMo12172C, 8);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12197N(-918933301);
            final MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(mapClickListeners) { // from class: wp3.h0.l
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((C80148a0) this.receiver).m253229b();
                }
            };
            m253353h(mutablePropertyReference0Impl2, m.f331289d, new GoogleMap.OnMapClickListener() { // from class: wp3.b0
                @Override // com.google.android.gms.maps.GoogleMap.OnMapClickListener
                public final void onMapClick(LatLng latLng) {
                    C80176h0.m253357l(mutablePropertyReference0Impl2, latLng);
                }
            }, interfaceC3048aMo12172C, 520);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12197N(-918933054);
            final MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(mapClickListeners) { // from class: wp3.h0.n
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((C80148a0) this.receiver).m253231d();
                }
            };
            m253353h(mutablePropertyReference0Impl3, o.f331290d, new GoogleMap.OnMapLongClickListener() { // from class: wp3.c0
                @Override // com.google.android.gms.maps.GoogleMap.OnMapLongClickListener
                public final void onMapLongClick(LatLng latLng) {
                    C80176h0.m253358m(mutablePropertyReference0Impl3, latLng);
                }
            }, interfaceC3048aMo12172C, 520);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12197N(-918932802);
            final MutablePropertyReference0Impl mutablePropertyReference0Impl4 = new MutablePropertyReference0Impl(mapClickListeners) { // from class: wp3.h0.p
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((C80148a0) this.receiver).m253230c();
                }
            };
            m253353h(mutablePropertyReference0Impl4, q.f331291d, new GoogleMap.OnMapLoadedCallback() { // from class: wp3.d0
                @Override // com.google.android.gms.maps.GoogleMap.OnMapLoadedCallback
                public final void onMapLoaded() {
                    C80176h0.m253359n(mutablePropertyReference0Impl4);
                }
            }, interfaceC3048aMo12172C, 520);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12197N(-918932546);
            final MutablePropertyReference0Impl mutablePropertyReference0Impl5 = new MutablePropertyReference0Impl(mapClickListeners) { // from class: wp3.h0.r
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((C80148a0) this.receiver).m253232e();
                }
            };
            m253353h(mutablePropertyReference0Impl5, d.f331284d, new GoogleMap.OnMyLocationButtonClickListener() { // from class: wp3.e0
                @Override // com.google.android.gms.maps.GoogleMap.OnMyLocationButtonClickListener
                public final boolean onMyLocationButtonClick() {
                    return C80176h0.m253360o(mutablePropertyReference0Impl5);
                }
            }, interfaceC3048aMo12172C, 520);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12197N(-918932263);
            final MutablePropertyReference0Impl mutablePropertyReference0Impl6 = new MutablePropertyReference0Impl(mapClickListeners) { // from class: wp3.h0.e
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((C80148a0) this.receiver).m253233f();
                }
            };
            m253353h(mutablePropertyReference0Impl6, f.f331285d, new GoogleMap.OnMyLocationClickListener() { // from class: wp3.f0
                @Override // com.google.android.gms.maps.GoogleMap.OnMyLocationClickListener
                public final void onMyLocationClick(Location location) {
                    C80176h0.m253355j(mutablePropertyReference0Impl6, location);
                }
            }, interfaceC3048aMo12172C, 520);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12197N(-918932006);
            final MutablePropertyReference0Impl mutablePropertyReference0Impl7 = new MutablePropertyReference0Impl(mapClickListeners) { // from class: wp3.h0.g
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((C80148a0) this.receiver).m253234g();
                }
            };
            m253353h(mutablePropertyReference0Impl7, h.f331286d, new GoogleMap.OnPoiClickListener() { // from class: wp3.g0
                @Override // com.google.android.gms.maps.GoogleMap.OnPoiClickListener
                public final void onPoiClick(PointOfInterest pointOfInterest) {
                    C80176h0.m253356k(mutablePropertyReference0Impl7, pointOfInterest);
                }
            }, interfaceC3048aMo12172C, 520);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new s(i14));
        }
    }

    /* renamed from: j */
    public static final void m253355j(KMutableProperty0 callback, Location it) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) callback.invoke();
        if (function1 != null) {
            function1.invoke(it);
        }
    }

    /* renamed from: k */
    public static final void m253356k(KMutableProperty0 callback, PointOfInterest it) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) callback.invoke();
        if (function1 != null) {
            function1.invoke(it);
        }
    }

    /* renamed from: l */
    public static final void m253357l(KMutableProperty0 callback, LatLng it) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) callback.invoke();
        if (function1 != null) {
            function1.invoke(it);
        }
    }

    /* renamed from: m */
    public static final void m253358m(KMutableProperty0 callback, LatLng it) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) callback.invoke();
        if (function1 != null) {
            function1.invoke(it);
        }
    }

    /* renamed from: n */
    public static final void m253359n(KMutableProperty0 callback) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Function0 function0 = (Function0) callback.invoke();
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: o */
    public static final boolean m253360o(KMutableProperty0 callback) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Function0 function0 = (Function0) callback.invoke();
        if (function0 != null) {
            return ((Boolean) function0.invoke()).booleanValue();
        }
        return false;
    }
}
