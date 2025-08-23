package vb3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C72522f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p724x1.TextStyle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSBadgeSize.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B;\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u001a\u0010\u0011j\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, m122960d2 = {"Lvb3/b;", "", "", OTUXParamsKeys.OT_UX_HEIGHT, "paddingVertical", "paddingHorizontal", "fontLineHeight", OTUXParamsKeys.OT_UX_FONT_SIZE, "fontWeight", "<init>", "(Ljava/lang/String;IIIIIII)V", "Lx1/v0;", "b", "(Landroidx/compose/runtime/a;I)Lx1/v0;", "d", "I", "p", "()I", "e", "r", PhoneLaunchActivity.TAG, "q", "g", "i", "h", "l", "m", "j", "k", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vb3.b */
/* loaded from: classes7.dex */
public final class EnumC77608b {

    /* renamed from: j */
    public static final EnumC77608b f316456j = new EnumC77608b("SMALL", 0, C18376R.dimen.badge__small__sizing_height, C18376R.dimen.spacing__0x__half, C18376R.dimen.badge__small__spacing_inner_horiz, C18376R.dimen.badge__small__font_line_height, C18376R.dimen.badge__small__font_size, 0, 32, null);

    /* renamed from: k */
    public static final EnumC77608b f316457k = new EnumC77608b("LARGE", 1, C18376R.dimen.badge__large__sizing_height, C18376R.dimen.spacing__1x, C18376R.dimen.badge__large__spacing_inner_horiz, C18376R.dimen.badge__large__font_line_height, C18376R.dimen.badge__large__font_size, 0, 32, null);

    /* renamed from: l */
    public static final /* synthetic */ EnumC77608b[] f316458l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f316459m;

    /* renamed from: d, reason: from kotlin metadata */
    public final int height;

    /* renamed from: e, reason: from kotlin metadata */
    public final int paddingVertical;

    /* renamed from: f, reason: from kotlin metadata */
    public final int paddingHorizontal;

    /* renamed from: g, reason: from kotlin metadata */
    public final int fontLineHeight;

    /* renamed from: h, reason: from kotlin metadata */
    public final int fontSize;

    /* renamed from: i, reason: from kotlin metadata */
    public final int fontWeight;

    /* compiled from: EGDSBadgeSize.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vb3.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f316466a;

        static {
            int[] iArr = new int[EnumC77608b.values().length];
            try {
                iArr[EnumC77608b.f316456j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC77608b.f316457k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f316466a = iArr;
        }
    }

    static {
        EnumC77608b[] enumC77608bArrM243465a = m243465a();
        f316458l = enumC77608bArrM243465a;
        f316459m = EnumEntriesKt.m123683a(enumC77608bArrM243465a);
    }

    public EnumC77608b(String str, int i14, int i15, int i16, int i17, int i18, int i19, int i24) {
        this.height = i15;
        this.paddingVertical = i16;
        this.paddingHorizontal = i17;
        this.fontLineHeight = i18;
        this.fontSize = i19;
        this.fontWeight = i24;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77608b[] m243465a() {
        return new EnumC77608b[]{f316456j, f316457k};
    }

    public static EnumC77608b valueOf(String str) {
        return (EnumC77608b) Enum.valueOf(EnumC77608b.class, str);
    }

    public static EnumC77608b[] values() {
        return (EnumC77608b[]) f316458l.clone();
    }

    @NotNull
    /* renamed from: b */
    public final TextStyle m243466b(InterfaceC3048a interfaceC3048a, int i14) {
        TextStyle textStyleM228500i;
        interfaceC3048a.mo12271u(-2135431436);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2135431436, i14, -1, "com.expediagroup.egds.components.core.model.badge.EGDSBadgeSize.fontStyle (EGDSBadgeSize.kt:31)");
        }
        int i15 = a.f316466a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-493290553);
            textStyleM228500i = C72522f.f292892a.m228500i(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(-493329383);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-493288921);
            textStyleM228500i = C72522f.f292892a.m228496g(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM228500i;
    }

    /* renamed from: i, reason: from getter */
    public final int getFontLineHeight() {
        return this.fontLineHeight;
    }

    /* renamed from: l, reason: from getter */
    public final int getFontSize() {
        return this.fontSize;
    }

    /* renamed from: m, reason: from getter */
    public final int getFontWeight() {
        return this.fontWeight;
    }

    /* renamed from: p, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* renamed from: q, reason: from getter */
    public final int getPaddingHorizontal() {
        return this.paddingHorizontal;
    }

    /* renamed from: r, reason: from getter */
    public final int getPaddingVertical() {
        return this.paddingVertical;
    }

    public /* synthetic */ EnumC77608b(String str, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, i15, i16, i17, i18, i19, (i25 & 32) != 0 ? C18376R.integer.badge__large__font_weight : i24);
    }
}
