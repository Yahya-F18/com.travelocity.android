package mh3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CarsDeepLinkParamUtils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lmh3/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mh3.d */
/* loaded from: classes7.dex */
public final class EnumC52266d {

    /* renamed from: d */
    public static final EnumC52266d f209234d = new EnumC52266d("PICK_UP", 0);

    /* renamed from: e */
    public static final EnumC52266d f209235e = new EnumC52266d("DROP_OFF", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC52266d[] f209236f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f209237g;

    static {
        EnumC52266d[] enumC52266dArrM164378a = m164378a();
        f209236f = enumC52266dArrM164378a;
        f209237g = EnumEntriesKt.m123683a(enumC52266dArrM164378a);
    }

    public EnumC52266d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC52266d[] m164378a() {
        return new EnumC52266d[]{f209234d, f209235e};
    }

    public static EnumC52266d valueOf(String str) {
        return (EnumC52266d) Enum.valueOf(EnumC52266d.class, str);
    }

    public static EnumC52266d[] values() {
        return (EnumC52266d[]) f209236f.clone();
    }
}
