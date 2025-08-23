package r93;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import nd3.EGDSToolBarButtonDimens;
import nd3.EGDSToolBarButtonIconDimens;
import nd3.EGDSToolBarButtonLabelDimens;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTeamToolBarButton.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lr93/b;", "", "Lnd3/h;", "dimens", "<init>", "(Ljava/lang/String;ILnd3/h;)V", "d", "Lnd3/h;", "b", "()Lnd3/h;", "e", PhoneLaunchActivity.TAG, "app-shell_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: r93.b */
/* loaded from: classes7.dex */
public final class EnumC63900b {

    /* renamed from: e */
    public static final EnumC63900b f254794e = new EnumC63900b("ICON_ONLY_BUTTON", 0, new EGDSToolBarButtonDimens(C63899a.f254793a, Integer.valueOf(C63899a.f254793a), new EGDSToolBarButtonIconDimens(C18376R.dimen.toolbar__icon__sizing, null, 2, null), null, null, Integer.valueOf(C18376R.dimen.toolbar__action__icon_only__corner_radius), Integer.valueOf(C18376R.dimen.toolbar__floating__shadow_elevation), 24, null));

    /* renamed from: f */
    public static final EnumC63900b f254795f = new EnumC63900b("LEADING_ICON_BUTTON", 1, new EGDSToolBarButtonDimens(C63899a.f254793a, null, new EGDSToolBarButtonIconDimens(C18376R.dimen.toolbar__icon__sizing, Integer.valueOf(C18376R.dimen.toolbar__action__content__spacing_between)), new EGDSToolBarButtonLabelDimens(C18376R.dimen.toolbar__action__label__font_size, C18376R.dimen.toolbar__action__label__font_line_height, C18376R.integer.toolbar__action__label__font_weight), Integer.valueOf(C18376R.dimen.toolbar__action__spacing_inner_horiz), Integer.valueOf(C18376R.dimen.toolbar__action__corner_radius), Integer.valueOf(C18376R.dimen.toolbar__floating__shadow_elevation), 2, null));

    /* renamed from: g */
    public static final /* synthetic */ EnumC63900b[] f254796g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f254797h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSToolBarButtonDimens dimens;

    static {
        EnumC63900b[] enumC63900bArrM198740a = m198740a();
        f254796g = enumC63900bArrM198740a;
        f254797h = EnumEntriesKt.m123683a(enumC63900bArrM198740a);
    }

    public EnumC63900b(String str, int i14, EGDSToolBarButtonDimens eGDSToolBarButtonDimens) {
        this.dimens = eGDSToolBarButtonDimens;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63900b[] m198740a() {
        return new EnumC63900b[]{f254794e, f254795f};
    }

    public static EnumC63900b valueOf(String str) {
        return (EnumC63900b) Enum.valueOf(EnumC63900b.class, str);
    }

    public static EnumC63900b[] values() {
        return (EnumC63900b[]) f254796g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSToolBarButtonDimens getDimens() {
        return this.dimens;
    }
}
