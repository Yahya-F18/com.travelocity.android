package wp3;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.location.Location;
import android.os.Bundle;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.LocationSource;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PointOfInterest;
import com.google.maps.android.compose.MapApplier;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53470n;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53427e;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53462l;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: GoogleMap.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0091\u0002\u0010!\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\b2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b2\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00150\bH\u0007¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010%\u001a\u00020\u00152\u0006\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b%\u0010&\u001a!\u0010+\u001a\u00020**\u00020#2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010.\u001a\u00020-*\u00020#H\u0002¢\u0006\u0004\b.\u0010/*\u0016\u00100\"\b\u0012\u0004\u0012\u00020\u00150\b2\b\u0012\u0004\u0012\u00020\u00150\b¨\u0006:²\u0006\u000e\u00101\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u00102\u001a\u0004\u0018\u00010\r8\nX\u008a\u0084\u0002²\u0006\f\u00103\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u00104\u001a\u00020\u001e8\nX\u008a\u0084\u0002²\u0006\f\u00105\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\f\u00106\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u0012\u00107\u001a\b\u0012\u0004\u0012\u00020\u00150\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\f\u00108\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\f\u00109\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, m122960d2 = {"", "mergeDescendants", "Landroidx/compose/ui/Modifier;", "modifier", "Lwp3/b;", "cameraPositionState", "", "contentDescription", "Lkotlin/Function0;", "Lcom/google/android/gms/maps/GoogleMapOptions;", "googleMapOptionsFactory", "Lwp3/l0;", "properties", "Lcom/google/android/gms/maps/LocationSource;", "locationSource", "Lwp3/t0;", "uiSettings", "Lwp3/p;", "indoorStateChangeListener", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/LatLng;", "", "onMapClick", "onMapLongClick", "onMapLoaded", "onMyLocationButtonClick", "Landroid/location/Location;", "onMyLocationClick", "Lcom/google/android/gms/maps/model/PointOfInterest;", "onPOIClick", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "content", "b", "(ZLandroidx/compose/ui/Modifier;Lwp3/b;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lwp3/l0;Lcom/google/android/gms/maps/LocationSource;Lwp3/t0;Lwp3/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/layout/f1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "Lcom/google/android/gms/maps/MapView;", "mapView", "j", "(Lcom/google/android/gms/maps/MapView;Landroidx/compose/runtime/a;I)V", "Ln0/i1;", "Landroidx/lifecycle/q$a;", "previousState", "Landroidx/lifecycle/u;", Defaults.ABLY_VERSION_PARAM, "(Lcom/google/android/gms/maps/MapView;Ln0/i1;)Landroidx/lifecycle/u;", "Landroid/content/ComponentCallbacks;", "u", "(Lcom/google/android/gms/maps/MapView;)Landroid/content/ComponentCallbacks;", "GoogleMapFactory", "currentContentDescription", "currentLocationSource", "currentCameraPositionState", "currentContentPadding", "currentUiSettings", "currentMapProperties", "currentContent", "mapProperties", "mapVisible", "maps-compose_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wp3.m */
/* loaded from: classes10.dex */
public final class C80190m {

    /* compiled from: GoogleMap.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.m$a */
    public static final class a extends Lambda implements Function0<GoogleMapOptions> {

        /* renamed from: d */
        public static final a f331330d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final GoogleMapOptions invoke() {
            return new GoogleMapOptions();
        }
    }

    /* compiled from: GoogleMap.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.m$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f331331d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f331332e;

        /* renamed from: f */
        public final /* synthetic */ C80151b f331333f;

        /* renamed from: g */
        public final /* synthetic */ String f331334g;

        /* renamed from: h */
        public final /* synthetic */ Function0<GoogleMapOptions> f331335h;

        /* renamed from: i */
        public final /* synthetic */ MapProperties f331336i;

        /* renamed from: j */
        public final /* synthetic */ LocationSource f331337j;

        /* renamed from: k */
        public final /* synthetic */ MapUiSettings f331338k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC80199p f331339l;

        /* renamed from: m */
        public final /* synthetic */ Function1<LatLng, Unit> f331340m;

        /* renamed from: n */
        public final /* synthetic */ Function1<LatLng, Unit> f331341n;

        /* renamed from: o */
        public final /* synthetic */ Function0<Unit> f331342o;

        /* renamed from: p */
        public final /* synthetic */ Function0<Boolean> f331343p;

        /* renamed from: q */
        public final /* synthetic */ Function1<Location, Unit> f331344q;

        /* renamed from: r */
        public final /* synthetic */ Function1<PointOfInterest, Unit> f331345r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC2006f1 f331346s;

        /* renamed from: t */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f331347t;

        /* renamed from: u */
        public final /* synthetic */ int f331348u;

        /* renamed from: v */
        public final /* synthetic */ int f331349v;

        /* renamed from: w */
        public final /* synthetic */ int f331350w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(boolean z14, Modifier modifier, C80151b c80151b, String str, Function0<GoogleMapOptions> function0, MapProperties mapProperties, LocationSource locationSource, MapUiSettings mapUiSettings, InterfaceC80199p interfaceC80199p, Function1<? super LatLng, Unit> function1, Function1<? super LatLng, Unit> function12, Function0<Unit> function02, Function0<Boolean> function03, Function1<? super Location, Unit> function13, Function1<? super PointOfInterest, Unit> function14, InterfaceC2006f1 interfaceC2006f1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f331331d = z14;
            this.f331332e = modifier;
            this.f331333f = c80151b;
            this.f331334g = str;
            this.f331335h = function0;
            this.f331336i = mapProperties;
            this.f331337j = locationSource;
            this.f331338k = mapUiSettings;
            this.f331339l = interfaceC80199p;
            this.f331340m = function1;
            this.f331341n = function12;
            this.f331342o = function02;
            this.f331343p = function03;
            this.f331344q = function13;
            this.f331345r = function14;
            this.f331346s = interfaceC2006f1;
            this.f331347t = function2;
            this.f331348u = i14;
            this.f331349v = i15;
            this.f331350w = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C80190m.m253390b(this.f331331d, this.f331332e, this.f331333f, this.f331334g, this.f331335h, this.f331336i, this.f331337j, this.f331338k, this.f331339l, this.f331340m, this.f331341n, this.f331342o, this.f331343p, this.f331344q, this.f331345r, this.f331346s, this.f331347t, interfaceC3048a, C53512x1.m167679a(this.f331348u | 1), C53512x1.m167679a(this.f331349v), this.f331350w);
        }
    }

    /* compiled from: GoogleMap.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/content/Context;", "it", "Lcom/google/android/gms/maps/MapView;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Lcom/google/android/gms/maps/MapView;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.m$c */
    public static final class c extends Lambda implements Function1<Context, MapView> {

        /* renamed from: d */
        public final /* synthetic */ MapView f331351d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MapView mapView) {
            super(1);
            this.f331351d = mapView;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MapView invoke(@NotNull Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return this.f331351d;
        }
    }

    /* compiled from: GoogleMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.google.maps.android.compose.GoogleMapKt$GoogleMap$4", m123675f = "GoogleMap.kt", m123676l = {277, 289}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: wp3.m$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f331352d;

        /* renamed from: e */
        public Object f331353e;

        /* renamed from: f */
        public Object f331354f;

        /* renamed from: g */
        public Object f331355g;

        /* renamed from: h */
        public Object f331356h;

        /* renamed from: i */
        public Object f331357i;

        /* renamed from: j */
        public int f331358j;

        /* renamed from: k */
        public final /* synthetic */ MapView f331359k;

        /* renamed from: l */
        public final /* synthetic */ AbstractC3050c f331360l;

        /* renamed from: m */
        public final /* synthetic */ C80148a0 f331361m;

        /* renamed from: n */
        public final /* synthetic */ boolean f331362n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53426d3<String> f331363o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53426d3<C80151b> f331364p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53426d3<InterfaceC2006f1> f331365q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53426d3<LocationSource> f331366r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC53426d3<MapProperties> f331367s;

        /* renamed from: t */
        public final /* synthetic */ InterfaceC53426d3<MapUiSettings> f331368t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC53426d3<Function2<InterfaceC3048a, Integer, Unit>> f331369u;

        /* compiled from: GoogleMap.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: wp3.m$d$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ boolean f331370d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53426d3<String> f331371e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53426d3<C80151b> f331372f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53426d3<InterfaceC2006f1> f331373g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53426d3<LocationSource> f331374h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53426d3<MapProperties> f331375i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC53426d3<MapUiSettings> f331376j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC53426d3<Function2<InterfaceC3048a, Integer, Unit>> f331377k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(boolean z14, InterfaceC53426d3<String> interfaceC53426d3, InterfaceC53426d3<C80151b> interfaceC53426d32, InterfaceC53426d3<? extends InterfaceC2006f1> interfaceC53426d33, InterfaceC53426d3<? extends LocationSource> interfaceC53426d34, InterfaceC53426d3<MapProperties> interfaceC53426d35, InterfaceC53426d3<MapUiSettings> interfaceC53426d36, InterfaceC53426d3<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> interfaceC53426d37) {
                super(2);
                this.f331370d = z14;
                this.f331371e = interfaceC53426d3;
                this.f331372f = interfaceC53426d32;
                this.f331373g = interfaceC53426d33;
                this.f331374h = interfaceC53426d34;
                this.f331375i = interfaceC53426d35;
                this.f331376j = interfaceC53426d36;
                this.f331377k = interfaceC53426d37;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1029672939, i14, -1, "com.google.maps.android.compose.GoogleMap.<anonymous>.<anonymous>.<anonymous> (GoogleMap.kt:128)");
                }
                boolean z14 = this.f331370d;
                String strM253391c = C80190m.m253391c(this.f331371e);
                C80151b c80151bM253393e = C80190m.m253393e(this.f331372f);
                InterfaceC2006f1 interfaceC2006f1M253394f = C80190m.m253394f(this.f331373g);
                LocationSource locationSourceM253392d = C80190m.m253392d(this.f331374h);
                MapProperties mapPropertiesM253396h = C80190m.m253396h(this.f331375i);
                MapUiSettings mapUiSettingsM253395g = C80190m.m253395g(this.f331376j);
                interfaceC3048a.mo12197N(1782787885);
                InterfaceC53427e<?> interfaceC53427eMo12178E = interfaceC3048a.mo12178E();
                Intrinsics.m123813h(interfaceC53427eMo12178E, "null cannot be cast to non-null type com.google.maps.android.compose.MapApplier");
                GoogleMap map = ((MapApplier) interfaceC53427eMo12178E).getMap();
                InterfaceC53427e<?> interfaceC53427eMo12178E2 = interfaceC3048a.mo12178E();
                Intrinsics.m123813h(interfaceC53427eMo12178E2, "null cannot be cast to non-null type com.google.maps.android.compose.MapApplier");
                MapView mapView$maps_compose_release = ((MapApplier) interfaceC53427eMo12178E2).getMapView();
                if (z14) {
                    mapView$maps_compose_release.setImportantForAccessibility(4);
                }
                InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
                EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m());
                C80221w0 c80221w0 = new C80221w0(map, c80151bM253393e, strM253391c, interfaceC42755d, enumC42771t);
                interfaceC3048a.mo12197N(1886828752);
                if (!(interfaceC3048a.mo12178E() instanceof MapApplier)) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12183G();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(new C80218v0(c80221w0));
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167458d(interfaceC3048aM167455a, interfaceC42755d, C80177h1.f331293d);
                C53451i3.m167458d(interfaceC3048aM167455a, enumC42771t, C80198o1.f331420d);
                C53451i3.m167458d(interfaceC3048aM167455a, strM253391c, C80201p1.f331422d);
                C53451i3.m167457c(interfaceC3048aM167455a, locationSourceM253392d, new C80204q1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Boolean.valueOf(mapPropertiesM253396h.getIsBuildingEnabled()), new C80207r1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Boolean.valueOf(mapPropertiesM253396h.getIsIndoorEnabled()), new C80210s1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Boolean.valueOf(mapPropertiesM253396h.getIsMyLocationEnabled()), new C80213t1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Boolean.valueOf(mapPropertiesM253396h.getIsTrafficEnabled()), new C80216u1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, mapPropertiesM253396h.getLatLngBoundsForCameraTarget(), new C80219v1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, mapPropertiesM253396h.getMapStyleOptions(), new C80224x0(map));
                C53451i3.m167457c(interfaceC3048aM167455a, mapPropertiesM253396h.getMapType(), new C80227y0(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Float.valueOf(mapPropertiesM253396h.getMaxZoomPreference()), new C80230z0(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Float.valueOf(mapPropertiesM253396h.getMinZoomPreference()), new C80149a1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC2006f1M253394f, new C80153b1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Boolean.valueOf(mapUiSettingsM253395g.getCompassEnabled()), new C80157c1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Boolean.valueOf(mapUiSettingsM253395g.getIndoorLevelPickerEnabled()), new C80161d1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Boolean.valueOf(mapUiSettingsM253395g.getMapToolbarEnabled()), new C80165e1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Boolean.valueOf(mapUiSettingsM253395g.getMyLocationButtonEnabled()), new C80169f1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Boolean.valueOf(mapUiSettingsM253395g.getRotationGesturesEnabled()), new C80173g1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Boolean.valueOf(mapUiSettingsM253395g.getScrollGesturesEnabled()), new C80180i1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Boolean.valueOf(mapUiSettingsM253395g.getScrollGesturesEnabledDuringRotateOrZoom()), new C80183j1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Boolean.valueOf(mapUiSettingsM253395g.getTiltGesturesEnabled()), new C80186k1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Boolean.valueOf(mapUiSettingsM253395g.getZoomControlsEnabled()), new C80189l1(map));
                C53451i3.m167457c(interfaceC3048aM167455a, Boolean.valueOf(mapUiSettingsM253395g.getZoomGesturesEnabled()), new C80192m1(map));
                C53451i3.m167458d(interfaceC3048aM167455a, c80151bM253393e, C80195n1.f331416d);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                C80176h0.m253354i(interfaceC3048a, 0);
                C53482q.m167585a(C80155c.m253300a().m167645d(C80190m.m253393e(this.f331372f)), C80190m.m253397i(this.f331377k), interfaceC3048a, C53504v1.f214261i);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(MapView mapView, AbstractC3050c abstractC3050c, C80148a0 c80148a0, boolean z14, InterfaceC53426d3<String> interfaceC53426d3, InterfaceC53426d3<C80151b> interfaceC53426d32, InterfaceC53426d3<? extends InterfaceC2006f1> interfaceC53426d33, InterfaceC53426d3<? extends LocationSource> interfaceC53426d34, InterfaceC53426d3<MapProperties> interfaceC53426d35, InterfaceC53426d3<MapUiSettings> interfaceC53426d36, InterfaceC53426d3<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> interfaceC53426d37, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f331359k = mapView;
            this.f331360l = abstractC3050c;
            this.f331361m = c80148a0;
            this.f331362n = z14;
            this.f331363o = interfaceC53426d3;
            this.f331364p = interfaceC53426d32;
            this.f331365q = interfaceC53426d33;
            this.f331366r = interfaceC53426d34;
            this.f331367s = interfaceC53426d35;
            this.f331368t = interfaceC53426d36;
            this.f331369u = interfaceC53426d37;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new d(this.f331359k, this.f331360l, this.f331361m, this.f331362n, this.f331363o, this.f331364p, this.f331365q, this.f331366r, this.f331367s, this.f331368t, this.f331369u, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objM123661b;
            MapView mapView;
            Function2<? super InterfaceC3048a, ? super Integer, Unit> function2;
            AbstractC3050c abstractC3050c;
            C80148a0 c80148a0;
            InterfaceC53462l interfaceC53462lM167561a;
            InterfaceC53462l interfaceC53462l;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f331358j;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    MapView mapView2 = this.f331359k;
                    AbstractC3050c abstractC3050c2 = this.f331360l;
                    C80148a0 c80148a02 = this.f331361m;
                    InterfaceC76973a interfaceC76973aM241306c = C76975c.m241306c(-1029672939, true, new a(this.f331362n, this.f331363o, this.f331364p, this.f331365q, this.f331366r, this.f331367s, this.f331368t, this.f331369u));
                    this.f331352d = abstractC3050c2;
                    this.f331353e = c80148a02;
                    this.f331354f = mapView2;
                    this.f331355g = interfaceC76973aM241306c;
                    this.f331356h = this;
                    this.f331357i = mapView2;
                    this.f331358j = 1;
                    SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.m123666d(this));
                    mapView2.getMapAsync(new C80193n(safeContinuation));
                    objM123661b = safeContinuation.m123661b();
                    if (objM123661b == C23268a.m68194g()) {
                        DebugProbesKt.c(this);
                    }
                    if (objM123661b != objM68194g) {
                        mapView = mapView2;
                        function2 = interfaceC76973aM241306c;
                        abstractC3050c = abstractC3050c2;
                        c80148a0 = c80148a02;
                    }
                    return objM68194g;
                }
                if (i14 != 1) {
                    if (i14 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC53462l = (InterfaceC53462l) this.f331352d;
                    try {
                        ResultKt.m122984b(obj);
                        throw new KotlinNothingValueException();
                    } catch (Throwable th4) {
                        th = th4;
                        interfaceC53462l.dispose();
                        throw th;
                    }
                }
                function2 = (Function2) this.f331355g;
                MapView mapView3 = (MapView) this.f331354f;
                C80148a0 c80148a03 = (C80148a0) this.f331353e;
                AbstractC3050c abstractC3050c3 = (AbstractC3050c) this.f331352d;
                ResultKt.m122984b(obj);
                abstractC3050c = abstractC3050c3;
                c80148a0 = c80148a03;
                mapView = mapView3;
                objM123661b = obj;
                this.f331352d = interfaceC53462lM167561a;
                this.f331353e = null;
                this.f331354f = null;
                this.f331355g = null;
                this.f331356h = null;
                this.f331357i = null;
                this.f331358j = 2;
                if (C84143y0.m264759a(this) != objM68194g) {
                    interfaceC53462l = interfaceC53462lM167561a;
                    throw new KotlinNothingValueException();
                }
                return objM68194g;
            } catch (Throwable th5) {
                th = th5;
                interfaceC53462l = interfaceC53462lM167561a;
                interfaceC53462l.dispose();
                throw th;
            }
            interfaceC53462lM167561a = C53470n.m167561a(new MapApplier((GoogleMap) objM123661b, mapView, c80148a0), abstractC3050c);
            interfaceC53462lM167561a.mo12331b(function2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: GoogleMap.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.m$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f331378d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f331379e;

        /* renamed from: f */
        public final /* synthetic */ C80151b f331380f;

        /* renamed from: g */
        public final /* synthetic */ String f331381g;

        /* renamed from: h */
        public final /* synthetic */ Function0<GoogleMapOptions> f331382h;

        /* renamed from: i */
        public final /* synthetic */ MapProperties f331383i;

        /* renamed from: j */
        public final /* synthetic */ LocationSource f331384j;

        /* renamed from: k */
        public final /* synthetic */ MapUiSettings f331385k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC80199p f331386l;

        /* renamed from: m */
        public final /* synthetic */ Function1<LatLng, Unit> f331387m;

        /* renamed from: n */
        public final /* synthetic */ Function1<LatLng, Unit> f331388n;

        /* renamed from: o */
        public final /* synthetic */ Function0<Unit> f331389o;

        /* renamed from: p */
        public final /* synthetic */ Function0<Boolean> f331390p;

        /* renamed from: q */
        public final /* synthetic */ Function1<Location, Unit> f331391q;

        /* renamed from: r */
        public final /* synthetic */ Function1<PointOfInterest, Unit> f331392r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC2006f1 f331393s;

        /* renamed from: t */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f331394t;

        /* renamed from: u */
        public final /* synthetic */ int f331395u;

        /* renamed from: v */
        public final /* synthetic */ int f331396v;

        /* renamed from: w */
        public final /* synthetic */ int f331397w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(boolean z14, Modifier modifier, C80151b c80151b, String str, Function0<GoogleMapOptions> function0, MapProperties mapProperties, LocationSource locationSource, MapUiSettings mapUiSettings, InterfaceC80199p interfaceC80199p, Function1<? super LatLng, Unit> function1, Function1<? super LatLng, Unit> function12, Function0<Unit> function02, Function0<Boolean> function03, Function1<? super Location, Unit> function13, Function1<? super PointOfInterest, Unit> function14, InterfaceC2006f1 interfaceC2006f1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f331378d = z14;
            this.f331379e = modifier;
            this.f331380f = c80151b;
            this.f331381g = str;
            this.f331382h = function0;
            this.f331383i = mapProperties;
            this.f331384j = locationSource;
            this.f331385k = mapUiSettings;
            this.f331386l = interfaceC80199p;
            this.f331387m = function1;
            this.f331388n = function12;
            this.f331389o = function02;
            this.f331390p = function03;
            this.f331391q = function13;
            this.f331392r = function14;
            this.f331393s = interfaceC2006f1;
            this.f331394t = function2;
            this.f331395u = i14;
            this.f331396v = i15;
            this.f331397w = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C80190m.m253390b(this.f331378d, this.f331379e, this.f331380f, this.f331381g, this.f331382h, this.f331383i, this.f331384j, this.f331385k, this.f331386l, this.f331387m, this.f331388n, this.f331389o, this.f331390p, this.f331391q, this.f331392r, this.f331393s, this.f331394t, interfaceC3048a, C53512x1.m167679a(this.f331395u | 1), C53512x1.m167679a(this.f331396v), this.f331397w);
        }
    }

    /* compiled from: GoogleMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: wp3.m$f */
    public static final class f extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ MapView f331398d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<AbstractC4126q.a> f331399e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC4126q f331400f;

        /* renamed from: g */
        public final /* synthetic */ Context f331401g;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"wp3/m$f$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: wp3.m$f$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ AbstractC4126q f331402a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC4139u f331403b;

            /* renamed from: c */
            public final /* synthetic */ Context f331404c;

            /* renamed from: d */
            public final /* synthetic */ ComponentCallbacks f331405d;

            public a(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u, Context context, ComponentCallbacks componentCallbacks) {
                this.f331402a = abstractC4126q;
                this.f331403b = interfaceC4139u;
                this.f331404c = context;
                this.f331405d = componentCallbacks;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f331402a.mo18746d(this.f331403b);
                this.f331404c.unregisterComponentCallbacks(this.f331405d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(MapView mapView, InterfaceC53449i1<AbstractC4126q.a> interfaceC53449i1, AbstractC4126q abstractC4126q, Context context) {
            super(1);
            this.f331398d = mapView;
            this.f331399e = interfaceC53449i1;
            this.f331400f = abstractC4126q;
            this.f331401g = context;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            InterfaceC4139u interfaceC4139uM253410v = C80190m.m253410v(this.f331398d, this.f331399e);
            ComponentCallbacks componentCallbacksM253409u = C80190m.m253409u(this.f331398d);
            this.f331400f.mo18743a(interfaceC4139uM253410v);
            this.f331401g.registerComponentCallbacks(componentCallbacksM253409u);
            return new a(this.f331400f, interfaceC4139uM253410v, this.f331401g, componentCallbacksM253409u);
        }
    }

    /* compiled from: GoogleMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: wp3.m$g */
    public static final class g extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ MapView f331406d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"wp3/m$g$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: wp3.m$g$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ MapView f331407a;

            public a(MapView mapView) {
                this.f331407a = mapView;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f331407a.onDestroy();
                this.f331407a.removeAllViews();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(MapView mapView) {
            super(1);
            this.f331406d = mapView;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            return new a(this.f331406d);
        }
    }

    /* compiled from: GoogleMap.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.m$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ MapView f331408d;

        /* renamed from: e */
        public final /* synthetic */ int f331409e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(MapView mapView, int i14) {
            super(2);
            this.f331408d = mapView;
            this.f331409e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C80190m.m253398j(this.f331408d, interfaceC3048a, C53512x1.m167679a(this.f331409e | 1));
        }
    }

    /* compiled from: GoogleMap.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.m$i */
    public /* synthetic */ class i {

        /* renamed from: a */
        public static final /* synthetic */ int[] f331410a;

        static {
            int[] iArr = new int[AbstractC4126q.a.values().length];
            try {
                iArr[AbstractC4126q.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC4126q.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC4126q.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC4126q.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC4126q.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC4126q.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f331410a = iArr;
        }
    }

    /* compiled from: GoogleMap.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"wp3/m$j", "Landroid/content/ComponentCallbacks;", "Landroid/content/res/Configuration;", "config", "", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.m$j */
    public static final class j implements ComponentCallbacks {

        /* renamed from: d */
        public final /* synthetic */ MapView f331411d;

        public j(MapView mapView) {
            this.f331411d = mapView;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@NotNull Configuration config) {
            Intrinsics.checkNotNullParameter(config, "config");
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.f331411d.onLowMemory();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0124  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m253390b(boolean r37, androidx.compose.p019ui.Modifier r38, wp3.C80151b r39, java.lang.String r40, kotlin.jvm.functions.Function0<com.google.android.gms.maps.GoogleMapOptions> r41, wp3.MapProperties r42, com.google.android.gms.maps.LocationSource r43, wp3.MapUiSettings r44, wp3.InterfaceC80199p r45, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.LatLng, kotlin.Unit> r46, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.LatLng, kotlin.Unit> r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48, kotlin.jvm.functions.Function0<java.lang.Boolean> r49, kotlin.jvm.functions.Function1<? super android.location.Location, kotlin.Unit> r50, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.PointOfInterest, kotlin.Unit> r51, androidx.compose.foundation.layout.InterfaceC2006f1 r52, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r53, androidx.compose.runtime.InterfaceC3048a r54, int r55, int r56, int r57) {
        /*
            Method dump skipped, instructions count: 1328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wp3.C80190m.m253390b(boolean, androidx.compose.ui.Modifier, wp3.b, java.lang.String, kotlin.jvm.functions.Function0, wp3.l0, com.google.android.gms.maps.LocationSource, wp3.t0, wp3.p, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.foundation.layout.f1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final String m253391c(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: d */
    public static final LocationSource m253392d(InterfaceC53426d3<? extends LocationSource> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: e */
    public static final C80151b m253393e(InterfaceC53426d3<C80151b> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: f */
    public static final InterfaceC2006f1 m253394f(InterfaceC53426d3<? extends InterfaceC2006f1> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: g */
    public static final MapUiSettings m253395g(InterfaceC53426d3<MapUiSettings> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: h */
    public static final MapProperties m253396h(InterfaceC53426d3<MapProperties> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: i */
    public static final Function2<InterfaceC3048a, Integer, Unit> m253397i(InterfaceC53426d3<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> interfaceC53426d3) {
        return (Function2) interfaceC53426d3.getValue();
    }

    /* renamed from: j */
    public static final void m253398j(MapView mapView, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1013003870);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1013003870, i14, -1, "com.google.maps.android.compose.MapLifecycle (GoogleMap.kt:175)");
        }
        Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        AbstractC4126q lifecycle = ((InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
        interfaceC3048aMo12172C.mo12197N(-733871286);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(AbstractC4126q.a.ON_CREATE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C90423g0.m167421a(context, lifecycle, mapView, new f(mapView, (InterfaceC53449i1) objMo12199O, lifecycle, context), interfaceC3048aMo12172C, 584);
        C90423g0.m167423c(mapView, new g(mapView), interfaceC3048aMo12172C, 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(mapView, i14));
        }
    }

    /* renamed from: u */
    public static final ComponentCallbacks m253409u(MapView mapView) {
        return new j(mapView);
    }

    /* renamed from: v */
    public static final InterfaceC4139u m253410v(final MapView mapView, final InterfaceC53449i1<AbstractC4126q.a> interfaceC53449i1) {
        return new InterfaceC4139u() { // from class: wp3.l
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                C80190m.m253411w(interfaceC53449i1, mapView, interfaceC4149x, aVar);
            }
        };
    }

    /* renamed from: w */
    public static final void m253411w(InterfaceC53449i1 previousState, MapView this_lifecycleObserver, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(previousState, "$previousState");
        Intrinsics.checkNotNullParameter(this_lifecycleObserver, "$this_lifecycleObserver");
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, "event");
        event.m18750i();
        switch (i.f331410a[event.ordinal()]) {
            case 1:
                if (previousState.getValue() != AbstractC4126q.a.ON_STOP) {
                    this_lifecycleObserver.onCreate(new Bundle());
                    break;
                }
                break;
            case 2:
                this_lifecycleObserver.onStart();
                break;
            case 3:
                this_lifecycleObserver.onResume();
                break;
            case 4:
                this_lifecycleObserver.onPause();
                break;
            case 5:
                this_lifecycleObserver.onStop();
                break;
            case 6:
                break;
            default:
                throw new IllegalStateException();
        }
        previousState.setValue(event);
    }
}
