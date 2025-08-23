package androidx.datastore.preferences.protobuf;

/* compiled from: TextFormatEscaper.java */
/* renamed from: androidx.datastore.preferences.protobuf.j1 */
/* loaded from: classes.dex */
public final class C3894j1 {

    /* compiled from: TextFormatEscaper.java */
    /* renamed from: androidx.datastore.preferences.protobuf.j1$a */
    public static class a implements b {

        /* renamed from: a */
        public final /* synthetic */ AbstractC3886h f21608a;

        public a(AbstractC3886h abstractC3886h) {
            this.f21608a = abstractC3886h;
        }

        @Override // androidx.datastore.preferences.protobuf.C3894j1.b
        /* renamed from: a */
        public byte mo17450a(int i14) {
            return this.f21608a.mo17306i(i14);
        }

        @Override // androidx.datastore.preferences.protobuf.C3894j1.b
        public int size() {
            return this.f21608a.size();
        }
    }

    /* compiled from: TextFormatEscaper.java */
    /* renamed from: androidx.datastore.preferences.protobuf.j1$b */
    public interface b {
        /* renamed from: a */
        byte mo17450a(int i14);

        int size();
    }

    /* renamed from: a */
    public static String m17447a(AbstractC3886h abstractC3886h) {
        return m17448b(new a(abstractC3886h));
    }

    /* renamed from: b */
    public static String m17448b(b bVar) {
        StringBuilder sb4 = new StringBuilder(bVar.size());
        for (int i14 = 0; i14 < bVar.size(); i14++) {
            byte bMo17450a = bVar.mo17450a(i14);
            if (bMo17450a == 34) {
                sb4.append("\\\"");
            } else if (bMo17450a == 39) {
                sb4.append("\\'");
            } else if (bMo17450a != 92) {
                switch (bMo17450a) {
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
                        if (bMo17450a < 32 || bMo17450a > 126) {
                            sb4.append('\\');
                            sb4.append((char) (((bMo17450a >>> 6) & 3) + 48));
                            sb4.append((char) (((bMo17450a >>> 3) & 7) + 48));
                            sb4.append((char) ((bMo17450a & 7) + 48));
                            break;
                        } else {
                            sb4.append((char) bMo17450a);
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
    public static String m17449c(String str) {
        return m17447a(AbstractC3886h.m17298o(str));
    }
}
