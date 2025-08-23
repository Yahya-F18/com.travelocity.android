package nq2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.AbstractC3668j;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expedia.cars.utils.FareFinderTestTags;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18515R;
import dd3.EnumC21643f;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import uz2.AbstractC76863d;

/* compiled from: SearchPlayback.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\u001aE\u0010\u000b\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aG\u0010\u000e\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lnq2/k;", "state", "Lnq2/a;", "clickType", "Lkotlin/Function0;", "", "onEditClicked", "", "isSupportMultiLinesText", "g", "(Ln0/d3;Lnq2/a;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;II)V", "searchPlaybackData", "i", "(Lkotlin/jvm/functions/Function0;Ln0/d3;Lnq2/a;ZLandroidx/compose/runtime/a;II)V", "n", "(Landroidx/compose/runtime/a;I)V", "targetType", "q", "(Lnq2/a;Lnq2/a;)Z", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nq2.j */
/* loaded from: classes2.dex */
public final class C55905j {

    /* compiled from: SearchPlayback.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nq2.j$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<Data>> f221816d;

        /* renamed from: e */
        public final /* synthetic */ float f221817e;

        /* renamed from: f */
        public final /* synthetic */ float f221818f;

        /* renamed from: g */
        public final /* synthetic */ float f221819g;

        /* renamed from: h */
        public final /* synthetic */ boolean f221820h;

        /* renamed from: i */
        public final /* synthetic */ EnumC55896a f221821i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f221822j;

        /* renamed from: k */
        public final /* synthetic */ float f221823k;

        /* compiled from: SearchPlayback.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nq2.j$a$a, reason: collision with other inner class name */
        public static final class C90013a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ float f221824d;

            /* renamed from: e */
            public final /* synthetic */ C3662g f221825e;

            /* renamed from: f */
            public final /* synthetic */ float f221826f;

            /* renamed from: g */
            public final /* synthetic */ float f221827g;

            public C90013a(float f14, C3662g c3662g, float f15, float f16) {
                this.f221824d = f14;
                this.f221825e = c3662g;
                this.f221826f = f15;
                this.f221827g = f16;
            }

            /* renamed from: a */
            public final void m174452a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), this.f221824d, 0.0f, 4, null);
                C3660f.m15637p(constrainAs, constrainAs.getParent().getStart(), this.f221825e.getStart(), this.f221826f, this.f221827g, 0.0f, 0.0f, 0.0f, 112, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m174452a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: SearchPlayback.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nq2.j$a$b */
        public static final class b implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f221828d;

            /* renamed from: e */
            public final /* synthetic */ C3662g f221829e;

            /* renamed from: f */
            public final /* synthetic */ float f221830f;

            /* renamed from: g */
            public final /* synthetic */ float f221831g;

            /* renamed from: h */
            public final /* synthetic */ float f221832h;

            public b(C3662g c3662g, C3662g c3662g2, float f14, float f15, float f16) {
                this.f221828d = c3662g;
                this.f221829e = c3662g2;
                this.f221830f = f14;
                this.f221831g = f15;
                this.f221832h = f16;
            }

            /* renamed from: a */
            public final void m174453a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                AbstractC3668j.HorizontalAnchor bottom = this.f221828d.getBottom();
                AbstractC3668j.VerticalAnchor start = constrainAs.getParent().getStart();
                AbstractC3668j.HorizontalAnchor bottom2 = constrainAs.getParent().getBottom();
                AbstractC3668j.VerticalAnchor start2 = this.f221829e.getStart();
                float f14 = this.f221830f;
                float f15 = this.f221831g;
                constrainAs.m15651q(start, bottom, start2, bottom2, (16128 & 16) != 0 ? C42759h.m134762p(0) : f14, (16128 & 32) != 0 ? C42759h.m134762p(0) : f15, (16128 & 64) != 0 ? C42759h.m134762p(0) : f15, (16128 & 128) != 0 ? C42759h.m134762p(0) : this.f221832h, (16128 & 256) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 512) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 1024) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 2048) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 4096) != 0 ? 0.5f : 0.0f, (16128 & Segment.SIZE) != 0 ? 0.5f : 0.0f);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m174453a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: SearchPlayback.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nq2.j$a$c */
        public static final class c implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f221833d;

            public c(Function0<Unit> function0) {
                this.f221833d = function0;
            }

            /* renamed from: a */
            public final void m174454a() {
                this.f221833d.invoke();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m174454a();
                return Unit.f159932a;
            }
        }

        /* compiled from: SearchPlayback.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nq2.j$a$d */
        public static final class d implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ float f221834d;

            public d(float f14) {
                this.f221834d = f14;
            }

            /* renamed from: a */
            public final void m174455a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), this.f221834d, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m174455a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nq2.j$a$e */
        public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f221835d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(C3673l0 c3673l0) {
                super(1);
                this.f221835d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f221835d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: nq2.j$a$f */
        public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f221836d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f221837e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f221838f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53426d3 f221839g;

            /* renamed from: h */
            public final /* synthetic */ float f221840h;

            /* renamed from: i */
            public final /* synthetic */ float f221841i;

            /* renamed from: j */
            public final /* synthetic */ float f221842j;

            /* renamed from: k */
            public final /* synthetic */ boolean f221843k;

            /* renamed from: l */
            public final /* synthetic */ EnumC55896a f221844l;

            /* renamed from: m */
            public final /* synthetic */ Function0 f221845m;

            /* renamed from: n */
            public final /* synthetic */ float f221846n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, InterfaceC53426d3 interfaceC53426d3, float f14, float f15, float f16, boolean z14, EnumC55896a enumC55896a, Function0 function02, float f17) {
                super(2);
                this.f221837e = constraintLayoutScope;
                this.f221838f = function0;
                this.f221839g = interfaceC53426d3;
                this.f221840h = f14;
                this.f221841i = f15;
                this.f221842j = f16;
                this.f221843k = z14;
                this.f221844l = enumC55896a;
                this.f221845m = function02;
                this.f221846n = f17;
                this.f221836d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            /* JADX WARN: Removed duplicated region for block: B:50:0x035b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke(androidx.compose.runtime.InterfaceC3048a r46, int r47) {
                /*
                    Method dump skipped, instructions count: 1038
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: nq2.C55905j.a.f.invoke(androidx.compose.runtime.a, int):void");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends AbstractC76863d<Data>> interfaceC53426d3, float f14, float f15, float f16, boolean z14, EnumC55896a enumC55896a, Function0<Unit> function0, float f17) {
            this.f221816d = interfaceC53426d3;
            this.f221817e = f14;
            this.f221818f = f15;
            this.f221819g = f16;
            this.f221820h = z14;
            this.f221821i = enumC55896a;
            this.f221822j = function0;
            this.f221823k = f17;
        }

        /* renamed from: a */
        public final void m174451a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(860609972, i14, -1, "com.eg.shareduicomponents.searchtools.search.SearchPlaybackInternal.<anonymous> (SearchPlayback.kt:98)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), FareFinderTestTags.SearchPlaybackContainer);
            InterfaceC53426d3<AbstractC76863d<Data>> interfaceC53426d3 = this.f221816d;
            float f14 = this.f221817e;
            float f15 = this.f221818f;
            float f16 = this.f221819g;
            boolean z14 = this.f221820h;
            EnumC55896a enumC55896a = this.f221821i;
            Function0<Unit> function0 = this.f221822j;
            float f17 = this.f221823k;
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM15206a, false, new e(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new f(constraintLayoutScope, 6, pairM15574j.m122968b(), interfaceC53426d3, f14, f15, f16, z14, enumC55896a, function0, f17)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m174451a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SearchPlayback.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nq2.j$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f221847d;

        /* renamed from: e */
        public final /* synthetic */ float f221848e;

        /* renamed from: f */
        public final /* synthetic */ float f221849f;

        public b(float f14, float f15, float f16) {
            this.f221847d = f14;
            this.f221848e = f15;
            this.f221849f = f16;
        }

        /* renamed from: a */
        public final void m174456a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2146246833, i14, -1, "com.eg.shareduicomponents.searchtools.search.SearchPlaybackLoading.<anonymous> (SearchPlayback.kt:237)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "loadingView");
            float f14 = this.f221847d;
            float f15 = this.f221848e;
            float f16 = this.f221849f;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C2049t1.m7612a(C2043r1.m7574i(companion, f14), interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C2049t1.m7612a(C2043r1.m7557A(companion, f16), interfaceC3048a, 0);
            C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048a, 6, 6);
            interfaceC3048a.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion, f15), interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2049t1.m7612a(C2043r1.m7557A(companion, f16), interfaceC3048a, 0);
            C18449p0.m46231a(EnumC21643f.f74847e, null, null, interfaceC3048a, 6, 6);
            interfaceC3048a.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion, f14), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m174456a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SearchPlayback.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nq2.j$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f221850a;

        static {
            int[] iArr = new int[EnumC55896a.values().length];
            try {
                iArr[EnumC55896a.f221788d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC55896a.f221789e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f221850a = iArr;
        }
    }

    /* renamed from: g */
    public static final void m174440g(@NotNull InterfaceC53426d3<? extends AbstractC76863d<Data>> state, EnumC55896a enumC55896a, @NotNull Function0<Unit> onEditClicked, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC53426d3<? extends AbstractC76863d<Data>> interfaceC53426d3;
        Function0<Unit> function0;
        final EnumC55896a enumC55896a2;
        final boolean z15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onEditClicked, "onEditClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(783587156);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC55896a) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onEditClicked) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC53426d3 = state;
            function0 = onEditClicked;
            z15 = z14;
            enumC55896a2 = enumC55896a;
        } else {
            if (i17 != 0) {
                enumC55896a = EnumC55896a.f221789e;
            }
            EnumC55896a enumC55896a3 = enumC55896a;
            boolean z16 = i18 != 0 ? false : z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(783587156, i16, -1, "com.eg.shareduicomponents.searchtools.search.SearchPlayback (SearchPlayback.kt:51)");
            }
            AbstractC76863d<Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(414743500);
                int i19 = i16 << 3;
                interfaceC53426d3 = state;
                function0 = onEditClicked;
                m174442i(function0, interfaceC53426d3, enumC55896a3, z16, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | (i19 & 112) | (i19 & 896) | (i16 & 7168), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC53426d3 = state;
                function0 = onEditClicked;
                if (value instanceof AbstractC76863d.Error) {
                    interfaceC3048aMo12172C.mo12271u(414873266);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Loading)) {
                        interfaceC3048aMo12172C.mo12271u(-540812001);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(414908389);
                    m174447n(interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            enumC55896a2 = enumC55896a3;
            z15 = z16;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function0<Unit> function02 = function0;
            final InterfaceC53426d3<? extends AbstractC76863d<Data>> interfaceC53426d32 = interfaceC53426d3;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nq2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55905j.m174441h(interfaceC53426d32, enumC55896a2, function02, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m174441h(InterfaceC53426d3 interfaceC53426d3, EnumC55896a enumC55896a, Function0 function0, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m174440g(interfaceC53426d3, enumC55896a, function0, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0145  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m174442i(kotlin.jvm.functions.Function0<kotlin.Unit> r25, kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<nq2.Data>> r26, final nq2.EnumC55896a r27, boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nq2.C55905j.m174442i(kotlin.jvm.functions.Function0, n0.d3, nq2.a, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m174443j() {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m174444k(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m174445l(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m174446m(Function0 function0, InterfaceC53426d3 interfaceC53426d3, EnumC55896a enumC55896a, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m174442i(function0, interfaceC53426d3, enumC55896a, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m174447n(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(962743023);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(962743023, i14, -1, "com.eg.shareduicomponents.searchtools.search.SearchPlaybackLoading (SearchPlayback.kt:231)");
            }
            C18436j.m46020j(true, null, null, null, null, false, false, false, null, null, C76975c.m241308e(2146246833, true, new b(C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), C71327f.m223050a(C18515R.dimen.spacing__half, interfaceC3048aMo12172C, 0), C71327f.m223050a(C18515R.dimen.search_playback__spacing_inner_vert, interfaceC3048aMo12172C, 0)), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6, 6, 1022);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nq2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55905j.m174448o(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m174448o(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m174447n(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final boolean m174450q(EnumC55896a enumC55896a, EnumC55896a enumC55896a2) {
        int i14 = c.f221850a[enumC55896a2.ordinal()];
        if (i14 == 1) {
            return true;
        }
        if (i14 == 2) {
            return enumC55896a == EnumC55896a.f221789e;
        }
        throw new NoWhenBranchMatchedException();
    }
}
