package sa3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSFlexBox.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lsa3/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sa3.d */
/* loaded from: classes7.dex */
public final class EnumC68131d {

    /* renamed from: d */
    public static final EnumC68131d f272525d = new EnumC68131d("Horizontal", 0);

    /* renamed from: e */
    public static final EnumC68131d f272526e = new EnumC68131d("Vertical", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC68131d[] f272527f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f272528g;

    static {
        EnumC68131d[] enumC68131dArrM213830a = m213830a();
        f272527f = enumC68131dArrM213830a;
        f272528g = EnumEntriesKt.m123683a(enumC68131dArrM213830a);
    }

    public EnumC68131d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68131d[] m213830a() {
        return new EnumC68131d[]{f272525d, f272526e};
    }

    public static EnumC68131d valueOf(String str) {
        return (EnumC68131d) Enum.valueOf(EnumC68131d.class, str);
    }

    public static EnumC68131d[] values() {
        return (EnumC68131d[]) f272527f.clone();
    }
}
