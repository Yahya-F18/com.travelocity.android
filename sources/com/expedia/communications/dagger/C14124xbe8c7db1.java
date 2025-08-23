package com.expedia.communications.dagger;

import wt2.C80866a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationCenterInboxModule_Companion_ProvidesIntentLauncherFactory */
/* loaded from: classes5.dex */
public final class C14124xbe8c7db1 implements InterfaceC86007c<C80866a> {

    /* renamed from: com.expedia.communications.dagger.CommunicationCenterInboxModule_Companion_ProvidesIntentLauncherFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C14124xbe8c7db1 INSTANCE = new C14124xbe8c7db1();

        private InstanceHolder() {
        }
    }

    public static C14124xbe8c7db1 create() {
        return InstanceHolder.INSTANCE;
    }

    public static C80866a providesIntentLauncher() {
        return (C80866a) C86010f.m270122e(CommunicationCenterInboxModule.INSTANCE.providesIntentLauncher());
    }

    @Override // xt3.InterfaceC83974a
    public C80866a get() {
        return providesIntentLauncher();
    }
}
