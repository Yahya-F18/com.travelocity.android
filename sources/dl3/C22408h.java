package dl3;

import android.os.Bundle;
import android.os.Parcelable;
import bl3.C6720p;
import java.util.ArrayList;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* renamed from: dl3.h */
/* loaded from: classes10.dex */
public final class C22408h {

    /* renamed from: a */
    public final AbstractC55507l0 f77458a;

    public C22408h(C22406g c22406g) {
        this.f77458a = c22406g.f77457a.m172910k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final Bundle m65558a() {
        Bundle bundle = new Bundle();
        if (!this.f77458a.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            AbstractC55507l0 abstractC55507l0 = this.f77458a;
            int size = abstractC55507l0.size();
            for (int i14 = 0; i14 < size; i14++) {
                arrayList.add(((C6720p) abstractC55507l0.get(i14)).mo29063a());
            }
            bundle.putParcelableArrayList("A", arrayList);
        }
        return bundle;
    }
}
