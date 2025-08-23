package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import java.util.Calendar;
import java.util.Locale;

/* compiled from: DaysOfWeekAdapter.java */
/* renamed from: com.google.android.material.datepicker.h */
/* loaded from: classes10.dex */
public class C18931h extends BaseAdapter {

    /* renamed from: g */
    public static final int f62007g = 4;

    /* renamed from: d */
    @NonNull
    public final Calendar f62008d;

    /* renamed from: e */
    public final int f62009e;

    /* renamed from: f */
    public final int f62010f;

    public C18931h() {
        Calendar calendarM50806l = C18942s.m50806l();
        this.f62008d = calendarM50806l;
        this.f62009e = calendarM50806l.getMaximum(7);
        this.f62010f = calendarM50806l.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i14) {
        if (i14 >= this.f62009e) {
            return null;
        }
        return Integer.valueOf(m50721b(i14));
    }

    /* renamed from: b */
    public final int m50721b(int i14) {
        int i15 = i14 + this.f62010f;
        int i16 = this.f62009e;
        return i15 > i16 ? i15 - i16 : i15;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f62009e;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i14) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i14, View view, @NonNull ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C18818R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        this.f62008d.set(7, m50721b(i14));
        textView.setText(this.f62008d.getDisplayName(7, f62007g, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(C18818R.string.mtrl_picker_day_of_week_column_header), this.f62008d.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public C18931h(int i14) {
        Calendar calendarM50806l = C18942s.m50806l();
        this.f62008d = calendarM50806l;
        this.f62009e = calendarM50806l.getMaximum(7);
        this.f62010f = i14;
    }
}
