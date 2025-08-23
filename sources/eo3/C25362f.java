package eo3;

import android.content.Context;
import android.util.Base64OutputStream;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import dp3.InterfaceC22896i;
import eo3.InterfaceC25366j;
import gn3.InterfaceC30411a;
import go3.InterfaceC30523b;
import hn3.C32499a0;
import hn3.C32502c;
import hn3.C32516q;
import hn3.InterfaceC32503d;
import hn3.InterfaceC32506g;
import io.ably.lib.transport.Defaults;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p308i3.C33559q;

/* compiled from: DefaultHeartBeatController.java */
/* renamed from: eo3.f */
/* loaded from: classes10.dex */
public class C25362f implements InterfaceC25365i, InterfaceC25366j {

    /* renamed from: a */
    public final InterfaceC30523b<C25367k> f91414a;

    /* renamed from: b */
    public final Context f91415b;

    /* renamed from: c */
    public final InterfaceC30523b<InterfaceC22896i> f91416c;

    /* renamed from: d */
    public final Set<InterfaceC25363g> f91417d;

    /* renamed from: e */
    public final Executor f91418e;

    public C25362f(final Context context, final String str, Set<InterfaceC25363g> set, InterfaceC30523b<InterfaceC22896i> interfaceC30523b, Executor executor) {
        this((InterfaceC30523b<C25367k>) new InterfaceC30523b() { // from class: eo3.e
            @Override // go3.InterfaceC30523b
            public final Object get() {
                return C25362f.m75236d(context, str);
            }
        }, set, executor, interfaceC30523b, context);
    }

    /* renamed from: c */
    public static /* synthetic */ String m75235c(C25362f c25362f) {
        String string;
        synchronized (c25362f) {
            try {
                C25367k c25367k = c25362f.f91414a.get();
                List<AbstractC25368l> listM75248c = c25367k.m75248c();
                c25367k.m75247b();
                JSONArray jSONArray = new JSONArray();
                for (int i14 = 0; i14 < listM75248c.size(); i14++) {
                    AbstractC25368l abstractC25368l = listM75248c.get(i14);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Defaults.ABLY_AGENT_PARAM, abstractC25368l.mo75234c());
                    jSONObject.put("dates", new JSONArray((Collection) abstractC25368l.mo75233b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return string;
    }

    /* renamed from: d */
    public static /* synthetic */ C25367k m75236d(Context context, String str) {
        return new C25367k(context, str);
    }

    /* renamed from: e */
    public static /* synthetic */ C25362f m75237e(C32499a0 c32499a0, InterfaceC32503d interfaceC32503d) {
        return new C25362f((Context) interfaceC32503d.mo96197a(Context.class), ((FirebaseApp) interfaceC32503d.mo96197a(FirebaseApp.class)).m53259p(), (Set<InterfaceC25363g>) interfaceC32503d.m96233c(InterfaceC25363g.class), (InterfaceC30523b<InterfaceC22896i>) interfaceC32503d.mo96200e(InterfaceC22896i.class), (Executor) interfaceC32503d.mo96203h(c32499a0));
    }

    /* renamed from: f */
    public static /* synthetic */ Void m75238f(C25362f c25362f) {
        synchronized (c25362f) {
            c25362f.f91414a.get().m75256k(System.currentTimeMillis(), c25362f.f91416c.get().getUserAgent());
        }
        return null;
    }

    @NonNull
    /* renamed from: g */
    public static C32502c<C25362f> m75239g() {
        final C32499a0 c32499a0M96195a = C32499a0.m96195a(InterfaceC30411a.class, Executor.class);
        return C32502c.m96210f(C25362f.class, InterfaceC25365i.class, InterfaceC25366j.class).m96224b(C32516q.m96277l(Context.class)).m96224b(C32516q.m96277l(FirebaseApp.class)).m96224b(C32516q.m96280o(InterfaceC25363g.class)).m96224b(C32516q.m96279n(InterfaceC22896i.class)).m96224b(C32516q.m96276k(c32499a0M96195a)).m96228f(new InterfaceC32506g() { // from class: eo3.d
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return C25362f.m75237e(c32499a0M96195a, interfaceC32503d);
            }
        }).m96226d();
    }

    @Override // eo3.InterfaceC25366j
    @NonNull
    /* renamed from: a */
    public synchronized InterfaceC25366j.a mo75240a(@NonNull String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C25367k c25367k = this.f91414a.get();
        if (!c25367k.m75254i(jCurrentTimeMillis)) {
            return InterfaceC25366j.a.NONE;
        }
        c25367k.m75252g();
        return InterfaceC25366j.a.GLOBAL;
    }

    @Override // eo3.InterfaceC25365i
    /* renamed from: b */
    public Task<String> mo75241b() {
        return !C33559q.m99684a(this.f91415b) ? Tasks.forResult("") : Tasks.call(this.f91418e, new Callable() { // from class: eo3.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C25362f.m75235c(this.f91410d);
            }
        });
    }

    /* renamed from: h */
    public Task<Void> m75242h() {
        return this.f91417d.size() <= 0 ? Tasks.forResult(null) : !C33559q.m99684a(this.f91415b) ? Tasks.forResult(null) : Tasks.call(this.f91418e, new Callable() { // from class: eo3.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C25362f.m75238f(this.f91409d);
            }
        });
    }

    public C25362f(InterfaceC30523b<C25367k> interfaceC30523b, Set<InterfaceC25363g> set, Executor executor, InterfaceC30523b<InterfaceC22896i> interfaceC30523b2, Context context) {
        this.f91414a = interfaceC30523b;
        this.f91417d = set;
        this.f91418e = executor;
        this.f91416c = interfaceC30523b2;
        this.f91415b = context;
    }
}
