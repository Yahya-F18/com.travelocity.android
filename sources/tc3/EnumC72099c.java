package tc3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSLinkStyle.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ltc3/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: tc3.c */
/* loaded from: classes7.dex */
public final class EnumC72099c {

    /* renamed from: d */
    public static final EnumC72099c f289050d = new EnumC72099c("LINK", 0);

    /* renamed from: e */
    public static final EnumC72099c f289051e = new EnumC72099c("BUTTON", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC72099c[] f289052f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f289053g;

    static {
        EnumC72099c[] enumC72099cArrM224975a = m224975a();
        f289052f = enumC72099cArrM224975a;
        f289053g = EnumEntriesKt.m123683a(enumC72099cArrM224975a);
    }

    public EnumC72099c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC72099c[] m224975a() {
        return new EnumC72099c[]{f289050d, f289051e};
    }

    public static EnumC72099c valueOf(String str) {
        return (EnumC72099c) Enum.valueOf(EnumC72099c.class, str);
    }

    public static EnumC72099c[] values() {
        return (EnumC72099c[]) f289052f.clone();
    }
}
