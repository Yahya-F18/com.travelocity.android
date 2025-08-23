package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p039b8.InterfaceC6142a;
import p057c8.C7614a;

/* compiled from: AppInitializer.java */
/* renamed from: androidx.startup.a */
/* loaded from: classes12.dex */
public final class C4770a {

    /* renamed from: d */
    public static volatile C4770a f26292d;

    /* renamed from: e */
    public static final Object f26293e = new Object();

    /* renamed from: c */
    @NonNull
    public final Context f26296c;

    /* renamed from: b */
    @NonNull
    public final Set<Class<? extends InterfaceC6142a<?>>> f26295b = new HashSet();

    /* renamed from: a */
    @NonNull
    public final Map<Class<?>, Object> f26294a = new HashMap();

    public C4770a(@NonNull Context context) {
        this.f26296c = context.getApplicationContext();
    }

    @NonNull
    /* renamed from: e */
    public static C4770a m22840e(@NonNull Context context) {
        if (f26292d == null) {
            synchronized (f26293e) {
                try {
                    if (f26292d == null) {
                        f26292d = new C4770a(context);
                    }
                } finally {
                }
            }
        }
        return f26292d;
    }

    /* renamed from: a */
    public void m22841a() {
        try {
            try {
                C7614a.m31701a("Startup");
                m22842b(this.f26296c.getPackageManager().getProviderInfo(new ComponentName(this.f26296c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
            } catch (PackageManager.NameNotFoundException e14) {
                throw new StartupException(e14);
            }
        } finally {
            C7614a.m31702b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public void m22842b(Bundle bundle) throws ClassNotFoundException {
        String string = this.f26296c.getString(C4769R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (InterfaceC6142a.class.isAssignableFrom(cls)) {
                            this.f26295b.add(cls);
                        }
                    }
                }
                Iterator<Class<? extends InterfaceC6142a<?>>> it = this.f26295b.iterator();
                while (it.hasNext()) {
                    m22844d(it.next(), hashSet);
                }
            } catch (ClassNotFoundException e14) {
                throw new StartupException(e14);
            }
        }
    }

    @NonNull
    /* renamed from: c */
    public <T> T m22843c(@NonNull Class<? extends InterfaceC6142a<?>> cls) {
        T t14;
        synchronized (f26293e) {
            try {
                t14 = (T) this.f26294a.get(cls);
                if (t14 == null) {
                    t14 = (T) m22844d(cls, new HashSet());
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return t14;
    }

    @NonNull
    /* renamed from: d */
    public final <T> T m22844d(@NonNull Class<? extends InterfaceC6142a<?>> cls, @NonNull Set<Class<?>> set) {
        T t14;
        if (C7614a.m31704d()) {
            try {
                C7614a.m31701a(cls.getSimpleName());
            } finally {
                C7614a.m31702b();
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f26294a.containsKey(cls)) {
            t14 = (T) this.f26294a.get(cls);
        } else {
            set.add(cls);
            try {
                InterfaceC6142a<?> interfaceC6142aNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                List<Class<? extends InterfaceC6142a<?>>> listDependencies = interfaceC6142aNewInstance.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class<? extends InterfaceC6142a<?>> cls2 : listDependencies) {
                        if (!this.f26294a.containsKey(cls2)) {
                            m22844d(cls2, set);
                        }
                    }
                }
                t14 = (T) interfaceC6142aNewInstance.create(this.f26296c);
                set.remove(cls);
                this.f26294a.put(cls, t14);
            } catch (Throwable th4) {
                throw new StartupException(th4);
            }
        }
        return t14;
    }

    @NonNull
    /* renamed from: f */
    public <T> T m22845f(@NonNull Class<? extends InterfaceC6142a<T>> cls) {
        return (T) m22843c(cls);
    }

    /* renamed from: g */
    public boolean m22846g(@NonNull Class<? extends InterfaceC6142a<?>> cls) {
        return this.f26295b.contains(cls);
    }
}
