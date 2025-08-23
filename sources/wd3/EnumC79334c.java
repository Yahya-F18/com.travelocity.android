package wd3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckboxCustomPosition.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lwd3/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "flights-shopping_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wd3.c */
/* loaded from: classes8.dex */
public final class EnumC79334c {

    /* renamed from: d */
    public static final EnumC79334c f327088d = new EnumC79334c("LEADING", 0);

    /* renamed from: e */
    public static final EnumC79334c f327089e = new EnumC79334c("TRAILING", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC79334c[] f327090f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f327091g;

    static {
        EnumC79334c[] enumC79334cArrM250078a = m250078a();
        f327090f = enumC79334cArrM250078a;
        f327091g = EnumEntriesKt.m123683a(enumC79334cArrM250078a);
    }

    public EnumC79334c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC79334c[] m250078a() {
        return new EnumC79334c[]{f327088d, f327089e};
    }

    public static EnumC79334c valueOf(String str) {
        return (EnumC79334c) Enum.valueOf(EnumC79334c.class, str);
    }

    public static EnumC79334c[] values() {
        return (EnumC79334c[]) f327090f.clone();
    }
}
