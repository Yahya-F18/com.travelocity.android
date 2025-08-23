package com.salesforce.marketingcloud.messages.iam;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Date;

/* renamed from: com.salesforce.marketingcloud.messages.iam.j */
/* loaded from: classes11.dex */
public class C20236j implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<C20236j> CREATOR = new a();

    /* renamed from: e */
    @NonNull
    public static final String f69126e = "buttonClicked";

    /* renamed from: f */
    @NonNull
    public static final String f69127f = "dismissed";

    /* renamed from: g */
    @NonNull
    public static final String f69128g = "autoDismissed";

    /* renamed from: h */
    @NonNull
    public static final String f69129h = "unknown";

    /* renamed from: a */
    @NonNull
    final String f69130a;

    /* renamed from: b */
    final InAppMessage.Button f69131b;

    /* renamed from: c */
    final long f69132c;

    /* renamed from: d */
    @NonNull
    final Date f69133d;

    /* renamed from: com.salesforce.marketingcloud.messages.iam.j$a */
    public class a implements Parcelable.Creator<C20236j> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C20236j createFromParcel(Parcel parcel) {
            return new C20236j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C20236j[] newArray(int i14) {
            return new C20236j[i14];
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.salesforce.marketingcloud.messages.iam.j$b */
    public @interface b {
    }

    public C20236j(@NonNull Parcel parcel) {
        this.f69130a = parcel.readString();
        this.f69131b = (InAppMessage.Button) parcel.readParcelable(InAppMessage.Button.class.getClassLoader());
        this.f69132c = parcel.readLong();
        this.f69133d = new Date(parcel.readLong());
    }

    /* renamed from: a */
    public static C20236j m58480a(Date date, long j14) {
        return new C20236j(f69128g, date, j14, null);
    }

    /* renamed from: e */
    public static C20236j m58483e() {
        return new C20236j("unknown", new Date(), -1L, null);
    }

    /* renamed from: b */
    public long m58485b() {
        return this.f69132c;
    }

    @NonNull
    /* renamed from: c */
    public Date m58486c() {
        return this.f69133d;
    }

    @NonNull
    /* renamed from: d */
    public String m58487d() {
        return this.f69130a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        parcel.writeString(this.f69130a);
        parcel.writeParcelable(this.f69131b, i14);
        parcel.writeLong(this.f69132c);
        parcel.writeLong(this.f69133d.getTime());
    }

    private C20236j(@NonNull String str, @NonNull Date date, long j14, InAppMessage.Button button) {
        this.f69130a = str;
        this.f69132c = j14;
        this.f69131b = button;
        this.f69133d = date;
    }

    /* renamed from: a */
    public static C20236j m58481a(Date date, long j14, InAppMessage.Button button) {
        return new C20236j(f69126e, date, j14, button);
    }

    /* renamed from: b */
    public static C20236j m58482b(Date date, long j14) {
        return new C20236j(f69127f, date, j14, null);
    }

    /* renamed from: a */
    public InAppMessage.Button m58484a() {
        return this.f69131b;
    }
}
