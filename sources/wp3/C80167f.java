package wp3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import com.google.maps.android.compose.MapApplier;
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

/* compiled from: Circle.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0094\u0001\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\f2\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m122960d2 = {"Lcom/google/android/gms/maps/model/LatLng;", "center", "", "clickable", "Landroidx/compose/ui/graphics/Color;", "fillColor", "", "radius", "strokeColor", "", "Lcom/google/android/gms/maps/model/PatternItem;", "strokePattern", "", "strokeWidth", "", "tag", "visible", "zIndex", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Circle;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/android/gms/maps/model/LatLng;ZJDJLjava/util/List;FLjava/lang/Object;ZFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "maps-compose_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wp3.f */
/* loaded from: classes10.dex */
public final class C80167f {

    /* compiled from: Circle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.f$a */
    public static final class a extends Lambda implements Function1<Circle, Unit> {

        /* renamed from: d */
        public static final a f331223d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m253323a(@NotNull Circle it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Circle circle) {
            m253323a(circle);
            return Unit.f159932a;
        }
    }

    /* compiled from: Circle.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lwp3/g;", "g", "()Lwp3/g;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: wp3.f$b */
    public static final class b extends Lambda implements Function0<C80171g> {

        /* renamed from: d */
        public final /* synthetic */ MapApplier f331224d;

        /* renamed from: e */
        public final /* synthetic */ Object f331225e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Circle, Unit> f331226f;

        /* renamed from: g */
        public final /* synthetic */ LatLng f331227g;

        /* renamed from: h */
        public final /* synthetic */ boolean f331228h;

        /* renamed from: i */
        public final /* synthetic */ long f331229i;

        /* renamed from: j */
        public final /* synthetic */ double f331230j;

        /* renamed from: k */
        public final /* synthetic */ long f331231k;

        /* renamed from: l */
        public final /* synthetic */ List<PatternItem> f331232l;

        /* renamed from: m */
        public final /* synthetic */ float f331233m;

        /* renamed from: n */
        public final /* synthetic */ boolean f331234n;

        /* renamed from: o */
        public final /* synthetic */ float f331235o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(MapApplier mapApplier, Object obj, Function1<? super Circle, Unit> function1, LatLng latLng, boolean z14, long j14, double d14, long j15, List<? extends PatternItem> list, float f14, boolean z15, float f15) {
            super(0);
            this.f331224d = mapApplier;
            this.f331225e = obj;
            this.f331226f = function1;
            this.f331227g = latLng;
            this.f331228h = z14;
            this.f331229i = j14;
            this.f331230j = d14;
            this.f331231k = j15;
            this.f331232l = list;
            this.f331233m = f14;
            this.f331234n = z15;
            this.f331235o = f15;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C80171g invoke() {
            GoogleMap map;
            MapApplier mapApplier = this.f331224d;
            if (mapApplier != null && (map = mapApplier.getMap()) != null) {
                LatLng latLng = this.f331227g;
                boolean z14 = this.f331228h;
                long j14 = this.f331229i;
                double d14 = this.f331230j;
                long j15 = this.f331231k;
                List<PatternItem> list = this.f331232l;
                float f14 = this.f331233m;
                boolean z15 = this.f331234n;
                float f15 = this.f331235o;
                CircleOptions circleOptions = new CircleOptions();
                circleOptions.center(latLng);
                circleOptions.clickable(z14);
                circleOptions.fillColor(ColorKt.m279789toArgb8_81llA(j14));
                circleOptions.radius(d14);
                circleOptions.strokeColor(ColorKt.m279789toArgb8_81llA(j15));
                circleOptions.strokePattern(list);
                circleOptions.strokeWidth(f14);
                circleOptions.visible(z15);
                circleOptions.zIndex(f15);
                Circle circleAddCircle = map.addCircle(circleOptions);
                Intrinsics.checkNotNullExpressionValue(circleAddCircle, "this.addCircle(\n        …ons(optionsActions)\n    )");
                if (circleAddCircle != null) {
                    circleAddCircle.setTag(this.f331225e);
                    return new C80171g(circleAddCircle, this.f331226f);
                }
            }
            throw new IllegalStateException("Error adding circle");
        }
    }

    /* compiled from: Circle.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/g;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/g;Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.f$c */
    public static final class c extends Lambda implements Function2<C80171g, Boolean, Unit> {

        /* renamed from: d */
        public static final c f331236d = new c();

        public c() {
            super(2);
        }

        /* renamed from: a */
        public final void m253325a(@NotNull C80171g update, boolean z14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getCircle().setVisible(z14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80171g c80171g, Boolean bool) {
            m253325a(c80171g, bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Circle.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/g;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/g;F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.f$d */
    public static final class d extends Lambda implements Function2<C80171g, Float, Unit> {

        /* renamed from: d */
        public static final d f331237d = new d();

        public d() {
            super(2);
        }

        /* renamed from: a */
        public final void m253326a(@NotNull C80171g update, float f14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getCircle().setZIndex(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80171g c80171g, Float f14) {
            m253326a(c80171g, f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Circle.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/g;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Circle;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/g;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.f$e */
    public static final class e extends Lambda implements Function2<C80171g, Function1<? super Circle, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final e f331238d = new e();

        public e() {
            super(2);
        }

        /* renamed from: a */
        public final void m253327a(@NotNull C80171g update, @NotNull Function1<? super Circle, Unit> it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.m253342f(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80171g c80171g, Function1<? super Circle, ? extends Unit> function1) {
            m253327a(c80171g, function1);
            return Unit.f159932a;
        }
    }

    /* compiled from: Circle.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/g;", "Lcom/google/android/gms/maps/model/LatLng;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/g;Lcom/google/android/gms/maps/model/LatLng;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.f$f */
    public static final class f extends Lambda implements Function2<C80171g, LatLng, Unit> {

        /* renamed from: d */
        public static final f f331239d = new f();

        public f() {
            super(2);
        }

        /* renamed from: a */
        public final void m253328a(@NotNull C80171g update, @NotNull LatLng it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.getCircle().setCenter(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80171g c80171g, LatLng latLng) {
            m253328a(c80171g, latLng);
            return Unit.f159932a;
        }
    }

    /* compiled from: Circle.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/g;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/g;Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.f$g */
    public static final class g extends Lambda implements Function2<C80171g, Boolean, Unit> {

        /* renamed from: d */
        public static final g f331240d = new g();

        public g() {
            super(2);
        }

        /* renamed from: a */
        public final void m253329a(@NotNull C80171g update, boolean z14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getCircle().setClickable(z14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80171g c80171g, Boolean bool) {
            m253329a(c80171g, bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Circle.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/g;", "Landroidx/compose/ui/graphics/Color;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/g;J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.f$h */
    public static final class h extends Lambda implements Function2<C80171g, Color, Unit> {

        /* renamed from: d */
        public static final h f331241d = new h();

        public h() {
            super(2);
        }

        /* renamed from: a */
        public final void m253330a(@NotNull C80171g update, long j14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getCircle().setFillColor(ColorKt.m279789toArgb8_81llA(j14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80171g c80171g, Color color) {
            m253330a(c80171g, color.getValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Circle.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/g;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/g;D)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.f$i */
    public static final class i extends Lambda implements Function2<C80171g, Double, Unit> {

        /* renamed from: d */
        public static final i f331242d = new i();

        public i() {
            super(2);
        }

        /* renamed from: a */
        public final void m253331a(@NotNull C80171g update, double d14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getCircle().setRadius(d14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80171g c80171g, Double d14) {
            m253331a(c80171g, d14.doubleValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Circle.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/g;", "Landroidx/compose/ui/graphics/Color;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/g;J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.f$j */
    public static final class j extends Lambda implements Function2<C80171g, Color, Unit> {

        /* renamed from: d */
        public static final j f331243d = new j();

        public j() {
            super(2);
        }

        /* renamed from: a */
        public final void m253332a(@NotNull C80171g update, long j14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getCircle().setStrokeColor(ColorKt.m279789toArgb8_81llA(j14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80171g c80171g, Color color) {
            m253332a(c80171g, color.getValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Circle.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/g;", "", "Lcom/google/android/gms/maps/model/PatternItem;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/g;Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.f$k */
    public static final class k extends Lambda implements Function2<C80171g, List<? extends PatternItem>, Unit> {

        /* renamed from: d */
        public static final k f331244d = new k();

        public k() {
            super(2);
        }

        /* renamed from: a */
        public final void m253333a(@NotNull C80171g update, List<? extends PatternItem> list) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getCircle().setStrokePattern(list);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80171g c80171g, List<? extends PatternItem> list) {
            m253333a(c80171g, list);
            return Unit.f159932a;
        }
    }

    /* compiled from: Circle.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/g;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/g;F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.f$l */
    public static final class l extends Lambda implements Function2<C80171g, Float, Unit> {

        /* renamed from: d */
        public static final l f331245d = new l();

        public l() {
            super(2);
        }

        /* renamed from: a */
        public final void m253334a(@NotNull C80171g update, float f14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getCircle().setStrokeWidth(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80171g c80171g, Float f14) {
            m253334a(c80171g, f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Circle.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/g;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/g;Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.f$m */
    public static final class m extends Lambda implements Function2<C80171g, Object, Unit> {

        /* renamed from: d */
        public static final m f331246d = new m();

        public m() {
            super(2);
        }

        /* renamed from: a */
        public final void m253335a(@NotNull C80171g update, Object obj) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getCircle().setTag(obj);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80171g c80171g, Object obj) {
            m253335a(c80171g, obj);
            return Unit.f159932a;
        }
    }

    /* compiled from: Circle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.f$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LatLng f331247d;

        /* renamed from: e */
        public final /* synthetic */ boolean f331248e;

        /* renamed from: f */
        public final /* synthetic */ long f331249f;

        /* renamed from: g */
        public final /* synthetic */ double f331250g;

        /* renamed from: h */
        public final /* synthetic */ long f331251h;

        /* renamed from: i */
        public final /* synthetic */ List<PatternItem> f331252i;

        /* renamed from: j */
        public final /* synthetic */ float f331253j;

        /* renamed from: k */
        public final /* synthetic */ Object f331254k;

        /* renamed from: l */
        public final /* synthetic */ boolean f331255l;

        /* renamed from: m */
        public final /* synthetic */ float f331256m;

        /* renamed from: n */
        public final /* synthetic */ Function1<Circle, Unit> f331257n;

        /* renamed from: o */
        public final /* synthetic */ int f331258o;

        /* renamed from: p */
        public final /* synthetic */ int f331259p;

        /* renamed from: q */
        public final /* synthetic */ int f331260q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(LatLng latLng, boolean z14, long j14, double d14, long j15, List<? extends PatternItem> list, float f14, Object obj, boolean z15, float f15, Function1<? super Circle, Unit> function1, int i14, int i15, int i16) {
            super(2);
            this.f331247d = latLng;
            this.f331248e = z14;
            this.f331249f = j14;
            this.f331250g = d14;
            this.f331251h = j15;
            this.f331252i = list;
            this.f331253j = f14;
            this.f331254k = obj;
            this.f331255l = z15;
            this.f331256m = f15;
            this.f331257n = function1;
            this.f331258o = i14;
            this.f331259p = i15;
            this.f331260q = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C80167f.m253322a(this.f331247d, this.f331248e, this.f331249f, this.f331250g, this.f331251h, this.f331252i, this.f331253j, this.f331254k, this.f331255l, this.f331256m, this.f331257n, interfaceC3048a, C53512x1.m167679a(this.f331258o | 1), C53512x1.m167679a(this.f331259p), this.f331260q);
        }
    }

    /* compiled from: Composables.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "T", "Ln0/e;", "E", "invoke", "()Ljava/lang/Object;", "androidx/compose/runtime/ComposablesKt$ComposeNode$1", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: wp3.f$o */
    public static final class o extends Lambda implements Function0<C80171g> {

        /* renamed from: d */
        public final /* synthetic */ Function0 f331261d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Function0 function0) {
            super(0);
            this.f331261d = function0;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, wp3.g] */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C80171g invoke() {
            return this.f331261d.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0123  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m253322a(@org.jetbrains.annotations.NotNull com.google.android.gms.maps.model.LatLng r31, boolean r32, long r33, double r35, long r37, java.util.List<? extends com.google.android.gms.maps.model.PatternItem> r39, float r40, java.lang.Object r41, boolean r42, float r43, kotlin.jvm.functions.Function1<? super com.google.android.gms.maps.model.Circle, kotlin.Unit> r44, androidx.compose.runtime.InterfaceC3048a r45, int r46, int r47, int r48) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wp3.C80167f.m253322a(com.google.android.gms.maps.model.LatLng, boolean, long, double, long, java.util.List, float, java.lang.Object, boolean, float, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }
}
