package jh1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LXCarouselType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ljh1/j;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jh1.j */
/* loaded from: classes18.dex */
public final class EnumC36643j {

    /* renamed from: d */
    public static final EnumC36643j f140746d = new EnumC36643j("PDP", 0);

    /* renamed from: e */
    public static final EnumC36643j f140747e = new EnumC36643j("UDP", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC36643j[] f140748f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f140749g;

    static {
        EnumC36643j[] enumC36643jArrM109524a = m109524a();
        f140748f = enumC36643jArrM109524a;
        f140749g = EnumEntriesKt.m123683a(enumC36643jArrM109524a);
    }

    public EnumC36643j(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC36643j[] m109524a() {
        return new EnumC36643j[]{f140746d, f140747e};
    }

    public static EnumC36643j valueOf(String str) {
        return (EnumC36643j) Enum.valueOf(EnumC36643j.class, str);
    }

    public static EnumC36643j[] values() {
        return (EnumC36643j[]) f140748f.clone();
    }
}
