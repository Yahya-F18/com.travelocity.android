package com.onetrust.otpublishers.headless.p157UI.DataModels;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: com.onetrust.otpublishers.headless.UI.DataModels.b */
/* loaded from: classes11.dex */
public class C19619b implements Parcelable {
    public static final Parcelable.Creator<C19619b> CREATOR = new a();

    /* renamed from: d */
    public String f65125d;

    /* renamed from: e */
    public String f65126e;

    /* renamed from: f */
    public String f65127f;

    /* renamed from: g */
    public String f65128g;

    /* renamed from: h */
    public String f65129h;

    /* renamed from: i */
    public ArrayList<C19621d> f65130i = new ArrayList<>();

    /* renamed from: com.onetrust.otpublishers.headless.UI.DataModels.b$a */
    public class a implements Parcelable.Creator<C19619b> {
        @Override // android.os.Parcelable.Creator
        public C19619b createFromParcel(Parcel parcel) {
            return new C19619b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public C19619b[] newArray(int i14) {
            return new C19619b[i14];
        }
    }

    public C19619b() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "OTConsentPreferencesCustomPreferencesModel{Id='" + this.f65125d + "', Name='" + this.f65126e + "', Description='" + this.f65127f + "', SelectionType='" + this.f65128g + "', Required='" + this.f65129h + "', otConsentPreferencesOptionsModels=" + this.f65130i + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f65125d);
        parcel.writeString(this.f65126e);
        parcel.writeString(this.f65127f);
        parcel.writeString(this.f65128g);
        parcel.writeString(this.f65129h);
    }

    public C19619b(Parcel parcel) {
        this.f65125d = parcel.readString();
        this.f65126e = parcel.readString();
        this.f65127f = parcel.readString();
        this.f65128g = parcel.readString();
        this.f65129h = parcel.readString();
    }
}
