package com.expedia.performance;

import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.bookings.data.template.TemplateComponentMetadata;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.performance.rum.utils.EvaluationDataExtensionsKt;
import com.expedia.performance.rum.utils.RumPerformanceTrackerConstants;
import com.expedia.trips.provider.TripsTemplateProviderViewModel;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tj0.ComponentReadyForInteraction;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import tj0.ViewInit;

/* compiled from: TripsTemplatePerformanceTracker.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0010*\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\r*\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\r*\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00102\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u0014J%\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0!2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\fH\u0000¢\u0006\u0004\b\"\u0010#J%\u0010(\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,¨\u0006-"}, m122960d2 = {"Lcom/expedia/performance/TripsTemplatePerformanceTracker;", "", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;", "networkUtil", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Ltj0/c0;Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/data/template/Template;", "template", "", "", "getKeyComponentIdsFrom", "(Lcom/expedia/bookings/data/template/Template;)Ljava/util/List;", "", "getAttributeMap", "(Lcom/expedia/bookings/data/template/Template;)Ljava/util/Map;", "getExposureAttributesString", "(Lcom/expedia/bookings/data/template/Template;)Ljava/lang/String;", "getTemplateIdAttributesString", "Lcom/expedia/performance/TripsPerformanceScreenId;", "tripsPerformanceScreenId", "", "trackScreenStart", "(Lcom/expedia/bookings/data/template/Template;Lcom/expedia/performance/TripsPerformanceScreenId;)V", "attributeMap", "getAttributeMapWithOfflineDetails", "(Ljava/util/Map;Lcom/expedia/performance/TripsPerformanceScreenId;)Ljava/util/Map;", "screenIdFrom", "Lcom/expedia/bookings/data/template/TemplateComponent;", "roots", "", "collectComponents$trips_release", "(Ljava/util/List;)Ljava/util/Set;", "collectComponents", "componentId", "", "performanceTracked", "trackComponentReadyForInteraction", "(Ljava/lang/String;ZLcom/expedia/performance/TripsPerformanceScreenId;)V", "Ltj0/c0;", "Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplatePerformanceTracker {
    public static final int $stable = 8;

    @NotNull
    private final NetworkUtil networkUtil;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public TripsTemplatePerformanceTracker(@NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull NetworkUtil networkUtil, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(networkUtil, "networkUtil");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.rumTrackerProvider = rumTrackerProvider;
        this.networkUtil = networkUtil;
        this.tnLEvaluator = tnLEvaluator;
    }

    private final Map<String, String> getAttributeMap(Template template) {
        Map mapM123581c = C41076s.m123581c();
        String templateIdAttributesString = getTemplateIdAttributesString(template);
        if (templateIdAttributesString.length() <= 0) {
            templateIdAttributesString = null;
        }
        if (templateIdAttributesString != null) {
        }
        String exposureAttributesString = getExposureAttributesString(template);
        String str = exposureAttributesString.length() > 0 ? exposureAttributesString : null;
        if (str != null) {
            mapM123581c.put(RumPerformanceTrackerConstants.EGTNL_KEY, str);
        }
        return C41076s.m123580b(mapM123581c);
    }

    private final String getExposureAttributesString(Template template) {
        TemplateComponent templateComponent;
        Map<String, String> config;
        TripsTemplateProviderViewModel.Exposure[] exposures;
        String strM123285w0;
        List<TemplateComponent> components = template.getComponents();
        if (components == null || (templateComponent = (TemplateComponent) CollectionsKt.m123361v0(components)) == null || (config = templateComponent.getConfig()) == null || (exposures = TripsTemplateConfigExtensionsKt.getExposures(config)) == null) {
            return "";
        }
        if (exposures.length == 0) {
            exposures = null;
        }
        TripsTemplateProviderViewModel.Exposure[] exposureArr = exposures;
        return (exposureArr == null || (strM123285w0 = ArraysKt___ArraysKt.m123285w0(exposureArr, " | ", null, null, 0, null, new Function1() { // from class: com.expedia.performance.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsTemplatePerformanceTracker.getExposureAttributesString$lambda$10((TripsTemplateProviderViewModel.Exposure) obj);
            }
        }, 30, null)) == null) ? "" : strM123285w0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getExposureAttributesString$lambda$10(TripsTemplateProviderViewModel.Exposure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId() + FlightsConstants.MINUS_OPERATOR + it.getBucket();
    }

    private final List<String> getKeyComponentIdsFrom(Template template) {
        TemplateComponentMetadata metadata;
        Set<TemplateComponent> setCollectComponents$trips_release = collectComponents$trips_release(template.getComponents());
        ArrayList arrayList = new ArrayList();
        for (TemplateComponent templateComponent : setCollectComponents$trips_release) {
            String id4 = null;
            if (TripsTemplateConfigExtensionsKt.getPerformanceTracked(templateComponent.getConfig()) && (metadata = templateComponent.getMetadata()) != null) {
                id4 = metadata.getId();
            }
            if (id4 != null) {
                arrayList.add(id4);
            }
        }
        return arrayList;
    }

    private final String getTemplateIdAttributesString(Template template) {
        String strE0;
        List<String> keyComponentIdsFrom = getKeyComponentIdsFrom(template);
        if (keyComponentIdsFrom.isEmpty()) {
            keyComponentIdsFrom = null;
        }
        return (keyComponentIdsFrom == null || (strE0 = CollectionsKt.m123302E0(keyComponentIdsFrom, " | ", null, null, 0, null, null, 62, null)) == null) ? "" : strE0;
    }

    @NotNull
    public final Set<TemplateComponent> collectComponents$trips_release(List<TemplateComponent> roots) {
        Set setM123626b = C41080w.m123626b();
        if (roots != null) {
            for (TemplateComponent templateComponent : roots) {
                setM123626b.add(templateComponent);
                setM123626b.addAll(collectComponents$trips_release(templateComponent.getChildren()));
            }
        }
        return C41080w.m123625a(setM123626b);
    }

    @NotNull
    public final Map<String, Object> getAttributeMapWithOfflineDetails(@NotNull Map<String, String> attributeMap, @NotNull TripsPerformanceScreenId tripsPerformanceScreenId) {
        Intrinsics.checkNotNullParameter(attributeMap, "attributeMap");
        Intrinsics.checkNotNullParameter(tripsPerformanceScreenId, "tripsPerformanceScreenId");
        TnLMVTValue offlineAppTnL = TripsPerformanceOfflineHelperKt.getOfflineAppTnL(tripsPerformanceScreenId);
        if (offlineAppTnL == null) {
            return attributeMap;
        }
        return C41077t.m123597q(C41077t.m123598r(attributeMap, EvaluationDataExtensionsKt.toPerformanceTrackerEgtnlAttributePair(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, offlineAppTnL, false, 2, null))), C41076s.m123584f(TuplesKt.m122991a("isOffline", Boolean.valueOf(!this.networkUtil.isOnline()))));
    }

    public final String screenIdFrom(@NotNull Template template) {
        Intrinsics.checkNotNullParameter(template, "template");
        Iterator<T> it = collectComponents$trips_release(template.getComponents()).iterator();
        while (it.hasNext()) {
            String screen = TripsTemplateConfigExtensionsKt.getScreen(((TemplateComponent) it.next()).getConfig());
            if (screen != null) {
                return screen;
            }
        }
        return null;
    }

    public final void trackComponentReadyForInteraction(@NotNull String componentId, boolean performanceTracked, @NotNull TripsPerformanceScreenId tripsPerformanceScreenId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(tripsPerformanceScreenId, "tripsPerformanceScreenId");
        if (performanceTracked) {
            this.rumTrackerProvider.trackEvent(new ComponentReadyForInteraction(tripsPerformanceScreenId.getId(), componentId, 0, null, 12, null));
        }
    }

    public final void trackScreenStart(@NotNull Template template, @NotNull TripsPerformanceScreenId tripsPerformanceScreenId) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(tripsPerformanceScreenId, "tripsPerformanceScreenId");
        List<String> keyComponentIdsFrom = getKeyComponentIdsFrom(template);
        Map<String, Object> attributeMapWithOfflineDetails = getAttributeMapWithOfflineDetails(getAttributeMap(template), tripsPerformanceScreenId);
        if (keyComponentIdsFrom.isEmpty()) {
            return;
        }
        this.rumTrackerProvider.trackEvent(new ViewInit(tripsPerformanceScreenId.getId(), tripsPerformanceScreenId.getId(), keyComponentIdsFrom, C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293465e, attributeMapWithOfflineDetails))));
    }
}
