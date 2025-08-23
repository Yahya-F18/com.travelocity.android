package com.expedia.flights.results.recyclerView.viewHolders;

import android.content.Context;
import android.view.View;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.android.design.component.UDSBanner;
import com.expedia.bookings.androidcommon.banner.notificationsPopup.LinkId;
import com.expedia.bookings.androidcommon.banner.notificationsPopup.NotificationsPopupActivityUtil;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsLinkData;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: FlightsCustomerNotificationViewHolder.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J \u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006$"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsCustomerNotificationViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "root", "Lcom/expedia/android/design/component/UDSBanner;", "chromeTabsHelper", "Lkotlin/Function1;", "", "Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;", "customerNotificationTracking", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "<init>", "(Lcom/expedia/android/design/component/UDSBanner;Lkotlin/jvm/functions/Function1;Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;)V", "getRoot", "()Lcom/expedia/android/design/component/UDSBanner;", "<set-?>", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightCustomerNotificationManager;", "manager", "getManager", "()Lcom/expedia/flights/results/recyclerView/viewHolders/FlightCustomerNotificationManager;", "setManager", "(Lcom/expedia/flights/results/recyclerView/viewHolders/FlightCustomerNotificationManager;)V", "manager$delegate", "Lkotlin/properties/ReadWriteProperty;", "bind", "", "data", "", "setLinkAction", "view", "Landroid/view/View;", "link", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsLinkData;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsCustomerNotificationViewHolder extends FlightsResultsViewHolder {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(FlightsCustomerNotificationViewHolder.class, "manager", "getManager()Lcom/expedia/flights/results/recyclerView/viewHolders/FlightCustomerNotificationManager;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final Function1<String, ChromeTabsHelper> chromeTabsHelper;

    @NotNull
    private final CustomerNotificationTracking customerNotificationTracking;

    /* renamed from: manager$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty manager;

    @NotNull
    private final UISPrimeData.PageIdentity pageIdentity;

    @NotNull
    private final UDSBanner root;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlightsCustomerNotificationViewHolder(@NotNull UDSBanner root, @NotNull Function1<? super String, ChromeTabsHelper> chromeTabsHelper, @NotNull CustomerNotificationTracking customerNotificationTracking, @NotNull UISPrimeData.PageIdentity pageIdentity) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(chromeTabsHelper, "chromeTabsHelper");
        Intrinsics.checkNotNullParameter(customerNotificationTracking, "customerNotificationTracking");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        this.root = root;
        this.chromeTabsHelper = chromeTabsHelper;
        this.customerNotificationTracking = customerNotificationTracking;
        this.pageIdentity = pageIdentity;
        this.manager = new NotNullObservableProperty<FlightCustomerNotificationManager>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsCustomerNotificationViewHolder$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(FlightCustomerNotificationManager newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                C78332b<String> notificationPartsJsonSubject = newValue.getNotificationPartsJsonSubject();
                final FlightsCustomerNotificationViewHolder flightsCustomerNotificationViewHolder = this.this$0;
                notificationPartsJsonSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsCustomerNotificationViewHolder$manager$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        NotificationsPopupActivityUtil notificationsPopupActivityUtil = NotificationsPopupActivityUtil.INSTANCE;
                        Intrinsics.m123812g(str);
                        Context context = flightsCustomerNotificationViewHolder.getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        notificationsPopupActivityUtil.launchActivity(str, context);
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$3$lambda$1(FlightsCustomerNotificationViewHolder flightsCustomerNotificationViewHolder, CustomerNotificationsLinkData customerNotificationsLinkData, int i14, View view) {
        Intrinsics.m123812g(view);
        flightsCustomerNotificationViewHolder.setLinkAction(view, customerNotificationsLinkData, i14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$3$lambda$2(FlightsCustomerNotificationViewHolder flightsCustomerNotificationViewHolder, CustomerNotificationsLinkData customerNotificationsLinkData, int i14, View view) {
        Intrinsics.m123812g(view);
        flightsCustomerNotificationViewHolder.setLinkAction(view, customerNotificationsLinkData, i14);
    }

    private final void setLinkAction(View view, CustomerNotificationsLinkData link, int index) {
        if (Intrinsics.m123810e(link.getId(), LinkId.POPUP.getString())) {
            getManager().fetchPopupCustomerNotification();
        } else {
            Function1<String, ChromeTabsHelper> function1 = this.chromeTabsHelper;
            String url = link.getUrl();
            if (url == null) {
                url = "";
            }
            ChromeTabsHelper chromeTabsHelperInvoke = function1.invoke(url);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            chromeTabsHelperInvoke.showInfoInChromeTab(context);
        }
        this.customerNotificationTracking.trackClick(index, link, this.pageIdentity);
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!(data instanceof CustomerNotificationsData)) {
            this.root.setVisibility(8);
            return;
        }
        CustomerNotificationsData customerNotificationsData = (CustomerNotificationsData) data;
        this.root.setHeading(customerNotificationsData.getHeading());
        this.root.setBody(customerNotificationsData.getBody());
        List<CustomerNotificationsLinkData> links = customerNotificationsData.getLinks();
        if (links != null) {
            final int i14 = 0;
            for (Object obj : links) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                final CustomerNotificationsLinkData customerNotificationsLinkData = (CustomerNotificationsLinkData) obj;
                if (i14 == 0) {
                    this.root.setBottomLink(customerNotificationsLinkData.getText());
                    this.root.setBottomLinkClickListener(new View.OnClickListener() { // from class: com.expedia.flights.results.recyclerView.viewHolders.o
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            FlightsCustomerNotificationViewHolder.bind$lambda$3$lambda$1(this.f52300d, customerNotificationsLinkData, i14, view);
                        }
                    });
                } else if (i14 == 1) {
                    this.root.setBottomLinkSecondary(customerNotificationsLinkData.getText());
                    this.root.setBottomLinkSecondaryClickListener(new View.OnClickListener() { // from class: com.expedia.flights.results.recyclerView.viewHolders.p
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            FlightsCustomerNotificationViewHolder.bind$lambda$3$lambda$2(this.f52306d, customerNotificationsLinkData, i14, view);
                        }
                    });
                }
                i14 = i15;
            }
        }
    }

    @NotNull
    public final FlightCustomerNotificationManager getManager() {
        return (FlightCustomerNotificationManager) this.manager.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final UDSBanner getRoot() {
        return this.root;
    }

    public final void setManager(@NotNull FlightCustomerNotificationManager flightCustomerNotificationManager) {
        Intrinsics.checkNotNullParameter(flightCustomerNotificationManager, "<set-?>");
        this.manager.setValue(this, $$delegatedProperties[0], flightCustomerNotificationManager);
    }
}
