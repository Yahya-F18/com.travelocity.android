package androidx.compose.foundation.lazy.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3322k1;
import androidx.compose.p019ui.layout.C3325l1;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3328m1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53423d0;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p658v0.C76975c;
import p723x0.InterfaceC81227e;

/* compiled from: LazyLayout.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aR\u0010\u000e\u001a\u00020\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u001d\u0010\f\u001a\u0019\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/s;", "itemProvider", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/layout/f0;", "prefetchState", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/x;", "Ll2/b;", "Landroidx/compose/ui/layout/l0;", "Lkotlin/ExtensionFunctionType;", "measurePolicy", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/f0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.w */
/* loaded from: classes.dex */
public final class C2193w {

    /* compiled from: LazyLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx0/e;", "saveableStateHolder", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/e;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.layout.w$a */
    public static final class a extends Lambda implements Function3<InterfaceC81227e, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2160f0 f10978d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f10979e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC2195x, C42753b, InterfaceC3324l0> f10980f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<Function0<InterfaceC2185s>> f10981g;

        /* compiled from: LazyLayout.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.lazy.layout.w$a$a, reason: collision with other inner class name */
        public static final class C89101a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

            /* renamed from: d */
            public final /* synthetic */ C2160f0 f10982d;

            /* renamed from: e */
            public final /* synthetic */ C2181q f10983e;

            /* renamed from: f */
            public final /* synthetic */ C3325l1 f10984f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC2192v0 f10985g;

            /* compiled from: Effects.kt */
            @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/foundation/lazy/layout/w$a$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: androidx.compose.foundation.lazy.layout.w$a$a$a, reason: collision with other inner class name */
            public static final class C89102a implements InterfaceC53418c0 {

                /* renamed from: a */
                public final /* synthetic */ C2160f0 f10986a;

                public C89102a(C2160f0 c2160f0) {
                    this.f10986a = c2160f0;
                }

                @Override // kotlin.InterfaceC53418c0
                public void dispose() {
                    this.f10986a.m8060f(null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89101a(C2160f0 c2160f0, C2181q c2181q, C3325l1 c3325l1, InterfaceC2192v0 interfaceC2192v0) {
                super(1);
                this.f10982d = c2160f0;
                this.f10983e = c2181q;
                this.f10984f = c3325l1;
                this.f10985g = interfaceC2192v0;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
                this.f10982d.m8060f(new C2184r0(this.f10983e, this.f10984f, this.f10985g));
                return new C89102a(this.f10982d);
            }
        }

        /* compiled from: LazyLayout.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/m1;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m1;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.lazy.layout.w$a$b */
        public static final class b extends Lambda implements Function2<InterfaceC3328m1, C42753b, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ C2181q f10987d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC2195x, C42753b, InterfaceC3324l0> f10988e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(C2181q c2181q, Function2<? super InterfaceC2195x, ? super C42753b, ? extends InterfaceC3324l0> function2) {
                super(2);
                this.f10987d = c2181q;
                this.f10988e = function2;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m8214a(@NotNull InterfaceC3328m1 interfaceC3328m1, long j14) {
                return this.f10988e.invoke(new C2197y(this.f10987d, interfaceC3328m1), C42753b.m134716a(j14));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3328m1 interfaceC3328m1, C42753b c42753b) {
                return m8214a(interfaceC3328m1, c42753b.getValue());
            }
        }

        /* compiled from: LazyLayout.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/s;", "g", "()Landroidx/compose/foundation/lazy/layout/s;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.lazy.layout.w$a$c */
        public static final class c extends Lambda implements Function0<InterfaceC2185s> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<Function0<InterfaceC2185s>> f10989d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(InterfaceC53426d3<? extends Function0<? extends InterfaceC2185s>> interfaceC53426d3) {
                super(0);
                this.f10989d = interfaceC53426d3;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final InterfaceC2185s invoke() {
                return this.f10989d.getValue().invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C2160f0 c2160f0, Modifier modifier, Function2<? super InterfaceC2195x, ? super C42753b, ? extends InterfaceC3324l0> function2, InterfaceC53426d3<? extends Function0<? extends InterfaceC2185s>> interfaceC53426d3) {
            super(3);
            this.f10978d = c2160f0;
            this.f10979e = modifier;
            this.f10980f = function2;
            this.f10981g = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m8212a(@NotNull InterfaceC81227e interfaceC81227e, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1488997347, i14, -1, "androidx.compose.foundation.lazy.layout.LazyLayout.<anonymous> (LazyLayout.kt:82)");
            }
            InterfaceC53426d3<Function0<InterfaceC2185s>> interfaceC53426d3 = this.f10981g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C2181q(interfaceC81227e, new c(interfaceC53426d3));
                interfaceC3048a.mo12187I(objMo12199O);
            }
            C2181q c2181q = (C2181q) objMo12199O;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3325l1(new C2189u(c2181q));
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            C3325l1 c3325l1 = (C3325l1) objMo12199O2;
            if (this.f10978d != null) {
                interfaceC3048a.mo12271u(205264983);
                InterfaceC2192v0 prefetchScheduler = this.f10978d.getPrefetchScheduler();
                if (prefetchScheduler == null) {
                    interfaceC3048a.mo12271u(6622915);
                    prefetchScheduler = C2194w0.m8216a(interfaceC3048a, 0);
                } else {
                    interfaceC3048a.mo12271u(6621830);
                }
                interfaceC3048a.mo12262r();
                Object obj = this.f10978d;
                Object[] objArr = {obj, c2181q, c3325l1, prefetchScheduler};
                boolean zMo12268t = interfaceC3048a.mo12268t(obj) | interfaceC3048a.mo12203Q(c2181q) | interfaceC3048a.mo12203Q(c3325l1) | interfaceC3048a.mo12203Q(prefetchScheduler);
                C2160f0 c2160f0 = this.f10978d;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new C89101a(c2160f0, c2181q, c3325l1, prefetchScheduler);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                C90423g0.m167424d(objArr, (Function1) objMo12199O3, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(205858881);
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM8065b = C2162g0.m8065b(this.f10979e, this.f10978d);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c2181q) | interfaceC3048a.mo12268t(this.f10980f);
            Function2<InterfaceC2195x, C42753b, InterfaceC3324l0> function2 = this.f10980f;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new b(c2181q, function2);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            C3322k1.m14100b(c3325l1, modifierM8065b, (Function2) objMo12199O4, interfaceC3048a, C3325l1.f18863f, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC81227e interfaceC81227e, InterfaceC3048a interfaceC3048a, Integer num) {
            m8212a(interfaceC81227e, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.w$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<InterfaceC2185s> f10990d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f10991e;

        /* renamed from: f */
        public final /* synthetic */ C2160f0 f10992f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC2195x, C42753b, InterfaceC3324l0> f10993g;

        /* renamed from: h */
        public final /* synthetic */ int f10994h;

        /* renamed from: i */
        public final /* synthetic */ int f10995i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function0<? extends InterfaceC2185s> function0, Modifier modifier, C2160f0 c2160f0, Function2<? super InterfaceC2195x, ? super C42753b, ? extends InterfaceC3324l0> function2, int i14, int i15) {
            super(2);
            this.f10990d = function0;
            this.f10991e = modifier;
            this.f10992f = c2160f0;
            this.f10993g = function2;
            this.f10994h = i14;
            this.f10995i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2193w.m8211a(this.f10990d, this.f10991e, this.f10992f, this.f10993g, interfaceC3048a, C53512x1.m167679a(this.f10994h | 1), this.f10995i);
        }
    }

    /* renamed from: a */
    public static final void m8211a(@NotNull Function0<? extends InterfaceC2185s> function0, Modifier modifier, C2160f0 c2160f0, @NotNull Function2<? super InterfaceC2195x, ? super C42753b, ? extends InterfaceC3324l0> function2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2002163445);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c2160f0) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                c2160f0 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2002163445, i16, -1, "androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:78)");
            }
            C2172l0.m8107a(C76975c.m241308e(-1488997347, true, new a(c2160f0, modifier, function2, C53493s2.m167631r(function0, interfaceC3048aMo12172C, i16 & 14)), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        Modifier modifier2 = modifier;
        C2160f0 c2160f02 = c2160f0;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(function0, modifier2, c2160f02, function2, i14, i15));
        }
    }
}
