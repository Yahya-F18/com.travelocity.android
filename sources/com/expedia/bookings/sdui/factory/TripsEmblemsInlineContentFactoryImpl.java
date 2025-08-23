package com.expedia.bookings.sdui.factory;

import b53.EnumC6044a;
import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.data.sdui.SDUITripsEmblem;
import com.expedia.bookings.data.sdui.trips.SDUITripsContent;
import com.expedia.bookings.utils.SpaceDecoration;
import com.expediagroup.egds.tokens.C18515R;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import t23.EGHorizontalContainerViewModel;

/* compiled from: TripsEmblemsInlineContentFactory.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsEmblemsInlineContentFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsEmblemsInlineContentFactory;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "typographyFactory", "Lcom/expedia/bookings/sdui/factory/TripsEmblemFactory;", "tripsEmblemFactory", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "<init>", "(Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;Lcom/expedia/bookings/sdui/factory/TripsEmblemFactory;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmblemsInlineContent;", "emblemsContent", "", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmblemsInlineContent;)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsEmblemFactory;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsEmblemsInlineContentFactoryImpl implements TripsEmblemsInlineContentFactory {
    public static final int $stable = 8;

    @NotNull
    private final IFetchResources fetchResources;

    @NotNull
    private final TripsEmblemFactory tripsEmblemFactory;

    @NotNull
    private final EGCTypographyItemFactory typographyFactory;

    public TripsEmblemsInlineContentFactoryImpl(@NotNull EGCTypographyItemFactory typographyFactory, @NotNull TripsEmblemFactory tripsEmblemFactory, @NotNull IFetchResources fetchResources) {
        Intrinsics.checkNotNullParameter(typographyFactory, "typographyFactory");
        Intrinsics.checkNotNullParameter(tripsEmblemFactory, "tripsEmblemFactory");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        this.typographyFactory = typographyFactory;
        this.tripsEmblemFactory = tripsEmblemFactory;
        this.fetchResources = fetchResources;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsEmblemsInlineContentFactory
    @NotNull
    public List<AbstractC36062d<?>> create(@NotNull SDUITripsContent.TripsEmblemsInlineContent emblemsContent) {
        Intrinsics.checkNotNullParameter(emblemsContent, "emblemsContent");
        ArrayList arrayList = new ArrayList();
        String primary = emblemsContent.getPrimary();
        if (primary != null) {
            arrayList.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, primary, EnumC6044a.f31673h, null, null, null, null, null, 124, null));
        }
        List<String> secondaries = emblemsContent.getSecondaries();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(secondaries, 10));
        Iterator<T> it = secondaries.iterator();
        while (it.hasNext()) {
            arrayList2.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, (String) it.next(), EnumC6044a.f31680o, null, null, null, null, null, 124, null));
        }
        C41068k.m123544E(arrayList, arrayList2);
        if (!emblemsContent.getEmblems().isEmpty()) {
            List<SDUITripsEmblem> emblems = emblemsContent.getEmblems();
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it4 = emblems.iterator();
            while (it4.hasNext()) {
                AbstractC36062d<?> abstractC36062dCreate = this.tripsEmblemFactory.create((SDUITripsEmblem) it4.next());
                if (abstractC36062dCreate != null) {
                    arrayList3.add(abstractC36062dCreate);
                }
            }
            arrayList.add(new AbstractC36062d.HorizontalContainer(new EGHorizontalContainerViewModel(arrayList3, new SpaceDecoration(this.fetchResources.dimenPixelSize(C18515R.dimen.sizing__1x__half), 0, this.fetchResources.dimenPixelSize(C18515R.dimen.sizing__1x__half), 0, 0, 0, 0, 0, 170, null), false, null, 8, null)));
        }
        return arrayList;
    }
}
