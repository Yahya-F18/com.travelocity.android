package com.expedia.flights.network.customerNotifications;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p809zf.InlineNotificationQuery;
import ws3.AbstractC80849q;

/* compiled from: FlightsCustomerNotificationsRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JG\u0010\u0011\u001a\u001e\u0012\u001a\u0012\u0018\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\r2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsRepositoryImpl;", "Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsRepository;", "Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsNetworkDataSource;", "networkDataSource", "<init>", "(Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsNetworkDataSource;)V", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lzf/a;", "query", "", "pageHeader", "Lws3/q;", "Lkotlin/Pair;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "customerNotifications", "(ILzf/a;Ljava/lang/String;)Lws3/q;", "Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsNetworkDataSource;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsCustomerNotificationsRepositoryImpl implements FlightsCustomerNotificationsRepository {
    public static final int $stable = 8;

    @NotNull
    private final FlightsCustomerNotificationsNetworkDataSource networkDataSource;

    public FlightsCustomerNotificationsRepositoryImpl(@NotNull FlightsCustomerNotificationsNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    @Override // com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsRepository
    @NotNull
    public AbstractC80849q<Pair<Integer, EGResult<CustomerNotificationsData>>> customerNotifications(int legNumber, @NotNull InlineNotificationQuery query, @NotNull String pageHeader) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(pageHeader, "pageHeader");
        return this.networkDataSource.customerNotifications(legNumber, query, pageHeader);
    }
}
