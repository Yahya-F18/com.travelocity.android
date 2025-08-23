package pb2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsPlainText;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.uq4;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p497oy.LodgingCardShoppingButton;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.ShoppingLinkFragment;
import pc3.EnumC59868b;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import s72.C68032h;
import s72.C68039o;
import sb3.EnumC68177b;
import v20.ShoppingBannerContentFragment;
import v20.ShoppingBannerFragment;
import v20.ShoppingBannerMessageFragment;
import v20.ShoppingBannerThemeFragment;
import vj0.InterfaceC77835d;

/* compiled from: ShoppingBannerComponents.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001aR\u0010\u0013\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00060\u000eH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u0019\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0001¢\u0006\u0004\b$\u0010%\u001a\u0019\u0010'\u001a\u00020&2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0001¢\u0006\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lwr/qj;", "shoppingLink", "Loy/y6;", "shoppingButton", "Lvj0/d;", "signalProvider", "", "m", "(Lwr/qj;Loy/y6;Lvj0/d;Landroidx/compose/runtime/a;II)V", "", "httpURI", "target", "Lpb2/i;", "contentProvider", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "s", "(Ljava/lang/String;Ljava/lang/String;Lpb2/i;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lv20/i$c;", "graphic", "h", "(Landroidx/compose/ui/Modifier;Lv20/i$c;Landroidx/compose/runtime/a;II)V", "Lv20/b0;", GrowthMobileProviderImpl.MESSAGE, "Lmd3/a;", "egdsTextStyle", "j", "(Landroidx/compose/ui/Modifier;Lv20/b0;Lmd3/a;Landroidx/compose/runtime/a;I)V", "Lv20/s$g;", "theme", "Lsb3/b;", "r", "(Lv20/s$g;Landroidx/compose/runtime/a;I)Lsb3/b;", "Ldb3/c;", "q", "(Lv20/s$g;Landroidx/compose/runtime/a;I)Ldb3/c;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pb2.h */
/* loaded from: classes19.dex */
public final class C59834h {
    /* renamed from: h */
    public static final void m187044h(Modifier modifier, final ShoppingBannerContentFragment.Graphic graphic, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment uIGraphicFragment2;
        UIGraphicFragment uIGraphicFragment3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-923762259);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(graphic) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-923762259, i16, -1, "com.eg.shareduicomponents.lodging.banner.BannerGraphicIllustration (ShoppingBannerComponents.kt:157)");
            }
            UIGraphicFragment.OnIllustration onIllustration = (graphic == null || (uIGraphicFragment3 = graphic.getUIGraphicFragment()) == null) ? null : uIGraphicFragment3.getOnIllustration();
            UIGraphicFragment.OnIcon onIcon = (graphic == null || (uIGraphicFragment2 = graphic.getUIGraphicFragment()) == null) ? null : uIGraphicFragment2.getOnIcon();
            UIGraphicFragment.OnMark onMark = (graphic == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null) ? null : uIGraphicFragment.getOnMark();
            if (onIllustration == null || StringsKt.m130339n0(onIllustration.getLink())) {
                modifier3 = modifier4;
                if (onIcon != null) {
                    interfaceC3048aMo12172C.mo12271u(832100429);
                    if (onIcon.getIcon().getSpotLight() != null && StringsKt.toIntOrNull(onIcon.getIcon().getId()) != null) {
                        EnumC59868b enumC59868bM213510a = C68032h.m213510a(onIcon.getIcon().getSpotLight());
                        if (enumC59868bM213510a == null) {
                            enumC59868bM213510a = EnumC59868b.f237984f;
                        }
                        C18472z.m46563a(Integer.parseInt(onIcon.getIcon().getId()), C3519q2.m15206a(modifier3, "SHOPPING_BANNER_ICON"), false, enumC59868bM213510a, null, interfaceC3048aMo12172C, 0, 20);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else if (onMark != null) {
                    interfaceC3048aMo12172C.mo12271u(832613696);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(832668783);
                    interfaceC3048aMo12172C.mo12262r();
                }
            } else {
                interfaceC3048aMo12172C.mo12271u(831633228);
                Modifier modifierM15206a = C3519q2.m15206a(modifier4, "SHOPPING_BANNER_GRAPHIC");
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(onIllustration.getLink(), false, null, false, 14, null);
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                modifier3 = modifier4;
                C18399a0.m45666b(remote, modifierM15206a, null, new AbstractC62205g.SizeValue(c18518c.m48354f2(interfaceC3048aMo12172C, i18), c18518c.m48354f2(interfaceC3048aMo12172C, i18), null), null, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1572864, 0, 8116);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pb2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59834h.m187045i(modifier3, graphic, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m187045i(Modifier modifier, ShoppingBannerContentFragment.Graphic graphic, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m187044h(modifier, graphic, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m187046j(@NotNull final Modifier modifier, @NotNull final ShoppingBannerMessageFragment message, @NotNull AbstractC52073a egdsTextStyle, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AbstractC52073a abstractC52073a;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(egdsTextStyle, "egdsTextStyle");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(40252026);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(message) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(egdsTextStyle) : interfaceC3048aMo12172C.mo12203Q(egdsTextStyle) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            abstractC52073a = egdsTextStyle;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(40252026, i15, -1, "com.eg.shareduicomponents.lodging.banner.BannerMessage (ShoppingBannerComponents.kt:199)");
            }
            ShoppingBannerMessageFragment.OnEGDSPlainText onEGDSPlainText = message.getType().getOnEGDSPlainText();
            final EgdsPlainText egdsPlainText = onEGDSPlainText != null ? onEGDSPlainText.getEgdsPlainText() : null;
            if (egdsPlainText == null) {
                abstractC52073a = egdsTextStyle;
            } else {
                interfaceC3048aMo12172C.mo12271u(110000792);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsPlainText);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: pb2.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C59834h.m187047k(egdsPlainText, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                abstractC52073a = egdsTextStyle;
                C18465v0.m46468a(egdsPlainText.getText(), abstractC52073a, C3519q2.m15206a(C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), "SHOPPING_BANNER_MESSAGE"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | ((i15 >> 3) & 112), 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pb2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59834h.m187048l(modifier, message, abstractC52073a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m187047k(EgdsPlainText egdsPlainText, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = egdsPlainText.getAccessibility();
        if (accessibility == null) {
            accessibility = egdsPlainText.getText();
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m187048l(Modifier modifier, ShoppingBannerMessageFragment shoppingBannerMessageFragment, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187046j(modifier, shoppingBannerMessageFragment, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01db  */
    /* JADX WARN: Type inference failed for: r13v1, types: [tc3.j$d] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m187049m(p714wr.ShoppingLinkFragment r23, p497oy.LodgingCardShoppingButton r24, vj0.InterfaceC77835d r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pb2.C59834h.m187049m(wr.qj, oy.y6, vj0.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m187050n(InterfaceC77835d interfaceC77835d, ShoppingLinkFragment shoppingLinkFragment) {
        if (interfaceC77835d != null) {
            interfaceC77835d.publish(new C59847u(shoppingLinkFragment.getActionId()));
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m187051o(InterfaceC77835d interfaceC77835d, LodgingCardShoppingButton.Action action) {
        if (interfaceC77835d != null) {
            interfaceC77835d.publish(new C59847u(action.getActionId()));
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m187052p(ShoppingLinkFragment shoppingLinkFragment, LodgingCardShoppingButton lodgingCardShoppingButton, InterfaceC77835d interfaceC77835d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m187049m(shoppingLinkFragment, lodgingCardShoppingButton, interfaceC77835d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final db3.EGDSColorTheme m187053q(v20.ShoppingBannerFragment.Theme r3, androidx.compose.runtime.InterfaceC3048a r4, int r5) {
        /*
            r0 = -2118173438(0xffffffff81bf3d02, float:-7.024986E-38)
            r4.mo12271u(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.eg.shareduicomponents.lodging.banner.getBannerColorTheme (ShoppingBannerComponents.kt:227)"
            androidx.compose.runtime.C3049b.m12472S(r0, r5, r1, r2)
        L12:
            r5 = 0
            if (r3 == 0) goto L26
            v20.s0 r3 = r3.getShoppingBannerThemeFragment()
            if (r3 == 0) goto L26
            v20.s0$a r3 = r3.getThemeProvider()
            if (r3 == 0) goto L26
            ke.k1 r3 = r3.getEgdsThemeProvider()
            goto L27
        L26:
            r3 = r5
        L27:
            r0 = 0
            boolean r1 = androidx.compose.foundation.C2654u.m10476a(r4, r0)
            if (r1 == 0) goto L3d
            if (r3 == 0) goto L3b
            ke.k1$a r3 = r3.getDarkMode()
            if (r3 == 0) goto L3b
            ke.l1 r3 = r3.getEgdsThemeProviderConfig()
            goto L49
        L3b:
            r3 = r5
            goto L49
        L3d:
            if (r3 == 0) goto L3b
            ke.k1$b r3 = r3.getLightMode()
            if (r3 == 0) goto L3b
            ke.l1 r3 = r3.getEgdsThemeProviderConfig()
        L49:
            if (r3 == 0) goto L50
            md0.wq0 r3 = r3.getThemeProviderColor()
            goto L51
        L50:
            r3 = r5
        L51:
            r1 = -325062282(0xffffffffec9ff176, float:-1.5468758E27)
            r4.mo12271u(r1)
            if (r3 != 0) goto L5a
            goto L5e
        L5a:
            db3.c r5 = s72.C68039o.m213528h(r3, r4, r0)
        L5e:
            r4.mo12262r()
            if (r5 != 0) goto L67
            db3.c r5 = db3.C21575f.m63406e(r4, r0)
        L67:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L70
            androidx.compose.runtime.C3049b.m12471R()
        L70:
            r4.mo12262r()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: pb2.C59834h.m187053q(v20.s$g, androidx.compose.runtime.a, int):db3.c");
    }

    @NotNull
    /* renamed from: r */
    public static final EnumC68177b m187054r(ShoppingBannerFragment.Theme theme, InterfaceC3048a interfaceC3048a, int i14) {
        ShoppingBannerThemeFragment shoppingBannerThemeFragment;
        interfaceC3048a.mo12271u(164060955);
        if (C3049b.m12463J()) {
            C3049b.m12472S(164060955, i14, -1, "com.eg.shareduicomponents.lodging.banner.getCardBackgroundFromTheme (ShoppingBannerComponents.kt:218)");
        }
        EnumC68177b enumC68177bM213527g = C68039o.m213527g((theme == null || (shoppingBannerThemeFragment = theme.getShoppingBannerThemeFragment()) == null) ? null : shoppingBannerThemeFragment.getBackgroundTheme());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return enumC68177bM213527g;
    }

    /* renamed from: s */
    public static final void m187055s(String str, String str2, C59835i c59835i, @NotNull Function1<? super AbstractC7918j1, Unit> interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (str == null || str.length() == 0) {
            return;
        }
        if (c59835i != null) {
            c59835i.mo194901a();
        }
        if (str2 == null) {
            str2 = uq4.f202408i.getRawValue();
        }
        interaction.invoke(new AbstractC7918j1.q0(InterfaceC35840b.INSTANCE.m107156a(new HttpURI(str), str2), new Function0() { // from class: pb2.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C59834h.m187056t();
            }
        }));
    }

    /* renamed from: t */
    public static final Unit m187056t() {
        return Unit.f159932a;
    }
}
