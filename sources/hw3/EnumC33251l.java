package hw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Select.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lhw3/l;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hw3.l */
/* loaded from: classes11.dex */
public final class EnumC33251l {

    /* renamed from: d */
    public static final EnumC33251l f125275d = new EnumC33251l("SUCCESSFUL", 0);

    /* renamed from: e */
    public static final EnumC33251l f125276e = new EnumC33251l("REREGISTER", 1);

    /* renamed from: f */
    public static final EnumC33251l f125277f = new EnumC33251l("CANCELLED", 2);

    /* renamed from: g */
    public static final EnumC33251l f125278g = new EnumC33251l("ALREADY_SELECTED", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC33251l[] f125279h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f125280i;

    static {
        EnumC33251l[] enumC33251lArrM98509a = m98509a();
        f125279h = enumC33251lArrM98509a;
        f125280i = EnumEntriesKt.m123683a(enumC33251lArrM98509a);
    }

    public EnumC33251l(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC33251l[] m98509a() {
        return new EnumC33251l[]{f125275d, f125276e, f125277f, f125278g};
    }

    public static EnumC33251l valueOf(String str) {
        return (EnumC33251l) Enum.valueOf(EnumC33251l.class, str);
    }

    public static EnumC33251l[] values() {
        return (EnumC33251l[]) f125279h.clone();
    }
}
