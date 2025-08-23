package co3;

import co3.InterfaceC8478d;
import java.lang.annotation.Annotation;

/* compiled from: AtProtobuf.java */
/* renamed from: co3.a */
/* loaded from: classes10.dex */
public final class C8475a {

    /* renamed from: a */
    public int f43177a;

    /* renamed from: b */
    public InterfaceC8478d.a f43178b = InterfaceC8478d.a.DEFAULT;

    /* compiled from: AtProtobuf.java */
    /* renamed from: co3.a$a */
    public static final class a implements InterfaceC8478d {

        /* renamed from: a */
        public final int f43179a;

        /* renamed from: b */
        public final InterfaceC8478d.a f43180b;

        public a(int i14, InterfaceC8478d.a aVar) {
            this.f43179a = i14;
            this.f43180b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class<? extends Annotation> annotationType() {
            return InterfaceC8478d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InterfaceC8478d)) {
                return false;
            }
            InterfaceC8478d interfaceC8478d = (InterfaceC8478d) obj;
            return this.f43179a == interfaceC8478d.tag() && this.f43180b.equals(interfaceC8478d.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f43179a) + (this.f43180b.hashCode() ^ 2041407134);
        }

        @Override // co3.InterfaceC8478d
        public InterfaceC8478d.a intEncoding() {
            return this.f43180b;
        }

        @Override // co3.InterfaceC8478d
        public int tag() {
            return this.f43179a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f43179a + "intEncoding=" + this.f43180b + ')';
        }
    }

    /* renamed from: b */
    public static C8475a m34467b() {
        return new C8475a();
    }

    /* renamed from: a */
    public InterfaceC8478d m34468a() {
        return new a(this.f43177a, this.f43178b);
    }

    /* renamed from: c */
    public C8475a m34469c(int i14) {
        this.f43177a = i14;
        return this;
    }
}
