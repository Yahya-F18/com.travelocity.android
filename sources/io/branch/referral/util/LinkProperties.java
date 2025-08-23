package io.branch.referral.util;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.androidcommon.socialshare.data.GrowthConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class LinkProperties implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C35158a();

    /* renamed from: d */
    public final ArrayList<String> f133923d;

    /* renamed from: e */
    public String f133924e;

    /* renamed from: f */
    public String f133925f;

    /* renamed from: g */
    public String f133926g;

    /* renamed from: h */
    public int f133927h;

    /* renamed from: i */
    public final HashMap<String, String> f133928i;

    /* renamed from: j */
    public String f133929j;

    /* renamed from: k */
    public String f133930k;

    /* renamed from: io.branch.referral.util.LinkProperties$a */
    public class C35158a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LinkProperties createFromParcel(Parcel parcel) {
            return new LinkProperties(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LinkProperties[] newArray(int i14) {
            return new LinkProperties[i14];
        }
    }

    public /* synthetic */ LinkProperties(Parcel parcel, C35158a c35158a) {
        this(parcel);
    }

    /* renamed from: a */
    public LinkProperties m105239a(String str, String str2) {
        this.f133928i.put(str, str2);
        return this;
    }

    /* renamed from: b */
    public String m105240b() {
        return this.f133925f;
    }

    /* renamed from: c */
    public String m105241c() {
        return this.f133930k;
    }

    /* renamed from: d */
    public String m105242d() {
        return this.f133929j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public HashMap<String, String> m105243e() {
        return this.f133928i;
    }

    /* renamed from: f */
    public String m105244f() {
        return this.f133924e;
    }

    /* renamed from: g */
    public int m105245g() {
        return this.f133927h;
    }

    /* renamed from: h */
    public String m105246h() {
        return this.f133926g;
    }

    /* renamed from: i */
    public ArrayList<String> m105247i() {
        return this.f133923d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f133924e);
        parcel.writeString(this.f133925f);
        parcel.writeString(this.f133926g);
        parcel.writeString(this.f133929j);
        parcel.writeString(this.f133930k);
        parcel.writeInt(this.f133927h);
        parcel.writeSerializable(this.f133923d);
        parcel.writeInt(this.f133928i.size());
        for (Map.Entry<String, String> entry : this.f133928i.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
    }

    public LinkProperties() {
        this.f133923d = new ArrayList<>();
        this.f133924e = GrowthConstants.TID_TRIP_SHARE_POSTFIX;
        this.f133928i = new HashMap<>();
        this.f133925f = "";
        this.f133926g = "";
        this.f133927h = 0;
        this.f133929j = "";
        this.f133930k = "";
    }

    public LinkProperties(Parcel parcel) {
        this();
        this.f133924e = parcel.readString();
        this.f133925f = parcel.readString();
        this.f133926g = parcel.readString();
        this.f133929j = parcel.readString();
        this.f133930k = parcel.readString();
        this.f133927h = parcel.readInt();
        this.f133923d.addAll((ArrayList) parcel.readSerializable());
        int i14 = parcel.readInt();
        for (int i15 = 0; i15 < i14; i15++) {
            this.f133928i.put(parcel.readString(), parcel.readString());
        }
    }
}
