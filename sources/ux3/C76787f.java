package ux3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;
import sx3.InterfaceC70230a;
import tx3.C74384d;

/* compiled from: SubstituteLoggerFactory.java */
/* renamed from: ux3.f */
/* loaded from: classes11.dex */
public class C76787f implements ILoggerFactory {

    /* renamed from: a */
    public boolean f311518a = false;

    /* renamed from: b */
    public final Map<String, C76786e> f311519b = new HashMap();

    /* renamed from: c */
    public final LinkedBlockingQueue<C74384d> f311520c = new LinkedBlockingQueue<>();

    @Override // org.slf4j.ILoggerFactory
    /* renamed from: a */
    public synchronized InterfaceC70230a mo182479a(String str) {
        C76786e c76786e;
        c76786e = this.f311519b.get(str);
        if (c76786e == null) {
            c76786e = new C76786e(str, this.f311520c, this.f311518a);
            this.f311519b.put(str, c76786e);
        }
        return c76786e;
    }

    /* renamed from: b */
    public void m240576b() {
        this.f311519b.clear();
        this.f311520c.clear();
    }

    /* renamed from: c */
    public LinkedBlockingQueue<C74384d> m240577c() {
        return this.f311520c;
    }

    /* renamed from: d */
    public List<C76786e> m240578d() {
        return new ArrayList(this.f311519b.values());
    }

    /* renamed from: e */
    public void m240579e() {
        this.f311518a = true;
    }
}
