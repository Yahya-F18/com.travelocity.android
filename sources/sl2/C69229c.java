package sl2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import p396l2.C42759h;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: AccessibilityElements.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "accessibilityText", "", "isHeading", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLandroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sl2.c */
/* loaded from: classes2.dex */
public final class C69229c {
    /* renamed from: c */
    public static final void m216329c(Modifier modifier, final String str, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1627990133);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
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
                C3049b.m12472S(-1627990133, i16, -1, "com.eg.shareduicomponents.product.common.InvisibleViewForAccessibilityAnnouncement (AccessibilityElements.kt:20)");
            }
            final String str2 = (str == null || StringsKt.m130339n0(str)) ? null : str;
            if (str2 != null) {
                float f14 = 1;
                Modifier modifierM7557A = C2043r1.m7557A(C2043r1.m7574i(modifier, C42759h.m134762p(f14)), C42759h.m134762p(f14));
                interfaceC3048aMo12172C.mo12271u(-998857315);
                boolean zMo12268t = ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12268t(str2);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sl2.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C69229c.m216330d(str2, z14, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                BoxKt.m7200a(C77028m.m241498f(modifierM7557A, false, (Function1) objMo12199O, 1, null), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final boolean z15 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sl2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69229c.m216331e(modifier2, str, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m216330d(String str, boolean z14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        if (z14) {
            C77035t.m241667v(semantics);
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m216331e(Modifier modifier, String str, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216329c(modifier, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
