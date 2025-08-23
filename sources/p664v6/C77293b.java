package p664v6;

import android.os.Bundle;
import android.os.Parcel;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4180c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import mm3.InterfaceC52600h;
import p261g5.C28880a;

/* compiled from: CueDecoder.java */
/* renamed from: v6.b */
/* loaded from: classes12.dex */
public final class C77293b {
    /* renamed from: a */
    public C77296e m242579a(long j14, byte[] bArr, int i14, int i15) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i14, i15);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return new C77296e(C4180c.m19090a(new InterfaceC52600h() { // from class: v6.a
            @Override // mm3.InterfaceC52600h
            public final Object apply(Object obj) {
                return C28880a.m86013b((Bundle) obj);
            }
        }, (ArrayList) C4176a.m19074e(bundle.getParcelableArrayList(PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX))), j14, bundle.getLong("d"));
    }
}
