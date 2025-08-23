package vb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSBadgeType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lvb3/h;", "", "Lvb3/c;", "theme", "<init>", "(Ljava/lang/String;ILvb3/c;)V", "d", "Lvb3/c;", "b", "()Lvb3/c;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vb3.h */
/* loaded from: classes7.dex */
public final class EnumC77614h {

    /* renamed from: e */
    public static final EnumC77614h f316536e = new EnumC77614h("DealGeneric", 0, EnumC77609c.f316491w);

    /* renamed from: f */
    public static final EnumC77614h f316537f = new EnumC77614h("DealMember", 1, EnumC77609c.f316492x);

    /* renamed from: g */
    public static final EnumC77614h f316538g = new EnumC77614h("DealBundled", 2, EnumC77609c.f316493y);

    /* renamed from: h */
    public static final EnumC77614h f316539h = new EnumC77614h("SupplierPromo", 3, EnumC77609c.f316494z);

    /* renamed from: i */
    public static final EnumC77614h f316540i = new EnumC77614h("VMC", 4, EnumC77609c.f316467A);

    /* renamed from: j */
    public static final /* synthetic */ EnumC77614h[] f316541j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f316542k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EnumC77609c theme;

    static {
        EnumC77614h[] enumC77614hArrM243488a = m243488a();
        f316541j = enumC77614hArrM243488a;
        f316542k = EnumEntriesKt.m123683a(enumC77614hArrM243488a);
    }

    public EnumC77614h(String str, int i14, EnumC77609c enumC77609c) {
        this.theme = enumC77609c;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77614h[] m243488a() {
        return new EnumC77614h[]{f316536e, f316537f, f316538g, f316539h, f316540i};
    }

    public static EnumC77614h valueOf(String str) {
        return (EnumC77614h) Enum.valueOf(EnumC77614h.class, str);
    }

    public static EnumC77614h[] values() {
        return (EnumC77614h[]) f316541j.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC77609c getTheme() {
        return this.theme;
    }
}
