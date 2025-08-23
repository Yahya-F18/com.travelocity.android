package hn3;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import go3.InterfaceC30523b;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: ComponentDiscovery.java */
/* renamed from: hn3.f */
/* loaded from: classes10.dex */
public final class C32505f<T> {

    /* renamed from: a */
    public final T f122207a;

    /* renamed from: b */
    public final c<T> f122208b;

    /* compiled from: ComponentDiscovery.java */
    /* renamed from: hn3.f$b */
    public static class b implements c<Context> {

        /* renamed from: a */
        public final Class<? extends Service> f122209a;

        /* renamed from: b */
        public final Bundle m96239b(Context context) throws PackageManager.NameNotFoundException {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("ComponentDiscovery", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, this.f122209a), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("ComponentDiscovery", this.f122209a + " has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("ComponentDiscovery", "Application info not found.");
                return null;
            }
        }

        @Override // hn3.C32505f.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<String> mo96238a(Context context) throws PackageManager.NameNotFoundException {
            Bundle bundleM96239b = m96239b(context);
            if (bundleM96239b == null) {
                Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : bundleM96239b.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundleM96239b.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }

        public b(Class<? extends Service> cls) {
            this.f122209a = cls;
        }
    }

    /* compiled from: ComponentDiscovery.java */
    /* renamed from: hn3.f$c */
    public interface c<T> {
        /* renamed from: a */
        List<String> mo96238a(T t14);
    }

    public C32505f(T t14, c<T> cVar) {
        this.f122207a = t14;
        this.f122208b = cVar;
    }

    /* renamed from: c */
    public static C32505f<Context> m96235c(Context context, Class<? extends Service> cls) {
        return new C32505f<>(context, new b(cls));
    }

    /* renamed from: d */
    public static ComponentRegistrar m96236d(String str) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new InvalidRegistrarException(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
        } catch (ClassNotFoundException unused) {
            Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str));
            return null;
        } catch (IllegalAccessException e14) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e14);
        } catch (InstantiationException e15) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e15);
        } catch (NoSuchMethodException e16) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e16);
        } catch (InvocationTargetException e17) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e17);
        }
    }

    /* renamed from: b */
    public List<InterfaceC30523b<ComponentRegistrar>> m96237b() {
        ArrayList arrayList = new ArrayList();
        for (final String str : this.f122208b.mo96238a(this.f122207a)) {
            arrayList.add(new InterfaceC30523b() { // from class: hn3.e
                @Override // go3.InterfaceC30523b
                public final Object get() {
                    return C32505f.m96236d(str);
                }
            });
        }
        return arrayList;
    }
}
