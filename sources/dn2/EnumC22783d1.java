package dn2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductReviewListItem.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Ldn2/d1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn2.d1 */
/* loaded from: classes2.dex */
public final class EnumC22783d1 {

    /* renamed from: d */
    public static final EnumC22783d1 f78861d = new EnumC22783d1("STANDBY", 0);

    /* renamed from: e */
    public static final EnumC22783d1 f78862e = new EnumC22783d1("LOADING", 1);

    /* renamed from: f */
    public static final EnumC22783d1 f78863f = new EnumC22783d1("TRANSLATED_SHOW", 2);

    /* renamed from: g */
    public static final EnumC22783d1 f78864g = new EnumC22783d1("TRANSLATED_HIDE", 3);

    /* renamed from: h */
    public static final EnumC22783d1 f78865h = new EnumC22783d1("ERROR", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC22783d1[] f78866i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f78867j;

    static {
        EnumC22783d1[] enumC22783d1ArrM66812a = m66812a();
        f78866i = enumC22783d1ArrM66812a;
        f78867j = EnumEntriesKt.m123683a(enumC22783d1ArrM66812a);
    }

    public EnumC22783d1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC22783d1[] m66812a() {
        return new EnumC22783d1[]{f78861d, f78862e, f78863f, f78864g, f78865h};
    }

    public static EnumC22783d1 valueOf(String str) {
        return (EnumC22783d1) Enum.valueOf(EnumC22783d1.class, str);
    }

    public static EnumC22783d1[] values() {
        return (EnumC22783d1[]) f78866i.clone();
    }
}
