package com.expedia.hotels.searchresults.splitview;

import android.content.res.Resources;
import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.AbstractC1844w;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.searchresults.splitview.SearchResultsSplitViewKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import db3.C21575f;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76886c;
import kotlin.C76888c1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: SearchResultsSplitView.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aS\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aE\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000e2\b\b\u0001\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006 ²\u0006\f\u0010\u001f\u001a\u00020\u00148\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/hotels/searchresults/splitview/SheetState;", "bottomSheetState", "Lxv3/o0;", "scope", "", "mapFABYOffset", "Lkotlin/Function0;", "", "sheetContent", "content", "SearchResultsSplitView", "(Landroidx/compose/ui/Modifier;Lcom/expedia/hotels/searchresults/splitview/SheetState;Lxv3/o0;FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "mapButtonVisible", "onClick", "FloatingMapButton", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "shouldCollapseSemantics", "", "contentDescriptionResource", "", "collapsedTestTag", "onCollapsedSemanticsClick", "ContentWithCollapsibleSemantics", "(ZILjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "state", "Landroidx/compose/ui/graphics/f2;", "animatedShape", "(Lcom/expedia/hotels/searchresults/splitview/SheetState;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/f2;", "mapFabOffset", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SearchResultsSplitViewKt {

    /* compiled from: SearchResultsSplitView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.hotels.searchresults.splitview.SearchResultsSplitViewKt$FloatingMapButton$1 */
    public static final class C157661 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ String $fabAccessibility;
        final /* synthetic */ C3143y $focusRequester;
        final /* synthetic */ C76888c1<Boolean> $mapButtonVisibleState;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function0<Unit> $onClick;

        /* compiled from: SearchResultsSplitView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expedia.hotels.searchresults.splitview.SearchResultsSplitViewKt$FloatingMapButton$1$3, reason: invalid class name */
        public static final class AnonymousClass3 implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {
            final /* synthetic */ String $fabAccessibility;
            final /* synthetic */ C3143y $focusRequester;
            final /* synthetic */ C76888c1<Boolean> $mapButtonVisibleState;
            final /* synthetic */ Function0<Unit> $onClick;

            public AnonymousClass3(C3143y c3143y, String str, Function0<Unit> function0, C76888c1<Boolean> c76888c1) {
                this.$focusRequester = c3143y;
                this.$fabAccessibility = str;
                this.$onClick = function0;
                this.$mapButtonVisibleState = c76888c1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(String str, InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241632d0(semantics, str);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC1813g, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1720640785, i14, -1, "com.expedia.hotels.searchresults.splitview.FloatingMapButton.<anonymous>.<anonymous> (SearchResultsSplitView.kt:153)");
                }
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(AbstractC82441k.b.f340271b, new AbstractC82436f.Leading(C18515R.drawable.icon__map, null, 2, null), C71330i.m223057b(C9671R.string.hotel_results_map_button, interfaceC3048a, 0), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
                Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(C3144z.m13102a(Modifier.INSTANCE, this.$focusRequester), false, null, 3, null), SplitViewTestTags.MAP_FAB);
                interfaceC3048a.mo12271u(615058168);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.$fabAccessibility);
                final String str = this.$fabAccessibility;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.splitview.x
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SearchResultsSplitViewKt.C157661.AnonymousClass3.invoke$lambda$1$lambda$0(str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, this.$onClick, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), null, interfaceC3048a, 0, 8);
                Unit unit = Unit.f159932a;
                interfaceC3048a.mo12271u(615062332);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$mapButtonVisibleState);
                C76888c1<Boolean> c76888c1 = this.$mapButtonVisibleState;
                C3143y c3143y = this.$focusRequester;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new SearchResultsSplitViewKt$FloatingMapButton$1$3$2$1(c76888c1, c3143y, null);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        public C157661(C76888c1<Boolean> c76888c1, Modifier modifier, C3143y c3143y, String str, Function0<Unit> function0) {
            this.$mapButtonVisibleState = c76888c1;
            this.$modifier = modifier;
            this.$focusRequester = c3143y;
            this.$fabAccessibility = str;
            this.$onClick = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C42765n invoke$lambda$1$lambda$0(C42769r c42769r) {
            return C42765n.m134802b(C42766o.m134819a(0, C42769r.m134845f(c42769r.getPackedValue())));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C42765n invoke$lambda$3$lambda$2(C42769r c42769r) {
            return C42765n.m134802b(C42766o.m134819a(0, C42769r.m134845f(c42769r.getPackedValue())));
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
                C3049b.m12472S(689964777, i14, -1, "com.expedia.hotels.searchresults.splitview.FloatingMapButton.<anonymous> (SearchResultsSplitView.kt:147)");
            }
            interfaceC3048a.mo12271u(1576986827);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.splitview.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchResultsSplitViewKt.C157661.invoke$lambda$1$lambda$0((C42769r) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            AbstractC1840u abstractC1840uM6489C = C1836s.m6489C(null, (Function1) objMo12199O, 1, null);
            interfaceC3048a.mo12271u(1576988651);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.hotels.searchresults.splitview.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchResultsSplitViewKt.C157661.invoke$lambda$3$lambda$2((C42769r) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            AbstractC1844w abstractC1844wM6495I = C1836s.m6495I(null, (Function1) objMo12199O2, 1, null);
            C76888c1<Boolean> c76888c1 = this.$mapButtonVisibleState;
            C1811f.m6366f(c76888c1, this.$modifier, abstractC1840uM6489C, abstractC1844wM6495I, null, C76975c.m241308e(1720640785, true, new AnonymousClass3(this.$focusRequester, this.$fabAccessibility, this.$onClick, c76888c1), interfaceC3048a, 54), interfaceC3048a, C76888c1.f312130d | 200064, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void ContentWithCollapsibleSemantics(final boolean z14, final int i14, @NotNull final String collapsedTestTag, @NotNull final Function0<Unit> onCollapsedSemanticsClick, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(collapsedTestTag, "collapsedTestTag");
        Intrinsics.checkNotNullParameter(onCollapsedSemanticsClick, "onCollapsedSemanticsClick");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-126735783);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(collapsedTestTag) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCollapsedSemanticsClick) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i17 = i16;
        if ((i17 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-126735783, i17, -1, "com.expedia.hotels.searchresults.splitview.ContentWithCollapsibleSemantics (SearchResultsSplitView.kt:196)");
            }
            final String strM223057b = C71330i.m223057b(i14, interfaceC3048aMo12172C, (i17 >> 3) & 14);
            Modifier modifierM8471d = C2258n.m8471d(Modifier.INSTANCE, z14, null, null, onCollapsedSemanticsClick, 6, null);
            interfaceC3048aMo12172C.mo12271u(458137645);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(458140119);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM223057b) | ((i17 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.splitview.r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SearchResultsSplitViewKt.ContentWithCollapsibleSemantics$lambda$13$lambda$12(strM223057b, collapsedTestTag, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifierM8471d = C77028m.m241495c(modifierM8471d, (Function1) objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            content.invoke(interfaceC3048aMo12172C, Integer.valueOf((i17 >> 12) & 14));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.splitview.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsSplitViewKt.ContentWithCollapsibleSemantics$lambda$15(z14, i14, collapsedTestTag, onCollapsedSemanticsClick, content, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentWithCollapsibleSemantics$lambda$13$lambda$12(String str, String str2, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        C77035t.m241666u0(clearAndSetSemantics, str2);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentWithCollapsibleSemantics$lambda$15(boolean z14, int i14, String str, Function0 function0, Function2 function2, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        ContentWithCollapsibleSemantics(z14, i14, str, function0, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    public static final void FloatingMapButton(@NotNull Modifier modifier, final boolean z14, @NotNull Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final Modifier modifier2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-630159587);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            function0 = onClick;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-630159587, i15, -1, "com.expedia.hotels.searchresults.splitview.FloatingMapButton (SearchResultsSplitView.kt:139)");
            }
            String strM223057b = C71330i.m223057b(C15181R.string.hotel_results_map_button_accessibility, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1685926830);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1685928827);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C76888c1(Boolean.FALSE);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C76888c1 c76888c1 = (C76888c1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            c76888c1.m240903i(Boolean.valueOf(z14));
            modifier2 = modifier;
            function0 = onClick;
            C21575f.m63405d(null, C76975c.m241308e(689964777, true, new C157661(c76888c1, modifier2, c3143y, strM223057b, function0), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.splitview.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsSplitViewKt.FloatingMapButton$lambda$11(modifier2, z14, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingMapButton$lambda$11(Modifier modifier, boolean z14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        FloatingMapButton(modifier, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SearchResultsSplitView(androidx.compose.p019ui.Modifier r33, com.expedia.hotels.searchresults.splitview.SheetState r34, xv3.InterfaceC84103o0 r35, float r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.splitview.SearchResultsSplitViewKt.SearchResultsSplitView(androidx.compose.ui.Modifier, com.expedia.hotels.searchresults.splitview.SheetState, xv3.o0, float, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    private static final int SearchResultsSplitView$lambda$1(InterfaceC53426d3<Integer> interfaceC53426d3) {
        return interfaceC53426d3.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C42765n SearchResultsSplitView$lambda$6$lambda$3$lambda$2(InterfaceC53426d3 interfaceC53426d3, InterfaceC42755d offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return C42765n.m134802b(C42766o.m134819a(0, SearchResultsSplitView$lambda$1(interfaceC53426d3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchResultsSplitView$lambda$7(Modifier modifier, SheetState sheetState, InterfaceC84103o0 interfaceC84103o0, float f14, Function2 function2, Function2 function22, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        SearchResultsSplitView(modifier, sheetState, interfaceC84103o0, f14, function2, function22, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC84046b2 SearchResultsSplitView$showList(InterfaceC84103o0 interfaceC84103o0, SheetState sheetState) {
        return C84086k.m264625d(interfaceC84103o0, null, null, new SearchResultsSplitViewKt$SearchResultsSplitView$showList$1(sheetState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC84046b2 SearchResultsSplitView$showMap(InterfaceC84103o0 interfaceC84103o0, SheetState sheetState, C3143y c3143y) {
        return C84086k.m264625d(interfaceC84103o0, null, null, new SearchResultsSplitViewKt$SearchResultsSplitView$showMap$1(sheetState, c3143y, null), 3, null);
    }

    private static final InterfaceC3172f2 animatedShape(SheetState sheetState, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1061465631);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1061465631, i14, -1, "com.expedia.hotels.searchresults.splitview.animatedShape (SearchResultsSplitView.kt:209)");
        }
        float f14 = 8;
        float fMo6765w1 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(C42759h.m134762p(f14));
        Float offset$hotels_release = sheetState.getOffset$hotels_release();
        float fFloatValue = offset$hotels_release != null ? offset$hotels_release.floatValue() : Float.MAX_VALUE;
        InterfaceC53426d3<C42759h> interfaceC53426d3M240889c = C76886c.m240889c((sheetState.getTargetValue() == SheetValue.Expanded && ((Float.NEGATIVE_INFINITY > fFloatValue ? 1 : (Float.NEGATIVE_INFINITY == fFloatValue ? 0 : -1)) <= 0 && (fFloatValue > fMo6765w1 ? 1 : (fFloatValue == fMo6765w1 ? 0 : -1)) <= 0)) ? C42759h.m134762p(0) : C42759h.m134762p(f14), null, "SheetShapeAnimation", null, interfaceC3048a, 384, 10);
        RoundedCornerShape roundedCornerShapeM8722f = C2329e.m8722f(interfaceC53426d3M240889c.getValue().m134769v(), interfaceC53426d3M240889c.getValue().m134769v(), 0.0f, 0.0f, 12, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8722f;
    }
}
