package ak3;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: LRUMap.java */
/* renamed from: ak3.n */
/* loaded from: classes10.dex */
public class C1269n<K, V> implements InterfaceC1271p<K, V>, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final transient int f6438d;

    /* renamed from: e */
    public final transient ConcurrentHashMap<K, V> f6439e;

    /* renamed from: f */
    public transient int f6440f;

    public C1269n(int i14, int i15) {
        this.f6439e = new ConcurrentHashMap<>(i14, 0.8f, 4);
        this.f6438d = i15;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        this.f6440f = objectInputStream.readInt();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f6440f);
    }

    /* renamed from: a */
    public void m3965a() {
        this.f6439e.clear();
    }

    /* renamed from: b */
    public V m3966b(K k14, V v14) {
        if (this.f6439e.size() >= this.f6438d) {
            synchronized (this) {
                try {
                    if (this.f6439e.size() >= this.f6438d) {
                        m3965a();
                    }
                } finally {
                }
            }
        }
        return this.f6439e.put(k14, v14);
    }

    @Override // ak3.InterfaceC1271p
    public V get(Object obj) {
        return this.f6439e.get(obj);
    }

    @Override // ak3.InterfaceC1271p
    public V putIfAbsent(K k14, V v14) {
        if (this.f6439e.size() >= this.f6438d) {
            synchronized (this) {
                try {
                    if (this.f6439e.size() >= this.f6438d) {
                        m3965a();
                    }
                } finally {
                }
            }
        }
        return this.f6439e.putIfAbsent(k14, v14);
    }

    public Object readResolve() {
        int i14 = this.f6440f;
        return new C1269n(i14, i14);
    }
}
