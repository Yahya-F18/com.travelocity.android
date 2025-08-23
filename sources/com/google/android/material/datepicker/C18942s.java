package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.content.res.Resources;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import com.google.android.material.C18818R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: UtcDates.java */
/* renamed from: com.google.android.material.datepicker.s */
/* loaded from: classes10.dex */
public class C18942s {

    /* renamed from: a */
    public static AtomicReference<C18941r> f62114a = new AtomicReference<>();

    /* renamed from: a */
    public static long m50795a(long j14) {
        Calendar calendarM50806l = m50806l();
        calendarM50806l.setTimeInMillis(j14);
        return m50799e(calendarM50806l).getTimeInMillis();
    }

    @TargetApi(24)
    /* renamed from: b */
    public static DateFormat m50796b(Locale locale) {
        return m50798d("MMMd", locale);
    }

    @TargetApi(24)
    /* renamed from: c */
    public static DateFormat m50797c(Locale locale) {
        return m50798d("MMMEd", locale);
    }

    @TargetApi(24)
    /* renamed from: d */
    public static DateFormat m50798d(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(m50805k());
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    /* renamed from: e */
    public static Calendar m50799e(Calendar calendar) {
        Calendar calendarM50807m = m50807m(calendar);
        Calendar calendarM50806l = m50806l();
        calendarM50806l.set(calendarM50807m.get(1), calendarM50807m.get(2), calendarM50807m.get(5));
        return calendarM50806l;
    }

    /* renamed from: f */
    public static SimpleDateFormat m50800f() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(((SimpleDateFormat) java.text.DateFormat.getDateInstance(3, Locale.getDefault())).toPattern().replaceAll("\\s+", ""), Locale.getDefault());
        simpleDateFormat.setTimeZone(m50803i());
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    /* renamed from: g */
    public static String m50801g(Resources resources, SimpleDateFormat simpleDateFormat) throws Resources.NotFoundException {
        String pattern = simpleDateFormat.toPattern();
        String string = resources.getString(C18818R.string.mtrl_picker_text_input_year_abbr);
        String string2 = resources.getString(C18818R.string.mtrl_picker_text_input_month_abbr);
        String string3 = resources.getString(C18818R.string.mtrl_picker_text_input_day_abbr);
        if (pattern.replaceAll("[^y]", "").length() == 1) {
            pattern = pattern.replace("y", "yyyy");
        }
        return pattern.replace("d", string3).replace("M", string2).replace("y", string);
    }

    /* renamed from: h */
    public static C18941r m50802h() {
        C18941r c18941r = f62114a.get();
        return c18941r == null ? C18941r.m50792c() : c18941r;
    }

    /* renamed from: i */
    public static TimeZone m50803i() {
        return TimeZone.getTimeZone("UTC");
    }

    /* renamed from: j */
    public static Calendar m50804j() {
        Calendar calendarM50793a = m50802h().m50793a();
        calendarM50793a.set(11, 0);
        calendarM50793a.set(12, 0);
        calendarM50793a.set(13, 0);
        calendarM50793a.set(14, 0);
        calendarM50793a.setTimeZone(m50803i());
        return calendarM50793a;
    }

    @TargetApi(24)
    /* renamed from: k */
    public static android.icu.util.TimeZone m50805k() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* renamed from: l */
    public static Calendar m50806l() {
        return m50807m(null);
    }

    /* renamed from: m */
    public static Calendar m50807m(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m50803i());
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }

    @TargetApi(24)
    /* renamed from: n */
    public static DateFormat m50808n(Locale locale) {
        return m50798d("yMMMd", locale);
    }

    @TargetApi(24)
    /* renamed from: o */
    public static DateFormat m50809o(Locale locale) {
        return m50798d("yMMMEd", locale);
    }

    @TargetApi(24)
    /* renamed from: p */
    public static DateFormat m50810p(Locale locale) {
        return m50798d("yMMMM", locale);
    }
}
