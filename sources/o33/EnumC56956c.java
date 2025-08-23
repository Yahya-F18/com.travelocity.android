package o33;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGImageSlimCardState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lo33/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o33.c */
/* loaded from: classes3.dex */
public final class EnumC56956c {

    /* renamed from: d */
    public static final EnumC56956c f225616d = new EnumC56956c("SELECTED", 0);

    /* renamed from: e */
    public static final EnumC56956c f225617e = new EnumC56956c("UNSELECTED", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC56956c[] f225618f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f225619g;

    static {
        EnumC56956c[] enumC56956cArrM177588a = m177588a();
        f225618f = enumC56956cArrM177588a;
        f225619g = EnumEntriesKt.m123683a(enumC56956cArrM177588a);
    }

    public EnumC56956c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC56956c[] m177588a() {
        return new EnumC56956c[]{f225616d, f225617e};
    }

    public static EnumC56956c valueOf(String str) {
        return (EnumC56956c) Enum.valueOf(EnumC56956c.class, str);
    }

    public static EnumC56956c[] values() {
        return (EnumC56956c[]) f225618f.clone();
    }
}
