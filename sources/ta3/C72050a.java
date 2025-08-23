package ta3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.grid.C2099c;
import androidx.compose.foundation.lazy.grid.C2108g0;
import androidx.compose.foundation.lazy.grid.C2109h;
import androidx.compose.foundation.lazy.grid.C2112i0;
import androidx.compose.foundation.lazy.grid.InterfaceC2097b;
import androidx.compose.foundation.lazy.grid.InterfaceC2100c0;
import androidx.compose.foundation.lazy.grid.InterfaceC2119o;
import androidx.compose.foundation.lazy.grid.InterfaceC2121q;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import db3.C21585p;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.Deprecated;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.GridContext;
import ld3.InterfaceC43633b;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import va3.EnumC77520c;
import va3.EnumC77522e;

/* compiled from: EGDSGrid.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001an\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001aa\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aU\u0010\u001d\u001a\u00020\u00122\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/b$b;", "cellType", "", "Lld3/b;", "items", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", "gutterSpacing", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "state", "", "reverseLayout", "userScrollEnabled", "Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "", "b", "(Landroidx/compose/foundation/lazy/grid/b$b;Ljava/util/List;Landroidx/compose/ui/Modifier;FLandroidx/compose/foundation/lazy/grid/LazyGridState;ZZLandroidx/compose/foundation/layout/g$m;Landroidx/compose/foundation/layout/g$e;Landroidx/compose/runtime/a;II)V", "Lva3/e;", "verticalSpacing", "Lva3/c;", "horizontalSpacing", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/b$b;Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;ZZLva3/e;Lva3/c;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/lazy/grid/b;", LayoutGridElement.JSON_PROPERTY_COLUMNS, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Landroidx/compose/foundation/layout/g$m;Landroidx/compose/foundation/layout/g$e;ZLandroidx/compose/foundation/lazy/grid/LazyGridState;ZLandroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/runtime/a;I)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ta3.a */
/* loaded from: classes7.dex */
public final class C72050a {

    /* compiled from: EGDSGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ta3.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2097b.b f288806d;

        /* renamed from: e */
        public final /* synthetic */ List<InterfaceC43633b> f288807e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f288808f;

        /* renamed from: g */
        public final /* synthetic */ float f288809g;

        /* renamed from: h */
        public final /* synthetic */ LazyGridState f288810h;

        /* renamed from: i */
        public final /* synthetic */ boolean f288811i;

        /* renamed from: j */
        public final /* synthetic */ boolean f288812j;

        /* renamed from: k */
        public final /* synthetic */ C2008g.m f288813k;

        /* renamed from: l */
        public final /* synthetic */ C2008g.e f288814l;

        /* renamed from: m */
        public final /* synthetic */ int f288815m;

        /* renamed from: n */
        public final /* synthetic */ int f288816n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2097b.b bVar, List<? extends InterfaceC43633b> list, Modifier modifier, float f14, LazyGridState lazyGridState, boolean z14, boolean z15, C2008g.m mVar, C2008g.e eVar, int i14, int i15) {
            super(2);
            this.f288806d = bVar;
            this.f288807e = list;
            this.f288808f = modifier;
            this.f288809g = f14;
            this.f288810h = lazyGridState;
            this.f288811i = z14;
            this.f288812j = z15;
            this.f288813k = mVar;
            this.f288814l = eVar;
            this.f288815m = i14;
            this.f288816n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C72050a.m224847b(this.f288806d, this.f288807e, this.f288808f, this.f288809g, this.f288810h, this.f288811i, this.f288812j, this.f288813k, this.f288814l, interfaceC3048a, C53512x1.m167679a(this.f288815m | 1), this.f288816n);
        }
    }

    /* compiled from: EGDSGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ta3.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2097b.b f288817d;

        /* renamed from: e */
        public final /* synthetic */ List<InterfaceC43633b> f288818e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f288819f;

        /* renamed from: g */
        public final /* synthetic */ LazyGridState f288820g;

        /* renamed from: h */
        public final /* synthetic */ boolean f288821h;

        /* renamed from: i */
        public final /* synthetic */ boolean f288822i;

        /* renamed from: j */
        public final /* synthetic */ EnumC77522e f288823j;

        /* renamed from: k */
        public final /* synthetic */ EnumC77520c f288824k;

        /* renamed from: l */
        public final /* synthetic */ int f288825l;

        /* renamed from: m */
        public final /* synthetic */ int f288826m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC2097b.b bVar, List<? extends InterfaceC43633b> list, Modifier modifier, LazyGridState lazyGridState, boolean z14, boolean z15, EnumC77522e enumC77522e, EnumC77520c enumC77520c, int i14, int i15) {
            super(2);
            this.f288817d = bVar;
            this.f288818e = list;
            this.f288819f = modifier;
            this.f288820g = lazyGridState;
            this.f288821h = z14;
            this.f288822i = z15;
            this.f288823j = enumC77522e;
            this.f288824k = enumC77520c;
            this.f288825l = i14;
            this.f288826m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C72050a.m224846a(this.f288817d, this.f288818e, this.f288819f, this.f288820g, this.f288821h, this.f288822i, this.f288823j, this.f288824k, interfaceC3048a, C53512x1.m167679a(this.f288825l | 1), this.f288826m);
        }
    }

    /* compiled from: EGDSGrid.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/c0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/c0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ta3.a$c */
    public static final class c extends Lambda implements Function1<InterfaceC2100c0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<InterfaceC43633b> f288827d;

        /* compiled from: EGDSGrid.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lld3/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lld3/b;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ta3.a$c$a */
        public static final class a extends Lambda implements Function1<InterfaceC43633b, Object> {

            /* renamed from: d */
            public static final a f288828d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC43633b it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String id4 = it.getId();
                return id4 == null ? Integer.valueOf(it.hashCode()) : id4;
            }
        }

        /* compiled from: EGDSGrid.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/q;", "Lld3/b;", "it", "Landroidx/compose/foundation/lazy/grid/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/q;Lld3/b;)J"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ta3.a$c$b */
        public static final class b extends Lambda implements Function2<InterfaceC2121q, InterfaceC43633b, C2099c> {

            /* renamed from: d */
            public static final b f288829d = new b();

            public b() {
                super(2);
            }

            /* renamed from: a */
            public final long m224852a(@NotNull InterfaceC2121q items, @NotNull InterfaceC43633b it) {
                Intrinsics.checkNotNullParameter(items, "$this$items");
                Intrinsics.checkNotNullParameter(it, "it");
                return C2108g0.m7849a(it.getSpan());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ C2099c invoke(InterfaceC2121q interfaceC2121q, InterfaceC43633b interfaceC43633b) {
                return C2099c.m7817a(m224852a(interfaceC2121q, interfaceC43633b));
            }
        }

        /* compiled from: EGDSGrid.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ta3.a$c$c, reason: collision with other inner class name */
        public static final class C90152c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC43633b f288830d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90152c(InterfaceC43633b interfaceC43633b) {
                super(2);
                this.f288830d = interfaceC43633b;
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
                    C3049b.m12472S(-717728157, i14, -1, "com.expediagroup.egds.components.core.composables.grid.GridContainer.<anonymous>.<anonymous>.<anonymous> (EGDSGrid.kt:242)");
                }
                Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
                InterfaceC43633b interfaceC43633b = this.f288830d;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                interfaceC43633b.getContent().invoke(interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: LazyGridDsl.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ta3.a$c$d */
        public static final class d extends Lambda implements Function1 {

            /* renamed from: d */
            public static final d f288831d = new d();

            public d() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((InterfaceC43633b) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(InterfaceC43633b interfaceC43633b) {
                return null;
            }
        }

        /* compiled from: LazyGridDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ta3.a$c$e */
        public static final class e extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ Function1 f288832d;

            /* renamed from: e */
            public final /* synthetic */ List f288833e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Function1 function1, List list) {
                super(1);
                this.f288832d = function1;
                this.f288833e = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            @NotNull
            public final Object invoke(int i14) {
                return this.f288832d.invoke(this.f288833e.get(i14));
            }
        }

        /* compiled from: LazyGridDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/grid/q;", "", "it", "Landroidx/compose/foundation/lazy/grid/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/q;I)J"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ta3.a$c$f */
        public static final class f extends Lambda implements Function2<InterfaceC2121q, Integer, C2099c> {

            /* renamed from: d */
            public final /* synthetic */ Function2 f288834d;

            /* renamed from: e */
            public final /* synthetic */ List f288835e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(Function2 function2, List list) {
                super(2);
                this.f288834d = function2;
                this.f288835e = list;
            }

            /* renamed from: a */
            public final long m224853a(@NotNull InterfaceC2121q interfaceC2121q, int i14) {
                return ((C2099c) this.f288834d.invoke(interfaceC2121q, this.f288835e.get(i14))).getPackedValue();
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ C2099c invoke(InterfaceC2121q interfaceC2121q, Integer num) {
                return C2099c.m7817a(m224853a(interfaceC2121q, num.intValue()));
            }
        }

        /* compiled from: LazyGridDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ta3.a$c$g */
        public static final class g extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ Function1 f288836d;

            /* renamed from: e */
            public final /* synthetic */ List f288837e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(Function1 function1, List list) {
                super(1);
                this.f288836d = function1;
                this.f288837e = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return this.f288836d.invoke(this.f288837e.get(i14));
            }
        }

        /* compiled from: LazyGridDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/grid/o;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/o;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ta3.a$c$h */
        public static final class h extends Lambda implements Function4<InterfaceC2119o, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f288838d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(List list) {
                super(4);
                this.f288838d = list;
            }

            /* renamed from: a */
            public final void m224854a(@NotNull InterfaceC2119o interfaceC2119o, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                if ((i15 & 6) == 0) {
                    i16 = (interfaceC3048a.mo12268t(interfaceC2119o) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 48) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(699646206, i16, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:464)");
                }
                InterfaceC43633b interfaceC43633b = (InterfaceC43633b) this.f288838d.get(i14);
                interfaceC3048a.mo12271u(-894924282);
                C53482q.m167585a(C21585p.m63428i().m167645d(GridContext.m137069b((GridContext) interfaceC3048a.mo12231e(C21585p.m63428i()), 0, interfaceC43633b.getSpan(), 0.0f, 0.0f, 13, null)), C76975c.m241308e(-717728157, true, new C90152c(interfaceC43633b), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                m224854a(interfaceC2119o, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends InterfaceC43633b> list) {
            super(1);
            this.f288827d = list;
        }

        /* renamed from: a */
        public final void m224850a(@NotNull InterfaceC2100c0 LazyVerticalGrid) {
            Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
            List<InterfaceC43633b> list = this.f288827d;
            a aVar = a.f288828d;
            b bVar = b.f288829d;
            LazyVerticalGrid.mo7827i(list.size(), aVar != null ? new e(aVar, list) : null, bVar != null ? new f(bVar, list) : null, new g(d.f288831d, list), C76975c.m241306c(699646206, true, new h(list)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2100c0 interfaceC2100c0) {
            m224850a(interfaceC2100c0);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ta3.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<InterfaceC43633b> f288839d;

        /* renamed from: e */
        public final /* synthetic */ C2008g.m f288840e;

        /* renamed from: f */
        public final /* synthetic */ C2008g.e f288841f;

        /* renamed from: g */
        public final /* synthetic */ boolean f288842g;

        /* renamed from: h */
        public final /* synthetic */ LazyGridState f288843h;

        /* renamed from: i */
        public final /* synthetic */ boolean f288844i;

        /* renamed from: j */
        public final /* synthetic */ Modifier f288845j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC2097b f288846k;

        /* renamed from: l */
        public final /* synthetic */ int f288847l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(List<? extends InterfaceC43633b> list, C2008g.m mVar, C2008g.e eVar, boolean z14, LazyGridState lazyGridState, boolean z15, Modifier modifier, InterfaceC2097b interfaceC2097b, int i14) {
            super(2);
            this.f288839d = list;
            this.f288840e = mVar;
            this.f288841f = eVar;
            this.f288842g = z14;
            this.f288843h = lazyGridState;
            this.f288844i = z15;
            this.f288845j = modifier;
            this.f288846k = interfaceC2097b;
            this.f288847l = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C72050a.m224848c(this.f288839d, this.f288840e, this.f288841f, this.f288842g, this.f288843h, this.f288844i, this.f288845j, this.f288846k, interfaceC3048a, C53512x1.m167679a(this.f288847l | 1));
        }
    }

    /* renamed from: a */
    public static final void m224846a(@NotNull InterfaceC2097b.b cellType, @NotNull List<? extends InterfaceC43633b> items, Modifier modifier, LazyGridState lazyGridState, boolean z14, boolean z15, EnumC77522e enumC77522e, EnumC77520c enumC77520c, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        LazyGridState lazyGridStateM7875b;
        int i17;
        Intrinsics.checkNotNullParameter(cellType, "cellType");
        Intrinsics.checkNotNullParameter(items, "items");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-595336076);
        Modifier modifier2 = (i15 & 4) != 0 ? Modifier.INSTANCE : modifier;
        if ((i15 & 8) != 0) {
            i16 = i14;
            i17 = i16 & (-7169);
            lazyGridStateM7875b = C2112i0.m7875b(0, 0, interfaceC3048aMo12172C, 0, 3);
        } else {
            i16 = i14;
            lazyGridStateM7875b = lazyGridState;
            i17 = i16;
        }
        boolean z16 = (i15 & 16) != 0 ? false : z14;
        boolean z17 = (i15 & 32) != 0 ? false : z15;
        EnumC77522e enumC77522e2 = (i15 & 64) != 0 ? EnumC77522e.f316088d : enumC77522e;
        EnumC77520c enumC77520c2 = (i15 & 128) != 0 ? EnumC77520c.f316076d : enumC77520c;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-595336076, i17, -1, "com.expediagroup.egds.components.core.composables.grid.EGDSGrid (EGDSGrid.kt:198)");
        }
        C2008g c2008g = C2008g.f10113a;
        int i18 = i17 << 3;
        m224848c(items, c2008g.m7434o(enumC77522e2.m243258b(interfaceC3048aMo12172C, (i17 >> 18) & 14)), c2008g.m7434o(enumC77520c2.m243254b(interfaceC3048aMo12172C, (i17 >> 21) & 14)), z17, lazyGridStateM7875b, z16, C2043r1.m7576k(modifier2, 0.0f, ((GridContext) interfaceC3048aMo12172C.mo12231e(C21585p.m63428i())).getMaxHeight(), 1, null), cellType, interfaceC3048aMo12172C, ((i17 >> 6) & 7168) | 8 | (57344 & i18) | (i18 & 458752) | (29360128 & (i17 << 21)));
        boolean z18 = z17;
        boolean z19 = z16;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(cellType, items, modifier2, lazyGridStateM7875b, z19, z18, enumC77522e2, enumC77520c2, i16, i15));
        }
    }

    @Deprecated
    /* renamed from: b */
    public static final void m224847b(@NotNull InterfaceC2097b.b cellType, @NotNull List<? extends InterfaceC43633b> items, Modifier modifier, float f14, LazyGridState lazyGridState, boolean z14, boolean z15, C2008g.m mVar, C2008g.e eVar, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        float gutterSpacing;
        int i17;
        LazyGridState lazyGridStateM7875b;
        C2008g.m mVarM7434o;
        int i18;
        C2008g.e eVarM7434o;
        Intrinsics.checkNotNullParameter(cellType, "cellType");
        Intrinsics.checkNotNullParameter(items, "items");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1289744144);
        Modifier modifier2 = (i15 & 4) != 0 ? Modifier.INSTANCE : modifier;
        if ((i15 & 8) != 0) {
            i16 = i14;
            i17 = i16 & (-7169);
            gutterSpacing = ((GridContext) interfaceC3048aMo12172C.mo12231e(C21585p.m63428i())).getGutterSpacing();
        } else {
            i16 = i14;
            gutterSpacing = f14;
            i17 = i16;
        }
        if ((i15 & 16) != 0) {
            i17 &= -57345;
            lazyGridStateM7875b = C2112i0.m7875b(0, 0, interfaceC3048aMo12172C, 0, 3);
        } else {
            lazyGridStateM7875b = lazyGridState;
        }
        boolean z16 = (i15 & 32) != 0 ? false : z14;
        boolean z17 = (i15 & 64) == 0 ? z15 : false;
        if ((i15 & 128) != 0) {
            mVarM7434o = C2008g.f10113a.m7434o(gutterSpacing);
            i17 &= -29360129;
        } else {
            mVarM7434o = mVar;
        }
        if ((i15 & 256) != 0) {
            i18 = i17 & (-234881025);
            eVarM7434o = C2008g.f10113a.m7434o(gutterSpacing);
        } else {
            i18 = i17;
            eVarM7434o = eVar;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1289744144, i18, -1, "com.expediagroup.egds.components.core.composables.grid.EGDSGrid (EGDSGrid.kt:85)");
        }
        int i19 = i18 >> 18;
        m224848c(items, mVarM7434o, eVarM7434o, z17, lazyGridStateM7875b, z16, C2043r1.m7576k(modifier2, 0.0f, ((GridContext) interfaceC3048aMo12172C.mo12231e(C21585p.m63428i())).getMaxHeight(), 1, null), cellType, interfaceC3048aMo12172C, (i19 & 896) | (i19 & 112) | 8 | ((i18 >> 9) & 7168) | (57344 & i18) | (458752 & i18) | ((i18 << 21) & 29360128));
        C2008g.m mVar2 = mVarM7434o;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(cellType, items, modifier2, gutterSpacing, lazyGridStateM7875b, z16, z17, mVar2, eVarM7434o, i16, i15));
        }
    }

    /* renamed from: c */
    public static final void m224848c(List<? extends InterfaceC43633b> list, C2008g.m mVar, C2008g.e eVar, boolean z14, LazyGridState lazyGridState, boolean z15, Modifier modifier, InterfaceC2097b interfaceC2097b, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1378139881);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1378139881, i14, -1, "com.expediagroup.egds.components.core.composables.grid.GridContainer (EGDSGrid.kt:223)");
        }
        int i15 = i14 << 12;
        C2109h.m7850a(interfaceC2097b, modifier, lazyGridState, null, z15, mVar, eVar, null, z14, new c(list), interfaceC3048aMo12172C, ((i14 >> 21) & 14) | ((i14 >> 15) & 112) | ((i14 >> 6) & 896) | ((i14 >> 3) & 57344) | (458752 & i15) | (i15 & 3670016) | (234881024 & (i14 << 15)), ModuleDescriptor.MODULE_VERSION);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(list, mVar, eVar, z14, lazyGridState, z15, modifier, interfaceC2097b, i14));
        }
    }
}
