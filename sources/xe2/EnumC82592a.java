package xe2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SponsoredContentLazyFetch.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lxe2/a;", "", "<init>", "(Ljava/lang/String;I)V", "", "i", "()Z", "b", "d", "e", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xe2.a */
/* loaded from: classes19.dex */
public final class EnumC82592a {

    /* renamed from: d */
    public static final EnumC82592a f340905d = new EnumC82592a("NOT_STARTED", 0);

    /* renamed from: e */
    public static final EnumC82592a f340906e = new EnumC82592a("LOADING", 1);

    /* renamed from: f */
    public static final EnumC82592a f340907f = new EnumC82592a("COMPLETED", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC82592a[] f340908g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f340909h;

    static {
        EnumC82592a[] enumC82592aArrM260900a = m260900a();
        f340908g = enumC82592aArrM260900a;
        f340909h = EnumEntriesKt.m123683a(enumC82592aArrM260900a);
    }

    public EnumC82592a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC82592a[] m260900a() {
        return new EnumC82592a[]{f340905d, f340906e, f340907f};
    }

    public static EnumC82592a valueOf(String str) {
        return (EnumC82592a) Enum.valueOf(EnumC82592a.class, str);
    }

    public static EnumC82592a[] values() {
        return (EnumC82592a[]) f340908g.clone();
    }

    /* renamed from: b */
    public final boolean m260901b() {
        return this == f340906e;
    }

    /* renamed from: i */
    public final boolean m260902i() {
        return this == f340905d;
    }
}
