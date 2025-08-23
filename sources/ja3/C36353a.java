package ja3;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bc3.C6361b;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ec3.InterfaceC24583d;
import gc3.C29346b;
import gc3.EGDSCalendarNavigationAttributes;
import ik3.PagerState;
import java.time.YearMonth;
import ka3.C39017b;
import ka3.C39018c;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import la3.C43336a;
import la3.C43337b;
import la3.C43339d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;

/* compiled from: EGDSCalendarNavigation.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001aO\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aQ\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001aQ\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0001¢\u0006\u0004\b\u0019\u0010\u0018\u001aQ\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0001¢\u0006\u0004\b\u001b\u0010\u0018\u001aQ\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0001¢\u0006\u0004\b\u001c\u0010\u0018¨\u0006\u001d"}, m122960d2 = {"Lec3/d;", "selectionState", "Lzb3/e;", "calendarAttributes", "Lgc3/a;", "calendarNavigationAttributes", "Landroidx/compose/ui/Modifier;", "modifier", "Lzb3/g;", "dates", "Lbc3/b;", "scroller", "Lik3/f;", "pagerState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lec3/d;Lzb3/e;Lgc3/a;Landroidx/compose/ui/Modifier;Lzb3/g;Lbc3/b;Lik3/f;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/ScrollState;", "monthSequenceScrollState", "", "totalNumberOfPages", "Lgc3/b;", "semantics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;Lzb3/e;Lgc3/a;Lik3/f;Lec3/d;ILgc3/b;Landroidx/compose/runtime/a;I)V", "b", "monthCount", "e", "d", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ja3.a */
/* loaded from: classes7.dex */
public final class C36353a {

    /* compiled from: EGDSCalendarNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ja3.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC24583d f139551d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarAttributes f139552e;

        /* renamed from: f */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f139553f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f139554g;

        /* renamed from: h */
        public final /* synthetic */ EGDSCalendarDates f139555h;

        /* renamed from: i */
        public final /* synthetic */ C6361b f139556i;

        /* renamed from: j */
        public final /* synthetic */ PagerState f139557j;

        /* renamed from: k */
        public final /* synthetic */ int f139558k;

        /* renamed from: l */
        public final /* synthetic */ int f139559l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC24583d interfaceC24583d, EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, Modifier modifier, EGDSCalendarDates eGDSCalendarDates, C6361b c6361b, PagerState pagerState, int i14, int i15) {
            super(2);
            this.f139551d = interfaceC24583d;
            this.f139552e = eGDSCalendarAttributes;
            this.f139553f = eGDSCalendarNavigationAttributes;
            this.f139554g = modifier;
            this.f139555h = eGDSCalendarDates;
            this.f139556i = c6361b;
            this.f139557j = pagerState;
            this.f139558k = i14;
            this.f139559l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36353a.m108734a(this.f139551d, this.f139552e, this.f139553f, this.f139554g, this.f139555h, this.f139556i, this.f139557j, interfaceC3048a, C53512x1.m167679a(this.f139558k | 1), this.f139559l);
        }
    }

    /* compiled from: EGDSCalendarNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/layout/k;", "", "currentPage", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/k;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ja3.a$b */
    public static final class b extends Lambda implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarAttributes f139560d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f139561e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f139562f;

        /* renamed from: g */
        public final /* synthetic */ ScrollState f139563g;

        /* renamed from: h */
        public final /* synthetic */ PagerState f139564h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, InterfaceC24583d interfaceC24583d, ScrollState scrollState, PagerState pagerState) {
            super(4);
            this.f139560d = eGDSCalendarAttributes;
            this.f139561e = eGDSCalendarNavigationAttributes;
            this.f139562f = interfaceC24583d;
            this.f139563g = scrollState;
            this.f139564h = pagerState;
        }

        /* renamed from: a */
        public final void m108739a(@NotNull InterfaceC2021k EGDSPagingInset, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Intrinsics.checkNotNullParameter(EGDSPagingInset, "$this$EGDSPagingInset");
            if ((i15 & 112) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
            } else {
                i16 = i15;
            }
            if ((i16 & 721) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1540972356, i16, -1, "com.expediagroup.egds.components.core.composables.calendarNavigation.EGDSPagingInsetSquare.<anonymous> (EGDSCalendarNavigation.kt:200)");
            }
            EGDSCalendarDates eGDSCalendarDatesM136746a = C43339d.m136746a(i14);
            C39017b.m116547a((YearMonth) CollectionsKt.m123361v0(eGDSCalendarDatesM136746a.m273300a()), EGDSCalendarAttributes.m273281b(this.f139560d, null, null, null, null, false, false, true, 0, null, 447, null), this.f139561e, this.f139562f, this.f139563g, eGDSCalendarDatesM136746a, false, this.f139564h, i14, interfaceC3048a, ((i16 << 21) & 234881024) | 1835016, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m108739a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCalendarNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ja3.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f139565d;

        /* renamed from: e */
        public final /* synthetic */ ScrollState f139566e;

        /* renamed from: f */
        public final /* synthetic */ EGDSCalendarAttributes f139567f;

        /* renamed from: g */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f139568g;

        /* renamed from: h */
        public final /* synthetic */ PagerState f139569h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC24583d f139570i;

        /* renamed from: j */
        public final /* synthetic */ int f139571j;

        /* renamed from: k */
        public final /* synthetic */ int f139572k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Modifier modifier, ScrollState scrollState, EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, PagerState pagerState, InterfaceC24583d interfaceC24583d, int i14, C29346b c29346b, int i15) {
            super(2);
            this.f139565d = modifier;
            this.f139566e = scrollState;
            this.f139567f = eGDSCalendarAttributes;
            this.f139568g = eGDSCalendarNavigationAttributes;
            this.f139569h = pagerState;
            this.f139570i = interfaceC24583d;
            this.f139571j = i14;
            this.f139572k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36353a.m108735b(this.f139565d, this.f139566e, this.f139567f, this.f139568g, this.f139569h, this.f139570i, this.f139571j, null, interfaceC3048a, C53512x1.m167679a(this.f139572k | 1));
        }
    }

    /* compiled from: EGDSCalendarNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/layout/k;", "", "currentPage", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/k;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ja3.a$d */
    public static final class d extends Lambda implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarAttributes f139573d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f139574e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f139575f;

        /* renamed from: g */
        public final /* synthetic */ ScrollState f139576g;

        /* renamed from: h */
        public final /* synthetic */ PagerState f139577h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, InterfaceC24583d interfaceC24583d, ScrollState scrollState, PagerState pagerState) {
            super(4);
            this.f139573d = eGDSCalendarAttributes;
            this.f139574e = eGDSCalendarNavigationAttributes;
            this.f139575f = interfaceC24583d;
            this.f139576g = scrollState;
            this.f139577h = pagerState;
        }

        /* renamed from: a */
        public final void m108740a(@NotNull InterfaceC2021k EGDSPagingInset, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Intrinsics.checkNotNullParameter(EGDSPagingInset, "$this$EGDSPagingInset");
            if ((i15 & 112) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
            } else {
                i16 = i15;
            }
            if ((i16 & 721) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-357437829, i16, -1, "com.expediagroup.egds.components.core.composables.calendarNavigation.EGDSPagingInsetStretchy.<anonymous> (EGDSCalendarNavigation.kt:164)");
            }
            EGDSCalendarDates eGDSCalendarDatesM136746a = C43339d.m136746a(i14);
            C39018c.m116552a((YearMonth) CollectionsKt.m123361v0(eGDSCalendarDatesM136746a.m273300a()), EGDSCalendarAttributes.m273281b(this.f139573d, null, null, null, null, false, false, true, 0, null, 447, null), this.f139574e, this.f139575f, this.f139576g, eGDSCalendarDatesM136746a, false, this.f139577h, i14, interfaceC3048a, ((i16 << 21) & 234881024) | 1835016, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m108740a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCalendarNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ja3.a$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f139578d;

        /* renamed from: e */
        public final /* synthetic */ ScrollState f139579e;

        /* renamed from: f */
        public final /* synthetic */ EGDSCalendarAttributes f139580f;

        /* renamed from: g */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f139581g;

        /* renamed from: h */
        public final /* synthetic */ PagerState f139582h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC24583d f139583i;

        /* renamed from: j */
        public final /* synthetic */ int f139584j;

        /* renamed from: k */
        public final /* synthetic */ int f139585k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Modifier modifier, ScrollState scrollState, EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, PagerState pagerState, InterfaceC24583d interfaceC24583d, int i14, C29346b c29346b, int i15) {
            super(2);
            this.f139578d = modifier;
            this.f139579e = scrollState;
            this.f139580f = eGDSCalendarAttributes;
            this.f139581g = eGDSCalendarNavigationAttributes;
            this.f139582h = pagerState;
            this.f139583i = interfaceC24583d;
            this.f139584j = i14;
            this.f139585k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36353a.m108736c(this.f139578d, this.f139579e, this.f139580f, this.f139581g, this.f139582h, this.f139583i, this.f139584j, null, interfaceC3048a, C53512x1.m167679a(this.f139585k | 1));
        }
    }

    /* compiled from: EGDSCalendarNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/layout/k;", "", "currentPage", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/k;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ja3.a$f */
    public static final class f extends Lambda implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarAttributes f139586d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f139587e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f139588f;

        /* renamed from: g */
        public final /* synthetic */ ScrollState f139589g;

        /* renamed from: h */
        public final /* synthetic */ PagerState f139590h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, InterfaceC24583d interfaceC24583d, ScrollState scrollState, PagerState pagerState) {
            super(4);
            this.f139586d = eGDSCalendarAttributes;
            this.f139587e = eGDSCalendarNavigationAttributes;
            this.f139588f = interfaceC24583d;
            this.f139589g = scrollState;
            this.f139590h = pagerState;
        }

        /* renamed from: a */
        public final void m108741a(@NotNull InterfaceC2021k EGDSPagingOutset, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Intrinsics.checkNotNullParameter(EGDSPagingOutset, "$this$EGDSPagingOutset");
            if ((i15 & 112) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
            } else {
                i16 = i15;
            }
            if ((i16 & 721) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2027356802, i16, -1, "com.expediagroup.egds.components.core.composables.calendarNavigation.EGDSPagingOutsetSquare.<anonymous> (EGDSCalendarNavigation.kt:271)");
            }
            EGDSCalendarDates eGDSCalendarDatesM136746a = C43339d.m136746a(i14);
            C39017b.m116547a((YearMonth) CollectionsKt.m123361v0(eGDSCalendarDatesM136746a.m273300a()), EGDSCalendarAttributes.m273281b(this.f139586d, null, null, null, null, false, false, true, 0, null, 447, null), this.f139587e, this.f139588f, this.f139589g, eGDSCalendarDatesM136746a, false, this.f139590h, i14, interfaceC3048a, ((i16 << 21) & 234881024) | 262152, 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m108741a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCalendarNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ja3.a$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f139591d;

        /* renamed from: e */
        public final /* synthetic */ ScrollState f139592e;

        /* renamed from: f */
        public final /* synthetic */ EGDSCalendarAttributes f139593f;

        /* renamed from: g */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f139594g;

        /* renamed from: h */
        public final /* synthetic */ PagerState f139595h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC24583d f139596i;

        /* renamed from: j */
        public final /* synthetic */ int f139597j;

        /* renamed from: k */
        public final /* synthetic */ int f139598k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Modifier modifier, ScrollState scrollState, EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, PagerState pagerState, InterfaceC24583d interfaceC24583d, int i14, C29346b c29346b, int i15) {
            super(2);
            this.f139591d = modifier;
            this.f139592e = scrollState;
            this.f139593f = eGDSCalendarAttributes;
            this.f139594g = eGDSCalendarNavigationAttributes;
            this.f139595h = pagerState;
            this.f139596i = interfaceC24583d;
            this.f139597j = i14;
            this.f139598k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36353a.m108737d(this.f139591d, this.f139592e, this.f139593f, this.f139594g, this.f139595h, this.f139596i, this.f139597j, null, interfaceC3048a, C53512x1.m167679a(this.f139598k | 1));
        }
    }

    /* compiled from: EGDSCalendarNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/layout/k;", "", "currentPage", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/k;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ja3.a$h */
    public static final class h extends Lambda implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarAttributes f139599d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f139600e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f139601f;

        /* renamed from: g */
        public final /* synthetic */ ScrollState f139602g;

        /* renamed from: h */
        public final /* synthetic */ PagerState f139603h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, InterfaceC24583d interfaceC24583d, ScrollState scrollState, PagerState pagerState) {
            super(4);
            this.f139599d = eGDSCalendarAttributes;
            this.f139600e = eGDSCalendarNavigationAttributes;
            this.f139601f = interfaceC24583d;
            this.f139602g = scrollState;
            this.f139603h = pagerState;
        }

        /* renamed from: a */
        public final void m108742a(@NotNull InterfaceC2021k EGDSPagingOutset, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Intrinsics.checkNotNullParameter(EGDSPagingOutset, "$this$EGDSPagingOutset");
            if ((i15 & 112) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
            } else {
                i16 = i15;
            }
            if ((i16 & 721) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2137856459, i16, -1, "com.expediagroup.egds.components.core.composables.calendarNavigation.EGDSPagingOutsetStretchy.<anonymous> (EGDSCalendarNavigation.kt:236)");
            }
            EGDSCalendarDates eGDSCalendarDatesM136746a = C43339d.m136746a(i14);
            C39018c.m116552a((YearMonth) CollectionsKt.m123361v0(eGDSCalendarDatesM136746a.m273300a()), EGDSCalendarAttributes.m273281b(this.f139599d, null, null, null, null, false, false, true, 0, null, 447, null), this.f139600e, this.f139601f, this.f139602g, eGDSCalendarDatesM136746a, false, this.f139603h, i14, interfaceC3048a, ((i16 << 21) & 234881024) | 262152, 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m108742a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCalendarNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ja3.a$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f139604d;

        /* renamed from: e */
        public final /* synthetic */ ScrollState f139605e;

        /* renamed from: f */
        public final /* synthetic */ EGDSCalendarAttributes f139606f;

        /* renamed from: g */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f139607g;

        /* renamed from: h */
        public final /* synthetic */ PagerState f139608h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC24583d f139609i;

        /* renamed from: j */
        public final /* synthetic */ int f139610j;

        /* renamed from: k */
        public final /* synthetic */ int f139611k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Modifier modifier, ScrollState scrollState, EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, PagerState pagerState, InterfaceC24583d interfaceC24583d, int i14, C29346b c29346b, int i15) {
            super(2);
            this.f139604d = modifier;
            this.f139605e = scrollState;
            this.f139606f = eGDSCalendarAttributes;
            this.f139607g = eGDSCalendarNavigationAttributes;
            this.f139608h = pagerState;
            this.f139609i = interfaceC24583d;
            this.f139610j = i14;
            this.f139611k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36353a.m108738e(this.f139604d, this.f139605e, this.f139606f, this.f139607g, this.f139608h, this.f139609i, this.f139610j, null, interfaceC3048a, C53512x1.m167679a(this.f139611k | 1));
        }
    }

    /* compiled from: EGDSCalendarNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ja3.a$j */
    public /* synthetic */ class j {

        /* renamed from: a */
        public static final /* synthetic */ int[] f139612a;

        static {
            int[] iArr = new int[EnumC36354b.values().length];
            try {
                iArr[EnumC36354b.f139613d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC36354b.f139614e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC36354b.f139615f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f139612a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m108734a(@org.jetbrains.annotations.NotNull ec3.InterfaceC24583d r24, @org.jetbrains.annotations.NotNull zb3.EGDSCalendarAttributes r25, @org.jetbrains.annotations.NotNull gc3.EGDSCalendarNavigationAttributes r26, androidx.compose.p019ui.Modifier r27, zb3.EGDSCalendarDates r28, bc3.C6361b r29, ik3.PagerState r30, androidx.compose.runtime.InterfaceC3048a r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ja3.C36353a.m108734a(ec3.d, zb3.e, gc3.a, androidx.compose.ui.Modifier, zb3.g, bc3.b, ik3.f, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m108735b(@NotNull Modifier modifier, @NotNull ScrollState monthSequenceScrollState, @NotNull EGDSCalendarAttributes calendarAttributes, @NotNull EGDSCalendarNavigationAttributes calendarNavigationAttributes, @NotNull PagerState pagerState, @NotNull InterfaceC24583d selectionState, int i14, C29346b c29346b, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(monthSequenceScrollState, "monthSequenceScrollState");
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        Intrinsics.checkNotNullParameter(calendarNavigationAttributes, "calendarNavigationAttributes");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(157191555);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(monthSequenceScrollState) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(calendarAttributes) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(calendarNavigationAttributes) ? 2048 : 1024;
        }
        if ((57344 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((458752 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(selectionState) ? 131072 : 65536;
        }
        if ((3670016 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((29360128 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c29346b) ? 8388608 : 4194304;
        }
        int i17 = i16;
        if ((23967451 & i17) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(157191555, i17, -1, "com.expediagroup.egds.components.core.composables.calendarNavigation.EGDSPagingInsetSquare (EGDSCalendarNavigation.kt:192)");
            }
            int i18 = i17 >> 12;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C43336a.m136731a(pagerState, C3519q2.m15206a(modifier, "CalendarNavigation_PagingInsetSquare"), i14, c29346b, C76975c.m241308e(1540972356, true, new b(calendarAttributes, calendarNavigationAttributes, selectionState, monthSequenceScrollState, pagerState), interfaceC3048aMo12172C, 54), interfaceC3048a2, (i18 & 14) | 24576 | (i18 & 896) | (i18 & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(modifier, monthSequenceScrollState, calendarAttributes, calendarNavigationAttributes, pagerState, selectionState, i14, c29346b, i15));
        }
    }

    /* renamed from: c */
    public static final void m108736c(@NotNull Modifier modifier, @NotNull ScrollState monthSequenceScrollState, @NotNull EGDSCalendarAttributes calendarAttributes, @NotNull EGDSCalendarNavigationAttributes calendarNavigationAttributes, @NotNull PagerState pagerState, @NotNull InterfaceC24583d selectionState, int i14, C29346b c29346b, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(monthSequenceScrollState, "monthSequenceScrollState");
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        Intrinsics.checkNotNullParameter(calendarNavigationAttributes, "calendarNavigationAttributes");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1269074170);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(monthSequenceScrollState) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(calendarAttributes) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(calendarNavigationAttributes) ? 2048 : 1024;
        }
        if ((57344 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((458752 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(selectionState) ? 131072 : 65536;
        }
        if ((3670016 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((29360128 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c29346b) ? 8388608 : 4194304;
        }
        int i17 = i16;
        if ((23967451 & i17) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1269074170, i17, -1, "com.expediagroup.egds.components.core.composables.calendarNavigation.EGDSPagingInsetStretchy (EGDSCalendarNavigation.kt:155)");
            }
            int i18 = i17 >> 12;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C43336a.m136731a(pagerState, C3519q2.m15206a(C2043r1.m7569d(modifier, 0.0f, 1, null), "CalendarNavigation_PagingInsetStretchy"), i14, c29346b, C76975c.m241308e(-357437829, true, new d(calendarAttributes, calendarNavigationAttributes, selectionState, monthSequenceScrollState, pagerState), interfaceC3048aMo12172C, 54), interfaceC3048a2, (i18 & 14) | 24576 | (i18 & 896) | (i18 & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(modifier, monthSequenceScrollState, calendarAttributes, calendarNavigationAttributes, pagerState, selectionState, i14, c29346b, i15));
        }
    }

    /* renamed from: d */
    public static final void m108737d(@NotNull Modifier modifier, @NotNull ScrollState monthSequenceScrollState, @NotNull EGDSCalendarAttributes calendarAttributes, @NotNull EGDSCalendarNavigationAttributes calendarNavigationAttributes, @NotNull PagerState pagerState, @NotNull InterfaceC24583d selectionState, int i14, C29346b c29346b, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(monthSequenceScrollState, "monthSequenceScrollState");
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        Intrinsics.checkNotNullParameter(calendarNavigationAttributes, "calendarNavigationAttributes");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-712483728);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(monthSequenceScrollState) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(calendarAttributes) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(calendarNavigationAttributes) ? 2048 : 1024;
        }
        if ((57344 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((458752 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(selectionState) ? 131072 : 65536;
        }
        if ((3670016 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((29360128 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c29346b) ? 8388608 : 4194304;
        }
        int i17 = i16;
        if ((23967451 & i17) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-712483728, i17, -1, "com.expediagroup.egds.components.core.composables.calendarNavigation.EGDSPagingOutsetSquare (EGDSCalendarNavigation.kt:263)");
            }
            int i18 = i17 >> 12;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C43337b.m136742a(pagerState, C3519q2.m15206a(modifier, "CalendarNavigation_PagingOutsetSquare"), i14, c29346b, C76975c.m241308e(-2027356802, true, new f(calendarAttributes, calendarNavigationAttributes, selectionState, monthSequenceScrollState, pagerState), interfaceC3048aMo12172C, 54), interfaceC3048a2, (i18 & 14) | 24576 | (i18 & 896) | (i18 & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(modifier, monthSequenceScrollState, calendarAttributes, calendarNavigationAttributes, pagerState, selectionState, i14, c29346b, i15));
        }
    }

    /* renamed from: e */
    public static final void m108738e(@NotNull Modifier modifier, @NotNull ScrollState monthSequenceScrollState, @NotNull EGDSCalendarAttributes calendarAttributes, @NotNull EGDSCalendarNavigationAttributes calendarNavigationAttributes, @NotNull PagerState pagerState, @NotNull InterfaceC24583d selectionState, int i14, C29346b c29346b, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(monthSequenceScrollState, "monthSequenceScrollState");
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        Intrinsics.checkNotNullParameter(calendarNavigationAttributes, "calendarNavigationAttributes");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1265217369);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(monthSequenceScrollState) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(calendarAttributes) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(calendarNavigationAttributes) ? 2048 : 1024;
        }
        if ((57344 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((458752 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(selectionState) ? 131072 : 65536;
        }
        if ((3670016 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((29360128 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c29346b) ? 8388608 : 4194304;
        }
        int i17 = i16;
        if ((23967451 & i17) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1265217369, i17, -1, "com.expediagroup.egds.components.core.composables.calendarNavigation.EGDSPagingOutsetStretchy (EGDSCalendarNavigation.kt:227)");
            }
            int i18 = i17 >> 12;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C43337b.m136742a(pagerState, C3519q2.m15206a(C2043r1.m7569d(modifier, 0.0f, 1, null), "CalendarNavigation_PagingOutsetStretchy"), i14, c29346b, C76975c.m241308e(-2137856459, true, new h(calendarAttributes, calendarNavigationAttributes, selectionState, monthSequenceScrollState, pagerState), interfaceC3048aMo12172C, 54), interfaceC3048a2, (i18 & 14) | 24576 | (i18 & 896) | (i18 & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(modifier, monthSequenceScrollState, calendarAttributes, calendarNavigationAttributes, pagerState, selectionState, i14, c29346b, i15));
        }
    }
}
