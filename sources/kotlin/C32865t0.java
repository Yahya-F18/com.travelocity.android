package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;

/* compiled from: QuickAccessFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Ltz2/o;", "experimentProvider", "Ltz2/u;", "telemetryProvider", "Lhr2/k0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/o;Ltz2/u;Landroidx/compose/runtime/a;II)Lhr2/k0;", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hr2.t0 */
/* loaded from: classes2.dex */
public final class C32865t0 {

    /* compiled from: QuickAccessFilterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"hr2/t0$a", "Landroidx/lifecycle/g1$c;", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.t0$a */
    public static final class a implements C4095g1.c {

        /* renamed from: b */
        public final /* synthetic */ AbstractC74583o f123880b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC74589u f123881c;

        public a(AbstractC74583o abstractC74583o, InterfaceC74589u interfaceC74589u) {
            this.f123880b = abstractC74583o;
            this.f123881c = interfaceC74589u;
        }

        @Override // androidx.view.C4095g1.c
        public <T extends AbstractC4086d1> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new C32820k0(this.f123880b, this.f123881c);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C32820k0 m97576a(AbstractC74583o abstractC74583o, InterfaceC74589u interfaceC74589u, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(1459192307);
        if ((i15 & 1) != 0) {
            abstractC74583o = (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M());
        }
        if ((i15 & 2) != 0) {
            interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1459192307, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.propertyQuickAccessFilterViewModel (QuickAccessFilterViewModel.kt:26)");
        }
        a aVar = new a(abstractC74583o, interfaceC74589u);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C32820k0.class), interfaceC4101i1M258235a, "PropertyQuickAccessFilterViewModel", aVar, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 384, 0);
        interfaceC3048a.mo12221Z();
        C32820k0 c32820k0 = (C32820k0) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c32820k0;
    }
}
