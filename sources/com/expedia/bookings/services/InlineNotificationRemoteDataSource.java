package com.expedia.bookings.services;

import aw3.InterfaceC5604i;
import com.expedia.bookings.data.sdui.SDUICustomerNotificationContext;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import ma.C46469e;
import md0.af2;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p809zf.InlineNotificationQuery;

/* compiled from: InlineNotificationRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JG\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/services/InlineNotificationRemoteDataSource;", "", "Lmd0/zl2;", CarConstants.KEY_FUNNEL_LOCATION, "Lmd0/xx1;", "lob", "Lmd0/af2;", "notificationLocation", "Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;", "context", "", "optionalPageID", "Law3/i;", "Lma/e;", "Lzf/a$b;", "inlineNotification", "(Lmd0/zl2;Lmd0/xx1;Lmd0/af2;Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;Ljava/lang/String;)Law3/i;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface InlineNotificationRemoteDataSource {
    @NotNull
    InterfaceC5604i<C46469e<InlineNotificationQuery.Data>> inlineNotification(@NotNull zl2 funnelLocation, @NotNull xx1 lob, @NotNull af2 notificationLocation, SDUICustomerNotificationContext context, String optionalPageID);
}
