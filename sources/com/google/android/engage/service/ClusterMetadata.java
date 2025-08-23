package com.google.android.engage.service;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import dl3.C22409i;
import dl3.C22410j;
import java.util.ArrayList;
import mm3.C52609q;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
@KeepName
/* loaded from: classes10.dex */
public class ClusterMetadata implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<ClusterMetadata> CREATOR = new C22409i();

    /* renamed from: d */
    public final AbstractC55507l0 f61151d;

    public ClusterMetadata(C22410j c22410j) {
        this.f61151d = c22410j.f77459a.m172910k();
        C52609q.m165284e(!r1.isEmpty(), "Cluster Type list cannot be empty");
    }

    /* renamed from: a */
    public final Bundle m49529a() {
        Bundle bundle = new Bundle();
        if (!this.f61151d.isEmpty()) {
            ArrayList<Integer> arrayList = new ArrayList<>();
            arrayList.addAll(this.f61151d);
            bundle.putIntegerArrayList("A", arrayList);
        }
        return bundle;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        if (this.f61151d.isEmpty()) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(this.f61151d.size());
        AbstractC55507l0 abstractC55507l0 = this.f61151d;
        int size = abstractC55507l0.size();
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeInt(((Integer) abstractC55507l0.get(i15)).intValue());
        }
    }
}
