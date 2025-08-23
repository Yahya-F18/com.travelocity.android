package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: typeQualifiers.kt */
/* loaded from: classes11.dex */
public final class MutabilityQualifier {

    /* renamed from: d */
    public static final MutabilityQualifier f161896d = new MutabilityQualifier("READ_ONLY", 0);

    /* renamed from: e */
    public static final MutabilityQualifier f161897e = new MutabilityQualifier("MUTABLE", 1);

    /* renamed from: f */
    public static final /* synthetic */ MutabilityQualifier[] f161898f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f161899g;

    static {
        MutabilityQualifier[] mutabilityQualifierArrM126117a = m126117a();
        f161898f = mutabilityQualifierArrM126117a;
        f161899g = EnumEntriesKt.m123683a(mutabilityQualifierArrM126117a);
    }

    public MutabilityQualifier(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ MutabilityQualifier[] m126117a() {
        return new MutabilityQualifier[]{f161896d, f161897e};
    }

    public static MutabilityQualifier valueOf(String str) {
        return (MutabilityQualifier) Enum.valueOf(MutabilityQualifier.class, str);
    }

    public static MutabilityQualifier[] values() {
        return (MutabilityQualifier[]) f161898f.clone();
    }
}
