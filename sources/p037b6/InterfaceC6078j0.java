package p037b6;

import androidx.media3.common.util.C4176a;

/* compiled from: SeekMap.java */
/* renamed from: b6.j0 */
/* loaded from: classes12.dex */
public interface InterfaceC6078j0 {

    /* compiled from: SeekMap.java */
    /* renamed from: b6.j0$a */
    public static final class a {

        /* renamed from: a */
        public final C6080k0 f31822a;

        /* renamed from: b */
        public final C6080k0 f31823b;

        public a(C6080k0 c6080k0) {
            this(c6080k0, c6080k0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f31822a.equals(aVar.f31822a) && this.f31823b.equals(aVar.f31823b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f31822a.hashCode() * 31) + this.f31823b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb4 = new StringBuilder();
            sb4.append("[");
            sb4.append(this.f31822a);
            if (this.f31822a.equals(this.f31823b)) {
                str = "";
            } else {
                str = ", " + this.f31823b;
            }
            sb4.append(str);
            sb4.append("]");
            return sb4.toString();
        }

        public a(C6080k0 c6080k0, C6080k0 c6080k02) {
            this.f31822a = (C6080k0) C4176a.m19074e(c6080k0);
            this.f31823b = (C6080k0) C4176a.m19074e(c6080k02);
        }
    }

    /* compiled from: SeekMap.java */
    /* renamed from: b6.j0$b */
    public static class b implements InterfaceC6078j0 {

        /* renamed from: a */
        public final long f31824a;

        /* renamed from: b */
        public final a f31825b;

        public b(long j14) {
            this(j14, 0L);
        }

        @Override // p037b6.InterfaceC6078j0
        /* renamed from: c */
        public a mo26900c(long j14) {
            return this.f31825b;
        }

        @Override // p037b6.InterfaceC6078j0
        /* renamed from: f */
        public boolean mo26901f() {
            return false;
        }

        @Override // p037b6.InterfaceC6078j0
        /* renamed from: j */
        public long mo21257j() {
            return this.f31824a;
        }

        public b(long j14, long j15) {
            this.f31824a = j14;
            this.f31825b = new a(j15 == 0 ? C6080k0.f31826c : new C6080k0(0L, j15));
        }
    }

    /* renamed from: c */
    a mo26900c(long j14);

    /* renamed from: f */
    boolean mo26901f();

    /* renamed from: j */
    long mo21257j();
}
