package com.expedia.bookings.notification;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.utils.InMemoryItins;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LocalNotificationGenerator.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0007J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/notification/LocalNotificationGenerator;", "", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "notificationManager", "Lcom/expedia/bookings/notification/INotificationManager;", "generatorList", "", "Lcom/expedia/bookings/notification/LOBNotificationGenerator;", "inMemoryItins", "Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/notification/INotificationManager;Ljava/util/List;Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;Lcom/expedia/bookings/features/FeatureSource;)V", "getStringProvider", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getNotificationManager", "()Lcom/expedia/bookings/notification/INotificationManager;", "getGeneratorList", "()Ljava/util/List;", "getInMemoryItins", "()Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;", "generateNotifications", "Lcom/expedia/bookings/notification/Notification;", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class LocalNotificationGenerator {
    public static final int $stable = 8;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final List<LOBNotificationGenerator> generatorList;

    @NotNull
    private final InMemoryItins inMemoryItins;

    @NotNull
    private final INotificationManager notificationManager;

    @NotNull
    private final StringSource stringProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public LocalNotificationGenerator(@NotNull StringSource stringProvider, @NotNull INotificationManager notificationManager, @NotNull List<? extends LOBNotificationGenerator> generatorList, @NotNull InMemoryItins inMemoryItins, @NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(generatorList, "generatorList");
        Intrinsics.checkNotNullParameter(inMemoryItins, "inMemoryItins");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        this.stringProvider = stringProvider;
        this.notificationManager = notificationManager;
        this.generatorList = generatorList;
        this.inMemoryItins = inMemoryItins;
        this.featureSource = featureSource;
    }

    @NotNull
    public final List<Notification> generateNotifications() {
        List<Itin> upcomingOrCurrentItins = this.inMemoryItins.getUpcomingOrCurrentItins();
        ArrayList arrayList = new ArrayList();
        if (!this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getSuppressAllLocalNotificationsAndroid())) {
            Iterator<T> it = upcomingOrCurrentItins.iterator();
            while (it.hasNext()) {
                arrayList.addAll(generateNotifications((Itin) it.next()));
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<LOBNotificationGenerator> getGeneratorList() {
        return this.generatorList;
    }

    @NotNull
    public final InMemoryItins getInMemoryItins() {
        return this.inMemoryItins;
    }

    @NotNull
    public final INotificationManager getNotificationManager() {
        return this.notificationManager;
    }

    @NotNull
    public final StringSource getStringProvider() {
        return this.stringProvider;
    }

    private final List<Notification> generateNotifications(Itin itin) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.generatorList.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((LOBNotificationGenerator) it.next()).generateNotifications(itin));
        }
        return arrayList;
    }
}
