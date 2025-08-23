package fp3;

import android.util.Log;
import com.google.android.gms.common.util.BiConsumer;
import com.google.firebase.remoteconfig.internal.C19410b;
import ep3.InterfaceC25409k;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;

/* compiled from: ConfigGetParameterHandler.java */
/* renamed from: fp3.l */
/* loaded from: classes10.dex */
public class C27823l {

    /* renamed from: e */
    public static final Charset f102999e = Charset.forName("UTF-8");

    /* renamed from: f */
    public static final Pattern f103000f = Pattern.compile("^(1|true|t|yes|y|on)$", 2);

    /* renamed from: g */
    public static final Pattern f103001g = Pattern.compile("^(0|false|f|no|n|off|)$", 2);

    /* renamed from: a */
    public final Set<BiConsumer<String, C19410b>> f103002a = new HashSet();

    /* renamed from: b */
    public final Executor f103003b;

    /* renamed from: c */
    public final C27816e f103004c;

    /* renamed from: d */
    public final C27816e f103005d;

    public C27823l(Executor executor, C27816e c27816e, C27816e c27816e2) {
        this.f103003b = executor;
        this.f103004c = c27816e;
        this.f103005d = c27816e2;
    }

    /* renamed from: e */
    public static C19410b m82924e(C27816e c27816e) {
        return c27816e.m82917f();
    }

    /* renamed from: f */
    public static Set<String> m82925f(C27816e c27816e) {
        HashSet hashSet = new HashSet();
        C19410b c19410bM82924e = m82924e(c27816e);
        if (c19410bM82924e != null) {
            Iterator<String> itKeys = c19410bM82924e.m53757g().keys();
            while (itKeys.hasNext()) {
                hashSet.add(itKeys.next());
            }
        }
        return hashSet;
    }

    /* renamed from: g */
    public static String m82926g(C27816e c27816e, String str) {
        C19410b c19410bM82924e = m82924e(c27816e);
        if (c19410bM82924e == null) {
            return null;
        }
        try {
            return c19410bM82924e.m53757g().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static void m82927i(String str, String str2) {
        Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", str2, str));
    }

    /* renamed from: b */
    public void m82928b(BiConsumer<String, C19410b> biConsumer) {
        synchronized (this.f103002a) {
            this.f103002a.add(biConsumer);
        }
    }

    /* renamed from: c */
    public final void m82929c(final String str, final C19410b c19410b) {
        if (c19410b == null) {
            return;
        }
        synchronized (this.f103002a) {
            try {
                for (final BiConsumer<String, C19410b> biConsumer : this.f103002a) {
                    this.f103003b.execute(new Runnable() { // from class: fp3.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            biConsumer.accept(str, c19410b);
                        }
                    });
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: d */
    public Map<String, InterfaceC25409k> m82930d() {
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(m82925f(this.f103004c));
        hashSet.addAll(m82925f(this.f103005d));
        HashMap map = new HashMap();
        for (String str : hashSet) {
            map.put(str, m82931h(str));
        }
        return map;
    }

    /* renamed from: h */
    public InterfaceC25409k m82931h(String str) {
        String strM82926g = m82926g(this.f103004c, str);
        if (strM82926g != null) {
            m82929c(str, m82924e(this.f103004c));
            return new C27828q(strM82926g, 2);
        }
        String strM82926g2 = m82926g(this.f103005d, str);
        if (strM82926g2 != null) {
            return new C27828q(strM82926g2, 1);
        }
        m82927i(str, "FirebaseRemoteConfigValue");
        return new C27828q("", 0);
    }
}
