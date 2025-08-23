package zb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PricingCoachMarkConfig.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lzb2/c;", "", "<init>", "(Ljava/lang/String;I)V", "", "b", "()Z", "i", "d", "e", PhoneLaunchActivity.TAG, "g", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zb2.c */
/* loaded from: classes19.dex */
public final class EnumC87033c {

    /* renamed from: d */
    public static final EnumC87033c f359815d = new EnumC87033c("TOP_LEFT", 0);

    /* renamed from: e */
    public static final EnumC87033c f359816e = new EnumC87033c("TOP_RIGHT", 1);

    /* renamed from: f */
    public static final EnumC87033c f359817f = new EnumC87033c("BOTTOM_LEFT", 2);

    /* renamed from: g */
    public static final EnumC87033c f359818g = new EnumC87033c("BOTTOM_RIGHT", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC87033c[] f359819h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f359820i;

    static {
        EnumC87033c[] enumC87033cArrM273123a = m273123a();
        f359819h = enumC87033cArrM273123a;
        f359820i = EnumEntriesKt.m123683a(enumC87033cArrM273123a);
    }

    public EnumC87033c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC87033c[] m273123a() {
        return new EnumC87033c[]{f359815d, f359816e, f359817f, f359818g};
    }

    public static EnumC87033c valueOf(String str) {
        return (EnumC87033c) Enum.valueOf(EnumC87033c.class, str);
    }

    public static EnumC87033c[] values() {
        return (EnumC87033c[]) f359819h.clone();
    }

    /* renamed from: b */
    public final boolean m273124b() {
        return this == f359815d || this == f359816e;
    }

    /* renamed from: i */
    public final boolean m273125i() {
        return this == f359817f || this == f359818g;
    }
}
