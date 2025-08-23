package com.expedia.analytics.legacy.uisprime;

import com.expedia.analytics.legacy.omnitureData.OmnitureData;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41404j;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimePageUsableMetricsDataMapperImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISPrimePageUsableMetricsDataMapperImpl;", "Lcom/expedia/analytics/legacy/uisprime/OmnitureToUISPrimeDataMapper;", "<init>", "()V", "mapOmnitureDataToMicroMessages", "", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "omnitureData", "Lcom/expedia/analytics/legacy/omnitureData/OmnitureData;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UISPrimePageUsableMetricsDataMapperImpl implements OmnitureToUISPrimeDataMapper {
    @Override // com.expedia.analytics.legacy.uisprime.OmnitureToUISPrimeDataMapper
    @NotNull
    public List<AnalyticsMicroMessage> mapOmnitureDataToMicroMessages(String linkName, @NotNull OmnitureData omnitureData, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(omnitureData, "omnitureData");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String eventNumberValue = omnitureData.getEventNumberValue(221);
        Double dM130396m = eventNumberValue != null ? C41404j.m130396m(eventNumberValue) : null;
        return dM130396m != null ? C41062e.m123518e(new AnalyticsMicroMessage("performanceMetrics", new UISPrimePageUsableMetrics(null, dM130396m.doubleValue(), 1, null))) : C41063f.m123527n();
    }
}
