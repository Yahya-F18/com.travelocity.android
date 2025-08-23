package nd3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSToolBarButton.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lnd3/n;", "", "Lnd3/h;", "dimens", "<init>", "(Ljava/lang/String;ILnd3/h;)V", "d", "Lnd3/h;", "b", "()Lnd3/h;", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.n */
/* loaded from: classes7.dex */
public final class EnumC54965n {

    /* renamed from: e */
    public static final EnumC54965n f217433e;

    /* renamed from: f */
    public static final EnumC54965n f217434f;

    /* renamed from: g */
    public static final /* synthetic */ EnumC54965n[] f217435g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f217436h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSToolBarButtonDimens dimens;

    static {
        int i14 = C18376R.dimen.toolbar__action__icon_only__sizing;
        DefaultConstructorMarker defaultConstructorMarker = null;
        f217433e = new EnumC54965n("ICON_ONLY_BUTTON", 0, new EGDSToolBarButtonDimens(i14, Integer.valueOf(i14), new EGDSToolBarButtonIconDimens(C18376R.dimen.toolbar__icon__sizing, null, 2, null), null, null, Integer.valueOf(C18376R.dimen.toolbar__action__icon_only__corner_radius), Integer.valueOf(C18376R.dimen.toolbar__floating__shadow_elevation), 24, defaultConstructorMarker));
        f217434f = new EnumC54965n("LEADING_ICON_BUTTON", 1, new EGDSToolBarButtonDimens(C18376R.dimen.toolbar__action__sizing_height, null, new EGDSToolBarButtonIconDimens(C18376R.dimen.toolbar__icon__sizing, Integer.valueOf(C18376R.dimen.toolbar__action__content__spacing_between)), new EGDSToolBarButtonLabelDimens(C18376R.dimen.toolbar__action__label__font_size, C18376R.dimen.toolbar__action__label__font_line_height, C18376R.integer.toolbar__action__label__font_weight), Integer.valueOf(C18376R.dimen.toolbar__action__spacing_inner_horiz), Integer.valueOf(C18376R.dimen.toolbar__action__corner_radius), Integer.valueOf(C18376R.dimen.toolbar__floating__shadow_elevation), 2, defaultConstructorMarker));
        EnumC54965n[] enumC54965nArrM171071a = m171071a();
        f217435g = enumC54965nArrM171071a;
        f217436h = EnumEntriesKt.m123683a(enumC54965nArrM171071a);
    }

    public EnumC54965n(String str, int i14, EGDSToolBarButtonDimens c54959h) {
        this.dimens = c54959h;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC54965n[] m171071a() {
        return new EnumC54965n[]{f217433e, f217434f};
    }

    public static EnumC54965n valueOf(String str) {
        return (EnumC54965n) Enum.valueOf(EnumC54965n.class, str);
    }

    public static EnumC54965n[] values() {
        return (EnumC54965n[]) f217435g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSToolBarButtonDimens getDimens() {
        return this.dimens;
    }
}
