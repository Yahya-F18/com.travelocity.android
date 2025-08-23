package aw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SharingStarted.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Law3/m0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw3.m0 */
/* loaded from: classes11.dex */
public final class EnumC5613m0 {

    /* renamed from: d */
    public static final EnumC5613m0 f29844d = new EnumC5613m0("START", 0);

    /* renamed from: e */
    public static final EnumC5613m0 f29845e = new EnumC5613m0("STOP", 1);

    /* renamed from: f */
    public static final EnumC5613m0 f29846f = new EnumC5613m0("STOP_AND_RESET_REPLAY_CACHE", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC5613m0[] f29847g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f29848h;

    static {
        EnumC5613m0[] enumC5613m0ArrM25737a = m25737a();
        f29847g = enumC5613m0ArrM25737a;
        f29848h = EnumEntriesKt.m123683a(enumC5613m0ArrM25737a);
    }

    public EnumC5613m0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC5613m0[] m25737a() {
        return new EnumC5613m0[]{f29844d, f29845e, f29846f};
    }

    public static EnumC5613m0 valueOf(String str) {
        return (EnumC5613m0) Enum.valueOf(EnumC5613m0.class, str);
    }

    public static EnumC5613m0[] values() {
        return (EnumC5613m0[]) f29847g.clone();
    }
}
