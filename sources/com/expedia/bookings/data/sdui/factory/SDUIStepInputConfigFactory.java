package com.expedia.bookings.data.sdui.factory;

import com.expedia.bookings.data.sdui.element.SDUIStepInputConfig;
import com.google.android.libraries.places.api.model.PlaceTypes;
import ie.EgdsTravelerSelectorRoom;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIStepInputConfigFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/factory/SDUIStepInputConfigFactory;", "", "Lie/l0;", PlaceTypes.ROOM, "", "Lcom/expedia/bookings/data/sdui/element/SDUIStepInputConfig;", "createSDUIStepInputConfig", "(Lie/l0;)Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SDUIStepInputConfigFactory {
    @NotNull
    List<SDUIStepInputConfig> createSDUIStepInputConfig(@NotNull EgdsTravelerSelectorRoom room);
}
