package wh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UpgradeNudge.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lwh2/p;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wh2.p */
/* loaded from: classes19.dex */
public final class EnumC79486p {

    /* renamed from: e */
    public static final EnumC79486p f327763e = new EnumC79486p("UPGRADE_NUDGE", 0, "test_nudge");

    /* renamed from: f */
    public static final EnumC79486p f327764f = new EnumC79486p("NUDGE_BUTTON", 1, "test_nudge_button");

    /* renamed from: g */
    public static final /* synthetic */ EnumC79486p[] f327765g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f327766h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC79486p[] enumC79486pArrM250644a = m250644a();
        f327765g = enumC79486pArrM250644a;
        f327766h = EnumEntriesKt.m123683a(enumC79486pArrM250644a);
    }

    public EnumC79486p(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC79486p[] m250644a() {
        return new EnumC79486p[]{f327763e, f327764f};
    }

    public static EnumC79486p valueOf(String str) {
        return (EnumC79486p) Enum.valueOf(EnumC79486p.class, str);
    }

    public static EnumC79486p[] values() {
        return (EnumC79486p[]) f327765g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
