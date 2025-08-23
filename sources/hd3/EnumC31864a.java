package hd3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSStepInputAttributes.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lhd3/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: hd3.a */
/* loaded from: classes7.dex */
public final class EnumC31864a {

    /* renamed from: d */
    public static final EnumC31864a f119786d = new EnumC31864a("INCREMENT", 0);

    /* renamed from: e */
    public static final EnumC31864a f119787e = new EnumC31864a("DECREMENT", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC31864a[] f119788f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f119789g;

    static {
        EnumC31864a[] enumC31864aArrM94546a = m94546a();
        f119788f = enumC31864aArrM94546a;
        f119789g = EnumEntriesKt.m123683a(enumC31864aArrM94546a);
    }

    public EnumC31864a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC31864a[] m94546a() {
        return new EnumC31864a[]{f119786d, f119787e};
    }

    public static EnumC31864a valueOf(String str) {
        return (EnumC31864a) Enum.valueOf(EnumC31864a.class, str);
    }

    public static EnumC31864a[] values() {
        return (EnumC31864a[]) f119788f.clone();
    }
}
