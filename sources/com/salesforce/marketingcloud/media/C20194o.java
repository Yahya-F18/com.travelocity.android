package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.media.AbstractC20200u;
import com.salesforce.marketingcloud.storage.C20335h;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.o */
/* loaded from: classes11.dex */
public class C20194o {

    /* renamed from: i */
    static final Handler f68962i = new a(Looper.getMainLooper());

    /* renamed from: a */
    final Context f68963a;

    /* renamed from: b */
    final C20187h f68964b;

    /* renamed from: c */
    final C20182c f68965c;

    /* renamed from: d */
    final C20197r f68966d;

    /* renamed from: e */
    final Map<ImageView, ViewTreeObserverOnPreDrawListenerC20186g> f68967e;

    /* renamed from: f */
    final Map<Object, AbstractC20180a> f68968f;

    /* renamed from: g */
    private final List<AbstractC20200u> f68969g;

    /* renamed from: h */
    public ReferenceQueue f68970h;

    /* renamed from: com.salesforce.marketingcloud.media.o$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i14 = message.what;
            if (i14 == 2) {
                RunnableC20193n runnableC20193n = (RunnableC20193n) message.obj;
                runnableC20193n.f68946a.m58295a(runnableC20193n);
            } else {
                if (i14 != 5) {
                    return;
                }
                RunnableC20184e runnableC20184e = (RunnableC20184e) message.obj;
                runnableC20184e.f68912a.m58294a(runnableC20184e);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.media.o$b */
    public enum b {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(-65536);


        /* renamed from: a */
        final int f68975a;

        b(int i14) {
            this.f68975a = i14;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.media.o$c */
    public enum c {
        NORMAL,
        HIGH
    }

    public C20194o(Context context, C20187h c20187h, C20182c c20182c, C20197r c20197r) {
        this.f68963a = context;
        this.f68964b = c20187h;
        this.f68965c = c20182c;
        this.f68966d = c20197r;
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new C20196q(c20197r));
        arrayList.add(new C20188i(context));
        this.f68969g = Collections.unmodifiableList(arrayList);
        this.f68968f = new WeakHashMap();
        this.f68967e = new WeakHashMap();
    }

    @NonNull
    /* renamed from: a */
    public C20181b m58290a(@NonNull List<String> list) {
        return new C20181b(this, new ArrayList(list));
    }

    @NonNull
    /* renamed from: b */
    public C20199t m58299b(String str) {
        return new C20199t(this, Uri.parse(str));
    }

    /* renamed from: a */
    public void m58296a(Object obj) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            AbstractC20180a abstractC20180aRemove = this.f68968f.remove(obj);
            if (abstractC20180aRemove != null) {
                abstractC20180aRemove.mo58223a();
                this.f68964b.m58251a(abstractC20180aRemove);
            }
            if (obj instanceof ImageView) {
                ViewTreeObserverOnPreDrawListenerC20186g viewTreeObserverOnPreDrawListenerC20186gRemove = this.f68967e.remove((ImageView) obj);
                if (viewTreeObserverOnPreDrawListenerC20186gRemove != null) {
                    viewTreeObserverOnPreDrawListenerC20186gRemove.m58249a();
                }
            }
        }
    }

    /* renamed from: a */
    public Bitmap m58289a(String str) {
        return this.f68965c.m58239a(str);
    }

    /* renamed from: a */
    public void m58294a(RunnableC20184e runnableC20184e) {
        InterfaceC20185f interfaceC20185fM58244b = runnableC20184e.f68913b.m58244b();
        if (interfaceC20185fM58244b != null) {
            if (runnableC20184e.m58248b()) {
                interfaceC20185fM58244b.mo58235a(runnableC20184e.m58247a());
            } else {
                interfaceC20185fM58244b.mo58233a();
            }
        }
    }

    /* renamed from: a */
    public void m58295a(RunnableC20193n runnableC20193n) {
        AbstractC20180a abstractC20180aM58276c = runnableC20193n.m58276c();
        List<AbstractC20180a> listM58277d = runnableC20193n.m58277d();
        boolean z14 = (listM58277d == null || listM58277d.isEmpty()) ? false : true;
        if (abstractC20180aM58276c != null || z14) {
            Exception excM58279f = runnableC20193n.m58279f();
            AbstractC20200u.b bVarM58282i = runnableC20193n.m58282i();
            if (abstractC20180aM58276c != null) {
                m58288a(abstractC20180aM58276c, bVarM58282i, excM58279f);
            }
            if (z14) {
                int size = listM58277d.size();
                for (int i14 = 0; i14 < size; i14++) {
                    m58288a(listM58277d.get(i14), bVarM58282i, excM58279f);
                }
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public static C20194o m58287a(Context context, C20335h c20335h) {
        C20182c c20182c = new C20182c(context);
        return new C20194o(context, new C20187h(context, new C20192m(), f68962i, c20182c), c20182c, new C20197r(c20335h.m58979f()));
    }

    /* renamed from: a */
    public void m58292a(ImageView imageView, ViewTreeObserverOnPreDrawListenerC20186g viewTreeObserverOnPreDrawListenerC20186g) {
        if (this.f68967e.containsKey(imageView)) {
            m58296a(imageView);
        }
        this.f68967e.put(imageView, viewTreeObserverOnPreDrawListenerC20186g);
    }

    /* renamed from: a */
    private void m58288a(AbstractC20180a abstractC20180a, AbstractC20200u.b bVar, Exception exc) {
        if (abstractC20180a.m58231g()) {
            return;
        }
        this.f68968f.remove(abstractC20180a.m58230f());
        if (bVar != null) {
            abstractC20180a.mo58224a(bVar);
        } else {
            abstractC20180a.mo58225a(exc);
        }
    }

    /* renamed from: a */
    public List<AbstractC20200u> m58291a() {
        return this.f68969g;
    }

    /* renamed from: a */
    public void m58297a(Collection<String> collection) {
        m58298a(collection, (InterfaceC20185f) null);
    }

    /* renamed from: a */
    public void m58298a(Collection<String> collection, InterfaceC20185f interfaceC20185f) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        this.f68964b.m58252a(new C20183d(this, new ArrayList(collection), this.f68966d, interfaceC20185f));
    }

    /* renamed from: a */
    public void m58293a(AbstractC20180a abstractC20180a) {
        Object objM58230f = abstractC20180a.m58230f();
        if (objM58230f != null && this.f68968f.get(objM58230f) != abstractC20180a) {
            m58296a(objM58230f);
            this.f68968f.put(objM58230f, abstractC20180a);
        }
        this.f68964b.m58254b(abstractC20180a);
    }
}
