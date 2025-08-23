package ig2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.gms.common.ConnectionResult;
import ig2.C34459u5;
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
import md0.uh1;
import md0.wn3;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p497oy.Badge;
import p607t1.C71323b;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import qr1.C62959d;
import qr1.C62963h;

/* compiled from: PropertyRatePlanBadge.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Loy/s;", "data", "", "e", "(Loy/s;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/wn3;", "theme", "Lig2/t;", "g", "(Lmd0/wn3;Landroidx/compose/runtime/a;I)Lig2/t;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ig2.u5 */
/* loaded from: classes19.dex */
public final class C34459u5 {

    /* compiled from: PropertyRatePlanBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u5$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Badge f131133d;

        /* renamed from: e */
        public final /* synthetic */ BadgeColors f131134e;

        public a(Badge badge, BadgeColors badgeColors) {
            this.f131133d = badge;
            this.f131134e = badgeColors;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m102634i(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m102635k(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m102636h(InterfaceC3048a interfaceC3048a, int i14) {
            Badge.Icon_temp icon_temp;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(890870680, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.Badge.<anonymous> (PropertyRatePlanBadge.kt:60)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(companion, C71327f.m223050a(C18515R.dimen.badge__spacing_inner_horiz, interfaceC3048a, 0), 0.0f, 2, null);
            interfaceC3048a.mo12271u(-1325307092);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: ig2.s5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34459u5.a.m102634i((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7350m, true, (Function1) objMo12199O);
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Badge badge = this.f131133d;
            BadgeColors badgeColors = this.f131134e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241497e);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Icon icon = (badge == null || (icon_temp = badge.getIcon_temp()) == null) ? null : icon_temp.getIcon();
            interfaceC3048a.mo12271u(-585529743);
            if (icon != null) {
                C62963h.m195963d(null, C62963h.m195969j(icon, uh1.EXTRA_SMALL, null, 2, null), Integer.valueOf(badgeColors.getTextColor()), null, icon.getDescription(), null, interfaceC3048a, C62959d.f251130g << 3, 41);
            }
            interfaceC3048a.mo12262r();
            final String text = badge != null ? badge.getText() : null;
            interfaceC3048a.mo12271u(-585520861);
            if (text != null) {
                interfaceC3048a.mo12271u(-585519507);
                C81400d.a aVar = new C81400d.a(0, 1, null);
                int iM257456o = aVar.m257456o(new SpanStyle(C71323b.m223039a(badgeColors.getTextColor(), interfaceC3048a, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
                try {
                    aVar.m257448g(text);
                    Unit unit = Unit.f159932a;
                    aVar.m257453l(iM257456o);
                    C81400d c81400dM257458q = aVar.m257458q();
                    interfaceC3048a.mo12262r();
                    AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null);
                    Modifier modifierM7352o = C1998d1.m7352o(companion, C71327f.m223050a(C18515R.dimen.badge__text__spacing_inner_left, interfaceC3048a, 0), 0.0f, 0.0f, 0.0f, 14, null);
                    interfaceC3048a.mo12271u(478169494);
                    boolean zMo12268t = interfaceC3048a.mo12268t(text);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: ig2.t5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C34459u5.a.m102635k(text, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C18465v0.m46469b(c81400dM257458q, bVar, C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O2, 1, null), 0, 1, null, interfaceC3048a, (AbstractC52073a.b.f208126f << 3) | 24576, 40);
                } catch (Throwable th4) {
                    aVar.m257453l(iM257456o);
                    throw th4;
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102636h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyRatePlanBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.u5$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f131135a;

        static {
            int[] iArr = new int[wn3.values().length];
            try {
                iArr[wn3.f205540g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[wn3.f205542i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[wn3.f205543j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[wn3.f205544k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[wn3.f205545l.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[wn3.f205547n.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[wn3.f205551r.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[wn3.f205556w.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[wn3.f205557x.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[wn3.f205558y.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[wn3.f205559z.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[wn3.f205525B.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[wn3.f205526C.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[wn3.f205528E.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[wn3.f205530G.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[wn3.f205532I.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[wn3.f205533J.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[wn3.f205534K.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[wn3.f205552s.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[wn3.f205553t.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[wn3.f205555v.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[wn3.f205554u.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[wn3.f205546m.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            f131135a = iArr;
        }
    }

    /* renamed from: c */
    public static final void m102627c(final Badge badge, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1854450084);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(badge) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1854450084, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.Badge (PropertyRatePlanBadge.kt:47)");
            }
            BadgeColors badgeColorsM102631g = m102631g(badge != null ? badge.getTheme_temp() : null, interfaceC3048aMo12172C, 0);
            C2774l3.m10993a(C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7565I(FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null), null, false, 3, null), C71327f.m223050a(C18515R.dimen.badge__sizing__large, interfaceC3048aMo12172C, 0)), "RoomCardMemberPriceDiscount"), C2329e.m8720d(C71327f.m223050a(C18515R.dimen.badge__corner_radius, interfaceC3048aMo12172C, 0)), C71323b.m223039a(badgeColorsM102631g.getBackgroundColor(), interfaceC3048aMo12172C, 0), 0L, null, 0.0f, C76975c.m241308e(890870680, true, new a(badge, badgeColorsM102631g), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.q5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34459u5.m102628d(badge, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m102628d(Badge badge, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102627c(badge, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102629e(final p497oy.Badge r4, androidx.compose.runtime.InterfaceC3048a r5, final int r6) {
        /*
            r0 = -1156172450(0xffffffffbb16355e, float:-0.0022919993)
            androidx.compose.runtime.a r5 = r5.mo12172C(r0)
            r1 = r6 & 6
            r2 = 2
            if (r1 != 0) goto L17
            boolean r1 = r5.mo12203Q(r4)
            if (r1 == 0) goto L14
            r1 = 4
            goto L15
        L14:
            r1 = r2
        L15:
            r1 = r1 | r6
            goto L18
        L17:
            r1 = r6
        L18:
            r3 = r1 & 3
            if (r3 != r2) goto L27
            boolean r2 = r5.mo12229d()
            if (r2 != 0) goto L23
            goto L27
        L23:
            r5.mo12256p()
            goto L64
        L27:
            boolean r2 = androidx.compose.runtime.C3049b.m12463J()
            if (r2 == 0) goto L33
            r2 = -1
            java.lang.String r3 = "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PropertyRatePlanBadge (PropertyRatePlanBadge.kt:37)"
            androidx.compose.runtime.C3049b.m12472S(r0, r1, r2, r3)
        L33:
            r0 = 0
            if (r4 == 0) goto L3b
            java.lang.String r2 = r4.getText()
            goto L3c
        L3b:
            r2 = r0
        L3c:
            if (r2 != 0) goto L46
            if (r4 == 0) goto L44
            oy.s$a r0 = r4.getIcon_temp()
        L44:
            if (r0 == 0) goto L5b
        L46:
            r0 = r1 & 14
            m102627c(r4, r5, r0)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.p019ui.Modifier.INSTANCE
            int r1 = com.expediagroup.egds.tokens.C18515R.dimen.spacing__1x
            r2 = 0
            float r1 = p607t1.C71327f.m223050a(r1, r5, r2)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.C2043r1.m7587v(r0, r1)
            androidx.compose.foundation.layout.C2049t1.m7612a(r0, r5, r2)
        L5b:
            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
            if (r0 == 0) goto L64
            androidx.compose.runtime.C3049b.m12471R()
        L64:
            n0.i2 r5 = r5.mo12181F()
            if (r5 == 0) goto L72
            ig2.r5 r0 = new ig2.r5
            r0.<init>()
            r5.mo12535a(r0)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34459u5.m102629e(oy.s, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: f */
    public static final Unit m102630f(Badge badge, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102629e(badge, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final BadgeColors m102631g(wn3 wn3Var, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-145844032);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-145844032, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.badgeColor (PropertyRatePlanBadge.kt:107)");
        }
        BadgeColors badgeColors = new BadgeColors(C18515R.color.badge__deal__generic__text_color, C18515R.color.badge__deal__generic__background_color);
        switch (wn3Var != null ? b.f131135a[wn3Var.ordinal()] : -1) {
            case 1:
                badgeColors = new BadgeColors(C18515R.color.badge__brand__text_color, C18515R.color.badge__brand__background_color);
                break;
            case 2:
                badgeColors = new BadgeColors(C18515R.color.badge__deal__add_on__text_color, C18515R.color.badge__deal__add_on__background_color);
                break;
            case 3:
                badgeColors = new BadgeColors(C18515R.color.badge__deal__bundled__text_color, C18515R.color.badge__deal__bundled__background_color);
                break;
            case 5:
                badgeColors = new BadgeColors(C18515R.color.badge__deal__member__text_color, C18515R.color.badge__deal__member__background_color);
                break;
            case 6:
                badgeColors = new BadgeColors(C18515R.color.badge__family_friendly__text_color, C18515R.color.badge__family_friendly__background_color);
                break;
            case 7:
                badgeColors = new BadgeColors(C18515R.color.badge__loyalty__extra_high_tier__text_color, C18515R.color.badge__loyalty__extra_high_tier__background_color);
                break;
            case 8:
                badgeColors = new BadgeColors(C18515R.color.badge__loyalty__high_tier__text_color, C18515R.color.badge__loyalty__high_tier__background_color);
                break;
            case 9:
                badgeColors = new BadgeColors(C18515R.color.badge__loyalty__low_tier__text_color, C18515R.color.badge__loyalty__low_tier__background_color);
                break;
            case 10:
                badgeColors = new BadgeColors(C18515R.color.badge__loyalty__middle_tier__text_color, C18515R.color.badge__loyalty__middle_tier__background_color);
                break;
            case 11:
                badgeColors = new BadgeColors(C18515R.color.badge__notification__text_color, C18515R.color.badge__notification__background_color);
                break;
            case 12:
                badgeColors = new BadgeColors(C18515R.color.badge__saved__text_color, C18515R.color.badge__saved__background_color);
                break;
            case 13:
                badgeColors = new BadgeColors(C18515R.color.badge__sponsored__text_color, C18515R.color.badge__sponsored__background_color);
                break;
            case 14:
                badgeColors = new BadgeColors(C18515R.color.badge__success__text_color, C18515R.color.badge__success__background_color);
                break;
            case 15:
                badgeColors = new BadgeColors(C18515R.color.badge__supplier_promo__text_color, C18515R.color.badge__supplier_promo__background_color);
                break;
            case 16:
                badgeColors = new BadgeColors(C18515R.color.badge__viewed__text_color, C18515R.color.badge__viewed__background_color);
                break;
            case 17:
                badgeColors = new BadgeColors(C18515R.color.badge__vip__text_color, C18515R.color.badge__vip__background_color);
                break;
            case 18:
                badgeColors = new BadgeColors(C18515R.color.badge__vip_access__text_color, C18515R.color.badge__vip_access__background_color);
                break;
            case 19:
                badgeColors = new BadgeColors(C18515R.color.badge__global_loyalty__extra_high_tier__text_color, C18515R.color.badge__global_loyalty__extra_high_tier__background_color);
                break;
            case 20:
                badgeColors = new BadgeColors(C18515R.color.badge__global_loyalty__high_tier__text_color, C18515R.color.badge__global_loyalty__high_tier__background_color);
                break;
            case 21:
                badgeColors = new BadgeColors(C18515R.color.badge__global_loyalty__middle_tier__text_color, C18515R.color.badge__global_loyalty__middle_tier__background_color);
                break;
            case 22:
                badgeColors = new BadgeColors(C18515R.color.badge__global_loyalty__low_tier__text_color, C18515R.color.badge__global_loyalty__low_tier__background_color);
                break;
            case ConnectionResult.API_DISABLED /* 23 */:
                badgeColors = new BadgeColors(C18515R.color.badge__utility_emphasis__text_color, C18515R.color.badge__utility_emphasis__background_color);
                break;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return badgeColors;
    }
}
