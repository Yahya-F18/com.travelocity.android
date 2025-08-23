package com.expedia.bookings.data.sdui.trips;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsCloseDialogButton;
import s30.TripsFullScreenDialog;

/* compiled from: SDUITripsFullScreenDialogFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialogFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialogFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCardFactory;", "tripsEmbeddedContentCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCloseDialogButtonFactory;", "tripsCloseDialogButtonFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCloseDialogButtonFactory;)V", "Ls30/ub;", "apiTripsFullScreenDialog", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialog;", "create", "(Ls30/ub;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialog;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCloseDialogButtonFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsFullScreenDialogFactoryImpl implements SDUITripsFullScreenDialogFactory {

    @NotNull
    private final SDUITripsCloseDialogButtonFactory tripsCloseDialogButtonFactory;

    @NotNull
    private final SDUITripsEmbeddedContentCardFactory tripsEmbeddedContentCardFactory;

    public SDUITripsFullScreenDialogFactoryImpl(@NotNull SDUITripsEmbeddedContentCardFactory tripsEmbeddedContentCardFactory, @NotNull SDUITripsCloseDialogButtonFactory tripsCloseDialogButtonFactory) {
        Intrinsics.checkNotNullParameter(tripsEmbeddedContentCardFactory, "tripsEmbeddedContentCardFactory");
        Intrinsics.checkNotNullParameter(tripsCloseDialogButtonFactory, "tripsCloseDialogButtonFactory");
        this.tripsEmbeddedContentCardFactory = tripsEmbeddedContentCardFactory;
        this.tripsCloseDialogButtonFactory = tripsCloseDialogButtonFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsFullScreenDialogFactory
    @NotNull
    public SDUITripsFullScreenDialog create(@NotNull TripsFullScreenDialog apiTripsFullScreenDialog) {
        ArrayList arrayList;
        TripsCloseDialogButton tripsCloseDialogButton;
        Intrinsics.checkNotNullParameter(apiTripsFullScreenDialog, "apiTripsFullScreenDialog");
        String heading = apiTripsFullScreenDialog.getHeading();
        List<TripsFullScreenDialog.Content> listM212545b = apiTripsFullScreenDialog.m212545b();
        SDUITripsCloseDialogButton sDUITripsCloseDialogButtonCreate = null;
        if (listM212545b != null) {
            List<TripsFullScreenDialog.Content> list = listM212545b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(this.tripsEmbeddedContentCardFactory.create(((TripsFullScreenDialog.Content) it.next()).getTripsEmbeddedContentCard()));
            }
        } else {
            arrayList = null;
        }
        TripsFullScreenDialog.CloseButton closeButton = apiTripsFullScreenDialog.getCloseButton();
        if (closeButton != null && (tripsCloseDialogButton = closeButton.getTripsCloseDialogButton()) != null) {
            sDUITripsCloseDialogButtonCreate = this.tripsCloseDialogButtonFactory.create(tripsCloseDialogButton);
        }
        return new SDUITripsFullScreenDialog(heading, arrayList, sDUITripsCloseDialogButtonCreate);
    }
}
