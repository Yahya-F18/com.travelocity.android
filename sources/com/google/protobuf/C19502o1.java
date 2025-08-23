package com.google.protobuf;

/* compiled from: TextFormatEscaper.java */
/* renamed from: com.google.protobuf.o1 */
/* loaded from: classes11.dex */
public final class C19502o1 {

    /* compiled from: TextFormatEscaper.java */
    /* renamed from: com.google.protobuf.o1$a */
    public class a implements b {

        /* renamed from: a */
        public final /* synthetic */ AbstractC19479h f64547a;

        public a(AbstractC19479h abstractC19479h) {
            this.f64547a = abstractC19479h;
        }

        @Override // com.google.protobuf.C19502o1.b
        /* renamed from: a */
        public byte mo54691a(int i14) {
            return this.f64547a.mo54159l(i14);
        }

        @Override // com.google.protobuf.C19502o1.b
        public int size() {
            return this.f64547a.size();
        }
    }

    /* compiled from: TextFormatEscaper.java */
    /* renamed from: com.google.protobuf.o1$b */
    public interface b {
        /* renamed from: a */
        byte mo54691a(int i14);

        int size();
    }

    /* renamed from: a */
    public static String m54688a(AbstractC19479h abstractC19479h) {
        return m54689b(new a(abstractC19479h));
    }

    /* renamed from: b */
    public static String m54689b(b bVar) {
        StringBuilder sb4 = new StringBuilder(bVar.size());
        for (int i14 = 0; i14 < bVar.size(); i14++) {
            byte bMo54691a = bVar.mo54691a(i14);
            if (bMo54691a == 34) {
                sb4.append("\\\"");
            } else if (bMo54691a == 39) {
                sb4.append("\\'");
            } else if (bMo54691a != 92) {
                switch (bMo54691a) {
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
                        if (bMo54691a < 32 || bMo54691a > 126) {
                            sb4.append('\\');
                            sb4.append((char) (((bMo54691a >>> 6) & 3) + 48));
                            sb4.append((char) (((bMo54691a >>> 3) & 7) + 48));
                            sb4.append((char) ((bMo54691a & 7) + 48));
                            break;
                        } else {
                            sb4.append((char) bMo54691a);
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
    public static String m54690c(String str) {
        return m54688a(AbstractC19479h.m54285v(str));
    }
}
