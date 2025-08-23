package com.google.crypto.tink.shaded.protobuf;

/* compiled from: TextFormatEscaper.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.k1 */
/* loaded from: classes10.dex */
public final class C19249k1 {

    /* compiled from: TextFormatEscaper.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.k1$a */
    public class a implements b {

        /* renamed from: a */
        public final /* synthetic */ AbstractC19241i f63568a;

        public a(AbstractC19241i abstractC19241i) {
            this.f63568a = abstractC19241i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19249k1.b
        /* renamed from: a */
        public byte mo52810a(int i14) {
            return this.f63568a.mo52689i(i14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19249k1.b
        public int size() {
            return this.f63568a.size();
        }
    }

    /* compiled from: TextFormatEscaper.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.k1$b */
    public interface b {
        /* renamed from: a */
        byte mo52810a(int i14);

        int size();
    }

    /* renamed from: a */
    public static String m52807a(AbstractC19241i abstractC19241i) {
        return m52808b(new a(abstractC19241i));
    }

    /* renamed from: b */
    public static String m52808b(b bVar) {
        StringBuilder sb4 = new StringBuilder(bVar.size());
        for (int i14 = 0; i14 < bVar.size(); i14++) {
            byte bMo52810a = bVar.mo52810a(i14);
            if (bMo52810a == 34) {
                sb4.append("\\\"");
            } else if (bMo52810a == 39) {
                sb4.append("\\'");
            } else if (bMo52810a != 92) {
                switch (bMo52810a) {
                    case 7:
                        sb4.append("\\a");
                        break;
                    case 8:
                        sb4.append("\\b");
                        break;
                    case 9:
                        sb4.append("\\t");
                        break;
                    case 10:
                        sb4.append("\\n");
                        break;
                    case 11:
                        sb4.append("\\v");
                        break;
                    case 12:
                        sb4.append("\\f");
                        break;
                    case 13:
                        sb4.append("\\r");
                        break;
                    default:
                        if (bMo52810a < 32 || bMo52810a > 126) {
                            sb4.append('\\');
                            sb4.append((char) (((bMo52810a >>> 6) & 3) + 48));
                            sb4.append((char) (((bMo52810a >>> 3) & 7) + 48));
                            sb4.append((char) ((bMo52810a & 7) + 48));
                            break;
                        } else {
                            sb4.append((char) bMo52810a);
                            break;
                        }
                }
            } else {
                sb4.append("\\\\");
            }
        }
        return sb4.toString();
    }

    /* renamed from: c */
    public static String m52809c(String str) {
        return m52807a(AbstractC19241i.m52680o(str));
    }
}
