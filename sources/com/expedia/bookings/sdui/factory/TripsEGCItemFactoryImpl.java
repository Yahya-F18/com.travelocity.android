package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUISectionContainer;
import com.expedia.bookings.data.sdui.trips.SDUITripsComposableElement;
import com.expedia.bookings.data.sdui.trips.SDUITripsFormContainer;
import com.expedia.bookings.data.sdui.trips.SDUITripsImageSlimCard;
import com.expedia.bookings.sdui.TripsSpacingViewModel;
import com.expediagroup.egds.tokens.C18515R;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsEGCItemFactory.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsEGCItemFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsEGCItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsContainerEGCItemFactory;", "containerItemFactory", "Lcom/expedia/bookings/sdui/factory/TripsFormContainerFactory;", "formContainerItemFactory", "Lcom/expedia/bookings/sdui/factory/TripsElementEGCItemFactory;", "elementItemFactory", "Lcom/expedia/bookings/sdui/factory/TripsImageSlimCardFactory;", "imageSlimCardFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsContainerEGCItemFactory;Lcom/expedia/bookings/sdui/factory/TripsFormContainerFactory;Lcom/expedia/bookings/sdui/factory/TripsElementEGCItemFactory;Lcom/expedia/bookings/sdui/factory/TripsImageSlimCardFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "item", "", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;)Ljava/util/List;", "Lcom/expedia/bookings/sdui/factory/TripsContainerEGCItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsFormContainerFactory;", "Lcom/expedia/bookings/sdui/factory/TripsElementEGCItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsImageSlimCardFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsEGCItemFactoryImpl implements TripsEGCItemFactory {
    public static final int $stable = 0;

    @NotNull
    private final TripsContainerEGCItemFactory containerItemFactory;

    @NotNull
    private final TripsElementEGCItemFactory elementItemFactory;

    @NotNull
    private final TripsFormContainerFactory formContainerItemFactory;

    @NotNull
    private final TripsImageSlimCardFactory imageSlimCardFactory;

    public TripsEGCItemFactoryImpl(@NotNull TripsContainerEGCItemFactory containerItemFactory, @NotNull TripsFormContainerFactory formContainerItemFactory, @NotNull TripsElementEGCItemFactory elementItemFactory, @NotNull TripsImageSlimCardFactory imageSlimCardFactory) {
        Intrinsics.checkNotNullParameter(containerItemFactory, "containerItemFactory");
        Intrinsics.checkNotNullParameter(formContainerItemFactory, "formContainerItemFactory");
        Intrinsics.checkNotNullParameter(elementItemFactory, "elementItemFactory");
        Intrinsics.checkNotNullParameter(imageSlimCardFactory, "imageSlimCardFactory");
        this.containerItemFactory = containerItemFactory;
        this.formContainerItemFactory = formContainerItemFactory;
        this.elementItemFactory = elementItemFactory;
        this.imageSlimCardFactory = imageSlimCardFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsEGCItemFactory
    @NotNull
    public List<AbstractC36062d<?>> create(@NotNull SDUITripsComposableElement item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof SDUISectionContainer) {
            return this.containerItemFactory.create((SDUISectionContainer) item);
        }
        if (item instanceof SDUITripsFormContainer) {
            return this.formContainerItemFactory.create((SDUITripsFormContainer) item);
        }
        if (item instanceof SDUITripsImageSlimCard) {
            return C41062e.m123518e(this.imageSlimCardFactory.create((SDUITripsImageSlimCard) item));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AbstractC36062d.Spacing(new TripsSpacingViewModel(C18515R.dimen.spacing__6x)));
        C41068k.m123544E(arrayList, this.elementItemFactory.create(item));
        return arrayList;
    }
}
