package com.expedia.bookings.dagger;

import java.util.Calendar;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CopyrightModule_ProvideCalendarFactory implements InterfaceC86007c<Calendar> {
    private final CopyrightModule module;

    public CopyrightModule_ProvideCalendarFactory(CopyrightModule copyrightModule) {
        this.module = copyrightModule;
    }

    public static CopyrightModule_ProvideCalendarFactory create(CopyrightModule copyrightModule) {
        return new CopyrightModule_ProvideCalendarFactory(copyrightModule);
    }

    public static Calendar provideCalendar(CopyrightModule copyrightModule) {
        return (Calendar) C86010f.m270122e(copyrightModule.provideCalendar());
    }

    @Override // xt3.InterfaceC83974a
    public Calendar get() {
        return provideCalendar(this.module);
    }
}
