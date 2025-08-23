package com.expedia.bookings.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import ws3.AbstractC80858z;

/* compiled from: TrackingInitializedRepo.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0004R\"\u0010\f\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00060\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/utils/TrackingInitializedRepo;", "Lcom/expedia/bookings/utils/WaitForTrackingInitialized;", "Lcom/expedia/bookings/utils/NotifyTrackingInitialized;", "<init>", "()V", "Lws3/z;", "", "trackingInitialized", "()Lws3/z;", "onTrackingInitialized", "Lvt3/a;", "kotlin.jvm.PlatformType", "initialized", "Lvt3/a;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TrackingInitializedRepo implements WaitForTrackingInitialized, NotifyTrackingInitialized {
    public static final int $stable = 8;

    @NotNull
    private final C78331a<Unit> initialized;

    public TrackingInitializedRepo() {
        C78331a<Unit> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.initialized = c78331aM246046c;
    }

    @Override // com.expedia.bookings.utils.NotifyTrackingInitialized
    public void onTrackingInitialized() {
        this.initialized.onNext(Unit.f159932a);
    }

    @Override // com.expedia.bookings.utils.WaitForTrackingInitialized
    @NotNull
    public AbstractC80858z<Unit> trackingInitialized() {
        AbstractC80858z<Unit> abstractC80858zFirstOrError = this.initialized.firstOrError();
        Intrinsics.checkNotNullExpressionValue(abstractC80858zFirstOrError, "firstOrError(...)");
        return abstractC80858zFirstOrError;
    }
}
