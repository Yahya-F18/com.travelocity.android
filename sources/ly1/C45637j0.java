package ly1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;

/* compiled from: Headings.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Landroidx/compose/ui/Modifier;", "modifier", "", "e", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "badge", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ly1.j0 */
/* loaded from: classes18.dex */
public final class C45637j0 {
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143801c(@org.jetbrains.annotations.NotNull final java.lang.String r20, final java.lang.String r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ly1.C45637j0.m143801c(java.lang.String, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m143802d(String str, String str2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143801c(str, str2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m143803e(@NotNull final String text, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-436319076);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i16;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-436319076, i18, -1, "com.eg.shareduicomponents.destination.common.EnhancedDestinationsSuperHeading (Headings.kt:19)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier2 = modifier3;
            C18400a1.m45685a(modifier2, new EGDSTypographyAttributes(text, null, true, null, null, 0, 58, null), AbstractC52077e.e.f208193b, interfaceC3048a2, ((i18 >> 3) & 14) | (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.e.f208202k << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ly1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45637j0.m143804f(text, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m143804f(String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143803e(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
