package com.expedia.trips.template.block;

import com.expedia.bookings.data.template.TemplateComponent;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateBlockType.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"tripsTemplateBlockType", "Lcom/expedia/trips/template/block/TripsTemplateBlockType;", "Lcom/expedia/bookings/data/template/TemplateComponent;", "getTripsTemplateBlockType", "(Lcom/expedia/bookings/data/template/TemplateComponent;)Lcom/expedia/trips/template/block/TripsTemplateBlockType;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateBlockTypeKt {
    @NotNull
    public static final TripsTemplateBlockType getTripsTemplateBlockType(@NotNull TemplateComponent templateComponent) {
        TripsTemplateBlockType next;
        Intrinsics.checkNotNullParameter(templateComponent, "<this>");
        Iterator<TripsTemplateBlockType> it = TripsTemplateBlockType.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(next.getType(), templateComponent.getType())) {
                break;
            }
        }
        TripsTemplateBlockType tripsTemplateBlockType = next;
        return tripsTemplateBlockType == null ? TripsTemplateBlockType.UNKNOWN : tripsTemplateBlockType;
    }
}
