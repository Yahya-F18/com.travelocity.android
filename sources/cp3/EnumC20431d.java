package cp3;

import com.google.protobuf.C19531z;

/* compiled from: ApplicationProcessState.java */
/* renamed from: cp3.d */
/* loaded from: classes10.dex */
public enum EnumC20431d implements C19531z.c {
    APPLICATION_PROCESS_STATE_UNKNOWN(0),
    FOREGROUND(1),
    BACKGROUND(2),
    FOREGROUND_BACKGROUND(3);


    /* renamed from: i */
    public static final C19531z.d<EnumC20431d> f70205i = new C19531z.d<EnumC20431d>() { // from class: cp3.d.a
        @Override // com.google.protobuf.C19531z.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EnumC20431d findValueByNumber(int i14) {
            return EnumC20431d.m59442b(i14);
        }
    };

    /* renamed from: d */
    public final int f70207d;

    /* compiled from: ApplicationProcessState.java */
    /* renamed from: cp3.d$b */
    public static final class b implements C19531z.e {

        /* renamed from: a */
        public static final C19531z.e f70208a = new b();

        @Override // com.google.protobuf.C19531z.e
        public boolean isInRange(int i14) {
            return EnumC20431d.m59442b(i14) != null;
        }
    }

    EnumC20431d(int i14) {
        this.f70207d = i14;
    }

    /* renamed from: b */
    public static EnumC20431d m59442b(int i14) {
        if (i14 == 0) {
            return APPLICATION_PROCESS_STATE_UNKNOWN;
        }
        if (i14 == 1) {
            return FOREGROUND;
        }
        if (i14 == 2) {
            return BACKGROUND;
        }
        if (i14 != 3) {
            return null;
        }
        return FOREGROUND_BACKGROUND;
    }

    /* renamed from: i */
    public static C19531z.e m59443i() {
        return b.f70208a;
    }

    @Override // com.google.protobuf.C19531z.c
    public final int getNumber() {
        return this.f70207d;
    }
}
