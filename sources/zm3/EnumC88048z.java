package zm3;

import com.google.crypto.tink.shaded.protobuf.C19218a0;

/* compiled from: KeyStatusType.java */
/* renamed from: zm3.z */
/* loaded from: classes10.dex */
public enum EnumC88048z implements C19218a0.c {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);


    /* renamed from: j */
    public static final C19218a0.d<EnumC88048z> f364263j = new C19218a0.d<EnumC88048z>() { // from class: zm3.z.a
        @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EnumC88048z findValueByNumber(int i14) {
            return EnumC88048z.m277108a(i14);
        }
    };

    /* renamed from: d */
    public final int f364265d;

    EnumC88048z(int i14) {
        this.f364265d = i14;
    }

    /* renamed from: a */
    public static EnumC88048z m277108a(int i14) {
        if (i14 == 0) {
            return UNKNOWN_STATUS;
        }
        if (i14 == 1) {
            return ENABLED;
        }
        if (i14 == 2) {
            return DISABLED;
        }
        if (i14 != 3) {
            return null;
        }
        return DESTROYED;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f364265d;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
