package com.expedia.bookings.dagger;

import com.expedia.p125lx.searchresults.onekey.OneKeyBannerInteraction;
import vt3.C78331a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXModule_ProvideLxSwpAppliedSubjectFactory implements InterfaceC86007c<C78331a<OneKeyBannerInteraction>> {

    public static final class InstanceHolder {
        private static final LXModule_ProvideLxSwpAppliedSubjectFactory INSTANCE = new LXModule_ProvideLxSwpAppliedSubjectFactory();

        private InstanceHolder() {
        }
    }

    public static LXModule_ProvideLxSwpAppliedSubjectFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static C78331a<OneKeyBannerInteraction> provideLxSwpAppliedSubject() {
        return (C78331a) C86010f.m270122e(LXModule.INSTANCE.provideLxSwpAppliedSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78331a<OneKeyBannerInteraction> get() {
        return provideLxSwpAppliedSubject();
    }
}
