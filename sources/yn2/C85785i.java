package yn2;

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
import ul2.C75959c;
import ul2.InterfaceC75958b;
import vj0.InterfaceC77835d;

/* compiled from: ProductHighlightsViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lul2/b;", "productAnalytics", "Lyn2/f;", "b", "(Lul2/b;Landroidx/compose/runtime/a;II)Lyn2/f;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yn2.i */
/* loaded from: classes2.dex */
public final class C85785i {
    @NotNull
    /* renamed from: b */
    public static final C85782f m269364b(final InterfaceC75958b interfaceC75958b, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-868189137);
        boolean z14 = true;
        if ((i15 & 1) != 0) {
            interfaceC75958b = C75959c.f307788a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-868189137, i14, -1, "com.eg.shareduicomponents.product.viewmodel.createHighlightsViewModel (ProductHighlightsViewModel.kt:136)");
        }
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        interfaceC3048a.mo12271u(-278010061);
        if ((((i14 & 14) ^ 6) <= 4 || !interfaceC3048a.mo12203Q(interfaceC75958b)) && (i14 & 6) != 4) {
            z14 = false;
        }
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC77835d) | z14 | interfaceC3048a.mo12203Q(tracking);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: yn2.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C85785i.m269365c(interfaceC75958b, interfaceC77835d, tracking);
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
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C85782f.class), interfaceC4101i1M258235a, "ProductHighlightsViewModel", c63812a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 384, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12262r();
        C85782f c85782f = (C85782f) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c85782f;
    }

    /* renamed from: c */
    public static final AbstractC4086d1 m269365c(InterfaceC75958b interfaceC75958b, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v) {
        return new C85782f(interfaceC75958b, interfaceC77835d, interfaceC74590v);
    }
}
