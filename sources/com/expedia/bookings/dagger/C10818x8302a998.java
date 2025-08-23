package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.utils.SessionCookieController;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.InterceptorModule_ProvideCookieMonitorController$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10818x8302a998 implements InterfaceC86007c<SessionCookieController> {

    /* compiled from: InterceptorModule_ProvideCookieMonitorController$project_travelocityReleaseFactory.java */
    /* renamed from: com.expedia.bookings.dagger.InterceptorModule_ProvideCookieMonitorController$project_travelocityReleaseFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C10818x8302a998 INSTANCE = new C10818x8302a998();

        private InstanceHolder() {
        }
    }

    public static C10818x8302a998 create() {
        return InstanceHolder.INSTANCE;
    }

    public static SessionCookieController provideCookieMonitorController$project_travelocityRelease() {
        return (SessionCookieController) C86010f.m270122e(InterceptorModule.INSTANCE.provideCookieMonitorController$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public SessionCookieController get() {
        return provideCookieMonitorController$project_travelocityRelease();
    }
}
