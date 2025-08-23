package la3;

import ac3.AbstractC0653a;
import android.annotation.SuppressLint;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import java.time.LocalDate;
import java.time.YearMonth;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;

/* compiled from: Utilities.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001e\u0010\b\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000e\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m122960d2 = {"", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "Lzb3/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Lzb3/g;", "Lzb3/e;", "Ll2/h;", "calendarWidth", "b", "(Lzb3/e;FLandroidx/compose/runtime/a;I)I", "Landroidx/compose/ui/Modifier;", "", "tag", "param", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;)Landroidx/compose/ui/Modifier;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: la3.d */
/* loaded from: classes7.dex */
public final class C43339d {

    /* compiled from: Utilities.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: la3.d$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f173367d;

        /* renamed from: e */
        public final /* synthetic */ String f173368e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            super(1);
            this.f173367d = str;
            this.f173368e = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            String str;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (Intrinsics.m123810e(this.f173367d, "")) {
                str = this.f173368e;
            } else {
                str = this.f173368e + FlightsConstants.MINUS_OPERATOR + this.f173367d;
            }
            C77035t.m241666u0(semantics, str);
        }
    }

    @SuppressLint({"NewApi"})
    @NotNull
    /* renamed from: a */
    public static final EGDSCalendarDates m136746a(int i14) {
        long j14 = i14;
        YearMonth yearMonthPlusMonths = YearMonth.now().plusMonths(j14);
        Intrinsics.m123812g(yearMonthPlusMonths);
        LocalDate localDatePlusMonths = LocalDate.now().plusMonths(j14 - 1);
        Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
        return new EGDSCalendarDates(yearMonthPlusMonths, yearMonthPlusMonths, localDatePlusMonths);
    }

    /* renamed from: b */
    public static final int m136747b(@NotNull EGDSCalendarAttributes resolveColumnCountPerPage, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        int iM123968f;
        Intrinsics.checkNotNullParameter(resolveColumnCountPerPage, "$this$resolveColumnCountPerPage");
        interfaceC3048a.mo12271u(627268549);
        if (C3049b.m12463J()) {
            C3049b.m12472S(627268549, i14, -1, "com.expediagroup.egds.components.core.composables.calendarNavigation.utils.resolveColumnCountPerPage (Utilities.kt:28)");
        }
        AbstractC0653a columns = resolveColumnCountPerPage.getColumns();
        if (columns instanceof AbstractC0653a.Fixed) {
            iM123968f = ((AbstractC0653a.Fixed) resolveColumnCountPerPage.getColumns()).getAmount();
        } else {
            if (!(columns instanceof AbstractC0653a.Adaptive)) {
                throw new NoWhenBranchMatchedException();
            }
            float fM48496x0 = C18518c.f60317a.m48496x0(interfaceC3048a, C18518c.f60318b);
            iM123968f = (int) C41123b.m123968f((float) Math.floor(C42759h.m134762p(f14 + fM48496x0) / C42759h.m134762p(((AbstractC0653a.Adaptive) resolveColumnCountPerPage.getColumns()).getMinWidth() + fM48496x0)), 1.0f);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iM123968f;
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m136748c(@NotNull Modifier modifier, @NotNull String tag, @NotNull String param) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(param, "param");
        return C77028m.m241498f(modifier, false, new a(param, tag), 1, null);
    }
}
