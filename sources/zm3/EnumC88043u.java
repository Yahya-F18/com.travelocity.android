package zm3;

import com.google.crypto.tink.shaded.protobuf.C19218a0;

/* compiled from: HashType.java */
/* renamed from: zm3.u */
/* loaded from: classes10.dex */
public enum EnumC88043u implements C19218a0.c {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    UNRECOGNIZED(-1);


    /* renamed from: k */
    public static final C19218a0.d<EnumC88043u> f364242k = new C19218a0.d<EnumC88043u>() { // from class: zm3.u.a
        @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EnumC88043u findValueByNumber(int i14) {
            return EnumC88043u.m277064a(i14);
        }
    };

    /* renamed from: d */
    public final int f364244d;

    EnumC88043u(int i14) {
        this.f364244d = i14;
    }

    /* renamed from: a */
    public static EnumC88043u m277064a(int i14) {
        if (i14 == 0) {
            return UNKNOWN_HASH;
        }
        if (i14 == 1) {
            return SHA1;
        }
        if (i14 == 2) {
            return SHA384;
        }
        if (i14 == 3) {
            return SHA256;
        }
        if (i14 != 4) {
            return null;
        }
        return SHA512;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f364244d;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
