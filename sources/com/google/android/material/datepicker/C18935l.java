package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.Iterator;

/* compiled from: MaterialTextInputPicker.java */
/* renamed from: com.google.android.material.datepicker.l */
/* loaded from: classes10.dex */
public final class C18935l<S> extends AbstractC18939p<S> {

    /* renamed from: e */
    public int f62088e;

    /* renamed from: f */
    public DateSelector<S> f62089f;

    /* renamed from: g */
    public CalendarConstraints f62090g;

    /* compiled from: MaterialTextInputPicker.java */
    /* renamed from: com.google.android.material.datepicker.l$a */
    public class a extends AbstractC18938o<S> {
        public a() {
        }

        @Override // com.google.android.material.datepicker.AbstractC18938o
        /* renamed from: a */
        public void mo50765a() {
            Iterator<AbstractC18938o<S>> it = C18935l.this.f62109d.iterator();
            while (it.hasNext()) {
                it.next().mo50765a();
            }
        }

        @Override // com.google.android.material.datepicker.AbstractC18938o
        /* renamed from: b */
        public void mo50766b(S s14) {
            Iterator<AbstractC18938o<S>> it = C18935l.this.f62109d.iterator();
            while (it.hasNext()) {
                it.next().mo50766b(s14);
            }
        }
    }

    @NonNull
    /* renamed from: d */
    public static <T> C18935l<T> m50767d(DateSelector<T> dateSelector, int i14, @NonNull CalendarConstraints calendarConstraints) {
        C18935l<T> c18935l = new C18935l<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i14);
        bundle.putParcelable("DATE_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        c18935l.setArguments(bundle);
        return c18935l;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f62088e = bundle.getInt("THEME_RES_ID_KEY");
        this.f62089f = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f62090g = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f62089f.mo50637A(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f62088e)), viewGroup, bundle, this.f62090g, new a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f62088e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f62089f);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f62090g);
    }
}
