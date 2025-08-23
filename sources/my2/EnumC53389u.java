package my2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CoachMark.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lmy2/u;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: my2.u */
/* loaded from: classes2.dex */
public final class EnumC53389u {

    /* renamed from: d */
    public static final EnumC53389u f214025d = new EnumC53389u("TOP_LEFT", 0);

    /* renamed from: e */
    public static final EnumC53389u f214026e = new EnumC53389u("TOP_RIGHT", 1);

    /* renamed from: f */
    public static final EnumC53389u f214027f = new EnumC53389u("BOTTOM_LEFT", 2);

    /* renamed from: g */
    public static final EnumC53389u f214028g = new EnumC53389u("BOTTOM_RIGHT", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC53389u[] f214029h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f214030i;

    static {
        EnumC53389u[] enumC53389uArrM167313a = m167313a();
        f214029h = enumC53389uArrM167313a;
        f214030i = EnumEntriesKt.m123683a(enumC53389uArrM167313a);
    }

    public EnumC53389u(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC53389u[] m167313a() {
        return new EnumC53389u[]{f214025d, f214026e, f214027f, f214028g};
    }

    public static EnumC53389u valueOf(String str) {
        return (EnumC53389u) Enum.valueOf(EnumC53389u.class, str);
    }

    public static EnumC53389u[] values() {
        return (EnumC53389u[]) f214029h.clone();
    }
}
