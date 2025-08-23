package uh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CustomToolbarButton.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Luh2/u;", "", "Luh2/x;", "dimens", "<init>", "(Ljava/lang/String;ILuh2/x;)V", "d", "Luh2/x;", "b", "()Luh2/x;", "e", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uh2.u */
/* loaded from: classes19.dex */
public final class EnumC75659u {

    /* renamed from: e */
    public static final EnumC75659u f306474e = new EnumC75659u("ICON_ONLY_BUTTON", 0, new EGDSToolBarButtonSpecs(C75650l.f306450a, Integer.valueOf(C75650l.f306450a), new EGDSToolBarButtonIconSpecs(C18376R.dimen.toolbar__icon__sizing, 0, 2, null), null, null, Integer.valueOf(C18376R.dimen.toolbar__action__icon_only__corner_radius), Integer.valueOf(C18376R.dimen.toolbar__floating__shadow_elevation), 24, null));

    /* renamed from: f */
    public static final EnumC75659u f306475f = new EnumC75659u("LEADING_ICON_BUTTON", 1, new EGDSToolBarButtonSpecs(C75650l.f306450a, null, new EGDSToolBarButtonIconSpecs(C18376R.dimen.toolbar__icon__sizing, C18376R.dimen.toolbar__action__content__spacing_between), new EGDSToolBarButtonLabelSpecs(C18376R.dimen.toolbar__action__label__font_size, C18376R.dimen.toolbar__action__label__font_line_height, C18376R.integer.toolbar__action__label__font_weight), Integer.valueOf(C18376R.dimen.toolbar__action__spacing_inner_horiz), Integer.valueOf(C18376R.dimen.toolbar__action__corner_radius), Integer.valueOf(C18376R.dimen.toolbar__floating__shadow_elevation), 2, null));

    /* renamed from: g */
    public static final /* synthetic */ EnumC75659u[] f306476g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f306477h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSToolBarButtonSpecs dimens;

    static {
        EnumC75659u[] enumC75659uArrM237054a = m237054a();
        f306476g = enumC75659uArrM237054a;
        f306477h = EnumEntriesKt.m123683a(enumC75659uArrM237054a);
    }

    public EnumC75659u(String str, int i14, EGDSToolBarButtonSpecs eGDSToolBarButtonSpecs) {
        this.dimens = eGDSToolBarButtonSpecs;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC75659u[] m237054a() {
        return new EnumC75659u[]{f306474e, f306475f};
    }

    public static EnumC75659u valueOf(String str) {
        return (EnumC75659u) Enum.valueOf(EnumC75659u.class, str);
    }

    public static EnumC75659u[] values() {
        return (EnumC75659u[]) f306476g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSToolBarButtonSpecs getDimens() {
        return this.dimens;
    }
}
