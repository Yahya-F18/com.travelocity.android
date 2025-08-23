package tb2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LodgingMessagingCardData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ltb2/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tb2.d */
/* loaded from: classes19.dex */
public final class EnumC72060d {

    /* renamed from: d */
    public static final EnumC72060d f288887d = new EnumC72060d("LINK", 0);

    /* renamed from: e */
    public static final EnumC72060d f288888e = new EnumC72060d("BUTTON", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC72060d[] f288889f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f288890g;

    static {
        EnumC72060d[] enumC72060dArrM224875a = m224875a();
        f288889f = enumC72060dArrM224875a;
        f288890g = EnumEntriesKt.m123683a(enumC72060dArrM224875a);
    }

    public EnumC72060d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC72060d[] m224875a() {
        return new EnumC72060d[]{f288887d, f288888e};
    }

    public static EnumC72060d valueOf(String str) {
        return (EnumC72060d) Enum.valueOf(EnumC72060d.class, str);
    }

    public static EnumC72060d[] values() {
        return (EnumC72060d[]) f288889f.clone();
    }
}
