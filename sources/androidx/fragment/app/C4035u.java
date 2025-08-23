package androidx.fragment.app;

import androidx.annotation.NonNull;
import androidx.collection.C1739a1;
import androidx.fragment.app.Fragment;
import java.lang.reflect.InvocationTargetException;

/* compiled from: FragmentFactory.java */
/* renamed from: androidx.fragment.app.u */
/* loaded from: classes.dex */
public class C4035u {
    private static final C1739a1<ClassLoader, C1739a1<String, Class<?>>> sClassCacheMap = new C1739a1<>();

    public static boolean isFragmentClass(@NonNull ClassLoader classLoader, @NonNull String str) {
        try {
            return Fragment.class.isAssignableFrom(loadClass(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @NonNull
    private static Class<?> loadClass(@NonNull ClassLoader classLoader, @NonNull String str) throws ClassNotFoundException {
        C1739a1<ClassLoader, C1739a1<String, Class<?>>> c1739a1 = sClassCacheMap;
        C1739a1<String, Class<?>> c1739a12 = c1739a1.get(classLoader);
        if (c1739a12 == null) {
            c1739a12 = new C1739a1<>();
            c1739a1.put(classLoader, c1739a12);
        }
        Class<?> cls = c1739a12.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c1739a12.put(str, cls2);
        return cls2;
    }

    @NonNull
    public static Class<? extends Fragment> loadFragmentClass(@NonNull ClassLoader classLoader, @NonNull String str) {
        try {
            return loadClass(classLoader, str);
        } catch (ClassCastException e14) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e14);
        } catch (ClassNotFoundException e15) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists", e15);
        }
    }

    @NonNull
    public Fragment instantiate(@NonNull ClassLoader classLoader, @NonNull String str) {
        try {
            return loadFragmentClass(classLoader, str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e14) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e14);
        } catch (InstantiationException e15) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e15);
        } catch (NoSuchMethodException e16) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e16);
        } catch (InvocationTargetException e17) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e17);
        }
    }
}
