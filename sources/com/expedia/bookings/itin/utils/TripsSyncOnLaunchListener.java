package com.expedia.bookings.itin.utils;

import android.annotation.SuppressLint;
import com.expedia.bookings.extensions.ObservableOld;
import com.expedia.bookings.itin.tripstore.utils.ITripSyncManager;
import com.expedia.bookings.platformfeatures.user.AuthRefreshStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vs3.C78305b;
import vt3.AbstractC78335e;
import zs3.InterfaceC88517g;

/* compiled from: TripsSyncOnLaunchListener.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/TripsSyncOnLaunchListener;", "", "Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;", "tripsSyncManager", "Lvt3/e;", "Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;", "authRefreshStatusSubject", "", "abacusConfigDownloadedSubject", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;Lvt3/e;Lvt3/e;)V", "", "subscribe", "()V", "Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;", "Lvt3/e;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SuppressLint({"CheckResult"})
/* loaded from: classes4.dex */
public final class TripsSyncOnLaunchListener {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC78335e<Integer> abacusConfigDownloadedSubject;

    @NotNull
    private final AbstractC78335e<AuthRefreshStatus> authRefreshStatusSubject;

    @NotNull
    private final ITripSyncManager tripsSyncManager;

    public TripsSyncOnLaunchListener(@NotNull ITripSyncManager tripsSyncManager, @NotNull AbstractC78335e<AuthRefreshStatus> authRefreshStatusSubject, @NotNull AbstractC78335e<Integer> abacusConfigDownloadedSubject) {
        Intrinsics.checkNotNullParameter(tripsSyncManager, "tripsSyncManager");
        Intrinsics.checkNotNullParameter(authRefreshStatusSubject, "authRefreshStatusSubject");
        Intrinsics.checkNotNullParameter(abacusConfigDownloadedSubject, "abacusConfigDownloadedSubject");
        this.tripsSyncManager = tripsSyncManager;
        this.authRefreshStatusSubject = authRefreshStatusSubject;
        this.abacusConfigDownloadedSubject = abacusConfigDownloadedSubject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit subscribe$lambda$0(Integer num, AuthRefreshStatus authRefreshStatus) {
        Intrinsics.checkNotNullParameter(num, "<unused var>");
        Intrinsics.checkNotNullParameter(authRefreshStatus, "<unused var>");
        return Unit.f159932a;
    }

    public final void subscribe() {
        ObservableOld.INSTANCE.combineLatest(this.abacusConfigDownloadedSubject, this.authRefreshStatusSubject, new Function2() { // from class: com.expedia.bookings.itin.utils.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TripsSyncOnLaunchListener.subscribe$lambda$0((Integer) obj, (AuthRefreshStatus) obj2);
            }
        }).take(1L).observeOn(C78305b.m245982b()).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.utils.TripsSyncOnLaunchListener.subscribe.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit it) {
                Intrinsics.checkNotNullParameter(it, "it");
                TripsSyncOnLaunchListener.this.tripsSyncManager.fetchTripFoldersFromApi(false);
            }
        });
    }
}
