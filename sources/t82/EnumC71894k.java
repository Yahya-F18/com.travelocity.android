package t82;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SocialData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lt82/k;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t82.k */
/* loaded from: classes19.dex */
public final class EnumC71894k {

    /* renamed from: d */
    public static final EnumC71894k f288264d = new EnumC71894k("ErrorMissingEmail", 0);

    /* renamed from: e */
    public static final EnumC71894k f288265e = new EnumC71894k("ErrorUserMeRequestError", 1);

    /* renamed from: f */
    public static final EnumC71894k f288266f = new EnumC71894k("ErrorExpiredToken", 2);

    /* renamed from: g */
    public static final EnumC71894k f288267g = new EnumC71894k("Cancelled", 3);

    /* renamed from: h */
    public static final EnumC71894k f288268h = new EnumC71894k("ErrorException", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC71894k[] f288269i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f288270j;

    static {
        EnumC71894k[] enumC71894kArrM224406a = m224406a();
        f288269i = enumC71894kArrM224406a;
        f288270j = EnumEntriesKt.m123683a(enumC71894kArrM224406a);
    }

    public EnumC71894k(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC71894k[] m224406a() {
        return new EnumC71894k[]{f288264d, f288265e, f288266f, f288267g, f288268h};
    }

    public static EnumC71894k valueOf(String str) {
        return (EnumC71894k) Enum.valueOf(EnumC71894k.class, str);
    }

    public static EnumC71894k[] values() {
        return (EnumC71894k[]) f288269i.clone();
    }
}
