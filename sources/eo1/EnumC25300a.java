package eo1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OKCCUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Leo1/a;", "", "<init>", "(Ljava/lang/String;I)V", "", "b", "()Z", "d", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eo1.a */
/* loaded from: classes18.dex */
public final class EnumC25300a {

    /* renamed from: d */
    public static final EnumC25300a f91226d = new EnumC25300a("VARIANT_CHEVRON", 0);

    /* renamed from: e */
    public static final EnumC25300a f91227e = new EnumC25300a("VARIANT_CHEVRON_STM", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC25300a[] f91228f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f91229g;

    static {
        EnumC25300a[] enumC25300aArrM75072a = m75072a();
        f91228f = enumC25300aArrM75072a;
        f91229g = EnumEntriesKt.m123683a(enumC25300aArrM75072a);
    }

    public EnumC25300a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC25300a[] m75072a() {
        return new EnumC25300a[]{f91226d, f91227e};
    }

    public static EnumC25300a valueOf(String str) {
        return (EnumC25300a) Enum.valueOf(EnumC25300a.class, str);
    }

    public static EnumC25300a[] values() {
        return (EnumC25300a[]) f91228f.clone();
    }

    /* renamed from: b */
    public final boolean m75073b() {
        return this == f91227e;
    }
}
