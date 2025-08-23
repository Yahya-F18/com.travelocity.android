package kotlin;

import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import hz2.C33414c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l72.InterfaceC43220i;
import lt.BookingActionFragment;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p358jt.HelpCenterTripViewQuery;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qq1.C62931l;
import ri2.C65483a;
import rz2.C66892f0;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: HelpCenterTripEmptyView.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a;\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e²\u0006\u000e\u0010\r\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ljt/l$j;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Ll72/i;", "actionHandler", "Lkotlin/Function0;", "Ln0/i1;", "", "isVAEnabled", "", "h", "(Ljt/l$j;Landroidx/compose/ui/Modifier;Ll72/i;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "showVirtualAgent", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o72.g1 */
/* loaded from: classes19.dex */
public final class C57062g1 {
    /* renamed from: h */
    public static final void m177902h(@NotNull final HelpCenterTripViewQuery.HelpCenterPersonalization data, @NotNull final Modifier modifier, @NotNull final InterfaceC43220i actionHandler, @NotNull final Function0<? extends InterfaceC53449i1<Boolean>> isVAEnabled, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        HelpCenterTripViewQuery.Trip trip;
        String text;
        BookingActionFragment bookingActionFragment;
        String payload;
        C2044s c2044s;
        String str;
        Context context;
        String str2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final InterfaceC53449i1 interfaceC53449i1;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(isVAEnabled, "isVAEnabled");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(781526607);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(isVAEnabled) ? 2048 : 1024;
        }
        int i17 = i15;
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(781526607, i17, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripEmptyView (HelpCenterTripEmptyView.kt:44)");
            }
            HelpCenterTripViewQuery.HelpCenterTripView helpCenterTripView = data.getHelpCenterTripView();
            if (helpCenterTripView == null || (trip = helpCenterTripView.getTrip()) == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o72.z0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C57062g1.m177903i(data, modifier, actionHandler, isVAEnabled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String header = trip.getHeader();
            if (header == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: o72.a1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C57062g1.m177904j(data, modifier, actionHandler, isVAEnabled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            HelpCenterTripViewQuery.EmptyState emptyState = trip.getEmptyState();
            if (emptyState == null || (text = emptyState.getText()) == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F3 != null) {
                    interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: o72.b1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C57062g1.m177908n(data, modifier, actionHandler, isVAEnabled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Context context2 = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            String str3 = C33414c.f126050a.m99016a(C66892f0.m209675E(interfaceC3048aMo12172C, 0)) + "://home";
            interfaceC3048aMo12172C.mo12271u(23794125);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            HelpCenterTripViewQuery.ExistingBooking existingBooking = emptyState.getExistingBooking();
            if (existingBooking == null || (bookingActionFragment = existingBooking.getBookingActionFragment()) == null || (payload = bookingActionFragment.getPayload()) == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F4 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F4 != null) {
                    interfaceC53450i2Mo12181F4.mo12535a(new Function2() { // from class: o72.c1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C57062g1.m177911q(data, modifier, actionHandler, isVAEnabled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String vaText = emptyState.getExistingBooking().getBookingActionFragment().getVaText();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            float fM48128C5 = c18518c.m48128C5(interfaceC3048aMo12172C, i18);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            C2008g.m mVarM7436q = c2008g.m7436q(fM48128C5, companion2.m12809l());
            Modifier modifierM7352o = C1998d1.m7352o(modifier, c18518c.m48144E5(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i18), 0.0f, 10, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7436q, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            EgdsHeading egdsHeading = new EgdsHeading(header, um0.f202304k);
            C33519j.Companion companion4 = C33519j.INSTANCE;
            C62931l.m195906b(null, egdsHeading, null, null, companion4.m99530f(), interfaceC3048aMo12172C, 0, 13);
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            HelpCenterTripViewQuery.Illustration illustration = trip.getEmptyState().getIllustration();
            String url = illustration != null ? illustration.getUrl() : null;
            interfaceC3048a3.mo12271u(-212429707);
            if (url == null) {
                c2044s = c2044s2;
                str = text;
                context = context2;
                str2 = str3;
                i16 = i17;
            } else {
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(url, false, null, false, 14, null);
                AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(c18518c.m48444q4(interfaceC3048a3, i18), c18518c.m48444q4(interfaceC3048a3, i18), null);
                Modifier modifierMo7548c = c2044s2.mo7548c(Modifier.INSTANCE, companion2.m12804g());
                c2044s = c2044s2;
                str = text;
                context = context2;
                str2 = str3;
                i16 = i17;
                C18399a0.m45666b(remote, modifierMo7548c, null, sizeValue, null, null, null, 0, false, null, null, null, null, interfaceC3048a3, 0, 0, 8180);
                interfaceC3048a3 = interfaceC3048a3;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a3.mo12262r();
            Modifier.Companion companion5 = Modifier.INSTANCE;
            C2044s c2044s3 = c2044s;
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a3;
            C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208148e, null, companion4.m99525a(), null, 10, null), c2044s3.mo7548c(C3519q2.m15206a(companion5, str), companion2.m12804g()), 0, 0, null, interfaceC3048a4, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048a2 = interfaceC3048a4;
            String primary = trip.getEmptyState().getExistingBooking().getBookingActionFragment().getName().getPrimary();
            interfaceC3048a2.mo12271u(-212404250);
            if (primary != null) {
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), null, primary, false, false, false, null, 122, null);
                interfaceC3048a2.mo12271u(-600503416);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    interfaceC53449i1 = interfaceC53449i12;
                    objMo12199O2 = new Function0() { // from class: o72.d1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57062g1.m177905k(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                } else {
                    interfaceC53449i1 = interfaceC53449i12;
                }
                interfaceC3048a2.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, c2044s3.mo7548c(companion5, companion2.m12804g()), null, interfaceC3048a2, 48, 8);
                interfaceC3048a2.mo12271u(-212390620);
                if (m177909o(interfaceC53449i1)) {
                    C57083n1.m177958c(payload, vaText, actionHandler, isVAEnabled, interfaceC3048a2, i16 & 8064, 0);
                    interfaceC3048a2 = interfaceC3048a2;
                }
                interfaceC3048a2.mo12262r();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            HelpCenterTripViewQuery.StartShopping startShopping = trip.getEmptyState().getStartShopping();
            String primary2 = startShopping != null ? startShopping.getPrimary() : null;
            interfaceC3048a2.mo12271u(-212384457);
            if (primary2 != null) {
                EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), null, primary2, false, false, false, null, 122, null);
                interfaceC3048a2.mo12271u(-600483581);
                final Context context3 = context;
                final String str4 = str2;
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(context3) | interfaceC3048a2.mo12268t(str4);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: o72.e1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57062g1.m177906l(context3, str4);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes2, (Function0) objMo12199O3, c2044s3.mo7548c(companion5, companion2.m12804g()), null, interfaceC3048a2, 0, 8);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F5 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F5 != null) {
            interfaceC53450i2Mo12181F5.mo12535a(new Function2() { // from class: o72.f1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57062g1.m177907m(data, modifier, actionHandler, isVAEnabled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m177903i(HelpCenterTripViewQuery.HelpCenterPersonalization helpCenterPersonalization, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177902h(helpCenterPersonalization, modifier, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m177904j(HelpCenterTripViewQuery.HelpCenterPersonalization helpCenterPersonalization, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177902h(helpCenterPersonalization, modifier, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m177905k(InterfaceC53449i1 interfaceC53449i1) {
        m177910p(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m177906l(Context context, String str) {
        C65483a.m204830c(C65483a.f262433a, context, str, false, false, false, false, false, 124, null);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m177907m(HelpCenterTripViewQuery.HelpCenterPersonalization helpCenterPersonalization, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177902h(helpCenterPersonalization, modifier, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m177908n(HelpCenterTripViewQuery.HelpCenterPersonalization helpCenterPersonalization, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177902h(helpCenterPersonalization, modifier, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final boolean m177909o(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: p */
    public static final void m177910p(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q */
    public static final Unit m177911q(HelpCenterTripViewQuery.HelpCenterPersonalization helpCenterPersonalization, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177902h(helpCenterPersonalization, modifier, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
