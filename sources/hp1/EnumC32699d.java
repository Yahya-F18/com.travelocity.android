package hp1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AnalyticsDataAndConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lhp1/d;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp1.d */
/* loaded from: classes18.dex */
public final class EnumC32699d {

    /* renamed from: e */
    public static final EnumC32699d f122953e = new EnumC32699d("MANUAL", 0, "Manual");

    /* renamed from: f */
    public static final EnumC32699d f122954f = new EnumC32699d("AUTHENTICATED_PREFILL", 1, "Authenticated Prefill");

    /* renamed from: g */
    public static final /* synthetic */ EnumC32699d[] f122955g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f122956h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC32699d[] enumC32699dArrM96859a = m96859a();
        f122955g = enumC32699dArrM96859a;
        f122956h = EnumEntriesKt.m123683a(enumC32699dArrM96859a);
    }

    public EnumC32699d(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC32699d[] m96859a() {
        return new EnumC32699d[]{f122953e, f122954f};
    }

    public static EnumC32699d valueOf(String str) {
        return (EnumC32699d) Enum.valueOf(EnumC32699d.class, str);
    }

    public static EnumC32699d[] values() {
        return (EnumC32699d[]) f122955g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
