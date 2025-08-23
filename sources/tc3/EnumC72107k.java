package tc3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSLinkType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Ltc3/k;", "", "Ltc3/e;", "colors", "<init>", "(Ljava/lang/String;ILtc3/e;)V", "d", "Ltc3/e;", "b", "()Ltc3/e;", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: tc3.k */
/* loaded from: classes7.dex */
public final class EnumC72107k {

    /* renamed from: e */
    public static final EnumC72107k f289116e = new EnumC72107k(OneKeyLoyaltyFragment.DEFAULT, 0, new EGDSLinkColorStates(new EGDSLinkColors(C18376R.color.link__default__text_color, C18376R.color.link__default__icon__fill_color, C18376R.color.text_default), new EGDSLinkColors(C18376R.color.link__visited__text_color, C18376R.color.link__visited__icon__fill_color, C18376R.color.text_default)));

    /* renamed from: f */
    public static final EnumC72107k f289117f;

    /* renamed from: g */
    public static final /* synthetic */ EnumC72107k[] f289118g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f289119h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSLinkColorStates colors;

    static {
        int i14 = C18376R.color.link__inverse__text_color;
        f289117f = new EnumC72107k("INVERSE", 1, new EGDSLinkColorStates(new EGDSLinkColors(i14, C18376R.color.link__inverse__icon__fill_color, i14), null, 2, null));
        EnumC72107k[] enumC72107kArrM225020a = m225020a();
        f289118g = enumC72107kArrM225020a;
        f289119h = EnumEntriesKt.m123683a(enumC72107kArrM225020a);
    }

    public EnumC72107k(String str, int i14, EGDSLinkColorStates eGDSLinkColorStates) {
        this.colors = eGDSLinkColorStates;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC72107k[] m225020a() {
        return new EnumC72107k[]{f289116e, f289117f};
    }

    public static EnumC72107k valueOf(String str) {
        return (EnumC72107k) Enum.valueOf(EnumC72107k.class, str);
    }

    public static EnumC72107k[] values() {
        return (EnumC72107k[]) f289118g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSLinkColorStates getColors() {
        return this.colors;
    }
}
