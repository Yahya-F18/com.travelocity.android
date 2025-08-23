package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.IDialogLauncher;
import com.expedia.bookings.itin.utils.DialogLauncher;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideDialogLauncher$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10914x5a6b4f8b implements InterfaceC86007c<IDialogLauncher> {
    private final InterfaceC83974a<DialogLauncher> launcherProvider;
    private final ItinScreenModule module;

    public C10914x5a6b4f8b(ItinScreenModule itinScreenModule, InterfaceC83974a<DialogLauncher> interfaceC83974a) {
        this.module = itinScreenModule;
        this.launcherProvider = interfaceC83974a;
    }

    public static C10914x5a6b4f8b create(ItinScreenModule itinScreenModule, InterfaceC83974a<DialogLauncher> interfaceC83974a) {
        return new C10914x5a6b4f8b(itinScreenModule, interfaceC83974a);
    }

    public static IDialogLauncher provideDialogLauncher$project_travelocityRelease(ItinScreenModule itinScreenModule, DialogLauncher dialogLauncher) {
        return (IDialogLauncher) C86010f.m270122e(itinScreenModule.provideDialogLauncher$project_travelocityRelease(dialogLauncher));
    }

    @Override // xt3.InterfaceC83974a
    public IDialogLauncher get() {
        return provideDialogLauncher$project_travelocityRelease(this.module, this.launcherProvider.get());
    }
}
