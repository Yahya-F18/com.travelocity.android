package t03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ULUserSession.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lt03/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t03.d */
/* loaded from: classes3.dex */
public final class EnumC71302d {

    /* renamed from: d */
    public static final EnumC71302d f285689d = new EnumC71302d("ONE_KEY_ONBOARDING", 0);

    /* renamed from: e */
    public static final EnumC71302d f285690e = new EnumC71302d("ORIGIN", 1);

    /* renamed from: f */
    public static final EnumC71302d f285691f = new EnumC71302d("ADD_PHONE", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC71302d[] f285692g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f285693h;

    static {
        EnumC71302d[] enumC71302dArrM222988a = m222988a();
        f285692g = enumC71302dArrM222988a;
        f285693h = EnumEntriesKt.m123683a(enumC71302dArrM222988a);
    }

    public EnumC71302d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC71302d[] m222988a() {
        return new EnumC71302d[]{f285689d, f285690e, f285691f};
    }

    public static EnumC71302d valueOf(String str) {
        return (EnumC71302d) Enum.valueOf(EnumC71302d.class, str);
    }

    public static EnumC71302d[] values() {
        return (EnumC71302d[]) f285692g.clone();
    }
}
