package yz2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SystemEvent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lyz2/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yz2.b */
/* loaded from: classes2.dex */
public final class EnumC86408b {

    /* renamed from: d */
    public static final EnumC86408b f356599d = new EnumC86408b("DEBUG", 0);

    /* renamed from: e */
    public static final EnumC86408b f356600e = new EnumC86408b("INFO", 1);

    /* renamed from: f */
    public static final EnumC86408b f356601f = new EnumC86408b("WARN", 2);

    /* renamed from: g */
    public static final EnumC86408b f356602g = new EnumC86408b("ERROR", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC86408b[] f356603h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f356604i;

    static {
        EnumC86408b[] enumC86408bArrM271144a = m271144a();
        f356603h = enumC86408bArrM271144a;
        f356604i = EnumEntriesKt.m123683a(enumC86408bArrM271144a);
    }

    public EnumC86408b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC86408b[] m271144a() {
        return new EnumC86408b[]{f356599d, f356600e, f356601f, f356602g};
    }

    public static EnumC86408b valueOf(String str) {
        return (EnumC86408b) Enum.valueOf(EnumC86408b.class, str);
    }

    public static EnumC86408b[] values() {
        return (EnumC86408b[]) f356603h.clone();
    }
}
