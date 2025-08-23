package com.expedia.bookings.dagger;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.factory.UDSTypographyFactory;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideUDSTypographyFactory$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10958x6bccb4ba implements InterfaceC86007c<UDSTypographyFactory> {
    private final InterfaceC83974a<AppCompatActivity> activityProvider;
    private final ItinScreenModule module;

    public C10958x6bccb4ba(ItinScreenModule itinScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        this.module = itinScreenModule;
        this.activityProvider = interfaceC83974a;
    }

    public static C10958x6bccb4ba create(ItinScreenModule itinScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        return new C10958x6bccb4ba(itinScreenModule, interfaceC83974a);
    }

    public static UDSTypographyFactory provideUDSTypographyFactory$project_travelocityRelease(ItinScreenModule itinScreenModule, AppCompatActivity appCompatActivity) {
        return (UDSTypographyFactory) C86010f.m270122e(itinScreenModule.provideUDSTypographyFactory$project_travelocityRelease(appCompatActivity));
    }

    @Override // xt3.InterfaceC83974a
    public UDSTypographyFactory get() {
        return provideUDSTypographyFactory$project_travelocityRelease(this.module, this.activityProvider.get());
    }
}
