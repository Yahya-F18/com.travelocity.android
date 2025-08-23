package ml1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.C18472z;
import gd3.EGDSIconSpotlightAttributes;
import ke.Mark;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.vh1;
import md0.wh1;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import pc3.EnumC59867a;
import pc3.EnumC59868b;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;

/* compiled from: UIGraphic.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\f\u0010\u000b\u001a+\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\r\u0010\b¨\u0006\u000e"}, m122960d2 = {"Llq/fi;", "uiGraphicFragment", "Landroidx/compose/ui/Modifier;", "modifier", "", "iconAsSpotlight", "", "e", "(Llq/fi;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "uiGraphFragment", "k", "(Llq/fi;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "i", "g", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ml1.m2 */
/* loaded from: classes18.dex */
public final class C52501m2 {
    /* renamed from: e */
    public static final void m164997e(@NotNull final UIGraphicFragment uiGraphicFragment, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        final boolean z15;
        Intrinsics.checkNotNullParameter(uiGraphicFragment, "uiGraphicFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1318241268);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(uiGraphicFragment) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            z15 = z14;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier;
            boolean z16 = i18 != 0 ? false : z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1318241268, i16, -1, "com.eg.shareduicomponents.bookingservicing.common.BookingServicingUiGraphic (UIGraphic.kt:29)");
            }
            if (uiGraphicFragment.getOnIcon() != null) {
                interfaceC3048aMo12172C.mo12271u(-1650755614);
                modifier2 = modifier4;
                m164999g(uiGraphicFragment, modifier2, z16, interfaceC3048aMo12172C, i16 & 1022, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                modifier2 = modifier4;
                if (uiGraphicFragment.getOnIllustration() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1650618997);
                    m165001i(uiGraphicFragment, modifier2, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (uiGraphicFragment.getOnMark() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1650499213);
                    m165003k(uiGraphicFragment, modifier2, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1650429835);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            z15 = z16;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ml1.i2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52501m2.m164998f(uiGraphicFragment, modifier3, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m164998f(UIGraphicFragment uIGraphicFragment, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164997e(uIGraphicFragment, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m164999g(final UIGraphicFragment uIGraphicFragment, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Icon icon;
        Icon icon2;
        Icon icon3;
        EnumC59868b enumC59868bM213510a;
        Icon icon4;
        vh1 spotLight;
        Icon icon5;
        Icon icon6;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-973422588);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                z14 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-973422588, i16, -1, "com.eg.shareduicomponents.bookingservicing.common.GraphicAsIcon (UIGraphic.kt:72)");
            }
            UIGraphicFragment.OnIcon onIcon = uIGraphicFragment.getOnIcon();
            wh1 theme = null;
            description = null;
            String description = null;
            theme = null;
            String id4 = (onIcon == null || (icon6 = onIcon.getIcon()) == null) ? null : icon6.getId();
            interfaceC3048aMo12172C.mo12271u(-874829538);
            Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(-1625876745);
                    UIGraphicFragment.OnIcon onIcon2 = uIGraphicFragment.getOnIcon();
                    if (onIcon2 != null && (icon5 = onIcon2.getIcon()) != null) {
                        description = icon5.getDescription();
                    }
                    String str = description != null ? description : "";
                    UIGraphicFragment.OnIcon onIcon3 = uIGraphicFragment.getOnIcon();
                    if (onIcon3 == null || (icon4 = onIcon3.getIcon()) == null || (spotLight = icon4.getSpotLight()) == null || (enumC59868bM213510a = C68032h.m213510a(spotLight)) == null) {
                        enumC59868bM213510a = EnumC59868b.f237984f;
                    }
                    C18472z.m46564b(new EGDSIconSpotlightAttributes(iIntValue, true, str, enumC59868bM213510a), C3519q2.m15206a(modifier, "IconGraphicSpotlight"), interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1625359417);
                    Modifier modifierM15206a = C3519q2.m15206a(modifier, "IconGraphic");
                    AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0);
                    UIGraphicFragment.OnIcon onIcon4 = uIGraphicFragment.getOnIcon();
                    EnumC59867a enumC59867aM213507b = C68031g.m213507b((onIcon4 == null || (icon3 = onIcon4.getIcon()) == null) ? null : icon3.getSize());
                    UIGraphicFragment.OnIcon onIcon5 = uIGraphicFragment.getOnIcon();
                    String description2 = (onIcon5 == null || (icon2 = onIcon5.getIcon()) == null) ? null : icon2.getDescription();
                    if (description2 == null) {
                        description2 = "";
                    }
                    UIGraphicFragment.OnIcon onIcon6 = uIGraphicFragment.getOnIcon();
                    if (onIcon6 != null && (icon = onIcon6.getIcon()) != null) {
                        theme = icon.getTheme();
                    }
                    C18470y.m46501b(abstractC31158cM223049c, enumC59867aM213507b, modifierM15206a, description2, C68032h.m213511b(theme), interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final boolean z15 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ml1.j2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52501m2.m165000h(uIGraphicFragment, modifier2, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m165000h(UIGraphicFragment uIGraphicFragment, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164999g(uIGraphicFragment, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m165001i(final p415lq.UIGraphicFragment r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ml1.C52501m2.m165001i(lq.fi, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m165002j(UIGraphicFragment uIGraphicFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m165001i(uIGraphicFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m165003k(final UIGraphicFragment uIGraphicFragment, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Mark mark;
        Mark mark2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1396135628);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1396135628, i16, -1, "com.eg.shareduicomponents.bookingservicing.common.GraphicAsMark (UIGraphic.kt:44)");
            }
            UIGraphicFragment.OnMark onMark = uIGraphicFragment.getOnMark();
            String description = null;
            String token = (onMark == null || (mark2 = onMark.getMark()) == null) ? null : mark2.getToken();
            interfaceC3048aMo12172C.mo12271u(-762104942);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, CarConstants.KEY_MARK, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "MarkGraphic");
                UIGraphicFragment.OnMark onMark2 = uIGraphicFragment.getOnMark();
                if (onMark2 != null && (mark = onMark2.getMark()) != null) {
                    description = mark.getDescription();
                }
                C18430g0.m45932a(iIntValue, modifierM15206a, description, interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ml1.k2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52501m2.m165004l(uIGraphicFragment, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m165004l(UIGraphicFragment uIGraphicFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m165003k(uIGraphicFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
