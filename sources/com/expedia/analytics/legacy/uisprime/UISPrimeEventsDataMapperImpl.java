package com.expedia.analytics.legacy.uisprime;

import com.expedia.analytics.legacy.omnitureData.OmnitureData;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.clickstream.serde.Key;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41404j;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeEventsDataMapperImpl.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISPrimeEventsDataMapperImpl;", "Lcom/expedia/analytics/legacy/uisprime/OmnitureToUISPrimeDataMapper;", "<init>", "()V", "mapOmnitureDataToMicroMessages", "", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "omnitureData", "Lcom/expedia/analytics/legacy/omnitureData/OmnitureData;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "mapEventsToUISPrimeEvents", "Lcom/expedia/analytics/legacy/uisprime/UISPrimeEvent;", "eventsString", "mapEventStringToUISPrimeEvent", "event", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UISPrimeEventsDataMapperImpl implements OmnitureToUISPrimeDataMapper {
    private final UISPrimeEvent mapEventStringToUISPrimeEvent(String event, OmnitureData omnitureData) {
        List listSplit$default = StringsKt.split$default(event, new String[]{"="}, false, 0, 6, null);
        String eventName = omnitureData.getEventName((String) CollectionsKt.m123361v0(listSplit$default));
        if (eventName != null) {
            return new UISPrimeEvent(eventName, C41404j.m130396m((String) CollectionsKt.m123304G0(listSplit$default)));
        }
        return null;
    }

    private final List<UISPrimeEvent> mapEventsToUISPrimeEvents(String eventsString, OmnitureData omnitureData) {
        List listSplit$default = StringsKt.split$default(eventsString, new String[]{","}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            UISPrimeEvent uISPrimeEventMapEventStringToUISPrimeEvent = mapEventStringToUISPrimeEvent((String) it.next(), omnitureData);
            if (uISPrimeEventMapEventStringToUISPrimeEvent != null) {
                arrayList.add(uISPrimeEventMapEventStringToUISPrimeEvent);
            }
        }
        return arrayList;
    }

    @Override // com.expedia.analytics.legacy.uisprime.OmnitureToUISPrimeDataMapper
    @NotNull
    public List<AnalyticsMicroMessage> mapOmnitureDataToMicroMessages(String linkName, @NotNull OmnitureData omnitureData, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(omnitureData, "omnitureData");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String events = omnitureData.getEvents();
        if (events == null) {
            events = "";
        }
        List<UISPrimeEvent> listMapEventsToUISPrimeEvents = mapEventsToUISPrimeEvents(events, omnitureData);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listMapEventsToUISPrimeEvents, 10));
        Iterator<T> it = listMapEventsToUISPrimeEvents.iterator();
        while (it.hasNext()) {
            arrayList.add(new AnalyticsMicroMessage(Key.EVENTS, (UISPrimeEvent) it.next()));
        }
        return arrayList;
    }
}
