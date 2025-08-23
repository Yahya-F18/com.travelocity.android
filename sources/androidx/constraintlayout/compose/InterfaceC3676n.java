package androidx.constraintlayout.compose;

import androidx.compose.p019ui.layout.InterfaceC3318j0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConstraintSet.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/constraintlayout/compose/n;", "", "Landroidx/constraintlayout/compose/n0;", "state", "", "Landroidx/compose/ui/layout/j0;", "measurables", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/n0;Ljava/util/List;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Z", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.n */
/* loaded from: classes.dex */
public interface InterfaceC3676n {

    /* compiled from: ConstraintSet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.n$a */
    public static final class a {
        /* renamed from: a */
        public static boolean m15735a(@NotNull InterfaceC3676n interfaceC3676n, @NotNull List<? extends InterfaceC3318j0> measurables) {
            Intrinsics.checkNotNullParameter(interfaceC3676n, "this");
            Intrinsics.checkNotNullParameter(measurables, "measurables");
            return true;
        }
    }

    /* renamed from: a */
    void mo15608a(@NotNull C3677n0 state, @NotNull List<? extends InterfaceC3318j0> measurables);

    /* renamed from: c */
    boolean mo15609c(@NotNull List<? extends InterfaceC3318j0> measurables);
}
