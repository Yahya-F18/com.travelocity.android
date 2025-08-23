package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.C18818R;
import com.google.android.material.datepicker.C18932i;
import p423m3.C46023c1;

/* compiled from: MonthsPagerAdapter.java */
/* renamed from: com.google.android.material.datepicker.n */
/* loaded from: classes10.dex */
public class C18937n extends RecyclerView.AbstractC4670h<b> {

    /* renamed from: d */
    @NonNull
    public final CalendarConstraints f62100d;

    /* renamed from: e */
    public final DateSelector<?> f62101e;

    /* renamed from: f */
    public final DayViewDecorator f62102f;

    /* renamed from: g */
    public final C18932i.m f62103g;

    /* renamed from: h */
    public final int f62104h;

    /* compiled from: MonthsPagerAdapter.java */
    /* renamed from: com.google.android.material.datepicker.n$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: d */
        public final /* synthetic */ MaterialCalendarGridView f62105d;

        public a(MaterialCalendarGridView materialCalendarGridView) {
            this.f62105d = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i14, long j14) {
            if (this.f62105d.getAdapter().m50785r(i14)) {
                C18937n.this.f62103g.onDayClick(this.f62105d.getAdapter().getItem(i14).longValue());
            }
        }
    }

    /* compiled from: MonthsPagerAdapter.java */
    /* renamed from: com.google.android.material.datepicker.n$b */
    public static class b extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public final TextView f62107d;

        /* renamed from: e */
        public final MaterialCalendarGridView f62108e;

        public b(@NonNull LinearLayout linearLayout, boolean z14) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(C18818R.id.month_title);
            this.f62107d = textView;
            C46023c1.m145023o0(textView, true);
            this.f62108e = (MaterialCalendarGridView) linearLayout.findViewById(C18818R.id.month_grid);
            if (z14) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public C18937n(@NonNull Context context, DateSelector<?> dateSelector, @NonNull CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator, C18932i.m mVar) {
        Month monthM50624n = calendarConstraints.m50624n();
        Month monthM50620h = calendarConstraints.m50620h();
        Month monthM50623k = calendarConstraints.m50623k();
        if (monthM50624n.compareTo(monthM50623k) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (monthM50623k.compareTo(monthM50620h) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f62104h = (C18936m.f62092j * C18932i.getDayHeight(context)) + (C18933j.m50755v(context) ? C18932i.getDayHeight(context) : 0);
        this.f62100d = calendarConstraints;
        this.f62101e = dateSelector;
        this.f62102f = dayViewDecorator;
        this.f62103g = mVar;
        setHasStableIds(true);
    }

    @NonNull
    /* renamed from: b */
    public Month m50787b(int i14) {
        return this.f62100d.m50624n().m50667u(i14);
    }

    @NonNull
    /* renamed from: c */
    public CharSequence m50788c(int i14) {
        return m50787b(i14).m50665s();
    }

    /* renamed from: d */
    public int m50789d(@NonNull Month month) {
        return this.f62100d.m50624n().m50668w(month);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i14) {
        Month monthM50667u = this.f62100d.m50624n().m50667u(i14);
        bVar.f62107d.setText(monthM50667u.m50665s());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f62108e.findViewById(C18818R.id.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !monthM50667u.equals(materialCalendarGridView.getAdapter().f62094d)) {
            C18936m c18936m = new C18936m(monthM50667u, this.f62101e, this.f62100d, this.f62102f);
            materialCalendarGridView.setNumColumns(monthM50667u.f61956g);
            materialCalendarGridView.setAdapter((ListAdapter) c18936m);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().m50784q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i14) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(C18818R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!C18933j.m50755v(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.C4679q(-1, this.f62104h));
        return new b(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f62100d.m50622j();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public long getItemId(int i14) {
        return this.f62100d.m50624n().m50667u(i14).m50666t();
    }
}
