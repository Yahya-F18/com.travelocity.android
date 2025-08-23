package com.expedia.bookings.oneidentity;

import bg.InlineNotification;
import bg.NotificationAction;
import bg.NotificationPhrase;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.uilistitem.OneIdentityPreAnnouncementBannerItem;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import p809zf.InlineNotificationQuery;

/* compiled from: OneIdentityItemFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/oneidentity/OneIdentityItemFactoryImpl;", "Lcom/expedia/bookings/oneidentity/OneIdentityItemFactory;", "<init>", "()V", "Lzf/a$b;", "inlineNotificationResponse", "", "isAlternativeTheme", "Lcom/expedia/bookings/androidcommon/uilistitem/OneIdentityPreAnnouncementBannerItem;", "createOneIdentityPreAnnouncementItem", "(Lzf/a$b;Z)Lcom/expedia/bookings/androidcommon/uilistitem/OneIdentityPreAnnouncementBannerItem;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OneIdentityItemFactoryImpl implements OneIdentityItemFactory {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.oneidentity.OneIdentityItemFactory
    public OneIdentityPreAnnouncementBannerItem createOneIdentityPreAnnouncementItem(InlineNotificationQuery.Data inlineNotificationResponse, boolean isAlternativeTheme) {
        String description;
        List<InlineNotification.Action1> listM28225a;
        InlineNotification.Action1 action1;
        NotificationAction notificationAction;
        InlineNotification.Uri1 uri;
        Icon icon;
        InlineNotification.Body body;
        NotificationPhrase notificationPhrase;
        List<NotificationPhrase.Item> listM28302b;
        NotificationPhrase.Item item;
        NotificationPhrase notificationPhrase2;
        List<NotificationPhrase.Item> listM28302b2;
        NotificationPhrase.Item item2;
        NotificationAction.OnNotificationAnalytics onNotificationAnalytics = null;
        if (inlineNotificationResponse == null) {
            return null;
        }
        InlineNotification inlineNotification = inlineNotificationResponse.getNotification().getInlineNotification().getInlineNotification();
        InlineNotification.Title title = inlineNotification.getTitle();
        String text = (title == null || (notificationPhrase2 = title.getNotificationPhrase()) == null || (listM28302b2 = notificationPhrase2.m28302b()) == null || (item2 = (NotificationPhrase.Item) CollectionsKt.firstOrNull(listM28302b2)) == null) ? null : item2.getText();
        List<InlineNotification.Body> listM28205a = inlineNotification.m28205a();
        String text2 = (listM28205a == null || (body = (InlineNotification.Body) CollectionsKt.firstOrNull(listM28205a)) == null || (notificationPhrase = body.getNotificationPhrase()) == null || (listM28302b = notificationPhrase.m28302b()) == null || (item = (NotificationPhrase.Item) CollectionsKt.firstOrNull(listM28302b)) == null) ? null : item.getText();
        InlineNotification.Icon icon2 = inlineNotificationResponse.getNotification().getInlineNotification().getInlineNotification().getIcon();
        String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
        if ((text2 == null || StringsKt.m130339n0(text2)) && (text == null || StringsKt.m130339n0(text))) {
            return null;
        }
        List<InlineNotification.Link> listM28208d = inlineNotification.m28208d();
        InlineNotification.Link link = listM28208d != null ? (InlineNotification.Link) CollectionsKt.firstOrNull(listM28208d) : null;
        String text3 = link != null ? link.getText() : null;
        String value = (link == null || (uri = link.getUri()) == null) ? null : uri.getValue();
        if (link != null && (listM28225a = link.m28225a()) != null && (action1 = (InlineNotification.Action1) CollectionsKt.firstOrNull(listM28225a)) != null && (notificationAction = action1.getNotificationAction()) != null) {
            onNotificationAnalytics = notificationAction.getOnNotificationAnalytics();
        }
        return new OneIdentityPreAnnouncementBannerItem(null, text, text2, (onNotificationAnalytics == null || (description = onNotificationAnalytics.getDescription()) == null) ? new SDUIAnalytics("", "", (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null) : new SDUIAnalytics(description, onNotificationAnalytics.getReferrerId(), (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null), text3, value, token, isAlternativeTheme, 1, null);
    }
}
