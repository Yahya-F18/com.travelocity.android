package aj2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OffersInquiryFormNavigation.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Laj2/r1;", "", "<init>", "(Ljava/lang/String;I)V", "", "b", "()Ljava/lang/String;", "d", "e", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aj2.r1 */
/* loaded from: classes2.dex */
public final class EnumC1108r1 {

    /* renamed from: d */
    public static final EnumC1108r1 f5776d = new EnumC1108r1("InquiryForm", 0);

    /* renamed from: e */
    public static final EnumC1108r1 f5777e = new EnumC1108r1("InquiryFormConfirmation", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC1108r1[] f5778f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f5779g;

    static {
        EnumC1108r1[] enumC1108r1ArrM3620a = m3620a();
        f5778f = enumC1108r1ArrM3620a;
        f5779g = EnumEntriesKt.m123683a(enumC1108r1ArrM3620a);
    }

    public EnumC1108r1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC1108r1[] m3620a() {
        return new EnumC1108r1[]{f5776d, f5777e};
    }

    public static EnumC1108r1 valueOf(String str) {
        return (EnumC1108r1) Enum.valueOf(EnumC1108r1.class, str);
    }

    public static EnumC1108r1[] values() {
        return (EnumC1108r1[]) f5778f.clone();
    }

    @NotNull
    /* renamed from: b */
    public final String m3621b() {
        return name();
    }
}
