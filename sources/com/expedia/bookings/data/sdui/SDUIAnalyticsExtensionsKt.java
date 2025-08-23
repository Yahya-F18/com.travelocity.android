package com.expedia.bookings.data.sdui;

import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.google.gson.C19427e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClickstreamAnalytics;
import ke.ClientSideAnalytics;
import ke.ClientSideIncludeUISPrimeAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsComposableDrawer;
import s30.TripsMenu;
import s30.TripsToast;

/* compiled from: SDUIAnalyticsExtensions.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0002\u001a\u00020\u0001*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\u000b\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\f¢\u0006\u0004\b\u0002\u0010\r\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0002\u0010\u000f\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0016\u001a\u00020\u0015*\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lke/l;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "toSDUIAnalytics", "(Lke/l;)Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "Lke/m4;", "Lcom/expedia/bookings/data/sdui/SDUIEventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "(Lke/m4;Lcom/expedia/bookings/data/sdui/SDUIEventType;)Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "toUisPrimeClientSideAnalytics", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)Lke/m4;", "Ls30/zn$a;", "(Ls30/zn$a;)Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "Ls30/se$a;", "(Ls30/se$a;)Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "Ls30/b5$b;", "(Ls30/b5$b;)Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "Lke/c;", "Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;", "toSDUIClickstreamAnalytics", "(Lke/c;)Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;", "Lke/c$a;", "Lcom/expedia/bookings/data/sdui/SDUIClickstreamEvent;", "toSDUIClickstreamEvent", "(Lke/c$a;)Lcom/expedia/bookings/data/sdui/SDUIClickstreamEvent;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUIAnalyticsExtensionsKt {
    @NotNull
    public static final SDUIAnalytics toSDUIAnalytics(@NotNull ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "<this>");
        return new SDUIAnalytics(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId(), (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SDUIAnalytics toSDUIAnalytics$default(UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, SDUIEventType sDUIEventType, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIEventType = SDUIEventType.CLICK;
        }
        return toSDUIAnalytics(uisPrimeClientSideAnalytics, sDUIEventType);
    }

    @NotNull
    public static final SDUIClickstreamAnalytics toSDUIClickstreamAnalytics(@NotNull ClickstreamAnalytics clickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(clickstreamAnalytics, "<this>");
        SDUIClickstreamEvent sDUIClickstreamEvent = toSDUIClickstreamEvent(clickstreamAnalytics.getEvent());
        String strM53917x = new C19427e().m53917x(clickstreamAnalytics.getPayload());
        Intrinsics.checkNotNullExpressionValue(strM53917x, "toJson(...)");
        return new SDUIClickstreamAnalytics(sDUIClickstreamEvent, strM53917x);
    }

    @NotNull
    public static final SDUIClickstreamEvent toSDUIClickstreamEvent(@NotNull ClickstreamAnalytics.Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return new SDUIClickstreamEvent(event.getEventCategory(), event.getEventName(), event.getEventType());
    }

    @NotNull
    public static final UisPrimeClientSideAnalytics toUisPrimeClientSideAnalytics(@NotNull SDUIAnalytics sDUIAnalytics) {
        Intrinsics.checkNotNullParameter(sDUIAnalytics, "<this>");
        List listM123516c = C41062e.m123516c();
        List<Pair<String, String>> customUisPrimeMessage = sDUIAnalytics.getCustomUisPrimeMessage();
        if (customUisPrimeMessage != null) {
            Iterator<T> it = customUisPrimeMessage.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                listM123516c.add(new UisPrimeClientSideAnalytics.UisPrimeMessage((String) pair.m122971f(), (String) pair.m122970e()));
            }
        }
        return new UisPrimeClientSideAnalytics(sDUIAnalytics.getLink(), sDUIAnalytics.getRefId(), C41062e.m123514a(listM123516c));
    }

    @NotNull
    public static final SDUIAnalytics toSDUIAnalytics(@NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, @NotNull SDUIEventType eventType) {
        Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ArrayList arrayList = new ArrayList();
        uisPrimeClientSideAnalytics.m120756c();
        for (UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage : uisPrimeClientSideAnalytics.m120756c()) {
            arrayList.add(new Pair(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent()));
        }
        String linkName = uisPrimeClientSideAnalytics.getLinkName();
        String referrerId = uisPrimeClientSideAnalytics.getReferrerId();
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return new SDUIAnalytics(linkName, referrerId, eventType, (String) null, arrayList, (SDUIClickstreamAnalytics) null, 40, (DefaultConstructorMarker) null);
    }

    public static final SDUIAnalytics toSDUIAnalytics(TripsToast.ImpressionTracking aVar) {
        ClientSideImpressionAnalytics clientSideImpressionAnalyticsM213117a;
        ClientSideImpressionAnalytics.UisPrimeAnalytics uisPrimeAnalytics;
        if (aVar == null || (clientSideImpressionAnalyticsM213117a = aVar.getClientSideImpressionAnalytics()) == null || (uisPrimeAnalytics = clientSideImpressionAnalyticsM213117a.getUisPrimeAnalytics()) == null) {
            return null;
        }
        List listM123516c = C41062e.m123516c();
        for (ClientSideIncludeUISPrimeAnalytics.UisPrimeMessage uisPrimeMessage : uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics().m120841d()) {
            listM123516c.add(new Pair(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent()));
        }
        return new SDUIAnalytics(uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics().getLinkName(), uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics().getReferrerId(), SDUIAnalyticsKt.toSDUIEventType(uisPrimeAnalytics.getEventType()), (String) null, C41062e.m123514a(listM123516c), (SDUIClickstreamAnalytics) null, 40, (DefaultConstructorMarker) null);
    }

    public static final SDUIAnalytics toSDUIAnalytics(TripsMenu.ImpressionTracking aVar) {
        ClientSideImpressionAnalytics clientSideImpressionAnalyticsM212387a;
        ClientSideImpressionAnalytics.UisPrimeAnalytics uisPrimeAnalytics;
        if (aVar == null || (clientSideImpressionAnalyticsM212387a = aVar.getClientSideImpressionAnalytics()) == null || (uisPrimeAnalytics = clientSideImpressionAnalyticsM212387a.getUisPrimeAnalytics()) == null) {
            return null;
        }
        return new SDUIAnalytics(uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics().getLinkName(), uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics().getReferrerId(), SDUIAnalyticsKt.toSDUIEventType(uisPrimeAnalytics.getEventType()), (String) null, (List) null, (SDUIClickstreamAnalytics) null, 56, (DefaultConstructorMarker) null);
    }

    public static final SDUIAnalytics toSDUIAnalytics(TripsComposableDrawer.ImpressionTracking bVar) {
        ClientSideImpressionAnalytics clientSideImpressionAnalyticsM210659a;
        ClientSideImpressionAnalytics.UisPrimeAnalytics uisPrimeAnalytics;
        if (bVar == null || (clientSideImpressionAnalyticsM210659a = bVar.getClientSideImpressionAnalytics()) == null || (uisPrimeAnalytics = clientSideImpressionAnalyticsM210659a.getUisPrimeAnalytics()) == null) {
            return null;
        }
        return new SDUIAnalytics(uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics().getLinkName(), uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics().getReferrerId(), SDUIAnalyticsKt.toSDUIEventType(uisPrimeAnalytics.getEventType()), (String) null, (List) null, (SDUIClickstreamAnalytics) null, 56, (DefaultConstructorMarker) null);
    }
}
