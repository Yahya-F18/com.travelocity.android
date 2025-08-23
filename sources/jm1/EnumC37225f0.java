package jm1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutContextProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ljm1/f0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.f0 */
/* loaded from: classes18.dex */
public final class EnumC37225f0 {

    /* renamed from: d */
    public static final EnumC37225f0 f143073d = new EnumC37225f0("PRODUCTION", 0);

    /* renamed from: e */
    public static final EnumC37225f0 f143074e = new EnumC37225f0("INTEGRATION", 1);

    /* renamed from: f */
    public static final EnumC37225f0 f143075f = new EnumC37225f0("STAGE", 2);

    /* renamed from: g */
    public static final EnumC37225f0 f143076g = new EnumC37225f0("DEV", 3);

    /* renamed from: h */
    public static final EnumC37225f0 f143077h = new EnumC37225f0("PUBLIC_INTEGRATION", 4);

    /* renamed from: i */
    public static final EnumC37225f0 f143078i = new EnumC37225f0("TRUNK", 5);

    /* renamed from: j */
    public static final EnumC37225f0 f143079j = new EnumC37225f0("CUSTOM_SERVER", 6);

    /* renamed from: k */
    public static final EnumC37225f0 f143080k = new EnumC37225f0("LOCAL_SPINNER", 7);

    /* renamed from: l */
    public static final EnumC37225f0 f143081l = new EnumC37225f0("FAKE_MODE", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC37225f0[] f143082m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f143083n;

    static {
        EnumC37225f0[] enumC37225f0ArrM111377a = m111377a();
        f143082m = enumC37225f0ArrM111377a;
        f143083n = EnumEntriesKt.m123683a(enumC37225f0ArrM111377a);
    }

    public EnumC37225f0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37225f0[] m111377a() {
        return new EnumC37225f0[]{f143073d, f143074e, f143075f, f143076g, f143077h, f143078i, f143079j, f143080k, f143081l};
    }

    public static EnumC37225f0 valueOf(String str) {
        return (EnumC37225f0) Enum.valueOf(EnumC37225f0.class, str);
    }

    public static EnumC37225f0[] values() {
        return (EnumC37225f0[]) f143082m.clone();
    }
}
