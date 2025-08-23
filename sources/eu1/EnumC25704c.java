package eu1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FocusTarget.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Leu1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eu1.c */
/* loaded from: classes18.dex */
public final class EnumC25704c {

    /* renamed from: d */
    public static final EnumC25704c f92925d = new EnumC25704c("PHONE_NUMBER", 0);

    /* renamed from: e */
    public static final EnumC25704c f92926e = new EnumC25704c("SSN_LAST_FOUR", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC25704c[] f92927f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f92928g;

    static {
        EnumC25704c[] enumC25704cArrM76330a = m76330a();
        f92927f = enumC25704cArrM76330a;
        f92928g = EnumEntriesKt.m123683a(enumC25704cArrM76330a);
    }

    public EnumC25704c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC25704c[] m76330a() {
        return new EnumC25704c[]{f92925d, f92926e};
    }

    public static EnumC25704c valueOf(String str) {
        return (EnumC25704c) Enum.valueOf(EnumC25704c.class, str);
    }

    public static EnumC25704c[] values() {
        return (EnumC25704c[]) f92927f.clone();
    }
}
