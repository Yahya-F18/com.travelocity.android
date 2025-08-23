package zm3;

import com.google.crypto.tink.shaded.protobuf.C19218a0;

/* compiled from: OutputPrefixType.java */
/* renamed from: zm3.i0 */
/* loaded from: classes10.dex */
public enum EnumC88028i0 implements C19218a0.c {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    UNRECOGNIZED(-1);


    /* renamed from: k */
    public static final C19218a0.d<EnumC88028i0> f364219k = new C19218a0.d<EnumC88028i0>() { // from class: zm3.i0.a
        @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EnumC88028i0 findValueByNumber(int i14) {
            return EnumC88028i0.m276967a(i14);
        }
    };

    /* renamed from: d */
    public final int f364221d;

    EnumC88028i0(int i14) {
        this.f364221d = i14;
    }

    /* renamed from: a */
    public static EnumC88028i0 m276967a(int i14) {
        if (i14 == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i14 == 1) {
            return TINK;
        }
        if (i14 == 2) {
            return LEGACY;
        }
        if (i14 == 3) {
            return RAW;
        }
        if (i14 != 4) {
            return null;
        }
        return CRUNCHY;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f364221d;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
