package com.expedia.bookings.dagger;

import com.expedia.bookings.sdui.lodgingupgrades.LodgingTripUpgradesCacheImpl;
import o33.InterfaceC56960g;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DbModule_BindsLodgingTripUpgradesCacheFactory implements InterfaceC86007c<InterfaceC56960g<String>> {
    private final InterfaceC83974a<LodgingTripUpgradesCacheImpl> implProvider;

    public DbModule_BindsLodgingTripUpgradesCacheFactory(InterfaceC83974a<LodgingTripUpgradesCacheImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterfaceC56960g<String> bindsLodgingTripUpgradesCache(LodgingTripUpgradesCacheImpl lodgingTripUpgradesCacheImpl) {
        return (InterfaceC56960g) C86010f.m270122e(DbModule.INSTANCE.bindsLodgingTripUpgradesCache(lodgingTripUpgradesCacheImpl));
    }

    public static DbModule_BindsLodgingTripUpgradesCacheFactory create(InterfaceC83974a<LodgingTripUpgradesCacheImpl> interfaceC83974a) {
        return new DbModule_BindsLodgingTripUpgradesCacheFactory(interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC56960g<String> get() {
        return bindsLodgingTripUpgradesCache(this.implProvider.get());
    }
}
