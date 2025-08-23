package com.expedia.flights.results.recyclerView.viewHolders;

import bg.InlineNotification;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import md0.NotificationOptionalContextInput;
import md0.af2;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p809zf.InlineNotificationQuery;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: FlightCustomerNotificationManager.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightCustomerNotificationManager;", "", "Lvt3/a;", "Lmd0/ef2;", "notificationOptionalContextSubject", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "notificationSpinnerService", "Lcom/google/gson/e;", "gson", "<init>", "(Lvt3/a;Lcom/expedia/bookings/services/NotificationSpinnerService;Lcom/google/gson/e;)V", "", "fetchPopupCustomerNotification", "()V", "Lvt3/a;", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "Lcom/google/gson/e;", "Lvt3/b;", "", "notificationPartsJsonSubject", "Lvt3/b;", "getNotificationPartsJsonSubject", "()Lvt3/b;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightCustomerNotificationManager {
    public static final int $stable = 8;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final C78331a<NotificationOptionalContextInput> notificationOptionalContextSubject;

    @NotNull
    private final C78332b<String> notificationPartsJsonSubject;

    @NotNull
    private final NotificationSpinnerService notificationSpinnerService;

    public FlightCustomerNotificationManager(@NotNull C78331a<NotificationOptionalContextInput> notificationOptionalContextSubject, @NotNull NotificationSpinnerService notificationSpinnerService, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(notificationOptionalContextSubject, "notificationOptionalContextSubject");
        Intrinsics.checkNotNullParameter(notificationSpinnerService, "notificationSpinnerService");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.notificationOptionalContextSubject = notificationOptionalContextSubject;
        this.notificationSpinnerService = notificationSpinnerService;
        this.gson = gson;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.notificationPartsJsonSubject = c78332bM246056c;
    }

    public final void fetchPopupCustomerNotification() {
        NotificationOptionalContextInput notificationOptionalContextInputM246049e = this.notificationOptionalContextSubject.m246049e();
        if (notificationOptionalContextInputM246049e != null) {
            this.notificationSpinnerService.inlineNotification(xx1.f206406j, zl2.f207722r, notificationOptionalContextInputM246049e, af2.f187804q).subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightCustomerNotificationManager$fetchPopupCustomerNotification$1$1
                @Override // zs3.InterfaceC88517g
                public final void accept(C46469e<InlineNotificationQuery.Data> response) {
                    InlineNotificationQuery.Notification notification;
                    InlineNotificationQuery.InlineNotification inlineNotification;
                    InlineNotification inlineNotification2;
                    Intrinsics.checkNotNullParameter(response, "response");
                    InlineNotificationQuery.Data data = (InlineNotificationQuery.Data) response.data;
                    if (data == null || (notification = data.getNotification()) == null || (inlineNotification = notification.getInlineNotification()) == null || (inlineNotification2 = inlineNotification.getInlineNotification()) == null) {
                        return;
                    }
                    FlightCustomerNotificationManager flightCustomerNotificationManager = this.this$0;
                    flightCustomerNotificationManager.getNotificationPartsJsonSubject().onNext(flightCustomerNotificationManager.gson.m53917x(inlineNotification2));
                }
            }, new InterfaceC88517g() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightCustomerNotificationManager$fetchPopupCustomerNotification$1$2
                @Override // zs3.InterfaceC88517g
                public final void accept(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }
            });
        }
    }

    @NotNull
    public final C78332b<String> getNotificationPartsJsonSubject() {
        return this.notificationPartsJsonSubject;
    }
}
