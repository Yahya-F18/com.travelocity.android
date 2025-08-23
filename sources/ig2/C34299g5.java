package ig2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import ke.Mark;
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
import md0.sn3;
import ni2.C55181c0;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p659v1.C77028m;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import s72.C68037m;
import sy.LodgingPlainDialog;
import sy.PropertyInfoItem;
import wg2.AbstractC79450a;
import wg2.C79456g;

/* compiled from: PropertyFeatures.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\n\u001a\u00020\t2\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a=\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u001a\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"", "Lsy/i4$c;", "features", "Ll2/h;", "spacing", "Lwg2/a;", "style", "Landroidx/compose/ui/Modifier;", "modifier", "", "l", "(Ljava/util/List;FLwg2/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lsy/fl;", "item", "", "iconTestTag", "o", "(Lsy/fl;Lwg2/a;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Lmd0/sn3;", "theme", "h", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Lwg2/a;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd0/sn3;Landroidx/compose/runtime/a;II)V", "Lke/n2;", "mark", "j", "(Lke/n2;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.g5 */
/* loaded from: classes19.dex */
public final class C34299g5 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102097h(final com.bex.graphqlmodels.egds.fragment.Icon r17, wg2.AbstractC79450a r18, final java.lang.String r19, androidx.compose.p019ui.Modifier r20, md0.sn3 r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34299g5.m102097h(com.bex.graphqlmodels.egds.fragment.Icon, wg2.a, java.lang.String, androidx.compose.ui.Modifier, md0.sn3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m102098i(Icon icon, AbstractC79450a abstractC79450a, String str, Modifier modifier, sn3 sn3Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102097h(icon, abstractC79450a, str, modifier, sn3Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m102099j(final Mark mark, final String str, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1535135249);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(mark) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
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
                C3049b.m12472S(-1535135249, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.GetGraphicAsMark (PropertyFeatures.kt:140)");
            }
            String token = mark != null ? mark.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-99567912);
            Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1) : null;
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                C18430g0.m45932a(numM195972m.intValue(), C2043r1.m7574i(C3519q2.m15206a(modifier, str), C18518c.f60317a.m48314a2(interfaceC3048aMo12172C, C18518c.f60318b)), mark.getDescription(), interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.f5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34299g5.m102100k(mark, str, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m102100k(Mark mark, String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102099j(mark, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102101l(final java.util.List<sy.LodgingCategorizedUnit.Feature> r14, final float r15, @org.jetbrains.annotations.NotNull final wg2.AbstractC79450a r16, androidx.compose.p019ui.Modifier r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34299g5.m102101l(java.util.List, float, wg2.a, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m102102m(List list, float f14, AbstractC79450a abstractC79450a, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102101l(list, f14, abstractC79450a, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m102103n(List list, float f14, AbstractC79450a abstractC79450a, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102101l(list, f14, abstractC79450a, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [a0.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* renamed from: o */
    public static final void m102104o(@NotNull final PropertyInfoItem item, @NotNull AbstractC79450a abstractC79450a, @NotNull String iconTestTag, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14;
        int i16;
        sn3 sn3Var;
        ?? r122;
        final String str;
        final AbstractC79450a style = abstractC79450a;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(iconTestTag, "iconTestTag");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2093838830);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(style) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(iconTestTag) ? 256 : 128;
        }
        int i17 = i15;
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = iconTestTag;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2093838830, i17, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PropertyInfoItem (PropertyFeatures.kt:65)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "RoomFeatureListItem");
            interfaceC3048aMo12172C.mo12271u(1483335217);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: ig2.b5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34299g5.m102105p((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM15206a, true, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            PropertyInfoItem.Graphic graphic = item.getGraphic();
            Icon icon = graphic != null ? graphic.getIcon() : null;
            sn3 theme = item.getTheme();
            if (icon == null) {
                PropertyInfoItem.Icon icon2 = item.getIcon();
                icon = icon2 != null ? icon2.getIcon() : null;
            }
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, C71327f.m223050a(style.mo250569d(), interfaceC3048aMo12172C, 0), 0.0f, 11, null);
            if (icon != null) {
                interfaceC3048aMo12172C.mo12271u(1744178796);
                i16 = 1;
                z14 = false;
                r122 = 0;
                m102097h(icon, style, iconTestTag, modifierM7352o, theme, interfaceC3048aMo12172C, i17 & 1008, 0);
                sn3Var = theme;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
                str = iconTestTag;
            } else {
                z14 = false;
                i16 = 1;
                sn3Var = theme;
                r122 = 0;
                interfaceC3048aMo12172C.mo12271u(1744413404);
                PropertyInfoItem.Graphic graphic2 = item.getGraphic();
                m102099j(graphic2 != null ? graphic2.getMark() : null, iconTestTag, modifierM7352o, interfaceC3048aMo12172C, (i17 >> 3) & 112, 0);
                str = iconTestTag;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            PropertyInfoItem.MoreInfoDialog moreInfoDialog = item.getMoreInfoDialog();
            LodgingPlainDialog lodgingPlainDialog = moreInfoDialog != null ? moreInfoDialog.getLodgingPlainDialog() : r122;
            if (lodgingPlainDialog != null) {
                interfaceC3048aMo12172C.mo12271u(1744713701);
                interfaceC3048aMo12172C.mo12271u(2134494029);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: ig2.c5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34299g5.m102106q((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C55181c0.m171735f(lodgingPlainDialog, C3519q2.m15206a(C77028m.m241498f(companion, z14, (Function1) objMo12199O2, i16, r122), "RoomFeatureListItemTextLink"), null, interfaceC3048aMo12172C, 0, 4);
                interfaceC3048aMo12172C.mo12262r();
                style = abstractC79450a;
            } else {
                interfaceC3048aMo12172C.mo12271u(1745025313);
                C79456g.m250578c(C3519q2.m15206a(FocusableKt.m6657c(companion, z14, r122, 3, r122), "RoomFeatureListItemText"), new EGDSTypographyAttributes(item.getText(), null, true, null, null, 0, 58, null), abstractC79450a, C68037m.m213518a(sn3Var), interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | 6 | ((i17 << 3) & 896), 0);
                style = abstractC79450a;
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.d5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34299g5.m102107r(item, style, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m102105p(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m102106q(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m102107r(PropertyInfoItem propertyInfoItem, AbstractC79450a abstractC79450a, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102104o(propertyInfoItem, abstractC79450a, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
