package qs1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ErrorModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lqs1/k;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.k */
/* loaded from: classes18.dex */
public final class EnumC63002k {

    /* renamed from: d */
    public static final EnumC63002k f251367d = new EnumC63002k(Constants.NO_INTERNET_ERROR_CODE, 0);

    /* renamed from: e */
    public static final EnumC63002k f251368e = new EnumC63002k("NATIVE_ERROR", 1);

    /* renamed from: f */
    public static final EnumC63002k f251369f = new EnumC63002k("SERVER_ERROR", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC63002k[] f251370g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f251371h;

    static {
        EnumC63002k[] enumC63002kArrM196087a = m196087a();
        f251370g = enumC63002kArrM196087a;
        f251371h = EnumEntriesKt.m123683a(enumC63002kArrM196087a);
    }

    public EnumC63002k(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63002k[] m196087a() {
        return new EnumC63002k[]{f251367d, f251368e, f251369f};
    }

    public static EnumC63002k valueOf(String str) {
        return (EnumC63002k) Enum.valueOf(EnumC63002k.class, str);
    }

    public static EnumC63002k[] values() {
        return (EnumC63002k[]) f251370g.clone();
    }
}
