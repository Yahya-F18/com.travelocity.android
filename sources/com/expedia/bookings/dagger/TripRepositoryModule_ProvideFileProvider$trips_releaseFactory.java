package com.expedia.bookings.dagger;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import kotlin.jvm.functions.Function2;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripRepositoryModule_ProvideFileProvider$trips_releaseFactory implements InterfaceC86007c<Function2<String, File, Uri>> {
    private final InterfaceC83974a<Context> contextProvider;
    private final TripRepositoryModule module;

    public TripRepositoryModule_ProvideFileProvider$trips_releaseFactory(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = tripRepositoryModule;
        this.contextProvider = interfaceC83974a;
    }

    public static TripRepositoryModule_ProvideFileProvider$trips_releaseFactory create(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new TripRepositoryModule_ProvideFileProvider$trips_releaseFactory(tripRepositoryModule, interfaceC83974a);
    }

    public static Function2<String, File, Uri> provideFileProvider$trips_release(TripRepositoryModule tripRepositoryModule, Context context) {
        return (Function2) C86010f.m270122e(tripRepositoryModule.provideFileProvider$trips_release(context));
    }

    @Override // xt3.InterfaceC83974a
    public Function2<String, File, Uri> get() {
        return provideFileProvider$trips_release(this.module, this.contextProvider.get());
    }
}
