package vu1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CardContainerParent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lvu1/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vu1.a */
/* loaded from: classes18.dex */
public final class EnumC78360a {

    /* renamed from: d */
    public static final EnumC78360a f320978d = new EnumC78360a("ComparisonHeader", 0);

    /* renamed from: e */
    public static final EnumC78360a f320979e = new EnumC78360a("ComparisonTable", 1);

    /* renamed from: f */
    public static final EnumC78360a f320980f = new EnumC78360a("Benefits", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC78360a[] f320981g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f320982h;

    static {
        EnumC78360a[] enumC78360aArrM246124a = m246124a();
        f320981g = enumC78360aArrM246124a;
        f320982h = EnumEntriesKt.m123683a(enumC78360aArrM246124a);
    }

    public EnumC78360a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78360a[] m246124a() {
        return new EnumC78360a[]{f320978d, f320979e, f320980f};
    }

    public static EnumC78360a valueOf(String str) {
        return (EnumC78360a) Enum.valueOf(EnumC78360a.class, str);
    }

    public static EnumC78360a[] values() {
        return (EnumC78360a[]) f320981g.clone();
    }
}
