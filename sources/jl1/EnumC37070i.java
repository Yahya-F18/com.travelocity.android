package jl1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BookingLodgingCalendarDatesVM.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ljl1/i;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl1.i */
/* loaded from: classes18.dex */
public final class EnumC37070i {

    /* renamed from: d */
    public static final EnumC37070i f142391d = new EnumC37070i("OPEN", 0);

    /* renamed from: e */
    public static final EnumC37070i f142392e = new EnumC37070i("CLOSED", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC37070i[] f142393f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f142394g;

    static {
        EnumC37070i[] enumC37070iArrM110902a = m110902a();
        f142393f = enumC37070iArrM110902a;
        f142394g = EnumEntriesKt.m123683a(enumC37070iArrM110902a);
    }

    public EnumC37070i(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37070i[] m110902a() {
        return new EnumC37070i[]{f142391d, f142392e};
    }

    public static EnumC37070i valueOf(String str) {
        return (EnumC37070i) Enum.valueOf(EnumC37070i.class, str);
    }

    public static EnumC37070i[] values() {
        return (EnumC37070i[]) f142393f.clone();
    }
}
