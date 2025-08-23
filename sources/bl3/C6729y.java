package bl3;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* renamed from: bl3.y */
/* loaded from: classes10.dex */
public final class C6729y {

    /* renamed from: a */
    public final String f35230a;

    /* renamed from: b */
    public final List f35231b;

    public /* synthetic */ C6729y(C6727w c6727w, C6728x c6728x) {
        this.f35230a = c6727w.f35228a;
        this.f35231b = c6727w.f35229b.m172910k();
    }

    /* renamed from: a */
    public final Bundle m29126a() {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(this.f35230a)) {
            bundle.putString("A", this.f35230a);
        }
        if (!this.f35231b.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            Iterator it = this.f35231b.iterator();
            while (it.hasNext()) {
                arrayList.add(((C6714j) it.next()).m29089a());
            }
            bundle.putParcelableArrayList("B", arrayList);
        }
        return bundle;
    }
}
