package com.expedia.p125lx.tracking;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.Strings;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.p125lx.common.LXHelperSource;
import com.expedia.p125lx.common.LXSearchResultCard;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.clickstream.Event;
import com.p063eg.clickstream.Tracker;
import com.p063eg.clickstream.serde.Key;
import ge.EgdsPriceLockup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ActivityDestinationInput;
import md0.EnumC48320i0;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import p475of.Activity;
import p707wk.ActivityBadge;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: LXResultsTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\b*\u0001K\b\u0007\u0018\u0000 Q2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001QB\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\n\u0010\u0011\u001a\u00060\u000fj\u0002`\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$JE\u0010.\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\f2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0012H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00122\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\u00122\u0006\u00103\u001a\u0002022\u0006\u00106\u001a\u000202H\u0016¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\u00122\u0006\u00103\u001a\u0002022\u0006\u00106\u001a\u000202H\u0016¢\u0006\u0004\b9\u00108J\u0019\u0010<\u001a\u00020\u00122\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J#\u0010?\u001a\u00020\u00122\b\u0010>\u001a\u0004\u0018\u0001022\b\u00106\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b?\u00108J\u001f\u0010@\u001a\u00020\u00122\u0006\u00103\u001a\u0002022\u0006\u00106\u001a\u000202H\u0016¢\u0006\u0004\b@\u00108J\u000f\u0010A\u001a\u00020\u0012H\u0016¢\u0006\u0004\bA\u00101J\u000f\u0010B\u001a\u00020\u0012H\u0016¢\u0006\u0004\bB\u00101J\u000f\u0010C\u001a\u00020\u0012H\u0016¢\u0006\u0004\bC\u00101J\u0017\u0010E\u001a\u00020\u00122\u0006\u0010D\u001a\u000202H\u0016¢\u0006\u0004\bE\u00105J\u000f\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bG\u0010HR\u0014\u0010I\u001a\u0002028\u0002X\u0082D¢\u0006\u0006\n\u0004\bI\u0010JR\u001b\u0010P\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O¨\u0006R"}, m122960d2 = {"Lcom/expedia/lx/tracking/LXResultsTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "Lcom/expedia/lx/tracking/LXResultsTrackingSource;", "Ltz2/w;", "Lcom/eg/clickstream/Tracker;", "clickstreamTracker", "<init>", "(Lcom/eg/clickstream/Tracker;)V", "Lcom/expedia/analytics/legacy/AppAnalytics;", "s", "Lcom/expedia/lx/common/LXHelperSource;", "lxHelper", "", "Lof/a;", "activities", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", Key.EVENTS, "", "setLxSRPProductString", "(Lcom/expedia/analytics/legacy/AppAnalytics;Lcom/expedia/lx/common/LXHelperSource;Ljava/util/List;Ljava/lang/StringBuilder;)V", "", "getThirdPartyActivityCount", "(Ljava/util/List;)I", "", "isSWPApplied", "trackSWPToggle", "(Z)V", "Lcom/expedia/bookings/data/ApiError;", "apiError", "trackNoSearchResults", "(Lcom/expedia/bookings/data/ApiError;)V", "trackCurrentLocationFailure", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "filter", "trackLinkQuickFilter", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;)V", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "lxSearchParams", "Lcom/expedia/lx/common/LXSearchResultCard;", "tiles", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "isSWPBannerVisible", "trackLXSearch", "(Lcom/expedia/lx/common/LXHelperSource;Lcom/expedia/bookings/data/lx/LxSearchParams;Ljava/util/List;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Z)V", "trackLocationSearchBox", "()V", "", "rfrrId", "trackLXCampaignBannerImpression", "(Ljava/lang/String;)V", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "trackLXReviewInfoIconClickedOpen", "(Ljava/lang/String;Ljava/lang/String;)V", "trackLXReviewInfoIconDialogClosed", "Lke/l;", "clientSideAnalytics", "trackLXClick", "(Lke/l;)V", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "trackSortDisclaimerClick", "trackNoResultHeading", "trackLXMapCloseClick", "trackLXMapToggleClick", "trackLXMapListClick", AppsFlyerConstants.PRICE, "trackLXMapMarkerClick", "Ltz2/v;", "getTracking", "()Ltz2/v;", "lxSWP", "Ljava/lang/String;", "com/expedia/lx/tracking/LXResultsTracking$tracker$2$1", "tracker$delegate", "Lkotlin/Lazy;", "getTracker", "()Lcom/expedia/lx/tracking/LXResultsTracking$tracker$2$1;", "tracker", "Companion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LXResultsTracking extends OmnitureTracking implements LXResultsTrackingSource, InterfaceC74591w {

    @NotNull
    private static final String LX_DESTINATION_SEARCH = "App.LX.Dest-Search";

    @NotNull
    private static final String LX_MAP_CLOSE_BUTTON_CLICKED = "App.LX.Search.Map.Back";

    @NotNull
    private static final String LX_MAP_LIST_BUTTON_CLICKED = "App.LX.Search.Map.List";

    @NotNull
    private static final String LX_MAP_MARKER_CLICKED = "App.LX.Search.Map.RedemptionPin";

    @NotNull
    private static final String LX_MAP_PILL_BUTTON_CLICKED = "App.LX.Search.PillMap";

    @NotNull
    private static final String LX_MAP_VIEW_LINK_NAME = "Search Results Map View";

    @NotNull
    private static final String LX_NO_SEARCH_RESULTS = "App.LX.NoResults";

    @NotNull
    private static final String LX_SEARCH = "App.LX.Search";

    @NotNull
    private final String lxSWP;

    /* renamed from: tracker$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tracker;
    public static final int $stable = 8;

    @NotNull
    private static final String TAG = "LXResultsTracking";

    public LXResultsTracking(@NotNull final Tracker clickstreamTracker) {
        Intrinsics.checkNotNullParameter(clickstreamTracker, "clickstreamTracker");
        this.lxSWP = "App.LX.Search.SWP";
        this.tracker = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.tracking.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXResultsTracking.tracker_delegate$lambda$4(clickstreamTracker);
            }
        });
    }

    private final int getThirdPartyActivityCount(List<Activity> activities) {
        List<Activity> list = activities;
        int i14 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        for (Activity c57408a : list) {
            if (Strings.isNotEmpty(c57408a != null ? c57408a.getThirdPartyPartnerName() : null) && (i14 = i14 + 1) < 0) {
                C41063f.m123536w();
            }
        }
        return i14;
    }

    private final LXResultsTracking$tracker$2$1 getTracker() {
        return (LXResultsTracking$tracker$2$1) this.tracker.getValue();
    }

    private final void setLxSRPProductString(AppAnalytics s14, LXHelperSource lxHelper, List<Activity> activities, StringBuilder events) {
        String str;
        EnumC48320i0 enumC48320i0;
        Activity.LeadTicketPrice kVarM179295h;
        Activity.PriceLockup nVarM179320b;
        EgdsPriceLockup egdsPriceLockupM179325a;
        Activity.LeadTicketPrice kVarM179295h2;
        Activity.PriceLockup nVarM179320b2;
        EgdsPriceLockup egdsPriceLockupM179325a2;
        Activity.Badges bVarM179288a;
        Activity.Primary oVarM179304a;
        ActivityBadge activityBadgeM179327a;
        Activity.ReviewSummary rVarM179299l;
        String strM179337f;
        Activity.Features hVarM179292e;
        Activity.VolumePricing wVarM179315b;
        StringBuilder sb4 = new StringBuilder();
        StringBuilder sb5 = new StringBuilder();
        Iterator<T> it = activities.iterator();
        int i14 = 1;
        int i15 = 1;
        int i16 = 0;
        EnumC48320i0 enumC48320i02 = null;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Activity c57408a = (Activity) it.next();
            String strM179346a = (c57408a == null || (hVarM179292e = c57408a.getFeatures()) == null || (wVarM179315b = hVarM179292e.getVolumePricing()) == null) ? null : wVarM179315b.getDescription();
            boolean zIsNotEmpty = Strings.isNotEmpty(strM179346a != null ? strM179346a : "");
            sb4.append(i15 == i14 ? ";LX:" : ",;LX:");
            sb4.append(c57408a != null ? c57408a.getId() : null);
            sb4.append(";;;");
            if (((c57408a == null || (rVarM179299l = c57408a.getReviewSummary()) == null || (strM179337f = rVarM179299l.getTotal()) == null) ? 0 : Integer.parseInt(strM179337f)) >= i14) {
                sb4.append("event390");
                i16 = i14;
            } else {
                sb4.append("event391");
            }
            int i19 = i15 + 1;
            sb4.append(";eVar32=" + i15);
            EnumC48320i0 type = (c57408a == null || (bVarM179288a = c57408a.getBadges()) == null || (oVarM179304a = bVarM179288a.getPrimary()) == null || (activityBadgeM179327a = oVarM179304a.getActivityBadge()) == null) ? null : activityBadgeM179327a.getType();
            boolean zIsAddOnDiscount = lxHelper.isAddOnDiscount(type);
            boolean zIsMemberDiscount = lxHelper.isMemberDiscount(type);
            if (zIsAddOnDiscount || zIsMemberDiscount) {
                if (zIsAddOnDiscount) {
                    sb4.append("|eVar39=");
                    sb4.append("MIP");
                    enumC48320i0 = EnumC48320i0.f192634h;
                } else {
                    sb4.append("|eVar39=");
                    sb4.append(Constants.MOD_PROMO_TYPE);
                    enumC48320i0 = EnumC48320i0.f192636j;
                }
                enumC48320i02 = enumC48320i0;
                if (zIsNotEmpty) {
                    sb4.append("+VBP");
                    i18++;
                }
                i17++;
            } else if (zIsNotEmpty) {
                sb4.append("|eVar39=VBP");
                i18++;
            } else {
                sb4.append("|eVar39=NONE");
            }
            sb4.append("|eVar30=");
            String strikeThroughPrice = (c57408a == null || (kVarM179295h2 = c57408a.getLeadTicketPrice()) == null || (nVarM179320b2 = kVarM179295h2.getPriceLockup()) == null || (egdsPriceLockupM179325a2 = nVarM179320b2.getEgdsPriceLockup()) == null) ? null : egdsPriceLockupM179325a2.getStrikeThroughPrice();
            String lockupPrice = (c57408a == null || (kVarM179295h = c57408a.getLeadTicketPrice()) == null || (nVarM179320b = kVarM179295h.getPriceLockup()) == null || (egdsPriceLockupM179325a = nVarM179320b.getEgdsPriceLockup()) == null) ? null : egdsPriceLockupM179325a.getLockupPrice();
            if (strikeThroughPrice != null) {
                lockupPrice = strikeThroughPrice + FlightsConstants.MINUS_OPERATOR + lockupPrice;
            }
            sb4.append(lockupPrice);
            i15 = i19;
            i14 = 1;
        }
        s14.setProducts(sb4.toString());
        events.append(i16 != 0 ? ",event390" : ",event391");
        boolean zIsAddOnDiscount2 = lxHelper.isAddOnDiscount(enumC48320i02);
        boolean zIsMemberDiscount2 = lxHelper.isMemberDiscount(enumC48320i02);
        if (zIsAddOnDiscount2) {
            events.append(",event154,event132");
            sb5.append("LXMIP.Y" + i17 + ".MDEALS.N");
        } else if (zIsMemberDiscount2) {
            sb5.append("LXMIP.N.MDEALS.Y" + i17);
            events.append(",event226");
        }
        events.append(i18 > 0 ? ",event422" : "");
        if (enumC48320i02 != null) {
            sb5.append(".VBP.");
        } else {
            sb5.append("LXVBP.");
        }
        if (i18 > 0) {
            str = "Y" + i18;
        } else {
            str = "N";
        }
        sb5.append(str);
        s14.setProp(68, sb5.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.lx.tracking.LXResultsTracking$tracker$2$1] */
    public static final LXResultsTracking$tracker$2$1 tracker_delegate$lambda$4(final Tracker tracker) {
        return new InterfaceC74590v() { // from class: com.expedia.lx.tracking.LXResultsTracking$tracker$2$1
            @Override // tz2.InterfaceC74590v
            public void track(Event event, String serverPayload) {
                Intrinsics.checkNotNullParameter(event, "event");
                tracker.track(event, serverPayload);
            }

            @Override // tz2.InterfaceC74590v
            @Deprecated
            public void trackEvent(com.p063eg.clickstream.schema_v5.Event event, String str, String str2) {
                InterfaceC74590v.a.m234669c(this, event, str, str2);
            }

            @Override // tz2.InterfaceC74590v
            public void trackEvent(String str, String str2, String str3, Map<String, String> map) {
                InterfaceC74590v.a.m234670d(this, str, str2, str3, map);
            }
        };
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource, tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return getTracker();
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackCurrentLocationFailure(@NotNull ApiError apiError) {
        String str;
        Intrinsics.checkNotNullParameter(apiError, "apiError");
        Log.m40552d(TAG, "Tracking \"App.LX.Search\" pageLoad...");
        AppAnalytics appAnalyticsInternalTrackAppLX = OmnitureTracking.internalTrackAppLX("App.LX.Search");
        ApiError.ErrorInfo errorInfo = apiError.errorInfo;
        if (errorInfo != null && (str = errorInfo.cause) != null) {
            appAnalyticsInternalTrackAppLX.setProp(36, str);
        }
        appAnalyticsInternalTrackAppLX.track();
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackLXCampaignBannerImpression(@NotNull String rfrrId) {
        Intrinsics.checkNotNullParameter(rfrrId, "rfrrId");
        OmnitureTracking.trackLinkLX(rfrrId, "LX SRP CMPGN Banner");
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackLXClick(ClientSideAnalytics clientSideAnalytics) {
        OmnitureTracking.trackLinkLX(clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null, clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null);
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackLXMapCloseClick() {
        OmnitureTracking.trackLinkLX(LX_MAP_CLOSE_BUTTON_CLICKED, LX_MAP_VIEW_LINK_NAME);
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackLXMapListClick() {
        OmnitureTracking.trackLinkLX(LX_MAP_LIST_BUTTON_CLICKED, LX_MAP_VIEW_LINK_NAME);
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackLXMapMarkerClick(@NotNull String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        OmnitureTracking.trackLinkLX(LX_MAP_MARKER_CLICKED + price, LX_MAP_VIEW_LINK_NAME);
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackLXMapToggleClick() {
        OmnitureTracking.trackLinkLX(LX_MAP_PILL_BUTTON_CLICKED, LX_MAP_VIEW_LINK_NAME);
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackLXReviewInfoIconClickedOpen(@NotNull String rfrrId, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(rfrrId, "rfrrId");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        OmnitureTracking.trackLinkLX(rfrrId, linkName);
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackLXReviewInfoIconDialogClosed(@NotNull String rfrrId, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(rfrrId, "rfrrId");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        OmnitureTracking.trackLinkLX(rfrrId, linkName);
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackLXSearch(@NotNull LXHelperSource lxHelper, @NotNull LxSearchParams lxSearchParams, @NotNull List<LXSearchResultCard> tiles, @NotNull PageUsableData pageUsableData, @NotNull ABTestEvaluator abTestEvaluator, boolean isSWPBannerVisible) {
        AbstractC46506w0<String> abstractC46506w0M149175d;
        AbstractC46506w0<String> abstractC46506w0M149176e;
        Intrinsics.checkNotNullParameter(lxHelper, "lxHelper");
        Intrinsics.checkNotNullParameter(lxSearchParams, "lxSearchParams");
        Intrinsics.checkNotNullParameter(tiles, "tiles");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tiles.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((LXSearchResultCard) it.next()).getCard().m164094b());
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((AndroidActivityResultsActivitySearchQuery.ActivityTile) it4.next()).getActivity());
        }
        ActivityDestinationInput activityDestinationInput = lxSearchParams.getActivityDestinationInput();
        String strM146515a = null;
        String strM146515a2 = (activityDestinationInput == null || (abstractC46506w0M149176e = activityDestinationInput.m149176e()) == null) ? null : abstractC46506w0M149176e.m146515a();
        if (strM146515a2 == null) {
            strM146515a2 = "";
        }
        ActivityDestinationInput activityDestinationInput2 = lxSearchParams.getActivityDestinationInput();
        if (activityDestinationInput2 != null && (abstractC46506w0M149175d = activityDestinationInput2.m149175d()) != null) {
            strM146515a = abstractC46506w0M149175d.m146515a();
        }
        String str = strM146515a != null ? strM146515a : "";
        LocalDate startDate = lxSearchParams.getStartDate();
        LocalDate activityEndDate = lxSearchParams.getActivityEndDate();
        Log.m40552d(TAG, "Tracking \"App.LX.Search\" pageLoad...");
        AppAnalytics appAnalyticsInternalTrackAppLX = OmnitureTracking.internalTrackAppLX("App.LX.Search");
        StringBuilder sb4 = new StringBuilder();
        appAnalyticsInternalTrackAppLX.setProp(4, str);
        appAnalyticsInternalTrackAppLX.setEvar(4, "D=c4");
        sb4.append("event30,event56");
        int thirdPartyActivityCount = getThirdPartyActivityCount(arrayList2);
        if (thirdPartyActivityCount > 0) {
            sb4.append(",event430");
        }
        appAnalyticsInternalTrackAppLX.setProp(46, String.valueOf(thirdPartyActivityCount));
        OmnitureTracking.setDateValues(appAnalyticsInternalTrackAppLX, startDate, activityEndDate);
        Intrinsics.m123812g(appAnalyticsInternalTrackAppLX);
        setLxSRPProductString(appAnalyticsInternalTrackAppLX, lxHelper, arrayList2, sb4);
        if (Strings.isNotEmpty(strM146515a2)) {
            appAnalyticsInternalTrackAppLX.setEvar(48, strM146515a2);
        }
        if (!arrayList2.isEmpty()) {
            appAnalyticsInternalTrackAppLX.setProp(1, String.valueOf(arrayList2.size()));
        }
        if (!lxSearchParams.isFirstPage()) {
            sb4.append(",event486");
        }
        if (isSWPBannerVisible) {
            sb4.append(",event118");
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        appAnalyticsInternalTrackAppLX.appendEvents(string);
        OmnitureTracking.addPageLoadTimeTrackingEvents(appAnalyticsInternalTrackAppLX, pageUsableData);
        appAnalyticsInternalTrackAppLX.track();
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackLinkQuickFilter(@NotNull FilterAnalytics filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        OmnitureTracking.trackLinkLX(filter.getReferrerId(), "Search Results Update");
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackLocationSearchBox() {
        Log.m40552d("OmnitureTracking", "Tracking \"App.LX.Dest-Search\" pageLoad...");
        OmnitureTracking.internalTrackAppLX(LX_DESTINATION_SEARCH).track();
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackNoResultHeading(@NotNull String rfrrId, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(rfrrId, "rfrrId");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        OmnitureTracking.trackLinkLX(rfrrId, linkName);
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackNoSearchResults(@NotNull ApiError apiError) {
        Intrinsics.checkNotNullParameter(apiError, "apiError");
        Log.m40552d("OmnitureTracking", "Tracking \"App.LX.NoResults\" pageLoad...");
        AppAnalytics appAnalyticsInternalTrackAppLX = OmnitureTracking.internalTrackAppLX(LX_NO_SEARCH_RESULTS);
        if (Strings.isNotEmpty(apiError.regionId)) {
            appAnalyticsInternalTrackAppLX.setProp(4, apiError.regionId);
            appAnalyticsInternalTrackAppLX.setEvar(4, "D=c4");
        }
        ApiError.ErrorInfo errorInfo = apiError.errorInfo;
        if (errorInfo != null && Strings.isNotEmpty(errorInfo.cause)) {
            appAnalyticsInternalTrackAppLX.setProp(36, apiError.errorInfo.cause);
        }
        appAnalyticsInternalTrackAppLX.track();
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackSWPToggle(boolean isSWPApplied) {
        StringBuilder sb4 = new StringBuilder(this.lxSWP);
        if (isSWPApplied) {
            sb4.append(".Toggle.Apply");
        } else {
            sb4.append(".Toggle.Remove");
        }
        OmnitureTracking.trackLinkLX(sb4.toString(), "LX Search Update");
    }

    @Override // com.expedia.p125lx.tracking.LXResultsTrackingSource
    public void trackSortDisclaimerClick(String referrerId, String linkName) {
        OmnitureTracking.createAndTrackLinkEvent(referrerId, linkName);
    }
}
