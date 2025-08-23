package gq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LodgingSearchFormCalledFrom.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lgq2/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gq2.c */
/* loaded from: classes2.dex */
public final class EnumC30575c {

    /* renamed from: d */
    public static final EnumC30575c f114241d = new EnumC30575c("ENTRY_HOME", 0);

    /* renamed from: e */
    public static final EnumC30575c f114242e = new EnumC30575c("ENTRY_SEARCH", 1);

    /* renamed from: f */
    public static final EnumC30575c f114243f = new EnumC30575c("NON_ENTRY", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC30575c[] f114244g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f114245h;

    static {
        EnumC30575c[] enumC30575cArrM91260a = m91260a();
        f114244g = enumC30575cArrM91260a;
        f114245h = EnumEntriesKt.m123683a(enumC30575cArrM91260a);
    }

    public EnumC30575c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC30575c[] m91260a() {
        return new EnumC30575c[]{f114241d, f114242e, f114243f};
    }

    public static EnumC30575c valueOf(String str) {
        return (EnumC30575c) Enum.valueOf(EnumC30575c.class, str);
    }

    public static EnumC30575c[] values() {
        return (EnumC30575c[]) f114244g.clone();
    }
}
