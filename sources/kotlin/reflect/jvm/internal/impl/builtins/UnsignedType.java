package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UnsignedType.kt */
/* loaded from: classes11.dex */
public final class UnsignedType {

    /* renamed from: g */
    public static final UnsignedType f160837g;

    /* renamed from: h */
    public static final UnsignedType f160838h;

    /* renamed from: i */
    public static final UnsignedType f160839i;

    /* renamed from: j */
    public static final UnsignedType f160840j;

    /* renamed from: k */
    public static final /* synthetic */ UnsignedType[] f160841k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f160842l;

    /* renamed from: d */
    @NotNull
    public final ClassId f160843d;

    /* renamed from: e */
    @NotNull
    public final Name f160844e;

    /* renamed from: f */
    @NotNull
    public final ClassId f160845f;

    static {
        ClassId.Companion companion = ClassId.f162852d;
        f160837g = new UnsignedType("UBYTE", 0, ClassId.Companion.m127848b(companion, "kotlin/UByte", false, 2, null));
        f160838h = new UnsignedType("USHORT", 1, ClassId.Companion.m127848b(companion, "kotlin/UShort", false, 2, null));
        f160839i = new UnsignedType("UINT", 2, ClassId.Companion.m127848b(companion, "kotlin/UInt", false, 2, null));
        f160840j = new UnsignedType("ULONG", 3, ClassId.Companion.m127848b(companion, "kotlin/ULong", false, 2, null));
        UnsignedType[] unsignedTypeArrM124629a = m124629a();
        f160841k = unsignedTypeArrM124629a;
        f160842l = EnumEntriesKt.m123683a(unsignedTypeArrM124629a);
    }

    public UnsignedType(String str, int i14, ClassId classId) {
        this.f160843d = classId;
        Name nameM127845h = classId.m127845h();
        this.f160844e = nameM127845h;
        FqName fqNameM127843f = classId.m127843f();
        Name nameM127885m = Name.m127885m(nameM127845h.m127888b() + "Array");
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        this.f160845f = new ClassId(fqNameM127843f, nameM127885m);
    }

    /* renamed from: a */
    public static final /* synthetic */ UnsignedType[] m124629a() {
        return new UnsignedType[]{f160837g, f160838h, f160839i, f160840j};
    }

    public static UnsignedType valueOf(String str) {
        return (UnsignedType) Enum.valueOf(UnsignedType.class, str);
    }

    public static UnsignedType[] values() {
        return (UnsignedType[]) f160841k.clone();
    }

    @NotNull
    /* renamed from: b */
    public final ClassId m124630b() {
        return this.f160845f;
    }

    @NotNull
    /* renamed from: i */
    public final ClassId m124631i() {
        return this.f160843d;
    }

    @NotNull
    /* renamed from: l */
    public final Name m124632l() {
        return this.f160844e;
    }
}
