package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUITripsEmbeddedContentCard;
import com.expedia.bookings.data.sdui.trips.SDUITripsFullScreenDialog;
import com.expedia.bookings.sdui.factory.TripsViewHeadingFactory;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFullScreenDialogFactory.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsFullScreenDialogViewFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsFullScreenDialogFactory;", "Lcom/expedia/bookings/sdui/factory/TripsViewHeadingFactory;", "viewHeadingFactory", "Lcom/expedia/bookings/sdui/factory/TripsEmbeddedContentCardFactory;", "tripsEmbeddedContentCardFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsViewHeadingFactory;Lcom/expedia/bookings/sdui/factory/TripsEmbeddedContentCardFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialog;", "dialog", "", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialog;)Ljava/util/List;", "Lcom/expedia/bookings/sdui/factory/TripsViewHeadingFactory;", "Lcom/expedia/bookings/sdui/factory/TripsEmbeddedContentCardFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsFullScreenDialogViewFactoryImpl implements TripsFullScreenDialogFactory {
    public static final int $stable = 0;

    @NotNull
    private final TripsEmbeddedContentCardFactory tripsEmbeddedContentCardFactory;

    @NotNull
    private final TripsViewHeadingFactory viewHeadingFactory;

    public TripsFullScreenDialogViewFactoryImpl(@NotNull TripsViewHeadingFactory viewHeadingFactory, @NotNull TripsEmbeddedContentCardFactory tripsEmbeddedContentCardFactory) {
        Intrinsics.checkNotNullParameter(viewHeadingFactory, "viewHeadingFactory");
        Intrinsics.checkNotNullParameter(tripsEmbeddedContentCardFactory, "tripsEmbeddedContentCardFactory");
        this.viewHeadingFactory = viewHeadingFactory;
        this.tripsEmbeddedContentCardFactory = tripsEmbeddedContentCardFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsFullScreenDialogFactory
    @NotNull
    public List<AbstractC36062d<?>> create(@NotNull SDUITripsFullScreenDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ArrayList arrayList = new ArrayList();
        String heading = dialog.getHeading();
        if (heading != null) {
            TripsViewHeadingFactory tripsViewHeadingFactory = this.viewHeadingFactory;
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = "PRIMARY".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(TripsViewHeadingFactory.DefaultImpls.create$default(tripsViewHeadingFactory, heading, null, null, lowerCase, 6, null));
        }
        List<SDUITripsEmbeddedContentCard> content = dialog.getContent();
        if (content != null) {
            TripsEmbeddedContentCardFactory tripsEmbeddedContentCardFactory = this.tripsEmbeddedContentCardFactory;
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = content.iterator();
            while (it.hasNext()) {
                C41068k.m123544E(arrayList2, tripsEmbeddedContentCardFactory.create((SDUITripsEmbeddedContentCard) it.next()));
            }
            C41068k.m123544E(arrayList, arrayList2);
        }
        return arrayList;
    }
}
