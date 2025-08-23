package hy2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RomieTracking.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lhy2/q2;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hy2.q2 */
/* loaded from: classes2.dex */
public final class EnumC33355q2 {

    /* renamed from: d */
    public static final EnumC33355q2 f125704d = new EnumC33355q2("POP_UP_SHOWN", 0);

    /* renamed from: e */
    public static final EnumC33355q2 f125705e = new EnumC33355q2("POP_UP_DISMISSED", 1);

    /* renamed from: f */
    public static final EnumC33355q2 f125706f = new EnumC33355q2("YES_BUTTON_CLICKED", 2);

    /* renamed from: g */
    public static final EnumC33355q2 f125707g = new EnumC33355q2("NO_BUTTON_CLICKED", 3);

    /* renamed from: h */
    public static final EnumC33355q2 f125708h = new EnumC33355q2("SUBMIT_BUTTON_CLICKED", 4);

    /* renamed from: i */
    public static final EnumC33355q2 f125709i = new EnumC33355q2("VIEW_TRIPS_TOAST_CLICKED", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC33355q2[] f125710j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f125711k;

    static {
        EnumC33355q2[] enumC33355q2ArrM98725a = m98725a();
        f125710j = enumC33355q2ArrM98725a;
        f125711k = EnumEntriesKt.m123683a(enumC33355q2ArrM98725a);
    }

    public EnumC33355q2(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC33355q2[] m98725a() {
        return new EnumC33355q2[]{f125704d, f125705e, f125706f, f125707g, f125708h, f125709i};
    }

    public static EnumC33355q2 valueOf(String str) {
        return (EnumC33355q2) Enum.valueOf(EnumC33355q2.class, str);
    }

    public static EnumC33355q2[] values() {
        return (EnumC33355q2[]) f125710j.clone();
    }
}
