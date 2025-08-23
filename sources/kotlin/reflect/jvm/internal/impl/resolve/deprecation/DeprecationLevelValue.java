package kotlin.reflect.jvm.internal.impl.resolve.deprecation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DeprecationInfo.kt */
/* loaded from: classes11.dex */
public final class DeprecationLevelValue {

    /* renamed from: d */
    public static final DeprecationLevelValue f163346d = new DeprecationLevelValue("WARNING", 0);

    /* renamed from: e */
    public static final DeprecationLevelValue f163347e = new DeprecationLevelValue("ERROR", 1);

    /* renamed from: f */
    public static final DeprecationLevelValue f163348f = new DeprecationLevelValue("HIDDEN", 2);

    /* renamed from: g */
    public static final /* synthetic */ DeprecationLevelValue[] f163349g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f163350h;

    static {
        DeprecationLevelValue[] deprecationLevelValueArrM128866a = m128866a();
        f163349g = deprecationLevelValueArrM128866a;
        f163350h = EnumEntriesKt.m123683a(deprecationLevelValueArrM128866a);
    }

    public DeprecationLevelValue(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ DeprecationLevelValue[] m128866a() {
        return new DeprecationLevelValue[]{f163346d, f163347e, f163348f};
    }

    public static DeprecationLevelValue valueOf(String str) {
        return (DeprecationLevelValue) Enum.valueOf(DeprecationLevelValue.class, str);
    }

    public static DeprecationLevelValue[] values() {
        return (DeprecationLevelValue[]) f163349g.clone();
    }
}
