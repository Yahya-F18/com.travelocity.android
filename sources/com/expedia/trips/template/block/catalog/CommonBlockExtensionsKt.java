package com.expedia.trips.template.block.catalog;

import androidx.compose.foundation.ScrollState;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42769r;

/* compiled from: CommonBlockExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "Landroidx/compose/foundation/ScrollState;", "scrollState", "", "isVisible", "(Landroidx/compose/ui/layout/w;Landroidx/compose/foundation/ScrollState;)Z", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class CommonBlockExtensionsKt {
    public static final boolean isVisible(@NotNull InterfaceC3348w interfaceC3348w, @NotNull ScrollState scrollState) {
        Intrinsics.checkNotNullParameter(interfaceC3348w, "<this>");
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        return !scrollState.getCanScrollBackward() || (C21061g.m61897n(C3350x.m14160e(interfaceC3348w)) + ((float) (C42769r.m134845f(interfaceC3348w.mo14052b()) / 2))) - ((float) scrollState.m6678j()) >= 0.0f;
    }
}
