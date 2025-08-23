package com.expedia.flights.shared.customerNotifications.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.shared.customerNotifications.Analytics;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsLinkData;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTrackingImpl;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomerNotificationTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u001a\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, m122960d2 = {"Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTrackingImpl;", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "parentViewProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "extensionProvider", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)V", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "", "getExtensions", "()Ljava/util/Map;", "extensions$delegate", "Lkotlin/Lazy;", "parentView", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "getParentView", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView$delegate", "trackClick", "", "clickedLink", "", "customerNotificationsLinkData", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsLinkData;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "trackImpression", "customerNotificationsData", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CustomerNotificationTrackingImpl implements CustomerNotificationTracking {
    public static final int $stable = 8;

    @NotNull
    private final ExtensionProvider extensionProvider;

    /* renamed from: extensions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy extensions;

    /* renamed from: parentView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parentView;

    @NotNull
    private final ParentViewProvider parentViewProvider;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    public CustomerNotificationTrackingImpl(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        this.uisPrimeTracking = uisPrimeTracking;
        this.parentViewProvider = parentViewProvider;
        this.extensionProvider = extensionProvider;
        this.extensions = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: q73.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CustomerNotificationTrackingImpl.extensions_delegate$lambda$0(this.f246901d);
            }
        });
        this.parentView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: q73.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CustomerNotificationTrackingImpl.parentView_delegate$lambda$1(this.f246902d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map extensions_delegate$lambda$0(CustomerNotificationTrackingImpl customerNotificationTrackingImpl) {
        return customerNotificationTrackingImpl.extensionProvider.getExtension(Component.CustomerNotification.INSTANCE);
    }

    private final Map<String, Object> getExtensions() {
        return (Map) this.extensions.getValue();
    }

    private final UISPrimeData.ParentView getParentView() {
        return (UISPrimeData.ParentView) this.parentView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.ParentView parentView_delegate$lambda$1(CustomerNotificationTrackingImpl customerNotificationTrackingImpl) {
        return customerNotificationTrackingImpl.parentViewProvider.getParentView(customerNotificationTrackingImpl.getExtensions());
    }

    @Override // com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking
    public void trackClick(int clickedLink, CustomerNotificationsLinkData customerNotificationsLinkData, @NotNull UISPrimeData.PageIdentity pageIdentity) {
        ArrayList arrayList;
        List<Analytics> actions;
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        if (customerNotificationsLinkData == null || (actions = customerNotificationsLinkData.getActions()) == null) {
            arrayList = null;
        } else {
            List<Analytics> list = actions;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (Analytics analytics : list) {
                String referrerId = analytics.getReferrerId();
                String description = analytics.getDescription();
                if (description == null) {
                    description = "";
                }
                arrayList.add(new Pair(referrerId, description));
            }
        }
        if (arrayList != null) {
            this.uisPrimeTracking.trackReferrer(arrayList, pageIdentity, getParentView(), EventType.Click.INSTANCE);
        }
    }

    @Override // com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking
    public void trackImpression(CustomerNotificationsData customerNotificationsData, @NotNull UISPrimeData.PageIdentity pageIdentity) {
        ArrayList arrayList;
        List<Analytics> revealActions;
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        if (customerNotificationsData == null || (revealActions = customerNotificationsData.getRevealActions()) == null) {
            arrayList = null;
        } else {
            List<Analytics> list = revealActions;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (Analytics analytics : list) {
                String referrerId = analytics.getReferrerId();
                String description = analytics.getDescription();
                if (description == null) {
                    description = "";
                }
                arrayList.add(new Pair(referrerId, description));
            }
        }
        if (arrayList != null) {
            this.uisPrimeTracking.trackReferrer(arrayList, pageIdentity, getParentView(), EventType.Impression.INSTANCE);
        }
    }
}
