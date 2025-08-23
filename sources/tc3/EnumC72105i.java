package tc3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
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
/* compiled from: EGDSLinkSize.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\b8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\b8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, m122960d2 = {"Ltc3/i;", "", "Ltc3/g;", "dimensions", "<init>", "(Ljava/lang/String;ILtc3/g;)V", "", "inline", "Lx1/v0;", "m", "(ZLandroidx/compose/runtime/a;II)Lx1/v0;", "d", "Ltc3/g;", "b", "()Ltc3/g;", "l", "(Landroidx/compose/runtime/a;I)Lx1/v0;", "standardLinkTextStyle", "i", "inlineLinkTextStyle", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: tc3.i */
/* loaded from: classes7.dex */
public final class EnumC72105i {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC72105i f289075f = new EnumC72105i("SMALL", 0, new EGDSLinkDimensions(C18376R.dimen.link__small__font_size, C18376R.dimen.link__small__font_line_height, C18376R.dimen.link__small__icon__sizing, C18376R.dimen.link__small__content__spacing_between));

    /* renamed from: g */
    public static final EnumC72105i f289076g = new EnumC72105i("MEDIUM", 1, new EGDSLinkDimensions(C18376R.dimen.link__medium__font_size, C18376R.dimen.link__medium__font_line_height, C18376R.dimen.link__medium__icon__sizing, C18376R.dimen.link__medium__content__spacing_between));

    /* renamed from: h */
    public static final EnumC72105i f289077h = new EnumC72105i("LARGE", 2, new EGDSLinkDimensions(C18376R.dimen.link__large__font_size, C18376R.dimen.link__large__font_line_height, C18376R.dimen.link__large__icon__sizing, C18376R.dimen.link__large__content__spacing_between));

    /* renamed from: i */
    public static final /* synthetic */ EnumC72105i[] f289078i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f289079j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSLinkDimensions dimensions;

    /* compiled from: EGDSLinkSize.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ltc3/i$a;", "", "<init>", "()V", "", "ordinal", "Ltc3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ltc3/i;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: tc3.i$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC72105i m224998a(int ordinal) {
            return ordinal != 0 ? ordinal != 1 ? ordinal != 2 ? EnumC72105i.f289076g : EnumC72105i.f289077h : EnumC72105i.f289076g : EnumC72105i.f289075f;
        }

        public Companion() {
        }
    }

    /* compiled from: EGDSLinkSize.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: tc3.i$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f289081a;

        static {
            int[] iArr = new int[EnumC72105i.values().length];
            try {
                iArr[EnumC72105i.f289075f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC72105i.f289076g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC72105i.f289077h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f289081a = iArr;
        }
    }

    static {
        EnumC72105i[] enumC72105iArrM224993a = m224993a();
        f289078i = enumC72105iArrM224993a;
        f289079j = EnumEntriesKt.m123683a(enumC72105iArrM224993a);
        INSTANCE = new Companion(null);
    }

    public EnumC72105i(String str, int i14, EGDSLinkDimensions eGDSLinkDimensions) {
        this.dimensions = eGDSLinkDimensions;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC72105i[] m224993a() {
        return new EnumC72105i[]{f289075f, f289076g, f289077h};
    }

    public static EnumC72105i valueOf(String str) {
        return (EnumC72105i) Enum.valueOf(EnumC72105i.class, str);
    }

    public static EnumC72105i[] values() {
        return (EnumC72105i[]) f289078i.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSLinkDimensions getDimensions() {
        return this.dimensions;
    }

    @JvmName
    /* renamed from: i */
    public final TextStyle m224995i(InterfaceC3048a interfaceC3048a, int i14) {
        TextStyle textStyleM228487b0;
        interfaceC3048a.mo12271u(1312430860);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1312430860, i14, -1, "com.expediagroup.egds.components.core.model.link.EGDSLinkSize.<get-inlineLinkTextStyle> (EGDSLinkSize.kt:56)");
        }
        int i15 = b.f289081a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(290450313);
            textStyleM228487b0 = C72522f.f292892a.m228487b0(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(290452490);
            textStyleM228487b0 = C72522f.f292892a.m228485a0(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 3) {
                interfaceC3048a.mo12271u(290386735);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(290454665);
            textStyleM228487b0 = C72522f.f292892a.m228483Z(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM228487b0;
    }

    @JvmName
    /* renamed from: l */
    public final TextStyle m224996l(InterfaceC3048a interfaceC3048a, int i14) {
        TextStyle textStyleM228493e0;
        interfaceC3048a.mo12271u(56016084);
        if (C3049b.m12463J()) {
            C3049b.m12472S(56016084, i14, -1, "com.expediagroup.egds.components.core.model.link.EGDSLinkSize.<get-standardLinkTextStyle> (EGDSLinkSize.kt:45)");
        }
        int i15 = b.f289081a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(478972743);
            textStyleM228493e0 = C72522f.f292892a.m228493e0(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(478974728);
            textStyleM228493e0 = C72522f.f292892a.m228491d0(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 3) {
                interfaceC3048a.mo12271u(478920403);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(478976711);
            textStyleM228493e0 = C72522f.f292892a.m228489c0(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM228493e0;
    }

    @NotNull
    /* renamed from: m */
    public final TextStyle m224997m(boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        TextStyle textStyleM224996l;
        interfaceC3048a.mo12271u(-1308000069);
        if ((i15 & 1) != 0) {
            z14 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1308000069, i14, -1, "com.expediagroup.egds.components.core.model.link.EGDSLinkSize.textStyle (EGDSLinkSize.kt:35)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(2057348292);
            textStyleM224996l = m224995i(interfaceC3048a, (i14 >> 3) & 14);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(2057396962);
            textStyleM224996l = m224996l(interfaceC3048a, (i14 >> 3) & 14);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM224996l;
    }
}
