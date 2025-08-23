package com.onetrust.otpublishers.headless.p157UI.DataModels;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: com.onetrust.otpublishers.headless.UI.DataModels.e */
/* loaded from: classes11.dex */
public class C19622e implements Parcelable {
    public static final Parcelable.Creator<C19622e> CREATOR = new a();

    /* renamed from: d */
    public String f65154d;

    /* renamed from: e */
    public ArrayList<C19621d> f65155e = new ArrayList<>();

    /* renamed from: com.onetrust.otpublishers.headless.UI.DataModels.e$a */
    public class a implements Parcelable.Creator<C19622e> {
        @Override // android.os.Parcelable.Creator
        public C19622e createFromParcel(Parcel parcel) {
            return new C19622e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public C19622e[] newArray(int i14) {
            return new C19622e[i14];
        }
    }

    public C19622e() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f65154d);
    }

    public C19622e(Parcel parcel) {
        this.f65154d = parcel.readString();
    }
}
