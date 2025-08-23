package qe2;

import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: QuickPreviewBottomSheetUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/material/f2;", "", "b", "(Landroidx/compose/material/f2;)F", "state", "", "sheetHeight", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/f2;I)I", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qe2.a */
/* loaded from: classes19.dex */
public final class C62284a {
    /* renamed from: a */
    public static final int m194032a(@NotNull C2738f2 state, int i14) {
        Intrinsics.checkNotNullParameter(state, "state");
        Pair pairM122991a = TuplesKt.m122991a(state.m10805e(), state.m10808h());
        EnumC2743g2 enumC2743g2 = EnumC2743g2.HalfExpanded;
        EnumC2743g2 enumC2743g22 = EnumC2743g2.Hidden;
        int iM114355d = Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(enumC2743g2, enumC2743g22)) ? C38171b.m114355d(m194033b(state) * (1 - state.m10807g())) : Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(EnumC2743g2.Expanded, enumC2743g22)) ? C38171b.m114355d(m194033b(state) * C41123b.m123978p((1 - state.m10807g()) * 2, 0.0f, 1.0f)) : (!Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(enumC2743g2, enumC2743g2)) || state.m10807g() == 1.0f || m194033b(state) <= ((float) i14) / 2.0f) ? C38171b.m114355d(m194033b(state)) : C38171b.m114355d(m194033b(state) * (1 - state.m10807g()));
        return -iM114355d;
    }

    /* renamed from: b */
    public static final float m194033b(@NotNull C2738f2 c2738f2) {
        Intrinsics.checkNotNullParameter(c2738f2, "<this>");
        return c2738f2.m10813m();
    }
}
