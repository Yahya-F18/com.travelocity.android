package nm3;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* compiled from: Serialization.java */
/* renamed from: nm3.t1 */
/* loaded from: classes10.dex */
public final class C55532t1 {

    /* compiled from: Serialization.java */
    /* renamed from: nm3.t1$b */
    public static final class b<T> {

        /* renamed from: a */
        public final Field f219820a;

        /* renamed from: a */
        public void m173068a(T t14, int i14) throws IllegalAccessException, IllegalArgumentException {
            try {
                this.f219820a.set(t14, Integer.valueOf(i14));
            } catch (IllegalAccessException e14) {
                throw new AssertionError(e14);
            }
        }

        /* renamed from: b */
        public void m173069b(T t14, Object obj) throws IllegalAccessException, IllegalArgumentException {
            try {
                this.f219820a.set(t14, obj);
            } catch (IllegalAccessException e14) {
                throw new AssertionError(e14);
            }
        }

        public b(Field field) throws SecurityException {
            this.f219820a = field;
            field.setAccessible(true);
        }
    }

    /* renamed from: a */
    public static <T> b<T> m173066a(Class<T> cls, String str) {
        try {
            return new b<>(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e14) {
            throw new AssertionError(e14);
        }
    }

    /* renamed from: b */
    public static <K, V> void m173067b(InterfaceC55472a1<K, V> interfaceC55472a1, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(interfaceC55472a1.mo172732b().size());
        for (Map.Entry<K, Collection<V>> entry : interfaceC55472a1.mo172732b().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(entry.getValue().size());
            Iterator<V> it = entry.getValue().iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }
}
