package p664v6;

import android.os.Bundle;
import android.os.Parcel;
import androidx.media3.common.util.C4180c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import mm3.InterfaceC52600h;
import p261g5.C28880a;

/* compiled from: CueEncoder.java */
/* renamed from: v6.d */
/* loaded from: classes12.dex */
public final class C77295d {
    /* renamed from: a */
    public byte[] m242580a(List<C28880a> list, long j14) {
        ArrayList<Bundle> arrayListM19091b = C4180c.m19091b(list, new InterfaceC52600h() { // from class: v6.c
            @Override // mm3.InterfaceC52600h
            public final Object apply(Object obj) {
                return ((C28880a) obj).m86016d();
            }
        });
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, arrayListM19091b);
        bundle.putLong("d", j14);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
