package te0;

import te0.InterfaceC72486e;

/* compiled from: ThumbnailRequestCoordinator.java */
/* renamed from: te0.i */
/* loaded from: classes17.dex */
public class C72490i implements InterfaceC72486e, InterfaceC72485d {

    /* renamed from: a */
    public final InterfaceC72486e f291019a;

    /* renamed from: b */
    public final Object f291020b;

    /* renamed from: c */
    public volatile InterfaceC72485d f291021c;

    /* renamed from: d */
    public volatile InterfaceC72485d f291022d;

    /* renamed from: e */
    public InterfaceC72486e.a f291023e;

    /* renamed from: f */
    public InterfaceC72486e.a f291024f;

    /* renamed from: g */
    public boolean f291025g;

    public C72490i(Object obj, InterfaceC72486e interfaceC72486e) {
        InterfaceC72486e.a aVar = InterfaceC72486e.a.CLEARED;
        this.f291023e = aVar;
        this.f291024f = aVar;
        this.f291020b = obj;
        this.f291019a = interfaceC72486e;
    }

    /* renamed from: l */
    private boolean m226606l() {
        InterfaceC72486e interfaceC72486e = this.f291019a;
        return interfaceC72486e == null || interfaceC72486e.mo226595j(this);
    }

    /* renamed from: m */
    private boolean m226607m() {
        InterfaceC72486e interfaceC72486e = this.f291019a;
        return interfaceC72486e == null || interfaceC72486e.mo226593e(this);
    }

    /* renamed from: n */
    private boolean m226608n() {
        InterfaceC72486e interfaceC72486e = this.f291019a;
        return interfaceC72486e == null || interfaceC72486e.mo226594i(this);
    }

    @Override // te0.InterfaceC72486e, te0.InterfaceC72485d
    /* renamed from: a */
    public boolean mo35453a() {
        boolean z14;
        synchronized (this.f291020b) {
            try {
                z14 = this.f291022d.mo35453a() || this.f291021c.mo35453a();
            } finally {
            }
        }
        return z14;
    }

    @Override // te0.InterfaceC72486e
    /* renamed from: b */
    public void mo226591b(InterfaceC72485d interfaceC72485d) {
        synchronized (this.f291020b) {
            try {
                if (!interfaceC72485d.equals(this.f291021c)) {
                    this.f291024f = InterfaceC72486e.a.FAILED;
                    return;
                }
                this.f291023e = InterfaceC72486e.a.FAILED;
                InterfaceC72486e interfaceC72486e = this.f291019a;
                if (interfaceC72486e != null) {
                    interfaceC72486e.mo226591b(this);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: c */
    public void mo35455c() {
        synchronized (this.f291020b) {
            try {
                if (!this.f291024f.m226602a()) {
                    this.f291024f = InterfaceC72486e.a.PAUSED;
                    this.f291022d.mo35455c();
                }
                if (!this.f291023e.m226602a()) {
                    this.f291023e = InterfaceC72486e.a.PAUSED;
                    this.f291021c.mo35455c();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // te0.InterfaceC72485d
    public void clear() {
        synchronized (this.f291020b) {
            this.f291025g = false;
            InterfaceC72486e.a aVar = InterfaceC72486e.a.CLEARED;
            this.f291023e = aVar;
            this.f291024f = aVar;
            this.f291022d.clear();
            this.f291021c.clear();
        }
    }

    @Override // te0.InterfaceC72486e
    /* renamed from: d */
    public void mo226592d(InterfaceC72485d interfaceC72485d) {
        synchronized (this.f291020b) {
            try {
                if (interfaceC72485d.equals(this.f291022d)) {
                    this.f291024f = InterfaceC72486e.a.SUCCESS;
                    return;
                }
                this.f291023e = InterfaceC72486e.a.SUCCESS;
                InterfaceC72486e interfaceC72486e = this.f291019a;
                if (interfaceC72486e != null) {
                    interfaceC72486e.mo226592d(this);
                }
                if (!this.f291024f.m226602a()) {
                    this.f291022d.clear();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // te0.InterfaceC72486e
    /* renamed from: e */
    public boolean mo226593e(InterfaceC72485d interfaceC72485d) {
        boolean z14;
        synchronized (this.f291020b) {
            try {
                z14 = m226607m() && interfaceC72485d.equals(this.f291021c) && !mo35453a();
            } finally {
            }
        }
        return z14;
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: f */
    public boolean mo35458f() {
        boolean z14;
        synchronized (this.f291020b) {
            z14 = this.f291023e == InterfaceC72486e.a.CLEARED;
        }
        return z14;
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: g */
    public boolean mo35459g() {
        boolean z14;
        synchronized (this.f291020b) {
            z14 = this.f291023e == InterfaceC72486e.a.SUCCESS;
        }
        return z14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [te0.e] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // te0.InterfaceC72486e
    public InterfaceC72486e getRoot() {
        ?? root;
        synchronized (this.f291020b) {
            try {
                InterfaceC72486e interfaceC72486e = this.f291019a;
                this = this;
                if (interfaceC72486e != null) {
                    root = interfaceC72486e.getRoot();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return root;
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: h */
    public boolean mo35460h(InterfaceC72485d interfaceC72485d) {
        if (interfaceC72485d instanceof C72490i) {
            C72490i c72490i = (C72490i) interfaceC72485d;
            if (this.f291021c != null ? this.f291021c.mo35460h(c72490i.f291021c) : c72490i.f291021c == null) {
                if (this.f291022d == null) {
                    if (c72490i.f291022d == null) {
                        return true;
                    }
                } else if (this.f291022d.mo35460h(c72490i.f291022d)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // te0.InterfaceC72486e
    /* renamed from: i */
    public boolean mo226594i(InterfaceC72485d interfaceC72485d) {
        boolean z14;
        synchronized (this.f291020b) {
            try {
                z14 = m226608n() && (interfaceC72485d.equals(this.f291021c) || this.f291023e != InterfaceC72486e.a.SUCCESS);
            } finally {
            }
        }
        return z14;
    }

    @Override // te0.InterfaceC72485d
    public boolean isRunning() {
        boolean z14;
        synchronized (this.f291020b) {
            z14 = this.f291023e == InterfaceC72486e.a.RUNNING;
        }
        return z14;
    }

    @Override // te0.InterfaceC72486e
    /* renamed from: j */
    public boolean mo226595j(InterfaceC72485d interfaceC72485d) {
        boolean z14;
        synchronized (this.f291020b) {
            try {
                z14 = m226606l() && interfaceC72485d.equals(this.f291021c) && this.f291023e != InterfaceC72486e.a.PAUSED;
            } finally {
            }
        }
        return z14;
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: k */
    public void mo35463k() {
        synchronized (this.f291020b) {
            try {
                this.f291025g = true;
                try {
                    if (this.f291023e != InterfaceC72486e.a.SUCCESS) {
                        InterfaceC72486e.a aVar = this.f291024f;
                        InterfaceC72486e.a aVar2 = InterfaceC72486e.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f291024f = aVar2;
                            this.f291022d.mo35463k();
                        }
                    }
                    if (this.f291025g) {
                        InterfaceC72486e.a aVar3 = this.f291023e;
                        InterfaceC72486e.a aVar4 = InterfaceC72486e.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.f291023e = aVar4;
                            this.f291021c.mo35463k();
                        }
                    }
                    this.f291025g = false;
                } catch (Throwable th4) {
                    this.f291025g = false;
                    throw th4;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    /* renamed from: o */
    public void m226609o(InterfaceC72485d interfaceC72485d, InterfaceC72485d interfaceC72485d2) {
        this.f291021c = interfaceC72485d;
        this.f291022d = interfaceC72485d2;
    }
}
