package com.expedia.bookings.sharedui;

import android.content.Context;
import bb.InterfaceC6282a;
import com.expedia.bookings.data.pos.PointOfSale;
import com.expedia.bookings.interceptors.Apollo4OperationHeaderInterceptor;
import com.expedia.bookings.interceptors.FirebasePerformanceInterceptor;
import com.expedia.bookings.interceptors.OfflineRequestHeaderApolloInterceptor;
import com.expedia.bookings.interceptors.PerformanceTrackerApolloInterceptor;
import com.expedia.bookings.interceptors.TrustWidgetPayloadInterceptor;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.flights.postAncillaryBooking.PostPurchaseXPageIDInterceptor;
import com.expedia.interceptors.ShoppingLobInterceptor;
import com.expedia.packages.psr.common.interceptors.PackagesNetworkLoggingInterceptor;
import com.expedia.packages.psr.common.interceptors.PackagesXPageIDInterceptor;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ok0.C57832a;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74570b;

/* compiled from: SharedUIApolloInterceptorsProvider.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001Ba\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010&R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010'R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/sharedui/SharedUIApolloInterceptorsProvider;", "Ltz2/b;", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/interceptors/Apollo4OperationHeaderInterceptor;", "apollo4OperationHeaderInterceptor", "Lcom/expedia/bookings/interceptors/FirebasePerformanceInterceptor;", "firebasePerformanceInterceptor", "Lcom/expedia/packages/psr/common/interceptors/PackagesXPageIDInterceptor;", "packagesXPageIDInterceptor", "Lcom/expedia/flights/postAncillaryBooking/PostPurchaseXPageIDInterceptor;", "postPurchaseXPageIDInterceptor", "Lcom/expedia/bookings/interceptors/PerformanceTrackerApolloInterceptor;", "performanceTrackerApolloInterceptor", "Lcom/expedia/packages/psr/common/interceptors/PackagesNetworkLoggingInterceptor;", "packagesNetworkLoggingInterceptor", "Lcom/expedia/bookings/interceptors/OfflineRequestHeaderApolloInterceptor;", "offlineRequestHeaderApolloInterceptor", "Lcom/expedia/interceptors/ShoppingLobInterceptor;", "shoppingLobInterceptor", "Lok0/a;", "checkoutHeaderInterceptor", "Lcom/expedia/bookings/interceptors/TrustWidgetPayloadInterceptor;", "trustWidgetPayloadInterceptor", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/interceptors/Apollo4OperationHeaderInterceptor;Lcom/expedia/bookings/interceptors/FirebasePerformanceInterceptor;Lcom/expedia/packages/psr/common/interceptors/PackagesXPageIDInterceptor;Lcom/expedia/flights/postAncillaryBooking/PostPurchaseXPageIDInterceptor;Lcom/expedia/bookings/interceptors/PerformanceTrackerApolloInterceptor;Lcom/expedia/packages/psr/common/interceptors/PackagesNetworkLoggingInterceptor;Lcom/expedia/bookings/interceptors/OfflineRequestHeaderApolloInterceptor;Lcom/expedia/interceptors/ShoppingLobInterceptor;Lok0/a;Lcom/expedia/bookings/interceptors/TrustWidgetPayloadInterceptor;)V", "", "Lbb/a;", "getInterceptors", "()Ljava/util/List;", "Landroid/content/Context;", "Lcom/expedia/bookings/interceptors/Apollo4OperationHeaderInterceptor;", "Lcom/expedia/bookings/interceptors/FirebasePerformanceInterceptor;", "Lcom/expedia/packages/psr/common/interceptors/PackagesXPageIDInterceptor;", "Lcom/expedia/flights/postAncillaryBooking/PostPurchaseXPageIDInterceptor;", "Lcom/expedia/bookings/interceptors/PerformanceTrackerApolloInterceptor;", "Lcom/expedia/packages/psr/common/interceptors/PackagesNetworkLoggingInterceptor;", "Lcom/expedia/bookings/interceptors/OfflineRequestHeaderApolloInterceptor;", "Lcom/expedia/interceptors/ShoppingLobInterceptor;", "Lok0/a;", "Lcom/expedia/bookings/interceptors/TrustWidgetPayloadInterceptor;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SharedUIApolloInterceptorsProvider implements InterfaceC74570b {
    public static final int $stable = 8;

    @NotNull
    private final Apollo4OperationHeaderInterceptor apollo4OperationHeaderInterceptor;

    @NotNull
    private final C57832a checkoutHeaderInterceptor;

    @NotNull
    private final Context context;

    @NotNull
    private final FirebasePerformanceInterceptor firebasePerformanceInterceptor;

    @NotNull
    private final OfflineRequestHeaderApolloInterceptor offlineRequestHeaderApolloInterceptor;

    @NotNull
    private final PackagesNetworkLoggingInterceptor packagesNetworkLoggingInterceptor;

    @NotNull
    private final PackagesXPageIDInterceptor packagesXPageIDInterceptor;

    @NotNull
    private final PerformanceTrackerApolloInterceptor performanceTrackerApolloInterceptor;

    @NotNull
    private final PostPurchaseXPageIDInterceptor postPurchaseXPageIDInterceptor;

    @NotNull
    private final ShoppingLobInterceptor shoppingLobInterceptor;

    @NotNull
    private final TrustWidgetPayloadInterceptor trustWidgetPayloadInterceptor;

    public SharedUIApolloInterceptorsProvider(@NotNull Context context, @NotNull Apollo4OperationHeaderInterceptor apollo4OperationHeaderInterceptor, @NotNull FirebasePerformanceInterceptor firebasePerformanceInterceptor, @NotNull PackagesXPageIDInterceptor packagesXPageIDInterceptor, @NotNull PostPurchaseXPageIDInterceptor postPurchaseXPageIDInterceptor, @NotNull PerformanceTrackerApolloInterceptor performanceTrackerApolloInterceptor, @NotNull PackagesNetworkLoggingInterceptor packagesNetworkLoggingInterceptor, @NotNull OfflineRequestHeaderApolloInterceptor offlineRequestHeaderApolloInterceptor, @NotNull ShoppingLobInterceptor shoppingLobInterceptor, @NotNull C57832a checkoutHeaderInterceptor, @NotNull TrustWidgetPayloadInterceptor trustWidgetPayloadInterceptor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apollo4OperationHeaderInterceptor, "apollo4OperationHeaderInterceptor");
        Intrinsics.checkNotNullParameter(firebasePerformanceInterceptor, "firebasePerformanceInterceptor");
        Intrinsics.checkNotNullParameter(packagesXPageIDInterceptor, "packagesXPageIDInterceptor");
        Intrinsics.checkNotNullParameter(postPurchaseXPageIDInterceptor, "postPurchaseXPageIDInterceptor");
        Intrinsics.checkNotNullParameter(performanceTrackerApolloInterceptor, "performanceTrackerApolloInterceptor");
        Intrinsics.checkNotNullParameter(packagesNetworkLoggingInterceptor, "packagesNetworkLoggingInterceptor");
        Intrinsics.checkNotNullParameter(offlineRequestHeaderApolloInterceptor, "offlineRequestHeaderApolloInterceptor");
        Intrinsics.checkNotNullParameter(shoppingLobInterceptor, "shoppingLobInterceptor");
        Intrinsics.checkNotNullParameter(checkoutHeaderInterceptor, "checkoutHeaderInterceptor");
        Intrinsics.checkNotNullParameter(trustWidgetPayloadInterceptor, "trustWidgetPayloadInterceptor");
        this.context = context;
        this.apollo4OperationHeaderInterceptor = apollo4OperationHeaderInterceptor;
        this.firebasePerformanceInterceptor = firebasePerformanceInterceptor;
        this.packagesXPageIDInterceptor = packagesXPageIDInterceptor;
        this.postPurchaseXPageIDInterceptor = postPurchaseXPageIDInterceptor;
        this.performanceTrackerApolloInterceptor = performanceTrackerApolloInterceptor;
        this.packagesNetworkLoggingInterceptor = packagesNetworkLoggingInterceptor;
        this.offlineRequestHeaderApolloInterceptor = offlineRequestHeaderApolloInterceptor;
        this.shoppingLobInterceptor = shoppingLobInterceptor;
        this.checkoutHeaderInterceptor = checkoutHeaderInterceptor;
        this.trustWidgetPayloadInterceptor = trustWidgetPayloadInterceptor;
    }

    @Override // tz2.InterfaceC74570b
    @NotNull
    public List<InterfaceC6282a> getInterceptors() {
        List listM123516c = C41062e.m123516c();
        listM123516c.add(this.apollo4OperationHeaderInterceptor);
        listM123516c.add(this.firebasePerformanceInterceptor);
        listM123516c.add(this.packagesXPageIDInterceptor);
        if (PointOfSale.getPointOfSale(this.context).supports(LineOfBusiness.FLIGHTS)) {
            listM123516c.add(this.postPurchaseXPageIDInterceptor);
        }
        listM123516c.add(this.performanceTrackerApolloInterceptor);
        listM123516c.add(this.packagesNetworkLoggingInterceptor);
        listM123516c.add(this.offlineRequestHeaderApolloInterceptor);
        listM123516c.add(this.shoppingLobInterceptor);
        listM123516c.add(this.checkoutHeaderInterceptor);
        listM123516c.add(this.trustWidgetPayloadInterceptor);
        return C41062e.m123514a(listM123516c);
    }
}
