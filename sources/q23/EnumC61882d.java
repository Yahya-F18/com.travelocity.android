package q23;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGButtonWidth.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lq23/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q23.d */
/* loaded from: classes3.dex */
public final class EnumC61882d {

    /* renamed from: d */
    public static final EnumC61882d f246060d = new EnumC61882d("MATCH_PARENT", 0);

    /* renamed from: e */
    public static final EnumC61882d f246061e = new EnumC61882d("WRAP_CONTENT", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC61882d[] f246062f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f246063g;

    static {
        EnumC61882d[] enumC61882dArrM193061a = m193061a();
        f246062f = enumC61882dArrM193061a;
        f246063g = EnumEntriesKt.m123683a(enumC61882dArrM193061a);
    }

    public EnumC61882d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC61882d[] m193061a() {
        return new EnumC61882d[]{f246060d, f246061e};
    }

    public static EnumC61882d valueOf(String str) {
        return (EnumC61882d) Enum.valueOf(EnumC61882d.class, str);
    }

    public static EnumC61882d[] values() {
        return (EnumC61882d[]) f246062f.clone();
    }
}
