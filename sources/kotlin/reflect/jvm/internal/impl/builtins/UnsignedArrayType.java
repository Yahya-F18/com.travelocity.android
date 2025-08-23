package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UnsignedType.kt */
/* loaded from: classes11.dex */
public final class UnsignedArrayType {

    /* renamed from: f */
    public static final UnsignedArrayType f160829f;

    /* renamed from: g */
    public static final UnsignedArrayType f160830g;

    /* renamed from: h */
    public static final UnsignedArrayType f160831h;

    /* renamed from: i */
    public static final UnsignedArrayType f160832i;

    /* renamed from: j */
    public static final /* synthetic */ UnsignedArrayType[] f160833j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f160834k;

    /* renamed from: d */
    @NotNull
    public final ClassId f160835d;

    /* renamed from: e */
    @NotNull
    public final Name f160836e;

    static {
        ClassId.Companion companion = ClassId.f162852d;
        f160829f = new UnsignedArrayType("UBYTEARRAY", 0, ClassId.Companion.m127848b(companion, "kotlin/UByteArray", false, 2, null));
        f160830g = new UnsignedArrayType("USHORTARRAY", 1, ClassId.Companion.m127848b(companion, "kotlin/UShortArray", false, 2, null));
        f160831h = new UnsignedArrayType("UINTARRAY", 2, ClassId.Companion.m127848b(companion, "kotlin/UIntArray", false, 2, null));
        f160832i = new UnsignedArrayType("ULONGARRAY", 3, ClassId.Companion.m127848b(companion, "kotlin/ULongArray", false, 2, null));
        UnsignedArrayType[] unsignedArrayTypeArrM124627a = m124627a();
        f160833j = unsignedArrayTypeArrM124627a;
        f160834k = EnumEntriesKt.m123683a(unsignedArrayTypeArrM124627a);
    }

    public UnsignedArrayType(String str, int i14, ClassId classId) {
        this.f160835d = classId;
        this.f160836e = classId.m127845h();
    }

    /* renamed from: a */
    public static final /* synthetic */ UnsignedArrayType[] m124627a() {
        return new UnsignedArrayType[]{f160829f, f160830g, f160831h, f160832i};
    }

    public static UnsignedArrayType valueOf(String str) {
        return (UnsignedArrayType) Enum.valueOf(UnsignedArrayType.class, str);
    }

    public static UnsignedArrayType[] values() {
        return (UnsignedArrayType[]) f160833j.clone();
    }

    @NotNull
    /* renamed from: b */
    public final Name m124628b() {
        return this.f160836e;
    }
}
