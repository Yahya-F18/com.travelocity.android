package vb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSNotificationStyle.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lvb3/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vb3.g */
/* loaded from: classes7.dex */
public final class EnumC77613g {

    /* renamed from: d */
    public static final EnumC77613g f316531d = new EnumC77613g("INLINE", 0);

    /* renamed from: e */
    public static final EnumC77613g f316532e = new EnumC77613g("FLOAT_OVER_TEXT", 1);

    /* renamed from: f */
    public static final EnumC77613g f316533f = new EnumC77613g("FLOAT_OVER_ICON", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC77613g[] f316534g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f316535h;

    static {
        EnumC77613g[] enumC77613gArrM243487a = m243487a();
        f316534g = enumC77613gArrM243487a;
        f316535h = EnumEntriesKt.m123683a(enumC77613gArrM243487a);
    }

    public EnumC77613g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77613g[] m243487a() {
        return new EnumC77613g[]{f316531d, f316532e, f316533f};
    }

    public static EnumC77613g valueOf(String str) {
        return (EnumC77613g) Enum.valueOf(EnumC77613g.class, str);
    }

    public static EnumC77613g[] values() {
        return (EnumC77613g[]) f316534g.clone();
    }
}
