package nl2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ToggleDialogOption.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lnl2/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nl2.e */
/* loaded from: classes2.dex */
public final class EnumC55412e {

    /* renamed from: d */
    public static final EnumC55412e f219445d = new EnumC55412e("EXISTING_DIALOG", 0);

    /* renamed from: e */
    public static final EnumC55412e f219446e = new EnumC55412e("NOTIFICATION_PERMISSION_DIALOG", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC55412e[] f219447f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f219448g;

    static {
        EnumC55412e[] enumC55412eArrM172589a = m172589a();
        f219447f = enumC55412eArrM172589a;
        f219448g = EnumEntriesKt.m123683a(enumC55412eArrM172589a);
    }

    public EnumC55412e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC55412e[] m172589a() {
        return new EnumC55412e[]{f219445d, f219446e};
    }

    public static EnumC55412e valueOf(String str) {
        return (EnumC55412e) Enum.valueOf(EnumC55412e.class, str);
    }

    public static EnumC55412e[] values() {
        return (EnumC55412e[]) f219447f.clone();
    }
}
