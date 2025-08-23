package wx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EventName.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lwx2/a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wx2.a */
/* loaded from: classes2.dex */
public final class EnumC81040a {

    /* renamed from: e */
    public static final EnumC81040a f334773e = new EnumC81040a("API", 0, "vac.api");

    /* renamed from: f */
    public static final EnumC81040a f334774f = new EnumC81040a("PERFORMANCE", 1, "vac.performance");

    /* renamed from: g */
    public static final EnumC81040a f334775g = new EnumC81040a("RUNTIME", 2, "vac.runtime");

    /* renamed from: h */
    public static final /* synthetic */ EnumC81040a[] f334776h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f334777i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC81040a[] enumC81040aArrM256324a = m256324a();
        f334776h = enumC81040aArrM256324a;
        f334777i = EnumEntriesKt.m123683a(enumC81040aArrM256324a);
    }

    public EnumC81040a(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81040a[] m256324a() {
        return new EnumC81040a[]{f334773e, f334774f, f334775g};
    }

    public static EnumC81040a valueOf(String str) {
        return (EnumC81040a) Enum.valueOf(EnumC81040a.class, str);
    }

    public static EnumC81040a[] values() {
        return (EnumC81040a[]) f334776h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
