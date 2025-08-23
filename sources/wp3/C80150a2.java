package wp3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.Polygon;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.maps.android.compose.MapApplier;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Polygon.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aº\u0001\u0010\u0018\u001a\u00020\u00162\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00000\u00002\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, m122960d2 = {"", "Lcom/google/android/gms/maps/model/LatLng;", "points", "", "clickable", "Landroidx/compose/ui/graphics/Color;", "fillColor", "geodesic", "holes", "strokeColor", "", "strokeJointType", "Lcom/google/android/gms/maps/model/PatternItem;", "strokePattern", "", "strokeWidth", "", "tag", "visible", "zIndex", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Polygon;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;ZJZLjava/util/List;JILjava/util/List;FLjava/lang/Object;ZFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "maps-compose_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wp3.a2 */
/* loaded from: classes10.dex */
public final class C80150a2 {

    /* compiled from: Polygon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.a2$a */
    public static final class a extends Lambda implements Function1<Polygon, Unit> {

        /* renamed from: d */
        public static final a f331104d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m253244a(@NotNull Polygon it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Polygon polygon) {
            m253244a(polygon);
            return Unit.f159932a;
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lwp3/b2;", "g", "()Lwp3/b2;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: wp3.a2$b */
    public static final class b extends Lambda implements Function0<C80154b2> {

        /* renamed from: d */
        public final /* synthetic */ MapApplier f331105d;

        /* renamed from: e */
        public final /* synthetic */ Object f331106e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Polygon, Unit> f331107f;

        /* renamed from: g */
        public final /* synthetic */ List<LatLng> f331108g;

        /* renamed from: h */
        public final /* synthetic */ boolean f331109h;

        /* renamed from: i */
        public final /* synthetic */ long f331110i;

        /* renamed from: j */
        public final /* synthetic */ boolean f331111j;

        /* renamed from: k */
        public final /* synthetic */ List<List<LatLng>> f331112k;

        /* renamed from: l */
        public final /* synthetic */ long f331113l;

        /* renamed from: m */
        public final /* synthetic */ int f331114m;

        /* renamed from: n */
        public final /* synthetic */ List<PatternItem> f331115n;

        /* renamed from: o */
        public final /* synthetic */ float f331116o;

        /* renamed from: p */
        public final /* synthetic */ boolean f331117p;

        /* renamed from: q */
        public final /* synthetic */ float f331118q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(MapApplier mapApplier, Object obj, Function1<? super Polygon, Unit> function1, List<LatLng> list, boolean z14, long j14, boolean z15, List<? extends List<LatLng>> list2, long j15, int i14, List<? extends PatternItem> list3, float f14, boolean z16, float f15) {
            super(0);
            this.f331105d = mapApplier;
            this.f331106e = obj;
            this.f331107f = function1;
            this.f331108g = list;
            this.f331109h = z14;
            this.f331110i = j14;
            this.f331111j = z15;
            this.f331112k = list2;
            this.f331113l = j15;
            this.f331114m = i14;
            this.f331115n = list3;
            this.f331116o = f14;
            this.f331117p = z16;
            this.f331118q = f15;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C80154b2 invoke() {
            GoogleMap map;
            MapApplier mapApplier = this.f331105d;
            if (mapApplier != null && (map = mapApplier.getMap()) != null) {
                List<LatLng> list = this.f331108g;
                boolean z14 = this.f331109h;
                long j14 = this.f331110i;
                boolean z15 = this.f331111j;
                List<List<LatLng>> list2 = this.f331112k;
                long j15 = this.f331113l;
                int i14 = this.f331114m;
                List<PatternItem> list3 = this.f331115n;
                float f14 = this.f331116o;
                boolean z16 = this.f331117p;
                float f15 = this.f331118q;
                PolygonOptions polygonOptions = new PolygonOptions();
                polygonOptions.addAll(list);
                polygonOptions.clickable(z14);
                polygonOptions.fillColor(ColorKt.m279789toArgb8_81llA(j14));
                polygonOptions.geodesic(z15);
                Iterator<List<LatLng>> it = list2.iterator();
                while (it.hasNext()) {
                    polygonOptions.addHole(it.next());
                }
                polygonOptions.strokeColor(ColorKt.m279789toArgb8_81llA(j15));
                polygonOptions.strokeJointType(i14);
                polygonOptions.strokePattern(list3);
                polygonOptions.strokeWidth(f14);
                polygonOptions.visible(z16);
                polygonOptions.zIndex(f15);
                Polygon polygonAddPolygon = map.addPolygon(polygonOptions);
                Intrinsics.checkNotNullExpressionValue(polygonAddPolygon, "this.addPolygon(\n       …ons(optionsActions)\n    )");
                if (polygonAddPolygon != null) {
                    polygonAddPolygon.setTag(this.f331106e);
                    return new C80154b2(polygonAddPolygon, this.f331107f);
                }
            }
            throw new IllegalStateException("Error adding polygon");
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/b2;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/b2;F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.a2$c */
    public static final class c extends Lambda implements Function2<C80154b2, Float, Unit> {

        /* renamed from: d */
        public static final c f331119d = new c();

        public c() {
            super(2);
        }

        /* renamed from: a */
        public final void m253246a(@NotNull C80154b2 update, float f14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getPolygon().setStrokeWidth(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80154b2 c80154b2, Float f14) {
            m253246a(c80154b2, f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/b2;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/b2;Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.a2$d */
    public static final class d extends Lambda implements Function2<C80154b2, Object, Unit> {

        /* renamed from: d */
        public static final d f331120d = new d();

        public d() {
            super(2);
        }

        /* renamed from: a */
        public final void m253247a(@NotNull C80154b2 update, Object obj) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getPolygon().setTag(obj);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80154b2 c80154b2, Object obj) {
            m253247a(c80154b2, obj);
            return Unit.f159932a;
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/b2;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/b2;Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.a2$e */
    public static final class e extends Lambda implements Function2<C80154b2, Boolean, Unit> {

        /* renamed from: d */
        public static final e f331121d = new e();

        public e() {
            super(2);
        }

        /* renamed from: a */
        public final void m253248a(@NotNull C80154b2 update, boolean z14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getPolygon().setVisible(z14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80154b2 c80154b2, Boolean bool) {
            m253248a(c80154b2, bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/b2;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/b2;F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.a2$f */
    public static final class f extends Lambda implements Function2<C80154b2, Float, Unit> {

        /* renamed from: d */
        public static final f f331122d = new f();

        public f() {
            super(2);
        }

        /* renamed from: a */
        public final void m253249a(@NotNull C80154b2 update, float f14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getPolygon().setZIndex(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80154b2 c80154b2, Float f14) {
            m253249a(c80154b2, f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/b2;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Polygon;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/b2;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.a2$g */
    public static final class g extends Lambda implements Function2<C80154b2, Function1<? super Polygon, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final g f331123d = new g();

        public g() {
            super(2);
        }

        /* renamed from: a */
        public final void m253250a(@NotNull C80154b2 update, @NotNull Function1<? super Polygon, Unit> it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.m253299f(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80154b2 c80154b2, Function1<? super Polygon, ? extends Unit> function1) {
            m253250a(c80154b2, function1);
            return Unit.f159932a;
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/b2;", "", "Lcom/google/android/gms/maps/model/LatLng;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/b2;Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.a2$h */
    public static final class h extends Lambda implements Function2<C80154b2, List<? extends LatLng>, Unit> {

        /* renamed from: d */
        public static final h f331124d = new h();

        public h() {
            super(2);
        }

        /* renamed from: a */
        public final void m253251a(@NotNull C80154b2 update, @NotNull List<LatLng> it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.getPolygon().setPoints(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80154b2 c80154b2, List<? extends LatLng> list) {
            m253251a(c80154b2, list);
            return Unit.f159932a;
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/b2;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/b2;Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.a2$i */
    public static final class i extends Lambda implements Function2<C80154b2, Boolean, Unit> {

        /* renamed from: d */
        public static final i f331125d = new i();

        public i() {
            super(2);
        }

        /* renamed from: a */
        public final void m253252a(@NotNull C80154b2 update, boolean z14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getPolygon().setClickable(z14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80154b2 c80154b2, Boolean bool) {
            m253252a(c80154b2, bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/b2;", "Landroidx/compose/ui/graphics/Color;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/b2;J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.a2$j */
    public static final class j extends Lambda implements Function2<C80154b2, Color, Unit> {

        /* renamed from: d */
        public static final j f331126d = new j();

        public j() {
            super(2);
        }

        /* renamed from: a */
        public final void m253253a(@NotNull C80154b2 update, long j14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getPolygon().setFillColor(ColorKt.m279789toArgb8_81llA(j14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80154b2 c80154b2, Color color) {
            m253253a(c80154b2, color.getValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/b2;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/b2;Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.a2$k */
    public static final class k extends Lambda implements Function2<C80154b2, Boolean, Unit> {

        /* renamed from: d */
        public static final k f331127d = new k();

        public k() {
            super(2);
        }

        /* renamed from: a */
        public final void m253254a(@NotNull C80154b2 update, boolean z14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getPolygon().setGeodesic(z14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80154b2 c80154b2, Boolean bool) {
            m253254a(c80154b2, bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/b2;", "", "Lcom/google/android/gms/maps/model/LatLng;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/b2;Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.a2$l */
    public static final class l extends Lambda implements Function2<C80154b2, List<? extends List<? extends LatLng>>, Unit> {

        /* renamed from: d */
        public static final l f331128d = new l();

        public l() {
            super(2);
        }

        /* renamed from: a */
        public final void m253255a(@NotNull C80154b2 update, @NotNull List<? extends List<LatLng>> it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.getPolygon().setHoles(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80154b2 c80154b2, List<? extends List<? extends LatLng>> list) {
            m253255a(c80154b2, list);
            return Unit.f159932a;
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/b2;", "Landroidx/compose/ui/graphics/Color;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/b2;J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.a2$m */
    public static final class m extends Lambda implements Function2<C80154b2, Color, Unit> {

        /* renamed from: d */
        public static final m f331129d = new m();

        public m() {
            super(2);
        }

        /* renamed from: a */
        public final void m253256a(@NotNull C80154b2 update, long j14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getPolygon().setStrokeColor(ColorKt.m279789toArgb8_81llA(j14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80154b2 c80154b2, Color color) {
            m253256a(c80154b2, color.getValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/b2;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/b2;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.a2$n */
    public static final class n extends Lambda implements Function2<C80154b2, Integer, Unit> {

        /* renamed from: d */
        public static final n f331130d = new n();

        public n() {
            super(2);
        }

        /* renamed from: a */
        public final void m253257a(@NotNull C80154b2 update, int i14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getPolygon().setStrokeJointType(i14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80154b2 c80154b2, Integer num) {
            m253257a(c80154b2, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/b2;", "", "Lcom/google/android/gms/maps/model/PatternItem;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/b2;Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.a2$o */
    public static final class o extends Lambda implements Function2<C80154b2, List<? extends PatternItem>, Unit> {

        /* renamed from: d */
        public static final o f331131d = new o();

        public o() {
            super(2);
        }

        /* renamed from: a */
        public final void m253258a(@NotNull C80154b2 update, List<? extends PatternItem> list) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getPolygon().setStrokePattern(list);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80154b2 c80154b2, List<? extends PatternItem> list) {
            m253258a(c80154b2, list);
            return Unit.f159932a;
        }
    }

    /* compiled from: Polygon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.a2$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<LatLng> f331132d;

        /* renamed from: e */
        public final /* synthetic */ boolean f331133e;

        /* renamed from: f */
        public final /* synthetic */ long f331134f;

        /* renamed from: g */
        public final /* synthetic */ boolean f331135g;

        /* renamed from: h */
        public final /* synthetic */ List<List<LatLng>> f331136h;

        /* renamed from: i */
        public final /* synthetic */ long f331137i;

        /* renamed from: j */
        public final /* synthetic */ int f331138j;

        /* renamed from: k */
        public final /* synthetic */ List<PatternItem> f331139k;

        /* renamed from: l */
        public final /* synthetic */ float f331140l;

        /* renamed from: m */
        public final /* synthetic */ Object f331141m;

        /* renamed from: n */
        public final /* synthetic */ boolean f331142n;

        /* renamed from: o */
        public final /* synthetic */ float f331143o;

        /* renamed from: p */
        public final /* synthetic */ Function1<Polygon, Unit> f331144p;

        /* renamed from: q */
        public final /* synthetic */ int f331145q;

        /* renamed from: r */
        public final /* synthetic */ int f331146r;

        /* renamed from: s */
        public final /* synthetic */ int f331147s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(List<LatLng> list, boolean z14, long j14, boolean z15, List<? extends List<LatLng>> list2, long j15, int i14, List<? extends PatternItem> list3, float f14, Object obj, boolean z16, float f15, Function1<? super Polygon, Unit> function1, int i15, int i16, int i17) {
            super(2);
            this.f331132d = list;
            this.f331133e = z14;
            this.f331134f = j14;
            this.f331135g = z15;
            this.f331136h = list2;
            this.f331137i = j15;
            this.f331138j = i14;
            this.f331139k = list3;
            this.f331140l = f14;
            this.f331141m = obj;
            this.f331142n = z16;
            this.f331143o = f15;
            this.f331144p = function1;
            this.f331145q = i15;
            this.f331146r = i16;
            this.f331147s = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C80150a2.m253243a(this.f331132d, this.f331133e, this.f331134f, this.f331135g, this.f331136h, this.f331137i, this.f331138j, this.f331139k, this.f331140l, this.f331141m, this.f331142n, this.f331143o, this.f331144p, interfaceC3048a, C53512x1.m167679a(this.f331145q | 1), C53512x1.m167679a(this.f331146r), this.f331147s);
        }
    }

    /* compiled from: Composables.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "T", "Ln0/e;", "E", "invoke", "()Ljava/lang/Object;", "androidx/compose/runtime/ComposablesKt$ComposeNode$1", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: wp3.a2$q */
    public static final class q extends Lambda implements Function0<C80154b2> {

        /* renamed from: d */
        public final /* synthetic */ Function0 f331148d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Function0 function0) {
            super(0);
            this.f331148d = function0;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, wp3.b2] */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C80154b2 invoke() {
            return this.f331148d.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m253243a(@org.jetbrains.annotations.NotNull java.util.List<com.google.android.gms.maps.model.LatLng> r23, boolean r24, long r25, boolean r27, java.util.List<? extends java.util.List<com.google.android.gms.maps.model.LatLng>> r28, long r29, int r31, java.util.List<? extends com.google.android.gms.maps.model.PatternItem> r32, float r33, java.lang.Object r34, boolean r35, float r36, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.Polygon, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, int r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wp3.C80150a2.m253243a(java.util.List, boolean, long, boolean, java.util.List, long, int, java.util.List, float, java.lang.Object, boolean, float, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }
}
