package androidx.constraintlayout.compose;

import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.constraintlayout.compose.InterfaceC3676n;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConstraintSet.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b`\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Landroidx/constraintlayout/compose/u;", "Landroidx/constraintlayout/compose/n;", "Landroidx/constraintlayout/compose/n0;", "state", "", "Landroidx/compose/ui/layout/j0;", "measurables", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/n0;Ljava/util/List;)V", "g", "(Landroidx/constraintlayout/compose/n0;)V", "d", "()Landroidx/constraintlayout/compose/n;", "extendFrom", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.u */
/* loaded from: classes.dex */
public interface InterfaceC3687u extends InterfaceC3676n {

    /* compiled from: ConstraintSet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.u$a */
    public static final class a {
        /* renamed from: a */
        public static void m15779a(@NotNull InterfaceC3687u interfaceC3687u, @NotNull C3677n0 state, @NotNull List<? extends InterfaceC3318j0> measurables) {
            Intrinsics.checkNotNullParameter(interfaceC3687u, "this");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(measurables, "measurables");
            ConstraintLayoutKt.m15571g(state, measurables);
            InterfaceC3676n extendFrom = interfaceC3687u.getExtendFrom();
            InterfaceC3687u interfaceC3687u2 = extendFrom instanceof InterfaceC3687u ? (InterfaceC3687u) extendFrom : null;
            if (interfaceC3687u2 != null) {
                interfaceC3687u2.mo15608a(state, measurables);
            }
            interfaceC3687u.mo15611g(state);
        }

        /* renamed from: b */
        public static boolean m15780b(@NotNull InterfaceC3687u interfaceC3687u, @NotNull List<? extends InterfaceC3318j0> measurables) {
            Intrinsics.checkNotNullParameter(interfaceC3687u, "this");
            Intrinsics.checkNotNullParameter(measurables, "measurables");
            return InterfaceC3676n.a.m15735a(interfaceC3687u, measurables);
        }
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3676n
    /* renamed from: a */
    void mo15608a(@NotNull C3677n0 state, @NotNull List<? extends InterfaceC3318j0> measurables);

    /* renamed from: d */
    InterfaceC3676n getExtendFrom();

    /* renamed from: g */
    void mo15611g(@NotNull C3677n0 state);
}
