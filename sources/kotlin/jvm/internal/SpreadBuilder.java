package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class SpreadBuilder {

    /* renamed from: a */
    public final ArrayList<Object> f160333a;

    public SpreadBuilder(int i14) {
        this.f160333a = new ArrayList<>(i14);
    }

    /* renamed from: a */
    public void m123868a(Object obj) {
        this.f160333a.add(obj);
    }

    /* renamed from: b */
    public void m123869b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList<Object> arrayList = this.f160333a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f160333a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f160333a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f160333a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it4 = (Iterator) obj;
            while (it4.hasNext()) {
                this.f160333a.add(it4.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    /* renamed from: c */
    public int m123870c() {
        return this.f160333a.size();
    }

    /* renamed from: d */
    public Object[] m123871d(Object[] objArr) {
        return this.f160333a.toArray(objArr);
    }
}
