package wp3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.TileOverlay;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.android.gms.maps.model.TileProvider;
import com.google.maps.android.compose.MapApplier;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TileOverlay.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a_\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00062\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/google/android/gms/maps/model/TileProvider;", "tileProvider", "Lwp3/g2;", "state", "", "fadeIn", "", "transparency", "visible", "zIndex", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/TileOverlay;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/android/gms/maps/model/TileProvider;Lwp3/g2;ZFZFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "b", "(Landroidx/compose/runtime/a;I)Lwp3/g2;", "maps-compose_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wp3.e2 */
/* loaded from: classes10.dex */
public final class C80166e2 {

    /* compiled from: Composables.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "T", "Ln0/e;", "E", "invoke", "()Ljava/lang/Object;", "androidx/compose/runtime/ComposablesKt$ComposeNode$1", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: wp3.e2$a */
    public static final class a extends Lambda implements Function0<C80170f2> {

        /* renamed from: d */
        public final /* synthetic */ Function0 f331193d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0 function0) {
            super(0);
            this.f331193d = function0;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, wp3.f2] */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C80170f2 invoke() {
            return this.f331193d.invoke();
        }
    }

    /* compiled from: TileOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.e2$b */
    public static final class b extends Lambda implements Function1<TileOverlay, Unit> {

        /* renamed from: d */
        public static final b f331194d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m253314a(@NotNull TileOverlay it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TileOverlay tileOverlay) {
            m253314a(tileOverlay);
            return Unit.f159932a;
        }
    }

    /* compiled from: TileOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lwp3/f2;", "g", "()Lwp3/f2;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: wp3.e2$c */
    public static final class c extends Lambda implements Function0<C80170f2> {

        /* renamed from: d */
        public final /* synthetic */ MapApplier f331195d;

        /* renamed from: e */
        public final /* synthetic */ C80174g2 f331196e;

        /* renamed from: f */
        public final /* synthetic */ Function1<TileOverlay, Unit> f331197f;

        /* renamed from: g */
        public final /* synthetic */ TileProvider f331198g;

        /* renamed from: h */
        public final /* synthetic */ boolean f331199h;

        /* renamed from: i */
        public final /* synthetic */ float f331200i;

        /* renamed from: j */
        public final /* synthetic */ boolean f331201j;

        /* renamed from: k */
        public final /* synthetic */ float f331202k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(MapApplier mapApplier, C80174g2 c80174g2, Function1<? super TileOverlay, Unit> function1, TileProvider tileProvider, boolean z14, float f14, boolean z15, float f15) {
            super(0);
            this.f331195d = mapApplier;
            this.f331196e = c80174g2;
            this.f331197f = function1;
            this.f331198g = tileProvider;
            this.f331199h = z14;
            this.f331200i = f14;
            this.f331201j = z15;
            this.f331202k = f15;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C80170f2 invoke() {
            GoogleMap map;
            MapApplier mapApplier = this.f331195d;
            if (mapApplier != null && (map = mapApplier.getMap()) != null) {
                TileProvider tileProvider = this.f331198g;
                boolean z14 = this.f331199h;
                float f14 = this.f331200i;
                boolean z15 = this.f331201j;
                float f15 = this.f331202k;
                TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
                tileOverlayOptions.tileProvider(tileProvider);
                tileOverlayOptions.fadeIn(z14);
                tileOverlayOptions.transparency(f14);
                tileOverlayOptions.visible(z15);
                tileOverlayOptions.zIndex(f15);
                TileOverlay tileOverlayAddTileOverlay = map.addTileOverlay(tileOverlayOptions);
                if (tileOverlayAddTileOverlay != null) {
                    return new C80170f2(tileOverlayAddTileOverlay, this.f331196e, this.f331197f);
                }
            }
            throw new IllegalStateException("Error adding tile overlay");
        }
    }

    /* compiled from: TileOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lwp3/f2;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/TileOverlay;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/f2;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.e2$d */
    public static final class d extends Lambda implements Function2<C80170f2, Function1<? super TileOverlay, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final d f331203d = new d();

        public d() {
            super(2);
        }

        /* renamed from: a */
        public final void m253316a(@NotNull C80170f2 update, @NotNull Function1<? super TileOverlay, Unit> it) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.m253338e(it);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80170f2 c80170f2, Function1<? super TileOverlay, ? extends Unit> function1) {
            m253316a(c80170f2, function1);
            return Unit.f159932a;
        }
    }

    /* compiled from: TileOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/f2;", "Lcom/google/android/gms/maps/model/TileProvider;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/f2;Lcom/google/android/gms/maps/model/TileProvider;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: wp3.e2$e */
    public static final class e extends Lambda implements Function2<C80170f2, TileProvider, Unit> {

        /* renamed from: d */
        public final /* synthetic */ MapApplier f331204d;

        /* renamed from: e */
        public final /* synthetic */ TileProvider f331205e;

        /* renamed from: f */
        public final /* synthetic */ boolean f331206f;

        /* renamed from: g */
        public final /* synthetic */ float f331207g;

        /* renamed from: h */
        public final /* synthetic */ boolean f331208h;

        /* renamed from: i */
        public final /* synthetic */ float f331209i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(MapApplier mapApplier, TileProvider tileProvider, boolean z14, float f14, boolean z15, float f15) {
            super(2);
            this.f331204d = mapApplier;
            this.f331205e = tileProvider;
            this.f331206f = z14;
            this.f331207g = f14;
            this.f331208h = z15;
            this.f331209i = f15;
        }

        /* renamed from: a */
        public final void m253317a(@NotNull C80170f2 update, @NotNull TileProvider it) {
            GoogleMap map;
            Intrinsics.checkNotNullParameter(update, "$this$update");
            Intrinsics.checkNotNullParameter(it, "it");
            update.getTileOverlay().remove();
            MapApplier mapApplier = this.f331204d;
            if (mapApplier != null && (map = mapApplier.getMap()) != null) {
                TileProvider tileProvider = this.f331205e;
                boolean z14 = this.f331206f;
                float f14 = this.f331207g;
                boolean z15 = this.f331208h;
                float f15 = this.f331209i;
                TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
                tileOverlayOptions.tileProvider(tileProvider);
                tileOverlayOptions.fadeIn(z14);
                tileOverlayOptions.transparency(f14);
                tileOverlayOptions.visible(z15);
                tileOverlayOptions.zIndex(f15);
                Unit unit = Unit.f159932a;
                TileOverlay tileOverlayAddTileOverlay = map.addTileOverlay(tileOverlayOptions);
                if (tileOverlayAddTileOverlay != null) {
                    update.m253339f(tileOverlayAddTileOverlay);
                    return;
                }
            }
            throw new IllegalStateException("Error adding tile overlay");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80170f2 c80170f2, TileProvider tileProvider) {
            m253317a(c80170f2, tileProvider);
            return Unit.f159932a;
        }
    }

    /* compiled from: TileOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/f2;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/f2;Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.e2$f */
    public static final class f extends Lambda implements Function2<C80170f2, Boolean, Unit> {

        /* renamed from: d */
        public static final f f331210d = new f();

        public f() {
            super(2);
        }

        /* renamed from: a */
        public final void m253318a(@NotNull C80170f2 update, boolean z14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getTileOverlay().setFadeIn(z14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80170f2 c80170f2, Boolean bool) {
            m253318a(c80170f2, bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TileOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/f2;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/f2;F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.e2$g */
    public static final class g extends Lambda implements Function2<C80170f2, Float, Unit> {

        /* renamed from: d */
        public static final g f331211d = new g();

        public g() {
            super(2);
        }

        /* renamed from: a */
        public final void m253319a(@NotNull C80170f2 update, float f14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getTileOverlay().setTransparency(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80170f2 c80170f2, Float f14) {
            m253319a(c80170f2, f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TileOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/f2;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/f2;Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.e2$h */
    public static final class h extends Lambda implements Function2<C80170f2, Boolean, Unit> {

        /* renamed from: d */
        public static final h f331212d = new h();

        public h() {
            super(2);
        }

        /* renamed from: a */
        public final void m253320a(@NotNull C80170f2 update, boolean z14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getTileOverlay().setVisible(z14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80170f2 c80170f2, Boolean bool) {
            m253320a(c80170f2, bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TileOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/f2;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/f2;F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.e2$i */
    public static final class i extends Lambda implements Function2<C80170f2, Float, Unit> {

        /* renamed from: d */
        public static final i f331213d = new i();

        public i() {
            super(2);
        }

        /* renamed from: a */
        public final void m253321a(@NotNull C80170f2 update, float f14) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            update.getTileOverlay().setZIndex(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C80170f2 c80170f2, Float f14) {
            m253321a(c80170f2, f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TileOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.e2$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TileProvider f331214d;

        /* renamed from: e */
        public final /* synthetic */ C80174g2 f331215e;

        /* renamed from: f */
        public final /* synthetic */ boolean f331216f;

        /* renamed from: g */
        public final /* synthetic */ float f331217g;

        /* renamed from: h */
        public final /* synthetic */ boolean f331218h;

        /* renamed from: i */
        public final /* synthetic */ float f331219i;

        /* renamed from: j */
        public final /* synthetic */ Function1<TileOverlay, Unit> f331220j;

        /* renamed from: k */
        public final /* synthetic */ int f331221k;

        /* renamed from: l */
        public final /* synthetic */ int f331222l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(TileProvider tileProvider, C80174g2 c80174g2, boolean z14, float f14, boolean z15, float f15, Function1<? super TileOverlay, Unit> function1, int i14, int i15) {
            super(2);
            this.f331214d = tileProvider;
            this.f331215e = c80174g2;
            this.f331216f = z14;
            this.f331217g = f14;
            this.f331218h = z15;
            this.f331219i = f15;
            this.f331220j = function1;
            this.f331221k = i14;
            this.f331222l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C80166e2.m253312a(this.f331214d, this.f331215e, this.f331216f, this.f331217g, this.f331218h, this.f331219i, this.f331220j, interfaceC3048a, C53512x1.m167679a(this.f331221k | 1), this.f331222l);
        }
    }

    /* renamed from: a */
    public static final void m253312a(@NotNull TileProvider tileProvider, C80174g2 c80174g2, boolean z14, float f14, boolean z15, float f15, Function1<? super TileOverlay, Unit> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        C80174g2 c80174g2M253313b;
        int i16;
        Intrinsics.checkNotNullParameter(tileProvider, "tileProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-378552693);
        if ((i15 & 2) != 0) {
            c80174g2M253313b = m253313b(interfaceC3048aMo12172C, 0);
            i16 = i14 & (-113);
        } else {
            c80174g2M253313b = c80174g2;
            i16 = i14;
        }
        boolean z16 = (i15 & 4) != 0 ? true : z14;
        float f16 = (i15 & 8) != 0 ? 0.0f : f14;
        boolean z17 = (i15 & 16) == 0 ? z15 : true;
        float f17 = (i15 & 32) != 0 ? 0.0f : f15;
        Function1<? super TileOverlay, Unit> function12 = (i15 & 64) != 0 ? b.f331194d : function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-378552693, i16, -1, "com.google.maps.android.compose.TileOverlay (TileOverlay.kt:84)");
        }
        MapApplier mapApplier = (MapApplier) interfaceC3048aMo12172C.mo12178E();
        Function1<? super TileOverlay, Unit> function13 = function12;
        boolean z18 = z17;
        boolean z19 = z16;
        c cVar = new c(mapApplier, c80174g2M253313b, function13, tileProvider, z19, f16, z18, f17);
        interfaceC3048aMo12172C.mo12197N(1886828752);
        if (!(interfaceC3048aMo12172C.mo12178E() instanceof MapApplier)) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12183G();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(new a(cVar));
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167458d(interfaceC3048aM167455a, function13, d.f331203d);
        C53451i3.m167458d(interfaceC3048aM167455a, tileProvider, new e(mapApplier, tileProvider, z19, f16, z18, f17));
        C53451i3.m167458d(interfaceC3048aM167455a, Boolean.valueOf(z19), f.f331210d);
        C53451i3.m167458d(interfaceC3048aM167455a, Float.valueOf(f16), g.f331211d);
        C53451i3.m167458d(interfaceC3048aM167455a, Boolean.valueOf(z18), h.f331212d);
        C53451i3.m167458d(interfaceC3048aM167455a, Float.valueOf(f17), i.f331213d);
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(tileProvider, c80174g2M253313b, z19, f16, z18, f17, function13, i14, i15));
        }
    }

    @NotNull
    /* renamed from: b */
    public static final C80174g2 m253313b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1570127269);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1570127269, i14, -1, "com.google.maps.android.compose.rememberTileOverlayState (TileOverlay.kt:144)");
        }
        interfaceC3048a.mo12197N(675533554);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C80174g2();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C80174g2 c80174g2 = (C80174g2) objMo12199O;
        interfaceC3048a.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return c80174g2;
    }
}
