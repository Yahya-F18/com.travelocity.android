package com.expedia.analytics.legacy;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.analytics.legacy.omnitureData.OmnitureDataFactory;
import com.expedia.analytics.legacy.omnitureData.OmnitureDataImpl;
import com.expedia.analytics.tracking.CheckoutTracking;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.analytics.PageData;
import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEvent;
import com.expedia.cars.utils.CarConstants;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.clickstream.Tracker;
import com.p063eg.clickstream.schema_v4.Event;
import h61.EnumC31454g;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ]2\u00020\u0001:\u0001]B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001a\u0010\u0015J\u001d\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b%\u0010 J\u000f\u0010&\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b&\u0010$J\u0017\u0010'\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b'\u0010 J\u0017\u0010(\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b(\u0010 J\u0015\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0012¢\u0006\u0004\b*\u0010 J\u0017\u0010-\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.J?\u00107\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00103\u001a\u0002022\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u000205\u0018\u000104H\u0007¢\u0006\u0004\b7\u00108J!\u0010<\u001a\u00020\f2\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010;\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b<\u0010=J!\u0010<\u001a\u00020\f2\b\u0010:\u001a\u0004\u0018\u00010>2\b\u0010;\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b<\u0010?J/\u0010G\u001a\u00020\f2\u0006\u0010@\u001a\u00020\u00122\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020C2\b\b\u0002\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HJ=\u0010I\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\u00122\u0006\u0010)\u001a\u00020\u00122\b\b\u0002\u00101\u001a\u0002002\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u000205\u0018\u000104H\u0007¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\f¢\u0006\u0004\bK\u0010\u000eJ\r\u0010L\u001a\u00020\f¢\u0006\u0004\bL\u0010\u000eJ'\u0010K\u001a\u00020\f2\f\u0010M\u001a\b\u0012\u0004\u0012\u000205042\b\b\u0002\u00101\u001a\u000200H\u0007¢\u0006\u0004\bK\u0010NJ\u001b\u0010O\u001a\u00020\f2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020504¢\u0006\u0004\bO\u0010PR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010QR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010RR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010SR$\u0010T\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010$\"\u0004\bW\u0010 R\u0017\u0010Y\u001a\u00020X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\¨\u0006^"}, m122960d2 = {"Lcom/expedia/analytics/legacy/AppAnalytics;", "", "Lcom/expedia/analytics/legacy/LoggingProvider;", "loggingProvider", "Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;", "uisPrimeProvider", "Lcom/eg/clickstream/Tracker;", "clickStreamTracker", "Lcom/expedia/analytics/legacy/omnitureData/OmnitureDataFactory;", "omnitureDataFactory", "<init>", "(Lcom/expedia/analytics/legacy/LoggingProvider;Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;Lcom/eg/clickstream/Tracker;Lcom/expedia/analytics/legacy/omnitureData/OmnitureDataFactory;)V", "", "addEntryPageTracking", "()V", "addReferrerTracking", "", "i", "", "s", "setEvar", "(ILjava/lang/String;)V", "getEvar", "(I)Ljava/lang/String;", "setProp", "getProp", "setPev", Element.JSON_PROPERTY_KEY, "value", "setOthers", "(Ljava/lang/String;Ljava/lang/String;)V", "setEvents", "(Ljava/lang/String;)V", "eventString", "appendEvents", "getEvents", "()Ljava/lang/String;", "setProducts", "getProducts", "setPurchaseID", "setCurrencyCode", "pageName", "setPageName", "Lcom/expedia/bookings/analytics/PageData;", "pageData", "setPageData", "(Lcom/expedia/bookings/analytics/PageData;)V", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "includeUisPrime", "", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", "customMicroMessage", "trackLink", "(Ljava/lang/String;Lcom/expedia/analytics/tracking/uisPrime/EventType;ZLjava/util/List;)V", "Lcom/eg/clickstream/schema_v4/Event;", "event", "payload", "trackClickStream", "(Lcom/eg/clickstream/schema_v4/Event;Ljava/lang/String;)V", "Lcom/eg/clickstream/schema_v5/Event;", "(Lcom/eg/clickstream/schema_v5/Event;Ljava/lang/String;)V", "checkoutSessionId", "Lcom/expedia/bookings/androidcommon/checkout/CheckoutTrackingEvent;", "checkoutTrackingEvent", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lh61/g;", "transactionStatus", "trackCheckoutClickstream", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/checkout/CheckoutTrackingEvent;Lmd0/xx1;Lh61/g;)V", "trackLinkWithPageName", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/analytics/tracking/uisPrime/EventType;Ljava/util/List;)V", "track", "trackAndMerge", "microMessage", "(Ljava/util/List;Lcom/expedia/analytics/tracking/uisPrime/EventType;)V", "trackCustomMicroMessages", "(Ljava/util/List;)V", "Lcom/expedia/analytics/legacy/LoggingProvider;", "Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;", "Lcom/eg/clickstream/Tracker;", "appState", "Ljava/lang/String;", "getAppState", "setAppState", "Lcom/expedia/analytics/legacy/omnitureData/OmnitureDataImpl;", "omnitureData", "Lcom/expedia/analytics/legacy/omnitureData/OmnitureDataImpl;", "getOmnitureData", "()Lcom/expedia/analytics/legacy/omnitureData/OmnitureDataImpl;", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AppAnalytics {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static String deepLinkUrl = "";
    private static boolean shouldTrackEntryPage;
    private String appState;

    @NotNull
    private final Tracker clickStreamTracker;

    @NotNull
    private final LoggingProvider loggingProvider;

    @NotNull
    private final OmnitureDataImpl omnitureData;

    @NotNull
    private final LegacyUISPrimeProvider uisPrimeProvider;

    /* compiled from: AppAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/analytics/legacy/AppAnalytics$Companion;", "", "<init>", "()V", "shouldTrackEntryPage", "", "getShouldTrackEntryPage", "()Z", "setShouldTrackEntryPage", "(Z)V", "deepLinkUrl", "", "getDeepLinkUrl", "()Ljava/lang/String;", "setDeepLinkUrl", "(Ljava/lang/String;)V", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getDeepLinkUrl() {
            return AppAnalytics.deepLinkUrl;
        }

        public final boolean getShouldTrackEntryPage() {
            return AppAnalytics.shouldTrackEntryPage;
        }

        public final void setDeepLinkUrl(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            AppAnalytics.deepLinkUrl = str;
        }

        public final void setShouldTrackEntryPage(boolean z14) {
            AppAnalytics.shouldTrackEntryPage = z14;
        }

        private Companion() {
        }
    }

    public AppAnalytics(@NotNull LoggingProvider loggingProvider, @NotNull LegacyUISPrimeProvider uisPrimeProvider, @NotNull Tracker clickStreamTracker, @NotNull OmnitureDataFactory omnitureDataFactory) {
        Intrinsics.checkNotNullParameter(loggingProvider, "loggingProvider");
        Intrinsics.checkNotNullParameter(uisPrimeProvider, "uisPrimeProvider");
        Intrinsics.checkNotNullParameter(clickStreamTracker, "clickStreamTracker");
        Intrinsics.checkNotNullParameter(omnitureDataFactory, "omnitureDataFactory");
        this.loggingProvider = loggingProvider;
        this.uisPrimeProvider = uisPrimeProvider;
        this.clickStreamTracker = clickStreamTracker;
        this.omnitureData = omnitureDataFactory.create();
    }

    private final void addEntryPageTracking() {
        if (shouldTrackEntryPage) {
            appendEvents("event320");
            setEvar(17, this.appState);
            shouldTrackEntryPage = false;
        }
    }

    private final void addReferrerTracking() {
        if (deepLinkUrl.length() > 0) {
            this.omnitureData.setReferrer(deepLinkUrl);
            deepLinkUrl = "";
        }
    }

    public static /* synthetic */ void track$default(AppAnalytics appAnalytics, List list, EventType eventType, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            eventType = EventType.Click.INSTANCE;
        }
        appAnalytics.track(list, eventType);
    }

    public static /* synthetic */ void trackCheckoutClickstream$default(AppAnalytics appAnalytics, String str, CheckoutTrackingEvent checkoutTrackingEvent, xx1 xx1Var, EnumC31454g enumC31454g, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            enumC31454g = EnumC31454g.f117954e;
        }
        appAnalytics.trackCheckoutClickstream(str, checkoutTrackingEvent, xx1Var, enumC31454g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackLink$default(AppAnalytics appAnalytics, String str, EventType eventType, boolean z14, List list, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            eventType = EventType.Click.INSTANCE;
        }
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        if ((i14 & 8) != 0) {
            list = null;
        }
        appAnalytics.trackLink(str, eventType, z14, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackLinkWithPageName$default(AppAnalytics appAnalytics, String str, String str2, EventType eventType, List list, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            eventType = EventType.Click.INSTANCE;
        }
        if ((i14 & 8) != 0) {
            list = null;
        }
        appAnalytics.trackLinkWithPageName(str, str2, eventType, list);
    }

    public final void appendEvents(@NotNull String eventString) {
        Intrinsics.checkNotNullParameter(eventString, "eventString");
        StringBuilder sb4 = new StringBuilder();
        if (getEvents() != null) {
            sb4.append(getEvents());
        }
        if (sb4.length() > 0 && eventString.length() > 0) {
            sb4.append(",");
        }
        sb4.append(eventString);
        if (sb4.length() > 0) {
            OmnitureDataImpl omnitureDataImpl = this.omnitureData;
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            omnitureDataImpl.setEvents(string);
        }
    }

    public final String getAppState() {
        return this.appState;
    }

    public final String getEvar(int i14) {
        return this.omnitureData.getEvar(i14);
    }

    public final String getEvents() {
        return this.omnitureData.getEvents();
    }

    @NotNull
    public final OmnitureDataImpl getOmnitureData() {
        return this.omnitureData;
    }

    public final String getProducts() {
        return this.omnitureData.getProducts();
    }

    public final String getProp(int i14) {
        return this.omnitureData.getProp(i14);
    }

    public final void setAppState(String str) {
        this.appState = str;
    }

    public final void setCurrencyCode(String s14) {
        OmnitureDataImpl omnitureDataImpl = this.omnitureData;
        if (s14 == null) {
            s14 = "";
        }
        omnitureDataImpl.setCurrencyCode(s14);
    }

    public final void setEvar(int i14, String s14) {
        OmnitureDataImpl omnitureDataImpl = this.omnitureData;
        if (s14 == null) {
            s14 = "";
        }
        omnitureDataImpl.setEvar(i14, s14);
    }

    @Deprecated
    public final void setEvents(String s14) {
        OmnitureDataImpl omnitureDataImpl = this.omnitureData;
        if (s14 == null) {
            s14 = "";
        }
        omnitureDataImpl.setEvents(s14);
    }

    public final void setOthers(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.omnitureData.setOtherKeys(key, value);
    }

    public final void setPageData(PageData pageData) {
        this.omnitureData.setPageData(pageData);
    }

    public final void setPageName(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.omnitureData.setPageName(pageName);
    }

    public final void setPev(int i14, String s14) {
        OmnitureDataImpl omnitureDataImpl = this.omnitureData;
        if (s14 == null) {
            s14 = "";
        }
        omnitureDataImpl.setPev(i14, s14);
    }

    public final void setProducts(String s14) {
        OmnitureDataImpl omnitureDataImpl = this.omnitureData;
        if (s14 == null) {
            s14 = "";
        }
        omnitureDataImpl.setProducts(s14);
    }

    public final void setProp(int i14, String s14) {
        OmnitureDataImpl omnitureDataImpl = this.omnitureData;
        if (s14 == null) {
            s14 = "";
        }
        omnitureDataImpl.setProp(i14, s14);
    }

    public final void setPurchaseID(String s14) {
        OmnitureDataImpl omnitureDataImpl = this.omnitureData;
        if (s14 == null) {
            s14 = "";
        }
        omnitureDataImpl.setPurchaseId(s14);
    }

    @JvmOverloads
    public final void track(@NotNull List<AnalyticsMicroMessage> microMessage) {
        Intrinsics.checkNotNullParameter(microMessage, "microMessage");
        track$default(this, microMessage, null, 2, null);
    }

    public final void trackAndMerge() {
        addEntryPageTracking();
        addReferrerTracking();
        this.uisPrimeProvider.trackStateAndMerge(this.appState, this.omnitureData);
        this.loggingProvider.log("Omniture trackState: " + this.appState + " " + this.omnitureData.getMap());
    }

    public final void trackCheckoutClickstream(@NotNull String checkoutSessionId, @NotNull CheckoutTrackingEvent checkoutTrackingEvent, @NotNull xx1 lineOfBusiness, @NotNull EnumC31454g transactionStatus) {
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(checkoutTrackingEvent, "checkoutTrackingEvent");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(transactionStatus, "transactionStatus");
        Tracker.DefaultImpls.track$default(this.clickStreamTracker, CheckoutTracking.INSTANCE.getTrackingEvent(checkoutSessionId, checkoutTrackingEvent, lineOfBusiness, transactionStatus), ClickstreamConstants.INSTANCE.getPageProductLineV5(lineOfBusiness.name()), (String) null, 4, (Object) null);
    }

    public final void trackClickStream(Event event, String payload) {
        if (event != null) {
            this.clickStreamTracker.track(event, payload);
        }
    }

    public final void trackCustomMicroMessages(@NotNull List<AnalyticsMicroMessage> microMessage) {
        Intrinsics.checkNotNullParameter(microMessage, "microMessage");
        this.uisPrimeProvider.trackState(microMessage);
    }

    @JvmOverloads
    public final void trackLink(String str) {
        trackLink$default(this, str, null, false, null, 14, null);
    }

    @JvmOverloads
    public final void trackLinkWithPageName(String str, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        trackLinkWithPageName$default(this, str, pageName, null, null, 12, null);
    }

    public final void track() {
        addEntryPageTracking();
        addReferrerTracking();
        this.uisPrimeProvider.trackState(this.appState, this.omnitureData);
        this.loggingProvider.log("Omniture trackState: " + this.appState + " " + this.omnitureData.getMap());
    }

    public final void trackClickStream(com.p063eg.clickstream.schema_v5.Event event, String payload) {
        if (event != null) {
            this.clickStreamTracker.track(event, payload);
        }
    }

    @JvmOverloads
    public final void trackLink(String str, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        trackLink$default(this, str, eventType, false, null, 12, null);
    }

    @JvmOverloads
    public final void trackLinkWithPageName(String str, @NotNull String pageName, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        trackLinkWithPageName$default(this, str, pageName, eventType, null, 8, null);
    }

    @JvmOverloads
    public final void trackLink(String str, @NotNull EventType eventType, boolean z14) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        trackLink$default(this, str, eventType, z14, null, 8, null);
    }

    @JvmOverloads
    public final void trackLinkWithPageName(String linkName, @NotNull String pageName, @NotNull EventType eventType, List<AnalyticsMicroMessage> customMicroMessage) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.omnitureData.setPageName(pageName);
        setEvar(18, pageName);
        this.omnitureData.setLinkName(linkName == null ? "" : linkName);
        this.omnitureData.setLinkType("o");
        this.uisPrimeProvider.trackAction(linkName, this.omnitureData, eventType, customMicroMessage);
        this.loggingProvider.log("Omniture trackLink: " + linkName + " " + this.omnitureData.getMap());
    }

    @JvmOverloads
    public final void trackLink(String linkName, @NotNull EventType eventType, boolean includeUisPrime, List<AnalyticsMicroMessage> customMicroMessage) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.omnitureData.setLinkName(linkName == null ? "" : linkName);
        this.omnitureData.setLinkType("o");
        if (includeUisPrime) {
            this.uisPrimeProvider.trackAction(linkName, this.omnitureData, eventType, customMicroMessage);
        }
        this.loggingProvider.log("Omniture trackLink: " + linkName + " " + this.omnitureData.getMap());
    }

    @JvmOverloads
    public final void track(@NotNull List<AnalyticsMicroMessage> microMessage, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(microMessage, "microMessage");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        addEntryPageTracking();
        addReferrerTracking();
        this.uisPrimeProvider.trackState(this.appState, this.omnitureData, microMessage, eventType);
        this.loggingProvider.log("Omniture trackState: " + this.appState + " " + this.omnitureData.getMap());
    }
}
