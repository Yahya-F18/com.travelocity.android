package com.google.android.material.datepicker;

import android.content.Context;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;
import p397l3.C42822e;

/* compiled from: MonthAdapter.java */
/* renamed from: com.google.android.material.datepicker.m */
/* loaded from: classes10.dex */
public class C18936m extends BaseAdapter {

    /* renamed from: j */
    public static final int f62092j = C18942s.m50806l().getMaximum(4);

    /* renamed from: k */
    public static final int f62093k = (C18942s.m50806l().getMaximum(5) + C18942s.m50806l().getMaximum(7)) - 1;

    /* renamed from: d */
    public final Month f62094d;

    /* renamed from: e */
    public final DateSelector<?> f62095e;

    /* renamed from: f */
    public Collection<Long> f62096f;

    /* renamed from: g */
    public C18925b f62097g;

    /* renamed from: h */
    public final CalendarConstraints f62098h;

    /* renamed from: i */
    public final DayViewDecorator f62099i;

    public C18936m(Month month, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.f62094d = month;
        this.f62095e = dateSelector;
        this.f62098h = calendarConstraints;
        this.f62099i = dayViewDecorator;
        this.f62096f = dateSelector.getSelectedDays();
    }

    /* renamed from: a */
    public int m50768a(int i14) {
        return m50769b() + (i14 - 1);
    }

    /* renamed from: b */
    public int m50769b() {
        return this.f62094d.m50662p(this.f62098h.m50621i());
    }

    /* renamed from: c */
    public final String m50770c(Context context, long j14) {
        return C18930g.m50707e(context, j14, m50779l(j14), m50778k(j14), m50774g(j14));
    }

    @Override // android.widget.Adapter
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i14) {
        if (i14 < m50769b() || i14 > m50780m()) {
            return null;
        }
        return Long.valueOf(this.f62094d.m50663q(m50781n(i14)));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0054  */
    @Override // android.widget.Adapter
    @androidx.annotation.NonNull
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.widget.TextView getView(int r6, android.view.View r7, @androidx.annotation.NonNull android.view.ViewGroup r8) {
        /*
            r5 = this;
            android.content.Context r0 = r8.getContext()
            r5.m50773f(r0)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r7 != 0) goto L1e
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r0 = com.google.android.material.C18818R.layout.mtrl_calendar_day
            android.view.View r7 = r7.inflate(r0, r8, r1)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
        L1e:
            int r7 = r5.m50769b()
            int r7 = r6 - r7
            if (r7 < 0) goto L54
            com.google.android.material.datepicker.Month r8 = r5.f62094d
            int r2 = r8.f61957h
            if (r7 < r2) goto L2d
            goto L54
        L2d:
            r2 = 1
            int r7 = r7 + r2
            r0.setTag(r8)
            android.content.res.Resources r8 = r0.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r4, r3)
            r0.setText(r8)
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto L5d
        L54:
            r7 = 8
            r0.setVisibility(r7)
            r0.setEnabled(r1)
            r7 = -1
        L5d:
            java.lang.Long r6 = r5.getItem(r6)
            if (r6 != 0) goto L64
            return r0
        L64:
            long r1 = r6.longValue()
            r5.m50782o(r0, r1, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.C18936m.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }

    /* renamed from: f */
    public final void m50773f(Context context) {
        if (this.f62097g == null) {
            this.f62097g = new C18925b(context);
        }
    }

    /* renamed from: g */
    public boolean m50774g(long j14) {
        Iterator<C42822e<Long, Long>> it = this.f62095e.getSelectedRanges().iterator();
        while (it.hasNext()) {
            Long l14 = it.next().f170660b;
            if (l14 != null && l14.longValue() == j14) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f62093k;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i14) {
        return i14 / this.f62094d.f61956g;
    }

    /* renamed from: h */
    public boolean m50775h(int i14) {
        return i14 % this.f62094d.f61956g == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* renamed from: i */
    public boolean m50776i(int i14) {
        return (i14 + 1) % this.f62094d.f61956g == 0;
    }

    /* renamed from: j */
    public final boolean m50777j(long j14) {
        Iterator<Long> it = this.f62095e.getSelectedDays().iterator();
        while (it.hasNext()) {
            if (C18942s.m50795a(j14) == C18942s.m50795a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public boolean m50778k(long j14) {
        Iterator<C42822e<Long, Long>> it = this.f62095e.getSelectedRanges().iterator();
        while (it.hasNext()) {
            Long l14 = it.next().f170659a;
            if (l14 != null && l14.longValue() == j14) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public final boolean m50779l(long j14) {
        return C18942s.m50804j().getTimeInMillis() == j14;
    }

    /* renamed from: m */
    public int m50780m() {
        return (m50769b() + this.f62094d.f61957h) - 1;
    }

    /* renamed from: n */
    public int m50781n(int i14) {
        return (i14 - m50769b()) + 1;
    }

    /* renamed from: o */
    public final void m50782o(TextView textView, long j14, int i14) {
        boolean zM50777j;
        C18924a c18924a;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String strM50770c = m50770c(context, j14);
        textView.setContentDescription(strM50770c);
        boolean zIsValid = this.f62098h.m50619g().isValid(j14);
        if (zIsValid) {
            textView.setEnabled(true);
            zM50777j = m50777j(j14);
            textView.setSelected(zM50777j);
            c18924a = zM50777j ? this.f62097g.f61989b : m50779l(j14) ? this.f62097g.f61990c : this.f62097g.f61988a;
        } else {
            zM50777j = false;
            textView.setEnabled(false);
            c18924a = this.f62097g.f61994g;
        }
        boolean z14 = zM50777j;
        DayViewDecorator dayViewDecorator = this.f62099i;
        if (dayViewDecorator == null || i14 == -1) {
            c18924a.m50696d(textView);
            return;
        }
        Month month = this.f62094d;
        int i15 = month.f61955f;
        int i16 = month.f61954e;
        c18924a.m50697e(textView, dayViewDecorator.m50646a(context, i15, i16, i14, zIsValid, z14));
        textView.setCompoundDrawables(this.f62099i.m50648c(context, i15, i16, i14, zIsValid, z14), this.f62099i.m50650e(context, i15, i16, i14, zIsValid, z14), this.f62099i.m50649d(context, i15, i16, i14, zIsValid, z14), this.f62099i.m50647b(context, i15, i16, i14, zIsValid, z14));
        textView.setContentDescription(this.f62099i.m50651f(context, i15, i16, i14, zIsValid, z14, strM50770c));
    }

    /* renamed from: p */
    public final void m50783p(MaterialCalendarGridView materialCalendarGridView, long j14) {
        if (Month.m50659i(j14).equals(this.f62094d)) {
            int iM50664r = this.f62094d.m50664r(j14);
            m50782o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().m50768a(iM50664r) - materialCalendarGridView.getFirstVisiblePosition()), j14, iM50664r);
        }
    }

    /* renamed from: q */
    public void m50784q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.f62096f.iterator();
        while (it.hasNext()) {
            m50783p(materialCalendarGridView, it.next().longValue());
        }
        DateSelector<?> dateSelector = this.f62095e;
        if (dateSelector != null) {
            Iterator<Long> it4 = dateSelector.getSelectedDays().iterator();
            while (it4.hasNext()) {
                m50783p(materialCalendarGridView, it4.next().longValue());
            }
            this.f62096f = this.f62095e.getSelectedDays();
        }
    }

    /* renamed from: r */
    public boolean m50785r(int i14) {
        return i14 >= m50769b() && i14 <= m50780m();
    }
}
