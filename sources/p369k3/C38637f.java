package p369k3;

import java.util.Locale;

/* compiled from: TextDirectionHeuristicsCompat.java */
/* renamed from: k3.f */
/* loaded from: classes.dex */
public final class C38637f {

    /* renamed from: a */
    public static final InterfaceC38636e f149440a = new e(null, false);

    /* renamed from: b */
    public static final InterfaceC38636e f149441b = new e(null, true);

    /* renamed from: c */
    public static final InterfaceC38636e f149442c;

    /* renamed from: d */
    public static final InterfaceC38636e f149443d;

    /* renamed from: e */
    public static final InterfaceC38636e f149444e;

    /* renamed from: f */
    public static final InterfaceC38636e f149445f;

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: k3.f$a */
    public static class a implements c {

        /* renamed from: b */
        public static final a f149446b = new a(true);

        /* renamed from: a */
        public final boolean f149447a;

        public a(boolean z14) {
            this.f149447a = z14;
        }

        @Override // p369k3.C38637f.c
        /* renamed from: a */
        public int mo115553a(CharSequence charSequence, int i14, int i15) {
            int i16 = i15 + i14;
            boolean z14 = false;
            while (i14 < i16) {
                int iM115551a = C38637f.m115551a(Character.getDirectionality(charSequence.charAt(i14)));
                if (iM115551a != 0) {
                    if (iM115551a != 1) {
                        continue;
                        i14++;
                        z14 = z14;
                    } else if (!this.f149447a) {
                        return 1;
                    }
                } else if (this.f149447a) {
                    return 0;
                }
                z14 = true;
                i14++;
                z14 = z14;
            }
            if (z14) {
                return this.f149447a ? 1 : 0;
            }
            return 2;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: k3.f$b */
    public static class b implements c {

        /* renamed from: a */
        public static final b f149448a = new b();

        @Override // p369k3.C38637f.c
        /* renamed from: a */
        public int mo115553a(CharSequence charSequence, int i14, int i15) {
            int i16 = i15 + i14;
            int iM115552b = 2;
            while (i14 < i16 && iM115552b == 2) {
                iM115552b = C38637f.m115552b(Character.getDirectionality(charSequence.charAt(i14)));
                i14++;
            }
            return iM115552b;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: k3.f$c */
    public interface c {
        /* renamed from: a */
        int mo115553a(CharSequence charSequence, int i14, int i15);
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: k3.f$d */
    public static abstract class d implements InterfaceC38636e {

        /* renamed from: a */
        public final c f149449a;

        public d(c cVar) {
            this.f149449a = cVar;
        }

        /* renamed from: a */
        public abstract boolean mo115554a();

        /* renamed from: b */
        public final boolean m115555b(CharSequence charSequence, int i14, int i15) {
            int iMo115553a = this.f149449a.mo115553a(charSequence, i14, i15);
            if (iMo115553a == 0) {
                return true;
            }
            if (iMo115553a != 1) {
                return mo115554a();
            }
            return false;
        }

        @Override // p369k3.InterfaceC38636e
        public boolean isRtl(CharSequence charSequence, int i14, int i15) {
            if (charSequence == null || i14 < 0 || i15 < 0 || charSequence.length() - i15 < i14) {
                throw new IllegalArgumentException();
            }
            return this.f149449a == null ? mo115554a() : m115555b(charSequence, i14, i15);
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: k3.f$e */
    public static class e extends d {

        /* renamed from: b */
        public final boolean f149450b;

        public e(c cVar, boolean z14) {
            super(cVar);
            this.f149450b = z14;
        }

        @Override // p369k3.C38637f.d
        /* renamed from: a */
        public boolean mo115554a() {
            return this.f149450b;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: k3.f$f */
    public static class f extends d {

        /* renamed from: b */
        public static final f f149451b = new f();

        public f() {
            super(null);
        }

        @Override // p369k3.C38637f.d
        /* renamed from: a */
        public boolean mo115554a() {
            return C38638g.m115556a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f149448a;
        f149442c = new e(bVar, false);
        f149443d = new e(bVar, true);
        f149444e = new e(a.f149446b, false);
        f149445f = f.f149451b;
    }

    /* renamed from: a */
    public static int m115551a(int i14) {
        if (i14 != 0) {
            return (i14 == 1 || i14 == 2) ? 0 : 2;
        }
        return 1;
    }

    /* renamed from: b */
    public static int m115552b(int i14) {
        if (i14 != 0) {
            if (i14 == 1 || i14 == 2) {
                return 0;
            }
            switch (i14) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
