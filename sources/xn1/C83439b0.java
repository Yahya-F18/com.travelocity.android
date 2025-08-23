package xn1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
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
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsParagraph;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.io0;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p307i2.C33519j;
import p740xh.CheckoutUILinkAction;
import p740xh.CheckoutUiPrimaryButton;
import p740xh.CheckoutUiTertiaryButton;
import p740xh.GenericURI;
import p740xh.UiMessageSection;
import qq1.C62940u;
import vq1.C78226i;
import wn1.EnumC80088q;
import wn1.NewMessageModuleTrackingData;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: UiMessageSection.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ac\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001a\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001ak\u0010\u0014\u001a\u00020\u00072\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u001a\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aI\u0010\u001d\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a!\u0010 \u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0003¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lxh/s0;", "uiMessageSection", "Lkotlin/Function2;", "", "", "", "onButtonClick", "Lkotlin/Function1;", "Lwn1/p;", "tracking", "eventName", "name", "i", "(Landroidx/compose/ui/Modifier;Lxh/s0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "", "Lxh/s0$a;", OTUXParamsKeys.OT_UX_BUTTONS, "heading", "m", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "primaryText", "contentDescription", "isEnabled", "Lxb3/k;", "buttonType", "Lkotlin/Function0;", "onClick", "k", "(Ljava/lang/String;Ljava/lang/String;ZLxb3/k;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", GrowthMobileProviderImpl.MESSAGE, "t", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xn1.b0 */
/* loaded from: classes18.dex */
public final class C83439b0 {

    /* compiled from: UiMessageSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn1.b0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f344010a;

        static {
            int[] iArr = new int[EnumC80088q.values().length];
            try {
                iArr[EnumC80088q.f330880e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC80088q.f330881f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f344010a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263014i(androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final p740xh.UiMessageSection r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Boolean, kotlin.Unit> r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super wn1.NewMessageModuleTrackingData, kotlin.Unit> r20, final java.lang.String r21, @org.jetbrains.annotations.NotNull final java.lang.String r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xn1.C83439b0.m263014i(androidx.compose.ui.Modifier, xh.s0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m263015j(Modifier modifier, UiMessageSection uiMessageSection, Function2 function2, Function1 function1, String str, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263014i(modifier, uiMessageSection, function2, function1, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m263016k(final String str, final String str2, final boolean z14, final AbstractC82441k abstractC82441k, final Modifier modifier, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        String str3;
        int i15;
        String str4;
        boolean z15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(644952602);
        if ((i14 & 6) == 0) {
            str3 = str;
            i15 = (interfaceC3048aMo12172C.mo12268t(str3) ? 4 : 2) | i14;
        } else {
            str3 = str;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            str4 = str2;
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? 32 : 16;
        } else {
            str4 = str2;
        }
        if ((i14 & 384) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        } else {
            z15 = z14;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC82441k) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(644952602, i15, -1, "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.UiMessageSectionButton (UiMessageSection.kt:189)");
            }
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(abstractC82441k, null, str3, false, z15, false, str4, 42, null), function0, modifier, null, interfaceC3048aMo12172C, ((i15 >> 12) & 112) | ((i15 >> 6) & 896), 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83439b0.m263017l(str, str2, z14, abstractC82441k, modifier, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m263017l(String str, String str2, boolean z14, AbstractC82441k abstractC82441k, Modifier modifier, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263016k(str, str2, z14, abstractC82441k, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m263018m(final List<UiMessageSection.Button> list, final Function2<? super String, ? super Boolean, Unit> function2, final Function1<? super NewMessageModuleTrackingData, Unit> function1, final String str, final String str2, final String str3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function2<? super String, ? super Boolean, Unit> function22;
        Function1<? super NewMessageModuleTrackingData, Unit> function12;
        String str4;
        String str5;
        Iterator it;
        Object obj;
        int i16;
        boolean z14;
        int i17;
        UiMessageSection.Button button;
        boolean z15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(28947669);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            function22 = function2;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 32 : 16;
        } else {
            function22 = function2;
        }
        if ((i14 & 384) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        } else {
            function12 = function1;
        }
        if ((i14 & 3072) == 0) {
            str4 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? 2048 : 1024;
        } else {
            str4 = str;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            str5 = str3;
            i15 |= interfaceC3048aMo12172C.mo12268t(str5) ? 131072 : 65536;
        } else {
            str5 = str3;
        }
        if ((i15 & 74899) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(28947669, i15, -1, "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.UiMessageSectionButtons (UiMessageSection.kt:66)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            interfaceC3048aMo12172C.mo12271u(-691654279);
            if (list != null) {
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    final UiMessageSection.Button button2 = (UiMessageSection.Button) it4.next();
                    if (button2.getCheckoutUiPrimaryButton() != null) {
                        interfaceC3048aMo12172C.mo12271u(1887841066);
                        String primary = button2.getCheckoutUiPrimaryButton().getPrimary();
                        String accessibility = button2.getCheckoutUiPrimaryButton().getAccessibility();
                        boolean z16 = !button2.getCheckoutUiPrimaryButton().getDisabled();
                        AbstractC82441k.Primary primary2 = new AbstractC82441k.Primary(EnumC82438h.f340253g);
                        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "UiMessageSectionPrimaryButton");
                        interfaceC3048aMo12172C.mo12271u(1307845667);
                        int i18 = i15 & 896;
                        int i19 = i15 & 7168;
                        boolean z17 = true;
                        int i24 = i15 & 57344;
                        it = it4;
                        int i25 = i15 & 458752;
                        boolean zMo12203Q = (i24 == 16384) | (i18 == 256) | (i19 == 2048) | (i25 == 131072) | interfaceC3048aMo12172C.mo12203Q(button2);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            i16 = i19;
                            final Function1<? super NewMessageModuleTrackingData, Unit> function13 = function12;
                            final String str6 = str4;
                            final String str7 = str5;
                            z14 = false;
                            i17 = 131072;
                            obj = new Function0() { // from class: xn1.v
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C83439b0.m263020o(button2, function13, str6, str2, str7);
                                }
                            };
                            button = button2;
                            interfaceC3048aMo12172C.mo12187I(obj);
                        } else {
                            button = button2;
                            i16 = i19;
                            i17 = 131072;
                            obj = objMo12199O;
                            z14 = false;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Modifier modifierM245677h = C78226i.m245677h(modifierM15206a, "UiMessageSectionPrimaryButton", false, true, (Function0) obj, 2, null);
                        interfaceC3048aMo12172C.mo12271u(1307863320);
                        boolean zMo12203Q2 = (i16 == 2048 ? true : z14) | (i18 == 256 ? true : z14) | (i24 == 16384 ? true : z14) | (i25 == i17 ? true : z14) | interfaceC3048aMo12172C.mo12203Q(button);
                        if ((i15 & 112) != 32) {
                            z17 = z14;
                        }
                        boolean z18 = zMo12203Q2 | z17;
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (z18 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            z15 = 16384;
                            final Function2<? super String, ? super Boolean, Unit> function23 = function22;
                            final UiMessageSection.Button button3 = button;
                            Function0 function0 = new Function0() { // from class: xn1.w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C83439b0.m263021p(button3, function1, str, str2, str3, function23);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(function0);
                            objMo12199O2 = function0;
                        } else {
                            z15 = 16384;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        m263016k(primary, accessibility, z16, primary2, modifierM245677h, (Function0) objMo12199O2, interfaceC3048aMo12172C, 3072);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        it = it4;
                        if (button2.getCheckoutUiTertiaryButton() != null) {
                            interfaceC3048aMo12172C.mo12271u(1889807582);
                            String primary3 = button2.getCheckoutUiTertiaryButton().getPrimary();
                            String accessibility2 = button2.getCheckoutUiTertiaryButton().getAccessibility();
                            boolean z19 = !button2.getCheckoutUiTertiaryButton().getDisabled();
                            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null);
                            Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "UiMessageSectionTertiaryButton");
                            interfaceC3048aMo12172C.mo12271u(1307909285);
                            int i26 = i15 & 896;
                            int i27 = i15 & 7168;
                            int i28 = i15 & 57344;
                            int i29 = i15 & 458752;
                            boolean zMo12203Q3 = (i26 == 256) | (i27 == 2048) | (i28 == 16384) | (i29 == 131072) | interfaceC3048aMo12172C.mo12203Q(button2);
                            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                                Function0 function02 = new Function0() { // from class: xn1.x
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C83439b0.m263022q(button2, function1, str, str2, str3);
                                    }
                                };
                                interfaceC3048aMo12172C.mo12187I(function02);
                                objMo12199O3 = function02;
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            Modifier modifierM245677h2 = C78226i.m245677h(modifierM15206a2, "UiMessageSectionTertiaryButton", false, true, (Function0) objMo12199O3, 2, null);
                            interfaceC3048aMo12172C.mo12271u(1307927004);
                            boolean zMo12203Q4 = (i27 == 2048) | (i26 == 256) | (i28 == 16384) | (i29 == 131072) | interfaceC3048aMo12172C.mo12203Q(button2) | ((i15 & 112) == 32);
                            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                                Function0 function03 = new Function0() { // from class: xn1.y
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C83439b0.m263019n(button2, function1, str, str2, str3, function2);
                                    }
                                };
                                interfaceC3048aMo12172C.mo12187I(function03);
                                objMo12199O4 = function03;
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            m263016k(primary3, accessibility2, z19, tertiary, modifierM245677h2, (Function0) objMo12199O4, interfaceC3048aMo12172C, 3072);
                            interfaceC3048aMo12172C.mo12262r();
                        } else {
                            interfaceC3048aMo12172C.mo12271u(1891674805);
                            interfaceC3048aMo12172C.mo12262r();
                        }
                    }
                    function22 = function2;
                    function12 = function1;
                    str4 = str;
                    str5 = str3;
                    it4 = it;
                }
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C83439b0.m263023r(list, function2, function1, str, str2, str3, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m263019n(UiMessageSection.Button button, Function1 function1, String str, String str2, String str3, Function2 function2) {
        CheckoutUILinkAction checkoutUILinkAction;
        CheckoutUILinkAction.Resource resource;
        GenericURI genericURI;
        String relativePath;
        CheckoutUILinkAction checkoutUILinkAction2;
        CheckoutUILinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        String primary = button.getCheckoutUiTertiaryButton().getPrimary();
        CheckoutUiTertiaryButton.Action action = button.getCheckoutUiTertiaryButton().getAction();
        m263024s(function1, str, str2, str3, primary, (action == null || (checkoutUILinkAction2 = action.getCheckoutUILinkAction()) == null || (analytics = checkoutUILinkAction2.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) ? null : clientSideAnalytics.getReferrerId(), EnumC80088q.f330881f);
        CheckoutUiTertiaryButton.Action action2 = button.getCheckoutUiTertiaryButton().getAction();
        if (action2 != null && (checkoutUILinkAction = action2.getCheckoutUILinkAction()) != null && (resource = checkoutUILinkAction.getResource()) != null && (genericURI = resource.getGenericURI()) != null && (relativePath = genericURI.getRelativePath()) != null) {
            function2.invoke(relativePath, Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m263020o(UiMessageSection.Button button, Function1 function1, String str, String str2, String str3) {
        CheckoutUILinkAction checkoutUILinkAction;
        CheckoutUILinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        String primary = button.getCheckoutUiPrimaryButton().getPrimary();
        CheckoutUiPrimaryButton.Action action = button.getCheckoutUiPrimaryButton().getAction();
        m263024s(function1, str, str2, str3, primary, (action == null || (checkoutUILinkAction = action.getCheckoutUILinkAction()) == null || (analytics = checkoutUILinkAction.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) ? null : clientSideAnalytics.getReferrerId(), EnumC80088q.f330880e);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m263021p(UiMessageSection.Button button, Function1 function1, String str, String str2, String str3, Function2 function2) {
        CheckoutUILinkAction checkoutUILinkAction;
        CheckoutUILinkAction.Resource resource;
        GenericURI genericURI;
        String relativePath;
        CheckoutUILinkAction checkoutUILinkAction2;
        CheckoutUILinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        String primary = button.getCheckoutUiPrimaryButton().getPrimary();
        CheckoutUiPrimaryButton.Action action = button.getCheckoutUiPrimaryButton().getAction();
        m263024s(function1, str, str2, str3, primary, (action == null || (checkoutUILinkAction2 = action.getCheckoutUILinkAction()) == null || (analytics = checkoutUILinkAction2.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) ? null : clientSideAnalytics.getReferrerId(), EnumC80088q.f330881f);
        CheckoutUiPrimaryButton.Action action2 = button.getCheckoutUiPrimaryButton().getAction();
        if (action2 != null && (checkoutUILinkAction = action2.getCheckoutUILinkAction()) != null && (resource = checkoutUILinkAction.getResource()) != null && (genericURI = resource.getGenericURI()) != null && (relativePath = genericURI.getRelativePath()) != null) {
            function2.invoke(relativePath, Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m263022q(UiMessageSection.Button button, Function1 function1, String str, String str2, String str3) {
        CheckoutUILinkAction checkoutUILinkAction;
        CheckoutUILinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        String primary = button.getCheckoutUiTertiaryButton().getPrimary();
        CheckoutUiTertiaryButton.Action action = button.getCheckoutUiTertiaryButton().getAction();
        m263024s(function1, str, str2, str3, primary, (action == null || (checkoutUILinkAction = action.getCheckoutUILinkAction()) == null || (analytics = checkoutUILinkAction.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) ? null : clientSideAnalytics.getReferrerId(), EnumC80088q.f330880e);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m263023r(List list, Function2 function2, Function1 function1, String str, String str2, String str3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263018m(list, function2, function1, str, str2, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m263024s(Function1<? super NewMessageModuleTrackingData, Unit> function1, String str, String str2, String str3, String str4, String str5, EnumC80088q enumC80088q) {
        int i14 = a.f344010a[enumC80088q.ordinal()];
        if (i14 == 1) {
            function1.invoke(new NewMessageModuleTrackingData(EnumC80088q.f330880e, str, str5, str4, str, str2, str3));
        } else {
            if (i14 != 2) {
                return;
            }
            function1.invoke(new NewMessageModuleTrackingData(EnumC80088q.f330881f, str, str5, str4, str, str2, str3));
        }
    }

    /* renamed from: t */
    public static final void m263025t(String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str3;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1581228565);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1581228565, i15, -1, "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.UiMessageSectionContent (UiMessageSection.kt:206)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            interfaceC3048aMo12172C.mo12271u(-690959428);
            if (str == null) {
                str3 = str;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                str3 = str;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18400a1.m45685a(C3519q2.m15206a(companion, "UiMessageSectionHeading"), new EGDSTypographyAttributes(str, null, false, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0, 46, null), AbstractC52077e.g.f208213b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.g.f208222k << 6), 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-690948154);
            if (!StringsKt.m130339n0(str2)) {
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                C62940u.m195924b(C3519q2.m15206a(companion, "UiMessageSectionParagraph"), null, false, null, null, 0, new EgdsParagraph(str2, io0.f193082h), interfaceC3048a2, 6, 62);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn1.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83439b0.m263026u(str3, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m263026u(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263025t(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
