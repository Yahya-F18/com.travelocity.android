package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.Deprecated;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: Layout.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a.\u0010\f\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0002\b\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\f\u0010\r\u001a.\u0010\u000e\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0002\b\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\r\u001a/\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"", "Lkotlin/Function0;", "", "contents", "b", "(Ljava/util/List;)Lkotlin/jvm/functions/Function2;", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Ln0/k2;", "Landroidx/compose/ui/node/c;", "Lkotlin/ExtensionFunctionType;", "d", "(Landroidx/compose/ui/Modifier;)Lkotlin/jvm/functions/Function3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "content", "Landroidx/compose/ui/layout/k0;", "measurePolicy", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/layout/k0;Landroidx/compose/runtime/a;II)V", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.layout.c0 */
/* loaded from: classes.dex */
public final class C3297c0 {

    /* compiled from: Layout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.layout.c0$a */
    public static final class a extends Lambda implements Function1<LayoutNode, Unit> {

        /* renamed from: d */
        public static final a f18781d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m13982a(@NotNull LayoutNode layoutNode) {
            layoutNode.m14208C1(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            m13982a(layoutNode);
            return Unit.f159932a;
        }
    }

    /* compiled from: Layout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.c0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f18782d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f18783e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3321k0 f18784f;

        /* renamed from: g */
        public final /* synthetic */ int f18785g;

        /* renamed from: h */
        public final /* synthetic */ int f18786h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3321k0 interfaceC3321k0, int i14, int i15) {
            super(2);
            this.f18782d = modifier;
            this.f18783e = function2;
            this.f18784f = interfaceC3321k0;
            this.f18785g = i14;
            this.f18786h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C3297c0.m13978a(this.f18782d, this.f18783e, this.f18784f, interfaceC3048a, C53512x1.m167679a(this.f18785g | 1), this.f18786h);
        }
    }

    /* compiled from: Layout.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.layout.c0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Function2<InterfaceC3048a, Integer, Unit>> f18787d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> list) {
            super(2);
            this.f18787d = list;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1953651383, i14, -1, "androidx.compose.ui.layout.combineAsVirtualLayouts.<anonymous> (Layout.kt:182)");
            }
            List<Function2<InterfaceC3048a, Integer, Unit>> list = this.f18787d;
            int size = list.size();
            for (int i15 = 0; i15 < size; i15++) {
                Function2<InterfaceC3048a, Integer, Unit> function2 = list.get(i15);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14365i = companion.m14365i();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14365i);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                function2.invoke(interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Layout.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ln0/k2;", "Landroidx/compose/ui/node/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.layout.c0$d */
    public static final class d extends Lambda implements Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f18788d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Modifier modifier) {
            super(3);
            this.f18788d = modifier;
        }

        /* renamed from: a */
        public final void m13983a(@NotNull InterfaceC3048a interfaceC3048a, InterfaceC3048a interfaceC3048a2, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1586257396, i14, -1, "androidx.compose.ui.layout.materializerOf.<anonymous> (Layout.kt:205)");
            }
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, this.f18788d);
            interfaceC3048a.mo12197N(509942095);
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C53460k2<InterfaceC3377c> c53460k2, InterfaceC3048a interfaceC3048a, Integer num) {
            m13983a(c53460k2.getComposer(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Layout.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ln0/k2;", "Landroidx/compose/ui/node/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.layout.c0$e */
    public static final class e extends Lambda implements Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f18789d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Modifier modifier) {
            super(3);
            this.f18789d = modifier;
        }

        /* renamed from: a */
        public final void m13984a(@NotNull InterfaceC3048a interfaceC3048a, InterfaceC3048a interfaceC3048a2, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-55743822, i14, -1, "androidx.compose.ui.layout.materializerOfWithCompositionLocalInjection.<anonymous> (Layout.kt:228)");
            }
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            Modifier modifierM12884g = C3093f.m12884g(interfaceC3048a2, this.f18789d);
            interfaceC3048a.mo12197N(509942095);
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12884g, companion.m14362f());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C53460k2<InterfaceC3377c> c53460k2, InterfaceC3048a interfaceC3048a, Integer num) {
            m13984a(c53460k2.getComposer(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @Deprecated
    /* renamed from: a */
    public static final void m13978a(Modifier modifier, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, @NotNull InterfaceC3321k0 interfaceC3321k0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1949933075);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC3321k0) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1949933075, i16, -1, "androidx.compose.ui.layout.MultiMeasureLayout (Layout.kt:248)");
            }
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Function0<LayoutNode> function0M14335a = LayoutNode.INSTANCE.m14335a();
            int i18 = ((i16 << 3) & 896) | 6;
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14335a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            C53451i3.m167456b(interfaceC3048aM167455a, a.f18781d);
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i18 >> 6) & 14));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(modifier2, function2, interfaceC3321k0, i14, i15));
        }
    }

    @PublishedApi
    @NotNull
    /* renamed from: b */
    public static final Function2<InterfaceC3048a, Integer, Unit> m13979b(@NotNull List<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> list) {
        return C76975c.m241306c(-1953651383, true, new c(list));
    }

    @JvmName
    @NotNull
    @Deprecated
    @PublishedApi
    /* renamed from: c */
    public static final Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> m13980c(@NotNull Modifier modifier) {
        return C76975c.m241306c(-55743822, true, new e(modifier));
    }

    @PublishedApi
    @JvmName
    @NotNull
    /* renamed from: d */
    public static final Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> m13981d(@NotNull Modifier modifier) {
        return C76975c.m241306c(-1586257396, true, new d(modifier));
    }
}
