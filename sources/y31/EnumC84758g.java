package y31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ly31/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y31.g */
/* loaded from: classes16.dex */
public final class EnumC84758g {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC84758g f349116d = new EnumC84758g("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC84758g f349117e = new EnumC84758g("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC84758g f349118f = new EnumC84758g("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC84758g f349119g = new EnumC84758g("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC84758g f349120h = new EnumC84758g("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC84758g f349121i = new EnumC84758g("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC84758g f349122j = new EnumC84758g("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC84758g f349123k = new EnumC84758g("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC84758g f349124l = new EnumC84758g("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC84758g[] f349125m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f349126n;

    static {
        EnumC84758g[] enumC84758gArrM266782a = m266782a();
        f349125m = enumC84758gArrM266782a;
        f349126n = EnumEntriesKt.m123683a(enumC84758gArrM266782a);
    }

    public EnumC84758g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC84758g[] m266782a() {
        return new EnumC84758g[]{f349116d, f349117e, f349118f, f349119g, f349120h, f349121i, f349122j, f349123k, f349124l};
    }

    public static EnumC84758g valueOf(String str) {
        return (EnumC84758g) Enum.valueOf(EnumC84758g.class, str);
    }

    public static EnumC84758g[] values() {
        return (EnumC84758g[]) f349125m.clone();
    }
}
