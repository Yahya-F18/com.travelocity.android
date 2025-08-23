package ui2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import rz2.C66903q;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: OffersInquiryExperiments.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Ltz2/o;", "experimentProvider", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/o;Landroidx/compose/runtime/a;II)Z", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ui2.m0 */
/* loaded from: classes2.dex */
public final class C75749m0 {
    /* renamed from: a */
    public static final boolean m237332a(AbstractC74583o abstractC74583o, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(2120268736);
        if ((i15 & 1) != 0) {
            abstractC74583o = (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M());
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(2120268736, i14, -1, "com.eg.shareduicomponents.offersinquiry.isImplicitSaveExperimentControl (OffersInquiryExperiments.kt:11)");
        }
        interfaceC3048a.mo12271u(-2297584);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = Boolean.valueOf(abstractC74583o.resolveExperiment(EnumC78671a.f322493a3.getId()).isControl());
            interfaceC3048a.mo12187I(objMo12199O);
        }
        boolean zBooleanValue = ((Boolean) objMo12199O).booleanValue();
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zBooleanValue;
    }
}
