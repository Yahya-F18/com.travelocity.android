package com.salesforce.marketingcloud.analytics;

import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.analytics.InterfaceC20089l;
import com.salesforce.marketingcloud.messages.Region;
import com.salesforce.marketingcloud.messages.iam.C20236j;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import com.salesforce.marketingcloud.messages.inbox.InboxMessage;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.sfmcsdk.components.events.Event;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.analytics.i */
/* loaded from: classes11.dex */
public abstract class AbstractC20086i implements InterfaceC20087j, InterfaceC20088k, AnalyticsManager, InterfaceC20084g, InterfaceC20083f, InterfaceC20090m, InterfaceC20091n, InterfaceC20089l {
    /* renamed from: a */
    public void mo57644a(long j14) {
    }

    /* renamed from: a */
    public abstract void mo57638a(boolean z14);

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public boolean areAnalyticsEnabled() {
        return true;
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public boolean arePiAnalyticsEnabled() {
        return true;
    }

    /* renamed from: b */
    public void mo57647b(long j14) {
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public String getPiIdentifier() {
        return null;
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void trackPageView(@NonNull String str, String str2, String str3, String str4) {
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20091n
    /* renamed from: a */
    public void mo57664a(@NonNull C20078e c20078e, @NonNull Event... eventArr) {
    }

    /* renamed from: b */
    public void mo57648b(@NonNull Region region) {
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public final void trackPageView(@NonNull String str) {
        trackPageView(str, null, null, null);
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20089l
    /* renamed from: a */
    public void mo57665a(@NonNull InterfaceC20089l.a aVar, @NonNull JSONObject jSONObject) {
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: b */
    public void mo57658b(@NonNull InAppMessage inAppMessage) {
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public final void trackPageView(@NonNull String str, String str2) {
        trackPageView(str, str2, null, null);
    }

    /* renamed from: a */
    public void mo57645a(@NonNull Region region) {
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20087j
    /* renamed from: b */
    public void mo57639b(@NonNull NotificationMessage notificationMessage) {
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public final void trackPageView(@NonNull String str, String str2, String str3) {
        trackPageView(str, str2, str3, null);
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: a */
    public void mo57654a(@NonNull InAppMessage inAppMessage) {
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20090m
    /* renamed from: b */
    public void mo57669b(@NonNull JSONObject jSONObject) {
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: a */
    public void mo57655a(@NonNull InAppMessage inAppMessage, @NonNull C20236j c20236j) {
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: a */
    public void mo57656a(@NonNull InAppMessage inAppMessage, @NonNull JSONObject jSONObject) {
    }

    /* renamed from: a */
    public void mo57636a(@NonNull InboxMessage inboxMessage) {
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20087j
    /* renamed from: a */
    public void mo57646a(@NonNull NotificationMessage notificationMessage) {
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20087j
    /* renamed from: a */
    public void mo57637a(@NonNull NotificationMessage notificationMessage, boolean z14) {
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20090m
    /* renamed from: a */
    public void mo57666a(@NonNull String str, @NonNull String str2, @NonNull String str3, String str4) {
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: a */
    public void mo57657a(@NonNull String str, @NonNull String str2, @NonNull List<String> list) {
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20090m
    /* renamed from: a */
    public void mo57667a(@NonNull JSONObject jSONObject) {
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void disableAnalytics() {
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void disablePiAnalytics() {
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void enableAnalytics() {
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void enablePiAnalytics() {
    }

    /* renamed from: c */
    public void mo57649c(long j14) {
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void setPiIdentifier(String str) {
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void trackCartContents(@NonNull PiCart piCart) {
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void trackCartConversion(@NonNull PiOrder piOrder) {
    }

    public void trackInboxOpenEvent(@NonNull InboxMessage inboxMessage) {
    }
}
