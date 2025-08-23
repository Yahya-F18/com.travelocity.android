package kotlin;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.google.gson.JsonSyntaxException;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C57055e0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l72.InterfaceC43220i;
import org.jetbrains.annotations.NotNull;
import p358jt.HelpCenterBookingViewQuery;
import p658v0.C76975c;

/* compiled from: HelpCenterTripBookingCardView.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aC\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Ljt/i$f;", "data", "Ll72/i;", "actionHandler", "Lkotlin/Function0;", "Ln0/i1;", "", "isVAEnabled", "", "e", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Ll72/i;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o72.e0 */
/* loaded from: classes19.dex */
public final class C57055e0 {

    /* compiled from: HelpCenterTripBookingCardView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: o72.e0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ HelpCenterBookingViewQuery.TripBooking f226135d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC43220i f226136e;

        /* renamed from: f */
        public final /* synthetic */ Function0<InterfaceC53449i1<Boolean>> f226137f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f226138g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(HelpCenterBookingViewQuery.TripBooking tripBooking, InterfaceC43220i interfaceC43220i, Function0<? extends InterfaceC53449i1<Boolean>> function0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f226135d = tripBooking;
            this.f226136e = interfaceC43220i;
            this.f226137f = function0;
            this.f226138g = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m177882h(InterfaceC53449i1 interfaceC53449i1) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m177883g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) throws JsonSyntaxException {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2015580713, i14, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripBookingDetailsCardView.<anonymous> (HelpCenterTripBookingCardView.kt:40)");
            }
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            HelpCenterBookingViewQuery.TripBooking tripBooking = this.f226135d;
            InterfaceC43220i interfaceC43220i = this.f226136e;
            Function0<InterfaceC53449i1<Boolean>> function0 = this.f226137f;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f226138g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, bVarM12804g, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C57091q0.m177967b(tripBooking, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(1692167871);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: o72.d0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C57055e0.a.m177882h(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C57075l.m177935d(tripBooking, interfaceC43220i, function0, (Function0) objMo12199O, interfaceC3048a, 3072);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws JsonSyntaxException {
            m177883g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m177876e(@NotNull final Modifier modifier, final List<HelpCenterBookingViewQuery.TripBooking> list, @NotNull final InterfaceC43220i actionHandler, @NotNull final Function0<? extends InterfaceC53449i1<Boolean>> isVAEnabled, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(isVAEnabled, "isVAEnabled");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1503077269);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(isVAEnabled) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1503077269, i16, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripBookingDetailsCardView (HelpCenterTripBookingCardView.kt:26)");
            }
            List<HelpCenterBookingViewQuery.TripBooking> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o72.z
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C57055e0.m177877f(modifier, list, actionHandler, isVAEnabled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            HelpCenterBookingViewQuery.TripBooking tripBooking = (HelpCenterBookingViewQuery.TripBooking) CollectionsKt.firstOrNull(list);
            if (tripBooking == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: o72.a0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C57055e0.m177878g(modifier, list, actionHandler, isVAEnabled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12271u(-1358185625);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C18436j.m46020j(true, C3080h.m12843a(C2043r1.m7574i(C2043r1.m7557A(C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, c18518c.m48215N4(interfaceC3048aMo12172C, i17), 7, null), c18518c.m48287W4(interfaceC3048aMo12172C, i17)), c18518c.m48271U4(interfaceC3048aMo12172C, i17)), C2329e.m8720d(c18518c.m48215N4(interfaceC3048aMo12172C, i17))), null, null, null, false, false, false, null, null, C76975c.m241308e(-2015580713, true, new a(tripBooking, actionHandler, isVAEnabled, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6, 6, 1020);
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(-1358157606);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: o72.b0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57055e0.m177879h(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function0 function0 = (Function0) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                int i18 = i16 >> 3;
                C57114y.m178009g(tripBooking, actionHandler, isVAEnabled, function0, interfaceC3048aMo12172C, (i18 & 112) | 3072 | (i18 & 896));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: o72.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57055e0.m177880i(modifier, list, actionHandler, isVAEnabled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m177877f(Modifier modifier, List list, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177876e(modifier, list, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m177878g(Modifier modifier, List list, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177876e(modifier, list, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m177879h(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m177880i(Modifier modifier, List list, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177876e(modifier, list, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
