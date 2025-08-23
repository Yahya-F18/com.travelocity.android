package vn3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import kn3.C40948g;
import nn3.C55681a1;
import nn3.C55693f0;
import nn3.C55698i;
import nn3.C55703k0;
import nn3.EnumC55695g0;
import nn3.InterfaceC55691e0;
import on3.C57977f;
import org.json.JSONObject;
import sn3.C69421b;
import tn3.C73795g;
import vn3.C78118g;

/* compiled from: SettingsController.java */
/* renamed from: vn3.g */
/* loaded from: classes10.dex */
public class C78118g implements InterfaceC78121j {

    /* renamed from: a */
    public final Context f320023a;

    /* renamed from: b */
    public final C78122k f320024b;

    /* renamed from: c */
    public final C78119h f320025c;

    /* renamed from: d */
    public final InterfaceC55691e0 f320026d;

    /* renamed from: e */
    public final C78112a f320027e;

    /* renamed from: f */
    public final InterfaceC78123l f320028f;

    /* renamed from: g */
    public final C55693f0 f320029g;

    /* renamed from: h */
    public final AtomicReference<C78115d> f320030h;

    /* renamed from: i */
    public final AtomicReference<TaskCompletionSource<C78115d>> f320031i;

    /* compiled from: SettingsController.java */
    /* renamed from: vn3.g$a */
    public class a implements SuccessContinuation<Void, Void> {

        /* renamed from: a */
        public final /* synthetic */ C57977f f320032a;

        public a(C57977f c57977f) {
            this.f320032a = c57977f;
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Task<Void> then(Void r54) throws Exception {
            JSONObject jSONObject = (JSONObject) this.f320032a.network.m181324c().submit(new Callable() { // from class: vn3.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C78118g.a aVar = this.f320022d;
                    return C78118g.this.f320028f.mo245409a(C78118g.this.f320024b, true);
                }
            }).get();
            if (jSONObject != null) {
                C78115d c78115dM245440b = C78118g.this.f320025c.m245440b(jSONObject);
                C78118g.this.f320027e.m245406c(c78115dM245440b.f320007c, jSONObject);
                C78118g.this.m245435q(jSONObject, "Loaded settings: ");
                C78118g c78118g = C78118g.this;
                c78118g.m245436r(c78118g.f320024b.f320040f);
                C78118g.this.f320030h.set(c78115dM245440b);
                ((TaskCompletionSource) C78118g.this.f320031i.get()).trySetResult(c78115dM245440b);
            }
            return Tasks.forResult(null);
        }
    }

    public C78118g(Context context, C78122k c78122k, InterfaceC55691e0 interfaceC55691e0, C78119h c78119h, C78112a c78112a, InterfaceC78123l interfaceC78123l, C55693f0 c55693f0) {
        AtomicReference<C78115d> atomicReference = new AtomicReference<>();
        this.f320030h = atomicReference;
        this.f320031i = new AtomicReference<>(new TaskCompletionSource());
        this.f320023a = context;
        this.f320024b = c78122k;
        this.f320026d = interfaceC55691e0;
        this.f320025c = c78119h;
        this.f320027e = c78112a;
        this.f320028f = interfaceC78123l;
        this.f320029g = c55693f0;
        atomicReference.set(C78113b.m245407b(interfaceC55691e0));
    }

    /* renamed from: l */
    public static C78118g m245427l(Context context, String str, C55703k0 c55703k0, C69421b c69421b, String str2, String str3, C73795g c73795g, C55693f0 c55693f0) {
        String strM173770g = c55703k0.m173770g();
        C55681a1 c55681a1 = new C55681a1();
        return new C78118g(context, new C78122k(str, c55703k0.m173771h(), c55703k0.m173772i(), c55703k0.m173773j(), c55703k0, C55698i.m173739h(C55698i.m173744m(context), str, str3, str2), str3, str2, EnumC55695g0.m173718b(strM173770g).m173719i()), c55681a1, new C78119h(c55681a1), new C78112a(c73795g), new C78114c(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), c69421b), c55693f0);
    }

    @Override // vn3.InterfaceC78121j
    /* renamed from: a */
    public C78115d mo245428a() {
        return this.f320030h.get();
    }

    @Override // vn3.InterfaceC78121j
    /* renamed from: b */
    public Task<C78115d> mo245429b() {
        return this.f320031i.get().getTask();
    }

    /* renamed from: k */
    public boolean m245430k() {
        return !m245432n().equals(this.f320024b.f320040f);
    }

    /* renamed from: m */
    public final C78115d m245431m(EnumC78116e enumC78116e) throws Throwable {
        C78115d c78115d = null;
        try {
            if (!EnumC78116e.SKIP_CACHE_LOOKUP.equals(enumC78116e)) {
                JSONObject jSONObjectM245405b = this.f320027e.m245405b();
                if (jSONObjectM245405b != null) {
                    C78115d c78115dM245440b = this.f320025c.m245440b(jSONObjectM245405b);
                    if (c78115dM245440b == null) {
                        C40948g.m122788f().m122793e("Failed to parse cached settings data.", null);
                        return null;
                    }
                    m245435q(jSONObjectM245405b, "Loaded cached settings: ");
                    long jMo173651a = this.f320026d.mo173651a();
                    if (!EnumC78116e.IGNORE_CACHE_EXPIRATION.equals(enumC78116e) && c78115dM245440b.m245417a(jMo173651a)) {
                        C40948g.m122788f().m122796i("Cached settings have expired.");
                        return null;
                    }
                    try {
                        C40948g.m122788f().m122796i("Returning cached settings.");
                        return c78115dM245440b;
                    } catch (Exception e14) {
                        e = e14;
                        c78115d = c78115dM245440b;
                        C40948g.m122788f().m122793e("Failed to get cached settings", e);
                        return c78115d;
                    }
                }
                C40948g.m122788f().m122790b("No cached settings data found.");
            }
            return null;
        } catch (Exception e15) {
            e = e15;
        }
    }

    /* renamed from: n */
    public final String m245432n() {
        return C55698i.m173748q(this.f320023a).getString("existing_instance_identifier", "");
    }

    /* renamed from: o */
    public Task<Void> m245433o(C57977f c57977f) {
        return m245434p(EnumC78116e.USE_CACHE, c57977f);
    }

    /* renamed from: p */
    public Task<Void> m245434p(EnumC78116e enumC78116e, C57977f c57977f) throws Throwable {
        C78115d c78115dM245431m;
        if (!m245430k() && (c78115dM245431m = m245431m(enumC78116e)) != null) {
            this.f320030h.set(c78115dM245431m);
            this.f320031i.get().trySetResult(c78115dM245431m);
            return Tasks.forResult(null);
        }
        C78115d c78115dM245431m2 = m245431m(EnumC78116e.IGNORE_CACHE_EXPIRATION);
        if (c78115dM245431m2 != null) {
            this.f320030h.set(c78115dM245431m2);
            this.f320031i.get().trySetResult(c78115dM245431m2);
        }
        return this.f320029g.m173711k().onSuccessTask(c57977f.common, new a(c57977f));
    }

    /* renamed from: q */
    public final void m245435q(JSONObject jSONObject, String str) {
        C40948g.m122788f().m122790b(str + jSONObject.toString());
    }

    @SuppressLint({"CommitPrefEdits"})
    /* renamed from: r */
    public final boolean m245436r(String str) {
        SharedPreferences.Editor editorEdit = C55698i.m173748q(this.f320023a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }
}
