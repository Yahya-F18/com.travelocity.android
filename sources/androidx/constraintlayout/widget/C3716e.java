package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: SharedValues.java */
/* renamed from: androidx.constraintlayout.widget.e */
/* loaded from: classes.dex */
public class C3716e {

    /* renamed from: a */
    public SparseIntArray f20954a = new SparseIntArray();

    /* renamed from: b */
    public HashMap<Integer, HashSet<WeakReference<a>>> f20955b = new HashMap<>();

    /* compiled from: SharedValues.java */
    /* renamed from: androidx.constraintlayout.widget.e$a */
    public interface a {
    }

    /* renamed from: a */
    public void m16125a(int i14, a aVar) {
        HashSet<WeakReference<a>> hashSet = this.f20955b.get(Integer.valueOf(i14));
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.f20955b.put(Integer.valueOf(i14), hashSet);
        }
        hashSet.add(new WeakReference<>(aVar));
    }
}
