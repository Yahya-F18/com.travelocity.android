package x31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GeometryTypeName.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lx31/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x31.c */
/* loaded from: classes16.dex */
public final class EnumC81537c {

    /* renamed from: d */
    @InterfaceC55851c("Point")
    public static final EnumC81537c f337062d = new EnumC81537c("Point", 0);

    /* renamed from: e */
    @InterfaceC55851c("MultiPoint")
    public static final EnumC81537c f337063e = new EnumC81537c("MultiPoint", 1);

    /* renamed from: f */
    @InterfaceC55851c("LineString")
    public static final EnumC81537c f337064f = new EnumC81537c("LineString", 2);

    /* renamed from: g */
    @InterfaceC55851c("MultiLineString")
    public static final EnumC81537c f337065g = new EnumC81537c("MultiLineString", 3);

    /* renamed from: h */
    @InterfaceC55851c("Polygon")
    public static final EnumC81537c f337066h = new EnumC81537c("Polygon", 4);

    /* renamed from: i */
    @InterfaceC55851c("MultiPolygon")
    public static final EnumC81537c f337067i = new EnumC81537c("MultiPolygon", 5);

    /* renamed from: j */
    @InterfaceC55851c("Triangle")
    public static final EnumC81537c f337068j = new EnumC81537c("Triangle", 6);

    /* renamed from: k */
    @InterfaceC55851c("PolyhedralSurface")
    public static final EnumC81537c f337069k = new EnumC81537c("PolyhedralSurface", 7);

    /* renamed from: l */
    @InterfaceC55851c("TIN")
    public static final EnumC81537c f337070l = new EnumC81537c("TIN", 8);

    /* renamed from: m */
    @InterfaceC55851c("GeometryCollection")
    public static final EnumC81537c f337071m = new EnumC81537c("GeometryCollection", 9);

    /* renamed from: n */
    public static final /* synthetic */ EnumC81537c[] f337072n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f337073o;

    static {
        EnumC81537c[] enumC81537cArrM258211a = m258211a();
        f337072n = enumC81537cArrM258211a;
        f337073o = EnumEntriesKt.m123683a(enumC81537cArrM258211a);
    }

    public EnumC81537c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81537c[] m258211a() {
        return new EnumC81537c[]{f337062d, f337063e, f337064f, f337065g, f337066h, f337067i, f337068j, f337069k, f337070l, f337071m};
    }

    public static EnumC81537c valueOf(String str) {
        return (EnumC81537c) Enum.valueOf(EnumC81537c.class, str);
    }

    public static EnumC81537c[] values() {
        return (EnumC81537c[]) f337072n.clone();
    }
}
