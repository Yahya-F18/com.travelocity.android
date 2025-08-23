package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f21202a = versionedParcel.m23144p(iconCompat.f21202a, 1);
        iconCompat.f21204c = versionedParcel.m23138j(iconCompat.f21204c, 2);
        iconCompat.f21205d = versionedParcel.m23146r(iconCompat.f21205d, 3);
        iconCompat.f21206e = versionedParcel.m23144p(iconCompat.f21206e, 4);
        iconCompat.f21207f = versionedParcel.m23144p(iconCompat.f21207f, 5);
        iconCompat.f21208g = (ColorStateList) versionedParcel.m23146r(iconCompat.f21208g, 6);
        iconCompat.f21210i = versionedParcel.m23148t(iconCompat.f21210i, 7);
        iconCompat.f21211j = versionedParcel.m23148t(iconCompat.f21211j, 8);
        iconCompat.m16522p();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.m23152x(true, true);
        iconCompat.m16523q(versionedParcel.m23134f());
        int i14 = iconCompat.f21202a;
        if (-1 != i14) {
            versionedParcel.m23120F(i14, 1);
        }
        byte[] bArr = iconCompat.f21204c;
        if (bArr != null) {
            versionedParcel.m23116B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f21205d;
        if (parcelable != null) {
            versionedParcel.m23122H(parcelable, 3);
        }
        int i15 = iconCompat.f21206e;
        if (i15 != 0) {
            versionedParcel.m23120F(i15, 4);
        }
        int i16 = iconCompat.f21207f;
        if (i16 != 0) {
            versionedParcel.m23120F(i16, 5);
        }
        ColorStateList colorStateList = iconCompat.f21208g;
        if (colorStateList != null) {
            versionedParcel.m23122H(colorStateList, 6);
        }
        String str = iconCompat.f21210i;
        if (str != null) {
            versionedParcel.m23124J(str, 7);
        }
        String str2 = iconCompat.f21211j;
        if (str2 != null) {
            versionedParcel.m23124J(str2, 8);
        }
    }
}
