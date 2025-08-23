package pe3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AnimatedMarkIterations.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lpe3/a;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "g", "h", "one-design-language_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: pe3.a */
/* loaded from: classes9.dex */
public final class EnumC59968a {

    /* renamed from: e */
    public static final EnumC59968a f238370e = new EnumC59968a("ONE", 0, 0);

    /* renamed from: f */
    public static final EnumC59968a f238371f = new EnumC59968a("THREE", 1, 3);

    /* renamed from: g */
    public static final EnumC59968a f238372g = new EnumC59968a("FIVE", 2, 5);

    /* renamed from: h */
    public static final EnumC59968a f238373h = new EnumC59968a("INFINITE", 3, Integer.MAX_VALUE);

    /* renamed from: i */
    public static final /* synthetic */ EnumC59968a[] f238374i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f238375j;

    /* renamed from: d, reason: from kotlin metadata */
    public final int value;

    static {
        EnumC59968a[] enumC59968aArrM187348a = m187348a();
        f238374i = enumC59968aArrM187348a;
        f238375j = EnumEntriesKt.m123683a(enumC59968aArrM187348a);
    }

    public EnumC59968a(String str, int i14, int i15) {
        this.value = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC59968a[] m187348a() {
        return new EnumC59968a[]{f238370e, f238371f, f238372g, f238373h};
    }

    public static EnumC59968a valueOf(String str) {
        return (EnumC59968a) Enum.valueOf(EnumC59968a.class, str);
    }

    public static EnumC59968a[] values() {
        return (EnumC59968a[]) f238374i.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getValue() {
        return this.value;
    }
}
