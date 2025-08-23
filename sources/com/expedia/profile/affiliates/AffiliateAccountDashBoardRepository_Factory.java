package com.expedia.profile.affiliates;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AffiliateAccountDashBoardRepository_Factory implements InterfaceC86007c<AffiliateAccountDashBoardRepository> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public AffiliateAccountDashBoardRepository_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.persistenceProvider = interfaceC83974a;
    }

    public static AffiliateAccountDashBoardRepository_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new AffiliateAccountDashBoardRepository_Factory(interfaceC83974a);
    }

    public static AffiliateAccountDashBoardRepository newInstance(PersistenceProvider persistenceProvider) {
        return new AffiliateAccountDashBoardRepository(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public AffiliateAccountDashBoardRepository get() {
        return newInstance(this.persistenceProvider.get());
    }
}
