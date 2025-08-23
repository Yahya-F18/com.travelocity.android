package lk3;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: Codecs.java */
/* renamed from: lk3.c */
/* loaded from: classes10.dex */
public final class C44162c {
    static {
        C44162c.class.getClassLoader();
    }

    /* renamed from: a */
    public static <T extends Parcelable> T m138999a(Parcel parcel, Parcelable.Creator<T> creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return creator.createFromParcel(parcel);
    }

    /* renamed from: b */
    public static void m139000b(Parcel parcel, Parcelable parcelable) {
        parcel.writeInt(1);
        parcelable.writeToParcel(parcel, 0);
    }
}
