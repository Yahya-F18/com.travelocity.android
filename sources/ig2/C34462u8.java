package ig2;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import io.ably.lib.transport.Defaults;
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
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingHeader;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import sy.LodgingCategorizedUnit;
import sy.LodgingOfferSelectionHeader;
import sy.PropertyUnit;
import sy.PropertyUnitDetailsDialog;
import sy.RatePlan;
import tz2.InterfaceC74590v;

/* compiled from: UnitCategorization.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ay\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\tH\u0001¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lig2/j7;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "", "isWithinRoomInformationDialog", "isOptionsFirst", "isLoyaltyActive", "isCompactRoomCard", "", "buttonLabel", "Lkotlin/Function1;", "Lig2/x6;", "", "reserveButtonHandler", "Lkotlin/Function0;", "reserveDismissDialog", "l", "(Lig2/j7;Landroidx/compose/ui/Modifier;ZZZZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "verticalSpacing", "x", "(ZLig2/j7;FLandroidx/compose/runtime/a;I)V", "header", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.u8 */
/* loaded from: classes19.dex */
public final class C34462u8 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0101  */
    /* JADX WARN: Type inference failed for: r1v18, types: [com.expediagroup.egds.tokens.c] */
    /* JADX WARN: Type inference failed for: r4v23, types: [androidx.compose.ui.Modifier, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.compose.runtime.a] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102670l(@org.jetbrains.annotations.NotNull final ig2.C34337j7 r44, androidx.compose.p019ui.Modifier r45, boolean r46, boolean r47, boolean r48, boolean r49, java.lang.String r50, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r51, kotlin.jvm.functions.Function0<kotlin.Unit> r52, androidx.compose.runtime.InterfaceC3048a r53, final int r54, final int r55) {
        /*
            Method dump skipped, instructions count: 1606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34462u8.m102670l(ig2.j7, androidx.compose.ui.Modifier, boolean, boolean, boolean, boolean, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m102671m() {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m102672n(C34337j7 c34337j7, InterfaceC74590v interfaceC74590v) {
        LodgingOfferSelectionHeader lodgingOfferSelectionHeader;
        RatePlan ratePlan;
        String id4;
        String id5;
        RatePlan ratePlan2;
        String id6;
        String id7;
        LodgingCategorizedUnit.SecondaryHeader secondaryHeader = c34337j7.getData().getSecondaryHeader();
        if (secondaryHeader != null && (lodgingOfferSelectionHeader = secondaryHeader.getLodgingOfferSelectionHeader()) != null) {
            Integer intOrNull = null;
            if (lodgingOfferSelectionHeader.getDialog() != null) {
                PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
                Integer intOrNull2 = (propertyUnitM102221p == null || (id7 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id7);
                PropertyUnit.RatePlan ratePlanM102219n = c34337j7.m102219n();
                C34504y6.m102760b(interfaceC74590v, intOrNull2, (ratePlanM102219n == null || (ratePlan2 = ratePlanM102219n.getRatePlan()) == null || (id6 = ratePlan2.getId()) == null) ? null : StringsKt.toIntOrNull(id6), null, null, null, 28, null);
            }
            LodgingOfferSelectionHeader.ComplexDialog complexDialog = lodgingOfferSelectionHeader.getComplexDialog();
            if (complexDialog != null) {
                complexDialog.getLodgingPolicyDialog();
            }
            PropertyUnit propertyUnitM102221p2 = c34337j7.m102221p();
            Integer intOrNull3 = (propertyUnitM102221p2 == null || (id5 = propertyUnitM102221p2.getId()) == null) ? null : StringsKt.toIntOrNull(id5);
            PropertyUnit.RatePlan ratePlanM102219n2 = c34337j7.m102219n();
            if (ratePlanM102219n2 != null && (ratePlan = ratePlanM102219n2.getRatePlan()) != null && (id4 = ratePlan.getId()) != null) {
                intOrNull = StringsKt.toIntOrNull(id4);
            }
            C34504y6.m102770l(interfaceC74590v, intOrNull3, intOrNull, null, null, null, 28, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m102673o(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m102674p(C34337j7 c34337j7, InterfaceC74590v interfaceC74590v) {
        C34431s.m102358h(c34337j7.getData().m220238p(), interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m102675q(InterfaceC74590v interfaceC74590v, C34337j7 c34337j7) {
        RatePlan ratePlan;
        String id4;
        String id5;
        PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
        Integer intOrNull = null;
        Integer intOrNull2 = (propertyUnitM102221p == null || (id5 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id5);
        PropertyUnit.RatePlan ratePlanM102219n = c34337j7.m102219n();
        if (ratePlanM102219n != null && (ratePlan = ratePlanM102219n.getRatePlan()) != null && (id4 = ratePlan.getId()) != null) {
            intOrNull = StringsKt.toIntOrNull(id4);
        }
        C34504y6.m102770l(interfaceC74590v, intOrNull2, intOrNull, null, null, null, 28, null);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m102676r(C34337j7 c34337j7, Modifier modifier, boolean z14, boolean z15, boolean z16, boolean z17, String str, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102670l(c34337j7, modifier, z14, z15, z16, z17, str, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m102677s(C34337j7 c34337j7, int i14) {
        C34337j7.m102185G(c34337j7, i14, false, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m102678t(C34337j7 c34337j7, InterfaceC74590v interfaceC74590v, int i14) {
        RatePlan ratePlan;
        c34337j7.m102195K(i14);
        PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
        String id4 = null;
        String id5 = propertyUnitM102221p != null ? propertyUnitM102221p.getId() : null;
        PropertyUnit.RatePlan ratePlanM102219n = c34337j7.m102219n();
        if (ratePlanM102219n != null && (ratePlan = ratePlanM102219n.getRatePlan()) != null) {
            id4 = ratePlan.getId();
        }
        C34504y6.m102766h(interfaceC74590v, id5, id4, null, null, null, 28, null);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m102679u(C34337j7 c34337j7, InterfaceC74590v interfaceC74590v, int i14) {
        RatePlan ratePlan;
        c34337j7.m102197M(i14);
        PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
        String id4 = null;
        String id5 = propertyUnitM102221p != null ? propertyUnitM102221p.getId() : null;
        PropertyUnit.RatePlan ratePlanM102219n = c34337j7.m102219n();
        if (ratePlanM102219n != null && (ratePlan = ratePlanM102219n.getRatePlan()) != null) {
            id4 = ratePlan.getId();
        }
        C34504y6.m102766h(interfaceC74590v, id5, id4, null, null, null, 28, null);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m102680v(@NotNull final String header, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(header, "header");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1328035935);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(header) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1328035935, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.UnitCategorizationHeader (UnitCategorization.kt:211)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(null, new EGDSTypographyAttributes(header, null, true, null, null, 0, 58, null), AbstractC52077e.g.f208213b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.g.f208222k << 6), 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.k8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34462u8.m102681w(header, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m102681w(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102680v(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m102682x(final boolean z14, final C34337j7 c34337j7, final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        PropertyUnit.DetailsDialog detailsDialog;
        PropertyUnitDetailsDialog propertyUnitDetailsDialog;
        PropertyUnitDetailsDialog.Content content;
        PropertyUnitDetailsDialog.RatePlanTitle ratePlanTitle;
        LodgingHeader lodgingHeader;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-497440705);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c34337j7) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-497440705, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.showHeader (UnitCategorization.kt:197)");
            }
            if (z14) {
                PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
                String text = (propertyUnitM102221p == null || (detailsDialog = propertyUnitM102221p.getDetailsDialog()) == null || (propertyUnitDetailsDialog = detailsDialog.getPropertyUnitDetailsDialog()) == null || (content = propertyUnitDetailsDialog.getContent()) == null || (ratePlanTitle = content.getRatePlanTitle()) == null || (lodgingHeader = ratePlanTitle.getLodgingHeader()) == null) ? null : lodgingHeader.getText();
                if (text != null) {
                    m102680v(text, interfaceC3048aMo12172C, 0);
                    C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, f14), interfaceC3048aMo12172C, 0);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.t8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34462u8.m102683y(z14, c34337j7, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m102683y(boolean z14, C34337j7 c34337j7, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102682x(z14, c34337j7, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
