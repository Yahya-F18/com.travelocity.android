package op3;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: UnsafeAllocator.java */
/* renamed from: op3.n */
/* loaded from: classes10.dex */
public abstract class AbstractC58197n {

    /* renamed from: a */
    public static final AbstractC58197n f231502a = m182082c();

    /* compiled from: UnsafeAllocator.java */
    /* renamed from: op3.n$a */
    public class a extends AbstractC58197n {

        /* renamed from: b */
        public final /* synthetic */ Method f231503b;

        /* renamed from: c */
        public final /* synthetic */ Object f231504c;

        public a(Method method, Object obj) {
            this.f231503b = method;
            this.f231504c = obj;
        }

        @Override // op3.AbstractC58197n
        /* renamed from: d */
        public <T> T mo182083d(Class<T> cls) throws Exception {
            AbstractC58197n.m182081b(cls);
            return (T) this.f231503b.invoke(this.f231504c, cls);
        }
    }

    /* compiled from: UnsafeAllocator.java */
    /* renamed from: op3.n$b */
    public class b extends AbstractC58197n {

        /* renamed from: b */
        public final /* synthetic */ Method f231505b;

        /* renamed from: c */
        public final /* synthetic */ int f231506c;

        public b(Method method, int i14) {
            this.f231505b = method;
            this.f231506c = i14;
        }

        @Override // op3.AbstractC58197n
        /* renamed from: d */
        public <T> T mo182083d(Class<T> cls) throws Exception {
            AbstractC58197n.m182081b(cls);
            return (T) this.f231505b.invoke(null, cls, Integer.valueOf(this.f231506c));
        }
    }

    /* compiled from: UnsafeAllocator.java */
    /* renamed from: op3.n$c */
    public class c extends AbstractC58197n {

        /* renamed from: b */
        public final /* synthetic */ Method f231507b;

        public c(Method method) {
            this.f231507b = method;
        }

        @Override // op3.AbstractC58197n
        /* renamed from: d */
        public <T> T mo182083d(Class<T> cls) throws Exception {
            AbstractC58197n.m182081b(cls);
            return (T) this.f231507b.invoke(null, cls, Object.class);
        }
    }

    /* compiled from: UnsafeAllocator.java */
    /* renamed from: op3.n$d */
    public class d extends AbstractC58197n {
        @Override // op3.AbstractC58197n
        /* renamed from: d */
        public <T> T mo182083d(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    /* renamed from: b */
    public static void m182081b(Class<?> cls) {
        String strM182027a = C58186c.m182027a(cls);
        if (strM182027a == null) {
            return;
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + strM182027a);
    }

    /* renamed from: c */
    public static AbstractC58197n m182082c() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    return new d();
                }
            } catch (Exception unused2) {
                Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod.setAccessible(true);
                return new c(declaredMethod);
            }
        } catch (Exception unused3) {
            Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
            declaredMethod2.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
            Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
            declaredMethod3.setAccessible(true);
            return new b(declaredMethod3, iIntValue);
        }
    }

    /* renamed from: d */
    public abstract <T> T mo182083d(Class<T> cls) throws Exception;
}
