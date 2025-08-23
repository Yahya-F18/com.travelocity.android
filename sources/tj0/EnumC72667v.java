package tj0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RumTrackable.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Ltj0/v;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.v */
/* loaded from: classes17.dex */
public final class EnumC72667v {

    /* renamed from: d */
    public static final EnumC72667v f293448d = new EnumC72667v("NETWORK", 0);

    /* renamed from: e */
    public static final EnumC72667v f293449e = new EnumC72667v("SOURCE", 1);

    /* renamed from: f */
    public static final EnumC72667v f293450f = new EnumC72667v("CONSOLE", 2);

    /* renamed from: g */
    public static final EnumC72667v f293451g = new EnumC72667v("LOGGER", 3);

    /* renamed from: h */
    public static final EnumC72667v f293452h = new EnumC72667v("AGENT", 4);

    /* renamed from: i */
    public static final EnumC72667v f293453i = new EnumC72667v("WEBVIEW", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC72667v[] f293454j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f293455k;

    static {
        EnumC72667v[] enumC72667vArrM228914a = m228914a();
        f293454j = enumC72667vArrM228914a;
        f293455k = EnumEntriesKt.m123683a(enumC72667vArrM228914a);
    }

    public EnumC72667v(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC72667v[] m228914a() {
        return new EnumC72667v[]{f293448d, f293449e, f293450f, f293451g, f293452h, f293453i};
    }

    public static EnumC72667v valueOf(String str) {
        return (EnumC72667v) Enum.valueOf(EnumC72667v.class, str);
    }

    public static EnumC72667v[] values() {
        return (EnumC72667v[]) f293454j.clone();
    }
}
