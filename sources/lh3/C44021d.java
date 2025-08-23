package lh3;

import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kh3.C40491b;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSelectorApp.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m122960d2 = {"Lkh3/b;", "stateRepository", "", "b", "(Lkh3/b;Landroidx/compose/runtime/a;I)V", "Lkh3/a;", "productSelectorState", "search-entry_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lh3.d */
/* loaded from: classes7.dex */
public final class C44021d {
    /* renamed from: b */
    public static final void m138418b(@NotNull final C40491b stateRepository, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(stateRepository, "stateRepository");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-672627713);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(stateRepository) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-672627713, i15, -1, "com.experiences.searchentry.containers.productselector.ui.ProductSelectorApp (ProductSelectorApp.kt:16)");
            }
            C53493s2.m167615b(stateRepository.m121554a(), null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(C1995c2.m7304b(Modifier.INSTANCE), null, null, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C44018a.f176588a.m138415a(), interfaceC3048a2, 0, 12582912, 131070);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lh3.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44021d.m138419c(stateRepository, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m138419c(C40491b c40491b, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138418b(c40491b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
