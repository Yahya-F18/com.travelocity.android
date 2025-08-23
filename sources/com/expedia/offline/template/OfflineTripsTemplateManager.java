package com.expedia.offline.template;

import com.expedia.bookings.data.template.Template;
import com.expedia.trips.legacy.TripTemplateBlockState;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfflineTripsTemplateManager.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH¦@¢\u0006\u0002\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/offline/template/OfflineTripsTemplateManager;", "", "handleTemplate", "", "template", "Lcom/expedia/bookings/data/template/Template;", "state", "Lcom/expedia/trips/legacy/TripTemplateBlockState;", "blockMap", "", "Lcom/expedia/trips/template/block/TripsTemplateBlockType;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "(Lcom/expedia/bookings/data/template/Template;Lcom/expedia/trips/legacy/TripTemplateBlockState;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface OfflineTripsTemplateManager {
    Object handleTemplate(@NotNull Template template, @NotNull TripTemplateBlockState tripTemplateBlockState, @NotNull Map<TripsTemplateBlockType, ? extends TripsTemplateBlock> map, @NotNull Continuation<? super Unit> continuation);
}
