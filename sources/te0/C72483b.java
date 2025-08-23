package te0;

import te0.InterfaceC72486e;

/* compiled from: ErrorRequestCoordinator.java */
/* renamed from: te0.b */
/* loaded from: classes17.dex */
public final class C72483b implements InterfaceC72486e, InterfaceC72485d {

    /* renamed from: a */
    public final Object f291006a;

    /* renamed from: b */
    public final InterfaceC72486e f291007b;

    /* renamed from: c */
    public volatile InterfaceC72485d f291008c;

    /* renamed from: d */
    public volatile InterfaceC72485d f291009d;

    /* renamed from: e */
    public InterfaceC72486e.a f291010e;

    /* renamed from: f */
    public InterfaceC72486e.a f291011f;

    public C72483b(Object obj, InterfaceC72486e interfaceC72486e) {
        InterfaceC72486e.a aVar = InterfaceC72486e.a.CLEARED;
        this.f291010e = aVar;
        this.f291011f = aVar;
        this.f291006a = obj;
        this.f291007b = interfaceC72486e;
    }

    @Override // te0.InterfaceC72486e, te0.InterfaceC72485d
    /* renamed from: a */
    public boolean mo35453a() {
        boolean z14;
        synchronized (this.f291006a) {
            try {
                z14 = this.f291008c.mo35453a() || this.f291009d.mo35453a();
            } finally {
            }
        }
        return z14;
    }

    @Override // te0.InterfaceC72486e
    /* renamed from: b */
    public void mo226591b(InterfaceC72485d interfaceC72485d) {
        synchronized (this.f291006a) {
            try {
                if (interfaceC72485d.equals(this.f291009d)) {
                    this.f291011f = InterfaceC72486e.a.FAILED;
                    InterfaceC72486e interfaceC72486e = this.f291007b;
                    if (interfaceC72486e != null) {
                        interfaceC72486e.mo226591b(this);
                    }
                    return;
                }
                this.f291010e = InterfaceC72486e.a.FAILED;
                InterfaceC72486e.a aVar = this.f291011f;
                InterfaceC72486e.a aVar2 = InterfaceC72486e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f291011f = aVar2;
                    this.f291009d.mo35463k();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: c */
    public void mo35455c() {
        synchronized (this.f291006a) {
            try {
                InterfaceC72486e.a aVar = this.f291010e;
                InterfaceC72486e.a aVar2 = InterfaceC72486e.a.RUNNING;
                if (aVar == aVar2) {
                    this.f291010e = InterfaceC72486e.a.PAUSED;
                    this.f291008c.mo35455c();
                }
                if (this.f291011f == aVar2) {
                    this.f291011f = InterfaceC72486e.a.PAUSED;
                    this.f291009d.mo35455c();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // te0.InterfaceC72485d
    public void clear() {
        synchronized (this.f291006a) {
            try {
                InterfaceC72486e.a aVar = InterfaceC72486e.a.CLEARED;
                this.f291010e = aVar;
                this.f291008c.clear();
                if (this.f291011f != aVar) {
                    this.f291011f = aVar;
                    this.f291009d.clear();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // te0.InterfaceC72486e
    /* renamed from: d */
    public void mo226592d(InterfaceC72485d interfaceC72485d) {
        synchronized (this.f291006a) {
            try {
                if (interfaceC72485d.equals(this.f291008c)) {
                    this.f291010e = InterfaceC72486e.a.SUCCESS;
                } else if (interfaceC72485d.equals(this.f291009d)) {
                    this.f291011f = InterfaceC72486e.a.SUCCESS;
                }
                InterfaceC72486e interfaceC72486e = this.f291007b;
                if (interfaceC72486e != null) {
                    interfaceC72486e.mo226592d(this);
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
        synchronized (this.f291006a) {
            try {
                z14 = m226598n() && m226596l(interfaceC72485d);
            } finally {
            }
        }
        return z14;
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: f */
    public boolean mo35458f() {
        boolean z14;
        synchronized (this.f291006a) {
            try {
                InterfaceC72486e.a aVar = this.f291010e;
                InterfaceC72486e.a aVar2 = InterfaceC72486e.a.CLEARED;
                z14 = aVar == aVar2 && this.f291011f == aVar2;
            } finally {
            }
        }
        return z14;
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: g */
    public boolean mo35459g() {
        boolean z14;
        synchronized (this.f291006a) {
            try {
                InterfaceC72486e.a aVar = this.f291010e;
                InterfaceC72486e.a aVar2 = InterfaceC72486e.a.SUCCESS;
                z14 = aVar == aVar2 || this.f291011f == aVar2;
            } finally {
            }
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
        synchronized (this.f291006a) {
            try {
                InterfaceC72486e interfaceC72486e = this.f291007b;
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
        if (interfaceC72485d instanceof C72483b) {
            C72483b c72483b = (C72483b) interfaceC72485d;
            if (this.f291008c.mo35460h(c72483b.f291008c) && this.f291009d.mo35460h(c72483b.f291009d)) {
                return true;
            }
        }
        return false;
    }

    @Override // te0.InterfaceC72486e
    /* renamed from: i */
    public boolean mo226594i(InterfaceC72485d interfaceC72485d) {
        boolean zM226599o;
        synchronized (this.f291006a) {
            zM226599o = m226599o();
        }
        return zM226599o;
    }

    @Override // te0.InterfaceC72485d
    public boolean isRunning() {
        boolean z14;
        synchronized (this.f291006a) {
            try {
                InterfaceC72486e.a aVar = this.f291010e;
                InterfaceC72486e.a aVar2 = InterfaceC72486e.a.RUNNING;
                z14 = aVar == aVar2 || this.f291011f == aVar2;
            } finally {
            }
        }
        return z14;
    }

    @Override // te0.InterfaceC72486e
    /* renamed from: j */
    public boolean mo226595j(InterfaceC72485d interfaceC72485d) {
        boolean z14;
        synchronized (this.f291006a) {
            try {
                z14 = m226597m() && interfaceC72485d.equals(this.f291008c);
            } finally {
            }
        }
        return z14;
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: k */
    public void mo35463k() {
        synchronized (this.f291006a) {
            try {
                InterfaceC72486e.a aVar = this.f291010e;
                InterfaceC72486e.a aVar2 = InterfaceC72486e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f291010e = aVar2;
                    this.f291008c.mo35463k();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: l */
    public final boolean m226596l(InterfaceC72485d interfaceC72485d) {
        InterfaceC72486e.a aVar = this.f291010e;
        InterfaceC72486e.a aVar2 = InterfaceC72486e.a.FAILED;
        if (aVar != aVar2) {
            return interfaceC72485d.equals(this.f291008c);
        }
        if (!interfaceC72485d.equals(this.f291009d)) {
            return false;
        }
        InterfaceC72486e.a aVar3 = this.f291011f;
        return aVar3 == InterfaceC72486e.a.SUCCESS || aVar3 == aVar2;
    }

    /* renamed from: m */
    public final boolean m226597m() {
        InterfaceC72486e interfaceC72486e = this.f291007b;
        return interfaceC72486e == null || interfaceC72486e.mo226595j(this);
    }

    /* renamed from: n */
    public final boolean m226598n() {
        InterfaceC72486e interfaceC72486e = this.f291007b;
        return interfaceC72486e == null || interfaceC72486e.mo226593e(this);
    }

    /* renamed from: o */
    public final boolean m226599o() {
        InterfaceC72486e interfaceC72486e = this.f291007b;
        return interfaceC72486e == null || interfaceC72486e.mo226594i(this);
    }

    /* renamed from: p */
    public void m226600p(InterfaceC72485d interfaceC72485d, InterfaceC72485d interfaceC72485d2) {
        this.f291008c = interfaceC72485d;
        this.f291009d = interfaceC72485d2;
    }
}
