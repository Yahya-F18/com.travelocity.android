package ix2;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: VacAnalyticModels.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lix2/h;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ix2.h */
/* loaded from: classes2.dex */
public final class EnumC35725h {

    /* renamed from: d */
    public static final EnumC35725h f136775d = new EnumC35725h("INTERACTION", 0);

    /* renamed from: e */
    public static final EnumC35725h f136776e = new EnumC35725h(MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION, 1);

    /* renamed from: f */
    public static final EnumC35725h f136777f = new EnumC35725h("PAGE_VIEW", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC35725h[] f136778g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f136779h;

    static {
        EnumC35725h[] enumC35725hArrM106889a = m106889a();
        f136778g = enumC35725hArrM106889a;
        f136779h = EnumEntriesKt.m123683a(enumC35725hArrM106889a);
    }

    public EnumC35725h(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC35725h[] m106889a() {
        return new EnumC35725h[]{f136775d, f136776e, f136777f};
    }

    public static EnumC35725h valueOf(String str) {
        return (EnumC35725h) Enum.valueOf(EnumC35725h.class, str);
    }

    public static EnumC35725h[] values() {
        return (EnumC35725h[]) f136778g.clone();
    }
}
