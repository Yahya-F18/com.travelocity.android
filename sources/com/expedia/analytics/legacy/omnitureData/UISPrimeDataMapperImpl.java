package com.expedia.analytics.legacy.omnitureData;

import com.expedia.analytics.legacy.uisprime.OmnitureToUISPrimeDataMapper;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeDataMapperImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001c\b\u0007\u0012\u0011\u0010\u0002\u001a\r\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0019\u0010\u0002\u001a\r\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/analytics/legacy/omnitureData/UISPrimeDataMapperImpl;", "Lcom/expedia/analytics/legacy/omnitureData/UISPrimeDataMapper;", "dataMappers", "", "Lcom/expedia/analytics/legacy/uisprime/OmnitureToUISPrimeDataMapper;", "Lkotlin/jvm/JvmSuppressWildcards;", "<init>", "(Ljava/util/List;)V", "getMicroMessages", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "omnitureData", "Lcom/expedia/analytics/legacy/omnitureData/OmnitureData;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UISPrimeDataMapperImpl implements UISPrimeDataMapper {

    @NotNull
    private final List<OmnitureToUISPrimeDataMapper> dataMappers;

    public UISPrimeDataMapperImpl(@NotNull List<OmnitureToUISPrimeDataMapper> dataMappers) {
        Intrinsics.checkNotNullParameter(dataMappers, "dataMappers");
        this.dataMappers = dataMappers;
    }

    @Override // com.expedia.analytics.legacy.omnitureData.UISPrimeDataMapper
    @NotNull
    public List<AnalyticsMicroMessage> getMicroMessages(String linkName, @NotNull OmnitureData omnitureData, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(omnitureData, "omnitureData");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        List<OmnitureToUISPrimeDataMapper> list = this.dataMappers;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((OmnitureToUISPrimeDataMapper) it.next()).mapOmnitureDataToMicroMessages(linkName, omnitureData, eventType));
        }
        return C41064g.m123538A(arrayList);
    }
}
