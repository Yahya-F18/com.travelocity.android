package al2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p520px.LodgingInstallmentPlan;

/* compiled from: LodgingInstallmentPlan.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lpx/a;", "lodgingInstallmentPlan", "Landroidx/compose/ui/Modifier;", "modifier", "", "inDebugMode", "Lal2/e;", "size", "", "b", "(Lpx/a;Landroidx/compose/ui/Modifier;ZLal2/e;Landroidx/compose/runtime/a;II)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: al2.d */
/* loaded from: classes2.dex */
public final class C1325d {
    /* renamed from: b */
    public static final void m4254b(@NotNull final LodgingInstallmentPlan lodgingInstallmentPlan, Modifier modifier, boolean z14, @NotNull final EnumC1326e size, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final boolean z15;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(lodgingInstallmentPlan, "lodgingInstallmentPlan");
        Intrinsics.checkNotNullParameter(size, "size");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-581109260);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(lodgingInstallmentPlan) ? 4 : 2) | i14;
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
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(size) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            z15 = z14;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            boolean z16 = i18 != 0 ? true : z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-581109260, i16, -1, "com.eg.shareduicomponents.priceaffirm.LodgingInstallmentPlan (LodgingInstallmentPlan.kt:24)");
            }
            C1341t c1341tM4301c = C1341t.INSTANCE.m4301c(z16, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | 48);
            int i19 = (i16 & 1022) | ((i16 << 3) & 57344);
            Modifier modifier4 = modifier3;
            boolean z17 = z16;
            C1339r.m4278l(lodgingInstallmentPlan, modifier4, z17, c1341tM4301c, size, interfaceC3048aMo12172C, i19, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            z15 = z17;
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: al2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1325d.m4255c(lodgingInstallmentPlan, modifier2, z15, size, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m4255c(LodgingInstallmentPlan lodgingInstallmentPlan, Modifier modifier, boolean z14, EnumC1326e enumC1326e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m4254b(lodgingInstallmentPlan, modifier, z14, enumC1326e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
