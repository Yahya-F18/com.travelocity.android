package he2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CompareTableStateManager.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lhe2/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: he2.c */
/* loaded from: classes19.dex */
public final class EnumC31973c {

    /* renamed from: d */
    public static final EnumC31973c f120192d = new EnumC31973c("CompareButton", 0);

    /* renamed from: e */
    public static final EnumC31973c f120193e = new EnumC31973c("PdpToCompareTable", 1);

    /* renamed from: f */
    public static final EnumC31973c f120194f = new EnumC31973c("SignIn", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC31973c[] f120195g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f120196h;

    static {
        EnumC31973c[] enumC31973cArrM94676a = m94676a();
        f120195g = enumC31973cArrM94676a;
        f120196h = EnumEntriesKt.m123683a(enumC31973cArrM94676a);
    }

    public EnumC31973c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC31973c[] m94676a() {
        return new EnumC31973c[]{f120192d, f120193e, f120194f};
    }

    public static EnumC31973c valueOf(String str) {
        return (EnumC31973c) Enum.valueOf(EnumC31973c.class, str);
    }

    public static EnumC31973c[] values() {
        return (EnumC31973c[]) f120195g.clone();
    }
}
