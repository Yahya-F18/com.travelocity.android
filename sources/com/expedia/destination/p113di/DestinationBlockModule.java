package com.expedia.destination.p113di;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.template.block.BlockViewTypeKey;
import com.expedia.bookings.androidcommon.template.block.composer.BlockComposer;
import com.expedia.destination.travelguide.DestinationTravelGuideBlockComposer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationBlockModule.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/destination/di/DestinationBlockModule;", "", "bindsDestinationTravelGuideBlockComposer", "Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;", "impl", "Lcom/expedia/destination/travelguide/DestinationTravelGuideBlockComposer;", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface DestinationBlockModule {
    @BlockViewTypeKey(BlockViewType.TRAVEL_GUIDE)
    @NotNull
    BlockComposer bindsDestinationTravelGuideBlockComposer(@NotNull DestinationTravelGuideBlockComposer impl);
}
