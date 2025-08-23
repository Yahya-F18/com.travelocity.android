package androidx.core.app;

import android.app.Person;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* compiled from: Person.java */
/* renamed from: androidx.core.app.u */
/* loaded from: classes.dex */
public class C3751u {

    /* renamed from: a */
    public CharSequence f21175a;

    /* renamed from: b */
    public IconCompat f21176b;

    /* renamed from: c */
    public String f21177c;

    /* renamed from: d */
    public String f21178d;

    /* renamed from: e */
    public boolean f21179e;

    /* renamed from: f */
    public boolean f21180f;

    /* compiled from: Person.java */
    /* renamed from: androidx.core.app.u$a */
    public static class a {
        /* renamed from: a */
        public static C3751u m16447a(Person person) {
            return new b().m16454f(person.getName()).m16451c(person.getIcon() != null ? IconCompat.m16506a(person.getIcon()) : null).m16455g(person.getUri()).m16453e(person.getKey()).m16450b(person.isBot()).m16452d(person.isImportant()).m16449a();
        }

        /* renamed from: b */
        public static Person m16448b(C3751u c3751u) {
            return new Person.Builder().setName(c3751u.m16442c()).setIcon(c3751u.m16440a() != null ? c3751u.m16440a().m16524r() : null).setUri(c3751u.m16443d()).setKey(c3751u.m16441b()).setBot(c3751u.m16444e()).setImportant(c3751u.m16445f()).build();
        }
    }

    /* compiled from: Person.java */
    /* renamed from: androidx.core.app.u$b */
    public static class b {

        /* renamed from: a */
        public CharSequence f21181a;

        /* renamed from: b */
        public IconCompat f21182b;

        /* renamed from: c */
        public String f21183c;

        /* renamed from: d */
        public String f21184d;

        /* renamed from: e */
        public boolean f21185e;

        /* renamed from: f */
        public boolean f21186f;

        @NonNull
        /* renamed from: a */
        public C3751u m16449a() {
            return new C3751u(this);
        }

        @NonNull
        /* renamed from: b */
        public b m16450b(boolean z14) {
            this.f21185e = z14;
            return this;
        }

        @NonNull
        /* renamed from: c */
        public b m16451c(IconCompat iconCompat) {
            this.f21182b = iconCompat;
            return this;
        }

        @NonNull
        /* renamed from: d */
        public b m16452d(boolean z14) {
            this.f21186f = z14;
            return this;
        }

        @NonNull
        /* renamed from: e */
        public b m16453e(String str) {
            this.f21184d = str;
            return this;
        }

        @NonNull
        /* renamed from: f */
        public b m16454f(CharSequence charSequence) {
            this.f21181a = charSequence;
            return this;
        }

        @NonNull
        /* renamed from: g */
        public b m16455g(String str) {
            this.f21183c = str;
            return this;
        }
    }

    public C3751u(b bVar) {
        this.f21175a = bVar.f21181a;
        this.f21176b = bVar.f21182b;
        this.f21177c = bVar.f21183c;
        this.f21178d = bVar.f21184d;
        this.f21179e = bVar.f21185e;
        this.f21180f = bVar.f21186f;
    }

    /* renamed from: a */
    public IconCompat m16440a() {
        return this.f21176b;
    }

    /* renamed from: b */
    public String m16441b() {
        return this.f21178d;
    }

    /* renamed from: c */
    public CharSequence m16442c() {
        return this.f21175a;
    }

    /* renamed from: d */
    public String m16443d() {
        return this.f21177c;
    }

    /* renamed from: e */
    public boolean m16444e() {
        return this.f21179e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C3751u)) {
            return false;
        }
        C3751u c3751u = (C3751u) obj;
        String strM16441b = m16441b();
        String strM16441b2 = c3751u.m16441b();
        return (strM16441b == null && strM16441b2 == null) ? Objects.equals(Objects.toString(m16442c()), Objects.toString(c3751u.m16442c())) && Objects.equals(m16443d(), c3751u.m16443d()) && Boolean.valueOf(m16444e()).equals(Boolean.valueOf(c3751u.m16444e())) && Boolean.valueOf(m16445f()).equals(Boolean.valueOf(c3751u.m16445f())) : Objects.equals(strM16441b, strM16441b2);
    }

    /* renamed from: f */
    public boolean m16445f() {
        return this.f21180f;
    }

    @NonNull
    /* renamed from: g */
    public Person m16446g() {
        return a.m16448b(this);
    }

    public int hashCode() {
        String strM16441b = m16441b();
        return strM16441b != null ? strM16441b.hashCode() : Objects.hash(m16442c(), m16443d(), Boolean.valueOf(m16444e()), Boolean.valueOf(m16445f()));
    }
}
