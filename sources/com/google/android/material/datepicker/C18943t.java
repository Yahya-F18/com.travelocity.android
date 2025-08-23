package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.C18818R;
import com.google.android.material.datepicker.C18932i;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: YearGridAdapter.java */
/* renamed from: com.google.android.material.datepicker.t */
/* loaded from: classes10.dex */
public class C18943t extends RecyclerView.AbstractC4670h<b> {

    /* renamed from: d */
    public final C18932i<?> f62115d;

    /* compiled from: YearGridAdapter.java */
    /* renamed from: com.google.android.material.datepicker.t$a */
    public class a implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ int f62116d;

        public a(int i14) {
            this.f62116d = i14;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C18943t.this.f62115d.m50731B(C18943t.this.f62115d.m50738q().m50618f(Month.m50658b(this.f62116d, C18943t.this.f62115d.m50740s().f61954e)));
            C18943t.this.f62115d.m50732F(C18932i.l.DAY);
        }
    }

    /* compiled from: YearGridAdapter.java */
    /* renamed from: com.google.android.material.datepicker.t$b */
    public static class b extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public final TextView f62118d;

        public b(TextView textView) {
            super(textView);
            this.f62118d = textView;
        }
    }

    public C18943t(C18932i<?> c18932i) {
        this.f62115d = c18932i;
    }

    @NonNull
    /* renamed from: b */
    public final View.OnClickListener m50812b(int i14) {
        return new a(i14);
    }

    /* renamed from: c */
    public int m50813c(int i14) {
        return i14 - this.f62115d.m50738q().m50624n().f61955f;
    }

    /* renamed from: d */
    public int m50814d(int i14) {
        return this.f62115d.m50738q().m50624n().f61955f + i14;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i14) {
        int iM50814d = m50814d(i14);
        bVar.f62118d.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iM50814d)));
        TextView textView = bVar.f62118d;
        textView.setContentDescription(C18930g.m50713k(textView.getContext(), iM50814d));
        C18925b c18925bM50739r = this.f62115d.m50739r();
        Calendar calendarM50804j = C18942s.m50804j();
        C18924a c18924a = calendarM50804j.get(1) == iM50814d ? c18925bM50739r.f61993f : c18925bM50739r.f61991d;
        Iterator<Long> it = this.f62115d.m50741t().getSelectedDays().iterator();
        while (it.hasNext()) {
            calendarM50804j.setTimeInMillis(it.next().longValue());
            if (calendarM50804j.get(1) == iM50814d) {
                c18924a = c18925bM50739r.f61992e;
            }
        }
        c18924a.m50696d(bVar.f62118d);
        bVar.f62118d.setOnClickListener(m50812b(iM50814d));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i14) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C18818R.layout.mtrl_calendar_year, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f62115d.m50738q().m50625o();
    }
}
