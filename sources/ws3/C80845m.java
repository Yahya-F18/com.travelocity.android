package ws3;

import java.util.Objects;
import pt3.EnumC60989m;

/* compiled from: Notification.java */
/* renamed from: ws3.m */
/* loaded from: classes11.dex */
public final class C80845m<T> {

    /* renamed from: b */
    public static final C80845m<Object> f334015b = new C80845m<>(null);

    /* renamed from: a */
    public final Object f334016a;

    public C80845m(Object obj) {
        this.f334016a = obj;
    }

    /* renamed from: a */
    public static <T> C80845m<T> m255816a() {
        return (C80845m<T>) f334015b;
    }

    /* renamed from: b */
    public static <T> C80845m<T> m255817b(Throwable th4) {
        Objects.requireNonNull(th4, "error is null");
        return new C80845m<>(EnumC60989m.m190472m(th4));
    }

    /* renamed from: c */
    public static <T> C80845m<T> m255818c(T t14) {
        Objects.requireNonNull(t14, "value is null");
        return new C80845m<>(t14);
    }

    /* renamed from: d */
    public Throwable m255819d() {
        Object obj = this.f334016a;
        if (EnumC60989m.m190476s(obj)) {
            return EnumC60989m.m190473p(obj);
        }
        return null;
    }

    /* renamed from: e */
    public T m255820e() {
        Object obj = this.f334016a;
        if (obj == null || EnumC60989m.m190476s(obj)) {
            return null;
        }
        return (T) this.f334016a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C80845m) {
            return Objects.equals(this.f334016a, ((C80845m) obj).f334016a);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m255821f() {
        return this.f334016a == null;
    }

    /* renamed from: g */
    public boolean m255822g() {
        return EnumC60989m.m190476s(this.f334016a);
    }

    /* renamed from: h */
    public boolean m255823h() {
        Object obj = this.f334016a;
        return (obj == null || EnumC60989m.m190476s(obj)) ? false : true;
    }

    public int hashCode() {
        Object obj = this.f334016a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        Object obj = this.f334016a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (EnumC60989m.m190476s(obj)) {
            return "OnErrorNotification[" + EnumC60989m.m190473p(obj) + "]";
        }
        return "OnNextNotification[" + this.f334016a + "]";
    }
}
