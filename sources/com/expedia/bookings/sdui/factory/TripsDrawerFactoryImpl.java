package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.trips.SDUITripsComposableElement;
import com.expedia.bookings.data.sdui.trips.SDUITripsDrawer;
import com.expedia.bookings.sdui.bottomSheet.TripsDrawer;
import com.expediagroup.egds.tokens.C18515R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDrawerFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsDrawerFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsDrawerFactory;", "tripsEgcItemFactory", "Lcom/expedia/bookings/sdui/factory/TripsEGCItemFactory;", "tripsTopNavFactory", "Lcom/expedia/bookings/sdui/factory/TripsTopNavFactory;", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsEGCItemFactory;Lcom/expedia/bookings/sdui/factory/TripsTopNavFactory;)V", "create", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawer;", "tripsDrawer", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsDrawerFactoryImpl implements TripsDrawerFactory {
    public static final int $stable = 0;

    @NotNull
    private final TripsEGCItemFactory tripsEgcItemFactory;

    @NotNull
    private final TripsTopNavFactory tripsTopNavFactory;

    public TripsDrawerFactoryImpl(@NotNull TripsEGCItemFactory tripsEgcItemFactory, @NotNull TripsTopNavFactory tripsTopNavFactory) {
        Intrinsics.checkNotNullParameter(tripsEgcItemFactory, "tripsEgcItemFactory");
        Intrinsics.checkNotNullParameter(tripsTopNavFactory, "tripsTopNavFactory");
        this.tripsEgcItemFactory = tripsEgcItemFactory;
        this.tripsTopNavFactory = tripsTopNavFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsDrawerFactory
    public TripsDrawer create(SDUITripsDrawer tripsDrawer) {
        if (tripsDrawer == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<SDUITripsComposableElement> elements = tripsDrawer.getElements();
        if (elements != null) {
            TripsEGCItemFactory tripsEGCItemFactory = this.tripsEgcItemFactory;
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                C41068k.m123544E(arrayList2, tripsEGCItemFactory.create((SDUITripsComposableElement) it.next()));
            }
            arrayList.addAll(arrayList2);
        }
        return new TripsDrawer(tripsDrawer.getHeader() != null ? this.tripsTopNavFactory.create(tripsDrawer.getHeader(), new DrawableResource.ResIdHolder(C18515R.drawable.icon__arrow_back, null, false, 6, null)) : null, arrayList);
    }
}
