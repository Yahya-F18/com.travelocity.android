package cp3;

import com.google.protobuf.C19531z;

/* compiled from: SessionVerbosity.java */
/* renamed from: cp3.l */
/* loaded from: classes10.dex */
public enum EnumC20439l implements C19531z.c {
    SESSION_VERBOSITY_NONE(0),
    GAUGES_AND_SYSTEM_EVENTS(1);


    /* renamed from: g */
    public static final C19531z.d<EnumC20439l> f70238g = new C19531z.d<EnumC20439l>() { // from class: cp3.l.a
        @Override // com.google.protobuf.C19531z.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EnumC20439l findValueByNumber(int i14) {
            return EnumC20439l.m59605b(i14);
        }
    };

    /* renamed from: d */
    public final int f70240d;

    /* compiled from: SessionVerbosity.java */
    /* renamed from: cp3.l$b */
    public static final class b implements C19531z.e {

        /* renamed from: a */
        public static final C19531z.e f70241a = new b();

        @Override // com.google.protobuf.C19531z.e
        public boolean isInRange(int i14) {
            return EnumC20439l.m59605b(i14) != null;
        }
    }

    EnumC20439l(int i14) {
        this.f70240d = i14;
    }

    /* renamed from: b */
    public static EnumC20439l m59605b(int i14) {
        if (i14 == 0) {
            return SESSION_VERBOSITY_NONE;
        }
        if (i14 != 1) {
            return null;
        }
        return GAUGES_AND_SYSTEM_EVENTS;
    }

    /* renamed from: i */
    public static C19531z.e m59606i() {
        return b.f70241a;
    }

    @Override // com.google.protobuf.C19531z.c
    public final int getNumber() {
        return this.f70240d;
    }
}
