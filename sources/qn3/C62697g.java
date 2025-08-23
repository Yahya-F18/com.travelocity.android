package qn3;

import androidx.annotation.NonNull;
import java.util.Arrays;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_FilesPayload_File.java */
/* renamed from: qn3.g */
/* loaded from: classes10.dex */
public final class C62697g extends AbstractC62696f0.d.b {

    /* renamed from: a */
    public final String f249859a;

    /* renamed from: b */
    public final byte[] f249860b;

    /* compiled from: AutoValue_CrashlyticsReport_FilesPayload_File.java */
    /* renamed from: qn3.g$b */
    public static final class b extends AbstractC62696f0.d.b.a {

        /* renamed from: a */
        public String f249861a;

        /* renamed from: b */
        public byte[] f249862b;

        @Override // qn3.AbstractC62696f0.d.b.a
        /* renamed from: a */
        public AbstractC62696f0.d.b mo195183a() {
            byte[] bArr;
            String str = this.f249861a;
            if (str != null && (bArr = this.f249862b) != null) {
                return new C62697g(str, bArr);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f249861a == null) {
                sb4.append(" filename");
            }
            if (this.f249862b == null) {
                sb4.append(" contents");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.d.b.a
        /* renamed from: b */
        public AbstractC62696f0.d.b.a mo195184b(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("Null contents");
            }
            this.f249862b = bArr;
            return this;
        }

        @Override // qn3.AbstractC62696f0.d.b.a
        /* renamed from: c */
        public AbstractC62696f0.d.b.a mo195185c(String str) {
            if (str == null) {
                throw new NullPointerException("Null filename");
            }
            this.f249861a = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.d.b
    @NonNull
    /* renamed from: b */
    public byte[] mo195181b() {
        return this.f249860b;
    }

    @Override // qn3.AbstractC62696f0.d.b
    @NonNull
    /* renamed from: c */
    public String mo195182c() {
        return this.f249859a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.d.b) {
            AbstractC62696f0.d.b bVar = (AbstractC62696f0.d.b) obj;
            if (this.f249859a.equals(bVar.mo195182c())) {
                if (Arrays.equals(this.f249860b, bVar instanceof C62697g ? ((C62697g) bVar).f249860b : bVar.mo195181b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f249860b) ^ ((this.f249859a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "File{filename=" + this.f249859a + ", contents=" + Arrays.toString(this.f249860b) + "}";
    }

    public C62697g(String str, byte[] bArr) {
        this.f249859a = str;
        this.f249860b = bArr;
    }
}
