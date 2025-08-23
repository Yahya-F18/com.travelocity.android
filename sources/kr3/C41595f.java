package kr3;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.usebutton.merchant.exception.ApplicationIdNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kr3.AbstractRunnableC41590c0;
import kr3.C41588b0;
import kr3.C41597g;
import kr3.C41607q;
import lr3.InterfaceC45132b;
import org.json.JSONException;

/* compiled from: ButtonInternalImpl.java */
/* renamed from: kr3.f */
/* loaded from: classes11.dex */
public final class C41595f implements InterfaceC41593e {

    /* renamed from: d */
    public static final String f165329d = C41597g.class.getSimpleName();

    /* renamed from: b */
    public final Executor f165331b;

    /* renamed from: c */
    public final AtomicBoolean f165332c = new AtomicBoolean();

    /* renamed from: a */
    public ArrayList<C41597g.a> f165330a = new ArrayList<>();

    /* compiled from: ButtonInternalImpl.java */
    /* renamed from: kr3.f$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC41586a0 f165333d;

        public a(InterfaceC41586a0 interfaceC41586a0) {
            this.f165333d = interfaceC41586a0;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f165333d.mo131063a(null, new ApplicationIdNotFoundException());
        }
    }

    /* compiled from: ButtonInternalImpl.java */
    /* renamed from: kr3.f$b */
    public class b implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC41586a0 f165335d;

        public b(InterfaceC41586a0 interfaceC41586a0) {
            this.f165335d = interfaceC41586a0;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f165335d.mo131063a(null, null);
        }
    }

    /* compiled from: ButtonInternalImpl.java */
    /* renamed from: kr3.f$c */
    public class c implements AbstractRunnableC41590c0.a<C41588b0> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC41586a0 f165337a;

        /* renamed from: b */
        public final /* synthetic */ String f165338b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC41599i f165339c;

        /* compiled from: ButtonInternalImpl.java */
        /* renamed from: kr3.f$c$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f165337a.mo131063a(null, null);
            }
        }

        /* compiled from: ButtonInternalImpl.java */
        /* renamed from: kr3.f$c$b */
        public class b implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ Intent f165342d;

            public b(Intent intent) {
                this.f165342d = intent;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f165337a.mo131063a(this.f165342d, null);
            }
        }

        /* compiled from: ButtonInternalImpl.java */
        /* renamed from: kr3.f$c$c, reason: collision with other inner class name */
        public class RunnableC89891c implements Runnable {
            public RunnableC89891c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f165337a.mo131063a(null, null);
            }
        }

        /* compiled from: ButtonInternalImpl.java */
        /* renamed from: kr3.f$c$d */
        public class d implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ Throwable f165345d;

            public d(Throwable th4) {
                this.f165345d = th4;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f165337a.mo131063a(null, this.f165345d);
            }
        }

        public c(InterfaceC41586a0 interfaceC41586a0, String str, InterfaceC41599i interfaceC41599i) {
            this.f165337a = interfaceC41586a0;
            this.f165338b = str;
            this.f165339c = interfaceC41599i;
        }

        @Override // kr3.AbstractRunnableC41590c0.a
        /* renamed from: a */
        public void mo131085a(Throwable th4) {
            C41595f.this.f165331b.execute(new d(th4));
        }

        @Override // kr3.AbstractRunnableC41590c0.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo131086b(C41588b0 c41588b0) {
            if (C41595f.this.f165332c.get()) {
                C41595f.this.f165331b.execute(new a());
                return;
            }
            if (c41588b0 == null || !c41588b0.m131078c() || c41588b0.m131076a() == null) {
                C41595f.this.f165331b.execute(new RunnableC89891c());
                return;
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(c41588b0.m131076a()));
            intent.setPackage(this.f165338b);
            C41588b0.a aVarM131077b = c41588b0.m131077b();
            if (aVarM131077b != null) {
                C41595f.this.m131104i(this.f165339c, aVarM131077b.m131079a());
            }
            C41595f.this.f165331b.execute(new b(intent));
        }
    }

    /* compiled from: ButtonInternalImpl.java */
    /* renamed from: kr3.f$d */
    public class d implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ C41597g.a f165347d;

        /* renamed from: e */
        public final /* synthetic */ String f165348e;

        public d(C41597g.a aVar, String str) {
            this.f165347d = aVar;
            this.f165348e = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f165347d.m131115a(this.f165348e);
        }
    }

    public C41595f(Executor executor) {
        this.f165331b = executor;
    }

    @Override // kr3.InterfaceC41593e
    /* renamed from: a */
    public void mo131095a(InterfaceC41599i interfaceC41599i, String str) {
        if (!C41602l.m131139c(str)) {
            Log.e(f165329d, "Application ID [" + str + "] is not valid. You can find your Application ID in the dashboard by logging in at https://app.usebutton.com/");
        }
        interfaceC41599i.mo131120b(str);
    }

    @Override // kr3.InterfaceC41593e
    /* renamed from: b */
    public void mo131096b(InterfaceC41599i interfaceC41599i, InterfaceC41605o interfaceC41605o, InterfaceC45132b interfaceC45132b, String str, InterfaceC41586a0 interfaceC41586a0) {
        if (interfaceC41599i.mo131119a() == null) {
            this.f165331b.execute(new a(interfaceC41586a0));
        } else if (interfaceC41605o.mo131149c() || interfaceC41599i.mo131123e()) {
            this.f165331b.execute(new b(interfaceC41586a0));
        } else {
            interfaceC41599i.mo131121c(true);
            interfaceC41599i.mo131126h(interfaceC41605o, interfaceC45132b, new c(interfaceC41586a0, str, interfaceC41599i));
        }
    }

    @Override // kr3.InterfaceC41593e
    /* renamed from: c */
    public void mo131097c(C41592d0 c41592d0, InterfaceC41599i interfaceC41599i, InterfaceC41605o interfaceC41605o, InterfaceC45132b interfaceC45132b, Intent intent) throws JSONException {
        Uri data = intent.getData();
        if (data == null) {
            return;
        }
        String queryParameter = data.getQueryParameter("btn_ref");
        if (queryParameter != null && !queryParameter.isEmpty()) {
            m131104i(interfaceC41599i, queryParameter);
            this.f165332c.set(true);
        }
        c41592d0.m131088a(intent);
        m131103h(interfaceC41599i, interfaceC41605o, interfaceC45132b, data);
    }

    /* renamed from: g */
    public String m131102g(InterfaceC41599i interfaceC41599i) {
        return interfaceC41599i.mo131124f();
    }

    /* renamed from: h */
    public final void m131103h(InterfaceC41599i interfaceC41599i, InterfaceC41605o interfaceC41605o, InterfaceC45132b interfaceC45132b, Uri uri) throws JSONException {
        if (uri == null) {
            return;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str : uri.getQueryParameterNames()) {
            if (str.startsWith("btn_") || "from_landing".equalsIgnoreCase(str) || "from_tracking".equalsIgnoreCase(str)) {
                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        String string = builderClearQuery.build().toString();
        C41607q c41607q = new C41607q(C41607q.a.DEEPLINK_OPENED, m131102g(interfaceC41599i));
        c41607q.m131166b(C41607q.b.URL, string);
        interfaceC41599i.mo131127i(interfaceC41605o, interfaceC45132b, c41607q);
    }

    /* renamed from: i */
    public final void m131104i(InterfaceC41599i interfaceC41599i, String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        if (!str.equals(m131102g(interfaceC41599i))) {
            Iterator<C41597g.a> it = this.f165330a.iterator();
            while (it.hasNext()) {
                C41597g.a next = it.next();
                if (next != null) {
                    this.f165331b.execute(new d(next, str));
                }
            }
        }
        interfaceC41599i.mo131122d(str);
    }
}
