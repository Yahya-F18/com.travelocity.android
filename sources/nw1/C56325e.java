package nw1;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C88643b;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mw1.LinkData;
import mw1.SheetData;
import nw1.C56325e;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import qr1.C62963h;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import za3.C87004d;

/* compiled from: ContactListBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aH\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lmw1/y;", "sheetData", "Lkotlin/Function0;", "", "onClose", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", ULScreensKt.PHONE, "onLinkClicked", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmw1/y;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nw1.e */
/* loaded from: classes18.dex */
public final class C56325e {

    /* compiled from: ContactListBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nw1.e$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Configuration f223313d;

        /* renamed from: e */
        public final /* synthetic */ SheetData f223314e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f223315f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f223316g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Configuration configuration, SheetData sheetData, InterfaceC74590v interfaceC74590v, Function1<? super String, Unit> function1) {
            this.f223313d = configuration;
            this.f223314e = sheetData;
            this.f223315f = interfaceC74590v;
            this.f223316g = function1;
        }

        /* renamed from: h */
        public static final Unit m175507h(LinkData linkData, InterfaceC74590v interfaceC74590v, Function1 function1) {
            C88643b.m278529e(linkData.getCallAnalytics(), interfaceC74590v);
            function1.invoke(linkData.getPhoneNumber().toString());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m175508g(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1212493535, i14, -1, "com.eg.shareduicomponents.customerprofile.helpfeedback.helpfeedbackcomponents.ContactListBottomSheet.<anonymous> (ContactListBottomSheet.kt:49)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b));
            Modifier modifierM7576k = C2043r1.m7576k(Modifier.INSTANCE, C42759h.m134762p(this.f223313d.screenHeightDp / 2), 0.0f, 2, null);
            SheetData sheetData = this.f223314e;
            final InterfaceC74590v interfaceC74590v = this.f223315f;
            final Function1<String, Unit> function1 = this.f223316g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7576k);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2.mo12271u(-1603519781);
            for (final LinkData linkData : sheetData.m167139b()) {
                String string = linkData.getLinkText().toString();
                EnumC72105i enumC72105i = EnumC72105i.f289076g;
                Integer numM195972m = C62963h.m195972m(linkData.getIconData().getToken(), "icon__", interfaceC3048a2, 48, 0);
                AbstractC72106j.b bVar = new AbstractC72106j.b(string, enumC72105i, false, false, numM195972m != null ? numM195972m.intValue() : 0, null, 44, null);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ContactSpannableText");
                interfaceC3048a2.mo12271u(1783609566);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(linkData) | interfaceC3048a2.mo12203Q(interfaceC74590v) | interfaceC3048a2.mo12268t(function1);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: nw1.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C56325e.a.m175507h(linkData, interfaceC74590v, function1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C18409b0.m45711a(bVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048a2, AbstractC72106j.b.f289103l | 48, 8);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m175508g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m175503c(@NotNull final SheetData sheetData, @NotNull final Function0<Unit> onClose, @NotNull final Function1<? super String, Unit> onLinkClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(sheetData, "sheetData");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onLinkClicked, "onLinkClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1678721377);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sheetData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClicked) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1678721377, i16, -1, "com.eg.shareduicomponents.customerprofile.helpfeedback.helpfeedbackcomponents.ContactListBottomSheet (ContactListBottomSheet.kt:32)");
            }
            Configuration configuration = (Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, false, interfaceC3048aMo12172C, 6, 14);
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                String title = sheetData.getTitle();
                interfaceC3048aMo12172C.mo12271u(1849380915);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(sheetData) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: nw1.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C56325e.m175504d(sheetData, tracking, onClose);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87004d.m273024e(new AbstractC7990d.e(title, (Function0) objMo12199O, null, null, null, null, false, C76975c.m241308e(1212493535, true, new a(configuration, sheetData, tracking, onLinkClicked), interfaceC3048aMo12172C, 54), 124, null), null, c2738f2M10779j, false, false, false, null, interfaceC3048aMo12172C, AbstractC7990d.e.f41035o | 24576 | (C2738f2.f14586e << 6), 106);
            } else {
                onClose.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nw1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56325e.m175505e(sheetData, onClose, onLinkClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m175504d(SheetData sheetData, InterfaceC74590v interfaceC74590v, Function0 function0) {
        C88643b.m278525a(sheetData.getCloseSheetAnalytics(), interfaceC74590v);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m175505e(SheetData sheetData, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175503c(sheetData, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
