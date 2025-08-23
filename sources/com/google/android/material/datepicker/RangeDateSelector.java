package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18968f;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import p397l3.C42822e;
import vl3.C78027b;

/* loaded from: classes10.dex */
public class RangeDateSelector implements DateSelector<C42822e<Long, Long>> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new C18921c();

    /* renamed from: d */
    public CharSequence f61960d;

    /* renamed from: e */
    public String f61961e;

    /* renamed from: f */
    public final String f61962f = " ";

    /* renamed from: g */
    public Long f61963g = null;

    /* renamed from: h */
    public Long f61964h = null;

    /* renamed from: i */
    public Long f61965i = null;

    /* renamed from: j */
    public Long f61966j = null;

    /* renamed from: k */
    public SimpleDateFormat f61967k;

    /* renamed from: com.google.android.material.datepicker.RangeDateSelector$a */
    public class C18919a extends AbstractC18928e {

        /* renamed from: j */
        public final /* synthetic */ TextInputLayout f61968j;

        /* renamed from: k */
        public final /* synthetic */ TextInputLayout f61969k;

        /* renamed from: l */
        public final /* synthetic */ AbstractC18938o f61970l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18919a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, AbstractC18938o abstractC18938o) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f61968j = textInputLayout2;
            this.f61969k = textInputLayout3;
            this.f61970l = abstractC18938o;
        }

        @Override // com.google.android.material.datepicker.AbstractC18928e
        /* renamed from: d */
        public void mo50682d() {
            RangeDateSelector.this.f61965i = null;
            RangeDateSelector.this.m50681k(this.f61968j, this.f61969k, this.f61970l);
        }

        @Override // com.google.android.material.datepicker.AbstractC18928e
        /* renamed from: e */
        public void mo50683e(Long l14) {
            RangeDateSelector.this.f61965i = l14;
            RangeDateSelector.this.m50681k(this.f61968j, this.f61969k, this.f61970l);
        }
    }

    /* renamed from: com.google.android.material.datepicker.RangeDateSelector$b */
    public class C18920b extends AbstractC18928e {

        /* renamed from: j */
        public final /* synthetic */ TextInputLayout f61972j;

        /* renamed from: k */
        public final /* synthetic */ TextInputLayout f61973k;

        /* renamed from: l */
        public final /* synthetic */ AbstractC18938o f61974l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18920b(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, AbstractC18938o abstractC18938o) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f61972j = textInputLayout2;
            this.f61973k = textInputLayout3;
            this.f61974l = abstractC18938o;
        }

        @Override // com.google.android.material.datepicker.AbstractC18928e
        /* renamed from: d */
        public void mo50682d() {
            RangeDateSelector.this.f61966j = null;
            RangeDateSelector.this.m50681k(this.f61972j, this.f61973k, this.f61974l);
        }

        @Override // com.google.android.material.datepicker.AbstractC18928e
        /* renamed from: e */
        public void mo50683e(Long l14) {
            RangeDateSelector.this.f61966j = l14;
            RangeDateSelector.this.m50681k(this.f61972j, this.f61973k, this.f61974l);
        }
    }

    /* renamed from: com.google.android.material.datepicker.RangeDateSelector$c */
    public class C18921c implements Parcelable.Creator<RangeDateSelector> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector createFromParcel(@NonNull Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            rangeDateSelector.f61963g = (Long) parcel.readValue(Long.class.getClassLoader());
            rangeDateSelector.f61964h = (Long) parcel.readValue(Long.class.getClassLoader());
            return rangeDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector[] newArray(int i14) {
            return new RangeDateSelector[i14];
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: A */
    public View mo50637A(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, @NonNull AbstractC18938o<C42822e<Long, Long>> abstractC18938o) {
        View viewInflate = layoutInflater.inflate(C18818R.layout.mtrl_picker_text_input_date_range, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(C18818R.id.mtrl_picker_text_input_range_start);
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(C18818R.id.mtrl_picker_text_input_range_end);
        textInputLayout.setErrorAccessibilityLiveRegion(0);
        textInputLayout2.setErrorAccessibilityLiveRegion(0);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (C18968f.m51075a()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.f61961e = viewInflate.getResources().getString(C18818R.string.mtrl_picker_invalid_range);
        SimpleDateFormat simpleDateFormatM50800f = this.f61967k;
        boolean z14 = simpleDateFormatM50800f != null;
        if (!z14) {
            simpleDateFormatM50800f = C18942s.m50800f();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatM50800f;
        Long l14 = this.f61963g;
        if (l14 != null) {
            editText.setText(simpleDateFormat.format(l14));
            this.f61965i = this.f61963g;
        }
        Long l15 = this.f61964h;
        if (l15 != null) {
            editText2.setText(simpleDateFormat.format(l15));
            this.f61966j = this.f61964h;
        }
        String pattern = z14 ? simpleDateFormat.toPattern() : C18942s.m50801g(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        textInputLayout2.setPlaceholderText(pattern);
        editText.addTextChangedListener(new C18919a(pattern, simpleDateFormat, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, abstractC18938o));
        editText2.addTextChangedListener(new C18920b(pattern, simpleDateFormat, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, abstractC18938o));
        DateSelector.m50635L0(editText, editText2);
        return viewInflate;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: f */
    public final void m50676f(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.f61961e.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() == null || !" ".contentEquals(textInputLayout2.getError())) {
            return;
        }
        textInputLayout2.setError(null);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C42822e<Long, Long> getSelection() {
        return new C42822e<>(this.f61963g, this.f61964h);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int getDefaultThemeResId(@NonNull Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return C78027b.m245187d(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(C18818R.dimen.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? C18818R.attr.materialCalendarTheme : C18818R.attr.materialCalendarFullscreenTheme, C18933j.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    public Collection<Long> getSelectedDays() {
        ArrayList arrayList = new ArrayList();
        Long l14 = this.f61963g;
        if (l14 != null) {
            arrayList.add(l14);
        }
        Long l15 = this.f61964h;
        if (l15 != null) {
            arrayList.add(l15);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    public Collection<C42822e<Long, Long>> getSelectedRanges() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C42822e(this.f61963g, this.f61964h));
        return arrayList;
    }

    /* renamed from: h */
    public final boolean m50678h(long j14, long j15) {
        return j14 <= j15;
    }

    /* renamed from: i */
    public final void m50679i(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.f61961e);
        textInputLayout2.setError(" ");
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean isSelectionComplete() {
        Long l14 = this.f61963g;
        return (l14 == null || this.f61964h == null || !m50678h(l14.longValue(), this.f61964h.longValue())) ? false : true;
    }

    /* renamed from: j */
    public final void m50680j(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        if (!TextUtils.isEmpty(textInputLayout.getError())) {
            this.f61960d = textInputLayout.getError();
        } else if (TextUtils.isEmpty(textInputLayout2.getError())) {
            this.f61960d = null;
        } else {
            this.f61960d = textInputLayout2.getError();
        }
    }

    /* renamed from: k */
    public final void m50681k(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull AbstractC18938o<C42822e<Long, Long>> abstractC18938o) {
        Long l14 = this.f61965i;
        if (l14 == null || this.f61966j == null) {
            m50676f(textInputLayout, textInputLayout2);
            abstractC18938o.mo50765a();
        } else if (m50678h(l14.longValue(), this.f61966j.longValue())) {
            this.f61963g = this.f61965i;
            this.f61964h = this.f61966j;
            abstractC18938o.mo50766b(getSelection());
        } else {
            m50679i(textInputLayout, textInputLayout2);
            abstractC18938o.mo50765a();
        }
        m50680j(textInputLayout, textInputLayout2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: l */
    public String mo50638l() {
        if (TextUtils.isEmpty(this.f61960d)) {
            return null;
        }
        return this.f61960d.toString();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    /* renamed from: l0 */
    public String mo50639l0(@NonNull Context context) {
        Resources resources = context.getResources();
        C42822e<String, String> c42822eM50703a = C18930g.m50703a(this.f61963g, this.f61964h);
        String str = c42822eM50703a.f170659a;
        String string = str == null ? resources.getString(C18818R.string.mtrl_picker_announce_current_selection_none) : str;
        String str2 = c42822eM50703a.f170660b;
        return resources.getString(C18818R.string.mtrl_picker_announce_current_range_selection, string, str2 == null ? resources.getString(C18818R.string.mtrl_picker_announce_current_selection_none) : str2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void select(long j14) {
        Long l14 = this.f61963g;
        if (l14 == null) {
            this.f61963g = Long.valueOf(j14);
        } else if (this.f61964h == null && m50678h(l14.longValue(), j14)) {
            this.f61964h = Long.valueOf(j14);
        } else {
            this.f61964h = null;
            this.f61963g = Long.valueOf(j14);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        parcel.writeValue(this.f61963g);
        parcel.writeValue(this.f61964h);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    /* renamed from: y0 */
    public String mo50640y0(@NonNull Context context) {
        Resources resources = context.getResources();
        Long l14 = this.f61963g;
        if (l14 == null && this.f61964h == null) {
            return resources.getString(C18818R.string.mtrl_picker_range_header_unselected);
        }
        Long l15 = this.f61964h;
        if (l15 == null) {
            return resources.getString(C18818R.string.mtrl_picker_range_header_only_start_selected, C18930g.m50705c(l14.longValue()));
        }
        if (l14 == null) {
            return resources.getString(C18818R.string.mtrl_picker_range_header_only_end_selected, C18930g.m50705c(l15.longValue()));
        }
        C42822e<String, String> c42822eM50703a = C18930g.m50703a(l14, l15);
        return resources.getString(C18818R.string.mtrl_picker_range_header_selected, c42822eM50703a.f170659a, c42822eM50703a.f170660b);
    }
}
