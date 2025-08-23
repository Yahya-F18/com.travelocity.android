package kotlin.reflect.jvm.internal.impl.types;

import com.google.android.gms.stats.CodePackage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TypeUsage.kt */
/* loaded from: classes11.dex */
public final class TypeUsage {

    /* renamed from: d */
    public static final TypeUsage f163850d = new TypeUsage("SUPERTYPE", 0);

    /* renamed from: e */
    public static final TypeUsage f163851e = new TypeUsage(CodePackage.COMMON, 1);

    /* renamed from: f */
    public static final /* synthetic */ TypeUsage[] f163852f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f163853g;

    static {
        TypeUsage[] typeUsageArrM129698a = m129698a();
        f163852f = typeUsageArrM129698a;
        f163853g = EnumEntriesKt.m123683a(typeUsageArrM129698a);
    }

    public TypeUsage(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ TypeUsage[] m129698a() {
        return new TypeUsage[]{f163850d, f163851e};
    }

    public static TypeUsage valueOf(String str) {
        return (TypeUsage) Enum.valueOf(TypeUsage.class, str);
    }

    public static TypeUsage[] values() {
        return (TypeUsage[]) f163852f.clone();
    }
}
