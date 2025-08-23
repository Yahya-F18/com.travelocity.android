package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.C41081x;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import pu3.C61062c;
import pu3.C61063d;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PrimitiveType.kt */
/* loaded from: classes11.dex */
public final class PrimitiveType {

    /* renamed from: h */
    @NotNull
    public static final Companion f160672h;

    /* renamed from: i */
    @JvmField
    @NotNull
    public static final Set<PrimitiveType> f160673i;

    /* renamed from: j */
    public static final PrimitiveType f160674j = new PrimitiveType("BOOLEAN", 0, "Boolean");

    /* renamed from: k */
    public static final PrimitiveType f160675k;

    /* renamed from: l */
    public static final PrimitiveType f160676l;

    /* renamed from: m */
    public static final PrimitiveType f160677m;

    /* renamed from: n */
    public static final PrimitiveType f160678n;

    /* renamed from: o */
    public static final PrimitiveType f160679o;

    /* renamed from: p */
    public static final PrimitiveType f160680p;

    /* renamed from: q */
    public static final PrimitiveType f160681q;

    /* renamed from: r */
    public static final /* synthetic */ PrimitiveType[] f160682r;

    /* renamed from: s */
    public static final /* synthetic */ EnumEntries f160683s;

    /* renamed from: d */
    @NotNull
    public final Name f160684d;

    /* renamed from: e */
    @NotNull
    public final Name f160685e;

    /* renamed from: f */
    @NotNull
    public final Lazy f160686f;

    /* renamed from: g */
    @NotNull
    public final Lazy f160687g;

    /* compiled from: PrimitiveType.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        PrimitiveType primitiveType = new PrimitiveType("CHAR", 1, "Char");
        f160675k = primitiveType;
        PrimitiveType primitiveType2 = new PrimitiveType("BYTE", 2, "Byte");
        f160676l = primitiveType2;
        PrimitiveType primitiveType3 = new PrimitiveType("SHORT", 3, "Short");
        f160677m = primitiveType3;
        PrimitiveType primitiveType4 = new PrimitiveType("INT", 4, "Int");
        f160678n = primitiveType4;
        PrimitiveType primitiveType5 = new PrimitiveType("FLOAT", 5, "Float");
        f160679o = primitiveType5;
        PrimitiveType primitiveType6 = new PrimitiveType("LONG", 6, "Long");
        f160680p = primitiveType6;
        PrimitiveType primitiveType7 = new PrimitiveType("DOUBLE", 7, "Double");
        f160681q = primitiveType7;
        PrimitiveType[] primitiveTypeArrM124597a = m124597a();
        f160682r = primitiveTypeArrM124597a;
        f160683s = EnumEntriesKt.m123683a(primitiveTypeArrM124597a);
        f160672h = new Companion(null);
        f160673i = C41081x.m123634j(primitiveType, primitiveType2, primitiveType3, primitiveType4, primitiveType5, primitiveType6, primitiveType7);
    }

    public PrimitiveType(String str, int i14, String str2) {
        Name nameM127885m = Name.m127885m(str2);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        this.f160684d = nameM127885m;
        Name nameM127885m2 = Name.m127885m(str2 + "Array");
        Intrinsics.checkNotNullExpressionValue(nameM127885m2, "identifier(...)");
        this.f160685e = nameM127885m2;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f159890e;
        this.f160686f = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new C61062c(this));
        this.f160687g = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new C61063d(this));
    }

    /* renamed from: a */
    public static final /* synthetic */ PrimitiveType[] m124597a() {
        return new PrimitiveType[]{f160674j, f160675k, f160676l, f160677m, f160678n, f160679o, f160680p, f160681q};
    }

    /* renamed from: l */
    public static final FqName m124600l(PrimitiveType primitiveType) {
        FqName fqNameM127854c = StandardNames.f160701A.m127854c(primitiveType.f160685e);
        Intrinsics.checkNotNullExpressionValue(fqNameM127854c, "child(...)");
        return fqNameM127854c;
    }

    /* renamed from: s */
    public static final FqName m124601s(PrimitiveType primitiveType) {
        FqName fqNameM127854c = StandardNames.f160701A.m127854c(primitiveType.f160684d);
        Intrinsics.checkNotNullExpressionValue(fqNameM127854c, "child(...)");
        return fqNameM127854c;
    }

    public static PrimitiveType valueOf(String str) {
        return (PrimitiveType) Enum.valueOf(PrimitiveType.class, str);
    }

    public static PrimitiveType[] values() {
        return (PrimitiveType[]) f160682r.clone();
    }

    @NotNull
    /* renamed from: m */
    public final FqName m124602m() {
        return (FqName) this.f160687g.getValue();
    }

    @NotNull
    /* renamed from: p */
    public final Name m124603p() {
        return this.f160685e;
    }

    @NotNull
    /* renamed from: q */
    public final FqName m124604q() {
        return (FqName) this.f160686f.getValue();
    }

    @NotNull
    /* renamed from: r */
    public final Name m124605r() {
        return this.f160684d;
    }
}
