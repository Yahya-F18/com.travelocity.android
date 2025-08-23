package qk3;

import android.content.Context;
import androidx.annotation.NonNull;
import zk3.InterfaceC87970a;

/* compiled from: AutoValue_CreationContext.java */
/* renamed from: qk3.c */
/* loaded from: classes10.dex */
public final class C62591c extends AbstractC62596h {

    /* renamed from: a */
    public final Context f249258a;

    /* renamed from: b */
    public final InterfaceC87970a f249259b;

    /* renamed from: c */
    public final InterfaceC87970a f249260c;

    /* renamed from: d */
    public final String f249261d;

    public C62591c(Context context, InterfaceC87970a interfaceC87970a, InterfaceC87970a interfaceC87970a2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f249258a = context;
        if (interfaceC87970a == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f249259b = interfaceC87970a;
        if (interfaceC87970a2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f249260c = interfaceC87970a2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f249261d = str;
    }

    @Override // qk3.AbstractC62596h
    /* renamed from: b */
    public Context mo194849b() {
        return this.f249258a;
    }

    @Override // qk3.AbstractC62596h
    @NonNull
    /* renamed from: c */
    public String mo194850c() {
        return this.f249261d;
    }

    @Override // qk3.AbstractC62596h
    /* renamed from: d */
    public InterfaceC87970a mo194851d() {
        return this.f249260c;
    }

    @Override // qk3.AbstractC62596h
    /* renamed from: e */
    public InterfaceC87970a mo194852e() {
        return this.f249259b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62596h) {
            AbstractC62596h abstractC62596h = (AbstractC62596h) obj;
            if (this.f249258a.equals(abstractC62596h.mo194849b()) && this.f249259b.equals(abstractC62596h.mo194852e()) && this.f249260c.equals(abstractC62596h.mo194851d()) && this.f249261d.equals(abstractC62596h.mo194850c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f249261d.hashCode() ^ ((((((this.f249258a.hashCode() ^ 1000003) * 1000003) ^ this.f249259b.hashCode()) * 1000003) ^ this.f249260c.hashCode()) * 1000003);
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f249258a + ", wallClock=" + this.f249259b + ", monotonicClock=" + this.f249260c + ", backendName=" + this.f249261d + "}";
    }
}
