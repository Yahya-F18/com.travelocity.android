package p233f8;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.versionedparcelable.ParcelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;

/* compiled from: ParcelUtils.java */
/* renamed from: f8.a */
/* loaded from: classes12.dex */
public class C26511a {
    /* renamed from: a */
    public static <T extends InterfaceC26513c> T m78778a(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return (T) ((ParcelImpl) parcelable).m23112a();
        }
        throw new IllegalArgumentException("Invalid parcel");
    }

    /* renamed from: b */
    public static <T extends InterfaceC26513c> T m78779b(@NonNull Bundle bundle, @NonNull String str) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(C26511a.class.getClassLoader());
            return (T) m78778a(bundle2.getParcelable(PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX));
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
