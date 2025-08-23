package pw2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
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
import aw2.C5500e3;
import com.expediagroup.egds.components.core.composables.C18464v;
import com.expediagroup.egds.tokens.C18518c;
import e60.TripsItemCardMedia;
import hw2.C33236w;
import hw2.InterfaceC33205b;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pw2.C61504y3;
import s72.C68042r;
import tz2.InterfaceC74590v;
import u90.TripsUIBookableItineraryItemCard;
import wt2.C80871f;
import wt2.InterfaceC80867b;

/* compiled from: TripsUIBookableItineraryItemCard.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lu90/w;", "item", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "", "onSavedChange", "Ltz2/v;", "tracking", "Lwt2/b;", "navigator", "q", "(Lu90/w;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Ltz2/v;Lwt2/b;Landroidx/compose/runtime/a;II)V", "k", "(Lu90/w;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lu90/w$c;", "primer", "i", "(Lu90/w$c;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.y3 */
/* loaded from: classes2.dex */
public final class C61504y3 {

    /* compiled from: TripsUIBookableItineraryItemCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.y3$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74590v f244535d;

        /* renamed from: e */
        public final /* synthetic */ TripsUIBookableItineraryItemCard f244536e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC80867b f244537f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Boolean, Unit> f244538g;

        /* compiled from: TripsUIBookableItineraryItemCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.y3$a$a, reason: collision with other inner class name */
        public static final class C90053a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f244539d;

            /* renamed from: e */
            public final /* synthetic */ float f244540e;

            public C90053a(C3662g c3662g, float f14) {
                this.f244539d = c3662g;
                this.f244540e = f14;
            }

            /* renamed from: a */
            public final void m192062a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f244539d.getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f244539d.getEnd(), this.f244540e, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m192062a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: TripsUIBookableItineraryItemCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.y3$a$b */
        public static final class b implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final b f244541d = new b();

            /* renamed from: a */
            public final void m192063a(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241600E0(semantics, 1.0f);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m192063a(interfaceC77038w);
                return Unit.f159932a;
            }
        }

        /* compiled from: TripsUIBookableItineraryItemCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.y3$a$c */
        public static final class c implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f244542d;

            public c(C3662g c3662g) {
                this.f244542d = c3662g;
            }

            /* renamed from: a */
            public final void m192064a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f244542d.getEnd(), 0.0f, 0.0f, 6, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m192064a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: TripsUIBookableItineraryItemCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.y3$a$d */
        public static final class d implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final d f244543d = new d();

            /* renamed from: a */
            public final void m192065a(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241598D0(semantics, true);
                C77035t.m241600E0(semantics, 0.0f);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m192065a(interfaceC77038w);
                return Unit.f159932a;
            }
        }

        /* compiled from: TripsUIBookableItineraryItemCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.y3$a$e */
        public static final class e implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f244544d;

            public e(C3662g c3662g) {
                this.f244544d = c3662g;
            }

            /* renamed from: a */
            public final void m192066a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f244544d.getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m192066a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: TripsUIBookableItineraryItemCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.y3$a$f */
        public static final class f implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final f f244545d = new f();

            /* renamed from: a */
            public final void m192067a(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241675z(semantics);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m192067a(interfaceC77038w);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.y3$a$g */
        public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f244546d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(C3673l0 c3673l0) {
                super(1);
                this.f244546d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f244546d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: pw2.y3$a$h */
        public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f244547d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f244548e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f244549f;

            /* renamed from: g */
            public final /* synthetic */ TripsUIBookableItineraryItemCard f244550g;

            /* renamed from: h */
            public final /* synthetic */ Function1 f244551h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, TripsUIBookableItineraryItemCard tripsUIBookableItineraryItemCard, Function1 function1) {
                super(2);
                this.f244548e = constraintLayoutScope;
                this.f244549f = function0;
                this.f244550g = tripsUIBookableItineraryItemCard;
                this.f244551h = function1;
                this.f244547d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                InterfaceC33205b interfaceC33205b;
                float fM48120B5;
                TripsItemCardMedia tripsItemCardMedia;
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                int helpersHashCode = this.f244548e.getHelpersHashCode();
                this.f244548e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f244548e;
                interfaceC3048a.mo12271u(-1089345584);
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                C3662g c3662gM15585c = c3648aM15582q.m15585c();
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-866422596);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new e(c3662gM15584b);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
                interfaceC3048a.mo12271u(-866410876);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = f.f244545d;
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM15580o, false, (Function1) objMo12199O2, 1, null);
                TripsUIBookableItineraryItemCard.Media media = this.f244550g.getMedia();
                InterfaceC33205b interfaceC33205bM98359a = (media == null || (tripsItemCardMedia = media.getTripsItemCardMedia()) == null) ? null : InterfaceC33205b.INSTANCE.m98359a(tripsItemCardMedia);
                if (interfaceC33205bM98359a instanceof InterfaceC33205b.CardGallery) {
                    interfaceC3048a.mo12271u(-866400015);
                    C33236w.m98398M(interfaceC33205bM98359a, modifierM241498f, false, interfaceC3048a, 0, 4);
                    interfaceC3048a.mo12262r();
                    interfaceC33205b = interfaceC33205bM98359a;
                } else if (interfaceC33205bM98359a instanceof InterfaceC33205b.CardImage) {
                    interfaceC3048a.mo12271u(-866392593);
                    interfaceC33205b = interfaceC33205bM98359a;
                    C33236w.m98403R(((InterfaceC33205b.CardImage) interfaceC33205bM98359a).getImage(), modifierM241498f, false, interfaceC3048a, 0, 4);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC33205b = interfaceC33205bM98359a;
                    interfaceC3048a.mo12271u(-1088160052);
                    C18518c c18518c = C18518c.f60317a;
                    int i15 = C18518c.f60318b;
                    BoxKt.m7200a(C2043r1.m7557A(C1998d1.m7352o(modifierM241498f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 11, null), c18518c.m48508y4(interfaceC3048a, i15)), interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                }
                C18518c c18518c2 = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                float fM48517z5 = c18518c2.m48517z5(interfaceC3048a, i16);
                boolean zM191759w = C61364d1.m191759w(this.f244550g.getSaveToggle());
                String strM191747k = C61364d1.m191747k(this.f244550g.getSaveToggle());
                String strM191758v = C61364d1.m191758v(this.f244550g.getSaveToggle());
                interfaceC3048a.mo12271u(-866349768);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12277w(fM48517z5);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new C90053a(c3662gM15583a, fM48517z5);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O3);
                interfaceC3048a.mo12271u(-866343067);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = b.f244541d;
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                C18464v.m46459d(C77028m.m241498f(modifierM15580o2, false, (Function1) objMo12199O4, 1, null), zM191759w, this.f244551h, strM191747k, strM191758v, "", "", interfaceC3048a, 1769472, 0);
                if (interfaceC33205b == null) {
                    interfaceC3048a.mo12271u(-866338249);
                    fM48120B5 = c18518c2.m48461s5(interfaceC3048a, i16);
                } else {
                    interfaceC3048a.mo12271u(-866337417);
                    fM48120B5 = c18518c2.m48120B5(interfaceC3048a, i16);
                }
                interfaceC3048a.mo12262r();
                float f14 = fM48120B5;
                TripsUIBookableItineraryItemCard tripsUIBookableItineraryItemCard = this.f244550g;
                interfaceC3048a.mo12271u(-866332201);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(c3662gM15583a);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O5 == companion2.m12453a()) {
                    objMo12199O5 = new c(c3662gM15583a);
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM7352o = C1998d1.m7352o(constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O5), f14, 0.0f, 0.0f, 0.0f, 14, null);
                interfaceC3048a.mo12271u(-866320411);
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (objMo12199O6 == companion2.m12453a()) {
                    objMo12199O6 = d.f244543d;
                    interfaceC3048a.mo12187I(objMo12199O6);
                }
                interfaceC3048a.mo12262r();
                C61504y3.m192047k(tripsUIBookableItineraryItemCard, C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O6, 1, null), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
                if (this.f244548e.getHelpersHashCode() != helpersHashCode) {
                    this.f244549f.invoke();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC74590v interfaceC74590v, TripsUIBookableItineraryItemCard tripsUIBookableItineraryItemCard, InterfaceC80867b interfaceC80867b, Function1<? super Boolean, Unit> function1) {
            this.f244535d = interfaceC74590v;
            this.f244536e = tripsUIBookableItineraryItemCard;
            this.f244537f = interfaceC80867b;
            this.f244538g = function1;
        }

        /* renamed from: i */
        public static final Unit m192059i(InterfaceC74590v interfaceC74590v, TripsUIBookableItineraryItemCard tripsUIBookableItineraryItemCard, InterfaceC80867b interfaceC80867b) {
            C68042r.m213549l(interfaceC74590v, tripsUIBookableItineraryItemCard.getAction().getUiLinkAction().getAnalytics().getClientSideAnalytics());
            interfaceC80867b.navigate(C80871f.m255877h(tripsUIBookableItineraryItemCard.getAction().getUiLinkAction()));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m192060k(TripsUIBookableItineraryItemCard tripsUIBookableItineraryItemCard, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibility = tripsUIBookableItineraryItemCard.getAction().getUiLinkAction().getAccessibility();
            if (accessibility != null) {
                C77035t.m241632d0(semantics, accessibility);
            }
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            C77035t.m241600E0(semantics, 2.0f);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m192061h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(646445874, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIBookableItineraryItemCard.<anonymous> (TripsUIBookableItineraryItemCard.kt:80)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1445298003);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f244535d) | interfaceC3048a.mo12203Q(this.f244536e) | interfaceC3048a.mo12203Q(this.f244537f);
            final InterfaceC74590v interfaceC74590v = this.f244535d;
            final TripsUIBookableItineraryItemCard tripsUIBookableItineraryItemCard = this.f244536e;
            final InterfaceC80867b interfaceC80867b = this.f244537f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: pw2.w3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61504y3.a.m192059i(interfaceC74590v, tripsUIBookableItineraryItemCard, interfaceC80867b);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null);
            interfaceC3048a.mo12271u(-1445286742);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f244536e);
            final TripsUIBookableItineraryItemCard tripsUIBookableItineraryItemCard2 = this.f244536e;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: pw2.x3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61504y3.a.m192060k(tripsUIBookableItineraryItemCard2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM8471d, false, (Function1) objMo12199O2, 1, null);
            TripsUIBookableItineraryItemCard tripsUIBookableItineraryItemCard3 = this.f244536e;
            Function1<Boolean, Unit> function1 = this.f244538g;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7573h(companion, 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O3;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion3.m12453a()) {
                objMo12199O4 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O4;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (objMo12199O5 == companion3.m12453a()) {
                objMo12199O5 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O5, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7348k, false, new g(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new h(constraintLayoutScope, 0, pairM15574j.m122968b(), tripsUIBookableItineraryItemCard3, function1)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m192061h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m192045i(final TripsUIBookableItineraryItemCard.ItemPricePrimer itemPricePrimer, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-862639189);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(itemPricePrimer) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-862639189, i16, -1, "com.eg.shareduicomponents.trips.tripItinerary.BookableTripItemPrice (TripsUIBookableItineraryItemCard.kt:233)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "BookableTripItemPrice");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C5500e3.m25343o0(itemPricePrimer.getTripItemPricePrimer(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.v3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61504y3.m192046j(itemPricePrimer, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m192046j(TripsUIBookableItineraryItemCard.ItemPricePrimer itemPricePrimer, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m192045i(itemPricePrimer, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m192047k(final u90.TripsUIBookableItineraryItemCard r24, androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61504y3.m192047k(u90.w, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m192048l(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m192049m(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m192050n(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m192051o(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m192052p(TripsUIBookableItineraryItemCard tripsUIBookableItineraryItemCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m192047k(tripsUIBookableItineraryItemCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0192  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m192053q(@org.jetbrains.annotations.NotNull final u90.TripsUIBookableItineraryItemCard r23, androidx.compose.p019ui.Modifier r24, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r25, tz2.InterfaceC74590v r26, wt2.InterfaceC80867b r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61504y3.m192053q(u90.w, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, tz2.v, wt2.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m192054r(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m192055s(TripsUIBookableItineraryItemCard tripsUIBookableItineraryItemCard, Modifier modifier, Function1 function1, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m192053q(tripsUIBookableItineraryItemCard, modifier, function1, interfaceC74590v, interfaceC80867b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
