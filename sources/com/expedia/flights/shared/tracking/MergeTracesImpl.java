package com.expedia.flights.shared.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MergeTracesImpl.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ4\u0010\u000e\u001a\u00020\u000f2\"\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00110\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016JZ\u0010\u0016\u001a\u00020\u000f2\"\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00110\u00112\u0006\u0010\u0017\u001a\u00020\u00182\u001c\u0010\u0019\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011\u0018\u00010\u001a2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u001b\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/flights/shared/tracking/MergeTracesImpl;", "Lcom/expedia/flights/shared/tracking/MergeTraces;", "extensionUtil", "Lcom/expedia/flights/shared/tracking/ExtensionUtil;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "parentViewProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "<init>", "(Lcom/expedia/flights/shared/tracking/ExtensionUtil;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;)V", "traceIdList", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "trackMergeTraces", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "recordAndPublishTraces", "shouldPublish", "", "extensionList", "", "clearRecordedTraces", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MergeTracesImpl implements MergeTraces {
    public static final int $stable = 8;

    @NotNull
    private final ExtensionUtil extensionUtil;

    @NotNull
    private final ParentViewProvider parentViewProvider;

    @NotNull
    private final HashSet<String> traceIdList;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    public MergeTracesImpl(@NotNull ExtensionUtil extensionUtil, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull ParentViewProvider parentViewProvider) {
        Intrinsics.checkNotNullParameter(extensionUtil, "extensionUtil");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        this.extensionUtil = extensionUtil;
        this.uisPrimeTracking = uisPrimeTracking;
        this.parentViewProvider = parentViewProvider;
        this.traceIdList = new HashSet<>();
    }

    @Override // com.expedia.flights.shared.tracking.MergeTraces
    public void clearRecordedTraces() {
        this.traceIdList.clear();
    }

    @Override // com.expedia.flights.shared.tracking.MergeTraces
    public void recordAndPublishTraces(@NotNull Map<Component, ? extends Map<String, ? extends Object>> extensions, boolean shouldPublish, List<? extends Map<String, ? extends Object>> extensionList, @NotNull UISPrimeData.PageIdentity pageIdentity) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Component, ? extends Map<String, ? extends Object>> entry : extensions.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41076s.m123583e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), this.extensionUtil.extractExtension((Map) entry2.getValue()));
        }
        ArrayList arrayList = new ArrayList(linkedHashMap2.size());
        Iterator it = linkedHashMap2.entrySet().iterator();
        while (true) {
            Object orDefault = null;
            if (!it.hasNext()) {
                break;
            }
            Map map = (Map) ((Map.Entry) it.next()).getValue();
            if (map != null) {
                orDefault = map.getOrDefault(ReqResponseLog.KEY_TRACE_ID, "");
            }
            arrayList.add(orDefault);
        }
        List listS0 = CollectionsKt.m123355s0(arrayList);
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listS0, 10));
        Iterator it4 = listS0.iterator();
        while (it4.hasNext()) {
            arrayList2.add(it4.next().toString());
        }
        List listT1 = CollectionsKt.m123358t1(arrayList2);
        if (extensionList != null) {
            List<? extends Map<String, ? extends Object>> list = extensionList;
            ArrayList<Map> arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it5 = list.iterator();
            while (it5.hasNext()) {
                arrayList3.add(this.extensionUtil.extractExtension((Map) it5.next()));
            }
            ArrayList arrayList4 = new ArrayList();
            for (Map map2 : arrayList3) {
                Object orDefault2 = map2 != null ? map2.getOrDefault(ReqResponseLog.KEY_TRACE_ID, null) : null;
                if (orDefault2 != null) {
                    arrayList4.add(orDefault2);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : arrayList4) {
                if (obj instanceof String) {
                    arrayList5.add(obj);
                }
            }
            listT1.addAll(arrayList5);
        }
        if (linkedHashMap2.keySet().contains(Component.Results.INSTANCE) || linkedHashMap2.keySet().contains(Component.FlightResults.INSTANCE)) {
            this.traceIdList.addAll(listT1);
            if (shouldPublish) {
                UISPrimeData.ParentView parentView = this.parentViewProvider.getParentView((Map<String, ? extends Object>) linkedHashMap2.get(Component.FlightResults.INSTANCE));
                UISPrimeTracking uISPrimeTracking = this.uisPrimeTracking;
                List<String> listT12 = CollectionsKt.m123358t1(this.traceIdList);
                if (listT12.contains(parentView.getTraceIdOfTheView())) {
                    Collections.swap(listT12, listT12.indexOf(parentView.getTraceIdOfTheView()), 0);
                } else {
                    listT12.add(0, parentView.getTraceIdOfTheView());
                }
                uISPrimeTracking.mergeTraces(listT12, pageIdentity, parentView);
                this.traceIdList.clear();
            }
        }
    }

    @Override // com.expedia.flights.shared.tracking.MergeTraces
    public void trackMergeTraces(@NotNull Map<Component, ? extends Map<String, ? extends Object>> extensions, @NotNull UISPrimeData.PageIdentity pageIdentity) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Component, ? extends Map<String, ? extends Object>> entry : extensions.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41076s.m123583e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), this.extensionUtil.extractExtension((Map) entry2.getValue()));
        }
        ArrayList arrayList = new ArrayList(linkedHashMap2.size());
        Iterator it = linkedHashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) ((Map.Entry) it.next()).getValue();
            arrayList.add(map != null ? map.getOrDefault(ReqResponseLog.KEY_TRACE_ID, "") : null);
        }
        List listS0 = CollectionsKt.m123355s0(arrayList);
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listS0, 10));
        Iterator it4 = listS0.iterator();
        while (it4.hasNext()) {
            arrayList2.add(it4.next().toString());
        }
        if (arrayList2.size() > 1) {
            UISPrimeData.ParentView parentView = this.parentViewProvider.getParentView((Map<String, ? extends Object>) linkedHashMap2.get(Component.DeeplinkTraceID.INSTANCE));
            UISPrimeTracking uISPrimeTracking = this.uisPrimeTracking;
            List<String> listT1 = CollectionsKt.m123358t1(arrayList2);
            if (listT1.contains(parentView.getTraceIdOfTheView())) {
                Collections.swap(listT1, listT1.indexOf(parentView.getTraceIdOfTheView()), 0);
            }
            uISPrimeTracking.mergeTraces(listT1, pageIdentity, parentView);
        }
    }
}
