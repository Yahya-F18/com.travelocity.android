package wn1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NewMessageModuleTracking.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lwn1/q;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wn1.q */
/* loaded from: classes18.dex */
public final class EnumC80088q {

    /* renamed from: d */
    public static final EnumC80088q f330879d = new EnumC80088q("ERROR_MESSAGE_PRESENTED", 0);

    /* renamed from: e */
    public static final EnumC80088q f330880e = new EnumC80088q("REDIRECT_NOTICE_PRESENTED", 1);

    /* renamed from: f */
    public static final EnumC80088q f330881f = new EnumC80088q("REDIRECT_NOTICE_SELECTED", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC80088q[] f330882g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f330883h;

    static {
        EnumC80088q[] enumC80088qArrM252948a = m252948a();
        f330882g = enumC80088qArrM252948a;
        f330883h = EnumEntriesKt.m123683a(enumC80088qArrM252948a);
    }

    public EnumC80088q(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC80088q[] m252948a() {
        return new EnumC80088q[]{f330879d, f330880e, f330881f};
    }

    public static EnumC80088q valueOf(String str) {
        return (EnumC80088q) Enum.valueOf(EnumC80088q.class, str);
    }

    public static EnumC80088q[] values() {
        return (EnumC80088q[]) f330882g.clone();
    }
}
