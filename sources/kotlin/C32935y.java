package kotlin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import qs1.SupplierBadgeModel;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;

/* compiled from: ConversationTopBarBadge.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lqs1/b0;", "uiState", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lqs1/b0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hs1.y */
/* loaded from: classes18.dex */
public final class C32935y {
    /* renamed from: b */
    public static final void m97728b(final SupplierBadgeModel supplierBadgeModel, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1038094755);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(supplierBadgeModel) ? 4 : 2) | i14;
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
                C3049b.m12472S(-1038094755, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.Badge (ConversationTopBarBadge.kt:15)");
            }
            if (supplierBadgeModel != null) {
                C7810a.m32195a(new AbstractC77610d.Standard(supplierBadgeModel.getState().m196056b(), EnumC77608b.f316457k), C3519q2.m15206a(modifier, "StatusBadge"), supplierBadgeModel.getText(), null, supplierBadgeModel.getContentDescription(), interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hs1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32935y.m97729c(supplierBadgeModel, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m97729c(SupplierBadgeModel supplierBadgeModel, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97728b(supplierBadgeModel, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
