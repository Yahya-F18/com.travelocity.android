package com.expedia.trips.template.block.catalog;

import androidx.compose.foundation.ScrollState;
import androidx.compose.material.C2735f;
import kotlin.Metadata;
import p396l2.C42759h;

/* compiled from: LegacyTripsNavBarBlock.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Landroidx/compose/foundation/ScrollState;", "Ll2/h;", "getElevation", "(Landroidx/compose/foundation/ScrollState;)F", "elevation", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LegacyTripsNavBarBlockKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final float getElevation(ScrollState scrollState) {
        return scrollState.getCanScrollBackward() ? C2735f.f14575a.m10790b() : C42759h.INSTANCE.m134770a();
    }
}
