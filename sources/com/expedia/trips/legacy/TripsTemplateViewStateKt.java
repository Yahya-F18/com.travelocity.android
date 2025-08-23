package com.expedia.trips.legacy;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateViewState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\u001a.\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¨\u0006\t"}, m122960d2 = {"toBlockState", "Lcom/expedia/trips/legacy/TripTemplateBlockState;", "Lcom/expedia/trips/legacy/TripsTemplateViewState;", "required", "", "batchKey", "", "segments", "", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsTemplateViewStateKt {
    @NotNull
    public static final TripTemplateBlockState toBlockState(@NotNull TripsTemplateViewState tripsTemplateViewState, boolean z14, String str, @NotNull List<String> segments) {
        Intrinsics.checkNotNullParameter(tripsTemplateViewState, "<this>");
        Intrinsics.checkNotNullParameter(segments, "segments");
        return new TripTemplateBlockState(TripsViewArgsKt.copyWithSegments(tripsTemplateViewState.getTripsViewArgs(), segments), tripsTemplateViewState.getDeeplinkStack(), z14, tripsTemplateViewState.getRefreshing(), tripsTemplateViewState.getLoading(), tripsTemplateViewState.isInModalActivity(), str);
    }

    public static /* synthetic */ TripTemplateBlockState toBlockState$default(TripsTemplateViewState tripsTemplateViewState, boolean z14, String str, List list, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        if ((i14 & 4) != 0) {
            list = C41063f.m123527n();
        }
        return toBlockState(tripsTemplateViewState, z14, str, list);
    }
}
