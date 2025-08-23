package com.expedia.analytics.legacy.uisprime;

import com.expedia.analytics.legacy.omnitureData.OmnitureData;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.analytics.PageData;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimePageDataDataMapperImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISPrimePageDataDataMapperImpl;", "Lcom/expedia/analytics/legacy/uisprime/OmnitureToUISPrimeDataMapper;", "parentViewProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "<init>", "(Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;)V", "mapOmnitureDataToMicroMessages", "", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "omnitureData", "Lcom/expedia/analytics/legacy/omnitureData/OmnitureData;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UISPrimePageDataDataMapperImpl implements OmnitureToUISPrimeDataMapper {

    @NotNull
    private final ParentViewProvider parentViewProvider;

    public UISPrimePageDataDataMapperImpl(@NotNull ParentViewProvider parentViewProvider) {
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        this.parentViewProvider = parentViewProvider;
    }

    @Override // com.expedia.analytics.legacy.uisprime.OmnitureToUISPrimeDataMapper
    @NotNull
    public List<AnalyticsMicroMessage> mapOmnitureDataToMicroMessages(String linkName, @NotNull OmnitureData omnitureData, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(omnitureData, "omnitureData");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        PageData pageData = omnitureData.getPageData();
        if (pageData == null) {
            return C41063f.m123527n();
        }
        UISPrimeData.PageIdentity pageIdentity = new UISPrimeData.PageIdentity(pageData.getFunnelLocation(), pageData.getLineOfBusiness(), pageData.getPageIdentifier());
        UISPrimeData.ParentView parentView = this.parentViewProvider.getParentView(pageData.getTraceIdOfTheView());
        return C41063f.m123530q(new AnalyticsMicroMessage(pageIdentity.getSchemaName(), pageIdentity), new AnalyticsMicroMessage(parentView.getSchemaName(), parentView));
    }
}
