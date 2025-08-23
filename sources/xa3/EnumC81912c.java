package xa3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18515R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ScrimTextStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lxa3/c;", "", "", OTUXParamsKeys.OT_UX_FONT_SIZE, "fontWeight", "<init>", "(Ljava/lang/String;III)V", "d", "I", "b", "()I", "e", "i", PhoneLaunchActivity.TAG, "g", "h", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xa3.c */
/* loaded from: classes7.dex */
public final class EnumC81912c {

    /* renamed from: f */
    public static final EnumC81912c f338773f = new EnumC81912c("BOTTOM_DISPLAY_TITLE", 0, C18515R.dimen.scrim__bottom__display_title__font_size, C18515R.integer.scrim__bottom__display_title__font_weight);

    /* renamed from: g */
    public static final EnumC81912c f338774g = new EnumC81912c("BOTTOM_TITLE", 1, C18515R.dimen.scrim__bottom__title__font_size, C18515R.integer.scrim__bottom__title__font_weight);

    /* renamed from: h */
    public static final EnumC81912c f338775h = new EnumC81912c("BOTTOM_SUBTITLE", 2, C18515R.dimen.scrim__bottom__subtitle__font_size, C18515R.integer.scrim__bottom__subtitle__font_weight);

    /* renamed from: i */
    public static final /* synthetic */ EnumC81912c[] f338776i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f338777j;

    /* renamed from: d, reason: from kotlin metadata */
    public final int fontSize;

    /* renamed from: e, reason: from kotlin metadata */
    public final int fontWeight;

    static {
        EnumC81912c[] enumC81912cArrM259407a = m259407a();
        f338776i = enumC81912cArrM259407a;
        f338777j = EnumEntriesKt.m123683a(enumC81912cArrM259407a);
    }

    public EnumC81912c(String str, int i14, int i15, int i16) {
        this.fontSize = i15;
        this.fontWeight = i16;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81912c[] m259407a() {
        return new EnumC81912c[]{f338773f, f338774g, f338775h};
    }

    public static EnumC81912c valueOf(String str) {
        return (EnumC81912c) Enum.valueOf(EnumC81912c.class, str);
    }

    public static EnumC81912c[] values() {
        return (EnumC81912c[]) f338776i.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getFontSize() {
        return this.fontSize;
    }

    /* renamed from: i, reason: from getter */
    public final int getFontWeight() {
        return this.fontWeight;
    }
}
