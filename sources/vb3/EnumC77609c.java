package vb3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expediagroup.egds.components.core.C18376R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21585p;
import db3.EGDSColorTheme;
import io.ably.lib.transport.Defaults;
import jb3.C36377f;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSBadgeTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b(\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\bH\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\bH\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u0004\u0018\u00010\bH\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\fj\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u000bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00060"}, m122960d2 = {"Lvb3/c;", "", "", "backgroundColor", "iconFillColor", OTUXParamsKeys.OT_UX_TEXT_COLOR, "<init>", "(Ljava/lang/String;IILjava/lang/Integer;I)V", "Landroidx/compose/ui/graphics/Color;", "b", "(Landroidx/compose/runtime/a;I)J", "l", "i", "(Landroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/Color;", "d", "I", "getBackgroundColor", "()I", "e", "Ljava/lang/Integer;", "getIconFillColor", "()Ljava/lang/Integer;", PhoneLaunchActivity.TAG, "getTextColor", "g", "h", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vb3.c */
/* loaded from: classes7.dex */
public final class EnumC77609c {

    /* renamed from: G */
    public static final /* synthetic */ EnumC77609c[] f316473G;

    /* renamed from: H */
    public static final /* synthetic */ EnumEntries f316474H;

    /* renamed from: d, reason: from kotlin metadata */
    public final int backgroundColor;

    /* renamed from: e, reason: from kotlin metadata */
    public final Integer iconFillColor;

    /* renamed from: f, reason: from kotlin metadata */
    public final int textColor;

    /* renamed from: g */
    public static final EnumC77609c f316475g = new EnumC77609c("STANDARD", 0, C18376R.color.badge__utility_standard__background_color, Integer.valueOf(C18376R.color.badge__utility_standard__icon__fill_color), C18376R.color.badge__utility_standard__text_color);

    /* renamed from: h */
    public static final EnumC77609c f316476h = new EnumC77609c("EMPHASIS", 1, C18376R.color.badge__utility_emphasis__background_color, Integer.valueOf(C18376R.color.badge__utility_emphasis__icon__fill_color), C18376R.color.badge__utility_emphasis__text_color);

    /* renamed from: i */
    public static final EnumC77609c f316477i = new EnumC77609c("INFO", 2, C18376R.color.badge__info__background_color, Integer.valueOf(C18376R.color.badge__info__icon__fill_color), C18376R.color.badge__info__text_color);

    /* renamed from: j */
    public static final EnumC77609c f316478j = new EnumC77609c("FEATURED", 3, C18376R.color.badge__featured__background_color, Integer.valueOf(C18376R.color.badge__featured__icon__fill_color), C18376R.color.badge__featured__text_color);

    /* renamed from: k */
    public static final EnumC77609c f316479k = new EnumC77609c(BranchConstants.BRAND_KEYWORD, 4, C18376R.color.badge__brand__background_color, Integer.valueOf(C18376R.color.badge__brand__icon__fill_color), C18376R.color.badge__brand__text_color);

    /* renamed from: l */
    public static final EnumC77609c f316480l = new EnumC77609c("WARNING", 5, C18376R.color.badge__warning__background_color, Integer.valueOf(C18376R.color.badge__warning__icon__fill_color), C18376R.color.badge__warning__text_color);

    /* renamed from: m */
    public static final EnumC77609c f316481m = new EnumC77609c("POSITIVE", 6, C18376R.color.badge__positive__background_color, Integer.valueOf(C18376R.color.badge__positive__icon__fill_color), C18376R.color.badge__positive__text_color);

    /* renamed from: n */
    public static final EnumC77609c f316482n = new EnumC77609c("LOYALTY_EXTRA_HIGH_TIER", 7, C18376R.color.badge__loyalty__extra_high_tier__background_color, Integer.valueOf(C18376R.color.badge__loyalty__extra_high_tier__icon__fill_color), C18376R.color.badge__loyalty__extra_high_tier__text_color);

    /* renamed from: o */
    public static final EnumC77609c f316483o = new EnumC77609c("LOYALTY_HIGH_TIER", 8, C18376R.color.badge__loyalty__high_tier__background_color, Integer.valueOf(C18376R.color.badge__loyalty__high_tier__icon__fill_color), C18376R.color.badge__loyalty__high_tier__text_color);

    /* renamed from: p */
    public static final EnumC77609c f316484p = new EnumC77609c("LOYALTY_MIDDLE_TIER", 9, C18376R.color.badge__loyalty__middle_tier__background_color, Integer.valueOf(C18376R.color.badge__loyalty__middle_tier__icon__fill_color), C18376R.color.badge__loyalty__middle_tier__text_color);

    /* renamed from: q */
    public static final EnumC77609c f316485q = new EnumC77609c("LOYALTY_LOW_TIER", 10, C18376R.color.badge__loyalty__low_tier__background_color, Integer.valueOf(C18376R.color.badge__loyalty__low_tier__icon__fill_color), C18376R.color.badge__loyalty__low_tier__text_color);

    /* renamed from: r */
    public static final EnumC77609c f316486r = new EnumC77609c("GLOBAL_LOYALTY_EXTRA_HIGH_TIER", 11, C18376R.color.badge__global_loyalty__extra_high_tier__background_color, Integer.valueOf(C18376R.color.badge__global_loyalty__extra_high_tier__icon__fill_color), C18376R.color.badge__global_loyalty__extra_high_tier__text_color);

    /* renamed from: s */
    public static final EnumC77609c f316487s = new EnumC77609c("GLOBAL_LOYALTY_HIGH_TIER", 12, C18376R.color.badge__global_loyalty__high_tier__background_color, Integer.valueOf(C18376R.color.badge__global_loyalty__high_tier__icon__fill_color), C18376R.color.badge__global_loyalty__high_tier__text_color);

    /* renamed from: t */
    public static final EnumC77609c f316488t = new EnumC77609c("GLOBAL_LOYALTY_MIDDLE_TIER", 13, C18376R.color.badge__global_loyalty__middle_tier__background_color, Integer.valueOf(C18376R.color.badge__global_loyalty__middle_tier__icon__fill_color), C18376R.color.badge__global_loyalty__middle_tier__text_color);

    /* renamed from: u */
    public static final EnumC77609c f316489u = new EnumC77609c("GLOBAL_LOYALTY_LOW_TIER", 14, C18376R.color.badge__global_loyalty__low_tier__background_color, Integer.valueOf(C18376R.color.badge__global_loyalty__low_tier__icon__fill_color), C18376R.color.badge__global_loyalty__low_tier__text_color);

    /* renamed from: v */
    public static final EnumC77609c f316490v = new EnumC77609c(Constants.HOTEL_FILTER_VIP_VALUE, 15, C18376R.color.badge__program__vip__background_color, null, C18376R.color.badge__program__vip__text_color);

    /* renamed from: w */
    public static final EnumC77609c f316491w = new EnumC77609c("DEAL_GENERIC", 16, C18376R.color.badge__program__deal__background_color, Integer.valueOf(C18376R.color.badge__program__deal__icon__fill_color), C18376R.color.badge__program__deal__text_color);

    /* renamed from: x */
    public static final EnumC77609c f316492x = new EnumC77609c("DEAL_MEMBER", 17, C18376R.color.badge__program__member__background_color, Integer.valueOf(C18376R.color.badge__program__member__icon__fill_color), C18376R.color.badge__program__member__text_color);

    /* renamed from: y */
    public static final EnumC77609c f316493y = new EnumC77609c("DEAL_BUNDLED", 18, C18376R.color.badge__program__trip_savings__background_color, Integer.valueOf(C18376R.color.badge__program__trip_savings__icon__fill_color), C18376R.color.badge__program__trip_savings__text_color);

    /* renamed from: z */
    public static final EnumC77609c f316494z = new EnumC77609c("SUPPLIER_PROMO", 19, C18376R.color.badge__program__supplier_promo__background_color, Integer.valueOf(C18376R.color.badge__program__supplier_promo__icon__fill_color), C18376R.color.badge__program__supplier_promo__text_color);

    /* renamed from: A */
    public static final EnumC77609c f316467A = new EnumC77609c("VMC", 20, C18376R.color.badge__program__virtual_market_coach__background_color, null, C18376R.color.badge__program__virtual_market_coach__text_color);

    /* renamed from: B */
    public static final EnumC77609c f316468B = new EnumC77609c("UNREAD", 21, C18376R.color.badge__notification__unread__background_color, null, C18376R.color.badge__notification__count__unread__text_color);

    /* renamed from: C */
    public static final EnumC77609c f316469C = new EnumC77609c("ACTIVITY", 22, C18376R.color.badge__notification__activity__background_color, null, C18376R.color.badge__notification__count__activity__text_color);

    /* renamed from: D */
    public static final EnumC77609c f316470D = new EnumC77609c("ACTION", 23, C18376R.color.badge__notification__action__background_color, null, C18376R.color.badge__notification__count__action__text_color);

    /* renamed from: E */
    public static final EnumC77609c f316471E = new EnumC77609c(OneKeyLoyaltyFragment.DEFAULT, 24, C18376R.color.badge__notification__default__background_color, null, C18376R.color.badge__notification__count__default__text_color);

    /* renamed from: F */
    public static final EnumC77609c f316472F = new EnumC77609c("INVERSE", 25, C18376R.color.badge__notification__inverse__background_color, null, C18376R.color.badge__notification__count__inverse__text_color);

    /* compiled from: EGDSBadgeTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vb3.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f316498a;

        static {
            int[] iArr = new int[EnumC77609c.values().length];
            try {
                iArr[EnumC77609c.f316475g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC77609c.f316476h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC77609c.f316478j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC77609c.f316480l.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC77609c.f316481m.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC77609c.f316477i.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC77609c.f316469C.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC77609c.f316468B.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC77609c.f316471E.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC77609c.f316470D.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC77609c.f316472F.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f316498a = iArr;
        }
    }

    static {
        EnumC77609c[] enumC77609cArrM243473a = m243473a();
        f316473G = enumC77609cArrM243473a;
        f316474H = EnumEntriesKt.m123683a(enumC77609cArrM243473a);
    }

    public EnumC77609c(String str, int i14, int i15, Integer num, int i16) {
        this.backgroundColor = i15;
        this.iconFillColor = num;
        this.textColor = i16;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77609c[] m243473a() {
        return new EnumC77609c[]{f316475g, f316476h, f316477i, f316478j, f316479k, f316480l, f316481m, f316482n, f316483o, f316484p, f316485q, f316486r, f316487s, f316488t, f316489u, f316490v, f316491w, f316492x, f316493y, f316494z, f316467A, f316468B, f316469C, f316470D, f316471E, f316472F};
    }

    public static EnumC77609c valueOf(String str) {
        return (EnumC77609c) Enum.valueOf(EnumC77609c.class, str);
    }

    public static EnumC77609c[] values() {
        return (EnumC77609c[]) f316473G.clone();
    }

    /* renamed from: b */
    public final long m243474b(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM108770a;
        interfaceC3048a.mo12271u(-797042226);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-797042226, i14, -1, "com.expediagroup.egds.components.core.model.badge.EGDSBadgeTheme.backgroundColor (EGDSBadgeTheme.kt:146)");
        }
        EGDSColorTheme c21572c = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        switch (a.f316498a[ordinal()]) {
            case 1:
                interfaceC3048a.mo12271u(-473986433);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getSurfaceContainer()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.backgroundColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 2:
                interfaceC3048a.mo12271u(-473907135);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getInverseSurface()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.backgroundColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 3:
                interfaceC3048a.mo12271u(-473829945);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getFeatured()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.backgroundColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 4:
                interfaceC3048a.mo12271u(-473759513);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getCritical()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.backgroundColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 5:
                interfaceC3048a.mo12271u(-473688089);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getPositive()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.backgroundColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 6:
                interfaceC3048a.mo12271u(-473620757);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getInfo()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.backgroundColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 7:
                interfaceC3048a.mo12271u(-473553177);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getCritical()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.backgroundColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 8:
                interfaceC3048a.mo12271u(-473483706);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getSecondary()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.backgroundColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 9:
                interfaceC3048a.mo12271u(-473412127);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getInverseSurface()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.backgroundColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 10:
                interfaceC3048a.mo12271u(-473336890);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getSecondary()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.backgroundColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 11:
                interfaceC3048a.mo12271u(-473265528);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getSurface()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.backgroundColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            default:
                interfaceC3048a.mo12271u(-15263853);
                jM108770a = C36377f.m108770a(this.backgroundColor, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    /* renamed from: i */
    public final Color m243475i(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(775495769);
        if (C3049b.m12463J()) {
            C3049b.m12472S(775495769, i14, -1, "com.expediagroup.egds.components.core.model.badge.EGDSBadgeTheme.iconColor (EGDSBadgeTheme.kt:185)");
        }
        EGDSColorTheme c21572c = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        switch (a.f316498a[ordinal()]) {
            case 1:
                interfaceC3048a.mo12271u(298939698);
                Color colorM13116j = c21572c != null ? Color.m13116j(c21572c.getOnSurface()) : null;
                if (colorM13116j == null) {
                    Integer num = this.iconFillColor;
                    if (num != null) {
                        colorM13116j = Color.m13116j(C36377f.m108770a(num.intValue(), interfaceC3048a, 0));
                    }
                } else {
                    colorM13116j = colorM13116j;
                }
                interfaceC3048a.mo12262r();
                break;
            case 2:
                interfaceC3048a.mo12271u(299011339);
                Color colorM13116j2 = c21572c != null ? Color.m13116j(c21572c.getInverseOnSurface()) : null;
                if (colorM13116j2 == null) {
                    Integer num2 = this.iconFillColor;
                    if (num2 != null) {
                        colorM13116j = Color.m13116j(C36377f.m108770a(num2.intValue(), interfaceC3048a, 0));
                    }
                } else {
                    colorM13116j = colorM13116j2;
                }
                interfaceC3048a.mo12262r();
                break;
            case 3:
                interfaceC3048a.mo12271u(299089521);
                Color colorM13116j3 = c21572c != null ? Color.m13116j(c21572c.getOnFeatured()) : null;
                if (colorM13116j3 == null) {
                    Integer num3 = this.iconFillColor;
                    if (num3 != null) {
                        colorM13116j = Color.m13116j(C36377f.m108770a(num3.intValue(), interfaceC3048a, 0));
                    }
                } else {
                    colorM13116j = colorM13116j3;
                }
                interfaceC3048a.mo12262r();
                break;
            case 4:
                interfaceC3048a.mo12271u(299160945);
                Color colorM13116j4 = c21572c != null ? Color.m13116j(c21572c.getOnCritical()) : null;
                if (colorM13116j4 == null) {
                    Integer num4 = this.iconFillColor;
                    if (num4 != null) {
                        colorM13116j = Color.m13116j(C36377f.m108770a(num4.intValue(), interfaceC3048a, 0));
                    }
                } else {
                    colorM13116j = colorM13116j4;
                }
                interfaceC3048a.mo12262r();
                break;
            case 5:
                interfaceC3048a.mo12271u(299233361);
                Color colorM13116j5 = c21572c != null ? Color.m13116j(c21572c.getOnPositive()) : null;
                if (colorM13116j5 == null) {
                    Integer num5 = this.iconFillColor;
                    if (num5 != null) {
                        colorM13116j = Color.m13116j(C36377f.m108770a(num5.intValue(), interfaceC3048a, 0));
                    }
                } else {
                    colorM13116j = colorM13116j5;
                }
                interfaceC3048a.mo12262r();
                break;
            case 6:
                interfaceC3048a.mo12271u(299301685);
                Color colorM13116j6 = c21572c != null ? Color.m13116j(c21572c.getOnInfo()) : null;
                if (colorM13116j6 == null) {
                    Integer num6 = this.iconFillColor;
                    if (num6 != null) {
                        colorM13116j = Color.m13116j(C36377f.m108770a(num6.intValue(), interfaceC3048a, 0));
                    }
                } else {
                    colorM13116j = colorM13116j6;
                }
                interfaceC3048a.mo12262r();
                break;
            default:
                interfaceC3048a.mo12271u(299384858);
                Integer num7 = this.iconFillColor;
                colorM13116j = num7 != null ? Color.m13116j(C36377f.m108770a(num7.intValue(), interfaceC3048a, 0)) : null;
                interfaceC3048a.mo12262r();
                break;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return colorM13116j;
    }

    /* renamed from: l */
    public final long m243476l(InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM108770a;
        interfaceC3048a.mo12271u(-45388275);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-45388275, i14, -1, "com.expediagroup.egds.components.core.model.badge.EGDSBadgeTheme.textColor (EGDSBadgeTheme.kt:166)");
        }
        EGDSColorTheme c21572c = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        switch (a.f316498a[ordinal()]) {
            case 1:
                interfaceC3048a.mo12271u(-1604437141);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getOnSurface()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.textColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 2:
                interfaceC3048a.mo12271u(-1604370460);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getInverseOnSurface()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.textColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 3:
                interfaceC3048a.mo12271u(-1604297238);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getOnFeatured()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.textColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 4:
                interfaceC3048a.mo12271u(-1604230774);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getOnCritical()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.textColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 5:
                interfaceC3048a.mo12271u(-1604163318);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getOnPositive()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.textColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 6:
                interfaceC3048a.mo12271u(-1604099954);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getOnInfo()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.textColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 7:
                interfaceC3048a.mo12271u(-1604036342);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getOnCritical()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.textColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 8:
                interfaceC3048a.mo12271u(-1603970839);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getOnSecondary()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.textColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 9:
                interfaceC3048a.mo12271u(-1603903228);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getInverseOnSurface()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.textColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 10:
                interfaceC3048a.mo12271u(-1603831959);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getOnSecondary()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.textColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 11:
                interfaceC3048a.mo12271u(-1603764565);
                colorM13116j = c21572c != null ? Color.m13116j(c21572c.getOnSurface()) : null;
                jM108770a = colorM13116j == null ? C36377f.m108770a(this.textColor, interfaceC3048a, 0) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            default:
                interfaceC3048a.mo12271u(-190279212);
                jM108770a = C36377f.m108770a(this.textColor, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }
}
