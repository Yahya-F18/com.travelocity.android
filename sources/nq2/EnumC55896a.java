package nq2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchPlayback.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lnq2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nq2.a */
/* loaded from: classes2.dex */
public final class EnumC55896a {

    /* renamed from: d */
    public static final EnumC55896a f221788d = new EnumC55896a("CARD", 0);

    /* renamed from: e */
    public static final EnumC55896a f221789e = new EnumC55896a("ICON", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC55896a[] f221790f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f221791g;

    static {
        EnumC55896a[] enumC55896aArrM174429a = m174429a();
        f221790f = enumC55896aArrM174429a;
        f221791g = EnumEntriesKt.m123683a(enumC55896aArrM174429a);
    }

    public EnumC55896a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC55896a[] m174429a() {
        return new EnumC55896a[]{f221788d, f221789e};
    }

    public static EnumC55896a valueOf(String str) {
        return (EnumC55896a) Enum.valueOf(EnumC55896a.class, str);
    }

    public static EnumC55896a[] values() {
        return (EnumC55896a[]) f221790f.clone();
    }
}
