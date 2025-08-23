package com.expedia.productsearchresults.presentation.layoutSection;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: ColumnLayoutSection.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "enable", "showWithAnimation", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "Ll2/h;", "paddingTop", "product-search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ColumnLayoutSectionKt {
    @NotNull
    public static final Modifier showWithAnimation(@NotNull Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        interfaceC3048a.mo12271u(1750054555);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1750054555, i14, -1, "com.expedia.productsearchresults.presentation.layoutSection.showWithAnimation (ColumnLayoutSection.kt:63)");
        }
        float fM134762p = C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp);
        if (z14) {
            fM134762p = C42759h.m134762p(0);
        }
        Modifier modifierThen = modifier.then(C1998d1.m7352o(modifier, 0.0f, showWithAnimation$lambda$0(C76886c.m240889c(fM134762p, C76914j.m240974n(600, 0, null, 6, null), "LIST_ANIMATION_LABEL", null, interfaceC3048a, 432, 8)), 0.0f, 0.0f, 13, null));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierThen;
    }

    private static final float showWithAnimation$lambda$0(InterfaceC53426d3<C42759h> interfaceC53426d3) {
        return interfaceC53426d3.getValue().m134769v();
    }
}
