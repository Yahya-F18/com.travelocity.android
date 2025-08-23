package com.expedia.analytics.legacy;

import com.expedia.analytics.legacy.omnitureData.OmnitureData;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegacyUISPrimeProvider.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH&J\u001a\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0016\u0010\r\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J0\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\u0010\u001a\u00020\u0003H&J\u001e\u0010\u0011\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0013\u001a\u00020\u0005H&J\u001e\u0010\u0014\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0013\u001a\u00020\u0005H&J\u001a\u0010\u0015\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;", "", "trackAction", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "omnitureData", "Lcom/expedia/analytics/legacy/omnitureData/OmnitureData;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "customMessages", "", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", "trackState", "appState", C20312i.f69494e, "getUserTraceId", "mergeTraceId", "traceIds", "traceIdOfTheView", "mergeLodgingTraceId", "trackStateAndMerge", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface LegacyUISPrimeProvider {

    /* compiled from: LegacyUISPrimeProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void trackAction$default(LegacyUISPrimeProvider legacyUISPrimeProvider, String str, OmnitureData omnitureData, EventType eventType, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackAction");
            }
            if ((i14 & 4) != 0) {
                eventType = EventType.Click.INSTANCE;
            }
            if ((i14 & 8) != 0) {
                list = null;
            }
            legacyUISPrimeProvider.trackAction(str, omnitureData, eventType, list);
        }
    }

    void getUserTraceId();

    void mergeLodgingTraceId(@NotNull List<String> traceIds, @NotNull String traceIdOfTheView);

    void mergeTraceId(@NotNull List<String> traceIds, @NotNull String traceIdOfTheView);

    void trackAction(String linkName, @NotNull OmnitureData omnitureData, @NotNull EventType eventType, List<AnalyticsMicroMessage> customMessages);

    void trackState(String appState, @NotNull OmnitureData omnitureData);

    void trackState(String appState, @NotNull OmnitureData omnitureData, @NotNull List<AnalyticsMicroMessage> messages, @NotNull EventType eventType);

    void trackState(@NotNull List<AnalyticsMicroMessage> messages);

    void trackStateAndMerge(String appState, @NotNull OmnitureData omnitureData);
}
