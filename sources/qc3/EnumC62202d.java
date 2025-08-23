package qc3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSImageAttributes.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lqc3/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: qc3.d */
/* loaded from: classes7.dex */
public final class EnumC62202d {

    /* renamed from: d */
    public static final EnumC62202d f247593d = new EnumC62202d("ALL", 0);

    /* renamed from: e */
    public static final EnumC62202d f247594e = new EnumC62202d("BOTTOM", 1);

    /* renamed from: f */
    public static final EnumC62202d f247595f = new EnumC62202d("BOTTOM_LEFT", 2);

    /* renamed from: g */
    public static final EnumC62202d f247596g = new EnumC62202d("BOTTOM_RIGHT", 3);

    /* renamed from: h */
    public static final EnumC62202d f247597h = new EnumC62202d("LEFT", 4);

    /* renamed from: i */
    public static final EnumC62202d f247598i = new EnumC62202d("RIGHT", 5);

    /* renamed from: j */
    public static final EnumC62202d f247599j = new EnumC62202d("TOP", 6);

    /* renamed from: k */
    public static final EnumC62202d f247600k = new EnumC62202d("TOP_LEFT", 7);

    /* renamed from: l */
    public static final EnumC62202d f247601l = new EnumC62202d("TOP_RIGHT", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC62202d[] f247602m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f247603n;

    static {
        EnumC62202d[] enumC62202dArrM193788a = m193788a();
        f247602m = enumC62202dArrM193788a;
        f247603n = EnumEntriesKt.m123683a(enumC62202dArrM193788a);
    }

    public EnumC62202d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC62202d[] m193788a() {
        return new EnumC62202d[]{f247593d, f247594e, f247595f, f247596g, f247597h, f247598i, f247599j, f247600k, f247601l};
    }

    public static EnumC62202d valueOf(String str) {
        return (EnumC62202d) Enum.valueOf(EnumC62202d.class, str);
    }

    public static EnumC62202d[] values() {
        return (EnumC62202d[]) f247602m.clone();
    }
}
