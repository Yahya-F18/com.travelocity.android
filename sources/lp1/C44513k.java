package lp1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.clickstream.schema_v5.Event;
import ge.EgdsHeading;
import hp1.C32701f;
import hp1.EnumC32703h;
import hp1.SmartFormTrackingData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kb3.EnumC39133a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kp1.C41426f;
import kp1.InterfaceC41421c0;
import md0.um0;
import md0.xx1;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import np1.NoTravelerCtaData;
import np1.SmartFormLowScrollModuleState;
import np1.UserCtaData;
import p307i2.C33529t;
import pc3.EnumC59869c;
import qq1.C62931l;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;

/* compiled from: SmartFormCollapsibleCTA.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0095\u0001\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2$\u0010\u0012\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b0\u0011\u0012\u0004\u0012\u00020\u000e0\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a)\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a)\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a%\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b0\u0011*\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lnp1/g;", "data", "", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "Lkp1/c0;", "sections", "specialRequestsLink", "smartFormSheetToolBarTitle", "Lkotlin/Function0;", "", "updateCtaState", "Lkotlin/Function1;", "", "resetInputValueMap", "getBookingIdentifier", "i", "(Landroidx/compose/ui/Modifier;Lnp1/g;Ljava/lang/String;Lmd0/xx1;Ljava/util/List;Lkp1/c0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lnp1/a;", "errorMessage", "g", "(Lnp1/a;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lnp1/h;", "p", "(Lnp1/h;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "u", "(Lnp1/g;)Ljava/util/Map;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lp1.k */
/* loaded from: classes18.dex */
public final class C44513k {

    /* compiled from: SmartFormCollapsibleCTA.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lp1.k$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SmartFormLowScrollModuleState f178773d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f178774e;

        /* renamed from: f */
        public final /* synthetic */ String f178775f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f178776g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f178777h;

        /* renamed from: i */
        public final /* synthetic */ EnumC59869c f178778i;

        public a(SmartFormLowScrollModuleState smartFormLowScrollModuleState, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v, EnumC59869c enumC59869c) {
            this.f178773d = smartFormLowScrollModuleState;
            this.f178774e = interfaceC74589u;
            this.f178775f = str;
            this.f178776g = xx1Var;
            this.f178777h = interfaceC74590v;
            this.f178778i = enumC59869c;
        }

        /* renamed from: h */
        public static final Unit m140098h(SmartFormLowScrollModuleState smartFormLowScrollModuleState, String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v) {
            if (smartFormLowScrollModuleState.getErrorMessage() == null) {
                C44513k.m140090o(str, xx1Var, interfaceC74590v, new SmartFormTrackingData(EnumC32703h.f122984o, null, null, null, null, null, "collapsible", null, null, null, 958, null));
            } else {
                C44513k.m140090o(str, xx1Var, interfaceC74590v, new SmartFormTrackingData(EnumC32703h.f122973d, null, null, null, null, null, "collapsible_error", null, null, null, 958, null));
            }
            return Unit.f159932a;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0185  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0189  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x021b  */
        /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m140099g(androidx.compose.runtime.InterfaceC3048a r24, int r25) {
            /*
                Method dump skipped, instructions count: 543
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: lp1.C44513k.a.m140099g(androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m140099g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m140082g(final NoTravelerCtaData noTravelerCtaData, String str, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2 = str;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1339977514);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(noTravelerCtaData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1339977514, i15, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.collapsible.NoTravelerCtaContent (SmartFormCollapsibleCTA.kt:235)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48176I5(interfaceC3048aMo12172C, i16));
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "SmartFormCollapsibleCtaGuestUserContent");
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C62931l.m195906b(C3519q2.m15206a(companion3, "SmartFormCollapsibleCtaHeading"), new EgdsHeading(noTravelerCtaData.getHeading(), um0.f202305l), null, null, 0, interfaceC3048aMo12172C, 6, 28);
            C2049t1.m7612a(C2043r1.m7557A(companion3, c18518c.m48517z5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            EnumC52075c enumC52075c = EnumC52075c.f208137h;
            C18465v0.m46468a("*", new AbstractC52073a.d(null, enumC52075c, 0, null, 13, null), C3519q2.m15206a(companion3, "SmartFormCollapsibleCtaRequiredField"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 390, 56);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(1346209019);
            if (str == null) {
                str2 = str;
            } else {
                interfaceC3048aMo12172C.mo12271u(1346209567);
                if (str.length() > 0) {
                    str2 = str;
                    C18465v0.m46468a(str2, new AbstractC52073a.c(null, enumC52075c, 0, null, 13, null), C3519q2.m15206a(companion3, "SmartFormCollapsibleCtaErrorMessage"), 0, 0, null, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 384 | (AbstractC52073a.c.f208127f << 3), 56);
                } else {
                    str2 = str;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lp1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44513k.m140083h(noTravelerCtaData, str2, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m140083h(NoTravelerCtaData noTravelerCtaData, String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m140082g(noTravelerCtaData, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0203  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m140084i(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r37, @org.jetbrains.annotations.NotNull final np1.SmartFormLowScrollModuleState r38, @org.jetbrains.annotations.NotNull final java.lang.String r39, @org.jetbrains.annotations.NotNull final md0.xx1 r40, final java.util.List<? extends kp1.InterfaceC41421c0> r41, final kp1.InterfaceC41421c0 r42, final java.lang.String r43, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>>, kotlin.Unit> r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.String> r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48) {
        /*
            Method dump skipped, instructions count: 1060
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lp1.C44513k.m140084i(androidx.compose.ui.Modifier, np1.g, java.lang.String, md0.xx1, java.util.List, kp1.c0, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: j */
    public static final Unit m140085j(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m140086k(Function1 function1, SmartFormLowScrollModuleState smartFormLowScrollModuleState, InterfaceC53449i1 interfaceC53449i1) {
        m140089n(function1, smartFormLowScrollModuleState, interfaceC53449i1);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m140087l(Modifier modifier, SmartFormLowScrollModuleState smartFormLowScrollModuleState, String str, xx1 xx1Var, List list, InterfaceC41421c0 interfaceC41421c0, String str2, Function0 function0, Function1 function1, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m140084i(modifier, smartFormLowScrollModuleState, str, xx1Var, list, interfaceC41421c0, str2, function0, function1, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m140088m(List list, SmartFormLowScrollModuleState smartFormLowScrollModuleState, List list2, InterfaceC53449i1 interfaceC53449i1, String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC41421c0 interfaceC41421c0 = (InterfaceC41421c0) it.next();
                if (!(interfaceC41421c0 instanceof C41426f)) {
                    interfaceC41421c0.mo105515b();
                }
            }
        }
        if (smartFormLowScrollModuleState.getErrorMessage() != null || smartFormLowScrollModuleState.getUserData() != null) {
            list2.clear();
            if (list != null) {
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    list2.addAll(((InterfaceC41421c0) it4.next()).validate());
                }
            }
        }
        interfaceC53449i1.setValue(Boolean.TRUE);
        m140090o(str, xx1Var, interfaceC74590v, new SmartFormTrackingData(EnumC32703h.f122983n, null, null, null, null, null, "collapsible", null, null, null, 958, null));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m140089n(Function1<? super Map<String, ? extends List<String>>, Unit> function1, SmartFormLowScrollModuleState smartFormLowScrollModuleState, InterfaceC53449i1<Boolean> interfaceC53449i1) {
        function1.invoke(m140096u(smartFormLowScrollModuleState));
        interfaceC53449i1.setValue(Boolean.FALSE);
    }

    /* renamed from: o */
    public static final void m140090o(String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v, SmartFormTrackingData smartFormTrackingData) {
        Event eventM96864a = C32701f.f122961a.m96864a(str, smartFormTrackingData, xx1Var);
        if (eventM96864a != null) {
            InterfaceC74590v.a.m234671e(interfaceC74590v, eventM96864a, xx1Var.name(), null, 4, null);
        }
    }

    /* renamed from: p */
    public static final void m140091p(final UserCtaData userCtaData, final String str, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-954950326);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(userCtaData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-954950326, i15, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.collapsible.UserCtaContent (SmartFormCollapsibleCTA.kt:276)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48176I5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "SmartFormCollapsibleCtaAuthenticatedUserContent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EgdsHeading egdsHeading = new EgdsHeading(userCtaData.getFirstName() + " " + userCtaData.getLastName(), um0.f202305l);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C62931l.m195906b(C3519q2.m15206a(companion2, "SmartFormCollapsibleCtaUserName"), egdsHeading, EnumC39133a.f151749g, null, 0, interfaceC3048aMo12172C, 390, 24);
            String email = userCtaData.getEmail();
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "SmartFormCollapsibleCtaUserEmail");
            int iM99604b = C33529t.INSTANCE.m99604b();
            int i16 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(email, cVar, modifierM15206a2, iM99604b, 1, null, interfaceC3048aMo12172C, (i16 << 3) | 28032, 32);
            String phoneNumber = userCtaData.getPhoneNumber();
            interfaceC3048aMo12172C.mo12271u(-1380898950);
            if (phoneNumber != null) {
                C18465v0.m46468a(userCtaData.getPhoneNumber(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion2, "SmartFormCollapsibleCtaUserPhoneNumber"), 0, 0, null, interfaceC3048aMo12172C, (i16 << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1380890530);
            if (str == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048aMo12172C.mo12271u(-1380889982);
                if (str.length() > 0) {
                    C18465v0.m46468a(str, new AbstractC52073a.c(null, EnumC52075c.f208137h, 0, null, 13, null), C3519q2.m15206a(companion2, "SmartFormCollapsibleCtaErrorMessage"), 0, 0, null, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 384 | (i16 << 3), 56);
                }
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lp1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44513k.m140092q(userCtaData, str, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m140092q(UserCtaData userCtaData, String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m140091p(userCtaData, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Map<String, List<String>> m140096u(SmartFormLowScrollModuleState smartFormLowScrollModuleState) {
        String firstName;
        String lastName;
        String email;
        String phoneNumber;
        String countryCode;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        UserCtaData userData = smartFormLowScrollModuleState.getUserData();
        String str = "";
        if (userData == null || (firstName = userData.getFirstName()) == null) {
            firstName = "";
        }
        linkedHashMap.put("traveler:name:first_name", C41062e.m123518e(firstName));
        UserCtaData userData2 = smartFormLowScrollModuleState.getUserData();
        if (userData2 == null || (lastName = userData2.getLastName()) == null) {
            lastName = "";
        }
        linkedHashMap.put("traveler:name:last_name", C41062e.m123518e(lastName));
        UserCtaData userData3 = smartFormLowScrollModuleState.getUserData();
        if (userData3 == null || (email = userData3.getEmail()) == null) {
            email = "";
        }
        linkedHashMap.put("contact:email", C41062e.m123518e(email));
        UserCtaData userData4 = smartFormLowScrollModuleState.getUserData();
        if (userData4 == null || (phoneNumber = userData4.getPhoneNumber()) == null) {
            phoneNumber = "";
        }
        linkedHashMap.put("contact:phone:number", C41062e.m123518e(phoneNumber));
        UserCtaData userData5 = smartFormLowScrollModuleState.getUserData();
        if (userData5 != null && (countryCode = userData5.getCountryCode()) != null) {
            str = countryCode;
        }
        linkedHashMap.put("contact:phone:country_code", C41062e.m123518e(str));
        return linkedHashMap;
    }
}
