package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import androidx.core.app.C3747q;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.androidcommon.dagger.AndroidCommonHelperModule_ProvideNotificationManagerCompatFactory */
/* loaded from: classes3.dex */
public final class C10176xa6ec315c implements InterfaceC86007c<C3747q> {
    private final InterfaceC83974a<Context> contextProvider;

    public C10176xa6ec315c(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static C10176xa6ec315c create(InterfaceC83974a<Context> interfaceC83974a) {
        return new C10176xa6ec315c(interfaceC83974a);
    }

    public static C3747q provideNotificationManagerCompat(Context context) {
        return (C3747q) C86010f.m270122e(AndroidCommonHelperModule.INSTANCE.provideNotificationManagerCompat(context));
    }

    @Override // xt3.InterfaceC83974a
    public C3747q get() {
        return provideNotificationManagerCompat(this.contextProvider.get());
    }
}
