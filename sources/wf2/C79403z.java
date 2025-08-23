package wf2;

import al2.C1325d;
import al2.EnumC1326e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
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
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.location.GeofenceStatusCodes;
import db3.C21575f;
import db3.EGDSColorTheme;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import ke.EgdsThemeProvider;
import ke.EgdsThemeProviderConfig;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C73891w;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.wq0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p497oy.PropertyInfoContentHeader;
import p497oy.PropertyInfoContentItem;
import p497oy.PropertyInfoContentItems;
import p520px.LodgingInstallmentPlan;
import p655uw.LoyaltySpannableText;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import s72.C68039o;
import sb3.EnumC68178c;

/* compiled from: ETPSheetPropertyInfoContent.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a/\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u000f\u0010\u001e\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Loy/zb;", "header", "", "t", "(Loy/zb;Landroidx/compose/runtime/a;I)V", "Loy/wc;", "propertyInfoContentItems", "", "Lpx/a;", "lodgingInstallmentPlans", "Landroidx/compose/ui/Modifier;", "modifier", "r", "(Loy/wc;Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "plan", "p", "(Lpx/a;Landroidx/compose/runtime/a;I)V", "Luw/h;", "spannableText", Defaults.ABLY_VERSION_PARAM, "(Luw/h;Landroidx/compose/runtime/a;I)V", "Loy/oc;", "item", "m", "(Loy/oc;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ll2/h;", "iconSize", "spacerSize", "l", "(Loy/oc;Landroidx/compose/ui/Modifier;FFLandroidx/compose/runtime/a;II)V", "i", "(Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wf2.z */
/* loaded from: classes19.dex */
public final class C79403z {

    /* compiled from: ETPSheetPropertyInfoContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wf2.z$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyInfoContentItem f327376d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f327377e;

        /* compiled from: ETPSheetPropertyInfoContent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: wf2.z$a$a, reason: collision with other inner class name */
        public static final class C90289a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PropertyInfoContentItem f327378d;

            /* renamed from: e */
            public final /* synthetic */ Modifier f327379e;

            public C90289a(PropertyInfoContentItem propertyInfoContentItem, Modifier modifier) {
                this.f327378d = propertyInfoContentItem;
                this.f327379e = modifier;
            }

            /* renamed from: a */
            public final void m250298a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1167696225, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.ItemViewSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ETPSheetPropertyInfoContent.kt:156)");
                }
                PropertyInfoContentItem propertyInfoContentItem = this.f327378d;
                Modifier modifier = this.f327379e;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                C79403z.m250284l(propertyInfoContentItem, C1998d1.m7348k(modifier, c18518c.m48112A5(interfaceC3048a, i15)), c18518c.m48306Z1(interfaceC3048a, i15), c18518c.m48143E4(interfaceC3048a, i15), interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m250298a(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(PropertyInfoContentItem propertyInfoContentItem, Modifier modifier) {
            this.f327376d = propertyInfoContentItem;
            this.f327377e = modifier;
        }

        /* renamed from: a */
        public final void m250297a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1103046561, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.ItemViewSection.<anonymous>.<anonymous>.<anonymous> (ETPSheetPropertyInfoContent.kt:150)");
            }
            C18436j.m46020j(false, C3519q2.m15206a(Modifier.INSTANCE, "ItemViewCard"), null, null, EnumC68178c.f272727d, false, false, false, null, null, C76975c.m241308e(-1167696225, true, new C90289a(this.f327376d, this.f327377e), interfaceC3048a, 54), interfaceC3048a, 24630, 6, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m250297a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m250281i(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2057319460);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2057319460, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.BulletPoint (ETPSheetPropertyInfoContent.kt:211)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48239Q4(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null);
            interfaceC3048aMo12172C.mo12271u(1204601455);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: wf2.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C79403z.m250282j((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a("•", bVar, C77028m.m241495c(companion, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 6, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wf2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79403z.m250283k(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m250282j(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m250283k(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m250281i(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0173  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m250284l(final p497oy.PropertyInfoContentItem r27, androidx.compose.p019ui.Modifier r28, float r29, float r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wf2.C79403z.m250284l(oy.oc, androidx.compose.ui.Modifier, float, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final void m250285m(PropertyInfoContentItem propertyInfoContentItem, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final PropertyInfoContentItem propertyInfoContentItem2;
        final Modifier modifier2;
        EgdsThemeProviderConfig egdsThemeProviderConfig;
        wq0 themeProviderColor;
        EgdsThemeProviderConfig egdsThemeProviderConfig2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-573676343);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(propertyInfoContentItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            propertyInfoContentItem2 = propertyInfoContentItem;
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-573676343, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.ItemViewSection (ETPSheetPropertyInfoContent.kt:138)");
            }
            PropertyInfoContentItem.ThemeProvider themeProvider = propertyInfoContentItem.getThemeProvider();
            interfaceC3048aMo12172C.mo12271u(1614512981);
            Unit unit = null;
            if (themeProvider != null) {
                boolean zM10476a = C2654u.m10476a(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-1504116164);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(propertyInfoContentItem) | interfaceC3048aMo12172C.mo12274v(zM10476a);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    if (zM10476a) {
                        EgdsThemeProvider.DarkMode darkMode = themeProvider.getEgdsThemeProvider().getDarkMode();
                        if (darkMode != null && (egdsThemeProviderConfig2 = darkMode.getEgdsThemeProviderConfig()) != null) {
                            themeProviderColor = egdsThemeProviderConfig2.getThemeProviderColor();
                            objMo12199O = themeProviderColor;
                        }
                        objMo12199O = null;
                    } else {
                        EgdsThemeProvider.LightMode lightMode = themeProvider.getEgdsThemeProvider().getLightMode();
                        if (lightMode != null && (egdsThemeProviderConfig = lightMode.getEgdsThemeProviderConfig()) != null) {
                            themeProviderColor = egdsThemeProviderConfig.getThemeProviderColor();
                            objMo12199O = themeProviderColor;
                        }
                        objMo12199O = null;
                    }
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSColorTheme eGDSColorThemeM213528h = C68039o.m213528h((wq0) objMo12199O, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(1614527204);
                if (eGDSColorThemeM213528h != null) {
                    C21575f.m63405d(eGDSColorThemeM213528h, C76975c.m241308e(1103046561, true, new a(propertyInfoContentItem, modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
                    unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            if (unit == null) {
                propertyInfoContentItem2 = propertyInfoContentItem;
                modifier2 = modifier;
                m250284l(propertyInfoContentItem2, modifier2, 0.0f, 0.0f, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT, 12);
            } else {
                propertyInfoContentItem2 = propertyInfoContentItem;
                modifier2 = modifier;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wf2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79403z.m250286n(propertyInfoContentItem2, modifier2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m250286n(PropertyInfoContentItem propertyInfoContentItem, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m250285m(propertyInfoContentItem, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m250287o(PropertyInfoContentItem propertyInfoContentItem, Modifier modifier, float f14, float f15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m250284l(propertyInfoContentItem, modifier, f14, f15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m250288p(LodgingInstallmentPlan lodgingInstallmentPlan, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final LodgingInstallmentPlan lodgingInstallmentPlan2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1669978723);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingInstallmentPlan) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            lodgingInstallmentPlan2 = lodgingInstallmentPlan;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1669978723, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.LodgingInstallmentPlanBulletedRow (ETPSheetPropertyInfoContent.kt:108)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m250281i(interfaceC3048aMo12172C, 0);
            lodgingInstallmentPlan2 = lodgingInstallmentPlan;
            C1325d.m4254b(lodgingInstallmentPlan2, C3519q2.m15206a(companion, "ETPLodgingInstallmentPlan"), false, EnumC1326e.f6652e, interfaceC3048aMo12172C, (i15 & 14) | 3504, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wf2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79403z.m250289q(lodgingInstallmentPlan2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m250289q(LodgingInstallmentPlan lodgingInstallmentPlan, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m250288p(lodgingInstallmentPlan, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m250290r(@NotNull final PropertyInfoContentItems propertyInfoContentItems, @NotNull final List<LodgingInstallmentPlan> lodgingInstallmentPlans, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Unit unit;
        PropertyInfoContentItem propertyInfoContentItem;
        Intrinsics.checkNotNullParameter(propertyInfoContentItems, "propertyInfoContentItems");
        Intrinsics.checkNotNullParameter(lodgingInstallmentPlans, "lodgingInstallmentPlans");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1777043343);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(propertyInfoContentItems) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(lodgingInstallmentPlans) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1777043343, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.PropertyInfoContentItemsColumn (ETPSheetPropertyInfoContent.kt:77)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            if (propertyInfoContentItems.m184359a().isEmpty()) {
                interfaceC3048aMo12172C.mo12271u(1981021466);
                interfaceC3048aMo12172C.mo12271u(2003567500);
                Iterator<T> it = lodgingInstallmentPlans.iterator();
                while (it.hasNext()) {
                    m250288p((LodgingInstallmentPlan) it.next(), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                Iterator<T> it4 = propertyInfoContentItems.m184360b().iterator();
                while (it4.hasNext()) {
                    m250285m(((PropertyInfoContentItems.Item) it4.next()).getPropertyInfoContentItem(), C3519q2.m15206a(Modifier.INSTANCE, "ItemView"), interfaceC3048aMo12172C, 48);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1980510369);
                interfaceC3048aMo12172C.mo12271u(2003550860);
                Iterator<T> it5 = lodgingInstallmentPlans.iterator();
                while (it5.hasNext()) {
                    m250288p((LodgingInstallmentPlan) it5.next(), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                for (PropertyInfoContentItems.InfoItem infoItem : propertyInfoContentItems.m184359a()) {
                    LoyaltySpannableText loyaltySpannableText = infoItem.getLoyaltySpannableText();
                    interfaceC3048aMo12172C.mo12271u(2003556800);
                    if (loyaltySpannableText == null) {
                        unit = null;
                    } else {
                        m250294v(loyaltySpannableText, interfaceC3048aMo12172C, 0);
                        unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(2003556164);
                    if (unit == null && (propertyInfoContentItem = infoItem.getPropertyInfoContentItem()) != null) {
                        m250285m(propertyInfoContentItem, C3519q2.m15206a(Modifier.INSTANCE, "InfoItemView"), interfaceC3048aMo12172C, 48);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wf2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79403z.m250291s(propertyInfoContentItems, lodgingInstallmentPlans, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m250291s(PropertyInfoContentItems propertyInfoContentItems, List list, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m250290r(propertyInfoContentItems, list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m250292t(@NotNull final PropertyInfoContentHeader header, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(header, "header");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(38166643);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(header) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(38166643, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.PropertyInfoHeader (ETPSheetPropertyInfoContent.kt:44)");
            }
            PropertyInfoContentHeader.Mark mark = header.getMark();
            Mark mark2 = mark != null ? mark.getMark() : null;
            String token = mark2 != null ? mark2.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-1478469890);
            Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1) : null;
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 5, null), "PropertyInfoHeader");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                C18430g0.m45932a(iIntValue, C2043r1.m7574i(companion, c18518c.m48314a2(interfaceC3048aMo12172C, i16)), mark2.getDescription(), interfaceC3048aMo12172C, 0, 0);
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48388j4(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                String text = header.getText();
                interfaceC3048aMo12172C.mo12271u(325076892);
                if (text != null) {
                    C18465v0.m46468a(text, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48516z4(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wf2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79403z.m250293u(header, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m250293u(PropertyInfoContentHeader propertyInfoContentHeader, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m250292t(propertyInfoContentHeader, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m250294v(LoyaltySpannableText loyaltySpannableText, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final LoyaltySpannableText loyaltySpannableText2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1958188193);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltySpannableText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            loyaltySpannableText2 = loyaltySpannableText;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1958188193, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.SpannableTextView (ETPSheetPropertyInfoContent.kt:121)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "SpannableTextItem");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m250281i(interfaceC3048aMo12172C, 0);
            loyaltySpannableText2 = loyaltySpannableText;
            C73891w.m233057j(loyaltySpannableText2, C2043r1.m7573h(companion, 0.0f, 1, null), null, new AbstractC52073a.b(null, null, 0, null, 15, null), interfaceC3048aMo12172C, (i15 & 14) | 48 | (AbstractC52073a.b.f208126f << 9), 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wf2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79403z.m250295w(loyaltySpannableText2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m250295w(LoyaltySpannableText loyaltySpannableText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m250294v(loyaltySpannableText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
