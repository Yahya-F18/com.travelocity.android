package com.google.android.material.datepicker;

import android.content.Context;
import com.google.android.material.C18818R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import p397l3.C42822e;

/* compiled from: DateStrings.java */
/* renamed from: com.google.android.material.datepicker.g */
/* loaded from: classes10.dex */
public class C18930g {
    /* renamed from: a */
    public static C42822e<String, String> m50703a(Long l14, Long l15) {
        return m50704b(l14, l15, null);
    }

    /* renamed from: b */
    public static C42822e<String, String> m50704b(Long l14, Long l15, SimpleDateFormat simpleDateFormat) {
        if (l14 == null && l15 == null) {
            return C42822e.m135050a(null, null);
        }
        if (l14 == null) {
            return C42822e.m135050a(null, m50706d(l15.longValue(), simpleDateFormat));
        }
        if (l15 == null) {
            return C42822e.m135050a(m50706d(l14.longValue(), simpleDateFormat), null);
        }
        Calendar calendarM50804j = C18942s.m50804j();
        Calendar calendarM50806l = C18942s.m50806l();
        calendarM50806l.setTimeInMillis(l14.longValue());
        Calendar calendarM50806l2 = C18942s.m50806l();
        calendarM50806l2.setTimeInMillis(l15.longValue());
        if (simpleDateFormat != null) {
            return C42822e.m135050a(simpleDateFormat.format(new Date(l14.longValue())), simpleDateFormat.format(new Date(l15.longValue())));
        }
        return calendarM50806l.get(1) == calendarM50806l2.get(1) ? calendarM50806l.get(1) == calendarM50804j.get(1) ? C42822e.m135050a(m50709g(l14.longValue(), Locale.getDefault()), m50709g(l15.longValue(), Locale.getDefault())) : C42822e.m135050a(m50709g(l14.longValue(), Locale.getDefault()), m50716n(l15.longValue(), Locale.getDefault())) : C42822e.m135050a(m50716n(l14.longValue(), Locale.getDefault()), m50716n(l15.longValue(), Locale.getDefault()));
    }

    /* renamed from: c */
    public static String m50705c(long j14) {
        return m50706d(j14, null);
    }

    /* renamed from: d */
    public static String m50706d(long j14, SimpleDateFormat simpleDateFormat) {
        return simpleDateFormat != null ? simpleDateFormat.format(new Date(j14)) : m50719q(j14) ? m50708f(j14) : m50715m(j14);
    }

    /* renamed from: e */
    public static String m50707e(Context context, long j14, boolean z14, boolean z15, boolean z16) {
        String strM50712j = m50712j(j14);
        if (z14) {
            strM50712j = String.format(context.getString(C18818R.string.mtrl_picker_today_description), strM50712j);
        }
        return z15 ? String.format(context.getString(C18818R.string.mtrl_picker_start_date_description), strM50712j) : z16 ? String.format(context.getString(C18818R.string.mtrl_picker_end_date_description), strM50712j) : strM50712j;
    }

    /* renamed from: f */
    public static String m50708f(long j14) {
        return m50709g(j14, Locale.getDefault());
    }

    /* renamed from: g */
    public static String m50709g(long j14, Locale locale) {
        return C18942s.m50796b(locale).format(new Date(j14));
    }

    /* renamed from: h */
    public static String m50710h(long j14) {
        return m50711i(j14, Locale.getDefault());
    }

    /* renamed from: i */
    public static String m50711i(long j14, Locale locale) {
        return C18942s.m50797c(locale).format(new Date(j14));
    }

    /* renamed from: j */
    public static String m50712j(long j14) {
        return m50719q(j14) ? m50710h(j14) : m50717o(j14);
    }

    /* renamed from: k */
    public static String m50713k(Context context, int i14) {
        return C18942s.m50804j().get(1) == i14 ? String.format(context.getString(C18818R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i14)) : String.format(context.getString(C18818R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i14));
    }

    /* renamed from: l */
    public static String m50714l(long j14) {
        return C18942s.m50810p(Locale.getDefault()).format(new Date(j14));
    }

    /* renamed from: m */
    public static String m50715m(long j14) {
        return m50716n(j14, Locale.getDefault());
    }

    /* renamed from: n */
    public static String m50716n(long j14, Locale locale) {
        return C18942s.m50808n(locale).format(new Date(j14));
    }

    /* renamed from: o */
    public static String m50717o(long j14) {
        return m50718p(j14, Locale.getDefault());
    }

    /* renamed from: p */
    public static String m50718p(long j14, Locale locale) {
        return C18942s.m50809o(locale).format(new Date(j14));
    }

    /* renamed from: q */
    public static boolean m50719q(long j14) {
        Calendar calendarM50804j = C18942s.m50804j();
        Calendar calendarM50806l = C18942s.m50806l();
        calendarM50806l.setTimeInMillis(j14);
        return calendarM50804j.get(1) == calendarM50806l.get(1);
    }
}
