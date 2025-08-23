package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.privacy.gdpr.consent.GdprConsentRepo;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideGdprConsentRepoFactory implements InterfaceC86007c<GdprConsentRepo> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public RepoModule_ProvideGdprConsentRepoFactory(InterfaceC83974a<PersistenceProvider> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2) {
        this.persistenceProvider = interfaceC83974a;
        this.dateTimeSourceProvider = interfaceC83974a2;
    }

    public static RepoModule_ProvideGdprConsentRepoFactory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2) {
        return new RepoModule_ProvideGdprConsentRepoFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static GdprConsentRepo provideGdprConsentRepo(PersistenceProvider persistenceProvider, DateTimeSource dateTimeSource) {
        return (GdprConsentRepo) C86010f.m270122e(RepoModule.INSTANCE.provideGdprConsentRepo(persistenceProvider, dateTimeSource));
    }

    @Override // xt3.InterfaceC83974a
    public GdprConsentRepo get() {
        return provideGdprConsentRepo(this.persistenceProvider.get(), this.dateTimeSourceProvider.get());
    }
}
