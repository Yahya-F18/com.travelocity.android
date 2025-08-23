package pt3;

import java.io.Serializable;
import java.util.Objects;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: NotificationLite.java */
/* renamed from: pt3.m */
/* loaded from: classes11.dex */
public enum EnumC60989m {
    COMPLETE;

    /* compiled from: NotificationLite.java */
    /* renamed from: pt3.m$a */
    public static final class a implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;

        /* renamed from: d */
        public final InterfaceC83962c f242648d;

        public a(InterfaceC83962c interfaceC83962c) {
            this.f242648d = interfaceC83962c;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.f242648d + "]";
        }
    }

    /* compiled from: NotificationLite.java */
    /* renamed from: pt3.m$b */
    public static final class b implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;

        /* renamed from: d */
        public final Throwable f242649d;

        public b(Throwable th4) {
            this.f242649d = th4;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return Objects.equals(this.f242649d, ((b) obj).f242649d);
            }
            return false;
        }

        public int hashCode() {
            return this.f242649d.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f242649d + "]";
        }
    }

    /* renamed from: a */
    public static <T> boolean m190468a(Object obj, InterfaceC80856x<? super T> interfaceC80856x) {
        if (obj == COMPLETE) {
            interfaceC80856x.onComplete();
            return true;
        }
        if (obj instanceof b) {
            interfaceC80856x.onError(((b) obj).f242649d);
            return true;
        }
        interfaceC80856x.onNext(obj);
        return false;
    }

    /* renamed from: b */
    public static <T> boolean m190469b(Object obj, InterfaceC80856x<? super T> interfaceC80856x) {
        if (obj == COMPLETE) {
            interfaceC80856x.onComplete();
            return true;
        }
        if (obj instanceof b) {
            interfaceC80856x.onError(((b) obj).f242649d);
            return true;
        }
        if (obj instanceof a) {
            interfaceC80856x.onSubscribe(((a) obj).f242648d);
            return false;
        }
        interfaceC80856x.onNext(obj);
        return false;
    }

    /* renamed from: i */
    public static Object m190470i() {
        return COMPLETE;
    }

    /* renamed from: l */
    public static Object m190471l(InterfaceC83962c interfaceC83962c) {
        return new a(interfaceC83962c);
    }

    /* renamed from: m */
    public static Object m190472m(Throwable th4) {
        return new b(th4);
    }

    /* renamed from: p */
    public static Throwable m190473p(Object obj) {
        return ((b) obj).f242649d;
    }

    /* renamed from: r */
    public static boolean m190475r(Object obj) {
        return obj == COMPLETE;
    }

    /* renamed from: s */
    public static boolean m190476s(Object obj) {
        return obj instanceof b;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public static <T> T m190474q(Object obj) {
        return obj;
    }

    /* renamed from: t */
    public static <T> Object m190477t(T t14) {
        return t14;
    }
}
