package com.google.android.material.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.material.internal.ParcelableSparseArray;

/* loaded from: classes10.dex */
class NavigationBarPresenter$SavedState implements Parcelable {
    public static final Parcelable.Creator<NavigationBarPresenter$SavedState> CREATOR = new C18983a();

    /* renamed from: d */
    public int f62450d;

    /* renamed from: e */
    public ParcelableSparseArray f62451e;

    /* renamed from: com.google.android.material.navigation.NavigationBarPresenter$SavedState$a */
    public class C18983a implements Parcelable.Creator<NavigationBarPresenter$SavedState> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NavigationBarPresenter$SavedState createFromParcel(@NonNull Parcel parcel) {
            return new NavigationBarPresenter$SavedState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NavigationBarPresenter$SavedState[] newArray(int i14) {
            return new NavigationBarPresenter$SavedState[i14];
        }
    }

    public NavigationBarPresenter$SavedState() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        parcel.writeInt(this.f62450d);
        parcel.writeParcelable(this.f62451e, 0);
    }

    public NavigationBarPresenter$SavedState(@NonNull Parcel parcel) {
        this.f62450d = parcel.readInt();
        this.f62451e = (ParcelableSparseArray) parcel.readParcelable(getClass().getClassLoader());
    }
}
