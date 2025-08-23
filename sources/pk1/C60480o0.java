package pk1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C36771f4;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import rk1.C65650a;
import rk1.C65651b;
import rz2.C66892f0;

/* compiled from: Utils.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"Lrk1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Lrk1/a;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pk1.o0 */
/* loaded from: classes18.dex */
public final class C60480o0 {
    @NotNull
    /* renamed from: a */
    public static final C65650a m188938a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1658675389);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1658675389, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.getCollectionDetailViewModel (Utils.kt:10)");
        }
        C65651b c65651b = new C65651b(C66892f0.m209675E(interfaceC3048a, 0), C36771f4.f141304a.m110173d());
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C65650a.class), interfaceC4101i1M258235a, null, c65651b, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        C65650a c65650a = (C65650a) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c65650a;
    }
}
