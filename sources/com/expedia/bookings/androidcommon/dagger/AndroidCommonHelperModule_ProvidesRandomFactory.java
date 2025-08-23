package com.expedia.bookings.androidcommon.dagger;

import kotlin.random.Random;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AndroidCommonHelperModule_ProvidesRandomFactory implements InterfaceC86007c<Random> {

    public static final class InstanceHolder {
        private static final AndroidCommonHelperModule_ProvidesRandomFactory INSTANCE = new AndroidCommonHelperModule_ProvidesRandomFactory();

        private InstanceHolder() {
        }
    }

    public static AndroidCommonHelperModule_ProvidesRandomFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Random providesRandom() {
        return (Random) C86010f.m270122e(AndroidCommonHelperModule.INSTANCE.providesRandom());
    }

    @Override // xt3.InterfaceC83974a
    public Random get() {
        return providesRandom();
    }
}
