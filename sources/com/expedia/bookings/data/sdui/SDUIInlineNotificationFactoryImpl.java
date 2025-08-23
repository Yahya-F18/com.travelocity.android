package com.expedia.bookings.data.sdui;

import bg.InlineNotification;
import bg.NotificationAction;
import bg.NotificationPhrase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Uri;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p809zf.InlineNotificationQuery;

/* compiled from: SDUIInlineNotificationFactory.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0007J\u001f\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationFactoryImpl;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationFactory;", "<init>", "()V", "Lbg/a$g;", "link", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationLink;", "(Lbg/a$g;)Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationLink;", "", "Lbg/q;", "actions", "", "refId", "(Ljava/util/List;)Ljava/lang/String;", "Lzf/a$c;", "notification", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotification;", "create", "(Lzf/a$c;)Lcom/expedia/bookings/data/sdui/SDUIInlineNotification;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUIInlineNotificationFactoryImpl implements SDUIInlineNotificationFactory {
    private final SDUIInlineNotificationLink link(InlineNotification.Link link) {
        String text = link.getText();
        InlineNotification.Uri1 uri = link.getUri();
        List<NotificationAction> listM123527n = null;
        String value = uri != null ? uri.getValue() : null;
        List<InlineNotification.Action1> listM28225a = link.m28225a();
        if (listM28225a != null) {
            List<InlineNotification.Action1> list = listM28225a;
            listM123527n = new ArrayList<>(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(((InlineNotification.Action1) it.next()).getNotificationAction());
            }
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        return new SDUIInlineNotificationLink(text, value, refId(listM123527n));
    }

    private final String refId(List<NotificationAction> actions) {
        Object next;
        Iterator<T> it = actions.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((NotificationAction) next).getOnNotificationAnalytics() != null) {
                break;
            }
        }
        NotificationAction notificationAction = (NotificationAction) next;
        NotificationAction.OnNotificationAnalytics onNotificationAnalytics = notificationAction != null ? notificationAction.getOnNotificationAnalytics() : null;
        if (onNotificationAnalytics != null) {
            return onNotificationAnalytics.getReferrerId();
        }
        return null;
    }

    @Override // com.expedia.bookings.data.sdui.SDUIInlineNotificationFactory
    public SDUIInlineNotification create(@NotNull InlineNotificationQuery.InlineNotification notification) {
        String strRefId;
        NotificationPhrase notificationPhrase;
        List<InlineNotification.Action> listM28220a;
        InlineNotification.Uri uri;
        Uri uri2;
        InlineNotification.Body body;
        NotificationPhrase notificationPhrase2;
        Intrinsics.checkNotNullParameter(notification, "notification");
        InlineNotification inlineNotification = notification.getInlineNotification();
        List<InlineNotification.Body> listM28205a = inlineNotification.m28205a();
        String completeText = null;
        String completeText2 = (listM28205a == null || (body = (InlineNotification.Body) CollectionsKt.firstOrNull(listM28205a)) == null || (notificationPhrase2 = body.getNotificationPhrase()) == null) ? null : notificationPhrase2.getCompleteText();
        if (completeText2 == null || StringsKt.m130339n0(completeText2)) {
            return null;
        }
        InlineNotification.ContainerLink containerLink = inlineNotification.getContainerLink();
        List<InlineNotification.Link> listM28208d = inlineNotification.m28208d();
        if (listM28208d == null) {
            listM28208d = C41063f.m123527n();
        }
        String value = (containerLink == null || (uri = containerLink.getUri()) == null || (uri2 = uri.getUri()) == null) ? null : uri2.getValue();
        if (containerLink == null || (listM28220a = containerLink.m28220a()) == null) {
            strRefId = null;
        } else {
            List<InlineNotification.Action> list = listM28220a;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((InlineNotification.Action) it.next()).getNotificationAction());
            }
            strRefId = refId(arrayList);
        }
        InlineNotification.Link link = (InlineNotification.Link) CollectionsKt.firstOrNull(listM28208d);
        SDUIInlineNotificationLink sDUIInlineNotificationLinkLink = link != null ? link(link) : null;
        InlineNotification.Link link2 = (InlineNotification.Link) CollectionsKt.m123365x0(listM28208d, 1);
        SDUIInlineNotificationLink sDUIInlineNotificationLinkLink2 = link2 != null ? link(link2) : null;
        InlineNotification.Title title = inlineNotification.getTitle();
        if (title != null && (notificationPhrase = title.getNotificationPhrase()) != null) {
            completeText = notificationPhrase.getCompleteText();
        }
        return new SDUIInlineNotification(completeText2, value, strRefId, sDUIInlineNotificationLinkLink, sDUIInlineNotificationLinkLink2, completeText);
    }
}
