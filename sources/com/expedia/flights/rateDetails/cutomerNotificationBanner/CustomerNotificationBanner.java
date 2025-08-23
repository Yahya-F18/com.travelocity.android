package com.expedia.flights.rateDetails.cutomerNotificationBanner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.android.design.component.UDSBanner;
import com.expedia.bookings.androidcommon.banner.notificationsPopup.LinkId;
import com.expedia.bookings.androidcommon.banner.notificationsPopup.NotificationsPopupActivityUtil;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBanner;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsLinkData;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: CustomerNotificationBanner.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u0014\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0006\u0010\u001d\u001a\u00020\u0015R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002@\u0002X\u0083.¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBanner;", "Lcom/expedia/android/design/component/UDSBanner;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "viewModel", "Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBannerVM;", "chromeTabsHelper", "Lkotlin/Function1;", "", "Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;", "getChromeTabsHelper$annotations", "()V", "customerNotificationTracking", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "setup", "", "setupBanner", "getLinkClickListener", "Landroid/view/View$OnClickListener;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "link", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsLinkData;", "disposeSubscriptions", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CustomerNotificationBanner extends UDSBanner {
    public static final int $stable = 8;
    private Function1<String, ChromeTabsHelper> chromeTabsHelper;
    private CustomerNotificationTracking customerNotificationTracking;
    private UISPrimeData.PageIdentity pageIdentity;
    private CustomerNotificationBannerVM viewModel;

    /* compiled from: CustomerNotificationBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBanner$setupBanner$1 */
    public static final class C146951<T> implements InterfaceC88517g {
        public C146951() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void accept$lambda$1$lambda$0(CustomerNotificationBanner customerNotificationBanner, int i14, CustomerNotificationsLinkData customerNotificationsLinkData, View view) {
            CustomerNotificationBannerVM customerNotificationBannerVM = customerNotificationBanner.viewModel;
            UISPrimeData.PageIdentity pageIdentity = null;
            if (customerNotificationBannerVM == null) {
                Intrinsics.m123828w("viewModel");
                customerNotificationBannerVM = null;
            }
            customerNotificationBannerVM.fetchPopupCustomerNotification();
            CustomerNotificationTracking customerNotificationTracking = customerNotificationBanner.customerNotificationTracking;
            if (customerNotificationTracking == null) {
                Intrinsics.m123828w("customerNotificationTracking");
                customerNotificationTracking = null;
            }
            UISPrimeData.PageIdentity pageIdentity2 = customerNotificationBanner.pageIdentity;
            if (pageIdentity2 == null) {
                Intrinsics.m123828w(CarConstants.KEY_PAGE_IDENTITY);
            } else {
                pageIdentity = pageIdentity2;
            }
            customerNotificationTracking.trackClick(i14, customerNotificationsLinkData, pageIdentity);
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(Unit unit) {
            CustomerNotificationBannerVM customerNotificationBannerVM = CustomerNotificationBanner.this.viewModel;
            UISPrimeData.PageIdentity pageIdentity = null;
            if (customerNotificationBannerVM == null) {
                Intrinsics.m123828w("viewModel");
                customerNotificationBannerVM = null;
            }
            CustomerNotificationsData customerNotificationsData = customerNotificationBannerVM.getCustomerNotificationsData();
            String body = customerNotificationsData != null ? customerNotificationsData.getBody() : null;
            if (body == null || body.length() <= 0) {
                CustomerNotificationBanner.this.setVisibility(8);
                return;
            }
            CustomerNotificationBanner.this.setHeading(customerNotificationsData.getHeading());
            CustomerNotificationBanner.this.setBody(customerNotificationsData.getBody());
            List<CustomerNotificationsLinkData> links = customerNotificationsData.getLinks();
            if (links != null) {
                final CustomerNotificationBanner customerNotificationBanner = CustomerNotificationBanner.this;
                final int i14 = 0;
                for (T t14 : links) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        C41063f.m123537x();
                    }
                    final CustomerNotificationsLinkData customerNotificationsLinkData = (CustomerNotificationsLinkData) t14;
                    if (i14 == 0) {
                        customerNotificationBanner.setBottomLink(customerNotificationsLinkData.getText());
                        if (Intrinsics.m123810e(customerNotificationsLinkData.getId(), LinkId.POPUP.getString())) {
                            customerNotificationBanner.setBottomLinkClickListener(new View.OnClickListener() { // from class: com.expedia.flights.rateDetails.cutomerNotificationBanner.b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    CustomerNotificationBanner.C146951.accept$lambda$1$lambda$0(customerNotificationBanner, i14, customerNotificationsLinkData, view);
                                }
                            });
                        } else {
                            customerNotificationBanner.setBottomLinkClickListener(customerNotificationBanner.getLinkClickListener(i14, customerNotificationsLinkData));
                        }
                    } else if (i14 == 1) {
                        customerNotificationBanner.setBottomLinkSecondary(customerNotificationsLinkData.getText());
                        customerNotificationBanner.setBottomLinkSecondaryClickListener(customerNotificationBanner.getLinkClickListener(i14, customerNotificationsLinkData));
                    }
                    i14 = i15;
                }
            }
            CustomerNotificationTracking customerNotificationTracking = CustomerNotificationBanner.this.customerNotificationTracking;
            if (customerNotificationTracking == null) {
                Intrinsics.m123828w("customerNotificationTracking");
                customerNotificationTracking = null;
            }
            UISPrimeData.PageIdentity pageIdentity2 = CustomerNotificationBanner.this.pageIdentity;
            if (pageIdentity2 == null) {
                Intrinsics.m123828w(CarConstants.KEY_PAGE_IDENTITY);
            } else {
                pageIdentity = pageIdentity2;
            }
            customerNotificationTracking.trackImpression(customerNotificationsData, pageIdentity);
            CustomerNotificationBanner.this.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomerNotificationBanner(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View.OnClickListener getLinkClickListener(final int index, final CustomerNotificationsLinkData link) {
        return new View.OnClickListener() { // from class: com.expedia.flights.rateDetails.cutomerNotificationBanner.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerNotificationBanner.getLinkClickListener$lambda$0(this.f52046d, index, link, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLinkClickListener$lambda$0(CustomerNotificationBanner customerNotificationBanner, int i14, CustomerNotificationsLinkData customerNotificationsLinkData, View view) {
        CustomerNotificationTracking customerNotificationTracking = customerNotificationBanner.customerNotificationTracking;
        Function1<String, ChromeTabsHelper> function1 = null;
        if (customerNotificationTracking == null) {
            Intrinsics.m123828w("customerNotificationTracking");
            customerNotificationTracking = null;
        }
        UISPrimeData.PageIdentity pageIdentity = customerNotificationBanner.pageIdentity;
        if (pageIdentity == null) {
            Intrinsics.m123828w(CarConstants.KEY_PAGE_IDENTITY);
            pageIdentity = null;
        }
        customerNotificationTracking.trackClick(i14, customerNotificationsLinkData, pageIdentity);
        Function1<String, ChromeTabsHelper> function12 = customerNotificationBanner.chromeTabsHelper;
        if (function12 == null) {
            Intrinsics.m123828w("chromeTabsHelper");
        } else {
            function1 = function12;
        }
        String url = customerNotificationsLinkData.getUrl();
        if (url == null) {
            url = "";
        }
        ChromeTabsHelper chromeTabsHelperInvoke = function1.invoke(url);
        Context context = customerNotificationBanner.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        chromeTabsHelperInvoke.showInfoInChromeTab(context);
    }

    private final void setupBanner() {
        CustomerNotificationBannerVM customerNotificationBannerVM = this.viewModel;
        CustomerNotificationBannerVM customerNotificationBannerVM2 = null;
        if (customerNotificationBannerVM == null) {
            Intrinsics.m123828w("viewModel");
            customerNotificationBannerVM = null;
        }
        InterfaceC83962c interfaceC83962cSubscribe = customerNotificationBannerVM.getFlightsRateDetailsResponseReceived().subscribe(new C146951());
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        CustomerNotificationBannerVM customerNotificationBannerVM3 = this.viewModel;
        if (customerNotificationBannerVM3 == null) {
            Intrinsics.m123828w("viewModel");
            customerNotificationBannerVM3 = null;
        }
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, customerNotificationBannerVM3.getCompositeDisposable());
        CustomerNotificationBannerVM customerNotificationBannerVM4 = this.viewModel;
        if (customerNotificationBannerVM4 == null) {
            Intrinsics.m123828w("viewModel");
            customerNotificationBannerVM4 = null;
        }
        InterfaceC83962c interfaceC83962cSubscribe2 = customerNotificationBannerVM4.getNotificationPartsJsonSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBanner.setupBanner.2
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                NotificationsPopupActivityUtil notificationsPopupActivityUtil = NotificationsPopupActivityUtil.INSTANCE;
                Intrinsics.m123812g(str);
                Context context = CustomerNotificationBanner.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                notificationsPopupActivityUtil.launchActivity(str, context);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        CustomerNotificationBannerVM customerNotificationBannerVM5 = this.viewModel;
        if (customerNotificationBannerVM5 == null) {
            Intrinsics.m123828w("viewModel");
        } else {
            customerNotificationBannerVM2 = customerNotificationBannerVM5;
        }
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, customerNotificationBannerVM2.getCompositeDisposable());
    }

    public final void disposeSubscriptions() {
        CustomerNotificationBannerVM customerNotificationBannerVM = this.viewModel;
        if (customerNotificationBannerVM == null) {
            Intrinsics.m123828w("viewModel");
            customerNotificationBannerVM = null;
        }
        customerNotificationBannerVM.getCompositeDisposable().dispose();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setup(@NotNull CustomerNotificationBannerVM viewModel, @NotNull Function1<? super String, ChromeTabsHelper> chromeTabsHelper, @NotNull CustomerNotificationTracking customerNotificationTracking, @NotNull UISPrimeData.PageIdentity pageIdentity) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(chromeTabsHelper, "chromeTabsHelper");
        Intrinsics.checkNotNullParameter(customerNotificationTracking, "customerNotificationTracking");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        this.viewModel = viewModel;
        this.chromeTabsHelper = chromeTabsHelper;
        this.customerNotificationTracking = customerNotificationTracking;
        this.pageIdentity = pageIdentity;
        setupBanner();
    }

    @JvmSuppressWildcards
    private static /* synthetic */ void getChromeTabsHelper$annotations() {
    }
}
