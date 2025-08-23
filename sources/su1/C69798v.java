package su1;

import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;
import xv3.InterfaceC84103o0;

/* compiled from: BottomSheetState.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lxv3/o0;", "scope", "Lsu1/t;", "b", "(Lxv3/o0;Landroidx/compose/runtime/a;I)Lsu1/t;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: su1.v */
/* loaded from: classes18.dex */
public final class C69798v {
    @NotNull
    /* renamed from: b */
    public static final BottomSheetState m217887b(@NotNull final InterfaceC84103o0 scope, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(671378112);
        if (C3049b.m12463J()) {
            C3049b.m12472S(671378112, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.rememberBottomSheetState (BottomSheetState.kt:73)");
        }
        final C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Hidden, null, null, true, interfaceC3048a, 3078, 6);
        Object[] objArr = new Object[0];
        InterfaceC81233k<BottomSheetState, ?> interfaceC81233kM217885c = BottomSheetState.INSTANCE.m217885c(scope, c2738f2M10779j);
        interfaceC3048a.mo12271u(-1130664554);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(scope) | interfaceC3048a.mo12203Q(c2738f2M10779j);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: su1.u
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C69798v.m217888c(scope, c2738f2M10779j);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        BottomSheetState bottomSheetState = (BottomSheetState) C81225c.m256795d(objArr, interfaceC81233kM217885c, null, (Function0) objMo12199O, interfaceC3048a, 0, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return bottomSheetState;
    }

    /* renamed from: c */
    public static final BottomSheetState m217888c(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        return new BottomSheetState(interfaceC84103o0, c2738f2, null, 4, null);
    }
}
