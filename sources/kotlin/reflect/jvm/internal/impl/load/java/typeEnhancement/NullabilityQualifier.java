package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: typeQualifiers.kt */
/* loaded from: classes11.dex */
public final class NullabilityQualifier {

    /* renamed from: d */
    public static final NullabilityQualifier f161901d = new NullabilityQualifier("FORCE_FLEXIBILITY", 0);

    /* renamed from: e */
    public static final NullabilityQualifier f161902e = new NullabilityQualifier("NULLABLE", 1);

    /* renamed from: f */
    public static final NullabilityQualifier f161903f = new NullabilityQualifier("NOT_NULL", 2);

    /* renamed from: g */
    public static final /* synthetic */ NullabilityQualifier[] f161904g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f161905h;

    static {
        NullabilityQualifier[] nullabilityQualifierArrM126128a = m126128a();
        f161904g = nullabilityQualifierArrM126128a;
        f161905h = EnumEntriesKt.m123683a(nullabilityQualifierArrM126128a);
    }

    public NullabilityQualifier(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ NullabilityQualifier[] m126128a() {
        return new NullabilityQualifier[]{f161901d, f161902e, f161903f};
    }

    public static NullabilityQualifier valueOf(String str) {
        return (NullabilityQualifier) Enum.valueOf(NullabilityQualifier.class, str);
    }

    public static NullabilityQualifier[] values() {
        return (NullabilityQualifier[]) f161904g.clone();
    }
}
