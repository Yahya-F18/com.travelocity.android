package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProtoEnumFlags.kt */
/* loaded from: classes11.dex */
public final class ProtoEnumFlags {

    /* renamed from: a */
    @NotNull
    public static final ProtoEnumFlags f163564a = new ProtoEnumFlags();

    /* compiled from: ProtoEnumFlags.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f163565a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f163566b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f163567c;

        /* renamed from: d */
        public static final /* synthetic */ int[] f163568d;

        /* renamed from: e */
        public static final /* synthetic */ int[] f163569e;

        /* renamed from: f */
        public static final /* synthetic */ int[] f163570f;

        /* renamed from: g */
        public static final /* synthetic */ int[] f163571g;

        /* renamed from: h */
        public static final /* synthetic */ int[] f163572h;

        static {
            int[] iArr = new int[ProtoBuf.Modality.values().length];
            try {
                iArr[ProtoBuf.Modality.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoBuf.Modality.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoBuf.Modality.ABSTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProtoBuf.Modality.SEALED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f163565a = iArr;
            int[] iArr2 = new int[Modality.values().length];
            try {
                iArr2[Modality.f161004e.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Modality.f161006g.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Modality.f161007h.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Modality.f161005f.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f163566b = iArr2;
            int[] iArr3 = new int[ProtoBuf.Visibility.values().length];
            try {
                iArr3[ProtoBuf.Visibility.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[ProtoBuf.Visibility.PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[ProtoBuf.Visibility.PRIVATE_TO_THIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[ProtoBuf.Visibility.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[ProtoBuf.Visibility.PUBLIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[ProtoBuf.Visibility.LOCAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f163567c = iArr3;
            int[] iArr4 = new int[ProtoBuf.Class.Kind.values().length];
            try {
                iArr4[ProtoBuf.Class.Kind.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[ProtoBuf.Class.Kind.INTERFACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[ProtoBuf.Class.Kind.ENUM_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[ProtoBuf.Class.Kind.ENUM_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[ProtoBuf.Class.Kind.ANNOTATION_CLASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[ProtoBuf.Class.Kind.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[ProtoBuf.Class.Kind.COMPANION_OBJECT.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            f163568d = iArr4;
            int[] iArr5 = new int[ClassKind.values().length];
            try {
                iArr5[ClassKind.f160970e.ordinal()] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[ClassKind.f160971f.ordinal()] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr5[ClassKind.f160972g.ordinal()] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[ClassKind.f160973h.ordinal()] = 4;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[ClassKind.f160974i.ordinal()] = 5;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[ClassKind.f160975j.ordinal()] = 6;
            } catch (NoSuchFieldError unused27) {
            }
            f163569e = iArr5;
            int[] iArr6 = new int[ProtoBuf.TypeParameter.Variance.values().length];
            try {
                iArr6[ProtoBuf.TypeParameter.Variance.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr6[ProtoBuf.TypeParameter.Variance.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr6[ProtoBuf.TypeParameter.Variance.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
            f163570f = iArr6;
            int[] iArr7 = new int[ProtoBuf.Type.Argument.Projection.values().length];
            try {
                iArr7[ProtoBuf.Type.Argument.Projection.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr7[ProtoBuf.Type.Argument.Projection.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr7[ProtoBuf.Type.Argument.Projection.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr7[ProtoBuf.Type.Argument.Projection.STAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused34) {
            }
            f163571g = iArr7;
            int[] iArr8 = new int[Variance.values().length];
            try {
                iArr8[Variance.f163860i.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr8[Variance.f163861j.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr8[Variance.f163859h.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
            f163572h = iArr8;
        }
    }

    private ProtoEnumFlags() {
    }

    @NotNull
    /* renamed from: a */
    public final ClassKind m129152a(ProtoBuf.Class.Kind kind) {
        switch (kind == null ? -1 : WhenMappings.f163568d[kind.ordinal()]) {
            case 1:
                return ClassKind.f160970e;
            case 2:
                return ClassKind.f160971f;
            case 3:
                return ClassKind.f160972g;
            case 4:
                return ClassKind.f160973h;
            case 5:
                return ClassKind.f160974i;
            case 6:
            case 7:
                return ClassKind.f160975j;
            default:
                return ClassKind.f160970e;
        }
    }

    @NotNull
    /* renamed from: b */
    public final Modality m129153b(ProtoBuf.Modality modality) {
        int i14 = modality == null ? -1 : WhenMappings.f163565a[modality.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? Modality.f161004e : Modality.f161005f : Modality.f161007h : Modality.f161006g : Modality.f161004e;
    }

    @NotNull
    /* renamed from: c */
    public final Variance m129154c(@NotNull ProtoBuf.Type.Argument.Projection projection) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        int i14 = WhenMappings.f163571g[projection.ordinal()];
        if (i14 == 1) {
            return Variance.f163860i;
        }
        if (i14 == 2) {
            return Variance.f163861j;
        }
        if (i14 == 3) {
            return Variance.f163859h;
        }
        if (i14 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + projection);
    }

    @NotNull
    /* renamed from: d */
    public final Variance m129155d(@NotNull ProtoBuf.TypeParameter.Variance variance) {
        Intrinsics.checkNotNullParameter(variance, "variance");
        int i14 = WhenMappings.f163570f[variance.ordinal()];
        if (i14 == 1) {
            return Variance.f163860i;
        }
        if (i14 == 2) {
            return Variance.f163861j;
        }
        if (i14 == 3) {
            return Variance.f163859h;
        }
        throw new NoWhenBranchMatchedException();
    }
}
