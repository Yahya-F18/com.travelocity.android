package dn2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import r72.C63812a;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.InterfaceC76873n;
import vz2.AbstractC78634e;

/* compiled from: ProductReviewsViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lvz2/e;", "batching", "Ldn2/z0;", "b", "(Lvz2/e;Landroidx/compose/runtime/a;I)Ldn2/z0;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dn2.b1 */
/* loaded from: classes2.dex */
public final class C22777b1 {
    @NotNull
    /* renamed from: b */
    public static final C22827z0 m66742b(@NotNull final AbstractC78634e batching, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(batching, "batching");
        interfaceC3048a.mo12271u(-528623400);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-528623400, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.createProductReviewsViewModel (ProductReviewsViewModelImpl.kt:510)");
        }
        final InterfaceC76873n interfaceC76873nMo184982c = ((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create().mo184982c();
        final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
        final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
        interfaceC3048a.mo12271u(925511048);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC76873nMo184982c) | interfaceC3048a.mo12203Q(contextInputM209675E) | ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12203Q(batching)) || (i14 & 6) == 4) | interfaceC3048a.mo12203Q(interfaceC74590vM234673a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: dn2.a1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C22777b1.m66743c(interfaceC76873nMo184982c, contextInputM209675E, batching, interfaceC74590vM234673a);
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
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C22827z0.class), interfaceC4101i1M258235a, "ProductReviewsViewModel", c63812a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 384, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12262r();
        C22827z0 c22827z0 = (C22827z0) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c22827z0;
    }

    /* renamed from: c */
    public static final AbstractC4086d1 m66743c(InterfaceC76873n interfaceC76873n, ContextInput contextInput, AbstractC78634e abstractC78634e, InterfaceC74590v interfaceC74590v) {
        return new C22827z0(interfaceC76873n, contextInput, abstractC78634e, null, interfaceC74590v, 8, null);
    }
}
