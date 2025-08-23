package ss3;

/* compiled from: ExceptionHelper.java */
/* renamed from: ss3.a */
/* loaded from: classes11.dex */
public final class C69659a {

    /* renamed from: a */
    public static final Throwable f279168a = new a();

    /* renamed from: a */
    public static RuntimeException m217525a(Throwable th4) {
        if (th4 instanceof Error) {
            throw ((Error) th4);
        }
        return th4 instanceof RuntimeException ? (RuntimeException) th4 : new RuntimeException(th4);
    }

    /* compiled from: ExceptionHelper.java */
    /* renamed from: ss3.a$a */
    public static final class a extends Throwable {
        private static final long serialVersionUID = -4649703670690200604L;

        public a() {
            super("No further exceptions");
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }
}
