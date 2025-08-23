package com.expedia.p125lx.common;

import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.DateRangeInput;
import md0.NotificationOptionalContextInput;
import md0.NotificationOptionalContextJourneyCriteriaInput;
import md0.NotificationOptionalContextJourneyCriteriaLocationInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: LXCustomerNotificationOptionalContextInputUtil.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/lx/common/LXCustomerNotificationOptionalContextInputUtil;", "", "<init>", "()V", "", "regionId", "Lorg/joda/time/LocalDate;", "startDate", "endDate", "Lmd0/ef2;", "getOptionalContextInput", "(Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Lmd0/ef2;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class LXCustomerNotificationOptionalContextInputUtil {
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final NotificationOptionalContextInput getOptionalContextInput(String regionId, @NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(new DateRangeInput(LocalDateGraphQLExtensionKt.toDateInput(endDate), LocalDateGraphQLExtensionKt.toDateInput(startDate)));
        AbstractC46506w0 abstractC46506w0 = null;
        AbstractC46506w0 abstractC46506w02 = null;
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(new NotificationOptionalContextJourneyCriteriaLocationInput(null, null, companion.m146519c(regionId), 3, null));
        AbstractC46506w0 abstractC46506w03 = null;
        AbstractC46506w0 abstractC46506w04 = null;
        AbstractC46506w0 abstractC46506w05 = null;
        AbstractC46506w0 abstractC46506w06 = null;
        AbstractC46506w0 abstractC46506w07 = null;
        return new NotificationOptionalContextInput(null, abstractC46506w03, null, null, abstractC46506w02, companion.m146519c(C41062e.m123518e(new NotificationOptionalContextJourneyCriteriaInput(abstractC46506w03, abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w02, null, abstractC46506w04, abstractC46506w05, abstractC46506w0, abstractC46506w06, 505, null))), abstractC46506w04, abstractC46506w05, abstractC46506w0, abstractC46506w06, null, 0 == true ? 1 : 0, abstractC46506w07, 8159, null);
    }
}
