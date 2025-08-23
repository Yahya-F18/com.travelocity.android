package com.expedia.bookings.dagger;

import com.expedia.bookings.work.OneTimeWorkRequestBuilderSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideOneTimeWorkRequestBuilderSource$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10990x122c636b implements InterfaceC86007c<OneTimeWorkRequestBuilderSource> {
    private final NotificationModule module;

    public C10990x122c636b(NotificationModule notificationModule) {
        this.module = notificationModule;
    }

    public static C10990x122c636b create(NotificationModule notificationModule) {
        return new C10990x122c636b(notificationModule);
    }

    /* renamed from: provideOneTimeWorkRequestBuilderSource$project_travelocityRelease */
    public static OneTimeWorkRequestBuilderSource m40798x9a91b7a7(NotificationModule notificationModule) {
        return (OneTimeWorkRequestBuilderSource) C86010f.m270122e(notificationModule.m40793x9a91b7a7());
    }

    @Override // xt3.InterfaceC83974a
    public OneTimeWorkRequestBuilderSource get() {
        return m40798x9a91b7a7(this.module);
    }
}
