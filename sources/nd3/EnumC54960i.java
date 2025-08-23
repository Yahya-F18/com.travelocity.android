package nd3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSToolbarButtonV2.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lnd3/i;", "", "Lnd3/o;", "dimens", "<init>", "(Ljava/lang/String;ILnd3/o;)V", "d", "Lnd3/o;", "b", "()Lnd3/o;", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.i */
/* loaded from: classes7.dex */
public final class EnumC54960i {

    /* renamed from: e */
    public static final EnumC54960i f217417e = new EnumC54960i("ICON_ONLY_BUTTON", 0, new EGDSToolBarButtonSpecs(C54954d0.f217392a, Integer.valueOf(C54954d0.f217392a), new EGDSToolBarButtonIconSpecs(C18376R.dimen.toolbar__icon__sizing, 0, 2, null), null, null, Integer.valueOf(C18376R.dimen.toolbar__action__icon_only__corner_radius), Integer.valueOf(C18376R.dimen.toolbar__floating__shadow_elevation), 24, null));

    /* renamed from: f */
    public static final EnumC54960i f217418f = new EnumC54960i("LEADING_ICON_BUTTON", 1, new EGDSToolBarButtonSpecs(C54954d0.f217392a, null, new EGDSToolBarButtonIconSpecs(C18376R.dimen.toolbar__icon__sizing, C18376R.dimen.toolbar__action__content__spacing_between), new EGDSToolBarButtonLabelSpecs(C18376R.dimen.toolbar__action__label__font_size, C18376R.dimen.toolbar__action__label__font_line_height, C18376R.integer.toolbar__action__label__font_weight), Integer.valueOf(C18376R.dimen.toolbar__action__spacing_inner_horiz), Integer.valueOf(C18376R.dimen.toolbar__action__corner_radius), Integer.valueOf(C18376R.dimen.toolbar__floating__shadow_elevation), 2, null));

    /* renamed from: g */
    public static final /* synthetic */ EnumC54960i[] f217419g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f217420h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSToolBarButtonSpecs dimens;

    static {
        EnumC54960i[] enumC54960iArrM171065a = m171065a();
        f217419g = enumC54960iArrM171065a;
        f217420h = EnumEntriesKt.m123683a(enumC54960iArrM171065a);
    }

    public EnumC54960i(String str, int i14, EGDSToolBarButtonSpecs eGDSToolBarButtonSpecs) {
        this.dimens = eGDSToolBarButtonSpecs;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC54960i[] m171065a() {
        return new EnumC54960i[]{f217417e, f217418f};
    }

    public static EnumC54960i valueOf(String str) {
        return (EnumC54960i) Enum.valueOf(EnumC54960i.class, str);
    }

    public static EnumC54960i[] values() {
        return (EnumC54960i[]) f217419g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSToolBarButtonSpecs getDimens() {
        return this.dimens;
    }
}
