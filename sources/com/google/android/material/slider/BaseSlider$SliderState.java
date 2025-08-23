package com.google.android.material.slider;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* loaded from: classes10.dex */
class BaseSlider$SliderState extends View.BaseSavedState {
    public static final Parcelable.Creator<BaseSlider$SliderState> CREATOR = new C19012a();

    /* renamed from: d */
    public float f62706d;

    /* renamed from: e */
    public float f62707e;

    /* renamed from: f */
    public ArrayList<Float> f62708f;

    /* renamed from: g */
    public float f62709g;

    /* renamed from: h */
    public boolean f62710h;

    /* renamed from: com.google.android.material.slider.BaseSlider$SliderState$a */
    public class C19012a implements Parcelable.Creator<BaseSlider$SliderState> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaseSlider$SliderState createFromParcel(@NonNull Parcel parcel) {
            return new BaseSlider$SliderState(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BaseSlider$SliderState[] newArray(int i14) {
            return new BaseSlider$SliderState[i14];
        }
    }

    public /* synthetic */ BaseSlider$SliderState(Parcel parcel, C19014a c19014a) {
        this(parcel);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        super.writeToParcel(parcel, i14);
        parcel.writeFloat(this.f62706d);
        parcel.writeFloat(this.f62707e);
        parcel.writeList(this.f62708f);
        parcel.writeFloat(this.f62709g);
        parcel.writeBooleanArray(new boolean[]{this.f62710h});
    }

    public BaseSlider$SliderState(@NonNull Parcel parcel) {
        super(parcel);
        this.f62706d = parcel.readFloat();
        this.f62707e = parcel.readFloat();
        ArrayList<Float> arrayList = new ArrayList<>();
        this.f62708f = arrayList;
        parcel.readList(arrayList, Float.class.getClassLoader());
        this.f62709g = parcel.readFloat();
        this.f62710h = parcel.createBooleanArray()[0];
    }
}
