package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2007f2;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2709a2;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18526k;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Iterator;
import java.util.List;
import jr3.C37921a;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.C75358e;
import kotlin.C75360g;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.C42760i;
import p396l2.C42769r;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81427q0;
import p724x1.C81429r0;
import p724x1.TextStyle;
import sb3.Option;

/* compiled from: EGDSSelects.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001am\u0010\u0010\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aw\u0010\u0013\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001e\u001a\u00020\u001d2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010 \u001a\u00020\u000b*\u00020\u000bH\u0002¢\u0006\u0004\b \u0010!\u001a\u001a\u0010#\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001dH\u0003ø\u0001\u0000¢\u0006\u0004\b#\u0010$\"\u0014\u0010&\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%\"\u0014\u0010'\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010%\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, m122960d2 = {"", "Lsb3/t;", UrlParamsAndKeys.optionsParam, "Lkotlin/Function1;", "", "onClick", "Ln0/i1;", "", "expanded", "Lkotlin/Function0;", "expandStateUpdate", "Landroidx/compose/ui/Modifier;", "modifier", "selection", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "b", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Ln0/i1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lsb3/t;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/runtime/a;II)V", "dropdownModifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Ln0/i1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Lsb3/t;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "context", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "count", "", "i", "(Landroid/content/Context;II)Ljava/lang/String;", "Ll2/h;", "g", "(Ljava/util/List;Landroidx/compose/runtime/a;I)F", "j", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "longestTextWidth", "h", "(FLandroidx/compose/runtime/a;I)F", "F", "dropdownMenuItemDefaultMinWidth", "dropdownMenuItemDefaultMaxWidth", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.o0 */
/* loaded from: classes7.dex */
public final class C18447o0 {

    /* renamed from: a */
    public static final float f57608a = C42759h.m134762p(112);

    /* renamed from: b */
    public static final float f57609b = C42759h.m134762p(280);

    /* compiled from: EGDSSelects.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.o0$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Option> f57610d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Option, Unit> f57611e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f57612f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f57613g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f57614h;

        /* renamed from: i */
        public final /* synthetic */ Option f57615i;

        /* renamed from: j */
        public final /* synthetic */ LazyListState f57616j;

        /* renamed from: k */
        public final /* synthetic */ int f57617k;

        /* renamed from: l */
        public final /* synthetic */ int f57618l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<Option> list, Function1<? super Option, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0, Modifier modifier, Option option, LazyListState lazyListState, int i14, int i15) {
            super(2);
            this.f57610d = list;
            this.f57611e = function1;
            this.f57612f = interfaceC53449i1;
            this.f57613g = function0;
            this.f57614h = modifier;
            this.f57615i = option;
            this.f57616j = lazyListState;
            this.f57617k = i14;
            this.f57618l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18447o0.m46187b(this.f57610d, this.f57611e, this.f57612f, this.f57613g, this.f57614h, this.f57615i, this.f57616j, interfaceC3048a, C53512x1.m167679a(this.f57617k | 1), this.f57618l);
        }
    }

    /* compiled from: EGDSSelects.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.o0$b */
    public static final class b extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Option> f57619d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f57620e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f57621f;

        /* renamed from: g */
        public final /* synthetic */ LazyListState f57622g;

        /* renamed from: h */
        public final /* synthetic */ Ref.IntRef f57623h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Option, Unit> f57624i;

        /* renamed from: j */
        public final /* synthetic */ Context f57625j;

        /* renamed from: k */
        public final /* synthetic */ Modifier f57626k;

        /* compiled from: EGDSSelects.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.o0$b$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final a f57627d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241616R(semantics);
                C77035t.m241666u0(semantics, "EGDSSelect");
            }
        }

        /* compiled from: EGDSSelects.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u000b¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/foundation/lazy/c;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lsb3/t;", "item", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/c;ILsb3/t;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.o0$b$b, reason: collision with other inner class name */
        public static final class C89583b extends Lambda implements Function5<InterfaceC2082c, Integer, Option, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Ref.IntRef f57628d;

            /* renamed from: e */
            public final /* synthetic */ float f57629e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f57630f;

            /* renamed from: g */
            public final /* synthetic */ Function1<Option, Unit> f57631g;

            /* renamed from: h */
            public final /* synthetic */ Context f57632h;

            /* renamed from: i */
            public final /* synthetic */ List<Option> f57633i;

            /* renamed from: j */
            public final /* synthetic */ Modifier f57634j;

            /* compiled from: EGDSSelects.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            /* renamed from: com.expediagroup.egds.components.core.composables.o0$b$b$a */
            public static final class a extends Lambda implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ Ref.IntRef f57635d;

                /* renamed from: e */
                public final /* synthetic */ int f57636e;

                /* renamed from: f */
                public final /* synthetic */ Function0<Unit> f57637f;

                /* renamed from: g */
                public final /* synthetic */ Function1<Option, Unit> f57638g;

                /* renamed from: h */
                public final /* synthetic */ Option f57639h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Ref.IntRef intRef, int i14, Function0<Unit> function0, Function1<? super Option, Unit> function1, Option option) {
                    super(0);
                    this.f57635d = intRef;
                    this.f57636e = i14;
                    this.f57637f = function0;
                    this.f57638g = function1;
                    this.f57639h = option;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f57635d.f160326d = this.f57636e;
                    this.f57637f.invoke();
                    this.f57638g.invoke(this.f57639h);
                }
            }

            /* compiled from: EGDSSelects.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: com.expediagroup.egds.components.core.composables.o0$b$b$b, reason: collision with other inner class name */
            public static final class C89584b extends Lambda implements Function1<InterfaceC77038w, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Ref.IntRef f57640d;

                /* renamed from: e */
                public final /* synthetic */ int f57641e;

                /* renamed from: f */
                public final /* synthetic */ Context f57642f;

                /* renamed from: g */
                public final /* synthetic */ List<Option> f57643g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89584b(Ref.IntRef intRef, int i14, Context context, List<Option> list) {
                    super(1);
                    this.f57640d = intRef;
                    this.f57641e = i14;
                    this.f57642f = context;
                    this.f57643g = list;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                    invoke2(interfaceC77038w);
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC77038w semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
                    if (this.f57640d.f160326d == this.f57641e) {
                        C77035t.m241656p0(semantics, true);
                    }
                    C77035t.m241632d0(semantics, C18447o0.m46194i(this.f57642f, this.f57641e, this.f57643g.size()));
                }
            }

            /* compiled from: EGDSSelects.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: com.expediagroup.egds.components.core.composables.o0$b$b$c */
            public static final class c extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Option f57644d;

                /* renamed from: e */
                public final /* synthetic */ Modifier f57645e;

                /* renamed from: f */
                public final /* synthetic */ int f57646f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(Option option, Modifier modifier, int i14) {
                    super(3);
                    this.f57644d = option;
                    this.f57645e = modifier;
                    this.f57646f = i14;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(@NotNull InterfaceC2035o1 DropdownMenuItemContainer, InterfaceC3048a interfaceC3048a, int i14) {
                    Intrinsics.checkNotNullParameter(DropdownMenuItemContainer, "$this$DropdownMenuItemContainer");
                    if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1772712448, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSSelects.<anonymous>.<anonymous>.<anonymous> (EGDSSelects.kt:128)");
                    }
                    String label = this.f57644d.getLabel();
                    TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228482Y(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0);
                    long jM236342e = C75358e.f305075a.m236342e(interfaceC3048a, 6);
                    int iM99530f = C33519j.INSTANCE.m99530f();
                    C2711a4.m10603b(label, C3519q2.m15206a(C2043r1.m7565I(this.f57645e, InterfaceC3070c.INSTANCE.m12808k(), false, 2, null), "selectOption" + this.f57646f), jM236342e, 0L, null, null, null, 0L, null, C33519j.m99518h(iM99530f), 0L, 0, false, 0, 0, null, textStyleM32277c, interfaceC3048a, 0, 0, 65016);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89583b(Ref.IntRef intRef, float f14, Function0<Unit> function0, Function1<? super Option, Unit> function1, Context context, List<Option> list, Modifier modifier) {
                super(5);
                this.f57628d = intRef;
                this.f57629e = f14;
                this.f57630f = function0;
                this.f57631g = function1;
                this.f57632h = context;
                this.f57633i = list;
                this.f57634j = modifier;
            }

            /* renamed from: a */
            public final void m46197a(@NotNull InterfaceC2082c ScrollableDropdownMenu, int i14, @NotNull Option item, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                Intrinsics.checkNotNullParameter(ScrollableDropdownMenu, "$this$ScrollableDropdownMenu");
                Intrinsics.checkNotNullParameter(item, "item");
                if ((i15 & 112) == 0) {
                    i16 = (interfaceC3048a.mo12283y(i14) ? 32 : 16) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 896) == 0) {
                    i16 |= interfaceC3048a.mo12268t(item) ? 256 : 128;
                }
                if ((i16 & 5841) == 1168 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1595607546, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSSelects.<anonymous>.<anonymous> (EGDSSelects.kt:111)");
                }
                C75360g.m236366a(new a(this.f57628d, i14, this.f57630f, this.f57631g, item), C77028m.m241498f(C2043r1.m7557A(C2043r1.m7576k(C1882e.m6778d(Modifier.INSTANCE, C75358e.f305075a.m236349l(this.f57628d.f160326d == i14, interfaceC3048a, 48), null, 2, null), C18518c.f60317a.m48444q4(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null), this.f57629e), false, new C89584b(this.f57628d, i14, this.f57632h, this.f57633i), 1, null), false, null, null, C76975c.m241308e(1772712448, true, new c(item, this.f57634j, i14), interfaceC3048a, 54), interfaceC3048a, 196608, 28);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, Option option, InterfaceC3048a interfaceC3048a, Integer num2) {
                m46197a(interfaceC2082c, num.intValue(), option, interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<Option> list, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0, LazyListState lazyListState, Ref.IntRef intRef, Function1<? super Option, Unit> function1, Context context, Modifier modifier) {
            super(3);
            this.f57619d = list;
            this.f57620e = interfaceC53449i1;
            this.f57621f = function0;
            this.f57622g = lazyListState;
            this.f57623h = intRef;
            this.f57624i = function1;
            this.f57625j = context;
            this.f57626k = modifier;
        }

        /* renamed from: a */
        public final void m46196a(@NotNull InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 14) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1277927678, i15, -1, "com.expediagroup.egds.components.core.composables.EGDSSelects.<anonymous> (EGDSSelects.kt:90)");
            }
            interfaceC3048a.mo12271u(-1672810493);
            float fMo7530f = C42753b.m134725j(BoxWithConstraints.getConstraints()) ? BoxWithConstraints.mo7530f() : C18447o0.m46193h(C18447o0.m46192g(this.f57619d, interfaceC3048a, 8), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            boolean zBooleanValue = this.f57620e.getValue().booleanValue();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            long jM134773a = C42760i.m134773a(c18518c.m48143E4(interfaceC3048a, i16), c18518c.m48143E4(interfaceC3048a, i16));
            Modifier modifierM46195j = C18447o0.m46195j(C1882e.m6778d(C3091s.m12877b(C77028m.m241498f(Modifier.INSTANCE, false, a.f57627d, 1, null), C18526k.f60332a.m48612e(interfaceC3048a, C18526k.f60333b).getElevation(), null, false, 0L, 0L, 26, null), C75358e.f305075a.m236338a(interfaceC3048a, 6), null, 2, null));
            List<Option> list = this.f57619d;
            Function0<Unit> function0 = this.f57621f;
            C75360g.m236367b(zBooleanValue, list, function0, this.f57622g, modifierM46195j, jM134773a, null, C76975c.m241308e(1595607546, true, new C89583b(this.f57623h, fMo7530f, function0, this.f57624i, this.f57625j, list, this.f57626k), interfaceC3048a, 54), interfaceC3048a, 12582976, 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m46196a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSelects.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.o0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Option> f57647d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Option, Unit> f57648e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f57649f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f57650g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f57651h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f57652i;

        /* renamed from: j */
        public final /* synthetic */ Option f57653j;

        /* renamed from: k */
        public final /* synthetic */ LazyListState f57654k;

        /* renamed from: l */
        public final /* synthetic */ int f57655l;

        /* renamed from: m */
        public final /* synthetic */ int f57656m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<Option> list, Function1<? super Option, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0, Modifier modifier, Modifier modifier2, Option option, LazyListState lazyListState, int i14, int i15) {
            super(2);
            this.f57647d = list;
            this.f57648e = function1;
            this.f57649f = interfaceC53449i1;
            this.f57650g = function0;
            this.f57651h = modifier;
            this.f57652i = modifier2;
            this.f57653j = option;
            this.f57654k = lazyListState;
            this.f57655l = i14;
            this.f57656m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18447o0.m46186a(this.f57647d, this.f57648e, this.f57649f, this.f57650g, this.f57651h, this.f57652i, this.f57653j, this.f57654k, interfaceC3048a, C53512x1.m167679a(this.f57655l | 1), this.f57656m);
        }
    }

    /* compiled from: EGDSSelects.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.o0$d */
    public static final class d extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public static final d f57657d = new d();

        public d() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m46198a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(2109845090);
            if (C3049b.m12463J()) {
                C3049b.m12472S(2109845090, i14, -1, "com.expediagroup.egds.components.core.composables.menuContainerHeightModifier.<anonymous> (EGDSSelects.kt:172)");
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            Configuration configuration = (Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
            interfaceC3048a.mo12271u(-450889863);
            InterfaceC2064y1.Companion companion = InterfaceC2064y1.INSTANCE;
            float fMo6764w = interfaceC42755d.mo6764w(C2007f2.m7417e(companion, interfaceC3048a, 8).mo7244d(interfaceC42755d));
            interfaceC3048a.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM134762p = C42759h.m134762p(c18518c.m48185J6(interfaceC3048a, i15) * C57260b.m178530c(interfaceC3048a, 0));
            interfaceC3048a.mo12271u(-450883904);
            float fMo6764w2 = interfaceC42755d.mo6764w(C2007f2.m7415c(companion, interfaceC3048a, 8).mo7242b(interfaceC42755d));
            interfaceC3048a.mo12262r();
            Modifier modifierM7576k = C2043r1.m7576k(composed, 0.0f, C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(configuration.screenHeightDp) - C42759h.m134762p(c18518c.m48493w5(interfaceC3048a, i15) * 2)) - fMo6764w) - fMo6764w2) - fM134762p), 1, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM7576k;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m46198a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: a */
    public static final void m46186a(@NotNull List<Option> options, @NotNull Function1<? super Option, Unit> onClick, @NotNull InterfaceC53449i1<Boolean> expanded, @NotNull Function0<Unit> expandStateUpdate, Modifier modifier, Modifier modifier2, Option option, LazyListState lazyListState, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        LazyListState lazyListStateM7737c;
        int i16;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(expanded, "expanded");
        Intrinsics.checkNotNullParameter(expandStateUpdate, "expandStateUpdate");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2100078892);
        Modifier modifier3 = (i15 & 16) != 0 ? Modifier.INSTANCE : modifier;
        Modifier modifier4 = (i15 & 32) != 0 ? Modifier.INSTANCE : modifier2;
        Option option2 = (i15 & 64) != 0 ? null : option;
        if ((i15 & 128) != 0) {
            lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            i16 = i14 & (-29360129);
        } else {
            lazyListStateM7737c = lazyListState;
            i16 = i14;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(2100078892, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSSelects (EGDSSelects.kt:86)");
        }
        Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        LazyListState lazyListState2 = lazyListStateM7737c;
        Modifier modifier5 = modifier3;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.f160326d = option2 != null ? options.indexOf(option2) : -1;
        Modifier modifier6 = modifier4;
        C2027m.m7517a(modifier6, null, false, C76975c.m241308e(-1277927678, true, new b(options, expanded, expandStateUpdate, lazyListState2, intRef, onClick, context, modifier5), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 15) & 14) | 3072, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(options, onClick, expanded, expandStateUpdate, modifier5, modifier6, option2, lazyListState2, i14, i15));
        }
    }

    /* renamed from: b */
    public static final void m46187b(@NotNull List<Option> options, @NotNull Function1<? super Option, Unit> onClick, @NotNull InterfaceC53449i1<Boolean> expanded, @NotNull Function0<Unit> expandStateUpdate, Modifier modifier, Option option, LazyListState lazyListState, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        LazyListState lazyListStateM7737c;
        int i16;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(expanded, "expanded");
        Intrinsics.checkNotNullParameter(expandStateUpdate, "expandStateUpdate");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-414762145);
        Modifier modifier2 = (i15 & 16) != 0 ? Modifier.INSTANCE : modifier;
        Option option2 = (i15 & 32) != 0 ? null : option;
        if ((i15 & 64) != 0) {
            i16 = i14 & (-3670017);
            lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
        } else {
            lazyListStateM7737c = lazyListState;
            i16 = i14;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-414762145, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSSelects (EGDSSelects.kt:63)");
        }
        Modifier modifier3 = modifier2;
        int i17 = i16 << 3;
        m46186a(options, onClick, expanded, expandStateUpdate, modifier3, Modifier.INSTANCE, option2, lazyListStateM7737c, interfaceC3048aMo12172C, (i16 & 112) | 196616 | (i16 & 896) | (i16 & 7168) | (57344 & i16) | (3670016 & i17) | (i17 & 29360128), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(options, onClick, expanded, expandStateUpdate, modifier3, option2, lazyListStateM7737c, i14, i15));
        }
    }

    /* renamed from: g */
    public static final float m46192g(List<Option> list, InterfaceC3048a interfaceC3048a, int i14) {
        Integer num;
        interfaceC3048a.mo12271u(-1106988863);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1106988863, i14, -1, "com.expediagroup.egds.components.core.composables.calculateLongestTextWidth (EGDSSelects.kt:155)");
        }
        C81427q0 c81427q0M257750a = C81429r0.m257750a(0, interfaceC3048a, 0, 1);
        TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228482Y(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0);
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        interfaceC3048a.mo12271u(-232729272);
        boolean zMo12268t = interfaceC3048a.mo12268t(c81427q0M257750a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                Integer numValueOf = Integer.valueOf(C42769r.m134846g(C81427q0.m257741b(c81427q0M257750a, ((Option) it.next()).getLabel(), textStyleM32277c, 0, false, 0, 0L, null, null, null, false, 1020, null).getSize()));
                while (it.hasNext()) {
                    Integer num2 = numValueOf;
                    Iterator it4 = it;
                    numValueOf = Integer.valueOf(C42769r.m134846g(C81427q0.m257741b(c81427q0M257750a, ((Option) it.next()).getLabel(), textStyleM32277c, 0, false, 0, 0L, null, null, null, false, 1020, null).getSize()));
                    if (num2.compareTo(numValueOf) >= 0) {
                        numValueOf = num2;
                    }
                    it = it4;
                }
                num = numValueOf;
            } else {
                num = null;
            }
            objMo12199O = C42759h.m134760k(num != null ? interfaceC42755d.mo6764w(num.intValue()) : C42759h.INSTANCE.m134772c());
            interfaceC3048a.mo12187I(objMo12199O);
        }
        float fM134769v = ((C42759h) objMo12199O).m134769v();
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134769v;
    }

    /* renamed from: h */
    public static final float m46193h(float f14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1853875752);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1853875752, i14, -1, "com.expediagroup.egds.components.core.composables.calculateMenuContainerWidth (EGDSSelects.kt:190)");
        }
        C2709a2 c2709a2 = C2709a2.f14022a;
        float fM134769v = ((C42759h) C41123b.m123983u(C42759h.m134760k(C42759h.m134762p(C42759h.m134762p(f14 + C1998d1.m7346i(c2709a2.m10598a(), (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m()))) + C1998d1.m7345h(c2709a2.m10598a(), (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m())))), C42759h.m134760k(f57608a), C42759h.m134760k(f57609b))).m134769v();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134769v;
    }

    /* renamed from: i */
    public static final String m46194i(Context context, int i14, int i15) {
        return C37921a.m113651c(context, C18376R.string.accessibility_select_input_option_position).m113661k("position", i14 + 1).m113661k("count", i15).m113657b().toString();
    }

    /* renamed from: j */
    public static final Modifier m46195j(Modifier modifier) {
        return C3093f.m12880c(modifier, null, d.f57657d, 1, null);
    }
}
