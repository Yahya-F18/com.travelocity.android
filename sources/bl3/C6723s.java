package bl3;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* renamed from: bl3.s */
/* loaded from: classes10.dex */
public final class C6723s {

    /* renamed from: a */
    public final boolean f35224a;

    /* renamed from: b */
    public final List f35225b;

    /* renamed from: c */
    public final AbstractC55507l0 f35226c;

    public /* synthetic */ C6723s(C6721q c6721q, C6722r c6722r) {
        this.f35225b = c6721q.f35222b.m172910k();
        this.f35224a = c6721q.f35221a;
        C6721q.m29114a(c6721q);
        this.f35226c = c6721q.f35223c.m172910k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final Bundle m29119a() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("A", this.f35224a);
        if (!this.f35225b.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            Iterator it = this.f35225b.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC6711g) it.next()).mo29044b());
            }
            bundle.putParcelableArrayList("C", arrayList);
        }
        if (!this.f35226c.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            AbstractC55507l0 abstractC55507l0 = this.f35226c;
            int size = abstractC55507l0.size();
            for (int i14 = 0; i14 < size; i14++) {
                arrayList2.add(((C6708d) abstractC55507l0.get(i14)).m29062a());
            }
            bundle.putParcelableArrayList("D", arrayList2);
        }
        return bundle;
    }
}
