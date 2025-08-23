package com.expedia.analytics.legacy.uisprime;

import com.expedia.analytics.legacy.omnitureData.OmnitureData;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.data.abacus.AbacusTest;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeAbacusDataMapperImpl.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0011\u001a\u00020\nH\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISPrimeAbacusDataMapperImpl;", "Lcom/expedia/analytics/legacy/uisprime/OmnitureToUISPrimeDataMapper;", "duaidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "<init>", "(Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;)V", "mapOmnitureDataToMicroMessages", "", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "omnitureData", "Lcom/expedia/analytics/legacy/omnitureData/OmnitureData;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "mapAbacusDataToMetrics", "Lcom/expedia/analytics/legacy/uisprime/UISPrimeAbacusMetrics;", "abacusData", "getAbacusTestFromString", "Lcom/expedia/bookings/data/abacus/AbacusTest;", "test", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UISPrimeAbacusDataMapperImpl implements OmnitureToUISPrimeDataMapper {

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    public UISPrimeAbacusDataMapperImpl(@NotNull DeviceUserAgentIdProvider duaidProvider) {
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        this.duaidProvider = duaidProvider;
    }

    private final AbacusTest getAbacusTestFromString(String test) {
        List listSplit$default = StringsKt.split$default(test, new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        if (arrayList.size() != 3) {
            return null;
        }
        AbacusTest abacusTest = new AbacusTest();
        abacusTest.f48281id = ((Number) arrayList.get(0)).intValue();
        abacusTest.instanceId = ((Number) arrayList.get(1)).intValue();
        abacusTest.value = ((Number) arrayList.get(2)).intValue();
        return abacusTest;
    }

    private final List<UISPrimeAbacusMetrics> mapAbacusDataToMetrics(String abacusData) {
        List listSplit$default = StringsKt.split$default(abacusData, new String[]{"|"}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            AbacusTest abacusTestFromString = getAbacusTestFromString((String) it.next());
            UISPrimeAbacusMetrics uISPrimeAbacusMetrics = abacusTestFromString != null ? new UISPrimeAbacusMetrics(abacusTestFromString.f48281id, abacusTestFromString.instanceId, abacusTestFromString.value, this.duaidProvider.getGuid(), 0, null, 48, null) : null;
            if (uISPrimeAbacusMetrics != null) {
                arrayList.add(uISPrimeAbacusMetrics);
            }
        }
        return arrayList;
    }

    @Override // com.expedia.analytics.legacy.uisprime.OmnitureToUISPrimeDataMapper
    @NotNull
    public List<AnalyticsMicroMessage> mapOmnitureDataToMicroMessages(String linkName, @NotNull OmnitureData omnitureData, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(omnitureData, "omnitureData");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String evar = omnitureData.getEvar(34);
        if (evar == null) {
            evar = "";
        }
        List<UISPrimeAbacusMetrics> listMapAbacusDataToMetrics = mapAbacusDataToMetrics(evar);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listMapAbacusDataToMetrics, 10));
        Iterator<T> it = listMapAbacusDataToMetrics.iterator();
        while (it.hasNext()) {
            arrayList.add(new AnalyticsMicroMessage("abacus", (UISPrimeAbacusMetrics) it.next()));
        }
        return arrayList;
    }
}
