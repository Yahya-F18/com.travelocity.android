package nr1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LoyaltySaveYourWayModuleTracking.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lnr1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nr1.c */
/* loaded from: classes18.dex */
public final class EnumC55917c {

    /* renamed from: d */
    public static final EnumC55917c f221886d = new EnumC55917c("SAVE_YOUR_WAY_HOW_IT_WORKS_SELECTED", 0);

    /* renamed from: e */
    public static final EnumC55917c f221887e = new EnumC55917c("SAVE_YOUR_WAY_HOW_IT_WORKS_PRESENTED", 1);

    /* renamed from: f */
    public static final EnumC55917c f221888f = new EnumC55917c("SAVE_YOUR_WAY_HOW_IT_WORKS_CLOSED", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC55917c[] f221889g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f221890h;

    static {
        EnumC55917c[] enumC55917cArrM174479a = m174479a();
        f221889g = enumC55917cArrM174479a;
        f221890h = EnumEntriesKt.m123683a(enumC55917cArrM174479a);
    }

    public EnumC55917c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC55917c[] m174479a() {
        return new EnumC55917c[]{f221886d, f221887e, f221888f};
    }

    public static EnumC55917c valueOf(String str) {
        return (EnumC55917c) Enum.valueOf(EnumC55917c.class, str);
    }

    public static EnumC55917c[] values() {
        return (EnumC55917c[]) f221889g.clone();
    }
}
