package vc3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSMapPinLabelAlignment.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lvc3/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vc3.b */
/* loaded from: classes7.dex */
public final class EnumC77645b {

    /* renamed from: d */
    public static final EnumC77645b f316707d = new EnumC77645b("LEADING", 0);

    /* renamed from: e */
    public static final EnumC77645b f316708e = new EnumC77645b("TRAILING", 1);

    /* renamed from: f */
    public static final EnumC77645b f316709f = new EnumC77645b("TOP", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC77645b[] f316710g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f316711h;

    static {
        EnumC77645b[] enumC77645bArrM243576a = m243576a();
        f316710g = enumC77645bArrM243576a;
        f316711h = EnumEntriesKt.m123683a(enumC77645bArrM243576a);
    }

    public EnumC77645b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77645b[] m243576a() {
        return new EnumC77645b[]{f316707d, f316708e, f316709f};
    }

    public static EnumC77645b valueOf(String str) {
        return (EnumC77645b) Enum.valueOf(EnumC77645b.class, str);
    }

    public static EnumC77645b[] values() {
        return (EnumC77645b[]) f316710g.clone();
    }
}
