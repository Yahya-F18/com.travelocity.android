package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsModalDialog;

/* compiled from: SDUITripsModalDialogFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsModalDialogFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsModalDialogFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonFactory;", "buttonFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentListFactory;", "tripsEmbeddedContentListFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentListFactory;)V", "Ls30/mf;", "apiTripsModalDialog", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsModalDialog;", "create", "(Ls30/mf;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsModalDialog;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentListFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsModalDialogFactoryImpl implements SDUITripsModalDialogFactory {

    @NotNull
    private final SDUITripsDialogButtonFactory buttonFactory;

    @NotNull
    private final SDUITripsEmbeddedContentListFactory tripsEmbeddedContentListFactory;

    public SDUITripsModalDialogFactoryImpl(@NotNull SDUITripsDialogButtonFactory buttonFactory, @NotNull SDUITripsEmbeddedContentListFactory tripsEmbeddedContentListFactory) {
        Intrinsics.checkNotNullParameter(buttonFactory, "buttonFactory");
        Intrinsics.checkNotNullParameter(tripsEmbeddedContentListFactory, "tripsEmbeddedContentListFactory");
        this.buttonFactory = buttonFactory;
        this.tripsEmbeddedContentListFactory = tripsEmbeddedContentListFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsModalDialogFactory
    @NotNull
    public SDUITripsModalDialog create(@NotNull TripsModalDialog apiTripsModalDialog) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(apiTripsModalDialog, "apiTripsModalDialog");
        String strNullIfBlank = StringExtKt.nullIfBlank(apiTripsModalDialog.getHeading());
        SDUITripsDialogButtonLayout sDUITripsDialogButtonLayout = SDUITripsModalDialogKt.toSDUITripsDialogButtonLayout(apiTripsModalDialog.getButtonLayout());
        List<TripsModalDialog.Content> listM211834c = apiTripsModalDialog.m211834c();
        ArrayList arrayList2 = null;
        if (listM211834c != null) {
            List<TripsModalDialog.Content> list = listM211834c;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(this.tripsEmbeddedContentListFactory.create(((TripsModalDialog.Content) it.next()).getTripsEmbeddedContentList()));
            }
        } else {
            arrayList = null;
        }
        List<TripsModalDialog.Button> listM211833b = apiTripsModalDialog.m211833b();
        if (listM211833b != null) {
            List<TripsModalDialog.Button> list2 = listM211833b;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList2.add(this.buttonFactory.create(((TripsModalDialog.Button) it4.next()).getTripsDialogButton()));
            }
        }
        return new SDUITripsModalDialog(strNullIfBlank, sDUITripsDialogButtonLayout, arrayList, arrayList2);
    }
}
