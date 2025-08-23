package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import p233f8.C26512b;
import p233f8.InterfaceC26513c;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes12.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C4827a();

    /* renamed from: d */
    public final InterfaceC26513c f26632d;

    /* renamed from: androidx.versionedparcelable.ParcelImpl$a */
    public static class C4827a implements Parcelable.Creator<ParcelImpl> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelImpl createFromParcel(Parcel parcel) {
            return new ParcelImpl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelImpl[] newArray(int i14) {
            return new ParcelImpl[i14];
        }
    }

    public ParcelImpl(Parcel parcel) {
        this.f26632d = new C26512b(parcel).m23149u();
    }

    /* renamed from: a */
    public <T extends InterfaceC26513c> T m23112a() {
        return (T) this.f26632d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        new C26512b(parcel).m23126L(this.f26632d);
    }
}
