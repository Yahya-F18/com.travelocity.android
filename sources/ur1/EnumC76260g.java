package ur1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CommunicationCenterModuleScreenComponents.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lur1/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ur1.g */
/* loaded from: classes18.dex */
public final class EnumC76260g {

    /* renamed from: d */
    public static final EnumC76260g f309387d = new EnumC76260g("VRBO_INBOX_MESSAGES_LIST", 0);

    /* renamed from: e */
    public static final EnumC76260g f309388e = new EnumC76260g("VRBO_CONVERSATION_DETAIL_TOP_BAR", 1);

    /* renamed from: f */
    public static final EnumC76260g f309389f = new EnumC76260g("VRBO_CONVERSATION_DETAIL_MESSAGES_LIST", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC76260g[] f309390g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f309391h;

    static {
        EnumC76260g[] enumC76260gArrM238926a = m238926a();
        f309390g = enumC76260gArrM238926a;
        f309391h = EnumEntriesKt.m123683a(enumC76260gArrM238926a);
    }

    public EnumC76260g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC76260g[] m238926a() {
        return new EnumC76260g[]{f309387d, f309388e, f309389f};
    }

    public static EnumC76260g valueOf(String str) {
        return (EnumC76260g) Enum.valueOf(EnumC76260g.class, str);
    }

    public static EnumC76260g[] values() {
        return (EnumC76260g[]) f309390g.clone();
    }
}
