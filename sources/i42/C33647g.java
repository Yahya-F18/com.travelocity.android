package i42;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import as.FlightsExperienceActionButtonFragment;
import as.FlightsIconFragment;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import d52.C21273d;
import db3.C21574e;
import e52.AbstractC24049c;
import e52.C24064h;
import e52.FlightsActionAnalytics;
import h42.ErrorButtonData;
import h42.FlightsInfoSiteErrorModel;
import iz2.HttpURI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.s11;
import md3.AbstractC52077e;
import n32.C53658a;
import o62.C57030a;
import p185dq.FlightResourceLinkActionFragment;
import p307i2.C33519j;
import p415lq.ClientActionFragment;
import p415lq.FlightsSelectionActionFragment;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: FlightsInfoSiteError.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a=\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a=\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lh42/c;", "flightInfoSiteErrorModel", "Landroidx/compose/ui/Modifier;", "modifier", "Le52/h;", "flightsActionHandler", "Landroidx/compose/ui/c;", "contentAlignment", "Lkotlin/Function0;", "", "clientSideButtonHandle", "errorButtonHandle", "g", "(Lh42/c;Landroidx/compose/ui/Modifier;Le52/h;Landroidx/compose/ui/c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "m", "(Lh42/c;Le52/h;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "k", "(Lh42/c;Landroidx/compose/runtime/a;I)V", "Las/x0$b;", "clientAction", "r", "(Las/x0$b;Le52/h;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i42.g */
/* loaded from: classes19.dex */
public final class C33647g {

    /* compiled from: FlightsInfoSiteError.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i42.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f126986d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3070c f126987e;

        /* renamed from: f */
        public final /* synthetic */ FlightsInfoSiteErrorModel f126988f;

        /* renamed from: g */
        public final /* synthetic */ C24064h f126989g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f126990h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f126991i;

        public a(Modifier modifier, InterfaceC3070c interfaceC3070c, FlightsInfoSiteErrorModel flightsInfoSiteErrorModel, C24064h c24064h, Function0<Unit> function0, Function0<Unit> function02) {
            this.f126986d = modifier;
            this.f126987e = interfaceC3070c;
            this.f126988f = flightsInfoSiteErrorModel;
            this.f126989g = c24064h;
            this.f126990h = function0;
            this.f126991i = function02;
        }

        /* renamed from: a */
        public final void m99824a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1734175204, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.errorUI.presentation.FlightInfoSiteErrorScreen.<anonymous> (FlightsInfoSiteError.kt:48)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(C1882e.m6778d(C2043r1.m7571f(this.f126986d, 0.0f, 1, null), C21574e.f74567a.m63399a(interfaceC3048a2, C21574e.f74568b).m11288n(), null, 2, null), C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b));
            InterfaceC3070c interfaceC3070c = this.f126987e;
            FlightsInfoSiteErrorModel flightsInfoSiteErrorModel = this.f126988f;
            C24064h c24064h = this.f126989g;
            Function0<Unit> function0 = this.f126990h;
            Function0<Unit> function02 = this.f126991i;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070c, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7348k);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a2, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            FlightsIconFragment icon = flightsInfoSiteErrorModel.getIcon();
            interfaceC3048a2.mo12271u(1513300429);
            if (icon != null) {
                Integer numM195972m = C62963h.m195972m(icon.getId(), "icon__", interfaceC3048a2, 48, 0);
                interfaceC3048a2.mo12271u(1513303046);
                if (numM195972m != null) {
                    C18470y.m46503d(numM195972m.intValue(), C68031g.m213507b(icon.getSize()), null, icon.getDescription(), C68032h.m213511b(icon.getTheme()).m187179b(interfaceC3048a2, 0), interfaceC3048a2, 0, 4);
                    interfaceC3048a2 = interfaceC3048a2;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            C33647g.m99816k(flightsInfoSiteErrorModel, interfaceC3048a2, 0);
            C33647g.m99818m(flightsInfoSiteErrorModel, c24064h, function0, function02, interfaceC3048a2, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m99824a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0166  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m99812g(@org.jetbrains.annotations.NotNull final h42.FlightsInfoSiteErrorModel r16, androidx.compose.p019ui.Modifier r17, e52.C24064h r18, androidx.compose.p019ui.InterfaceC3070c r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i42.C33647g.m99812g(h42.c, androidx.compose.ui.Modifier, e52.h, androidx.compose.ui.c, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m99813h() {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m99814i() {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m99815j(FlightsInfoSiteErrorModel flightsInfoSiteErrorModel, Modifier modifier, C24064h c24064h, InterfaceC3070c interfaceC3070c, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m99812g(flightsInfoSiteErrorModel, modifier, c24064h, interfaceC3070c, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m99816k(final FlightsInfoSiteErrorModel flightsInfoSiteErrorModel, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(895184618);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsInfoSiteErrorModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(895184618, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.errorUI.presentation.FlightsInfoSiteErrorContent (FlightsInfoSiteError.kt:132)");
            }
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            String title = flightsInfoSiteErrorModel.getTitle();
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            C33519j.Companion companion3 = C33519j.INSTANCE;
            C18400a1.m45686b(title, gVar, modifierM7352o, null, false, null, null, companion3.m99525a(), interfaceC3048aMo12172C, AbstractC52077e.g.f208222k << 3, Constants.SWIPE_MIN_DISTANCE);
            C18400a1.m45686b(flightsInfoSiteErrorModel.getMessage(), AbstractC52077e.s.f208330b, C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), null, false, null, null, companion3.m99525a(), interfaceC3048aMo12172C, AbstractC52077e.s.f208339k << 3, Constants.SWIPE_MIN_DISTANCE);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i42.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33647g.m99817l(flightsInfoSiteErrorModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m99817l(FlightsInfoSiteErrorModel flightsInfoSiteErrorModel, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m99816k(flightsInfoSiteErrorModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m99818m(FlightsInfoSiteErrorModel flightsInfoSiteErrorModel, final C24064h c24064h, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        final FlightsInfoSiteErrorModel flightsInfoSiteErrorModel2;
        int i15;
        Modifier modifierM7352o;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(407462793);
        if ((i14 & 6) == 0) {
            flightsInfoSiteErrorModel2 = flightsInfoSiteErrorModel;
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsInfoSiteErrorModel2) ? 4 : 2) | i14;
        } else {
            flightsInfoSiteErrorModel2 = flightsInfoSiteErrorModel;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c24064h) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(407462793, i16, -1, "com.eg.shareduicomponents.flights.flightInfoSite.errorUI.presentation.FlightsInfoSiteErrorFooter (FlightsInfoSiteError.kt:88)");
            }
            for (final ErrorButtonData errorButtonData : flightsInfoSiteErrorModel2.m93414b()) {
                FlightsIconFragment icon = errorButtonData.getIcon();
                String token = icon != null ? icon.getToken() : null;
                interfaceC3048aMo12172C.mo12271u(-2114926248);
                AbstractC82436f abstractC82436fM62472d = token == null ? null : C21273d.m62472d(errorButtonData.getIconPosition(), token, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
                s11 width = errorButtonData.getWidth();
                s11 s11Var = s11.f199553h;
                if (width == s11Var) {
                    interfaceC3048aMo12172C.mo12271u(667650015);
                    modifierM7352o = C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(667770512);
                    modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                    interfaceC3048aMo12172C.mo12262r();
                }
                String buttonText = errorButtonData.getButtonText();
                AbstractC82441k primary = errorButtonData.getWidth() == s11Var ? new AbstractC82441k.Primary(EnumC82438h.f340254h) : C53658a.m168275d(errorButtonData.getButtonStyle(), null, 1, null);
                String accessibility = errorButtonData.getAccessibility();
                if (abstractC82436fM62472d == null) {
                    abstractC82436fM62472d = AbstractC82436f.d.f340245d;
                }
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary, abstractC82436fM62472d, buttonText, false, false, false, accessibility, 56, null);
                interfaceC3048aMo12172C.mo12271u(1961225897);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(errorButtonData) | interfaceC3048aMo12172C.mo12203Q(c24064h) | ((i16 & 896) == 256) | ((i16 & 7168) == 2048);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: i42.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33647g.m99819n(errorButtonData, c24064h, function0, function02);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM7352o, null, interfaceC3048aMo12172C, 0, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i42.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33647g.m99820o(flightsInfoSiteErrorModel2, c24064h, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m99819n(ErrorButtonData errorButtonData, C24064h c24064h, Function0 function0, Function0 function02) {
        m99823r(errorButtonData.getAction(), c24064h, function0, function02);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m99820o(FlightsInfoSiteErrorModel flightsInfoSiteErrorModel, C24064h c24064h, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m99818m(flightsInfoSiteErrorModel, c24064h, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m99823r(FlightsExperienceActionButtonFragment.ClientAction clientAction, C24064h c24064h, Function0<Unit> function0, Function0<Unit> function02) {
        ArrayList arrayList;
        List<FlightResourceLinkActionFragment.AnalyticsList> listM67083b;
        FlightResourceLinkActionFragment.Resource resource;
        if (clientAction.getFlightsStepperActionFragment() != null) {
            if (c24064h != null) {
                c24064h.mo70884b(new AbstractC24049c.FlightsPriceSummaryNavigateToNextStep(null, clientAction, null));
                return;
            }
            return;
        }
        if (clientAction.getFlightsSelectionActionFragment() != null) {
            if (c24064h != null) {
                FlightsSelectionActionFragment flightsSelectionActionFragment = clientAction.getFlightsSelectionActionFragment();
                List<FlightsSelectionActionFragment.AnalyticsList> listM141147a = clientAction.getFlightsSelectionActionFragment().m141147a();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM141147a, 10));
                Iterator<T> it = listM141147a.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((FlightsSelectionActionFragment.AnalyticsList) it.next()).getUisPrimeClientSideAnalytics());
                }
                c24064h.mo70884b(new AbstractC24049c.FlightsSelectionAction(new FlightsActionAnalytics(null, null, arrayList2, 3, null), flightsSelectionActionFragment, null, null, null, 28, null));
                return;
            }
            return;
        }
        if (clientAction.getFlightClickActionFragment() != null) {
            function02.invoke();
            return;
        }
        if (clientAction.getFlightResourceLinkActionFragment() == null) {
            if (clientAction.getFlightsClientActionFragment().getFlightsResourceLinkAction() == null && clientAction.getFlightsClientActionFragment().getOnFlightsCreditSelectionAction() == null) {
                function0.invoke();
                return;
            }
            return;
        }
        FlightResourceLinkActionFragment flightResourceLinkActionFragment = clientAction.getFlightResourceLinkActionFragment();
        HttpURI httpURI = new HttpURI(String.valueOf((flightResourceLinkActionFragment == null || (resource = flightResourceLinkActionFragment.getResource()) == null) ? null : resource.getValue()));
        if (c24064h != null) {
            FlightResourceLinkActionFragment flightResourceLinkActionFragment2 = clientAction.getFlightResourceLinkActionFragment();
            if (flightResourceLinkActionFragment2 == null || (listM67083b = flightResourceLinkActionFragment2.m67083b()) == null) {
                arrayList = null;
            } else {
                List<FlightResourceLinkActionFragment.AnalyticsList> list = listM67083b;
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
                for (FlightResourceLinkActionFragment.AnalyticsList analyticsList : list) {
                    arrayList3.add(new ClientActionFragment.AnalyticsList(analyticsList.get__typename(), C57030a.m177847g(analyticsList.getClientSideAnalyticsFragment(), null, 1, null)));
                }
                arrayList = arrayList3;
            }
            c24064h.mo70884b(new AbstractC24049c.FlightsResourceLinkAction(new FlightsActionAnalytics(arrayList, null, null, 6, null), httpURI, httpURI.getValue()));
        }
    }
}
