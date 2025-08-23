package te0;

/* compiled from: RequestCoordinator.java */
/* renamed from: te0.e */
/* loaded from: classes17.dex */
public interface InterfaceC72486e {

    /* compiled from: RequestCoordinator.java */
    /* renamed from: te0.e$a */
    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);


        /* renamed from: d */
        public final boolean f291018d;

        a(boolean z14) {
            this.f291018d = z14;
        }

        /* renamed from: a */
        public boolean m226602a() {
            return this.f291018d;
        }
    }

    /* renamed from: a */
    boolean mo35453a();

    /* renamed from: b */
    void mo226591b(InterfaceC72485d interfaceC72485d);

    /* renamed from: d */
    void mo226592d(InterfaceC72485d interfaceC72485d);

    /* renamed from: e */
    boolean mo226593e(InterfaceC72485d interfaceC72485d);

    InterfaceC72486e getRoot();

    /* renamed from: i */
    boolean mo226594i(InterfaceC72485d interfaceC72485d);

    /* renamed from: j */
    boolean mo226595j(InterfaceC72485d interfaceC72485d);
}
