package com.expedia.search.p140ui.startsearch;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.LazyBlockComposer;
import com.expedia.bookings.utils.Constants;
import com.expedia.search.p141vo.StartSearchState;
import com.expediagroup.egds.tokens.C18516a;
import java.util.Iterator;
import kotlin.C72522f;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import p274h0.C31127c;
import p274h0.C31131g;
import p307i2.C33519j;
import p307i2.C33529t;
import p658v0.C76975c;
import p724x1.TextStyle;

/* compiled from: StartSearchScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class StartSearchScreenKt$StartSearchScreen$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ LazyBlockComposer $blockComposer;
    final /* synthetic */ InterfaceC2006f1 $contentPadding;
    final /* synthetic */ String $heading;
    final /* synthetic */ InterfaceC2006f1 $headingPaddingValues;
    final /* synthetic */ boolean $isRefreshing;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ Function1<Object, Unit> $onAction;
    final /* synthetic */ C31131g $pullRefreshState;
    final /* synthetic */ StartSearchState $startSearchState;
    final /* synthetic */ InterfaceC2021k $this_Box;

    public StartSearchScreenKt$StartSearchScreen$1$1(Modifier modifier, InterfaceC2006f1 interfaceC2006f1, String str, InterfaceC2006f1 interfaceC2006f12, StartSearchState startSearchState, LazyBlockComposer lazyBlockComposer, Function1<Object, Unit> function1, boolean z14, C31131g c31131g, InterfaceC2021k interfaceC2021k) {
        this.$modifier = modifier;
        this.$contentPadding = interfaceC2006f1;
        this.$heading = str;
        this.$headingPaddingValues = interfaceC2006f12;
        this.$startSearchState = startSearchState;
        this.$blockComposer = lazyBlockComposer;
        this.$onAction = function1;
        this.$isRefreshing = z14;
        this.$pullRefreshState = c31131g;
        this.$this_Box = interfaceC2021k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(final String str, StartSearchState startSearchState, final InterfaceC2006f1 interfaceC2006f1, LazyBlockComposer lazyBlockComposer, Function1 function1, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (str != null && !StringsKt.m130339n0(str)) {
            InterfaceC2252x.m8447f(LazyColumn, "start_search_heading", null, C76975c.m241306c(1371953781, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.search.ui.startsearch.StartSearchScreenKt$StartSearchScreen$1$1$1$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC2082c, interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1371953781, i14, -1, "com.expedia.search.ui.startsearch.StartSearchScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StartSearchScreen.kt:48)");
                    }
                    Modifier modifierM7347j = C1998d1.m7347j(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC2006f1);
                    int iM99525a = C33519j.INSTANCE.m99525a();
                    TextStyle textStyleM228467N0 = C72522f.f292892a.m228467N0(interfaceC3048a, C72522f.f292893b);
                    int iM99604b = C33529t.INSTANCE.m99604b();
                    FontWeight fontWeightM31075a = FontWeight.INSTANCE.m31075a();
                    C2711a4.m10603b(str, modifierM7347j, C18516a.f60310a.m47331Wo(interfaceC3048a, C18516a.f60311b), 0L, null, fontWeightM31075a, null, 0L, null, C33519j.m99518h(iM99525a), 0L, iM99604b, false, 1, 0, null, textStyleM228467N0, interfaceC3048a, 196608, 3120, 54744);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }), 2, null);
        }
        Iterator<T> it = startSearchState.getItems().iterator();
        while (it.hasNext()) {
            LazyBlockComposer.DefaultImpls.block$default(lazyBlockComposer, (Block) it.next(), LazyColumn, null, function1, 4, null);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-569873018, i14, -1, "com.expedia.search.ui.startsearch.StartSearchScreen.<anonymous>.<anonymous> (StartSearchScreen.kt:45)");
        }
        Modifier modifier = this.$modifier;
        InterfaceC2006f1 interfaceC2006f1 = this.$contentPadding;
        interfaceC3048a.mo12271u(-65171933);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$heading) | interfaceC3048a.mo12268t(this.$headingPaddingValues) | interfaceC3048a.mo12203Q(this.$startSearchState) | interfaceC3048a.mo12203Q(this.$blockComposer) | interfaceC3048a.mo12268t(this.$onAction);
        final String str = this.$heading;
        final StartSearchState startSearchState = this.$startSearchState;
        final InterfaceC2006f1 interfaceC2006f12 = this.$headingPaddingValues;
        final LazyBlockComposer lazyBlockComposer = this.$blockComposer;
        final Function1<Object, Unit> function1 = this.$onAction;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Function1 function12 = new Function1() { // from class: com.expedia.search.ui.startsearch.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StartSearchScreenKt$StartSearchScreen$1$1.invoke$lambda$2$lambda$1(str, startSearchState, interfaceC2006f12, lazyBlockComposer, function1, (InterfaceC2252x) obj);
                }
            };
            interfaceC3048a.mo12187I(function12);
            objMo12199O = function12;
        }
        interfaceC3048a.mo12262r();
        C2080b.m7739a(modifier, null, interfaceC2006f1, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048a, 0, Constants.SWIPE_THRESHOLD_VELOCITY);
        C31127c.m92818d(this.$isRefreshing, this.$pullRefreshState, this.$this_Box.mo7508d(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12810m()), 0L, 0L, false, interfaceC3048a, C31131g.f116626j << 3, 56);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
