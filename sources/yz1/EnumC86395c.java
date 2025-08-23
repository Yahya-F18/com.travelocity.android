package yz1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DiscoveryBadgeType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lyz1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yz1.c */
/* loaded from: classes19.dex */
public final class EnumC86395c {

    /* renamed from: d */
    public static final EnumC86395c f356559d = new EnumC86395c("HEADING", 0);

    /* renamed from: e */
    public static final EnumC86395c f356560e = new EnumC86395c("PRICE", 1);

    /* renamed from: f */
    public static final EnumC86395c f356561f = new EnumC86395c("DEMAND_SURGE", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC86395c[] f356562g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f356563h;

    static {
        EnumC86395c[] enumC86395cArrM271120a = m271120a();
        f356562g = enumC86395cArrM271120a;
        f356563h = EnumEntriesKt.m123683a(enumC86395cArrM271120a);
    }

    public EnumC86395c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC86395c[] m271120a() {
        return new EnumC86395c[]{f356559d, f356560e, f356561f};
    }

    public static EnumC86395c valueOf(String str) {
        return (EnumC86395c) Enum.valueOf(EnumC86395c.class, str);
    }

    public static EnumC86395c[] values() {
        return (EnumC86395c[]) f356562g.clone();
    }
}
