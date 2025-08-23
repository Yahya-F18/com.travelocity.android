package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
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
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new C18923b();

    /* renamed from: d */
    public CharSequence f61976d;

    /* renamed from: e */
    public Long f61977e;

    /* renamed from: f */
    public SimpleDateFormat f61978f;

    /* renamed from: com.google.android.material.datepicker.SingleDateSelector$a */
    public class C18922a extends AbstractC18928e {

        /* renamed from: j */
        public final /* synthetic */ AbstractC18938o f61979j;

        /* renamed from: k */
        public final /* synthetic */ TextInputLayout f61980k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18922a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, AbstractC18938o abstractC18938o, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f61979j = abstractC18938o;
            this.f61980k = textInputLayout2;
        }

        @Override // com.google.android.material.datepicker.AbstractC18928e
        /* renamed from: d */
        public void mo50682d() {
            SingleDateSelector.this.f61976d = this.f61980k.getError();
            this.f61979j.mo50765a();
        }

        @Override // com.google.android.material.datepicker.AbstractC18928e
        /* renamed from: e */
        public void mo50683e(Long l14) {
            if (l14 == null) {
                SingleDateSelector.this.m50689d();
            } else {
                SingleDateSelector.this.select(l14.longValue());
            }
            SingleDateSelector.this.f61976d = null;
            this.f61979j.mo50766b(SingleDateSelector.this.getSelection());
        }
    }

    /* renamed from: com.google.android.material.datepicker.SingleDateSelector$b */
    public class C18923b implements Parcelable.Creator<SingleDateSelector> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector createFromParcel(@NonNull Parcel parcel) {
            SingleDateSelector singleDateSelector = new SingleDateSelector();
            singleDateSelector.f61977e = (Long) parcel.readValue(Long.class.getClassLoader());
            return singleDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector[] newArray(int i14) {
            return new SingleDateSelector[i14];
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: A */
    public View mo50637A(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, @NonNull AbstractC18938o<Long> abstractC18938o) {
        View viewInflate = layoutInflater.inflate(C18818R.layout.mtrl_picker_text_input_date, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(C18818R.id.mtrl_picker_text_input_date);
        textInputLayout.setErrorAccessibilityLiveRegion(0);
        EditText editText = textInputLayout.getEditText();
        if (C18968f.m51075a()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormatM50800f = this.f61978f;
        boolean z14 = simpleDateFormatM50800f != null;
        if (!z14) {
            simpleDateFormatM50800f = C18942s.m50800f();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatM50800f;
        String pattern = z14 ? simpleDateFormat.toPattern() : C18942s.m50801g(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        Long l14 = this.f61977e;
        if (l14 != null) {
            editText.setText(simpleDateFormat.format(l14));
        }
        editText.addTextChangedListener(new C18922a(pattern, simpleDateFormat, textInputLayout, calendarConstraints, abstractC18938o, textInputLayout));
        DateSelector.m50635L0(editText);
        return viewInflate;
    }

    /* renamed from: d */
    public final void m50689d() {
        this.f61977e = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Long getSelection() {
        return this.f61977e;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int getDefaultThemeResId(Context context) {
        return C78027b.m245187d(context, C18818R.attr.materialCalendarTheme, C18933j.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    public Collection<Long> getSelectedDays() {
        ArrayList arrayList = new ArrayList();
        Long l14 = this.f61977e;
        if (l14 != null) {
            arrayList.add(l14);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    public Collection<C42822e<Long, Long>> getSelectedRanges() {
        return new ArrayList();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean isSelectionComplete() {
        return this.f61977e != null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: l */
    public String mo50638l() {
        if (TextUtils.isEmpty(this.f61976d)) {
            return null;
        }
        return this.f61976d.toString();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    /* renamed from: l0 */
    public String mo50639l0(@NonNull Context context) {
        Resources resources = context.getResources();
        Long l14 = this.f61977e;
        return resources.getString(C18818R.string.mtrl_picker_announce_current_selection, l14 == null ? resources.getString(C18818R.string.mtrl_picker_announce_current_selection_none) : C18930g.m50715m(l14.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void select(long j14) {
        this.f61977e = Long.valueOf(j14);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        parcel.writeValue(this.f61977e);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    /* renamed from: y0 */
    public String mo50640y0(@NonNull Context context) {
        Resources resources = context.getResources();
        Long l14 = this.f61977e;
        if (l14 == null) {
            return resources.getString(C18818R.string.mtrl_picker_date_header_unselected);
        }
        return resources.getString(C18818R.string.mtrl_picker_date_header_selected, C18930g.m50715m(l14.longValue()));
    }
}
