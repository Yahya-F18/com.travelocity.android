package com.expedia.trips.legacy;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vz2.AbstractC78634e;

/* compiled from: TripTemplateBlockState.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\t\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/trips/legacy/TripTemplateBlockState;", "", "", "getSegments", "(Lcom/expedia/trips/legacy/TripTemplateBlockState;)Ljava/util/List;", "segments", "Lvz2/e;", "getBatching", "(Lcom/expedia/trips/legacy/TripTemplateBlockState;)Lvz2/e;", "batching", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripTemplateBlockStateKt {
    @NotNull
    public static final AbstractC78634e getBatching(@NotNull TripTemplateBlockState tripTemplateBlockState) {
        Intrinsics.checkNotNullParameter(tripTemplateBlockState, "<this>");
        String batchKey = tripTemplateBlockState.getBatchKey();
        if (batchKey != null) {
            if (StringsKt.m130339n0(batchKey)) {
                batchKey = null;
            }
            if (batchKey != null) {
                return new AbstractC78634e.Key(batchKey);
            }
        }
        return AbstractC78634e.b.f322201b;
    }

    @NotNull
    public static final List<String> getSegments(@NotNull TripTemplateBlockState tripTemplateBlockState) {
        Intrinsics.checkNotNullParameter(tripTemplateBlockState, "<this>");
        List<String> segments = tripTemplateBlockState.getTripsViewArgs() instanceof TripsViewArgs.Overview ? ((TripsViewArgs.Overview) tripTemplateBlockState.getTripsViewArgs()).getSegments() : null;
        return segments == null ? C41063f.m123527n() : segments;
    }
}
