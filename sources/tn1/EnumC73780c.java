package tn1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MessageModuleTracking.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Ltn1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tn1.c */
/* loaded from: classes18.dex */
public final class EnumC73780c {

    /* renamed from: d */
    public static final EnumC73780c f298110d = new EnumC73780c("NOTIFICATION_PRESENTED", 0);

    /* renamed from: e */
    public static final EnumC73780c f298111e = new EnumC73780c("NOTIFICATION_LINK_SELECTED", 1);

    /* renamed from: f */
    public static final EnumC73780c f298112f = new EnumC73780c("NOTIFICATION_DISMISS_SELECTED", 2);

    /* renamed from: g */
    public static final EnumC73780c f298113g = new EnumC73780c("ERROR_MESSAGE_PRESENTED", 3);

    /* renamed from: h */
    public static final EnumC73780c f298114h = new EnumC73780c("ERROR_MESSAGE_LINK_SELECTED", 4);

    /* renamed from: i */
    public static final EnumC73780c f298115i = new EnumC73780c("PRICE_CHANGE_PRESENTED", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC73780c[] f298116j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f298117k;

    static {
        EnumC73780c[] enumC73780cArrM232619a = m232619a();
        f298116j = enumC73780cArrM232619a;
        f298117k = EnumEntriesKt.m123683a(enumC73780cArrM232619a);
    }

    public EnumC73780c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC73780c[] m232619a() {
        return new EnumC73780c[]{f298110d, f298111e, f298112f, f298113g, f298114h, f298115i};
    }

    public static EnumC73780c valueOf(String str) {
        return (EnumC73780c) Enum.valueOf(EnumC73780c.class, str);
    }

    public static EnumC73780c[] values() {
        return (EnumC73780c[]) f298116j.clone();
    }
}
