package com.expedia.bookings.tracking;

import com.expedia.bookings.androidcommon.trips.TripsClickStreamTracking;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.google.gson.C19427e;
import com.p063eg.clickstream.Tracker;
import com.p063eg.clickstream.schema_v5.recommendations_module_presented_v1_1_0.Identifiers;
import com.p063eg.clickstream.schema_v5.recommendations_module_presented_v1_1_0.RecommendationModule;
import com.p063eg.clickstream.schema_v5.recommendations_module_presented_v1_1_0.RecommendationsItem;
import com.p063eg.clickstream.schema_v5.recommendations_module_presented_v1_1_0.RecommendationsModulePresented;
import java.util.ArrayList;
import java.util.List;
import ke.ClickstreamAnalytics;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sn0.CheckinCheckoutInstructionsSelected;
import sn0.Event;
import sn0.Experience;

/* compiled from: TripsTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/tracking/TripsTrackingImpl;", "Lcom/expedia/bookings/androidcommon/trips/TripsClickStreamTracking;", "duidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "clickStreamTracker", "Lcom/eg/clickstream/Tracker;", "eventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "<init>", "(Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/eg/clickstream/Tracker;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "trackTripsRecommendationModulePresented", "", "clickStream", "Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;", "trackTripsRecommendationModuleSelected", "trackTripsCheckinCheckOutInstructionsSelected", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripsTrackingImpl implements TripsClickStreamTracking {

    @NotNull
    public static final String TRIPS_OVERVIEW = "Trip Overview";

    @NotNull
    public static final String TRIP_ITEM_DETAIL = "TripItemDetail";

    @NotNull
    private Tracker clickStreamTracker;

    @NotNull
    private final DeviceUserAgentIdProvider duidProvider;

    @NotNull
    private final SystemEventLogger eventLogger;
    public static final int $stable = 8;

    public TripsTrackingImpl(@NotNull DeviceUserAgentIdProvider duidProvider, @NotNull Tracker clickStreamTracker, @NotNull SystemEventLogger eventLogger) {
        Intrinsics.checkNotNullParameter(duidProvider, "duidProvider");
        Intrinsics.checkNotNullParameter(clickStreamTracker, "clickStreamTracker");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        this.duidProvider = duidProvider;
        this.clickStreamTracker = clickStreamTracker;
        this.eventLogger = eventLogger;
    }

    @Override // com.expedia.bookings.androidcommon.trips.TripsClickStreamTracking
    public void trackTripsCheckinCheckOutInstructionsSelected(@NotNull SDUIClickstreamAnalytics clickStream) {
        String pageName;
        Intrinsics.checkNotNullParameter(clickStream, "clickStream");
        try {
            ClickstreamAnalytics.Payload payload = (ClickstreamAnalytics.Payload) new C19427e().m53906l(clickStream.getPayload(), ClickstreamAnalytics.Payload.class);
            Event event = new Event(clickStream.getEvent().getEventType(), clickStream.getEvent().getEventCategory(), clickStream.getEvent().getEventName(), null, null, null, null, null, 248, null);
            ClickstreamAnalytics.OnCheckinCheckoutInstructions onCheckinCheckoutInstructions = payload.getOnCheckinCheckoutInstructions();
            if (onCheckinCheckoutInstructions == null || (pageName = onCheckinCheckoutInstructions.getPageName()) == null) {
                pageName = TRIP_ITEM_DETAIL;
            }
            Tracker.DefaultImpls.track$default(this.clickStreamTracker, new CheckinCheckoutInstructionsSelected(event, new Experience(pageName, null, null, null, null, 28, null)), null, 2, null);
        } catch (Exception e14) {
            this.eventLogger.log(new TripsErrorDataEvent(), C41076s.m123584f(TuplesKt.m122991a(clickStream.getEvent().getEventName(), "Parsing of Payload is null because of JsonSyntaxException")), e14);
        }
    }

    @Override // com.expedia.bookings.androidcommon.trips.TripsClickStreamTracking
    public void trackTripsRecommendationModulePresented(@NotNull SDUIClickstreamAnalytics clickStream) {
        Intrinsics.checkNotNullParameter(clickStream, "clickStream");
        try {
            ClickstreamAnalytics.OnTripRecommendationModule onTripRecommendationModule = (ClickstreamAnalytics.OnTripRecommendationModule) new C19427e().m53906l(clickStream.getPayload(), ClickstreamAnalytics.OnTripRecommendationModule.class);
            com.p063eg.clickstream.schema_v5.recommendations_module_presented_v1_1_0.Event event = new com.p063eg.clickstream.schema_v5.recommendations_module_presented_v1_1_0.Event(clickStream.getEvent().getEventType(), clickStream.getEvent().getEventCategory(), clickStream.getEvent().getEventName(), null, null, null, 56, null);
            Identifiers identifiers = new Identifiers(this.duidProvider.getDuaid());
            com.p063eg.clickstream.schema_v5.recommendations_module_presented_v1_1_0.Experience experience = new com.p063eg.clickstream.schema_v5.recommendations_module_presented_v1_1_0.Experience(TRIPS_OVERVIEW, null);
            String title = onTripRecommendationModule.getTitle();
            String responseId = onTripRecommendationModule.getResponseId();
            List<ClickstreamAnalytics.Recommendation> listM120522a = onTripRecommendationModule.m120522a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM120522a, 10));
            for (ClickstreamAnalytics.Recommendation recommendation : listM120522a) {
                String id4 = recommendation.getId();
                String position = recommendation.getPosition();
                if (position == null) {
                    position = "";
                }
                arrayList.add(new RecommendationsItem(id4, position, recommendation.getPriceDisplayed(), recommendation.getCurrencyCode(), recommendation.getName(), null, null, 96, null));
            }
            Tracker.DefaultImpls.track$default(this.clickStreamTracker, new RecommendationsModulePresented(event, identifiers, experience, new RecommendationModule(title, "", responseId, (RecommendationsItem[]) arrayList.toArray(new RecommendationsItem[0]))), null, 2, null);
        } catch (Exception e14) {
            this.eventLogger.log(new TripsErrorDataEvent(), C41076s.m123584f(TuplesKt.m122991a(clickStream.getEvent().getEventName(), "Parsing of OnTripRecommendationModule is null because of JsonSyntaxException")), e14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cc A[Catch: Exception -> 0x005b, TryCatch #0 {Exception -> 0x005b, blocks: (B:3:0x0009, B:5:0x0056, B:9:0x005f, B:11:0x0065, B:17:0x0070, B:19:0x0077, B:21:0x007d, B:22:0x008e, B:24:0x0094, B:27:0x00a7, B:28:0x00c2, B:31:0x00ce, B:30:0x00cc), top: B:35:0x0009 }] */
    @Override // com.expedia.bookings.androidcommon.trips.TripsClickStreamTracking
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void trackTripsRecommendationModuleSelected(@org.jetbrains.annotations.NotNull com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics r24) {
        /*
            r23 = this;
            r1 = r23
            java.lang.String r0 = "clickStream"
            r2 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.google.gson.e r0 = new com.google.gson.e     // Catch: java.lang.Exception -> L5b
            r0.<init>()     // Catch: java.lang.Exception -> L5b
            java.lang.String r3 = r2.getPayload()     // Catch: java.lang.Exception -> L5b
            java.lang.Class<ke.c$d> r4 = ke.ClickstreamAnalytics.Payload.class
            java.lang.Object r0 = r0.m53906l(r3, r4)     // Catch: java.lang.Exception -> L5b
            ke.c$d r0 = (ke.ClickstreamAnalytics.Payload) r0     // Catch: java.lang.Exception -> L5b
            com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.Event r3 = new com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.Event     // Catch: java.lang.Exception -> L5b
            com.expedia.bookings.data.sdui.SDUIClickstreamEvent r4 = r2.getEvent()     // Catch: java.lang.Exception -> L5b
            java.lang.String r4 = r4.getEventType()     // Catch: java.lang.Exception -> L5b
            com.expedia.bookings.data.sdui.SDUIClickstreamEvent r5 = r2.getEvent()     // Catch: java.lang.Exception -> L5b
            java.lang.String r5 = r5.getEventCategory()     // Catch: java.lang.Exception -> L5b
            com.expedia.bookings.data.sdui.SDUIClickstreamEvent r6 = r2.getEvent()     // Catch: java.lang.Exception -> L5b
            java.lang.String r6 = r6.getEventName()     // Catch: java.lang.Exception -> L5b
            r10 = 56
            r11 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L5b
            com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.Identifiers r4 = new com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.Identifiers     // Catch: java.lang.Exception -> L5b
            com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider r5 = r1.duidProvider     // Catch: java.lang.Exception -> L5b
            java.lang.String r5 = r5.getDuaid()     // Catch: java.lang.Exception -> L5b
            r4.<init>(r5)     // Catch: java.lang.Exception -> L5b
            com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.Experience r5 = new com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.Experience     // Catch: java.lang.Exception -> L5b
            java.lang.String r6 = "Trip Overview"
            r7 = 0
            r5.<init>(r6, r7)     // Catch: java.lang.Exception -> L5b
            ke.c$c r6 = r0.getOnTripRecommendationModule()     // Catch: java.lang.Exception -> L5b
            if (r6 == 0) goto L5e
            java.lang.String r6 = r6.getTitle()     // Catch: java.lang.Exception -> L5b
            goto L5f
        L5b:
            r0 = move-exception
            goto Ldf
        L5e:
            r6 = r7
        L5f:
            ke.c$c r8 = r0.getOnTripRecommendationModule()     // Catch: java.lang.Exception -> L5b
            if (r8 == 0) goto L6a
            java.lang.String r8 = r8.getResponseId()     // Catch: java.lang.Exception -> L5b
            goto L6b
        L6a:
            r8 = r7
        L6b:
            java.lang.String r9 = ""
            if (r8 != 0) goto L70
            r8 = r9
        L70:
            ke.c$c r0 = r0.getOnTripRecommendationModule()     // Catch: java.lang.Exception -> L5b
            r10 = 0
            if (r0 == 0) goto Lcc
            java.util.List r0 = r0.m120522a()     // Catch: java.lang.Exception -> L5b
            if (r0 == 0) goto Lcc
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Exception -> L5b
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch: java.lang.Exception -> L5b
            r12 = 10
            int r12 = kotlin.collections.C41064g.m123540y(r0, r12)     // Catch: java.lang.Exception -> L5b
            r11.<init>(r12)     // Catch: java.lang.Exception -> L5b
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L5b
        L8e:
            boolean r12 = r0.hasNext()     // Catch: java.lang.Exception -> L5b
            if (r12 == 0) goto Lc2
            java.lang.Object r12 = r0.next()     // Catch: java.lang.Exception -> L5b
            ke.c$e r12 = (ke.ClickstreamAnalytics.Recommendation) r12     // Catch: java.lang.Exception -> L5b
            com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.RecommendationsItem r13 = new com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.RecommendationsItem     // Catch: java.lang.Exception -> L5b
            java.lang.String r14 = r12.getId()     // Catch: java.lang.Exception -> L5b
            java.lang.String r15 = r12.getPosition()     // Catch: java.lang.Exception -> L5b
            if (r15 != 0) goto La7
            r15 = r9
        La7:
            java.lang.String r16 = r12.getPriceDisplayed()     // Catch: java.lang.Exception -> L5b
            java.lang.String r17 = r12.getCurrencyCode()     // Catch: java.lang.Exception -> L5b
            java.lang.String r18 = r12.getName()     // Catch: java.lang.Exception -> L5b
            r21 = 96
            r22 = 0
            r19 = 0
            r20 = 0
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22)     // Catch: java.lang.Exception -> L5b
            r11.add(r13)     // Catch: java.lang.Exception -> L5b
            goto L8e
        Lc2:
            com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.RecommendationsItem[] r0 = new com.p063eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.RecommendationsItem[r10]     // Catch: java.lang.Exception -> L5b
            java.lang.Object[] r0 = r11.toArray(r0)     // Catch: java.lang.Exception -> L5b
            com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.RecommendationsItem[] r0 = (com.p063eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.RecommendationsItem[]) r0     // Catch: java.lang.Exception -> L5b
            if (r0 != 0) goto Lce
        Lcc:
            com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.RecommendationsItem[] r0 = new com.p063eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.RecommendationsItem[r10]     // Catch: java.lang.Exception -> L5b
        Lce:
            com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.RecommendationModule r10 = new com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.RecommendationModule     // Catch: java.lang.Exception -> L5b
            r10.<init>(r6, r9, r8, r0)     // Catch: java.lang.Exception -> L5b
            com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.RecommendationsModuleSelected r0 = new com.eg.clickstream.schema_v5.recommendations_module_selected_v1_1_0.RecommendationsModuleSelected     // Catch: java.lang.Exception -> L5b
            r0.<init>(r3, r4, r5, r10)     // Catch: java.lang.Exception -> L5b
            com.eg.clickstream.Tracker r3 = r1.clickStreamTracker     // Catch: java.lang.Exception -> L5b
            r4 = 2
            com.eg.clickstream.Tracker.DefaultImpls.track$default(r3, r0, r7, r4, r7)     // Catch: java.lang.Exception -> L5b
            return
        Ldf:
            com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger r1 = r1.eventLogger
            com.expedia.bookings.tracking.TripsErrorDataEvent r3 = new com.expedia.bookings.tracking.TripsErrorDataEvent
            r3.<init>()
            com.expedia.bookings.data.sdui.SDUIClickstreamEvent r2 = r2.getEvent()
            java.lang.String r2 = r2.getEventName()
            java.lang.String r4 = "Parsing of Payload is null because of JsonSyntaxException"
            kotlin.Pair r2 = kotlin.TuplesKt.m122991a(r2, r4)
            java.util.Map r2 = kotlin.collections.C41076s.m123584f(r2)
            r1.log(r3, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.tracking.TripsTrackingImpl.trackTripsRecommendationModuleSelected(com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics):void");
    }
}
