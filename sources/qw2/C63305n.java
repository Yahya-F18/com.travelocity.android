package qw2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import da0.TripsUINoteSheet;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tv2.C74257p0;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: NoteSheetListener.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\t²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\b\u001a\u0004\u0018\u00010\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lxv3/o0;", "scope", "", "d", "(Lxv3/o0;Landroidx/compose/runtime/a;I)V", "", "showNotesSheet", "Lda0/m;", "sheet", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qw2.n */
/* loaded from: classes2.dex */
public final class C63305n {
    /* renamed from: d */
    public static final void m196855d(@NotNull InterfaceC84103o0 scope, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC84103o0 interfaceC84103o0;
        TripsUINoteSheet tripsUINoteSheetM196860i;
        Intrinsics.checkNotNullParameter(scope, "scope");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1963489059);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(scope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC84103o0 = scope;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1963489059, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.NoteSheetListener (NoteSheetListener.kt:15)");
            }
            interfaceC3048aMo12172C.mo12271u(-19666770);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-19665088);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            KClass kClassM123839c = Reflection.m123839c(C74257p0.class);
            interfaceC3048aMo12172C.mo12271u(-19656945);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: qw2.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63305n.m196862k(interfaceC53449i1, interfaceC53449i12, (C74257p0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC84103o0 = scope;
            InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, (Function1) objMo12199O3, 12, null);
            if (m196856e(interfaceC53449i1) && (tripsUINoteSheetM196860i = m196860i(interfaceC53449i12)) != null) {
                interfaceC3048aMo12172C.mo12271u(30276385);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: qw2.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C63305n.m196857f(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C63324w0.m196882j(tripsUINoteSheetM196860i, (Function0) objMo12199O4, interfaceC3048aMo12172C, 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63305n.m196858g(interfaceC84103o0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final boolean m196856e(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: f */
    public static final Unit m196857f(InterfaceC53449i1 interfaceC53449i1) {
        m196859h(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m196858g(InterfaceC84103o0 interfaceC84103o0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196855d(interfaceC84103o0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m196859h(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: i */
    public static final TripsUINoteSheet m196860i(InterfaceC53449i1<TripsUINoteSheet> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: j */
    public static final void m196861j(InterfaceC53449i1<TripsUINoteSheet> interfaceC53449i1, TripsUINoteSheet tripsUINoteSheet) {
        interfaceC53449i1.setValue(tripsUINoteSheet);
    }

    /* renamed from: k */
    public static final Unit m196862k(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C74257p0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m196859h(interfaceC53449i1, it.getPayload().getIsOpen());
        m196861j(interfaceC53449i12, it.getPayload().getNoteSheet());
        return Unit.f159932a;
    }
}
