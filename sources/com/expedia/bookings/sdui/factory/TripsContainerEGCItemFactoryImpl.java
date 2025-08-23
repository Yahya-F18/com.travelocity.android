package com.expedia.bookings.sdui.factory;

import b53.EnumC6044a;
import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.data.sdui.SDUIContainerTheme;
import com.expedia.bookings.data.sdui.trips.SDUISectionContainer;
import com.expedia.bookings.data.sdui.trips.SDUITripsComposableElement;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.sdui.TripsSpacingViewModel;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsContainerEGCItemFactory.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsContainerEGCItemFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsContainerEGCItemFactory;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "typographyFactory", "Lcom/expedia/bookings/sdui/factory/TripsElementEGCItemFactory;", "elementItemFactory", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestLEvaluator", "<init>", "(Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;Lcom/expedia/bookings/sdui/factory/TripsElementEGCItemFactory;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUISectionContainer;", "sectionContainer", "", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUISectionContainer;)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsElementEGCItemFactory;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsContainerEGCItemFactoryImpl implements TripsContainerEGCItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestLEvaluator;

    @NotNull
    private final TripsElementEGCItemFactory elementItemFactory;

    @NotNull
    private final EGCTypographyItemFactory typographyFactory;

    public TripsContainerEGCItemFactoryImpl(@NotNull EGCTypographyItemFactory typographyFactory, @NotNull TripsElementEGCItemFactory elementItemFactory, @NotNull ABTestEvaluator abTestLEvaluator) {
        Intrinsics.checkNotNullParameter(typographyFactory, "typographyFactory");
        Intrinsics.checkNotNullParameter(elementItemFactory, "elementItemFactory");
        Intrinsics.checkNotNullParameter(abTestLEvaluator, "abTestLEvaluator");
        this.typographyFactory = typographyFactory;
        this.elementItemFactory = elementItemFactory;
        this.abTestLEvaluator = abTestLEvaluator;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsContainerEGCItemFactory
    @NotNull
    public List<AbstractC36062d<?>> create(@NotNull SDUISectionContainer sectionContainer) {
        Intrinsics.checkNotNullParameter(sectionContainer, "sectionContainer");
        ArrayList arrayList = new ArrayList();
        String heading = sectionContainer.getHeading();
        List<String> subHeadings = sectionContainer.getSubHeadings();
        List<String> subTexts = sectionContainer.getSubTexts();
        if (heading != null && !StringsKt.m130339n0(heading)) {
            arrayList.add(sectionContainer.getTheme() == SDUIContainerTheme.IMPORTANT ? EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, heading, EnumC6044a.f31673h, null, null, null, null, null, 124, null) : EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, heading, EnumC6044a.f31670e, null, null, null, null, null, 124, null));
        } else if (sectionContainer.getTheme() != SDUIContainerTheme.IMPORTANT) {
            arrayList.add(new AbstractC36062d.Spacing(new TripsSpacingViewModel(0, 1, null)));
        }
        if (!subHeadings.isEmpty()) {
            arrayList.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, CollectionsKt.m123302E0(subHeadings, "", null, null, 0, null, null, 62, null), EnumC6044a.f31681p, null, null, null, null, null, 124, null));
        }
        if (!subTexts.isEmpty()) {
            arrayList.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, CollectionsKt.m123302E0(subTexts, "", null, null, 0, null, null, 62, null), EnumC6044a.f31682q, null, null, null, null, null, 124, null));
        }
        List<SDUITripsComposableElement> elements = sectionContainer.getElements();
        TripsElementEGCItemFactory tripsElementEGCItemFactory = this.elementItemFactory;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList2, tripsElementEGCItemFactory.create((SDUITripsComposableElement) it.next()));
        }
        C41068k.m123544E(arrayList, arrayList2);
        return arrayList;
    }
}
