package nl2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ToggleAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lnl2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nl2.a */
/* loaded from: classes2.dex */
public final class EnumC55408a {

    /* renamed from: d */
    public static final EnumC55408a f219433d = new EnumC55408a("TOGGLE_ON", 0);

    /* renamed from: e */
    public static final EnumC55408a f219434e = new EnumC55408a("TOGGLE_OFF", 1);

    /* renamed from: f */
    public static final EnumC55408a f219435f = new EnumC55408a("EMAIL_PUSH_OPT_OUT", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC55408a[] f219436g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f219437h;

    static {
        EnumC55408a[] enumC55408aArrM172533a = m172533a();
        f219436g = enumC55408aArrM172533a;
        f219437h = EnumEntriesKt.m123683a(enumC55408aArrM172533a);
    }

    public EnumC55408a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC55408a[] m172533a() {
        return new EnumC55408a[]{f219433d, f219434e, f219435f};
    }

    public static EnumC55408a valueOf(String str) {
        return (EnumC55408a) Enum.valueOf(EnumC55408a.class, str);
    }

    public static EnumC55408a[] values() {
        return (EnumC55408a[]) f219436g.clone();
    }
}
