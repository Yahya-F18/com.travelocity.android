package ha3;

import androidx.compose.foundation.C1882e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3303e0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;
import zb3.C87070f;

/* compiled from: SelectionIndicatorUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001e\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Ljava/time/LocalDate;", "date", "", "showGradientOnMonthEdge", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/time/LocalDate;Z)Landroidx/compose/ui/Modifier;", "Ll2/h;", "overlappingSize", "b", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ha3.b */
/* loaded from: classes7.dex */
public final class C31663b {

    /* compiled from: SelectionIndicatorUtils.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ha3.b$a */
    public static final class a extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f119083d;

        /* renamed from: e */
        public final /* synthetic */ LocalDate f119084e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, LocalDate localDate) {
            super(3);
            this.f119083d = z14;
            this.f119084e = localDate;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m94074a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM6778d;
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(198721918);
            if (C3049b.m12463J()) {
                C3049b.m12472S(198721918, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.selectionIndicator.backgroundForMidRangeSelection.<anonymous> (SelectionIndicatorUtils.kt:17)");
            }
            if (this.f119083d) {
                interfaceC3048a.mo12271u(-1333753254);
                int dayOfMonth = this.f119084e.getDayOfMonth();
                if (dayOfMonth == this.f119084e.lengthOfMonth()) {
                    interfaceC3048a.mo12271u(-1333696276);
                    AbstractC3154b0.Companion companion = AbstractC3154b0.INSTANCE;
                    C87070f c87070f = C87070f.f359992a;
                    modifierM6778d = C1882e.m6776b(composed, AbstractC3154b0.Companion.m13216c(companion, C41063f.m123530q(Color.m13116j(c87070f.m273299h(interfaceC3048a, 6)), Color.m13116j(c87070f.m273299h(interfaceC3048a, 6)), Color.m13116j(c87070f.m273292a(interfaceC3048a, 6))), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null);
                    interfaceC3048a.mo12262r();
                } else if (dayOfMonth == 1) {
                    interfaceC3048a.mo12271u(-1333235988);
                    AbstractC3154b0.Companion companion2 = AbstractC3154b0.INSTANCE;
                    C87070f c87070f2 = C87070f.f359992a;
                    modifierM6778d = C1882e.m6776b(composed, AbstractC3154b0.Companion.m13216c(companion2, C41063f.m123530q(Color.m13116j(c87070f2.m273292a(interfaceC3048a, 6)), Color.m13116j(c87070f2.m273299h(interfaceC3048a, 6)), Color.m13116j(c87070f2.m273299h(interfaceC3048a, 6))), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-1332783388);
                    modifierM6778d = C1882e.m6778d(composed, C87070f.f359992a.m273299h(interfaceC3048a, 6), null, 2, null);
                    interfaceC3048a.mo12262r();
                }
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1332656908);
                modifierM6778d = C1882e.m6778d(composed, C87070f.f359992a.m273299h(interfaceC3048a, 6), null, 2, null);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM6778d;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m94074a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: SelectionIndicatorUtils.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ha3.b$b */
    public static final class b extends Lambda implements Function3<InterfaceC3327m0, InterfaceC3318j0, C42753b, InterfaceC3324l0> {

        /* renamed from: d */
        public final /* synthetic */ float f119085d;

        /* compiled from: SelectionIndicatorUtils.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ha3.b$b$a */
        public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC3298c1 f119086d;

            /* renamed from: e */
            public final /* synthetic */ int f119087e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC3298c1 abstractC3298c1, int i14) {
                super(1);
                this.f119086d = abstractC3298c1;
                this.f119087e = i14;
            }

            /* renamed from: a */
            public final void m94076a(@NotNull AbstractC3298c1.a layout) {
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                AbstractC3298c1 abstractC3298c1 = this.f119086d;
                int i14 = this.f119087e;
                AbstractC3298c1.a.m14006m(layout, abstractC3298c1, i14 / 2, i14 / 2, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m94076a(aVar);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14) {
            super(3);
            this.f119085d = f14;
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC3324l0 m94075a(@NotNull InterfaceC3327m0 layout, @NotNull InterfaceC3318j0 measurable, long j14) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            Intrinsics.checkNotNullParameter(measurable, "measurable");
            int iMo6757S0 = layout.mo6757S0(C42759h.m134762p(this.f119085d * 2));
            AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(C42753b.m134719d(j14, 0, C42753b.m134727l(j14) == Integer.MAX_VALUE ? C42753b.m134727l(j14) : C42753b.m134727l(j14) + iMo6757S0, 0, C42753b.m134726k(j14) == Integer.MAX_VALUE ? C42753b.m134726k(j14) : C42753b.m134726k(j14) + iMo6757S0, 5, null));
            return InterfaceC3327m0.m14130T0(layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + iMo6757S0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + iMo6757S0, null, new a(abstractC3298c1Mo14089Y0, iMo6757S0), 4, null);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3327m0 interfaceC3327m0, InterfaceC3318j0 interfaceC3318j0, C42753b c42753b) {
            return m94075a(interfaceC3327m0, interfaceC3318j0, c42753b.getValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m94072a(@NotNull Modifier modifier, @NotNull LocalDate date, boolean z14) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        return C3093f.m12880c(modifier, null, new a(z14, date), 1, null);
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m94073b(@NotNull Modifier overlapBy, float f14) {
        Intrinsics.checkNotNullParameter(overlapBy, "$this$overlapBy");
        return C3303e0.m14041a(overlapBy, new b(f14));
    }
}
