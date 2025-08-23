package fi1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OfferActionType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lfi1/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fi1.a */
/* loaded from: classes18.dex */
public final class EnumC27317a {

    /* renamed from: d */
    public static final EnumC27317a f100432d = new EnumC27317a("ADD_TO_TRIP", 0);

    /* renamed from: e */
    public static final EnumC27317a f100433e = new EnumC27317a("REMOVE_FROM_TRIP", 1);

    /* renamed from: f */
    public static final EnumC27317a f100434f = new EnumC27317a("UPDATE_TRIP", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC27317a[] f100435g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f100436h;

    static {
        EnumC27317a[] enumC27317aArrM81218a = m81218a();
        f100435g = enumC27317aArrM81218a;
        f100436h = EnumEntriesKt.m123683a(enumC27317aArrM81218a);
    }

    public EnumC27317a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27317a[] m81218a() {
        return new EnumC27317a[]{f100432d, f100433e, f100434f};
    }

    public static EnumC27317a valueOf(String str) {
        return (EnumC27317a) Enum.valueOf(EnumC27317a.class, str);
    }

    public static EnumC27317a[] values() {
        return (EnumC27317a[]) f100435g.clone();
    }
}
