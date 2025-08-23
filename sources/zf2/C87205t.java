package zf2;

import a03.InterfaceC0087n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p556qy.LocationQuery;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.InterfaceC76873n;

/* compiled from: GTProductViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a.\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0082\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"T", "", "item", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;", "Lzf2/r;", "d", "(Landroidx/compose/runtime/a;I)Lzf2/r;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zf2.t */
/* loaded from: classes19.dex */
public final class C87205t {

    /* compiled from: GTProductViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"zf2/t$a", "Landroidx/lifecycle/g1$c;", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zf2.t$a */
    public static final class a implements C4095g1.c {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC76873n f361019b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC0087n<LocationQuery.Data> f361020c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC74583o f361021d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f361022e;

        public a(InterfaceC76873n interfaceC76873n, InterfaceC0087n<LocationQuery.Data> interfaceC0087n, AbstractC74583o abstractC74583o, InterfaceC74590v interfaceC74590v) {
            this.f361019b = interfaceC76873n;
            this.f361020c = interfaceC0087n;
            this.f361021d = abstractC74583o;
            this.f361022e = interfaceC74590v;
        }

        @Override // androidx.view.C4095g1.c
        public <T extends AbstractC4086d1> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new C87203r(this.f361019b, this.f361020c, this.f361021d, this.f361022e);
        }
    }

    /* renamed from: c */
    public static final <T> Set<T> m273993c(Set<? extends T> set, T t14) {
        Set setU1 = CollectionsKt.m123360u1(set);
        setU1.add(t14);
        return CollectionsKt.m123362v1(setU1);
    }

    @NotNull
    /* renamed from: d */
    public static final C87203r m273994d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2125603214);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2125603214, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.gtIntercept.gtProductViewModel (GTProductViewModel.kt:429)");
        }
        InterfaceC76873n interfaceC76873nMo184982c = ((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create().mo184982c();
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(-1638730866);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: zf2.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C87205t.m273995e();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        InterfaceC0087n interfaceC0087nM209701z = C66892f0.m209701z(null, false, false, (String) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6), interfaceC3048a, 0, 7);
        AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M());
        InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        String strMo123794y = Reflection.m123839c(C87203r.class).mo123794y();
        a aVar = new a(interfaceC76873nMo184982c, interfaceC0087nM209701z, abstractC74583o, tracking);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C87203r.class), interfaceC4101i1M258235a, strMo123794y, aVar, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        C87203r c87203r = (C87203r) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c87203r;
    }

    /* renamed from: e */
    public static final String m273995e() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
