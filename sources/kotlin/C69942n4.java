package kotlin;

import ac.AffiliatesCuratedTripFailureResponseFragment;
import ac.AffiliatesCuratedTripSuccessResponseFragment;
import ac.AffiliatesErrorViewFragment;
import ac.AffiliatesSpannableTextFragment;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.Iterator;
import java.util.List;
import kotlin.C36709a2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p771yb.AffiliatesCuratedTripQuery;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import uz2.AbstractC76863d;
import za3.C87006f;

/* compiled from: CuratedTripsResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lyb/a$d;", "state", "Lkotlin/Function0;", "", "onDismiss", PhoneLaunchActivity.TAG, "(Ln0/d3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lyb/a$b;", "curatedTrip", "j", "(Lyb/a$b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sv1.n4 */
/* loaded from: classes18.dex */
public final class C69942n4 {

    /* compiled from: CuratedTripsResponse.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.n4$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AffiliatesCuratedTripQuery.Data>> f280074d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f280075e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends AbstractC76863d<AffiliatesCuratedTripQuery.Data>> interfaceC53426d3, Function0<Unit> function0) {
            this.f280074d = interfaceC53426d3;
            this.f280075e = function0;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x00fe  */
        /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m218296a(androidx.compose.runtime.InterfaceC3048a r9, int r10) {
            /*
                r8 = this;
                r0 = r10 & 3
                r1 = 2
                if (r0 != r1) goto L10
                boolean r0 = r9.mo12229d()
                if (r0 != 0) goto Lc
                goto L10
            Lc:
                r9.mo12256p()
                return
            L10:
                boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                if (r0 == 0) goto L1f
                r0 = -1
                java.lang.String r1 = "com.eg.shareduicomponents.curatedtrips.CuratedTripsResponse.<anonymous> (CuratedTripsResponse.kt:34)"
                r2 = 1304350916(0x4dbed0c4, float:4.00169088E8)
                androidx.compose.runtime.C3049b.m12472S(r2, r10, r0, r1)
            L1f:
                androidx.compose.ui.Modifier$Companion r10 = androidx.compose.p019ui.Modifier.INSTANCE
                r0 = 1
                r1 = 0
                r2 = 0
                androidx.compose.ui.Modifier r10 = androidx.compose.foundation.layout.C2043r1.m7571f(r10, r2, r0, r1)
                java.lang.String r0 = "tag_curated_trips_home_view_box"
                androidx.compose.ui.Modifier r10 = androidx.compose.p019ui.platform.C3519q2.m15206a(r10, r0)
                n0.d3<uz2.d<yb.a$d>> r0 = r8.f280074d
                kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r8.f280075e
                androidx.compose.ui.c$a r8 = androidx.compose.p019ui.InterfaceC3070c.INSTANCE
                androidx.compose.ui.c r8 = r8.m12812o()
                r1 = 0
                androidx.compose.ui.layout.k0 r8 = androidx.compose.foundation.layout.BoxKt.m7207h(r8, r1)
                int r2 = kotlin.C53447i.m167445a(r9, r1)
                n0.r r4 = r9.mo12239i()
                androidx.compose.ui.Modifier r10 = androidx.compose.p019ui.C3093f.m12883f(r9, r10)
                androidx.compose.ui.node.c$a r5 = androidx.compose.p019ui.node.InterfaceC3377c.INSTANCE
                kotlin.jvm.functions.Function0 r6 = r5.m14357a()
                n0.e r7 = r9.mo12178E()
                if (r7 != 0) goto L58
                kotlin.C53447i.m167447c()
            L58:
                r9.mo12250n()
                boolean r7 = r9.getInserting()
                if (r7 == 0) goto L65
                r9.mo12213V(r6)
                goto L68
            L65:
                r9.mo12241j()
            L68:
                androidx.compose.runtime.a r6 = kotlin.C53451i3.m167455a(r9)
                kotlin.jvm.functions.Function2 r7 = r5.m14361e()
                kotlin.C53451i3.m167457c(r6, r8, r7)
                kotlin.jvm.functions.Function2 r8 = r5.m14363g()
                kotlin.C53451i3.m167457c(r6, r4, r8)
                kotlin.jvm.functions.Function2 r8 = r5.m14358b()
                boolean r4 = r6.getInserting()
                if (r4 != 0) goto L92
                java.lang.Object r4 = r6.mo12199O()
                java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
                boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r7)
                if (r4 != 0) goto La0
            L92:
                java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
                r6.mo12187I(r4)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r6.mo12235g(r2, r8)
            La0:
                kotlin.jvm.functions.Function2 r8 = r5.m14362f()
                kotlin.C53451i3.m167457c(r6, r10, r8)
                androidx.compose.foundation.layout.l r8 = androidx.compose.foundation.layout.C2024l.f10204a
                java.lang.Object r8 = r0.getValue()
                uz2.d r8 = (uz2.AbstractC76863d) r8
                boolean r10 = r8 instanceof uz2.AbstractC76863d.Loading
                if (r10 == 0) goto Lc1
                r8 = 528994074(0x1f87cf1a, float:5.7517345E-20)
                r9.mo12271u(r8)
                kotlin.C90442h1.m218091D(r3, r9, r1, r1)
                r9.mo12262r()
            Lbf:
                r5 = r9
                goto Lf5
            Lc1:
                boolean r10 = r8 instanceof uz2.AbstractC76863d.Success
                if (r10 == 0) goto Le2
                r10 = 529131776(0x1f89e900, float:5.840722E-20)
                r9.mo12271u(r10)
                uz2.d$c r8 = (uz2.AbstractC76863d.Success) r8
                java.lang.Object r8 = r8.mo240752a()
                yb.a$d r8 = (p771yb.AffiliatesCuratedTripQuery.Data) r8
                yb.a$c r8 = r8.getCuratedTrips()
                yb.a$b r8 = r8.getCuratedTrip()
                kotlin.C69942n4.m218293j(r8, r3, r9, r1, r1)
                r9.mo12262r()
                goto Lbf
            Le2:
                r8 = 529338546(0x1f8d10b2, float:5.974344E-20)
                r9.mo12271u(r8)
                r6 = 0
                r7 = 11
                r1 = 0
                r2 = 0
                r4 = 0
                r5 = r9
                kotlin.C36709a2.m109701M(r1, r2, r3, r4, r5, r6, r7)
                r5.mo12262r()
            Lf5:
                r5.mo12244l()
                boolean r8 = androidx.compose.runtime.C3049b.m12463J()
                if (r8 == 0) goto L101
                androidx.compose.runtime.C3049b.m12471R()
            L101:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C69942n4.a.m218296a(androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m218296a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m218289f(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<AffiliatesCuratedTripQuery.Data>> state, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-746042407);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-144592942);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: sv1.i4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69942n4.m218290g();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-746042407, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsResponse (CuratedTripsResponse.kt:27)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "curated_trips_home_view");
            AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(1304350916, true, new a(state, function0), interfaceC3048aMo12172C, 54));
            interfaceC3048aMo12172C.mo12271u(-144560719);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: sv1.j4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69942n4.m218291h();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87006f.m273044b(modifierM15206a, null, (Function0) objMo12199O2, cVar, false, true, interfaceC3048aMo12172C, (AbstractC7990d.c.f41033d << 9) | 221574, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.k4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69942n4.m218292i(state, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m218290g() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m218291h() {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m218292i(InterfaceC53426d3 interfaceC53426d3, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218289f(interfaceC53426d3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m218293j(@NotNull final AffiliatesCuratedTripQuery.CuratedTrip curatedTrip, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        String text;
        AffiliatesSpannableTextFragment affiliatesSpannableTextFragment;
        List<AffiliatesSpannableTextFragment.InlineContent> listM1759a;
        AffiliatesSpannableTextFragment.InlineContent inlineContent;
        Intrinsics.checkNotNullParameter(curatedTrip, "curatedTrip");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1463219035);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(curatedTrip) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1481271286);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: sv1.l4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69942n4.m218295l();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function0<Unit> function02 = function0;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1463219035, i16, -1, "com.eg.shareduicomponents.curatedtrips.HandleCuratedTripSuccessResponse (CuratedTripsResponse.kt:63)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            if (curatedTrip.getAffiliatesCuratedTripSuccessResponseFragment() != null) {
                interfaceC3048aMo12172C.mo12271u(1325386074);
                Iterator<T> it = curatedTrip.getAffiliatesCuratedTripSuccessResponseFragment().m1647b().iterator();
                while (it.hasNext()) {
                    C75879b.m237726J0(interfaceC74590vM234673a, ((AffiliatesCuratedTripSuccessResponseFragment.ImpressionAnalytic) it.next()).getPayload(), null, 2, null);
                }
                C69891g2.m218082y(curatedTrip.getAffiliatesCuratedTripSuccessResponseFragment(), function02, interfaceC3048aMo12172C, i16 & 112, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (curatedTrip.getAffiliatesCuratedTripFailureResponseFragment() != null) {
                interfaceC3048aMo12172C.mo12271u(1325860436);
                Iterator<T> it4 = curatedTrip.getAffiliatesCuratedTripFailureResponseFragment().m1507b().iterator();
                while (it4.hasNext()) {
                    C75879b.m237737N(interfaceC74590vM234673a, null, ((AffiliatesCuratedTripFailureResponseFragment.ImpressionAnalytic) it4.next()).getAffiliatesImpressionAnalyticEventFragment().getPayload(), 1, null);
                }
                String heading = curatedTrip.getAffiliatesCuratedTripFailureResponseFragment().getErrorView().getAffiliatesErrorViewFragment().getHeading();
                AffiliatesErrorViewFragment.Message message = (AffiliatesErrorViewFragment.Message) CollectionsKt.m123365x0(curatedTrip.getAffiliatesCuratedTripFailureResponseFragment().getErrorView().getAffiliatesErrorViewFragment().m1873c(), 0);
                if (message == null || (affiliatesSpannableTextFragment = message.getAffiliatesSpannableTextFragment()) == null || (listM1759a = affiliatesSpannableTextFragment.m1759a()) == null || (inlineContent = (AffiliatesSpannableTextFragment.InlineContent) CollectionsKt.m123365x0(listM1759a, 0)) == null || (text = inlineContent.getText()) == null) {
                    text = "The creator tool failed to load. \n Please try again";
                }
                C36709a2.m109701M(heading, text, function02, null, interfaceC3048aMo12172C, (i16 << 3) & 896, 8);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1326703419);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function0 = function02;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.m4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69942n4.m218294k(curatedTrip, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m218294k(AffiliatesCuratedTripQuery.CuratedTrip curatedTrip, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218293j(curatedTrip, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m218295l() {
        return Unit.f159932a;
    }
}
