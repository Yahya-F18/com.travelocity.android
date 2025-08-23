package qn2;

import a03.C0083j;
import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import j30.AnsweringTravellerQuestionsQuery;
import j30.TravellerSearchQuery;
import java.util.UUID;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import r72.C63812a;
import rz2.C66892f0;
import rz2.C66903q;
import sn2.AbstractC69419a;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import wn2.C80092c;
import wn2.InterfaceC80090a;
import xn2.C83526t1;

/* compiled from: TravelerQAComponent.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "propertyId", "Luz2/d;", "Lj30/a$c;", "result", "", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Luz2/d;Landroidx/compose/runtime/a;I)V", "La03/n;", "Lj30/b$d;", "searchSViewModel", "La03/j;", "feedbackSViewModel", "Lwn2/a;", "h", "(Ljava/lang/String;La03/n;La03/j;Landroidx/compose/runtime/a;I)Lwn2/a;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qn2.h */
/* loaded from: classes2.dex */
public final class C62683h {
    /* renamed from: e */
    public static final void m195048e(@NotNull final Modifier modifier, @NotNull final String propertyId, @NotNull final AbstractC76863d<AnsweringTravellerQuestionsQuery.Data> result, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(result, "result");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-800424255);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(propertyId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-800424255, i16, -1, "com.eg.shareduicomponents.product.travelerQA.TravelerQAComponent (TravelerQAComponent.kt:40)");
            }
            final InterfaceC80090a interfaceC80090aM195051h = m195051h(propertyId, C66892f0.m209699x(new TravellerSearchQuery(C66892f0.m209675E(interfaceC3048aMo12172C, 0), C62684i.f249629a.m195054a(propertyId), null, 4, null), null, false, false, interfaceC3048aMo12172C, 0, 14), C66892f0.m209696u(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (C0083j.f360e << 6));
            if (result instanceof AbstractC76863d.Success) {
                AnsweringTravellerQuestionsQuery.Data dataMo240752a = result.mo240752a();
                if (dataMo240752a != null) {
                    interfaceC80090aM195051h.mo252954t2(dataMo240752a);
                }
                interfaceC3048aMo12172C.mo12271u(682249543);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC80090aM195051h);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: qn2.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C62683h.m195049f(interfaceC80090aM195051h, (AbstractC69419a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C83526t1.m263233b(modifier, interfaceC80090aM195051h, (Function1) objMo12199O, interfaceC3048aMo12172C, i16 & 14);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qn2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62683h.m195050g(modifier, propertyId, result, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m195049f(InterfaceC80090a interfaceC80090a, AbstractC69419a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC80090a.mo252951V2(it);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m195050g(Modifier modifier, String str, AbstractC76863d abstractC76863d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m195048e(modifier, str, abstractC76863d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final InterfaceC80090a m195051h(final String str, final InterfaceC0087n<TravellerSearchQuery.Data> interfaceC0087n, final C0083j c0083j, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1848451148);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1848451148, i14, -1, "com.eg.shareduicomponents.product.travelerQA.createViewModel (TravelerQAComponent.kt:70)");
        }
        final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
        final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(1960763024);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new Function0() { // from class: qn2.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C62683h.m195052i();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Object objM256795d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6);
        Intrinsics.checkNotNullExpressionValue(objM256795d, "rememberSaveable(...)");
        String str2 = (String) objM256795d;
        interfaceC3048a.mo12271u(1960765931);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590vM234673a) | ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(str)) || (i14 & 6) == 4) | interfaceC3048a.mo12203Q(contextInputM209675E) | interfaceC3048a.mo12203Q(interfaceC0087n) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12203Q(c0083j)) || (i14 & 384) == 256);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            Object obj = new Function0() { // from class: qn2.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C62683h.m195053j(interfaceC74590vM234673a, str, contextInputM209675E, interfaceC0087n, c0083j);
                }
            };
            interfaceC3048a.mo12187I(obj);
            objMo12199O2 = obj;
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1820531104);
        C63812a c63812a = new C63812a((Function0) objMo12199O2);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        Object objM258242e = C81552c.m258242e(Reflection.m123839c(Object.class), interfaceC4101i1M258235a, str2, c63812a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return (InterfaceC80090a) objM258242e;
    }

    /* renamed from: i */
    public static final String m195052i() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: j */
    public static final AbstractC4086d1 m195053j(InterfaceC74590v interfaceC74590v, String str, ContextInput contextInput, InterfaceC0087n interfaceC0087n, C0083j c0083j) {
        return new C80092c(interfaceC74590v, str, contextInput, interfaceC0087n, c0083j);
    }
}
