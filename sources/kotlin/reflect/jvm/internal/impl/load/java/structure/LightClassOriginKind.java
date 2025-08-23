package kotlin.reflect.jvm.internal.impl.load.java.structure;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: javaElements.kt */
/* loaded from: classes11.dex */
public final class LightClassOriginKind {

    /* renamed from: d */
    public static final LightClassOriginKind f161877d = new LightClassOriginKind("SOURCE", 0);

    /* renamed from: e */
    public static final LightClassOriginKind f161878e = new LightClassOriginKind("BINARY", 1);

    /* renamed from: f */
    public static final /* synthetic */ LightClassOriginKind[] f161879f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f161880g;

    static {
        LightClassOriginKind[] lightClassOriginKindArrM126078a = m126078a();
        f161879f = lightClassOriginKindArrM126078a;
        f161880g = EnumEntriesKt.m123683a(lightClassOriginKindArrM126078a);
    }

    public LightClassOriginKind(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ LightClassOriginKind[] m126078a() {
        return new LightClassOriginKind[]{f161877d, f161878e};
    }

    public static LightClassOriginKind valueOf(String str) {
        return (LightClassOriginKind) Enum.valueOf(LightClassOriginKind.class, str);
    }

    public static LightClassOriginKind[] values() {
        return (LightClassOriginKind[]) f161879f.clone();
    }
}
