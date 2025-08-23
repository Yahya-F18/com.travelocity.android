package com.expedia.p125lx.dependency.dagger;

import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.p125lx.tracking.LXCalendarTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class LXTrackingModule_ProvideLXCalendarTrackingFactory implements InterfaceC86007c<CalendarTracking> {
    private final InterfaceC83974a<LXCalendarTracking> calendarTrackingProvider;

    public LXTrackingModule_ProvideLXCalendarTrackingFactory(InterfaceC83974a<LXCalendarTracking> interfaceC83974a) {
        this.calendarTrackingProvider = interfaceC83974a;
    }

    public static LXTrackingModule_ProvideLXCalendarTrackingFactory create(InterfaceC83974a<LXCalendarTracking> interfaceC83974a) {
        return new LXTrackingModule_ProvideLXCalendarTrackingFactory(interfaceC83974a);
    }

    public static CalendarTracking provideLXCalendarTracking(LXCalendarTracking lXCalendarTracking) {
        return (CalendarTracking) C86010f.m270122e(LXTrackingModule.INSTANCE.provideLXCalendarTracking(lXCalendarTracking));
    }

    @Override // xt3.InterfaceC83974a
    public CalendarTracking get() {
        return provideLXCalendarTracking(this.calendarTrackingProvider.get());
    }
}
