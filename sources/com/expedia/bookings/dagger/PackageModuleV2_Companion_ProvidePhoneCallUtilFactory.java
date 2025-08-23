package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.PhoneCallUtil;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageModuleV2_Companion_ProvidePhoneCallUtilFactory implements InterfaceC86007c<PhoneCallUtil> {
    private final InterfaceC83974a<Context> contextProvider;

    public PackageModuleV2_Companion_ProvidePhoneCallUtilFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static PackageModuleV2_Companion_ProvidePhoneCallUtilFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new PackageModuleV2_Companion_ProvidePhoneCallUtilFactory(interfaceC83974a);
    }

    public static PhoneCallUtil providePhoneCallUtil(Context context) {
        return (PhoneCallUtil) C86010f.m270122e(PackageModuleV2.INSTANCE.providePhoneCallUtil(context));
    }

    @Override // xt3.InterfaceC83974a
    public PhoneCallUtil get() {
        return providePhoneCallUtil(this.contextProvider.get());
    }
}
