package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tripstore.utils.FolderProvider;
import com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils;
import com.google.gson.C19427e;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.TripRepositoryModule_ProvideJsonToFoldersUtil$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C11044x825ade91 implements InterfaceC86007c<FolderProvider> {
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<ITripsJsonFileUtils> jsonFileUtilsProvider;
    private final TripRepositoryModule module;

    public C11044x825ade91(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2) {
        this.module = tripRepositoryModule;
        this.jsonFileUtilsProvider = interfaceC83974a;
        this.gsonProvider = interfaceC83974a2;
    }

    public static C11044x825ade91 create(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2) {
        return new C11044x825ade91(tripRepositoryModule, interfaceC83974a, interfaceC83974a2);
    }

    public static FolderProvider provideJsonToFoldersUtil$trips_release(TripRepositoryModule tripRepositoryModule, ITripsJsonFileUtils iTripsJsonFileUtils, C19427e c19427e) {
        return (FolderProvider) C86010f.m270122e(tripRepositoryModule.provideJsonToFoldersUtil$trips_release(iTripsJsonFileUtils, c19427e));
    }

    @Override // xt3.InterfaceC83974a
    public FolderProvider get() {
        return provideJsonToFoldersUtil$trips_release(this.module, this.jsonFileUtilsProvider.get(), this.gsonProvider.get());
    }
}
