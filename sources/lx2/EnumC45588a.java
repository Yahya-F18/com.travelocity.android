package lx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChatGPTAnalyticsLocation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Llx2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lx2.a */
/* loaded from: classes2.dex */
public final class EnumC45588a {

    /* renamed from: d */
    public static final EnumC45588a f183084d = new EnumC45588a("TRIP_CREATED_MODAL_SHOWN", 0);

    /* renamed from: e */
    public static final EnumC45588a f183085e = new EnumC45588a("TRIP_CREATED_MODAL_CLOSED", 1);

    /* renamed from: f */
    public static final EnumC45588a f183086f = new EnumC45588a("TRIP_CREATED_MODAL_END_CONVERSATION_TAPPED", 2);

    /* renamed from: g */
    public static final EnumC45588a f183087g = new EnumC45588a("TRIP_CREATED_MODAL_DEEPLINK_TAPPED", 3);

    /* renamed from: h */
    public static final EnumC45588a f183088h = new EnumC45588a("NO_TRIP_CREATED", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC45588a[] f183089i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f183090j;

    static {
        EnumC45588a[] enumC45588aArrM143552a = m143552a();
        f183089i = enumC45588aArrM143552a;
        f183090j = EnumEntriesKt.m123683a(enumC45588aArrM143552a);
    }

    public EnumC45588a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC45588a[] m143552a() {
        return new EnumC45588a[]{f183084d, f183085e, f183086f, f183087g, f183088h};
    }

    public static EnumC45588a valueOf(String str) {
        return (EnumC45588a) Enum.valueOf(EnumC45588a.class, str);
    }

    public static EnumC45588a[] values() {
        return (EnumC45588a[]) f183089i.clone();
    }
}
