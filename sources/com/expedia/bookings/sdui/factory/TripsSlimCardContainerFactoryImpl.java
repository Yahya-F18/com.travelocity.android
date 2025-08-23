package com.expedia.bookings.sdui.factory;

import b53.EnumC6044a;
import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.data.sdui.trips.SDUISlimCard;
import com.expedia.bookings.data.sdui.trips.SDUISlimCardSubText;
import com.expedia.bookings.data.sdui.trips.SDUITripsSlimCardContainer;
import com.expedia.bookings.sdui.TripsSpacingViewModel;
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

/* compiled from: TripsSlimCardContainerFactory.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsSlimCardContainerFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsSlimCardContainerFactory;", "Lcom/expedia/bookings/sdui/factory/TripsSlimCardFactory;", "slimCardFactory", "Lcom/expedia/bookings/sdui/factory/TripsTextFactory;", "tripsTextFactory", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "typographyFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsSlimCardFactory;Lcom/expedia/bookings/sdui/factory/TripsTextFactory;Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardContainer;", "slimCardContainer", "", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardContainer;)Ljava/util/List;", "Lcom/expedia/bookings/sdui/factory/TripsSlimCardFactory;", "Lcom/expedia/bookings/sdui/factory/TripsTextFactory;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsSlimCardContainerFactoryImpl implements TripsSlimCardContainerFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripsSlimCardFactory slimCardFactory;

    @NotNull
    private final TripsTextFactory tripsTextFactory;

    @NotNull
    private final EGCTypographyItemFactory typographyFactory;

    public TripsSlimCardContainerFactoryImpl(@NotNull TripsSlimCardFactory slimCardFactory, @NotNull TripsTextFactory tripsTextFactory, @NotNull EGCTypographyItemFactory typographyFactory) {
        Intrinsics.checkNotNullParameter(slimCardFactory, "slimCardFactory");
        Intrinsics.checkNotNullParameter(tripsTextFactory, "tripsTextFactory");
        Intrinsics.checkNotNullParameter(typographyFactory, "typographyFactory");
        this.slimCardFactory = slimCardFactory;
        this.tripsTextFactory = tripsTextFactory;
        this.typographyFactory = typographyFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsSlimCardContainerFactory
    @NotNull
    public List<AbstractC36062d<?>> create(@NotNull SDUITripsSlimCardContainer slimCardContainer) {
        List<SDUISlimCardSubText> subHeaders;
        String heading;
        Intrinsics.checkNotNullParameter(slimCardContainer, "slimCardContainer");
        ArrayList arrayList = new ArrayList();
        AbstractC36062d.Spacing spacing = new AbstractC36062d.Spacing(new TripsSpacingViewModel(C18515R.dimen.spacing__2x));
        List<SDUISlimCard> slimCards = slimCardContainer.getSlimCards();
        if ((slimCards != null && !slimCards.isEmpty()) || (((subHeaders = slimCardContainer.getSubHeaders()) != null && !subHeaders.isEmpty()) || ((heading = slimCardContainer.getHeading()) != null && heading.length() != 0))) {
            arrayList.add(new AbstractC36062d.Spacing(new TripsSpacingViewModel(C18515R.dimen.spacing__6x)));
        }
        String heading2 = slimCardContainer.getHeading();
        if (heading2 != null && heading2.length() > 0) {
            arrayList.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, heading2, EnumC6044a.f31674i, null, null, null, null, null, 124, null));
            arrayList.add(spacing);
        }
        List<SDUISlimCardSubText> subHeaders2 = slimCardContainer.getSubHeaders();
        if (subHeaders2 != null && !subHeaders2.isEmpty()) {
            List<SDUISlimCardSubText> list = subHeaders2;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(this.tripsTextFactory.create((SDUISlimCardSubText) it.next()));
            }
            C41068k.m123544E(arrayList, arrayList2);
            arrayList.add(spacing);
        }
        List<SDUISlimCard> slimCards2 = slimCardContainer.getSlimCards();
        if (slimCards2 != null) {
            List<SDUISlimCard> list2 = slimCards2;
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList3.add(this.slimCardFactory.create((SDUISlimCard) it4.next()));
            }
            C41068k.m123544E(arrayList, arrayList3);
        }
        return arrayList;
    }
}
