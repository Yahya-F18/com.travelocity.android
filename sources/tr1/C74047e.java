package tr1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.Map;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterAnalyticsGeneratorImpl.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0006J+\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ltr1/e;", "Ltr1/d;", "<init>", "()V", "Ltr1/b;", "d", "()Ltr1/b;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/l;", "analytics", "", "withCampaignId", "", "", "e", "(Lke/l;Z)Ljava/util/Map;", "Lke/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/n;Z)Ljava/util/Map;", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "Lkotlin/Pair;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Lkotlin/Pair;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tr1.e */
/* loaded from: classes18.dex */
public final class C74047e implements InterfaceC74046d {

    /* renamed from: a */
    @NotNull
    public static final C74047e f299171a = new C74047e();

    @Override // tr1.InterfaceC74046d
    @NotNull
    /* renamed from: a */
    public Map<String, String> mo233506a(@NotNull ClientSideImpressionEventAnalytics analytics, boolean withCampaignId) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Map<String, String> mapM123595o = C41077t.m123595o(m233511f(analytics.getReferrerId()));
        if (withCampaignId) {
            mapM123595o.put("campaignIdVisit", analytics.getReferrerId());
        }
        return mapM123595o;
    }

    @Override // tr1.InterfaceC74046d
    @NotNull
    /* renamed from: b */
    public CommunicationCenterAnalyticsData mo233507b() {
        return new CommunicationCenterAnalyticsData("CommunicationCenter.Empty.Authenticated.MessagesTab.EnablePushNotifications.Success", "App.Notification.InApp.Inbox", null, C41077t.m123595o(m233511f("CommunicationCenter.Empty.Authenticated.MessagesTab.EnablePushNotifications.Success")), vr0.f205001h, 4, null);
    }

    @Override // tr1.InterfaceC74046d
    @NotNull
    /* renamed from: c */
    public CommunicationCenterAnalyticsData mo233508c() {
        return new CommunicationCenterAnalyticsData("CommunicationCenter.PushOptInReminder.Enable.Success", "App.Notification.InApp.Inbox", "Push Opt In Reminder Communication Center", C41077t.m123595o(m233511f("CommunicationCenter.PushOptInReminder.Enable.Success")), vr0.f205001h);
    }

    @Override // tr1.InterfaceC74046d
    @NotNull
    /* renamed from: d */
    public CommunicationCenterAnalyticsData mo233509d() {
        return new CommunicationCenterAnalyticsData("CommunicationCenter.Empty.Authenticated.EnablePushNotifications.Success", "App.Notification.InApp.Inbox", null, C41077t.m123595o(m233511f("CommunicationCenter.Empty.Authenticated.EnablePushNotifications.Success")), vr0.f205001h, 4, null);
    }

    @Override // tr1.InterfaceC74046d
    @NotNull
    /* renamed from: e */
    public Map<String, String> mo233510e(@NotNull ClientSideAnalytics analytics, boolean withCampaignId) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Map<String, String> mapM123595o = C41077t.m123595o(m233511f(analytics.getReferrerId()));
        if (withCampaignId) {
            mapM123595o.put("campaignIdVisit", analytics.getReferrerId());
        }
        return mapM123595o;
    }

    /* renamed from: f */
    public final Pair<String, String> m233511f(String referrerId) {
        return TuplesKt.m122991a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, referrerId);
    }
}
