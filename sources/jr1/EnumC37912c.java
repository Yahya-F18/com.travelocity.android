package jr1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LatLongUtils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Ljr1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jr1.c */
/* loaded from: classes18.dex */
public final class EnumC37912c {

    /* renamed from: d */
    public static final EnumC37912c f145747d = new EnumC37912c("NW", 0);

    /* renamed from: e */
    public static final EnumC37912c f145748e = new EnumC37912c("NE", 1);

    /* renamed from: f */
    public static final EnumC37912c f145749f = new EnumC37912c("SE", 2);

    /* renamed from: g */
    public static final EnumC37912c f145750g = new EnumC37912c("SW", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC37912c[] f145751h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f145752i;

    static {
        EnumC37912c[] enumC37912cArrM113593a = m113593a();
        f145751h = enumC37912cArrM113593a;
        f145752i = EnumEntriesKt.m123683a(enumC37912cArrM113593a);
    }

    public EnumC37912c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37912c[] m113593a() {
        return new EnumC37912c[]{f145747d, f145748e, f145749f, f145750g};
    }

    public static EnumC37912c valueOf(String str) {
        return (EnumC37912c) Enum.valueOf(EnumC37912c.class, str);
    }

    public static EnumC37912c[] values() {
        return (EnumC37912c[]) f145751h.clone();
    }
}
