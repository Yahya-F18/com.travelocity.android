package com.expedia.bookings.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.androidcommon.tracking.TravelStoryTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.clickstream.Event;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: TravelStoryTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\"\u0010\u000f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/tracking/TravelStoryTrackingImpl;", "Lcom/expedia/bookings/androidcommon/tracking/TravelStoryTracking;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;)V", "Ltz2/v;", "getTracking", "()Ltz2/v;", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "getEvenType", "(Ljava/lang/String;)Lcom/expedia/analytics/tracking/uisPrime/EventType;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "tracker", "Ltz2/v;", "getTracker", "setTracker", "(Ltz2/v;)V", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TravelStoryTrackingImpl implements TravelStoryTracking {

    @NotNull
    private static final String APPLICATION_NAME_TRAVEL_STORY = "Travel Story";
    private static final int FUNNEL_LOCATION = 10;

    @NotNull
    private static final String LINE_OF_BUSINESS = "U";

    @NotNull
    private static final String PAGE_IDENTITY_LAUNCH_SCREEN = "App.LaunchScreen";

    @NotNull
    private InterfaceC74590v tracker;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;
    public static final int $stable = 8;

    public TravelStoryTrackingImpl(@NotNull UISPrimeTracking uisPrimeTracking) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        this.uisPrimeTracking = uisPrimeTracking;
        this.tracker = new InterfaceC74590v() { // from class: com.expedia.bookings.tracking.TravelStoryTrackingImpl$tracker$1
            @Override // tz2.InterfaceC74590v
            public void track(Event event, String str) {
                InterfaceC74590v.a.m234667a(this, event, str);
            }

            @Override // tz2.InterfaceC74590v
            @Deprecated
            public void trackEvent(com.p063eg.clickstream.schema_v5.Event event, String str, String str2) {
                InterfaceC74590v.a.m234669c(this, event, str, str2);
            }

            @Override // tz2.InterfaceC74590v
            public void trackEvent(String eventName, String linkName, String eventType, Map<String, String> properties) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(properties, "properties");
                UISPrimeData.PageIdentity pageIdentity = new UISPrimeData.PageIdentity(10, "U", "App.LaunchScreen");
                UISPrimeData.ParentView parentView = new UISPrimeData.ParentView("Travel Story " + (linkName == null ? "" : linkName), eventName);
                UISPrimeTracking uISPrimeTracking = this.this$0.uisPrimeTracking;
                List<Pair<String, String>> listM123518e = C41062e.m123518e(new Pair(eventName, "Travel Story " + (linkName == null ? "" : linkName)));
                TravelStoryTrackingImpl travelStoryTrackingImpl = this.this$0;
                if (linkName == null) {
                    linkName = "";
                }
                uISPrimeTracking.trackReferrer(listM123518e, pageIdentity, parentView, travelStoryTrackingImpl.getEvenType(linkName));
            }
        };
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        if (r1.equals(com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r1.equals("LOAD") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r1.equals("WATCHALL") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        if (r1.equals(com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION) == false) goto L17;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.expedia.analytics.tracking.uisPrime.EventType getEvenType(@org.jetbrains.annotations.NotNull java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r1 = "linkName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = "getDefault(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = r2.toUpperCase(r1)
            java.lang.String r2 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            int r2 = r1.hashCode()
            switch(r2) {
                case 2342118: goto L3d;
                case 64212328: goto L32;
                case 605715977: goto L29;
                case 1327775346: goto L20;
                default: goto L1f;
            }
        L1f:
            goto L45
        L20:
            java.lang.String r2 = "WATCHALL"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3a
            goto L45
        L29:
            java.lang.String r2 = "IMPRESSION"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L48
            goto L45
        L32:
            java.lang.String r2 = "CLICK"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L45
        L3a:
            com.expedia.analytics.tracking.uisPrime.EventType$Click r1 = com.expedia.analytics.tracking.uisPrime.EventType.Click.INSTANCE
            return r1
        L3d:
            java.lang.String r2 = "LOAD"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L48
        L45:
            com.expedia.analytics.tracking.uisPrime.EventType$Click r1 = com.expedia.analytics.tracking.uisPrime.EventType.Click.INSTANCE
            return r1
        L48:
            com.expedia.analytics.tracking.uisPrime.EventType$Impression r1 = com.expedia.analytics.tracking.uisPrime.EventType.Impression.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.tracking.TravelStoryTrackingImpl.getEvenType(java.lang.String):com.expedia.analytics.tracking.uisPrime.EventType");
    }

    @NotNull
    public final InterfaceC74590v getTracker() {
        return this.tracker;
    }

    @Override // com.expedia.bookings.androidcommon.tracking.TravelStoryTracking, tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return this.tracker;
    }

    public final void setTracker(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<set-?>");
        this.tracker = interfaceC74590v;
    }
}
