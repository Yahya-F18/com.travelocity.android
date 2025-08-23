package mm1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ConfirmationScreenTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lmm1/a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mm1.a */
/* loaded from: classes18.dex */
public final class EnumC52580a {

    /* renamed from: e */
    public static final EnumC52580a f210539e = new EnumC52580a("CONFIRMATION_PAGE", 0, "confirmation-page");

    /* renamed from: f */
    public static final EnumC52580a f210540f = new EnumC52580a("NA", 1, "na");

    /* renamed from: g */
    public static final /* synthetic */ EnumC52580a[] f210541g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f210542h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC52580a[] enumC52580aArrM165183a = m165183a();
        f210541g = enumC52580aArrM165183a;
        f210542h = EnumEntriesKt.m123683a(enumC52580aArrM165183a);
    }

    public EnumC52580a(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC52580a[] m165183a() {
        return new EnumC52580a[]{f210539e, f210540f};
    }

    public static EnumC52580a valueOf(String str) {
        return (EnumC52580a) Enum.valueOf(EnumC52580a.class, str);
    }

    public static EnumC52580a[] values() {
        return (EnumC52580a[]) f210541g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
