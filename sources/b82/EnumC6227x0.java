package b82;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ToolBarProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lb82/x0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.x0 */
/* loaded from: classes19.dex */
public final class EnumC6227x0 {

    /* renamed from: d */
    public static final EnumC6227x0 f32427d = new EnumC6227x0("CLOSE", 0);

    /* renamed from: e */
    public static final EnumC6227x0 f32428e = new EnumC6227x0("BACK", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC6227x0[] f32429f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f32430g;

    static {
        EnumC6227x0[] enumC6227x0ArrM27443a = m27443a();
        f32429f = enumC6227x0ArrM27443a;
        f32430g = EnumEntriesKt.m123683a(enumC6227x0ArrM27443a);
    }

    public EnumC6227x0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6227x0[] m27443a() {
        return new EnumC6227x0[]{f32427d, f32428e};
    }

    public static EnumC6227x0 valueOf(String str) {
        return (EnumC6227x0) Enum.valueOf(EnumC6227x0.class, str);
    }

    public static EnumC6227x0[] values() {
        return (EnumC6227x0[]) f32429f.clone();
    }
}
