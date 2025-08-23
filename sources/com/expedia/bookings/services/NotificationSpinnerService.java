package com.expedia.bookings.services;

import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import ma.C46469e;
import md0.NotificationOptionalContextInput;
import md0.af2;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p809zf.InlineNotificationQuery;
import ws3.AbstractC80849q;

/* compiled from: NotificationSpinnerService.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J=\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/services/NotificationSpinnerService;", "", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/zl2;", "pageLocation", "Lmd0/ef2;", "optionalExpectation", "Lmd0/af2;", "notificationLocation", "Lws3/q;", "Lma/e;", "Lzf/a$b;", "inlineNotification", "(Lmd0/xx1;Lmd0/zl2;Lmd0/ef2;Lmd0/af2;)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface NotificationSpinnerService {

    /* compiled from: NotificationSpinnerService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC80849q inlineNotification$default(NotificationSpinnerService notificationSpinnerService, xx1 xx1Var, zl2 zl2Var, NotificationOptionalContextInput notificationOptionalContextInput, af2 af2Var, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inlineNotification");
            }
            if ((i14 & 8) != 0) {
                af2Var = af2.f187794g;
            }
            return notificationSpinnerService.inlineNotification(xx1Var, zl2Var, notificationOptionalContextInput, af2Var);
        }
    }

    @NotNull
    AbstractC80849q<C46469e<InlineNotificationQuery.Data>> inlineNotification(@NotNull xx1 lineOfBusiness, @NotNull zl2 pageLocation, @NotNull NotificationOptionalContextInput optionalExpectation, @NotNull af2 notificationLocation);
}
