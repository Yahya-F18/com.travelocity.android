package com.expedia.analytics.legacy.uisprime;

import com.expedia.analytics.legacy.omnitureData.OmnitureData;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: OmnitureToUISPrimeDataMapper.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/OmnitureToUISPrimeDataMapper;", "", "mapOmnitureDataToMicroMessages", "", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "omnitureData", "Lcom/expedia/analytics/legacy/omnitureData/OmnitureData;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface OmnitureToUISPrimeDataMapper {

    /* compiled from: OmnitureToUISPrimeDataMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ List mapOmnitureDataToMicroMessages$default(OmnitureToUISPrimeDataMapper omnitureToUISPrimeDataMapper, String str, OmnitureData omnitureData, EventType eventType, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mapOmnitureDataToMicroMessages");
            }
            if ((i14 & 4) != 0) {
                eventType = EventType.Click.INSTANCE;
            }
            return omnitureToUISPrimeDataMapper.mapOmnitureDataToMicroMessages(str, omnitureData, eventType);
        }
    }

    @NotNull
    List<AnalyticsMicroMessage> mapOmnitureDataToMicroMessages(String linkName, @NotNull OmnitureData omnitureData, @NotNull EventType eventType);
}
