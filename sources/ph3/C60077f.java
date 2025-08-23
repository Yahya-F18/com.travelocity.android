package ph3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import iq2.C35367n1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import oh3.C57505c;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingSearchFormScreen.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Loh3/c;", "stateRepository", "", "b", "(Loh3/c;Landroidx/compose/runtime/a;I)V", "search-entry_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ph3.f */
/* loaded from: classes7.dex */
public final class C60077f {
    /* renamed from: b */
    public static final void m187613b(@NotNull final C57505c stateRepository, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(stateRepository, "stateRepository");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(192678030);
        if ((i14 & 1) == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(192678030, i14, -1, "com.experiences.searchentry.containers.searchform.ui.LodgingSearchFormScreen (LodgingSearchFormScreen.kt:9)");
            }
            C35367n1.m105659t(null, null, null, null, false, false, null, false, false, null, false, null, null, false, false, false, null, null, 0, null, null, interfaceC3048aMo12172C, 0, 0, 0, 2097151);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ph3.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60077f.m187614c(stateRepository, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m187614c(C57505c c57505c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187613b(c57505c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
