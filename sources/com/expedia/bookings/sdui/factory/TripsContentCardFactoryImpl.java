package com.expedia.bookings.sdui.factory;

import b53.EnumC6044a;
import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.data.sdui.trips.SDUIContentCard;
import com.expedia.bookings.data.sdui.trips.SDUITripsContent;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsContentCardFactory.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsContentCardFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsContentCardFactory;", "Lcom/expedia/bookings/sdui/factory/TripsContentFactory;", "contentFactory", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "typographyFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsContentFactory;Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUIContentCard;", "contentCard", "", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUIContentCard;)Ljava/util/List;", "Lcom/expedia/bookings/sdui/factory/TripsContentFactory;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsContentCardFactoryImpl implements TripsContentCardFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripsContentFactory contentFactory;

    @NotNull
    private final EGCTypographyItemFactory typographyFactory;

    public TripsContentCardFactoryImpl(@NotNull TripsContentFactory contentFactory, @NotNull EGCTypographyItemFactory typographyFactory) {
        Intrinsics.checkNotNullParameter(contentFactory, "contentFactory");
        Intrinsics.checkNotNullParameter(typographyFactory, "typographyFactory");
        this.contentFactory = contentFactory;
        this.typographyFactory = typographyFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsContentCardFactory
    @NotNull
    public List<AbstractC36062d<?>> create(@NotNull SDUIContentCard contentCard) {
        Intrinsics.checkNotNullParameter(contentCard, "contentCard");
        ArrayList arrayList = new ArrayList();
        String primary = contentCard.getPrimary();
        if (primary != null) {
            arrayList.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, primary, EnumC6044a.f31670e, null, null, null, null, null, 124, null));
        }
        List<SDUITripsContent> rows = contentCard.getRows();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = rows.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList2, this.contentFactory.create((SDUITripsContent) it.next(), contentCard.getImpressionAnalytics()));
        }
        C41068k.m123544E(arrayList, arrayList2);
        return arrayList;
    }
}
