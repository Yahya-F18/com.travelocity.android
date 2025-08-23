package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIFloatingActionButton;
import com.expedia.bookings.data.sdui.SDUIFloatingActionButtonFactory;
import com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams;
import com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParamsFactory;
import com.expedia.bookings.data.sdui.SDUIPageInfoFactory;
import com.expedia.bookings.data.sdui.SDUIPageLoadAnalyticsFactory;
import com.expedia.bookings.data.sdui.SDUIToast;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xz3;
import org.jetbrains.annotations.NotNull;
import s30.TripsCustomerNotificationQueryParameters;
import s30.TripsToast;
import s30.TripsView;
import s30.TripsViewHeader;

/* compiled from: SDUITripsViewFactory.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElementAndContainerFactory;", "elementAndContainerFactory", "Lcom/expedia/bookings/data/sdui/SDUIFloatingActionButtonFactory;", "fabFactory", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParamsFactory;", "customerNotificationQueryParamFactory", "Lcom/expedia/bookings/data/sdui/SDUIPageLoadAnalyticsFactory;", "pageLoadAnalyticsExecutorsProvider", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsHeaderFactory;", "headerFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchOperationFactory;", "prefetchOperationFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;", "toastFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewSideEffectFactory;", "tripsSideEffectFactory", "Lcom/expedia/bookings/data/sdui/SDUIPageInfoFactory;", "pageInfoFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElementAndContainerFactory;Lcom/expedia/bookings/data/sdui/SDUIFloatingActionButtonFactory;Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParamsFactory;Lcom/expedia/bookings/data/sdui/SDUIPageLoadAnalyticsFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsHeaderFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchOperationFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewSideEffectFactory;Lcom/expedia/bookings/data/sdui/SDUIPageInfoFactory;)V", "Ls30/ip;", "apiTripsView", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "create", "(Ls30/ip;Ljava/util/Map;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElementAndContainerFactory;", "Lcom/expedia/bookings/data/sdui/SDUIFloatingActionButtonFactory;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParamsFactory;", "Lcom/expedia/bookings/data/sdui/SDUIPageLoadAnalyticsFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsHeaderFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchOperationFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewSideEffectFactory;", "Lcom/expedia/bookings/data/sdui/SDUIPageInfoFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsViewFactoryImpl implements SDUITripsViewFactory {

    @NotNull
    private final SDUIInlineNotificationQueryParamsFactory customerNotificationQueryParamFactory;

    @NotNull
    private final SDUITripsComposableElementAndContainerFactory elementAndContainerFactory;

    @NotNull
    private final SDUIFloatingActionButtonFactory fabFactory;

    @NotNull
    private final SDUITripsHeaderFactory headerFactory;

    @NotNull
    private final SDUIPageInfoFactory pageInfoFactory;

    @NotNull
    private final SDUIPageLoadAnalyticsFactory pageLoadAnalyticsExecutorsProvider;

    @NotNull
    private final SDUITripsPrefetchOperationFactory prefetchOperationFactory;

    @NotNull
    private final SDUITripsToastFactory toastFactory;

    @NotNull
    private final SDUITripsViewSideEffectFactory tripsSideEffectFactory;

    public SDUITripsViewFactoryImpl(@NotNull SDUITripsComposableElementAndContainerFactory elementAndContainerFactory, @NotNull SDUIFloatingActionButtonFactory fabFactory, @NotNull SDUIInlineNotificationQueryParamsFactory customerNotificationQueryParamFactory, @NotNull SDUIPageLoadAnalyticsFactory pageLoadAnalyticsExecutorsProvider, @NotNull SDUITripsHeaderFactory headerFactory, @NotNull SDUITripsPrefetchOperationFactory prefetchOperationFactory, @NotNull SDUITripsToastFactory toastFactory, @NotNull SDUITripsViewSideEffectFactory tripsSideEffectFactory, @NotNull SDUIPageInfoFactory pageInfoFactory) {
        Intrinsics.checkNotNullParameter(elementAndContainerFactory, "elementAndContainerFactory");
        Intrinsics.checkNotNullParameter(fabFactory, "fabFactory");
        Intrinsics.checkNotNullParameter(customerNotificationQueryParamFactory, "customerNotificationQueryParamFactory");
        Intrinsics.checkNotNullParameter(pageLoadAnalyticsExecutorsProvider, "pageLoadAnalyticsExecutorsProvider");
        Intrinsics.checkNotNullParameter(headerFactory, "headerFactory");
        Intrinsics.checkNotNullParameter(prefetchOperationFactory, "prefetchOperationFactory");
        Intrinsics.checkNotNullParameter(toastFactory, "toastFactory");
        Intrinsics.checkNotNullParameter(tripsSideEffectFactory, "tripsSideEffectFactory");
        Intrinsics.checkNotNullParameter(pageInfoFactory, "pageInfoFactory");
        this.elementAndContainerFactory = elementAndContainerFactory;
        this.fabFactory = fabFactory;
        this.customerNotificationQueryParamFactory = customerNotificationQueryParamFactory;
        this.pageLoadAnalyticsExecutorsProvider = pageLoadAnalyticsExecutorsProvider;
        this.headerFactory = headerFactory;
        this.prefetchOperationFactory = prefetchOperationFactory;
        this.toastFactory = toastFactory;
        this.tripsSideEffectFactory = tripsSideEffectFactory;
        this.pageInfoFactory = pageInfoFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory
    @NotNull
    public SDUITripsView create(@NotNull TripsView apiTripsView, Map<String, ? extends Object> extensions) {
        ArrayList arrayList;
        ArrayList arrayList2;
        TripsToast tripsToast;
        TripsCustomerNotificationQueryParameters tripsCustomerNotificationQueryParameters;
        TripsCustomerNotificationQueryParameters tripsCustomerNotificationQueryParameters2;
        TripsViewHeader tripsViewHeader;
        Intrinsics.checkNotNullParameter(apiTripsView, "apiTripsView");
        List<TripsView.Element> listM211534c = apiTripsView.m211534c();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it = listM211534c.iterator();
        while (it.hasNext()) {
            SDUITripsComposableElement sDUITripsComposableElementCreate = this.elementAndContainerFactory.create(((TripsView.Element) it.next()).getTripsComposableElementOrContainer());
            if (sDUITripsComposableElementCreate != null) {
                arrayList3.add(sDUITripsComposableElementCreate);
            }
        }
        TripsView.Header header = apiTripsView.getHeader();
        ArrayList arrayList4 = null;
        SDUITripsViewHeader sDUITripsViewHeaderCreate = (header == null || (tripsViewHeader = header.getTripsViewHeader()) == null) ? null : this.headerFactory.create(tripsViewHeader);
        List<TripsView.TripFloatingActionButton> listM211540i = apiTripsView.m211540i();
        if (listM211540i != null) {
            arrayList = new ArrayList();
            Iterator<T> it4 = listM211540i.iterator();
            while (it4.hasNext()) {
                SDUIFloatingActionButton sDUIFloatingActionButtonCreate = this.fabFactory.create((TripsView.TripFloatingActionButton) it4.next());
                if (sDUIFloatingActionButtonCreate != null) {
                    arrayList.add(sDUIFloatingActionButtonCreate);
                }
            }
        } else {
            arrayList = null;
        }
        TripsView.CustomerNotifications customerNotifications = apiTripsView.getCustomerNotifications();
        SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParamsCreate = (customerNotifications == null || (tripsCustomerNotificationQueryParameters2 = customerNotifications.getTripsCustomerNotificationQueryParameters()) == null) ? null : this.customerNotificationQueryParamFactory.create(tripsCustomerNotificationQueryParameters2);
        TripsView.CustomerNotificationBanner customerNotificationBanner = apiTripsView.getCustomerNotificationBanner();
        SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParamsCreate2 = (customerNotificationBanner == null || (tripsCustomerNotificationQueryParameters = customerNotificationBanner.getTripsCustomerNotificationQueryParameters()) == null) ? null : this.customerNotificationQueryParamFactory.create(tripsCustomerNotificationQueryParameters);
        List<TripsView.PrefetchOperation> listM211537f = apiTripsView.m211537f();
        if (listM211537f != null) {
            arrayList2 = new ArrayList();
            Iterator<T> it5 = listM211537f.iterator();
            while (it5.hasNext()) {
                SDUITripsPrefetchOperation sDUITripsPrefetchOperationCreate = this.prefetchOperationFactory.create(((TripsView.PrefetchOperation) it5.next()).getTripsPrefetchOperation());
                if (sDUITripsPrefetchOperationCreate != null) {
                    arrayList2.add(sDUITripsPrefetchOperationCreate);
                }
            }
        } else {
            arrayList2 = null;
        }
        xz3 status = apiTripsView.getStatus();
        SDUITripsResponseStatus sDUITripsResponseStatus = status != null ? SDUITripsResponseStatusKt.toSDUITripsResponseStatus(status) : null;
        TripsView.Toast toast = apiTripsView.getToast();
        SDUIToast sDUIToastCreate = (toast == null || (tripsToast = toast.getTripsToast()) == null) ? null : this.toastFactory.create(tripsToast);
        List<TripsView.TripsSideEffect> listM211541j = apiTripsView.m211541j();
        if (listM211541j != null) {
            List<TripsView.TripsSideEffect> list = listM211541j;
            SDUITripsViewSideEffectFactory sDUITripsViewSideEffectFactory = this.tripsSideEffectFactory;
            arrayList4 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it6 = list.iterator();
            while (it6.hasNext()) {
                arrayList4.add(sDUITripsViewSideEffectFactory.create((TripsView.TripsSideEffect) it6.next()));
            }
        }
        return new SDUITripsView(arrayList3, sDUITripsViewHeaderCreate, arrayList, sDUIInlineNotificationQueryParamsCreate, sDUIInlineNotificationQueryParamsCreate2, arrayList2, sDUITripsResponseStatus, arrayList4, sDUIToastCreate, this.pageInfoFactory.getSDUIPageInfo(extensions), this.pageLoadAnalyticsExecutorsProvider.getCreationTimestamp(extensions));
    }
}
