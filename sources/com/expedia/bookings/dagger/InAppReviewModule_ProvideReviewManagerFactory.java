package com.expedia.bookings.dagger;

import android.content.Context;
import com.google.android.play.core.review.InterfaceC19173a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InAppReviewModule_ProvideReviewManagerFactory implements InterfaceC86007c<InterfaceC19173a> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InAppReviewModule module;

    public InAppReviewModule_ProvideReviewManagerFactory(InAppReviewModule inAppReviewModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = inAppReviewModule;
        this.contextProvider = interfaceC83974a;
    }

    public static InAppReviewModule_ProvideReviewManagerFactory create(InAppReviewModule inAppReviewModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new InAppReviewModule_ProvideReviewManagerFactory(inAppReviewModule, interfaceC83974a);
    }

    public static InterfaceC19173a provideReviewManager(InAppReviewModule inAppReviewModule, Context context) {
        return (InterfaceC19173a) C86010f.m270122e(inAppReviewModule.provideReviewManager(context));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC19173a get() {
        return provideReviewManager(this.module, this.contextProvider.get());
    }
}
