package ij3;

import aj3.EnumC1145j0;
import java.io.Serializable;
import pj3.AbstractC60351j;

/* compiled from: PropertyMetadata.java */
/* renamed from: ij3.v */
/* loaded from: classes10.dex */
public class C34833v implements Serializable {

    /* renamed from: k */
    public static final C34833v f132494k = new C34833v(Boolean.TRUE, null, null, null, null, null, null);

    /* renamed from: l */
    public static final C34833v f132495l = new C34833v(Boolean.FALSE, null, null, null, null, null, null);

    /* renamed from: m */
    public static final C34833v f132496m = new C34833v(null, null, null, null, null, null, null);
    private static final long serialVersionUID = -1;

    /* renamed from: d */
    public final Boolean f132497d;

    /* renamed from: e */
    public final String f132498e;

    /* renamed from: f */
    public final Integer f132499f;

    /* renamed from: g */
    public final String f132500g;

    /* renamed from: h */
    public final transient a f132501h;

    /* renamed from: i */
    public EnumC1145j0 f132502i;

    /* renamed from: j */
    public EnumC1145j0 f132503j;

    /* compiled from: PropertyMetadata.java */
    /* renamed from: ij3.v$a */
    public static final class a {

        /* renamed from: a */
        public final AbstractC60351j f132504a;

        /* renamed from: b */
        public final boolean f132505b;

        public a(AbstractC60351j abstractC60351j, boolean z14) {
            this.f132504a = abstractC60351j;
            this.f132505b = z14;
        }

        /* renamed from: a */
        public static a m104183a(AbstractC60351j abstractC60351j) {
            return new a(abstractC60351j, true);
        }

        /* renamed from: b */
        public static a m104184b(AbstractC60351j abstractC60351j) {
            return new a(abstractC60351j, false);
        }

        /* renamed from: c */
        public static a m104185c(AbstractC60351j abstractC60351j) {
            return new a(abstractC60351j, false);
        }
    }

    public C34833v(Boolean bool, String str, Integer num, String str2, a aVar, EnumC1145j0 enumC1145j0, EnumC1145j0 enumC1145j02) {
        this.f132497d = bool;
        this.f132498e = str;
        this.f132499f = num;
        this.f132500g = (str2 == null || str2.isEmpty()) ? null : str2;
        this.f132501h = aVar;
        this.f132502i = enumC1145j0;
        this.f132503j = enumC1145j02;
    }

    /* renamed from: a */
    public static C34833v m104173a(Boolean bool, String str, Integer num, String str2) {
        return (str == null && num == null && str2 == null) ? bool == null ? f132496m : bool.booleanValue() ? f132494k : f132495l : new C34833v(bool, str, num, str2, null, null, null);
    }

    /* renamed from: b */
    public EnumC1145j0 m104174b() {
        return this.f132503j;
    }

    /* renamed from: c */
    public Integer m104175c() {
        return this.f132499f;
    }

    /* renamed from: d */
    public a m104176d() {
        return this.f132501h;
    }

    /* renamed from: e */
    public EnumC1145j0 m104177e() {
        return this.f132502i;
    }

    /* renamed from: f */
    public boolean m104178f() {
        return this.f132499f != null;
    }

    /* renamed from: g */
    public boolean m104179g() {
        Boolean bool = this.f132497d;
        return bool != null && bool.booleanValue();
    }

    /* renamed from: h */
    public C34833v m104180h(String str) {
        return new C34833v(this.f132497d, str, this.f132499f, this.f132500g, this.f132501h, this.f132502i, this.f132503j);
    }

    /* renamed from: i */
    public C34833v m104181i(a aVar) {
        return new C34833v(this.f132497d, this.f132498e, this.f132499f, this.f132500g, aVar, this.f132502i, this.f132503j);
    }

    /* renamed from: j */
    public C34833v m104182j(EnumC1145j0 enumC1145j0, EnumC1145j0 enumC1145j02) {
        return new C34833v(this.f132497d, this.f132498e, this.f132499f, this.f132500g, this.f132501h, enumC1145j0, enumC1145j02);
    }

    public Object readResolve() {
        if (this.f132498e != null || this.f132499f != null || this.f132500g != null || this.f132501h != null || this.f132502i != null || this.f132503j != null) {
            return this;
        }
        Boolean bool = this.f132497d;
        return bool == null ? f132496m : bool.booleanValue() ? f132494k : f132495l;
    }
}
