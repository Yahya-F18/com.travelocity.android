package com.expedia.trips.template.block.catalog;

import com.expedia.bookings.androidcommon.takeover.TakeOverDataStore;
import com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock_TripTakeOverBottomSheetBlockVM_Factory */
/* loaded from: classes6.dex */
public final class C18149xdda16b21 implements InterfaceC86007c<TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM> {
    private final InterfaceC83974a<TakeOverDataStore> takeOverDataStoreProvider;

    public C18149xdda16b21(InterfaceC83974a<TakeOverDataStore> interfaceC83974a) {
        this.takeOverDataStoreProvider = interfaceC83974a;
    }

    public static C18149xdda16b21 create(InterfaceC83974a<TakeOverDataStore> interfaceC83974a) {
        return new C18149xdda16b21(interfaceC83974a);
    }

    public static TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM newInstance(TakeOverDataStore takeOverDataStore) {
        return new TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM(takeOverDataStore);
    }

    @Override // xt3.InterfaceC83974a
    public TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM get() {
        return newInstance(this.takeOverDataStoreProvider.get());
    }
}
