package op3;

import com.google.gson.InterfaceC19441s;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* compiled from: ReflectionAccessFilterHelper.java */
/* renamed from: op3.l */
/* loaded from: classes10.dex */
public class C58195l {

    /* compiled from: ReflectionAccessFilterHelper.java */
    /* renamed from: op3.l$b */
    public static abstract class b {

        /* renamed from: a */
        public static final b f231496a;

        /* compiled from: ReflectionAccessFilterHelper.java */
        /* renamed from: op3.l$b$a */
        public class a extends b {

            /* renamed from: b */
            public final /* synthetic */ Method f231497b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Method method) {
                super();
                this.f231497b = method;
            }

            @Override // op3.C58195l.b
            /* renamed from: a */
            public boolean mo182075a(AccessibleObject accessibleObject, Object obj) {
                try {
                    return ((Boolean) this.f231497b.invoke(accessibleObject, obj)).booleanValue();
                } catch (Exception e14) {
                    throw new RuntimeException("Failed invoking canAccess", e14);
                }
            }
        }

        /* compiled from: ReflectionAccessFilterHelper.java */
        /* renamed from: op3.l$b$b, reason: collision with other inner class name */
        public class C90035b extends b {
            public C90035b() {
                super();
            }

            @Override // op3.C58195l.b
            /* renamed from: a */
            public boolean mo182075a(AccessibleObject accessibleObject, Object obj) {
                return true;
            }
        }

        static {
            b aVar;
            if (C58188e.m182050d()) {
                try {
                    aVar = new a(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
                } catch (NoSuchMethodException unused) {
                }
            } else {
                aVar = null;
            }
            if (aVar == null) {
                aVar = new C90035b();
            }
            f231496a = aVar;
        }

        public b() {
        }

        /* renamed from: a */
        public abstract boolean mo182075a(AccessibleObject accessibleObject, Object obj);
    }

    /* renamed from: a */
    public static boolean m182073a(AccessibleObject accessibleObject, Object obj) {
        return b.f231496a.mo182075a(accessibleObject, obj);
    }

    /* renamed from: b */
    public static InterfaceC19441s.a m182074b(List<InterfaceC19441s> list, Class<?> cls) {
        Iterator<InterfaceC19441s> it = list.iterator();
        while (it.hasNext()) {
            InterfaceC19441s.a aVarM53985a = it.next().m53985a(cls);
            if (aVarM53985a != InterfaceC19441s.a.INDECISIVE) {
                return aVarM53985a;
            }
        }
        return InterfaceC19441s.a.ALLOW;
    }
}
