package l33;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGIconTheme.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Ll33/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l33.a */
/* loaded from: classes3.dex */
public final class EnumC42950a {

    /* renamed from: d */
    public static final EnumC42950a f171221d = new EnumC42950a(OneKeyLoyaltyFragment.DEFAULT, 0);

    /* renamed from: e */
    public static final EnumC42950a f171222e = new EnumC42950a("EMPHASIS", 1);

    /* renamed from: f */
    public static final EnumC42950a f171223f = new EnumC42950a("NEGATIVE", 2);

    /* renamed from: g */
    public static final EnumC42950a f171224g = new EnumC42950a("POSITIVE", 3);

    /* renamed from: h */
    public static final EnumC42950a f171225h = new EnumC42950a("INVERSE", 4);

    /* renamed from: i */
    public static final EnumC42950a f171226i = new EnumC42950a("UNKNOWN", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC42950a[] f171227j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f171228k;

    static {
        EnumC42950a[] enumC42950aArrM135492a = m135492a();
        f171227j = enumC42950aArrM135492a;
        f171228k = EnumEntriesKt.m123683a(enumC42950aArrM135492a);
    }

    public EnumC42950a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC42950a[] m135492a() {
        return new EnumC42950a[]{f171221d, f171222e, f171223f, f171224g, f171225h, f171226i};
    }

    public static EnumC42950a valueOf(String str) {
        return (EnumC42950a) Enum.valueOf(EnumC42950a.class, str);
    }

    public static EnumC42950a[] values() {
        return (EnumC42950a[]) f171227j.clone();
    }
}
