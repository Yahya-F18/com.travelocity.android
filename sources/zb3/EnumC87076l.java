package zb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSMonthHeaderAttributes.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lzb3/l;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zb3.l */
/* loaded from: classes7.dex */
public final class EnumC87076l {

    /* renamed from: d */
    public static final EnumC87076l f360015d = new EnumC87076l("NARROW", 0);

    /* renamed from: e */
    public static final EnumC87076l f360016e = new EnumC87076l("SHORT", 1);

    /* renamed from: f */
    public static final EnumC87076l f360017f = new EnumC87076l("LONG", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC87076l[] f360018g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f360019h;

    static {
        EnumC87076l[] enumC87076lArrM273311a = m273311a();
        f360018g = enumC87076lArrM273311a;
        f360019h = EnumEntriesKt.m123683a(enumC87076lArrM273311a);
    }

    public EnumC87076l(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC87076l[] m273311a() {
        return new EnumC87076l[]{f360015d, f360016e, f360017f};
    }

    public static EnumC87076l valueOf(String str) {
        return (EnumC87076l) Enum.valueOf(EnumC87076l.class, str);
    }

    public static EnumC87076l[] values() {
        return (EnumC87076l[]) f360018g.clone();
    }
}
