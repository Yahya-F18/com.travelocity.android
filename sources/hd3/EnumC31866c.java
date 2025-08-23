package hd3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expediagroup.egds.components.core.C18376R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSStepInputAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0011\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\nj\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lhd3/c;", "", "", OTUXParamsKeys.OT_UX_BORDER_WIDTH, OTUXParamsKeys.OT_UX_BORDER_COLOR, OTUXParamsKeys.OT_UX_ICON_COLOR, "<init>", "(Ljava/lang/String;IIII)V", "d", "I", "i", "()I", "e", "b", PhoneLaunchActivity.TAG, "l", "g", "h", "j", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: hd3.c */
/* loaded from: classes7.dex */
public final class EnumC31866c {

    /* renamed from: g */
    public static final EnumC31866c f119793g = new EnumC31866c(Constants.AMENITY_STATE_DISABLED, 0, C18376R.dimen.step_input__button__default__border_width, C18376R.color.step_input__button__default__border_color, C18376R.color.step_input__button__default__icon__fill_color);

    /* renamed from: h */
    public static final EnumC31866c f119794h = new EnumC31866c("ACTIVE", 1, C18376R.dimen.step_input__button__active__border_width, C18376R.color.step_input__button__active__border_color, C18376R.color.step_input__button__active__icon__fill_color);

    /* renamed from: i */
    public static final EnumC31866c f119795i = new EnumC31866c(OneKeyLoyaltyFragment.DEFAULT, 2, C18376R.dimen.step_input__button__default__border_width, C18376R.color.step_input__button__default__border_color, C18376R.color.step_input__button__default__icon__fill_color);

    /* renamed from: j */
    public static final EnumC31866c f119796j = new EnumC31866c("FOCUSED", 3, C18376R.dimen.step_input__button__focus__border_width, C18376R.color.step_input__button__focus__border_color, C18376R.color.step_input__icon__focus__fill_color);

    /* renamed from: k */
    public static final /* synthetic */ EnumC31866c[] f119797k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f119798l;

    /* renamed from: d, reason: from kotlin metadata */
    public final int borderWidth;

    /* renamed from: e, reason: from kotlin metadata */
    public final int borderColor;

    /* renamed from: f, reason: from kotlin metadata */
    public final int iconColor;

    static {
        EnumC31866c[] enumC31866cArrM94550a = m94550a();
        f119797k = enumC31866cArrM94550a;
        f119798l = EnumEntriesKt.m123683a(enumC31866cArrM94550a);
    }

    public EnumC31866c(String str, int i14, int i15, int i16, int i17) {
        this.borderWidth = i15;
        this.borderColor = i16;
        this.iconColor = i17;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC31866c[] m94550a() {
        return new EnumC31866c[]{f119793g, f119794h, f119795i, f119796j};
    }

    public static EnumC31866c valueOf(String str) {
        return (EnumC31866c) Enum.valueOf(EnumC31866c.class, str);
    }

    public static EnumC31866c[] values() {
        return (EnumC31866c[]) f119797k.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getBorderColor() {
        return this.borderColor;
    }

    /* renamed from: i, reason: from getter */
    public final int getBorderWidth() {
        return this.borderWidth;
    }

    /* renamed from: l, reason: from getter */
    public final int getIconColor() {
        return this.iconColor;
    }
}
