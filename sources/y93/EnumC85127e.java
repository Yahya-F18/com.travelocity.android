package y93;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTeamExternalButtonSize.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ly93/e;", "", "Ly93/d;", "dimens", "<init>", "(Ljava/lang/String;ILy93/d;)V", "d", "Ly93/d;", "b", "()Ly93/d;", "e", PhoneLaunchActivity.TAG, "g", "checkout_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: y93.e */
/* loaded from: classes7.dex */
public final class EnumC85127e {

    /* renamed from: e */
    public static final EnumC85127e f350474e = new EnumC85127e("SMALL", 0, new EGDSTeamExternalButtonDimens(C18376R.dimen.button__small__sizing_height, null, new EGDSTeamExternalButtonSpacing(null, new EGDSTeamExternalButtonSpacingDimens(C18376R.dimen.button__small__spacing_inner_vert, C18376R.dimen.button__small__spacing_inner_horiz, Integer.valueOf(C18376R.dimen.button__tertiary__small__spacing_inner_horiz)), 1, null), null, null, null, 58, null));

    /* renamed from: f */
    public static final EnumC85127e f350475f = new EnumC85127e("MEDIUM", 1, new EGDSTeamExternalButtonDimens(C18376R.dimen.button__medium__sizing_height, null, new EGDSTeamExternalButtonSpacing(null, new EGDSTeamExternalButtonSpacingDimens(C18376R.dimen.button__medium__spacing_inner_vert, C18376R.dimen.button__medium__spacing_inner_horiz, Integer.valueOf(C18376R.dimen.button__tertiary__medium__spacing_inner_horiz)), 1, null), null, null, null, 58, null));

    /* renamed from: g */
    public static final EnumC85127e f350476g = new EnumC85127e("LARGE", 2, new EGDSTeamExternalButtonDimens(C18376R.dimen.button__large__sizing_height, null, new EGDSTeamExternalButtonSpacing(null, new EGDSTeamExternalButtonSpacingDimens(C18376R.dimen.button__large__spacing_inner_vert, C18376R.dimen.button__large__spacing_inner_horiz, Integer.valueOf(C18376R.dimen.button__tertiary__large__spacing_inner_horiz)), 1, null), null, null, null, 58, null));

    /* renamed from: h */
    public static final /* synthetic */ EnumC85127e[] f350477h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f350478i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSTeamExternalButtonDimens dimens;

    static {
        EnumC85127e[] enumC85127eArrM267655a = m267655a();
        f350477h = enumC85127eArrM267655a;
        f350478i = EnumEntriesKt.m123683a(enumC85127eArrM267655a);
    }

    public EnumC85127e(String str, int i14, EGDSTeamExternalButtonDimens eGDSTeamExternalButtonDimens) {
        this.dimens = eGDSTeamExternalButtonDimens;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85127e[] m267655a() {
        return new EnumC85127e[]{f350474e, f350475f, f350476g};
    }

    public static EnumC85127e valueOf(String str) {
        return (EnumC85127e) Enum.valueOf(EnumC85127e.class, str);
    }

    public static EnumC85127e[] values() {
        return (EnumC85127e[]) f350477h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSTeamExternalButtonDimens getDimens() {
        return this.dimens;
    }
}
