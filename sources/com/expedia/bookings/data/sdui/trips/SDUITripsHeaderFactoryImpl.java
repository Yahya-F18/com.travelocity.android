package com.expedia.bookings.data.sdui.trips;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsSignal;
import s30.TripsToolbar;
import s30.TripsViewHeader;

/* compiled from: SDUITripsHeaderFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsHeaderFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsHeaderFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbarFactory;", "toolbarFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalFactory;", "signalFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbarFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalFactory;)V", "Ls30/rp;", "apiHeader", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;", "create", "(Ls30/rp;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbarFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsHeaderFactoryImpl implements SDUITripsHeaderFactory {

    @NotNull
    private final SDUITripsSignalFactory signalFactory;

    @NotNull
    private final SDUITripsToolbarFactory toolbarFactory;

    public SDUITripsHeaderFactoryImpl(@NotNull SDUITripsToolbarFactory toolbarFactory, @NotNull SDUITripsSignalFactory signalFactory) {
        Intrinsics.checkNotNullParameter(toolbarFactory, "toolbarFactory");
        Intrinsics.checkNotNullParameter(signalFactory, "signalFactory");
        this.toolbarFactory = toolbarFactory;
        this.signalFactory = signalFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsHeaderFactory
    @NotNull
    public SDUITripsViewHeader create(@NotNull TripsViewHeader apiHeader) {
        TripsSignal tripsSignal;
        TripsToolbar tripsToolbar;
        Intrinsics.checkNotNullParameter(apiHeader, "apiHeader");
        String primary = apiHeader.getPrimary();
        List<String> listM212336c = apiHeader.m212336c();
        SDUITripsSignal sDUITripsSignalCreate = null;
        String strE0 = listM212336c != null ? CollectionsKt.m123302E0(listM212336c, "\n", null, null, 0, null, null, 62, null) : null;
        TripsViewHeader.Toolbar toolbar = apiHeader.getToolbar();
        SDUITripsToolbar sDUITripsToolbarCreate = (toolbar == null || (tripsToolbar = toolbar.getTripsToolbar()) == null) ? null : this.toolbarFactory.create(tripsToolbar);
        TripsViewHeader.Signal signal = apiHeader.getSignal();
        if (signal != null && (tripsSignal = signal.getTripsSignal()) != null) {
            sDUITripsSignalCreate = this.signalFactory.create(tripsSignal);
        }
        return new SDUITripsViewHeader(primary, strE0, sDUITripsToolbarCreate, sDUITripsSignalCreate);
    }
}
