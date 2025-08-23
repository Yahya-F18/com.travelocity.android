package com.expedia.cars.detail;

import kb2.TripsSaveItemVM;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import s30.TripsSaveItem;

/* compiled from: CarDetailScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class CarDetailScreenKt$CarDetailScreen$2$1 extends FunctionReferenceImpl implements Function1<TripsSaveItem, TripsSaveItemVM> {
    public CarDetailScreenKt$CarDetailScreen$2$1(Object obj) {
        super(1, obj, CarDetailViewModel.class, "getTripsSaveItemVM", "getTripsSaveItemVM(Lcom/bex/graphqlmodels/spinner/trips/fragments/fragment/TripsSaveItem;)Lcom/eg/shareduicomponents/legacy/trips/model/TripsSaveItemVM;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final TripsSaveItemVM invoke(TripsSaveItem p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        return ((CarDetailViewModel) this.receiver).getTripsSaveItemVM(p04);
    }
}
