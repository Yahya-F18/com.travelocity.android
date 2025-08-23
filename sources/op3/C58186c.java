package op3;

import com.google.gson.InterfaceC19429g;
import com.google.gson.InterfaceC19441s;
import com.google.gson.JsonIOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import rp3.C65861a;
import tp3.C73923a;

/* compiled from: ConstructorConstructor.java */
/* renamed from: op3.c */
/* loaded from: classes10.dex */
public final class C58186c {

    /* renamed from: a */
    public final Map<Type, InterfaceC19429g<?>> f231432a;

    /* renamed from: b */
    public final boolean f231433b;

    /* renamed from: c */
    public final List<InterfaceC19441s> f231434c;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$a */
    public class a<T> implements InterfaceC58192i<T> {
        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$b */
    public class b<T> implements InterfaceC58192i<T> {
        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$c */
    public class c<T> implements InterfaceC58192i<T> {
        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$d */
    public class d<T> implements InterfaceC58192i<T> {
        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            return (T) new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$e */
    public class e<T> implements InterfaceC58192i<T> {
        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$f */
    public class f<T> implements InterfaceC58192i<T> {
        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$g */
    public class g<T> implements InterfaceC58192i<T> {
        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$h */
    public class h<T> implements InterfaceC58192i<T> {
        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$i */
    public class i<T> implements InterfaceC58192i<T> {
        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            return (T) new C58191h();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$j */
    public class j<T> implements InterfaceC58192i<T> {

        /* renamed from: a */
        public final /* synthetic */ Class f231435a;

        public j(Class cls) {
            this.f231435a = cls;
        }

        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            try {
                return (T) AbstractC58197n.f231502a.mo182083d(this.f231435a);
            } catch (Exception e14) {
                throw new RuntimeException("Unable to create instance of " + this.f231435a + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e14);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$k */
    public class k<T> implements InterfaceC58192i<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC19429g f231437a;

        /* renamed from: b */
        public final /* synthetic */ Type f231438b;

        public k(InterfaceC19429g interfaceC19429g, Type type) {
            this.f231437a = interfaceC19429g;
            this.f231438b = type;
        }

        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            return (T) this.f231437a.m53942a(this.f231438b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$l */
    public class l<T> implements InterfaceC58192i<T> {

        /* renamed from: a */
        public final /* synthetic */ String f231440a;

        public l(String str) {
            this.f231440a = str;
        }

        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            throw new JsonIOException(this.f231440a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$m */
    public class m<T> implements InterfaceC58192i<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC19429g f231442a;

        /* renamed from: b */
        public final /* synthetic */ Type f231443b;

        public m(InterfaceC19429g interfaceC19429g, Type type) {
            this.f231442a = interfaceC19429g;
            this.f231443b = type;
        }

        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            return (T) this.f231442a.m53942a(this.f231443b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$n */
    public class n<T> implements InterfaceC58192i<T> {

        /* renamed from: a */
        public final /* synthetic */ String f231445a;

        public n(String str) {
            this.f231445a = str;
        }

        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            throw new JsonIOException(this.f231445a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$o */
    public class o<T> implements InterfaceC58192i<T> {

        /* renamed from: a */
        public final /* synthetic */ String f231447a;

        public o(String str) {
            this.f231447a = str;
        }

        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            throw new JsonIOException(this.f231447a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$p */
    public class p<T> implements InterfaceC58192i<T> {

        /* renamed from: a */
        public final /* synthetic */ Type f231449a;

        public p(Type type) {
            this.f231449a = type;
        }

        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            Type type = this.f231449a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumSet type: " + this.f231449a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) EnumSet.noneOf((Class) type2);
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.f231449a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$q */
    public class q<T> implements InterfaceC58192i<T> {

        /* renamed from: a */
        public final /* synthetic */ Type f231450a;

        public q(Type type) {
            this.f231450a = type;
        }

        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            Type type = this.f231450a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumMap type: " + this.f231450a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) new EnumMap((Class) type2);
            }
            throw new JsonIOException("Invalid EnumMap type: " + this.f231450a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$r */
    public class r<T> implements InterfaceC58192i<T> {

        /* renamed from: a */
        public final /* synthetic */ String f231451a;

        public r(String str) {
            this.f231451a = str;
        }

        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            throw new JsonIOException(this.f231451a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$s */
    public class s<T> implements InterfaceC58192i<T> {

        /* renamed from: a */
        public final /* synthetic */ String f231452a;

        public s(String str) {
            this.f231452a = str;
        }

        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            throw new JsonIOException(this.f231452a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: op3.c$t */
    public class t<T> implements InterfaceC58192i<T> {

        /* renamed from: a */
        public final /* synthetic */ Constructor f231453a;

        public t(Constructor constructor) {
            this.f231453a = constructor;
        }

        @Override // op3.InterfaceC58192i
        /* renamed from: a */
        public T mo182033a() {
            try {
                return (T) this.f231453a.newInstance(null);
            } catch (IllegalAccessException e14) {
                throw C65861a.m206742e(e14);
            } catch (InstantiationException e15) {
                throw new RuntimeException("Failed to invoke constructor '" + C65861a.m206740c(this.f231453a) + "' with no args", e15);
            } catch (InvocationTargetException e16) {
                throw new RuntimeException("Failed to invoke constructor '" + C65861a.m206740c(this.f231453a) + "' with no args", e16.getCause());
            }
        }
    }

    public C58186c(Map<Type, InterfaceC19429g<?>> map, boolean z14, List<InterfaceC19441s> list) {
        this.f231432a = map;
        this.f231433b = z14;
        this.f231434c = list;
    }

    /* renamed from: a */
    public static String m182027a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName();
    }

    /* renamed from: c */
    public static <T> InterfaceC58192i<T> m182028c(Class<? super T> cls, InterfaceC19441s.a aVar) throws NoSuchMethodException, SecurityException {
        String strM206750m;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(null);
            InterfaceC19441s.a aVar2 = InterfaceC19441s.a.ALLOW;
            if (aVar == aVar2 || (C58195l.m182073a(declaredConstructor, null) && (aVar != InterfaceC19441s.a.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (aVar != aVar2 || (strM206750m = C65861a.m206750m(declaredConstructor)) == null) ? new t(declaredConstructor) : new s(strM206750m);
            }
            return new r("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static <T> InterfaceC58192i<T> m182029d(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new a() : Set.class.isAssignableFrom(cls) ? new b() : Queue.class.isAssignableFrom(cls) ? new c() : new d();
        }
        if (Map.class.isAssignableFrom(cls)) {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new e() : ConcurrentMap.class.isAssignableFrom(cls) ? new f() : SortedMap.class.isAssignableFrom(cls) ? new g() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(C73923a.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) ? new i() : new h();
        }
        return null;
    }

    /* renamed from: e */
    public static <T> InterfaceC58192i<T> m182030e(Type type, Class<? super T> cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new p(type);
        }
        if (cls == EnumMap.class) {
            return new q(type);
        }
        return null;
    }

    /* renamed from: b */
    public <T> InterfaceC58192i<T> m182031b(C73923a<T> c73923a) throws NoSuchMethodException, SecurityException {
        Type type = c73923a.getType();
        Class<? super T> rawType = c73923a.getRawType();
        InterfaceC19429g<?> interfaceC19429g = this.f231432a.get(type);
        if (interfaceC19429g != null) {
            return new k(interfaceC19429g, type);
        }
        InterfaceC19429g<?> interfaceC19429g2 = this.f231432a.get(rawType);
        if (interfaceC19429g2 != null) {
            return new m(interfaceC19429g2, type);
        }
        InterfaceC58192i<T> interfaceC58192iM182030e = m182030e(type, rawType);
        if (interfaceC58192iM182030e != null) {
            return interfaceC58192iM182030e;
        }
        InterfaceC19441s.a aVarM182074b = C58195l.m182074b(this.f231434c, rawType);
        InterfaceC58192i<T> interfaceC58192iM182028c = m182028c(rawType, aVarM182074b);
        if (interfaceC58192iM182028c != null) {
            return interfaceC58192iM182028c;
        }
        InterfaceC58192i<T> interfaceC58192iM182029d = m182029d(type, rawType);
        if (interfaceC58192iM182029d != null) {
            return interfaceC58192iM182029d;
        }
        String strM182027a = m182027a(rawType);
        if (strM182027a != null) {
            return new n(strM182027a);
        }
        if (aVarM182074b == InterfaceC19441s.a.ALLOW) {
            return m182032f(rawType);
        }
        return new o("Unable to create instance of " + rawType + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    /* renamed from: f */
    public final <T> InterfaceC58192i<T> m182032f(Class<? super T> cls) {
        if (this.f231433b) {
            return new j(cls);
        }
        return new l("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public String toString() {
        return this.f231432a.toString();
    }
}
