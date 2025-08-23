package com.expedia.flights.network.customerNotifications;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import p809zf.InlineNotificationQuery;
import ws3.AbstractC80849q;

/* compiled from: FlightsCustomerNotificationsRepository.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JG\u0010\r\u001a\u001e\u0012\u001a\u0012\u0018\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\t2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsRepository;", "", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lzf/a;", "query", "", "pageHeader", "Lws3/q;", "Lkotlin/Pair;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "customerNotifications", "(ILzf/a;Ljava/lang/String;)Lws3/q;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsCustomerNotificationsRepository {
    @NotNull
    AbstractC80849q<Pair<Integer, EGResult<CustomerNotificationsData>>> customerNotifications(int legNumber, @NotNull InlineNotificationQuery query, @NotNull String pageHeader);
}
