package com.expedia.flights.rateDetails.cutomerNotificationBanner;

import bg.InlineNotification;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.Unit;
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
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: CustomerNotificationBannerVMImpl.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u0015\u001a\u0004\b$\u0010\u001dR\u0018\u0010%\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBannerVMImpl;", "Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBannerVM;", "Lvt3/b;", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "customerNotificationsDataSubject", "Lvt3/a;", "Lmd0/ef2;", "notificationOptionalContextSubject", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "notificationSpinnerService", "Lcom/google/gson/e;", "gson", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "<init>", "(Lvt3/b;Lvt3/a;Lcom/expedia/bookings/services/NotificationSpinnerService;Lcom/google/gson/e;Lmd0/xx1;)V", "", "fetchPopupCustomerNotification", "()V", "getCustomerNotificationData", "()Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "Lvt3/b;", "Lvt3/a;", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "Lcom/google/gson/e;", "Lmd0/xx1;", "", "notificationPartsJsonSubject", "getNotificationPartsJsonSubject", "()Lvt3/b;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "flightsRateDetailsResponseReceived", "getFlightsRateDetailsResponseReceived", "customerNotificationsData", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CustomerNotificationBannerVMImpl implements CustomerNotificationBannerVM {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;
    private CustomerNotificationsData customerNotificationsData;

    @NotNull
    private final C78332b<CustomerNotificationsData> customerNotificationsDataSubject;

    @NotNull
    private final C78332b<Unit> flightsRateDetailsResponseReceived;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final xx1 lineOfBusiness;

    @NotNull
    private final C78331a<NotificationOptionalContextInput> notificationOptionalContextSubject;

    @NotNull
    private final C78332b<String> notificationPartsJsonSubject;

    @NotNull
    private final NotificationSpinnerService notificationSpinnerService;

    public CustomerNotificationBannerVMImpl(@NotNull C78332b<CustomerNotificationsData> customerNotificationsDataSubject, @NotNull C78331a<NotificationOptionalContextInput> notificationOptionalContextSubject, @NotNull NotificationSpinnerService notificationSpinnerService, @NotNull C19427e gson, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(customerNotificationsDataSubject, "customerNotificationsDataSubject");
        Intrinsics.checkNotNullParameter(notificationOptionalContextSubject, "notificationOptionalContextSubject");
        Intrinsics.checkNotNullParameter(notificationSpinnerService, "notificationSpinnerService");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        this.customerNotificationsDataSubject = customerNotificationsDataSubject;
        this.notificationOptionalContextSubject = notificationOptionalContextSubject;
        this.notificationSpinnerService = notificationSpinnerService;
        this.gson = gson;
        this.lineOfBusiness = lineOfBusiness;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.notificationPartsJsonSubject = c78332bM246056c;
        this.compositeDisposable = new C83961b();
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.flightsRateDetailsResponseReceived = c78332bM246056c2;
        InterfaceC83962c interfaceC83962cSubscribe = customerNotificationsDataSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBannerVMImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(CustomerNotificationsData customerNotificationsData) {
                CustomerNotificationBannerVMImpl.this.customerNotificationsData = customerNotificationsData;
                CustomerNotificationBannerVMImpl.this.getFlightsRateDetailsResponseReceived().onNext(Unit.f159932a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBannerVM
    public void fetchPopupCustomerNotification() {
        NotificationOptionalContextInput notificationOptionalContextInputM246049e = this.notificationOptionalContextSubject.m246049e();
        if (notificationOptionalContextInputM246049e != null) {
            InterfaceC83962c interfaceC83962cSubscribe = this.notificationSpinnerService.inlineNotification(this.lineOfBusiness, zl2.f207715k, notificationOptionalContextInputM246049e, af2.f187804q).subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBannerVMImpl$fetchPopupCustomerNotification$1$1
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
                    CustomerNotificationBannerVMImpl customerNotificationBannerVMImpl = this.this$0;
                    customerNotificationBannerVMImpl.getNotificationPartsJsonSubject().onNext(customerNotificationBannerVMImpl.gson.m53917x(inlineNotification2));
                }
            }, new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBannerVMImpl$fetchPopupCustomerNotification$1$2
                @Override // zs3.InterfaceC88517g
                public final void accept(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
        }
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsResponseListener
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBannerVM
    /* renamed from: getCustomerNotificationData, reason: from getter */
    public CustomerNotificationsData getCustomerNotificationsData() {
        return this.customerNotificationsData;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsResponseListener
    @NotNull
    public C78332b<Unit> getFlightsRateDetailsResponseReceived() {
        return this.flightsRateDetailsResponseReceived;
    }

    @Override // com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBannerVM
    @NotNull
    public C78332b<String> getNotificationPartsJsonSubject() {
        return this.notificationPartsJsonSubject;
    }
}
