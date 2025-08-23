package be2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AmenityData;
import cd2.LodgingCardData;
import cd2.MissingFilterData;
import cd2.PerkData;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import md3.AbstractC52073a;

/* compiled from: MissingFiltersView.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lcd2/k;", "card", "", "b", "(Lcd2/k;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: be2.b */
/* loaded from: classes19.dex */
public final class C6436b {
    /* renamed from: b */
    public static final void m27995b(final LodgingCardData lodgingCardData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<PerkData> listM32567x;
        float fM48112A5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-36962238);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(lodgingCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-36962238, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.missingfilters.MissingFiltersSection (MissingFiltersView.kt:14)");
            }
            MissingFilterData missingFilters = lodgingCardData != null ? lodgingCardData.getMissingFilters() : null;
            if (missingFilters != null) {
                List<AmenityData> listM32548e = lodgingCardData.m32548e();
                if ((listM32548e == null || listM32548e.isEmpty()) && ((listM32567x = lodgingCardData.m32567x()) == null || listM32567x.isEmpty())) {
                    interfaceC3048aMo12172C.mo12271u(1852672752);
                    fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1852674064);
                    fM48112A5 = C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b);
                    interfaceC3048aMo12172C.mo12262r();
                }
                float f14 = fM48112A5;
                MissingFilterData missingFilterData = missingFilters;
                C18465v0.m46468a(missingFilterData.getLabel(), missingFilterData.getTextStyle(), C1998d1.m7352o(FocusableKt.m6657c(C3519q2.m15206a(FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null), "MissingFilters"), true, null, 2, null), 0.0f, f14, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 5, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: be2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6436b.m27996c(lodgingCardData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m27996c(LodgingCardData lodgingCardData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m27995b(lodgingCardData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
