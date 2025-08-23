package ml1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vm0;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import re.BookingServicingButtonFragment;
import re.BookingServicingUiButtons;
import re.BookingServicingUiPrimaryButton;
import re.BookingServicingUiSecondaryButton;
import re.BookingServicingUiTertiaryButton;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: BookingServicingButton.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aC\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u0019*\u00020\u0012H\u0000¢\u0006\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/w0;", "data", "Lxb3/k;", "buttonType", "Lkotlin/Function1;", "Lre/g3;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lre/w0;Lxb3/k;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lxb3/f;", PhoneLaunchActivity.TAG, "(Lre/w0;Landroidx/compose/runtime/a;I)Lxb3/f;", "default", "h", "(Lre/w0;Lxb3/k;)Lxb3/k;", "Lre/we;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "i", "(Lre/we;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", "", "k", "(Lre/we;)Z", "", "j", "(Lre/we;)Ljava/lang/String;", "g", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ml1.c */
/* loaded from: classes18.dex */
public final class C52458c {

    /* compiled from: BookingServicingButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ml1.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f210109a;

        static {
            int[] iArr = new int[vm0.values().length];
            try {
                iArr[vm0.f204869g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vm0.f204870h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f210109a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m164903c(androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final re.BookingServicingButtonFragment r20, xb3.AbstractC82441k r21, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ml1.C52458c.m164903c(androidx.compose.ui.Modifier, re.w0, xb3.k, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m164904d(Function1 function1, BookingServicingButtonFragment bookingServicingButtonFragment) {
        if (function1 != null) {
            function1.invoke(bookingServicingButtonFragment.getClientAction().getBookingServicingClientActionFragment());
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m164905e(Modifier modifier, BookingServicingButtonFragment bookingServicingButtonFragment, AbstractC82441k abstractC82441k, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164903c(modifier, bookingServicingButtonFragment, abstractC82441k, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC82436f m164906f(@NotNull BookingServicingButtonFragment data, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC82436f leading;
        Intrinsics.checkNotNullParameter(data, "data");
        interfaceC3048a.mo12271u(-1895755684);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1895755684, i14, -1, "com.eg.shareduicomponents.bookingservicing.common.buttonIconPosition (BookingServicingButton.kt:45)");
        }
        vm0 iconPosition = data.getIconPosition();
        int i15 = iconPosition != null ? a.f210109a[iconPosition.ordinal()] : -1;
        if (i15 == 1) {
            interfaceC3048a.mo12271u(1764329547);
            Icon iconM164909i = m164909i(data.getButton().getBookingServicingUiButtons());
            String token = iconM164909i != null ? iconM164909i.getToken() : null;
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a, 0, 1);
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                Icon iconM164909i2 = m164909i(data.getButton().getBookingServicingUiButtons());
                leading = new AbstractC82436f.Leading(iIntValue, iconM164909i2 != null ? iconM164909i2.getDescription() : null);
            } else {
                leading = AbstractC82436f.d.f340245d;
            }
            interfaceC3048a.mo12262r();
        } else if (i15 != 2) {
            interfaceC3048a.mo12271u(-1328536103);
            interfaceC3048a.mo12262r();
            leading = AbstractC82436f.d.f340245d;
        } else {
            interfaceC3048a.mo12271u(1764706538);
            Icon iconM164909i3 = m164909i(data.getButton().getBookingServicingUiButtons());
            String token2 = iconM164909i3 != null ? iconM164909i3.getToken() : null;
            Integer numM195972m2 = token2 == null ? null : C62963h.m195972m(token2, null, interfaceC3048a, 0, 1);
            if (numM195972m2 != null) {
                int iIntValue2 = numM195972m2.intValue();
                Icon iconM164909i4 = m164909i(data.getButton().getBookingServicingUiButtons());
                leading = new AbstractC82436f.Trailing(iIntValue2, iconM164909i4 != null ? iconM164909i4.getDescription() : null);
            } else {
                leading = AbstractC82436f.d.f340245d;
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return leading;
    }

    /* renamed from: g */
    public static final String m164907g(@NotNull BookingServicingUiButtons bookingServicingUiButtons) {
        Intrinsics.checkNotNullParameter(bookingServicingUiButtons, "<this>");
        if (bookingServicingUiButtons.getBookingServicingUiPrimaryButton() != null) {
            return bookingServicingUiButtons.getBookingServicingUiPrimaryButton().getAccessibility();
        }
        if (bookingServicingUiButtons.getBookingServicingUiSecondaryButton() != null) {
            return bookingServicingUiButtons.getBookingServicingUiSecondaryButton().getAccessibility();
        }
        if (bookingServicingUiButtons.getBookingServicingUiTertiaryButton() != null) {
            return bookingServicingUiButtons.getBookingServicingUiTertiaryButton().getAccessibility();
        }
        return null;
    }

    @NotNull
    /* renamed from: h */
    public static final AbstractC82441k m164908h(@NotNull BookingServicingButtonFragment data, @NotNull AbstractC82441k abstractC82441k) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(abstractC82441k, "default");
        if (data.getButton().getBookingServicingUiButtons().getBookingServicingUiPrimaryButton() != null) {
            abstractC82441k = new AbstractC82441k.Primary(EnumC82438h.f340253g);
        }
        if (data.getButton().getBookingServicingUiButtons().getBookingServicingUiSecondaryButton() != null) {
            abstractC82441k = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
        }
        return data.getButton().getBookingServicingUiButtons().getBookingServicingUiTertiaryButton() != null ? new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null) : abstractC82441k;
    }

    /* renamed from: i */
    public static final Icon m164909i(BookingServicingUiButtons bookingServicingUiButtons) {
        BookingServicingUiPrimaryButton bookingServicingUiPrimaryButton = bookingServicingUiButtons.getBookingServicingUiPrimaryButton();
        if ((bookingServicingUiPrimaryButton != null ? bookingServicingUiPrimaryButton.getIcon() : null) != null) {
            return bookingServicingUiButtons.getBookingServicingUiPrimaryButton().getIcon().getIcon();
        }
        BookingServicingUiSecondaryButton bookingServicingUiSecondaryButton = bookingServicingUiButtons.getBookingServicingUiSecondaryButton();
        if ((bookingServicingUiSecondaryButton != null ? bookingServicingUiSecondaryButton.getIcon() : null) != null) {
            return bookingServicingUiButtons.getBookingServicingUiSecondaryButton().getIcon().getIcon();
        }
        BookingServicingUiTertiaryButton bookingServicingUiTertiaryButton = bookingServicingUiButtons.getBookingServicingUiTertiaryButton();
        if ((bookingServicingUiTertiaryButton != null ? bookingServicingUiTertiaryButton.getIcon() : null) != null) {
            return bookingServicingUiButtons.getBookingServicingUiTertiaryButton().getIcon().getIcon();
        }
        return null;
    }

    /* renamed from: j */
    public static final String m164910j(BookingServicingUiButtons bookingServicingUiButtons) {
        if (bookingServicingUiButtons.getBookingServicingUiPrimaryButton() != null) {
            return bookingServicingUiButtons.getBookingServicingUiPrimaryButton().getPrimary();
        }
        if (bookingServicingUiButtons.getBookingServicingUiSecondaryButton() != null) {
            return bookingServicingUiButtons.getBookingServicingUiSecondaryButton().getPrimary();
        }
        if (bookingServicingUiButtons.getBookingServicingUiTertiaryButton() != null) {
            return bookingServicingUiButtons.getBookingServicingUiTertiaryButton().getPrimary();
        }
        return null;
    }

    /* renamed from: k */
    public static final boolean m164911k(BookingServicingUiButtons bookingServicingUiButtons) {
        if (bookingServicingUiButtons.getBookingServicingUiPrimaryButton() != null) {
            return bookingServicingUiButtons.getBookingServicingUiPrimaryButton().getDisabled();
        }
        if (bookingServicingUiButtons.getBookingServicingUiSecondaryButton() != null) {
            return bookingServicingUiButtons.getBookingServicingUiSecondaryButton().getDisabled();
        }
        if (bookingServicingUiButtons.getBookingServicingUiTertiaryButton() != null) {
            return bookingServicingUiButtons.getBookingServicingUiTertiaryButton().getDisabled();
        }
        return false;
    }
}
