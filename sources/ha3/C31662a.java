package ha3;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cc3.EnumC7843a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import ec3.InterfaceC24583d;
import java.time.LocalDate;
import java.util.List;
import jb3.C36375d;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nb3.C53925a;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import zb3.C87070f;
import zb3.EGDSCalendarAttributes;

/* compiled from: SelectionIndicator.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a*\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a*\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000f\u001a*\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000f\u001a*\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u000f\u001a'\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, m122960d2 = {"Ljava/time/LocalDate;", "date", "Lec3/d;", "selectionState", "Landroidx/compose/ui/Modifier;", "modifier", "Lzb3/e;", "calendarAttributes", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/time/LocalDate;Lec3/d;Landroidx/compose/ui/Modifier;Lzb3/e;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "handleCornerRadius", "handlePadding", "d", "(Landroidx/compose/ui/Modifier;FFLandroidx/compose/runtime/a;I)V", "e", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "showGradientOnMonthEdge", "b", "(Landroidx/compose/ui/Modifier;Ljava/time/LocalDate;ZLandroidx/compose/runtime/a;I)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ha3.a */
/* loaded from: classes7.dex */
public final class C31662a {

    /* compiled from: SelectionIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ha3.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f119057d;

        /* renamed from: e */
        public final /* synthetic */ float f119058e;

        /* renamed from: f */
        public final /* synthetic */ float f119059f;

        /* renamed from: g */
        public final /* synthetic */ int f119060g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Modifier modifier, float f14, float f15, int i14) {
            super(2);
            this.f119057d = modifier;
            this.f119058e = f14;
            this.f119059f = f15;
            this.f119060g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C31662a.m94061a(this.f119057d, this.f119058e, this.f119059f, interfaceC3048a, C53512x1.m167679a(this.f119060g | 1));
        }
    }

    /* compiled from: SelectionIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ha3.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f119061d;

        /* renamed from: e */
        public final /* synthetic */ LocalDate f119062e;

        /* renamed from: f */
        public final /* synthetic */ boolean f119063f;

        /* renamed from: g */
        public final /* synthetic */ int f119064g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Modifier modifier, LocalDate localDate, boolean z14, int i14) {
            super(2);
            this.f119061d = modifier;
            this.f119062e = localDate;
            this.f119063f = z14;
            this.f119064g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C31662a.m94062b(this.f119061d, this.f119062e, this.f119063f, interfaceC3048a, C53512x1.m167679a(this.f119064g | 1));
        }
    }

    /* compiled from: SelectionIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ha3.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LocalDate f119065d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC24583d f119066e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f119067f;

        /* renamed from: g */
        public final /* synthetic */ EGDSCalendarAttributes f119068g;

        /* renamed from: h */
        public final /* synthetic */ int f119069h;

        /* renamed from: i */
        public final /* synthetic */ int f119070i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LocalDate localDate, InterfaceC24583d interfaceC24583d, Modifier modifier, EGDSCalendarAttributes eGDSCalendarAttributes, int i14, int i15) {
            super(2);
            this.f119065d = localDate;
            this.f119066e = interfaceC24583d;
            this.f119067f = modifier;
            this.f119068g = eGDSCalendarAttributes;
            this.f119069h = i14;
            this.f119070i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C31662a.m94063c(this.f119065d, this.f119066e, this.f119067f, this.f119068g, interfaceC3048a, C53512x1.m167679a(this.f119069h | 1), this.f119070i);
        }
    }

    /* compiled from: SelectionIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ha3.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f119071d;

        /* renamed from: e */
        public final /* synthetic */ float f119072e;

        /* renamed from: f */
        public final /* synthetic */ float f119073f;

        /* renamed from: g */
        public final /* synthetic */ int f119074g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Modifier modifier, float f14, float f15, int i14) {
            super(2);
            this.f119071d = modifier;
            this.f119072e = f14;
            this.f119073f = f15;
            this.f119074g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C31662a.m94064d(this.f119071d, this.f119072e, this.f119073f, interfaceC3048a, C53512x1.m167679a(this.f119074g | 1));
        }
    }

    /* compiled from: SelectionIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ha3.a$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f119075d;

        /* renamed from: e */
        public final /* synthetic */ float f119076e;

        /* renamed from: f */
        public final /* synthetic */ float f119077f;

        /* renamed from: g */
        public final /* synthetic */ int f119078g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Modifier modifier, float f14, float f15, int i14) {
            super(2);
            this.f119075d = modifier;
            this.f119076e = f14;
            this.f119077f = f15;
            this.f119078g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C31662a.m94065e(this.f119075d, this.f119076e, this.f119077f, interfaceC3048a, C53512x1.m167679a(this.f119078g | 1));
        }
    }

    /* compiled from: SelectionIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ha3.a$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f119079d;

        /* renamed from: e */
        public final /* synthetic */ float f119080e;

        /* renamed from: f */
        public final /* synthetic */ float f119081f;

        /* renamed from: g */
        public final /* synthetic */ int f119082g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Modifier modifier, float f14, float f15, int i14) {
            super(2);
            this.f119079d = modifier;
            this.f119080e = f14;
            this.f119081f = f15;
            this.f119082g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C31662a.m94066f(this.f119079d, this.f119080e, this.f119081f, interfaceC3048a, C53512x1.m167679a(this.f119082g | 1));
        }
    }

    /* renamed from: a */
    public static final void m94061a(Modifier modifier, float f14, float f15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        float f16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(92041138);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            f16 = f15;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(92041138, i15, -1, "com.expediagroup.egds.components.core.composables.calendar.selectionIndicator.EndHandle (SelectionIndicator.kt:141)");
            }
            C87070f c87070f = C87070f.f359992a;
            f16 = f15;
            BoxKt.m7200a(C2043r1.m7571f(C1882e.m6777c(C1998d1.m7352o(C1882e.m6777c(modifier, c87070f.m273299h(interfaceC3048aMo12172C, 6), C2329e.m8722f(0.0f, f14, f14, 0.0f, 9, null)), 0.0f, 0.0f, f16, f15, 3, null), c87070f.m273298g(interfaceC3048aMo12172C, 6), C2329e.m8720d(f14)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(modifier, f14, f16, i14));
        }
    }

    /* renamed from: b */
    public static final void m94062b(Modifier modifier, LocalDate localDate, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1328737723);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1328737723, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.selectionIndicator.MiddleRangeIndicator (SelectionIndicator.kt:165)");
        }
        BoxKt.m7200a(C2043r1.m7571f(C31663b.m94072a(C36375d.m108756c(modifier), localDate, z14), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(modifier, localDate, z14, i14));
        }
    }

    /* renamed from: c */
    public static final void m94063c(@NotNull LocalDate date, @NotNull InterfaceC24583d selectionState, Modifier modifier, @NotNull EGDSCalendarAttributes calendarAttributes, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1884061702);
        if ((i15 & 4) != 0) {
            modifier = Modifier.INSTANCE;
        }
        Modifier modifier2 = modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1884061702, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.selectionIndicator.SelectionIndicator (SelectionIndicator.kt:31)");
        }
        List<LocalDate> listM72622b = selectionState.getSelection().m72622b();
        boolean z14 = (calendarAttributes.getShowGridlines() || calendarAttributes.getShowSiblingsMonths()) ? false : true;
        float fM273310b = calendarAttributes.getSelectionHandleRounding().m273310b(interfaceC3048aMo12172C, 0);
        float fM134762p = C42759h.m134762p(calendarAttributes.getShowGridlines() ? 1 : 0);
        if (listM72622b.size() == 1 && Intrinsics.m123810e(CollectionsKt.m123361v0(listM72622b), date)) {
            interfaceC3048aMo12172C.mo12271u(-1393096293);
            if (selectionState.getSelection().getStartEndRangeSameDate()) {
                interfaceC3048aMo12172C.mo12271u(-1393039780);
                m94065e(C53925a.f216176a.m168932b(modifier2, EnumC7843a.f40259h), fM273310b, fM134762p, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1392810225);
                m94064d(C53925a.f216176a.m168932b(modifier2, EnumC7843a.f40255d), fM273310b, fM134762p, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
        } else if (Intrinsics.m123810e(date, CollectionsKt.firstOrNull(listM72622b))) {
            interfaceC3048aMo12172C.mo12271u(-1392552274);
            m94066f(C53925a.f216176a.m168932b(modifier2, EnumC7843a.f40256e), fM273310b, fM134762p, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
        } else if (Intrinsics.m123810e(date, CollectionsKt.m123306I0(listM72622b))) {
            interfaceC3048aMo12172C.mo12271u(-1392335150);
            m94061a(C53925a.f216176a.m168932b(modifier2, EnumC7843a.f40257f), fM273310b, fM134762p, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
        } else {
            interfaceC3048aMo12172C.mo12271u(-1392147476);
            m94062b(C53925a.f216176a.m168932b(modifier2, EnumC7843a.f40258g), date, z14, interfaceC3048aMo12172C, 64);
            interfaceC3048aMo12172C.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(date, selectionState, modifier2, calendarAttributes, i14, i15));
        }
    }

    /* renamed from: d */
    public static final void m94064d(Modifier modifier, float f14, float f15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        float f16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-28924612);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            f16 = f15;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-28924612, i15, -1, "com.expediagroup.egds.components.core.composables.calendar.selectionIndicator.SingleDateIndicator (SelectionIndicator.kt:79)");
            }
            f16 = f15;
            BoxKt.m7200a(C1882e.m6777c(C1998d1.m7352o(C2043r1.m7571f(modifier, 0.0f, 1, null), 0.0f, 0.0f, f16, f15, 3, null), C87070f.f359992a.m273298g(interfaceC3048aMo12172C, 6), C2329e.m8720d(f14)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(modifier, f14, f16, i14));
        }
    }

    /* renamed from: e */
    public static final void m94065e(Modifier modifier, float f14, float f15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Modifier modifier2;
        float f16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-872626302);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            f16 = f15;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-872626302, i15, -1, "com.expediagroup.egds.components.core.composables.calendar.selectionIndicator.StartEndRangeSameDateIndicator (SelectionIndicator.kt:92)");
            }
            interfaceC3048aMo12172C.mo12271u(451270090);
            float f17 = 0;
            float fM134762p = !C42759h.m134764r(f14, C42759h.m134762p(f17)) ? C42759h.m134762p(C18518c.f60317a.m48516z4(interfaceC3048aMo12172C, C18518c.f60318b) + f14) : C42759h.m134762p(f17);
            interfaceC3048aMo12172C.mo12262r();
            modifier2 = modifier;
            f16 = f15;
            Modifier modifierM7352o = C1998d1.m7352o(modifier2, 0.0f, 0.0f, f16, f15, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM94073b = C31663b.m94073b(modifierM7352o, c18518c.m48516z4(interfaceC3048aMo12172C, i16));
            C87070f c87070f = C87070f.f359992a;
            BoxKt.m7200a(C1882e.m6777c(C1998d1.m7348k(C2043r1.m7571f(BorderKt.m6645g(C1882e.m6777c(modifierM94073b, c87070f.m273292a(interfaceC3048aMo12172C, 6), C2329e.m8720d(fM134762p)), c18518c.m48388j4(interfaceC3048aMo12172C, i16), c87070f.m273298g(interfaceC3048aMo12172C, 6), C2329e.m8720d(fM134762p)), 0.0f, 1, null), c18518c.m48517z5(interfaceC3048aMo12172C, i16)), c87070f.m273298g(interfaceC3048aMo12172C, 6), C2329e.m8720d(f14)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(modifier2, f14, f16, i14));
        }
    }

    /* renamed from: f */
    public static final void m94066f(Modifier modifier, float f14, float f15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        float f16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1858755275);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            f16 = f15;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1858755275, i15, -1, "com.expediagroup.egds.components.core.composables.calendar.selectionIndicator.StartHandle (SelectionIndicator.kt:121)");
            }
            C87070f c87070f = C87070f.f359992a;
            f16 = f15;
            BoxKt.m7200a(C2043r1.m7571f(C1882e.m6777c(C1998d1.m7352o(C1882e.m6777c(modifier, c87070f.m273299h(interfaceC3048aMo12172C, 6), C2329e.m8722f(f14, 0.0f, 0.0f, f14, 6, null)), 0.0f, 0.0f, f16, f15, 3, null), c87070f.m273298g(interfaceC3048aMo12172C, 6), C2329e.m8720d(f14)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(modifier, f14, f16, i14));
        }
    }
}
