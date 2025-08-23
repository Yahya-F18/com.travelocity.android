package kotlin.reflect.jvm.internal.impl.types.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TypeSystemContext.kt */
/* loaded from: classes11.dex */
public final class TypeVariance {

    /* renamed from: e */
    public static final TypeVariance f164054e = new TypeVariance("IN", 0, "in");

    /* renamed from: f */
    public static final TypeVariance f164055f = new TypeVariance("OUT", 1, "out");

    /* renamed from: g */
    public static final TypeVariance f164056g = new TypeVariance("INV", 2, "");

    /* renamed from: h */
    public static final /* synthetic */ TypeVariance[] f164057h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f164058i;

    /* renamed from: d */
    @NotNull
    public final String f164059d;

    static {
        TypeVariance[] typeVarianceArrM129921a = m129921a();
        f164057h = typeVarianceArrM129921a;
        f164058i = EnumEntriesKt.m123683a(typeVarianceArrM129921a);
    }

    public TypeVariance(String str, int i14, String str2) {
        this.f164059d = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ TypeVariance[] m129921a() {
        return new TypeVariance[]{f164054e, f164055f, f164056g};
    }

    public static TypeVariance valueOf(String str) {
        return (TypeVariance) Enum.valueOf(TypeVariance.class, str);
    }

    public static TypeVariance[] values() {
        return (TypeVariance[]) f164057h.clone();
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.f164059d;
    }
}
