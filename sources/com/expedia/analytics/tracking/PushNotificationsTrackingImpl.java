package com.expedia.analytics.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PushNotificationsTracking.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J4\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f*\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/analytics/tracking/PushNotificationsTrackingImpl;", "Lcom/expedia/analytics/tracking/PushNotificationsTracking;", "appAnalytics", "Lcom/expedia/analytics/legacy/AppAnalytics;", "<init>", "(Lcom/expedia/analytics/legacy/AppAnalytics;)V", "trackClick", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "", "trackImpression", "addReferrerMicroMessage", "", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, ProductTemplateFailureEventKeys.EVENT_TYPE, "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PushNotificationsTrackingImpl implements PushNotificationsTracking {

    @NotNull
    private final AppAnalytics appAnalytics;

    public PushNotificationsTrackingImpl(@NotNull AppAnalytics appAnalytics) {
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        this.appAnalytics = appAnalytics;
    }

    private final List<AnalyticsMicroMessage> addReferrerMicroMessage(List<AnalyticsMicroMessage> list, String str, String str2, String str3) {
        UISPrimeData.UISPrimeReferrer uISPrimeReferrer = new UISPrimeData.UISPrimeReferrer(str, str2, str3);
        list.add(new AnalyticsMicroMessage(uISPrimeReferrer.getSchemaName(), uISPrimeReferrer));
        return list;
    }

    public static /* synthetic */ List addReferrerMicroMessage$default(PushNotificationsTrackingImpl pushNotificationsTrackingImpl, List list, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        return pushNotificationsTrackingImpl.addReferrerMicroMessage(list, str, str2, str3);
    }

    @Override // com.expedia.analytics.tracking.PushNotificationsTracking
    public void trackClick(@NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        AppAnalytics appAnalytics = this.appAnalytics;
        ArrayList arrayList = new ArrayList();
        EventType.Click click = EventType.Click.INSTANCE;
        appAnalytics.track(addReferrerMicroMessage$default(this, arrayList, referrerId, null, click.getType(), 2, null), click);
    }

    @Override // com.expedia.analytics.tracking.PushNotificationsTracking
    public void trackImpression(@NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        AppAnalytics appAnalytics = this.appAnalytics;
        ArrayList arrayList = new ArrayList();
        EventType.Impression impression = EventType.Impression.INSTANCE;
        appAnalytics.track(addReferrerMicroMessage$default(this, arrayList, referrerId, null, impression.getType(), 2, null), impression);
    }
}
