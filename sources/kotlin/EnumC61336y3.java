package kotlin;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TravelerProfileAvatarFormData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lpw1/y3;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw1.y3 */
/* loaded from: classes18.dex */
public final class EnumC61336y3 {

    /* renamed from: d */
    public static final EnumC61336y3 f243914d = new EnumC61336y3("ADD_IMAGE", 0);

    /* renamed from: e */
    public static final EnumC61336y3 f243915e = new EnumC61336y3("CHANGE_IMAGE", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC61336y3[] f243916f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f243917g;

    static {
        EnumC61336y3[] enumC61336y3ArrM191582a = m191582a();
        f243916f = enumC61336y3ArrM191582a;
        f243917g = EnumEntriesKt.m123683a(enumC61336y3ArrM191582a);
    }

    public EnumC61336y3(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC61336y3[] m191582a() {
        return new EnumC61336y3[]{f243914d, f243915e};
    }

    public static EnumC61336y3 valueOf(String str) {
        return (EnumC61336y3) Enum.valueOf(EnumC61336y3.class, str);
    }

    public static EnumC61336y3[] values() {
        return (EnumC61336y3[]) f243916f.clone();
    }
}
