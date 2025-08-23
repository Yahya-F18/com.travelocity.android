package eo1;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p181di.CreditCardApplicationPlacementQuery;

/* compiled from: OKCCUtils.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\b\u001a\u00020\u0005*\u00020\u00048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0018\u0010\n\u001a\u00020\u0005*\u00020\u00048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\"\u0018\u0010\u000e\u001a\u00020\u000b*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0018\u0010\u0010\u001a\u00020\u0005*\u00020\u00048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007\"\u0018\u0010\u0013\u001a\u00020\u0004*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Ldi/a$f;", "", PhoneLaunchActivity.TAG, "(Ldi/a$f;)Z", "Leo1/a;", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Leo1/a;Landroidx/compose/runtime/a;I)F", "cardImageHeight", "d", "cardImageWidth", "Landroidx/compose/ui/c$b;", "b", "(Leo1/a;)Landroidx/compose/ui/c$b;", "cardImageAlignment", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "cardFeeLinkTopPadding", "e", "(Ldi/a$f;)Leo1/a;", "variant", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eo1.b */
/* loaded from: classes18.dex */
public final class C25301b {

    /* compiled from: OKCCUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eo1.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f91230a;

        static {
            int[] iArr = new int[EnumC25300a.values().length];
            try {
                iArr[EnumC25300a.f91226d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC25300a.f91227e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f91230a = iArr;
        }
    }

    @JvmName
    /* renamed from: a */
    public static final float m75074a(@NotNull EnumC25300a enumC25300a, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48517z5;
        Intrinsics.checkNotNullParameter(enumC25300a, "<this>");
        interfaceC3048a.mo12271u(848340862);
        if (C3049b.m12463J()) {
            C3049b.m12472S(848340862, i14, -1, "com.eg.shareduicomponents.checkout.okcc.utils.<get-cardFeeLinkTopPadding> (OKCCUtils.kt:35)");
        }
        if (a.f91230a[enumC25300a.ordinal()] == 1) {
            interfaceC3048a.mo12271u(1914126571);
            fM48517z5 = C18518c.f60317a.m48469t5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1914127879);
            fM48517z5 = C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48517z5;
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC3070c.b m75075b(@NotNull EnumC25300a enumC25300a) {
        Intrinsics.checkNotNullParameter(enumC25300a, "<this>");
        return enumC25300a.m75073b() ? InterfaceC3070c.INSTANCE.m12808k() : InterfaceC3070c.INSTANCE.m12804g();
    }

    @JvmName
    /* renamed from: c */
    public static final float m75076c(@NotNull EnumC25300a enumC25300a, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48127C4;
        Intrinsics.checkNotNullParameter(enumC25300a, "<this>");
        interfaceC3048a.mo12271u(1679457022);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1679457022, i14, -1, "com.eg.shareduicomponents.checkout.okcc.utils.<get-cardImageHeight> (OKCCUtils.kt:18)");
        }
        int i15 = a.f91230a[enumC25300a.ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-801375039);
            fM48127C4 = C18518c.f60317a.m48127C4(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(-801376593);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-801373375);
            fM48127C4 = C18518c.f60317a.m48135D4(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48127C4;
    }

    @JvmName
    /* renamed from: d */
    public static final float m75077d(@NotNull EnumC25300a enumC25300a, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48476u4;
        Intrinsics.checkNotNullParameter(enumC25300a, "<this>");
        interfaceC3048a.mo12271u(1016484506);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1016484506, i14, -1, "com.eg.shareduicomponents.checkout.okcc.utils.<get-cardImageWidth> (OKCCUtils.kt:25)");
        }
        int i15 = a.f91230a[enumC25300a.ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(1271501888);
            fM48476u4 = C18518c.f60317a.m48476u4(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 2) {
                interfaceC3048a.mo12271u(1271500334);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1271503552);
            fM48476u4 = C18518c.f60317a.m48484v4(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48476u4;
    }

    @NotNull
    /* renamed from: e */
    public static final EnumC25300a m75078e(@NotNull CreditCardApplicationPlacementQuery.CreditCardApplicationPlacement creditCardApplicationPlacement) {
        Intrinsics.checkNotNullParameter(creditCardApplicationPlacement, "<this>");
        return m75079f(creditCardApplicationPlacement) ? EnumC25300a.f91227e : EnumC25300a.f91226d;
    }

    /* renamed from: f */
    public static final boolean m75079f(CreditCardApplicationPlacementQuery.CreditCardApplicationPlacement creditCardApplicationPlacement) {
        return creditCardApplicationPlacement.getBookingBreakdown() != null;
    }
}
