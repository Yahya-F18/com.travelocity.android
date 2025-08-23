package zv3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BufferOverflow.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lzv3/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zv3.a */
/* loaded from: classes11.dex */
public final class EnumC88742a {

    /* renamed from: d */
    public static final EnumC88742a f367004d = new EnumC88742a("SUSPEND", 0);

    /* renamed from: e */
    public static final EnumC88742a f367005e = new EnumC88742a("DROP_OLDEST", 1);

    /* renamed from: f */
    public static final EnumC88742a f367006f = new EnumC88742a("DROP_LATEST", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC88742a[] f367007g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f367008h;

    static {
        EnumC88742a[] enumC88742aArrM278757a = m278757a();
        f367007g = enumC88742aArrM278757a;
        f367008h = EnumEntriesKt.m123683a(enumC88742aArrM278757a);
    }

    public EnumC88742a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC88742a[] m278757a() {
        return new EnumC88742a[]{f367004d, f367005e, f367006f};
    }

    public static EnumC88742a valueOf(String str) {
        return (EnumC88742a) Enum.valueOf(EnumC88742a.class, str);
    }

    public static EnumC88742a[] values() {
        return (EnumC88742a[]) f367007g.clone();
    }
}
