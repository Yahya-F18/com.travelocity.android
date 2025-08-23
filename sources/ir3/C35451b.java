package ir3;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: Bus.java */
/* renamed from: ir3.b */
/* loaded from: classes11.dex */
public class C35451b {
    public static final String DEFAULT_IDENTIFIER = "default";
    private final InterfaceC35458i enforcer;
    private final ThreadLocal<ConcurrentLinkedQueue<c>> eventsToDispatch;
    private final ConcurrentMap<Class<?>, Set<Class<?>>> flattenHierarchyCache;
    private final InterfaceC35455f handlerFinder;
    private final ConcurrentMap<Class<?>, Set<C35453d>> handlersByType;
    private final String identifier;
    private final ThreadLocal<Boolean> isDispatching;
    private final ConcurrentMap<Class<?>, C35454e> producersByType;

    /* compiled from: Bus.java */
    /* renamed from: ir3.b$a */
    public class a extends ThreadLocal<ConcurrentLinkedQueue<c>> {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConcurrentLinkedQueue<c> initialValue() {
            return new ConcurrentLinkedQueue<>();
        }
    }

    /* compiled from: Bus.java */
    /* renamed from: ir3.b$b */
    public class b extends ThreadLocal<Boolean> {
        public b() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean initialValue() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: Bus.java */
    /* renamed from: ir3.b$c */
    public static class c {

        /* renamed from: a */
        public final Object f135461a;

        /* renamed from: b */
        public final C35453d f135462b;

        public c(Object obj, C35453d c35453d) {
            this.f135461a = obj;
            this.f135462b = c35453d;
        }
    }

    public C35451b() {
        this("default");
    }

    private void dispatchProducerResultToHandler(C35453d c35453d, C35454e c35454e) throws IllegalAccessException, IllegalArgumentException {
        Object objM105887c;
        try {
            objM105887c = c35454e.m105887c();
        } catch (InvocationTargetException e14) {
            throwRuntimeException("Producer " + c35454e + " threw an exception.", e14);
            objM105887c = null;
        }
        if (objM105887c == null) {
            return;
        }
        dispatch(objM105887c, c35453d);
    }

    private Set<Class<?>> getClassesFor(Class<?> cls) {
        LinkedList linkedList = new LinkedList();
        HashSet hashSet = new HashSet();
        linkedList.add(cls);
        while (!linkedList.isEmpty()) {
            Class cls2 = (Class) linkedList.remove(0);
            hashSet.add(cls2);
            Class superclass = cls2.getSuperclass();
            if (superclass != null) {
                linkedList.add(superclass);
            }
        }
        return hashSet;
    }

    private static void throwRuntimeException(String str, InvocationTargetException invocationTargetException) {
        Throwable cause = invocationTargetException.getCause();
        if (cause != null) {
            throw new RuntimeException(str + ": " + cause.getMessage(), cause);
        }
        throw new RuntimeException(str + ": " + invocationTargetException.getMessage(), invocationTargetException);
    }

    public void dispatch(Object obj, C35453d c35453d) throws IllegalAccessException, IllegalArgumentException {
        try {
            c35453d.m105882a(obj);
        } catch (InvocationTargetException e14) {
            throwRuntimeException("Could not dispatch event: " + obj.getClass() + " to handler " + c35453d, e14);
        }
    }

    public void dispatchQueuedEvents() {
        if (this.isDispatching.get().booleanValue()) {
            return;
        }
        this.isDispatching.set(Boolean.TRUE);
        while (true) {
            try {
                c cVarPoll = this.eventsToDispatch.get().poll();
                if (cVarPoll == null) {
                    return;
                }
                if (cVarPoll.f135462b.m105884c()) {
                    dispatch(cVarPoll.f135461a, cVarPoll.f135462b);
                }
            } finally {
                this.isDispatching.set(Boolean.FALSE);
            }
        }
    }

    public void enqueueEvent(Object obj, C35453d c35453d) {
        this.eventsToDispatch.get().offer(new c(obj, c35453d));
    }

    public Set<Class<?>> flattenHierarchy(Class<?> cls) {
        Set<Class<?>> set = this.flattenHierarchyCache.get(cls);
        if (set != null) {
            return set;
        }
        Set<Class<?>> classesFor = getClassesFor(cls);
        Set<Class<?>> setPutIfAbsent = this.flattenHierarchyCache.putIfAbsent(cls, classesFor);
        return setPutIfAbsent == null ? classesFor : setPutIfAbsent;
    }

    public Set<C35453d> getHandlersForEventType(Class<?> cls) {
        return this.handlersByType.get(cls);
    }

    public C35454e getProducerForEventType(Class<?> cls) {
        return this.producersByType.get(cls);
    }

    public void post(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Event to post must not be null.");
        }
        this.enforcer.mo105890a(this);
        Iterator<Class<?>> it = flattenHierarchy(obj.getClass()).iterator();
        boolean z14 = false;
        while (it.hasNext()) {
            Set<C35453d> handlersForEventType = getHandlersForEventType(it.next());
            if (handlersForEventType != null && !handlersForEventType.isEmpty()) {
                Iterator<C35453d> it4 = handlersForEventType.iterator();
                while (it4.hasNext()) {
                    enqueueEvent(obj, it4.next());
                }
                z14 = true;
            }
        }
        if (!z14 && !(obj instanceof C35452c)) {
            post(new C35452c(this, obj));
        }
        dispatchQueuedEvents();
    }

    public void register(Object obj) throws IllegalAccessException, IllegalArgumentException {
        Set<C35453d> setPutIfAbsent;
        if (obj == null) {
            throw new NullPointerException("Object to register must not be null.");
        }
        this.enforcer.mo105890a(this);
        Map<Class<?>, C35454e> mapMo105889b = this.handlerFinder.mo105889b(obj);
        for (Class<?> cls : mapMo105889b.keySet()) {
            C35454e c35454e = mapMo105889b.get(cls);
            C35454e c35454ePutIfAbsent = this.producersByType.putIfAbsent(cls, c35454e);
            if (c35454ePutIfAbsent != null) {
                throw new IllegalArgumentException("Producer method for type " + cls + " found on type " + c35454e.f135469a.getClass() + ", but already registered by type " + c35454ePutIfAbsent.f135469a.getClass() + TypeaheadConstants.DOT_VALUE);
            }
            Set<C35453d> set = this.handlersByType.get(cls);
            if (set != null && !set.isEmpty()) {
                Iterator<C35453d> it = set.iterator();
                while (it.hasNext()) {
                    dispatchProducerResultToHandler(it.next(), c35454e);
                }
            }
        }
        Map<Class<?>, Set<C35453d>> mapMo105888a = this.handlerFinder.mo105888a(obj);
        for (Class<?> cls2 : mapMo105888a.keySet()) {
            Set<C35453d> copyOnWriteArraySet = this.handlersByType.get(cls2);
            if (copyOnWriteArraySet == null && (setPutIfAbsent = this.handlersByType.putIfAbsent(cls2, (copyOnWriteArraySet = new CopyOnWriteArraySet<>()))) != null) {
                copyOnWriteArraySet = setPutIfAbsent;
            }
            if (!copyOnWriteArraySet.addAll(mapMo105888a.get(cls2))) {
                throw new IllegalArgumentException("Object already registered.");
            }
        }
        for (Map.Entry<Class<?>, Set<C35453d>> entry : mapMo105888a.entrySet()) {
            C35454e c35454e2 = this.producersByType.get(entry.getKey());
            if (c35454e2 != null && c35454e2.m105886b()) {
                for (C35453d c35453d : entry.getValue()) {
                    if (!c35454e2.m105886b()) {
                        break;
                    } else if (c35453d.m105884c()) {
                        dispatchProducerResultToHandler(c35453d, c35454e2);
                    }
                }
            }
        }
    }

    public String toString() {
        return "[Bus \"" + this.identifier + "\"]";
    }

    public void unregister(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Object to unregister must not be null.");
        }
        this.enforcer.mo105890a(this);
        for (Map.Entry<Class<?>, C35454e> entry : this.handlerFinder.mo105889b(obj).entrySet()) {
            Class<?> key = entry.getKey();
            C35454e producerForEventType = getProducerForEventType(key);
            C35454e value = entry.getValue();
            if (value == null || !value.equals(producerForEventType)) {
                throw new IllegalArgumentException("Missing event producer for an annotated method. Is " + obj.getClass() + " registered?");
            }
            this.producersByType.remove(key).m105885a();
        }
        for (Map.Entry<Class<?>, Set<C35453d>> entry2 : this.handlerFinder.mo105888a(obj).entrySet()) {
            Set<C35453d> handlersForEventType = getHandlersForEventType(entry2.getKey());
            Set<C35453d> value2 = entry2.getValue();
            if (handlersForEventType == null || !handlersForEventType.containsAll(value2)) {
                throw new IllegalArgumentException("Missing event handler for an annotated method. Is " + obj.getClass() + " registered?");
            }
            for (C35453d c35453d : handlersForEventType) {
                if (value2.contains(c35453d)) {
                    c35453d.m105883b();
                }
            }
            handlersForEventType.removeAll(value2);
        }
    }

    public C35451b(String str) {
        this(InterfaceC35458i.f135475b, str);
    }

    public C35451b(InterfaceC35458i interfaceC35458i) {
        this(interfaceC35458i, "default");
    }

    public C35451b(InterfaceC35458i interfaceC35458i, String str) {
        this(interfaceC35458i, str, InterfaceC35455f.f135473a);
    }

    public C35451b(InterfaceC35458i interfaceC35458i, String str, InterfaceC35455f interfaceC35455f) {
        this.handlersByType = new ConcurrentHashMap();
        this.producersByType = new ConcurrentHashMap();
        this.eventsToDispatch = new a();
        this.isDispatching = new b();
        this.flattenHierarchyCache = new ConcurrentHashMap();
        this.enforcer = interfaceC35458i;
        this.identifier = str;
        this.handlerFinder = interfaceC35455f;
    }
}
