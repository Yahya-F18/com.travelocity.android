package wg2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingHeader;
import rz2.C66903q;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: PropertyOffersBedBathCount.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Loy/d8;", "header", "Lmd3/e;", "style", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loy/d8;Lmd3/e;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wg2.d */
/* loaded from: classes19.dex */
public final class C79453d {
    /* renamed from: c */
    public static final void m250573c(final LodgingHeader lodgingHeader, @NotNull final AbstractC52077e style, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(style, "style");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1372445572);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingHeader) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(style) : interfaceC3048aMo12172C.mo12203Q(style) ? 32 : 16;
        }
        if ((i15 & 19) != 18 || !interfaceC3048aMo12172C.mo12229d()) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1372445572, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.typography.PropertyOffersBedBathCount (PropertyOffersBedBathCount.kt:14)");
            }
            boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322589x0.getId()).isVariant1();
            String subText = lodgingHeader != null ? lodgingHeader.getSubText() : null;
            if (zIsVariant1) {
                if (!(subText == null || subText.length() == 0)) {
                    C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "LodgingPropertyBedBathCount"), new EGDSTypographyAttributes(subText, null, true, null, null, 0, 58, null), style, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.f208154a << 6) | ((i15 << 3) & 896), 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wg2.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C79453d.m250574d(lodgingHeader, style, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        interfaceC3048aMo12172C.mo12256p();
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: wg2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79453d.m250575e(lodgingHeader, style, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m250574d(LodgingHeader lodgingHeader, AbstractC52077e abstractC52077e, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m250573c(lodgingHeader, abstractC52077e, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m250575e(LodgingHeader lodgingHeader, AbstractC52077e abstractC52077e, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m250573c(lodgingHeader, abstractC52077e, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
