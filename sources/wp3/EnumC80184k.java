package wp3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Marker.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lwp3/k;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wp3.k */
/* loaded from: classes10.dex */
public final class EnumC80184k {

    /* renamed from: d */
    public static final EnumC80184k f331310d = new EnumC80184k("START", 0);

    /* renamed from: e */
    public static final EnumC80184k f331311e = new EnumC80184k("DRAG", 1);

    /* renamed from: f */
    public static final EnumC80184k f331312f = new EnumC80184k("END", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC80184k[] f331313g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f331314h;

    static {
        EnumC80184k[] enumC80184kArrM253377a = m253377a();
        f331313g = enumC80184kArrM253377a;
        f331314h = EnumEntriesKt.m123683a(enumC80184kArrM253377a);
    }

    public EnumC80184k(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC80184k[] m253377a() {
        return new EnumC80184k[]{f331310d, f331311e, f331312f};
    }

    public static EnumC80184k valueOf(String str) {
        return (EnumC80184k) Enum.valueOf(EnumC80184k.class, str);
    }

    public static EnumC80184k[] values() {
        return (EnumC80184k[]) f331313g.clone();
    }
}
