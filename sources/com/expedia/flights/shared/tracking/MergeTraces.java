package com.expedia.flights.shared.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MergeTraces.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00050\u00052\u0006\u0010\b\u001a\u00020\tH&JZ\u0010\n\u001a\u00020\u00032\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00050\u00052\u0006\u0010\u000b\u001a\u00020\f2\u001c\u0010\r\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\u000f\u001a\u00020\u0003H&¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/flights/shared/tracking/MergeTraces;", "", "trackMergeTraces", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "recordAndPublishTraces", "shouldPublish", "", "extensionList", "", "clearRecordedTraces", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface MergeTraces {
    void clearRecordedTraces();

    void recordAndPublishTraces(@NotNull Map<Component, ? extends Map<String, ? extends Object>> extensions, boolean shouldPublish, List<? extends Map<String, ? extends Object>> extensionList, @NotNull UISPrimeData.PageIdentity pageIdentity);

    void trackMergeTraces(@NotNull Map<Component, ? extends Map<String, ? extends Object>> extensions, @NotNull UISPrimeData.PageIdentity pageIdentity);
}
