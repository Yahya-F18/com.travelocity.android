package ix2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: VacAnalyticModels.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lix2/e;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ix2.e */
/* loaded from: classes2.dex */
public final class EnumC35722e {

    /* renamed from: e */
    public static final EnumC35722e f136754e = new EnumC35722e(OneKeyLoyaltyFragment.DEFAULT, 0, OneKeyLoyaltyFragment.DEFAULT);

    /* renamed from: f */
    public static final EnumC35722e f136755f = new EnumC35722e("CUSTOM", 1, "CUSTOM");

    /* renamed from: g */
    public static final /* synthetic */ EnumC35722e[] f136756g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f136757h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC35722e[] enumC35722eArrM106874a = m106874a();
        f136756g = enumC35722eArrM106874a;
        f136757h = EnumEntriesKt.m123683a(enumC35722eArrM106874a);
    }

    public EnumC35722e(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC35722e[] m106874a() {
        return new EnumC35722e[]{f136754e, f136755f};
    }

    public static EnumC35722e valueOf(String str) {
        return (EnumC35722e) Enum.valueOf(EnumC35722e.class, str);
    }

    public static EnumC35722e[] values() {
        return (EnumC35722e[]) f136756g.clone();
    }
}
