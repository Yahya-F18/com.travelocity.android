package p667v9;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2813t;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC7402n;
import kotlin.C33721b0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p307i2.C33510a;
import p307i2.C33514e;
import p307i2.C33515f;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.C33521l;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.C42759h;
import p396l2.C42774w;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p636u9.C75082d;
import p636u9.EnumC75085g;
import p636u9.ShowkaseBrowserColor;
import p636u9.ShowkaseBrowserScreenMetadata;
import p658v0.C76975c;
import p724x1.PlatformTextStyle;
import p724x1.TextStyle;

/* compiled from: ShowkaseColorsInAGroupScreen.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u001a?\u0010\u000b\u001a\u00020\n2\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\u00020\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a1\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "", "", "Lu9/a;", "groupedColorsMap", "Ln0/i1;", "Lu9/c;", "showkaseBrowserScreenMetadata", "Li7/b0;", "navController", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Ln0/i1;Li7/b0;Landroidx/compose/runtime/a;I)V", "d", "(Ln0/i1;Li7/b0;)V", "list", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Ln0/i1;)Ljava/util/List;", "showkase_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v9.j */
/* loaded from: classes12.dex */
public final class C77426j {

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v9.j$a */
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d(((ShowkaseBrowserColor) t14).getColorName(), ((ShowkaseBrowserColor) t15).getColorName());
        }
    }

    /* compiled from: ShowkaseColorsInAGroupScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v9.j$b */
    public static final class b extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ShowkaseBrowserColor> f314727d;

        /* compiled from: ShowkaseColorsInAGroupScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: v9.j$b$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2082c f314728d;

            /* renamed from: e */
            public final /* synthetic */ ShowkaseBrowserColor f314729e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC2082c interfaceC2082c, ShowkaseBrowserColor showkaseBrowserColor) {
                super(2);
                this.f314728d = interfaceC2082c;
                this.f314729e = showkaseBrowserColor;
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
                    C3049b.m12472S(584603958, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseColorsInAGroupScreen.<anonymous>.<anonymous>.<anonymous> (ShowkaseColorsInAGroupScreen.kt:52)");
                }
                InterfaceC2082c interfaceC2082c = this.f314728d;
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7348k = C1998d1.m7348k(InterfaceC2082c.m7746d(interfaceC2082c, companion, 0.0f, 1, null), C77422f.m242884c());
                C2008g c2008g = C2008g.f10113a;
                C2008g.f fVarM7424e = c2008g.m7424e();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3070c.c cVarM12806i = companion2.m12806i();
                ShowkaseBrowserColor showkaseBrowserColor = this.f314729e;
                interfaceC3048a.mo12197N(693286680);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, cVarM12806i, interfaceC3048a, 54);
                interfaceC3048a.mo12197N(-1323940314);
                InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
                EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m());
                InterfaceC3450c3 interfaceC3450c3 = (InterfaceC3450c3) interfaceC3048a.mo12231e(C3448c1.m14939t());
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13980c = C3297c0.m13980c(modifierM7348k);
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                interfaceC3048a.mo12211U();
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC42755d, companion3.m14359c());
                C53451i3.m167457c(interfaceC3048aM167455a, enumC42771t, companion3.m14360d());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3450c3, companion3.m14364h());
                interfaceC3048a.mo12280x();
                function3M13980c.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
                interfaceC3048a.mo12197N(2058660585);
                C2711a4.m10603b(showkaseBrowserColor.getColorName(), InterfaceC2035o1.m7538e(C2038p1.f10238a, C1998d1.m7352o(companion, C77422f.m242884c(), 0.0f, C77422f.m242884c(), 0.0f, 10, null), 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(0L, C42774w.m134876f(20), FontWeight.INSTANCE.m31075a(), (C7423y) null, (C7424z) null, AbstractC7402n.INSTANCE.m31127d(), (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (C33519j) null, (C33521l) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (C33515f) null, (C33514e) null, 4194265, (DefaultConstructorMarker) null), interfaceC3048a, 0, 0, 65532);
                Modifier modifierM6778d = C1882e.m6778d(C3091s.m12877b(C2043r1.m7587v(C1998d1.m7352o(companion, C77422f.m242884c(), 0.0f, C77422f.m242884c(), 0.0f, 10, null), C42759h.m134762p(75)), C42759h.m134762p(5), null, false, 0L, 0L, 30, null), showkaseBrowserColor.getColor(), null, 2, null);
                interfaceC3048a.mo12197N(-483455358);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
                interfaceC3048a.mo12197N(-1323940314);
                InterfaceC42755d interfaceC42755d2 = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
                EnumC42771t enumC42771t2 = (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m());
                InterfaceC3450c3 interfaceC3450c32 = (InterfaceC3450c3) interfaceC3048a.mo12231e(C3448c1.m14939t());
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13980c2 = C3297c0.m13980c(modifierM6778d);
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                interfaceC3048a.mo12211U();
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC42755d2, companion3.m14359c());
                C53451i3.m167457c(interfaceC3048aM167455a2, enumC42771t2, companion3.m14360d());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3450c32, companion3.m14364h());
                interfaceC3048a.mo12280x();
                function3M13980c2.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
                interfaceC3048a.mo12197N(2058660585);
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.j$b$b, reason: collision with other inner class name */
        public static final class C90224b extends Lambda implements Function1 {

            /* renamed from: d */
            public static final C90224b f314730d = new C90224b();

            public C90224b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((ShowkaseBrowserColor) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ShowkaseBrowserColor showkaseBrowserColor) {
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.j$b$c */
        public static final class c extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ Function1 f314731d;

            /* renamed from: e */
            public final /* synthetic */ List f314732e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Function1 function1, List list) {
                super(1);
                this.f314731d = function1;
                this.f314732e = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return this.f314731d.invoke(this.f314732e.get(i14));
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.j$b$d */
        public static final class d extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f314733d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(List list) {
                super(4);
                this.f314733d = list;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i15 & 14) == 0) {
                    i16 = i15 | (interfaceC3048a.mo12268t(items) ? 4 : 2);
                } else {
                    i16 = i15;
                }
                if ((i15 & 112) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 731) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:144)");
                }
                C2813t.m11183a(C1998d1.m7351n(Modifier.INSTANCE, C77422f.m242884c(), C77422f.m242883b(), C77422f.m242884c(), C77422f.m242883b()), null, 0L, 0L, null, 0.0f, C76975c.m241305b(interfaceC3048a, 584603958, true, new a(items, (ShowkaseBrowserColor) this.f314733d.get(i14))), interfaceC3048a, 1572864, 62);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<ShowkaseBrowserColor> list) {
            super(1);
            this.f314727d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            List<ShowkaseBrowserColor> list = this.f314727d;
            LazyColumn.mo7967j(list.size(), null, new c(C90224b.f314730d, list), C76975c.m241306c(-632812321, true, new d(list)));
        }
    }

    /* compiled from: ShowkaseColorsInAGroupScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.j$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314734d;

        /* renamed from: e */
        public final /* synthetic */ C33721b0 f314735e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
            super(0);
            this.f314734d = interfaceC53449i1;
            this.f314735e = c33721b0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C77426j.m242934d(this.f314734d, this.f314735e);
        }
    }

    /* compiled from: ShowkaseColorsInAGroupScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.j$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserColor>> f314736d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314737e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314738f;

        /* renamed from: g */
        public final /* synthetic */ int f314739g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Map<String, ? extends List<ShowkaseBrowserColor>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, int i14) {
            super(2);
            this.f314736d = map;
            this.f314737e = interfaceC53449i1;
            this.f314738f = c33721b0;
            this.f314739g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77426j.m242931a(this.f314736d, this.f314737e, this.f314738f, interfaceC3048a, C53512x1.m167679a(this.f314739g | 1));
        }
    }

    /* compiled from: ShowkaseColorsInAGroupScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.j$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserColor>> f314740d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314741e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314742f;

        /* renamed from: g */
        public final /* synthetic */ int f314743g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Map<String, ? extends List<ShowkaseBrowserColor>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, int i14) {
            super(2);
            this.f314740d = map;
            this.f314741e = interfaceC53449i1;
            this.f314742f = c33721b0;
            this.f314743g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77426j.m242931a(this.f314740d, this.f314741e, this.f314742f, interfaceC3048a, C53512x1.m167679a(this.f314743g | 1));
        }
    }

    /* renamed from: a */
    public static final void m242931a(@NotNull Map<String, ? extends List<ShowkaseBrowserColor>> groupedColorsMap, @NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata, @NotNull C33721b0 navController, InterfaceC3048a interfaceC3048a, int i14) {
        List listF1;
        Intrinsics.checkNotNullParameter(groupedColorsMap, "groupedColorsMap");
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        Intrinsics.checkNotNullParameter(navController, "navController");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1290341081);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1290341081, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseColorsInAGroupScreen (ShowkaseColorsInAGroupScreen.kt:32)");
        }
        List<ShowkaseBrowserColor> list = groupedColorsMap.get(showkaseBrowserScreenMetadata.getValue().getCurrentGroup());
        if (list == null || (listF1 = CollectionsKt.m123330f1(list, new a())) == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F == null) {
                return;
            }
            interfaceC53450i2Mo12181F.mo12535a(new e(groupedColorsMap, showkaseBrowserScreenMetadata, navController, i14));
            return;
        }
        C2080b.m7739a(C3519q2.m15206a(Modifier.INSTANCE, "ColorsInAGroupList"), null, null, false, null, null, null, false, new b(m242933c(listF1, showkaseBrowserScreenMetadata)), interfaceC3048aMo12172C, 6, 254);
        C77417a.m242866a(new c(showkaseBrowserScreenMetadata, navController), interfaceC3048aMo12172C, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 == null) {
            return;
        }
        interfaceC53450i2Mo12181F2.mo12535a(new d(groupedColorsMap, showkaseBrowserScreenMetadata, navController, i14));
    }

    @NotNull
    /* renamed from: c */
    public static final List<ShowkaseBrowserColor> m242933c(@NotNull List<ShowkaseBrowserColor> list, @NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        boolean isSearchActive = showkaseBrowserScreenMetadata.getValue().getIsSearchActive();
        if (isSearchActive) {
            String searchQuery = showkaseBrowserScreenMetadata.getValue().getSearchQuery();
            if (isSearchActive == (!(searchQuery == null || StringsKt.m130339n0(searchQuery)))) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    String searchQuery2 = showkaseBrowserScreenMetadata.getValue().getSearchQuery();
                    Intrinsics.m123812g(searchQuery2);
                    if (C77430n.m242967i(searchQuery2, ((ShowkaseBrowserColor) obj).getColorName())) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        }
        return list;
    }

    /* renamed from: d */
    public static final void m242934d(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
        if (interfaceC53449i1.getValue().getIsSearchActive()) {
            C75082d.m235360b(interfaceC53449i1);
        } else {
            C75082d.m235359a(interfaceC53449i1);
            C77424h.m242909w(c33721b0, EnumC75085g.COLOR_GROUPS);
        }
    }
}
