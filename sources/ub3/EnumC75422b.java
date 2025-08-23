package ub3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C72522f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p724x1.TextStyle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSAvatarAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B=\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cj\u0002\b\u001ej\u0002\b\u001fj\u0002\b\u0010j\u0002\b\u001b¨\u0006 "}, m122960d2 = {"Lub3/b;", "", "", "avatarSize", "iconSize", OTUXParamsKeys.OT_UX_FONT_SIZE, "lineHeight", "fontWeight", "groupedWidth", "<init>", "(Ljava/lang/String;IIIIIILjava/lang/Integer;)V", "d", "I", "b", "()I", "e", "l", PhoneLaunchActivity.TAG, "getFontSize", "g", "getLineHeight", "h", "getFontWeight", "i", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Lx1/v0;", "m", "(Landroidx/compose/runtime/a;I)Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "j", "k", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ub3.b */
/* loaded from: classes7.dex */
public final class EnumC75422b {

    /* renamed from: j */
    public static final EnumC75422b f305394j = new EnumC75422b("SMALL", 0, C18376R.dimen.avatar__small__sizing, C18376R.dimen.avatar__small__icon__sizing, C18376R.dimen.avatar__small__font_size, C18376R.dimen.avatar__small__font_line_height, C18376R.integer.avatar__small__font_weight, Integer.valueOf(C18376R.dimen.avatar__group__small_item__sizing_width));

    /* renamed from: k */
    public static final EnumC75422b f305395k = new EnumC75422b("MEDIUM", 1, C18376R.dimen.avatar__medium__sizing, C18376R.dimen.avatar__medium__icon__sizing, C18376R.dimen.avatar__medium__font_size, C18376R.dimen.avatar__medium__font_line_height, C18376R.integer.avatar__medium__font_weight, Integer.valueOf(C18376R.dimen.avatar__group__medium_item__sizing_width));

    /* renamed from: l */
    public static final EnumC75422b f305396l = new EnumC75422b("LARGE", 2, C18376R.dimen.avatar__large__sizing, C18376R.dimen.avatar__large__icon__sizing, C18376R.dimen.avatar__large__font_size, C18376R.dimen.avatar__large__font_line_height, C18376R.integer.avatar__large__font_weight, Integer.valueOf(C18376R.dimen.avatar__group__large_item__sizing_width));

    /* renamed from: m */
    public static final EnumC75422b f305397m = new EnumC75422b("EXTRA_LARGE", 3, C18376R.dimen.avatar__extra_large__sizing, C18376R.dimen.avatar__extra_large__icon__sizing, C18376R.dimen.avatar__extra_large__font_size, C18376R.dimen.avatar__extra_large__font_line_height, C18376R.integer.avatar__extra_large__font_weight, null, 32, null);

    /* renamed from: n */
    public static final /* synthetic */ EnumC75422b[] f305398n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f305399o;

    /* renamed from: d, reason: from kotlin metadata */
    public final int avatarSize;

    /* renamed from: e, reason: from kotlin metadata */
    public final int iconSize;

    /* renamed from: f, reason: from kotlin metadata */
    public final int fontSize;

    /* renamed from: g, reason: from kotlin metadata */
    public final int lineHeight;

    /* renamed from: h, reason: from kotlin metadata */
    public final int fontWeight;

    /* renamed from: i, reason: from kotlin metadata */
    public final Integer groupedWidth;

    /* compiled from: EGDSAvatarAttributes.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ub3.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f305406a;

        static {
            int[] iArr = new int[EnumC75422b.values().length];
            try {
                iArr[EnumC75422b.f305394j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC75422b.f305395k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC75422b.f305396l.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC75422b.f305397m.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f305406a = iArr;
        }
    }

    static {
        EnumC75422b[] enumC75422bArrM236542a = m236542a();
        f305398n = enumC75422bArrM236542a;
        f305399o = EnumEntriesKt.m123683a(enumC75422bArrM236542a);
    }

    public EnumC75422b(String str, int i14, int i15, int i16, int i17, int i18, int i19, Integer num) {
        this.avatarSize = i15;
        this.iconSize = i16;
        this.fontSize = i17;
        this.lineHeight = i18;
        this.fontWeight = i19;
        this.groupedWidth = num;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC75422b[] m236542a() {
        return new EnumC75422b[]{f305394j, f305395k, f305396l, f305397m};
    }

    public static EnumC75422b valueOf(String str) {
        return (EnumC75422b) Enum.valueOf(EnumC75422b.class, str);
    }

    public static EnumC75422b[] values() {
        return (EnumC75422b[]) f305398n.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getAvatarSize() {
        return this.avatarSize;
    }

    /* renamed from: i, reason: from getter */
    public final Integer getGroupedWidth() {
        return this.groupedWidth;
    }

    /* renamed from: l, reason: from getter */
    public final int getIconSize() {
        return this.iconSize;
    }

    @JvmName
    @NotNull
    /* renamed from: m */
    public final TextStyle m236546m(InterfaceC3048a interfaceC3048a, int i14) {
        TextStyle textStyleM228494f;
        interfaceC3048a.mo12271u(-537569551);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-537569551, i14, -1, "com.expediagroup.egds.components.core.model.avatar.EGDSAvatarSize.<get-textStyle> (EGDSAvatarAttributes.kt:65)");
        }
        int i15 = a.f305406a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(449303979);
            textStyleM228494f = C72522f.f292892a.m228494f(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(449305804);
            textStyleM228494f = C72522f.f292892a.m228492e(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(449307627);
            textStyleM228494f = C72522f.f292892a.m228490d(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 4) {
                interfaceC3048a.mo12271u(449232572);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(449309616);
            textStyleM228494f = C72522f.f292892a.m228488c(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM228494f;
    }

    public /* synthetic */ EnumC75422b(String str, int i14, int i15, int i16, int i17, int i18, int i19, Integer num, int i24, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, i15, i16, i17, i18, i19, (i24 & 32) != 0 ? null : num);
    }
}
