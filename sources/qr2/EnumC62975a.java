package qr2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UisPrimeData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lqr2/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qr2.a */
/* loaded from: classes2.dex */
public final class EnumC62975a {

    /* renamed from: d */
    public static final EnumC62975a f251219d = new EnumC62975a("OFFER", 0);

    /* renamed from: e */
    public static final EnumC62975a f251220e = new EnumC62975a("VIDEO", 1);

    /* renamed from: f */
    public static final EnumC62975a f251221f = new EnumC62975a("EXPANDED_VIDEO", 2);

    /* renamed from: g */
    public static final EnumC62975a f251222g = new EnumC62975a("EXPANDED_VIDEO_CTA_BUTTON", 3);

    /* renamed from: h */
    public static final EnumC62975a f251223h = new EnumC62975a("INFO", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC62975a[] f251224i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f251225j;

    static {
        EnumC62975a[] enumC62975aArrM196003a = m196003a();
        f251224i = enumC62975aArrM196003a;
        f251225j = EnumEntriesKt.m123683a(enumC62975aArrM196003a);
    }

    public EnumC62975a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC62975a[] m196003a() {
        return new EnumC62975a[]{f251219d, f251220e, f251221f, f251222g, f251223h};
    }

    public static EnumC62975a valueOf(String str) {
        return (EnumC62975a) Enum.valueOf(EnumC62975a.class, str);
    }

    public static EnumC62975a[] values() {
        return (EnumC62975a[]) f251224i.clone();
    }
}
