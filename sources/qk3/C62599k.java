package qk3;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: MetadataBackendRegistry.java */
/* renamed from: qk3.k */
/* loaded from: classes10.dex */
public class C62599k implements InterfaceC62593e {

    /* renamed from: a */
    public final a f249273a;

    /* renamed from: b */
    public final C62597i f249274b;

    /* renamed from: c */
    public final Map<String, InterfaceC62601m> f249275c;

    /* compiled from: MetadataBackendRegistry.java */
    /* renamed from: qk3.k$a */
    public static class a {

        /* renamed from: a */
        public final Context f249276a;

        /* renamed from: b */
        public Map<String, String> f249277b = null;

        public a(Context context) {
            this.f249276a = context;
        }

        /* renamed from: d */
        public static Bundle m194863d(Context context) throws PackageManager.NameNotFoundException {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
                return null;
            }
        }

        /* renamed from: a */
        public final Map<String, String> m194864a(Context context) throws PackageManager.NameNotFoundException {
            Bundle bundleM194863d = m194863d(context);
            if (bundleM194863d == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                return Collections.EMPTY_MAP;
            }
            HashMap map = new HashMap();
            for (String str : bundleM194863d.keySet()) {
                Object obj = bundleM194863d.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            map.put(strTrim, str.substring(8));
                        }
                    }
                }
            }
            return map;
        }

        /* renamed from: b */
        public InterfaceC62592d m194865b(String str) {
            String str2 = m194866c().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (InterfaceC62592d) Class.forName(str2).asSubclass(InterfaceC62592d.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e14) {
                Log.w("BackendRegistry", String.format("Class %s is not found.", str2), e14);
                return null;
            } catch (IllegalAccessException e15) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e15);
                return null;
            } catch (InstantiationException e16) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e16);
                return null;
            } catch (NoSuchMethodException e17) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e17);
                return null;
            } catch (InvocationTargetException e18) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e18);
                return null;
            }
        }

        /* renamed from: c */
        public final Map<String, String> m194866c() {
            if (this.f249277b == null) {
                this.f249277b = m194864a(this.f249276a);
            }
            return this.f249277b;
        }
    }

    public C62599k(Context context, C62597i c62597i) {
        this(new a(context), c62597i);
    }

    @Override // qk3.InterfaceC62593e
    public synchronized InterfaceC62601m get(String str) {
        if (this.f249275c.containsKey(str)) {
            return this.f249275c.get(str);
        }
        InterfaceC62592d interfaceC62592dM194865b = this.f249273a.m194865b(str);
        if (interfaceC62592dM194865b == null) {
            return null;
        }
        InterfaceC62601m interfaceC62601mCreate = interfaceC62592dM194865b.create(this.f249274b.m194859a(str));
        this.f249275c.put(str, interfaceC62601mCreate);
        return interfaceC62601mCreate;
    }

    public C62599k(a aVar, C62597i c62597i) {
        this.f249275c = new HashMap();
        this.f249273a = aVar;
        this.f249274b = c62597i;
    }
}
