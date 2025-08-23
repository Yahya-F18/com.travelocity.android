package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class Flags {

    /* renamed from: A */
    public static final BooleanFlagField f162673A;

    /* renamed from: B */
    public static final BooleanFlagField f162674B;

    /* renamed from: C */
    public static final BooleanFlagField f162675C;

    /* renamed from: D */
    public static final BooleanFlagField f162676D;

    /* renamed from: E */
    public static final BooleanFlagField f162677E;

    /* renamed from: F */
    public static final BooleanFlagField f162678F;

    /* renamed from: G */
    public static final BooleanFlagField f162679G;

    /* renamed from: H */
    public static final BooleanFlagField f162680H;

    /* renamed from: I */
    public static final BooleanFlagField f162681I;

    /* renamed from: J */
    public static final BooleanFlagField f162682J;

    /* renamed from: K */
    public static final BooleanFlagField f162683K;

    /* renamed from: L */
    public static final BooleanFlagField f162684L;

    /* renamed from: M */
    public static final BooleanFlagField f162685M;

    /* renamed from: N */
    public static final BooleanFlagField f162686N;

    /* renamed from: O */
    public static final BooleanFlagField f162687O;

    /* renamed from: P */
    public static final BooleanFlagField f162688P;

    /* renamed from: a */
    public static final BooleanFlagField f162689a;

    /* renamed from: b */
    public static final BooleanFlagField f162690b;

    /* renamed from: c */
    public static final BooleanFlagField f162691c;

    /* renamed from: d */
    public static final FlagField<ProtoBuf.Visibility> f162692d;

    /* renamed from: e */
    public static final FlagField<ProtoBuf.Modality> f162693e;

    /* renamed from: f */
    public static final FlagField<ProtoBuf.Class.Kind> f162694f;

    /* renamed from: g */
    public static final BooleanFlagField f162695g;

    /* renamed from: h */
    public static final BooleanFlagField f162696h;

    /* renamed from: i */
    public static final BooleanFlagField f162697i;

    /* renamed from: j */
    public static final BooleanFlagField f162698j;

    /* renamed from: k */
    public static final BooleanFlagField f162699k;

    /* renamed from: l */
    public static final BooleanFlagField f162700l;

    /* renamed from: m */
    public static final BooleanFlagField f162701m;

    /* renamed from: n */
    public static final BooleanFlagField f162702n;

    /* renamed from: o */
    public static final BooleanFlagField f162703o;

    /* renamed from: p */
    public static final FlagField<ProtoBuf.MemberKind> f162704p;

    /* renamed from: q */
    public static final BooleanFlagField f162705q;

    /* renamed from: r */
    public static final BooleanFlagField f162706r;

    /* renamed from: s */
    public static final BooleanFlagField f162707s;

    /* renamed from: t */
    public static final BooleanFlagField f162708t;

    /* renamed from: u */
    public static final BooleanFlagField f162709u;

    /* renamed from: v */
    public static final BooleanFlagField f162710v;

    /* renamed from: w */
    public static final BooleanFlagField f162711w;

    /* renamed from: x */
    public static final BooleanFlagField f162712x;

    /* renamed from: y */
    public static final BooleanFlagField f162713y;

    /* renamed from: z */
    public static final BooleanFlagField f162714z;

    public static class BooleanFlagField extends FlagField<Boolean> {
        public BooleanFlagField(int i14) {
            super(i14, 1);
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        @NotNull
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Boolean mo127597d(int i14) {
            return Boolean.valueOf(((1 << this.f162715a) & i14) != 0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public int mo127598e(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.f162715a;
            }
            return 0;
        }
    }

    public static abstract class FlagField<E> {

        /* renamed from: a */
        public final int f162715a;

        /* renamed from: b */
        public final int f162716b;

        /* JADX WARN: Incorrect types in method signature: <E::Lkotlin/reflect/jvm/internal/impl/protobuf/Internal$EnumLite;>(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField<*>;[TE;)Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$FlagField<TE;>; */
        /* renamed from: a */
        public static FlagField m127601a(FlagField flagField, Internal.EnumLite[] enumLiteArr) {
            return new C41245b(flagField.f162715a + flagField.f162716b, enumLiteArr);
        }

        /* renamed from: b */
        public static BooleanFlagField m127602b(FlagField<?> flagField) {
            return new BooleanFlagField(flagField.f162715a + flagField.f162716b);
        }

        /* renamed from: c */
        public static BooleanFlagField m127603c() {
            return new BooleanFlagField(0);
        }

        /* renamed from: d */
        public abstract E mo127597d(int i14);

        /* renamed from: e */
        public abstract int mo127598e(E e14);

        public FlagField(int i14, int i15) {
            this.f162715a = i14;
            this.f162716b = i15;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags$b */
    public static class C41245b<E extends Internal.EnumLite> extends FlagField<E> {

        /* renamed from: c */
        public final E[] f162717c;

        public C41245b(int i14, E[] eArr) {
            super(i14, m127605g(eArr));
            this.f162717c = eArr;
        }

        /* renamed from: f */
        private static /* synthetic */ void m127604f(int i14) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }

        /* renamed from: g */
        public static <E> int m127605g(@NotNull E[] eArr) {
            if (eArr == null) {
                m127604f(0);
            }
            int length = eArr.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i14 = 31; i14 >= 0; i14--) {
                if (((1 << i14) & length) != 0) {
                    return i14 + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + eArr.getClass());
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public E mo127597d(int i14) {
            int i15 = (1 << this.f162716b) - 1;
            int i16 = this.f162715a;
            int i17 = (i14 & (i15 << i16)) >> i16;
            for (E e14 : this.f162717c) {
                if (e14.getNumber() == i17) {
                    return e14;
                }
            }
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public int mo127598e(E e14) {
            return e14.getNumber() << this.f162715a;
        }
    }

    static {
        BooleanFlagField booleanFlagFieldM127603c = FlagField.m127603c();
        f162689a = booleanFlagFieldM127603c;
        f162690b = FlagField.m127602b(booleanFlagFieldM127603c);
        BooleanFlagField booleanFlagFieldM127603c2 = FlagField.m127603c();
        f162691c = booleanFlagFieldM127603c2;
        FlagField<ProtoBuf.Visibility> flagFieldM127601a = FlagField.m127601a(booleanFlagFieldM127603c2, ProtoBuf.Visibility.values());
        f162692d = flagFieldM127601a;
        FlagField<ProtoBuf.Modality> flagFieldM127601a2 = FlagField.m127601a(flagFieldM127601a, ProtoBuf.Modality.values());
        f162693e = flagFieldM127601a2;
        FlagField<ProtoBuf.Class.Kind> flagFieldM127601a3 = FlagField.m127601a(flagFieldM127601a2, ProtoBuf.Class.Kind.values());
        f162694f = flagFieldM127601a3;
        BooleanFlagField booleanFlagFieldM127602b = FlagField.m127602b(flagFieldM127601a3);
        f162695g = booleanFlagFieldM127602b;
        BooleanFlagField booleanFlagFieldM127602b2 = FlagField.m127602b(booleanFlagFieldM127602b);
        f162696h = booleanFlagFieldM127602b2;
        BooleanFlagField booleanFlagFieldM127602b3 = FlagField.m127602b(booleanFlagFieldM127602b2);
        f162697i = booleanFlagFieldM127602b3;
        BooleanFlagField booleanFlagFieldM127602b4 = FlagField.m127602b(booleanFlagFieldM127602b3);
        f162698j = booleanFlagFieldM127602b4;
        BooleanFlagField booleanFlagFieldM127602b5 = FlagField.m127602b(booleanFlagFieldM127602b4);
        f162699k = booleanFlagFieldM127602b5;
        BooleanFlagField booleanFlagFieldM127602b6 = FlagField.m127602b(booleanFlagFieldM127602b5);
        f162700l = booleanFlagFieldM127602b6;
        f162701m = FlagField.m127602b(booleanFlagFieldM127602b6);
        BooleanFlagField booleanFlagFieldM127602b7 = FlagField.m127602b(flagFieldM127601a);
        f162702n = booleanFlagFieldM127602b7;
        f162703o = FlagField.m127602b(booleanFlagFieldM127602b7);
        FlagField<ProtoBuf.MemberKind> flagFieldM127601a4 = FlagField.m127601a(flagFieldM127601a2, ProtoBuf.MemberKind.values());
        f162704p = flagFieldM127601a4;
        BooleanFlagField booleanFlagFieldM127602b8 = FlagField.m127602b(flagFieldM127601a4);
        f162705q = booleanFlagFieldM127602b8;
        BooleanFlagField booleanFlagFieldM127602b9 = FlagField.m127602b(booleanFlagFieldM127602b8);
        f162706r = booleanFlagFieldM127602b9;
        BooleanFlagField booleanFlagFieldM127602b10 = FlagField.m127602b(booleanFlagFieldM127602b9);
        f162707s = booleanFlagFieldM127602b10;
        BooleanFlagField booleanFlagFieldM127602b11 = FlagField.m127602b(booleanFlagFieldM127602b10);
        f162708t = booleanFlagFieldM127602b11;
        BooleanFlagField booleanFlagFieldM127602b12 = FlagField.m127602b(booleanFlagFieldM127602b11);
        f162709u = booleanFlagFieldM127602b12;
        BooleanFlagField booleanFlagFieldM127602b13 = FlagField.m127602b(booleanFlagFieldM127602b12);
        f162710v = booleanFlagFieldM127602b13;
        BooleanFlagField booleanFlagFieldM127602b14 = FlagField.m127602b(booleanFlagFieldM127602b13);
        f162711w = booleanFlagFieldM127602b14;
        f162712x = FlagField.m127602b(booleanFlagFieldM127602b14);
        BooleanFlagField booleanFlagFieldM127602b15 = FlagField.m127602b(flagFieldM127601a4);
        f162713y = booleanFlagFieldM127602b15;
        BooleanFlagField booleanFlagFieldM127602b16 = FlagField.m127602b(booleanFlagFieldM127602b15);
        f162714z = booleanFlagFieldM127602b16;
        BooleanFlagField booleanFlagFieldM127602b17 = FlagField.m127602b(booleanFlagFieldM127602b16);
        f162673A = booleanFlagFieldM127602b17;
        BooleanFlagField booleanFlagFieldM127602b18 = FlagField.m127602b(booleanFlagFieldM127602b17);
        f162674B = booleanFlagFieldM127602b18;
        BooleanFlagField booleanFlagFieldM127602b19 = FlagField.m127602b(booleanFlagFieldM127602b18);
        f162675C = booleanFlagFieldM127602b19;
        BooleanFlagField booleanFlagFieldM127602b20 = FlagField.m127602b(booleanFlagFieldM127602b19);
        f162676D = booleanFlagFieldM127602b20;
        BooleanFlagField booleanFlagFieldM127602b21 = FlagField.m127602b(booleanFlagFieldM127602b20);
        f162677E = booleanFlagFieldM127602b21;
        BooleanFlagField booleanFlagFieldM127602b22 = FlagField.m127602b(booleanFlagFieldM127602b21);
        f162678F = booleanFlagFieldM127602b22;
        f162679G = FlagField.m127602b(booleanFlagFieldM127602b22);
        BooleanFlagField booleanFlagFieldM127602b23 = FlagField.m127602b(booleanFlagFieldM127603c2);
        f162680H = booleanFlagFieldM127602b23;
        BooleanFlagField booleanFlagFieldM127602b24 = FlagField.m127602b(booleanFlagFieldM127602b23);
        f162681I = booleanFlagFieldM127602b24;
        f162682J = FlagField.m127602b(booleanFlagFieldM127602b24);
        BooleanFlagField booleanFlagFieldM127602b25 = FlagField.m127602b(flagFieldM127601a2);
        f162683K = booleanFlagFieldM127602b25;
        BooleanFlagField booleanFlagFieldM127602b26 = FlagField.m127602b(booleanFlagFieldM127602b25);
        f162684L = booleanFlagFieldM127602b26;
        f162685M = FlagField.m127602b(booleanFlagFieldM127602b26);
        BooleanFlagField booleanFlagFieldM127603c3 = FlagField.m127603c();
        f162686N = booleanFlagFieldM127603c3;
        f162687O = FlagField.m127602b(booleanFlagFieldM127603c3);
        f162688P = FlagField.m127603c();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m127595a(int r5) {
        /*
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r2 = 2
            r3 = 1
            if (r5 == r3) goto L2b
            if (r5 == r2) goto L26
            r4 = 5
            if (r5 == r4) goto L2b
            r4 = 6
            if (r5 == r4) goto L21
            r4 = 8
            if (r5 == r4) goto L2b
            r4 = 9
            if (r5 == r4) goto L21
            r4 = 11
            if (r5 == r4) goto L2b
            java.lang.String r4 = "visibility"
            r0[r1] = r4
            goto L2f
        L21:
            java.lang.String r4 = "memberKind"
            r0[r1] = r4
            goto L2f
        L26:
            java.lang.String r4 = "kind"
            r0[r1] = r4
            goto L2f
        L2b:
            java.lang.String r4 = "modality"
            r0[r1] = r4
        L2f:
            java.lang.String r1 = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags"
            r0[r3] = r1
            switch(r5) {
                case 3: goto L4a;
                case 4: goto L45;
                case 5: goto L45;
                case 6: goto L45;
                case 7: goto L40;
                case 8: goto L40;
                case 9: goto L40;
                case 10: goto L3b;
                case 11: goto L3b;
                default: goto L36;
            }
        L36:
            java.lang.String r5 = "getClassFlags"
            r0[r2] = r5
            goto L4e
        L3b:
            java.lang.String r5 = "getAccessorFlags"
            r0[r2] = r5
            goto L4e
        L40:
            java.lang.String r5 = "getPropertyFlags"
            r0[r2] = r5
            goto L4e
        L45:
            java.lang.String r5 = "getFunctionFlags"
            r0[r2] = r5
            goto L4e
        L4a:
            java.lang.String r5 = "getConstructorFlags"
            r0[r2] = r5
        L4e:
            java.lang.String r5 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r5 = java.lang.String.format(r5, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.m127595a(int):void");
    }

    /* renamed from: b */
    public static int m127596b(boolean z14, @NotNull ProtoBuf.Visibility visibility, @NotNull ProtoBuf.Modality modality, boolean z15, boolean z16, boolean z17) {
        if (visibility == null) {
            m127595a(10);
        }
        if (modality == null) {
            m127595a(11);
        }
        return f162691c.mo127598e(Boolean.valueOf(z14)) | f162693e.mo127598e(modality) | f162692d.mo127598e(visibility) | f162683K.mo127598e(Boolean.valueOf(z15)) | f162684L.mo127598e(Boolean.valueOf(z16)) | f162685M.mo127598e(Boolean.valueOf(z17));
    }
}
