package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.media.C20198s;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.b */
/* loaded from: classes11.dex */
public class C20181b implements InterfaceC20185f {

    /* renamed from: g */
    private static final String f68897g = C20144g.m57918a("BatchRequestHandler");

    /* renamed from: a */
    private final AtomicInteger f68898a;

    /* renamed from: b */
    private final C20194o f68899b;

    /* renamed from: c */
    private final List<String> f68900c;

    /* renamed from: d */
    private a f68901d;

    /* renamed from: e */
    private boolean f68902e;

    /* renamed from: f */
    private boolean f68903f;

    /* renamed from: com.salesforce.marketingcloud.media.b$a */
    public interface a {
        /* renamed from: a */
        void mo58237a(boolean z14);
    }

    public C20181b(C20194o c20194o, List<String> list) {
        this.f68899b = c20194o;
        this.f68900c = list;
        this.f68898a = new AtomicInteger(list.size());
    }

    /* renamed from: c */
    private void m58232c() {
        a aVar;
        if (this.f68898a.decrementAndGet() > 0 || (aVar = this.f68901d) == null || this.f68902e) {
            return;
        }
        aVar.mo58237a(!this.f68903f);
    }

    /* renamed from: a */
    public void m58234a(a aVar) {
        this.f68901d = aVar;
        if (this.f68898a.get() == 0) {
            if (aVar != null) {
                aVar.mo58237a(true);
            }
        } else {
            Iterator<String> it = this.f68900c.iterator();
            while (it.hasNext()) {
                this.f68899b.m58299b(it.next()).m58332a(C20198s.b.NO_MEMORY_CACHE, C20198s.b.NO_MEMORY_STORE).m58335a(this);
            }
        }
    }

    /* renamed from: b */
    public void m58236b() {
        this.f68902e = true;
    }

    @Override // com.salesforce.marketingcloud.media.InterfaceC20185f
    /* renamed from: a */
    public void mo58235a(Exception exc) {
        if (exc instanceof C20190k) {
            C20144g.m57928b(f68897g, exc, "Failed to pre-fetch image, but will be ignored since the url cannot be handled.", new Object[0]);
        } else {
            this.f68903f = true;
            C20144g.m57928b(f68897g, exc, "Failed to pre-fetch image.", new Object[0]);
        }
        m58232c();
    }

    @Override // com.salesforce.marketingcloud.media.InterfaceC20185f
    /* renamed from: a */
    public void mo58233a() {
        m58232c();
    }
}
