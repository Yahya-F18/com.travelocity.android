package com.google.android.material.stateful;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.collection.C1739a1;
import androidx.customview.view.AbsSavedState;

/* loaded from: classes10.dex */
public class ExtendableSavedState extends AbsSavedState {
    public static final Parcelable.Creator<ExtendableSavedState> CREATOR = new C19037a();

    /* renamed from: f */
    @NonNull
    public final C1739a1<String, Bundle> f62799f;

    /* renamed from: com.google.android.material.stateful.ExtendableSavedState$a */
    public class C19037a implements Parcelable.ClassLoaderCreator<ExtendableSavedState> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ExtendableSavedState createFromParcel(@NonNull Parcel parcel) {
            return new ExtendableSavedState(parcel, null, 0 == true ? 1 : 0);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExtendableSavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
            return new ExtendableSavedState(parcel, classLoader, null);
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ExtendableSavedState[] newArray(int i14) {
            return new ExtendableSavedState[i14];
        }
    }

    public /* synthetic */ ExtendableSavedState(Parcel parcel, ClassLoader classLoader, C19037a c19037a) {
        this(parcel, classLoader);
    }

    @NonNull
    public String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f62799f + "}";
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        super.writeToParcel(parcel, i14);
        int size = this.f62799f.getSize();
        parcel.writeInt(size);
        String[] strArr = new String[size];
        Bundle[] bundleArr = new Bundle[size];
        for (int i15 = 0; i15 < size; i15++) {
            strArr[i15] = this.f62799f.keyAt(i15);
            bundleArr[i15] = this.f62799f.valueAt(i15);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public ExtendableSavedState(Parcelable parcelable) {
        super(parcelable);
        this.f62799f = new C1739a1<>();
    }

    public ExtendableSavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i14 = parcel.readInt();
        String[] strArr = new String[i14];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i14];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f62799f = new C1739a1<>(i14);
        for (int i15 = 0; i15 < i14; i15++) {
            this.f62799f.put(strArr[i15], bundleArr[i15]);
        }
    }
}
