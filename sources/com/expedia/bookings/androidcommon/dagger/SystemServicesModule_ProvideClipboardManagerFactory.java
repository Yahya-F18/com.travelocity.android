package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.ClipboardManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SystemServicesModule_ProvideClipboardManagerFactory implements InterfaceC86007c<ClipboardManager> {
    private final InterfaceC83974a<Context> contextProvider;

    public SystemServicesModule_ProvideClipboardManagerFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static SystemServicesModule_ProvideClipboardManagerFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new SystemServicesModule_ProvideClipboardManagerFactory(interfaceC83974a);
    }

    public static ClipboardManager provideClipboardManager(Context context) {
        return (ClipboardManager) C86010f.m270122e(SystemServicesModule.INSTANCE.provideClipboardManager(context));
    }

    @Override // xt3.InterfaceC83974a
    public ClipboardManager get() {
        return provideClipboardManager(this.contextProvider.get());
    }
}
