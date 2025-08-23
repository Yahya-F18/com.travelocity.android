package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* compiled from: TimeSource.java */
/* renamed from: com.google.android.material.datepicker.r */
/* loaded from: classes10.dex */
public class C18941r {

    /* renamed from: c */
    public static final C18941r f62111c = new C18941r(null, null);

    /* renamed from: a */
    public final Long f62112a;

    /* renamed from: b */
    public final TimeZone f62113b;

    public C18941r(Long l14, TimeZone timeZone) {
        this.f62112a = l14;
        this.f62113b = timeZone;
    }

    /* renamed from: c */
    public static C18941r m50792c() {
        return f62111c;
    }

    /* renamed from: a */
    public Calendar m50793a() {
        return m50794b(this.f62113b);
    }

    /* renamed from: b */
    public Calendar m50794b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l14 = this.f62112a;
        if (l14 != null) {
            calendar.setTimeInMillis(l14.longValue());
        }
        return calendar;
    }
}
