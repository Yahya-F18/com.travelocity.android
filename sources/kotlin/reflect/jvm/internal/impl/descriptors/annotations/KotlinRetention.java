package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: KotlinRetention.kt */
/* loaded from: classes11.dex */
public final class KotlinRetention {

    /* renamed from: d */
    public static final KotlinRetention f161083d = new KotlinRetention("RUNTIME", 0);

    /* renamed from: e */
    public static final KotlinRetention f161084e = new KotlinRetention("BINARY", 1);

    /* renamed from: f */
    public static final KotlinRetention f161085f = new KotlinRetention("SOURCE", 2);

    /* renamed from: g */
    public static final /* synthetic */ KotlinRetention[] f161086g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f161087h;

    static {
        KotlinRetention[] kotlinRetentionArrM125024a = m125024a();
        f161086g = kotlinRetentionArrM125024a;
        f161087h = EnumEntriesKt.m123683a(kotlinRetentionArrM125024a);
    }

    public KotlinRetention(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ KotlinRetention[] m125024a() {
        return new KotlinRetention[]{f161083d, f161084e, f161085f};
    }

    public static KotlinRetention valueOf(String str) {
        return (KotlinRetention) Enum.valueOf(KotlinRetention.class, str);
    }

    public static KotlinRetention[] values() {
        return (KotlinRetention[]) f161086g.clone();
    }
}
