package on2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import r72.C63812a;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: ProductTravelerSelectorViewModel.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"Lon2/a;", "b", "(Landroidx/compose/runtime/a;I)Lon2/a;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: on2.c */
/* loaded from: classes2.dex */
public final class C57971c {
    @NotNull
    /* renamed from: b */
    public static final C57969a m181318b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2111752710);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2111752710, i14, -1, "com.eg.shareduicomponents.product.selector.viewmodel.createTravelerSelectorViewModel (ProductTravelerSelectorViewModel.kt:694)");
        }
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        interfaceC3048a.mo12271u(-1550831965);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(tracking);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: on2.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C57971c.m181319c(tracking);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1820531104);
        C63812a c63812a = new C63812a((Function0) objMo12199O);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C57969a.class), interfaceC4101i1M258235a, "ProductTravelerSelectorViewModel", c63812a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 384, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12262r();
        C57969a c57969a = (C57969a) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c57969a;
    }

    /* renamed from: c */
    public static final AbstractC4086d1 m181319c(InterfaceC74590v interfaceC74590v) {
        return new C57969a(interfaceC74590v);
    }
}
