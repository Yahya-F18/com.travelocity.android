package dl3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.engage.service.ClusterMetadata;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* renamed from: dl3.i */
/* loaded from: classes10.dex */
public final class C22409i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        C22410j c22410j = new C22410j();
        int i14 = parcel.readInt();
        if (i14 > 0) {
            for (int i15 = 0; i15 < i14; i15++) {
                c22410j.m65559a(parcel.readInt());
            }
        }
        return new ClusterMetadata(c22410j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i14) {
        return new ClusterMetadata[i14];
    }
}
