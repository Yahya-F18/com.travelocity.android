package sp1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CoachMarkStateController.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lsp1/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sp1.e */
/* loaded from: classes18.dex */
public final class EnumC69527e {

    /* renamed from: d */
    public static final EnumC69527e f278676d = new EnumC69527e("TopStart", 0);

    /* renamed from: e */
    public static final EnumC69527e f278677e = new EnumC69527e("BottomStart", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC69527e[] f278678f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f278679g;

    static {
        EnumC69527e[] enumC69527eArrM217149a = m217149a();
        f278678f = enumC69527eArrM217149a;
        f278679g = EnumEntriesKt.m123683a(enumC69527eArrM217149a);
    }

    public EnumC69527e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC69527e[] m217149a() {
        return new EnumC69527e[]{f278676d, f278677e};
    }

    public static EnumC69527e valueOf(String str) {
        return (EnumC69527e) Enum.valueOf(EnumC69527e.class, str);
    }

    public static EnumC69527e[] values() {
        return (EnumC69527e[]) f278678f.clone();
    }
}
