package db2;

import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import coil.compose.AsyncImagePainter;
import coil.compose.C8501a;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import db3.C21585p;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p265g9.C29135a;
import p265g9.InterfaceC29139e;
import p469o9.C57178i;
import p509p9.EnumC59715h;
import p607t1.C71323b;
import p607t1.C71326e;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;
import rr1.IconVO;
import ta2.C72049a;
import va2.C77515b;
import va2.C77517d;
import va2.EnumC77514a;

/* compiled from: TripsFullBleedImageCard.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u001a_\u0010\r\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u000f\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"", "title", "subtitle1", "imageUrl", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "", "Lrr1/c;", "icons", "subtitle2", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "i", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", IconElement.JSON_PROPERTY_ICON, "g", "(Lrr1/c;Landroidx/compose/runtime/a;I)V", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: db2.a0 */
/* loaded from: classes19.dex */
public final class C21536a0 {

    /* compiled from: TripsFullBleedImageCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: db2.a0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f74389d;

        /* renamed from: e */
        public final /* synthetic */ List<IconVO> f74390e;

        /* renamed from: f */
        public final /* synthetic */ String f74391f;

        /* renamed from: g */
        public final /* synthetic */ String f74392g;

        /* renamed from: h */
        public final /* synthetic */ String f74393h;

        /* compiled from: TripsFullBleedImageCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: db2.a0$a$a, reason: collision with other inner class name */
        public static final class C89626a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final C89626a f74394d = new C89626a();

            /* renamed from: a */
            public final void m63266a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m63266a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: TripsFullBleedImageCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: db2.a0$a$b */
        public static final class b implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final b f74395d = new b();

            /* renamed from: a */
            public final void m63267a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                C3660f.m15637p(constrainAs, constrainAs.getParent().getStart(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m63267a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: db2.a0$a$c */
        public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f74396d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C3673l0 c3673l0) {
                super(1);
                this.f74396d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f74396d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: db2.a0$a$d */
        public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f74397d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f74398e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f74399f;

            /* renamed from: g */
            public final /* synthetic */ List f74400g;

            /* renamed from: h */
            public final /* synthetic */ String f74401h;

            /* renamed from: i */
            public final /* synthetic */ String f74402i;

            /* renamed from: j */
            public final /* synthetic */ String f74403j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, List list, String str, String str2, String str3) {
                super(2);
                this.f74398e = constraintLayoutScope;
                this.f74399f = function0;
                this.f74400g = list;
                this.f74401h = str;
                this.f74402i = str2;
                this.f74403j = str3;
                this.f74397d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                int helpersHashCode = this.f74398e.getHelpersHashCode();
                this.f74398e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f74398e;
                interfaceC3048a.mo12271u(-824680822);
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                List list = this.f74400g;
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(250496628);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = C89626a.f74394d;
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C21536a0.m63259i(list, constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O), interfaceC3048a, 0);
                String str = this.f74401h;
                String str2 = this.f74402i;
                String str3 = this.f74403j;
                interfaceC3048a.mo12271u(250507574);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = b.f74395d;
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C21536a0.m63255e(str, str2, str3, constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O2), interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                if (this.f74398e.getHelpersHashCode() != helpersHashCode) {
                    this.f74399f.invoke();
                }
            }
        }

        public a(String str, List<IconVO> list, String str2, String str3, String str4) {
            this.f74389d = str;
            this.f74390e = list;
            this.f74391f = str2;
            this.f74392g = str3;
            this.f74393h = str4;
        }

        /* renamed from: a */
        public final void m63265a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(411087690, i14, -1, "com.eg.shareduicomponents.legacy.trips.TripsFullBleedImageCard.<anonymous> (TripsFullBleedImageCard.kt:55)");
            }
            C57178i c57178iM178252a = new C57178i.a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).m178255d(this.f74389d).m178264m(C18515R.drawable.image__missing__fill).m178260i(C18515R.drawable.image__missing__fill).m178273v(EnumC59715h.FILL).m178254c(true).m178252a();
            InterfaceC29139e interfaceC29139eM86713a = (InterfaceC29139e) interfaceC3048a.mo12231e(C21585p.m63429j());
            interfaceC3048a.mo12271u(-1635330452);
            if (interfaceC29139eM86713a == null) {
                interfaceC29139eM86713a = C29135a.m86713a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            }
            interfaceC3048a.mo12262r();
            AsyncImagePainter asyncImagePainterM34558d = C8501a.m34558d(c57178iM178252a, interfaceC29139eM86713a, null, null, null, 0, interfaceC3048a, 0, 60);
            Modifier.Companion companion = Modifier.INSTANCE;
            ImageKt.m6659a(asyncImagePainterM34558d, null, C77517d.m243247d(C2043r1.m7571f(companion, 0.0f, 1, null), C72049a.m224845b(AbstractC3154b0.INSTANCE, C77517d.m243245b(interfaceC3048a, 0)), 0.0f, 0, 6, null), null, InterfaceC3323l.INSTANCE.m14103a(), 0.0f, null, interfaceC3048a, 24624, 104);
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            List<IconVO> list = this.f74390e;
            String str = this.f74391f;
            String str2 = this.f74392g;
            String str3 = this.f74393h;
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7571f, false, new c(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new d(constraintLayoutScope, 6, pairM15574j.m122968b(), list, str, str2, str3)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m63265a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m63255e(final String str, final String str2, final String str3, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1984334521);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1984334521, i15, -1, "com.eg.shareduicomponents.legacy.trips.BottomText (TripsFullBleedImageCard.kt:122)");
            }
            Modifier modifierM7351n = C1998d1.m7351n(modifier, C71327f.m223050a(C18515R.dimen.scrim__bottom__spacing_inner_horiz, interfaceC3048aMo12172C, 0), C71327f.m223050a(C18515R.dimen.scrim__bottom__spacing_inner_top, interfaceC3048aMo12172C, 0), C71327f.m223050a(C18515R.dimen.scrim__bottom__spacing_inner_horiz, interfaceC3048aMo12172C, 0), C71327f.m223050a(C18515R.dimen.scrim__bottom__spacing_inner_bottom, interfaceC3048aMo12172C, 0));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i16 = i15;
            C2711a4.m10603b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C77515b.m243243b(EnumC77514a.f316049g, interfaceC3048aMo12172C, 6), interfaceC3048aMo12172C, i15 & 14, 0, 65534);
            interfaceC3048aMo12172C.mo12271u(-145383109);
            if (str2 != null) {
                TextStyle textStyleM243243b = C77515b.m243243b(EnumC77514a.f316050h, interfaceC3048aMo12172C, 6);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__1x, interfaceC3048aMo12172C, 0)), interfaceC3048aMo12172C, 0);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM243243b, interfaceC3048a2, (i16 >> 3) & 14, 0, 65534);
                if (str3 != null) {
                    C2711a4.m10603b(str3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM243243b, interfaceC3048a2, (i16 >> 6) & 14, 0, 65534);
                }
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: db2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21536a0.m63256f(str, str2, str3, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m63256f(String str, String str2, String str3, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m63255e(str, str2, str3, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m63257g(final IconVO iconVO, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1793079898);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(iconVO) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1793079898, i15, -1, "com.eg.shareduicomponents.legacy.trips.CardIcon (TripsFullBleedImageCard.kt:109)");
            }
            C2801r1.m11139a(C71326e.m223049c(iconVO.getId(), interfaceC3048aMo12172C, 0), iconVO.getContentDescription(), C1998d1.m7348k(C1882e.m6777c(C2043r1.m7587v(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.icon__m__sizing, interfaceC3048aMo12172C, 0)), C71323b.m223039a(C18515R.color.badge__lob__background_color, interfaceC3048aMo12172C, 0), C2329e.m8723g()), C71327f.m223050a(C18515R.dimen.spacing__1x, interfaceC3048aMo12172C, 0)), C71323b.m223039a(C18515R.color.badge__lob__text_color, interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: db2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21536a0.m63258h(iconVO, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m63258h(IconVO iconVO, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m63257g(iconVO, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m63259i(final List<IconVO> list, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1252995399);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1252995399, i15, -1, "com.eg.shareduicomponents.legacy.trips.IconRow (TripsFullBleedImageCard.kt:99)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(modifier, C71327f.m223050a(C18515R.dimen.card__spacing_inner, interfaceC3048aMo12172C, 0));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C71327f.m223050a(C18515R.dimen.sizing__2x, interfaceC3048aMo12172C, 0)), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1935117114);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                m63257g((IconVO) it.next(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: db2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21536a0.m63260j(list, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m63260j(List list, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m63259i(list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0146  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m63261k(@org.jetbrains.annotations.NotNull final java.lang.String r19, final java.lang.String r20, final java.lang.String r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.p019ui.Modifier r23, java.util.List<rr1.IconVO> r24, java.lang.String r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: db2.C21536a0.m63261k(java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, java.util.List, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m63262l(String str, String str2, String str3, Function0 function0, Modifier modifier, List list, String str4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m63261k(str, str2, str3, function0, modifier, list, str4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
