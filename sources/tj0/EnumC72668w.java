package tj0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RumTrackable.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Ltj0/w;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.w */
/* loaded from: classes17.dex */
public final class EnumC72668w {

    /* renamed from: d */
    public static final EnumC72668w f293456d = new EnumC72668w("PAGE_START", 0);

    /* renamed from: e */
    public static final EnumC72668w f293457e = new EnumC72668w("FIRST_LAYOUT_RENDERED", 1);

    /* renamed from: f */
    public static final EnumC72668w f293458f = new EnumC72668w("COMPONENT_START", 2);

    /* renamed from: g */
    public static final EnumC72668w f293459g = new EnumC72668w("COMPONENT_READY_FOR_INTERACTION", 3);

    /* renamed from: h */
    public static final EnumC72668w f293460h = new EnumC72668w("PAGE_BACKGROUND", 4);

    /* renamed from: i */
    public static final EnumC72668w f293461i = new EnumC72668w("PAGE_UNLOAD", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC72668w[] f293462j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f293463k;

    static {
        EnumC72668w[] enumC72668wArrM228915a = m228915a();
        f293462j = enumC72668wArrM228915a;
        f293463k = EnumEntriesKt.m123683a(enumC72668wArrM228915a);
    }

    public EnumC72668w(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC72668w[] m228915a() {
        return new EnumC72668w[]{f293456d, f293457e, f293458f, f293459g, f293460h, f293461i};
    }

    public static EnumC72668w valueOf(String str) {
        return (EnumC72668w) Enum.valueOf(EnumC72668w.class, str);
    }

    public static EnumC72668w[] values() {
        return (EnumC72668w[]) f293462j.clone();
    }
}
