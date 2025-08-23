package com.expedia.bookings.utils;

import kotlin.Metadata;
import kotlin.collections.C41062e;
import ma.AbstractC46506w0;
import md0.NotificationOptionalContextInput;
import md0.NotificationOptionalContextJourneyCriteriaInput;
import md0.NotificationOptionalContextJourneyCriteriaLocationInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationDataProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/utils/NotificationDataProvider;", "", "<init>", "()V", "", "regionId", "Lmd0/ef2;", "getNotificationOptionalContextInput", "(Ljava/lang/String;)Lmd0/ef2;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NotificationDataProvider {

    @NotNull
    public static final NotificationDataProvider INSTANCE = new NotificationDataProvider();

    private NotificationDataProvider() {
    }

    @NotNull
    public final NotificationOptionalContextInput getNotificationOptionalContextInput(String regionId) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new NotificationOptionalContextInput(null, null, null, null, null, companion.m146519c(C41062e.m123518e(new NotificationOptionalContextJourneyCriteriaInput(null, null, companion.m146519c(new NotificationOptionalContextJourneyCriteriaLocationInput(null, null, companion.m146519c(regionId), 3, null)), null, null, null, null, null, null, 507, null))), null, null, null, null, null, null, null, 8159, null);
    }
}
