package com.expedia.bookings.sharedui;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;
import zk2.InterfaceC87968d;

/* renamed from: com.expedia.bookings.sharedui.SharedUIModule_Companion_ProvidesPermissionRequesterHandlerFactory */
/* loaded from: classes5.dex */
public final class C12631xe6c9630e implements InterfaceC86007c<InterfaceC87968d> {
    private final InterfaceC83974a<InterfaceC87968d> noOpPermissionRequesterHandlerImplProvider;
    private final InterfaceC83974a<InterfaceC87968d> permissionRequesterHandlerImplProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public C12631xe6c9630e(InterfaceC83974a<InterfaceC87968d> interfaceC83974a, InterfaceC83974a<InterfaceC87968d> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.permissionRequesterHandlerImplProvider = interfaceC83974a;
        this.noOpPermissionRequesterHandlerImplProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static C12631xe6c9630e create(InterfaceC83974a<InterfaceC87968d> interfaceC83974a, InterfaceC83974a<InterfaceC87968d> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new C12631xe6c9630e(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static InterfaceC87968d providesPermissionRequesterHandler(InterfaceC87968d interfaceC87968d, InterfaceC87968d interfaceC87968d2, TnLEvaluator tnLEvaluator) {
        return (InterfaceC87968d) C86010f.m270122e(SharedUIModule.INSTANCE.providesPermissionRequesterHandler(interfaceC87968d, interfaceC87968d2, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC87968d get() {
        return providesPermissionRequesterHandler(this.permissionRequesterHandlerImplProvider.get(), this.noOpPermissionRequesterHandlerImplProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
