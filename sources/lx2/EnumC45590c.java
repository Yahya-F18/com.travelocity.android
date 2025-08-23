package lx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChatGPTAnalyticsLocation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Llx2/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lx2.c */
/* loaded from: classes2.dex */
public final class EnumC45590c {

    /* renamed from: d */
    public static final EnumC45590c f183093d = new EnumC45590c("POP_UP_SHOWN", 0);

    /* renamed from: e */
    public static final EnumC45590c f183094e = new EnumC45590c("POP_UP_DISMISSED", 1);

    /* renamed from: f */
    public static final EnumC45590c f183095f = new EnumC45590c("YES_BUTTON_CLICKED", 2);

    /* renamed from: g */
    public static final EnumC45590c f183096g = new EnumC45590c("NO_BUTTON_CLICKED", 3);

    /* renamed from: h */
    public static final EnumC45590c f183097h = new EnumC45590c("SUBMIT_BUTTON_CLICKED", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC45590c[] f183098i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f183099j;

    static {
        EnumC45590c[] enumC45590cArrM143553a = m143553a();
        f183098i = enumC45590cArrM143553a;
        f183099j = EnumEntriesKt.m123683a(enumC45590cArrM143553a);
    }

    public EnumC45590c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC45590c[] m143553a() {
        return new EnumC45590c[]{f183093d, f183094e, f183095f, f183096g, f183097h};
    }

    public static EnumC45590c valueOf(String str) {
        return (EnumC45590c) Enum.valueOf(EnumC45590c.class, str);
    }

    public static EnumC45590c[] values() {
        return (EnumC45590c[]) f183098i.clone();
    }
}
