package com.expedia.cars.dropoff;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import com.expedia.cars.C13193R;
import com.expedia.cars.components.DropOffSelectionCardKt;
import com.expedia.cars.components.DropOffSelectionLoadingComponentKt;
import com.expedia.cars.components.DropOffSelectionVehicleComponentKt;
import com.expedia.cars.components.ToolBarKt;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.dropoff.CarDropOffOfferCard;
import com.expedia.cars.data.dropoff.CarDropOffTitle;
import com.expedia.cars.data.dropoff.DropOffSelection;
import com.expedia.cars.dropoff.DropOffSelectionScreenKt;
import com.expedia.cars.dropoff.DropOffSelectionViewEffect;
import com.expedia.cars.dropoff.DropOffSelectionViewEvents;
import com.expedia.cars.map.DropOffPageMapSheetKt;
import com.expedia.cars.navigation.Screen;
import com.expedia.cars.utils.CarsTestingTags;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC47048bv;
import nd3.EnumC54971t;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import tl.CarMap;
import tl.CarOfferCard;

/* compiled from: DropOffSelectionScreen.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ac\u0010\r\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001ay\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aI\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a+\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001aK\u0010 \u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b \u0010!¨\u0006\"²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Ltl/c3$f;", "detailContext", "Lcom/expedia/cars/dropoff/DropOffSelectionViewModel;", "viewModel", "", "minZoomLevel", "Lkotlin/Function1;", "", "", "onNavigate", "Lkotlin/Function0;", "onBackPressed", "openWeb", "CarDropOffSelectionScreen", "(Ltl/c3$f;Lcom/expedia/cars/dropoff/DropOffSelectionViewModel;FLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/cars/dropoff/DropOffSelectionViewState;", "state", "Law3/i;", "Lcom/expedia/cars/dropoff/DropOffSelectionViewEffect;", "effect", "Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents;", "action", "DropOffSelectionScreen", "(Lcom/expedia/cars/dropoff/DropOffSelectionViewState;Law3/i;FLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/f1;", SpacingElement.JSON_PROPERTY_PADDING, "ColumnContent", "(Lcom/expedia/cars/dropoff/DropOffSelectionViewState;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/layout/f1;FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/cars/data/dropoff/DropOffSelection;", "dropOffSelection", "LazyColumnContent", "(Lcom/expedia/cars/data/dropoff/DropOffSelection;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "observeDetailEffect", "(Lcom/expedia/cars/dropoff/DropOffSelectionViewEffect;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DropOffSelectionScreenKt {

    /* compiled from: DropOffSelectionScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.dropoff.DropOffSelectionScreenKt$DropOffSelectionScreen$2 */
    public static final class C138092 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<DropOffSelectionViewEvents, Unit> $action;
        final /* synthetic */ DropOffSelectionViewState $state;

        /* JADX WARN: Multi-variable type inference failed */
        public C138092(DropOffSelectionViewState dropOffSelectionViewState, Function1<? super DropOffSelectionViewEvents, Unit> function1) {
            this.$state = dropOffSelectionViewState;
            this.$action = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(DropOffSelectionViewState dropOffSelectionViewState, InterfaceC77038w semantics) {
            CarDropOffTitle carDropOffTitle;
            Action action;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            DropOffSelection dropOffSelection = dropOffSelectionViewState.getDropOffSelection();
            if (dropOffSelection != null && (carDropOffTitle = dropOffSelection.getCarDropOffTitle()) != null && (action = carDropOffTitle.getAction()) != null) {
                action.getAccessibility();
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(DropOffSelectionViewState dropOffSelectionViewState, Function1 function1) {
            CarDropOffTitle carDropOffTitle;
            Action action;
            DropOffSelection dropOffSelection = dropOffSelectionViewState.getDropOffSelection();
            if (dropOffSelection != null && (carDropOffTitle = dropOffSelection.getCarDropOffTitle()) != null && (action = carDropOffTitle.getAction()) != null) {
                function1.invoke(new DropOffSelectionViewEvents.HandleAction(action, null, 2, null));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            CarDropOffTitle carDropOffTitle;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(211863134, i14, -1, "com.expedia.cars.dropoff.DropOffSelectionScreen.<anonymous> (DropOffSelectionScreen.kt:89)");
            }
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            DropOffSelection dropOffSelection = this.$state.getDropOffSelection();
            String text = (dropOffSelection == null || (carDropOffTitle = dropOffSelection.getCarDropOffTitle()) == null) ? null : carDropOffTitle.getText();
            interfaceC3048a.mo12271u(-699194177);
            if (text == null) {
                text = C71330i.m223057b(C13193R.string.drop_off_loading_screen_toolbar_title, interfaceC3048a, 0);
            }
            String str = text;
            interfaceC3048a.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-699188995);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$state);
            final DropOffSelectionViewState dropOffSelectionViewState = this.$state;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.dropoff.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DropOffSelectionScreenKt.C138092.invoke$lambda$1$lambda$0(dropOffSelectionViewState, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
            interfaceC3048a.mo12271u(-699184867);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$state) | interfaceC3048a.mo12268t(this.$action);
            final DropOffSelectionViewState dropOffSelectionViewState2 = this.$state;
            final Function1<DropOffSelectionViewEvents, Unit> function1 = this.$action;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.cars.dropoff.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DropOffSelectionScreenKt.C138092.invoke$lambda$4$lambda$3(dropOffSelectionViewState2, function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            ToolBarKt.ToolbarComponent(modifierM241498f, str, enumC54971t, null, (Function0) objMo12199O2, interfaceC3048a, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: DropOffSelectionScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC47048bv.values().length];
            try {
                iArr[EnumC47048bv.f188809N.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC47048bv.f188829r.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC47048bv.f188824m.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CarDropOffSelectionScreen(final tl.CarOfferCard.InfositeURL r21, com.expedia.cars.dropoff.DropOffSelectionViewModel r22, float r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.dropoff.DropOffSelectionScreenKt.CarDropOffSelectionScreen(tl.c3$f, com.expedia.cars.dropoff.DropOffSelectionViewModel, float, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    private static final DropOffSelectionViewState CarDropOffSelectionScreen$lambda$1(InterfaceC53426d3<DropOffSelectionViewState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarDropOffSelectionScreen$lambda$2(CarOfferCard.InfositeURL infositeURL, DropOffSelectionViewModel dropOffSelectionViewModel, float f14, Function1 function1, Function0 function0, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CarDropOffSelectionScreen(infositeURL, dropOffSelectionViewModel, f14, function1, function0, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void ColumnContent(@NotNull final DropOffSelectionViewState state, @NotNull final Function1<? super DropOffSelectionViewEvents, Unit> action, @NotNull final InterfaceC2006f1 padding, final float f14, @NotNull final Function0<Unit> onBackPressed, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float f15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1239295397);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(padding) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            f15 = f14;
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 2048 : 1024;
        } else {
            f15 = f14;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1239295397, i16, -1, "com.expedia.cars.dropoff.ColumnContent (DropOffSelectionScreen.kt:121)");
            }
            Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, padding);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7347j);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            DropOffSelection dropOffSelection = state.getDropOffSelection();
            interfaceC3048aMo12172C.mo12271u(-955784294);
            if (dropOffSelection != null) {
                interfaceC3048aMo12172C.mo12271u(-955783126);
                if (!dropOffSelection.getCarDropOffOfferCard().isEmpty()) {
                    LazyColumnContent(dropOffSelection, action, interfaceC3048aMo12172C, i16 & 112);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            if (state.isLoading()) {
                interfaceC3048aMo12172C.mo12271u(435689096);
                DropOffSelectionLoadingComponentKt.DropOffSelectionLoadingComponent(C71330i.m223057b(C13193R.string.drop_off_loading_label, interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                DropOffMapState drpOffMapState = state.getDrpOffMapState();
                if (drpOffMapState == null || !drpOffMapState.getShow()) {
                    interfaceC3048aMo12172C.mo12271u(436101334);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(435848591);
                    DropOffSelection dropOffSelection2 = state.getDropOffSelection();
                    DropOffPageMapSheetKt.DropOffPageMapSheet(dropOffSelection2 != null ? dropOffSelection2.getMap() : null, state.getDrpOffMapState().getVendorLocationId(), f15, action, interfaceC3048aMo12172C, CarMap.f294928m | ((i16 >> 3) & 896) | ((i16 << 6) & 7168), 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12271u(-955763140);
            if (state.getHasError()) {
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(-955761445);
                boolean z14 = (57344 & i16) == 16384;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new DropOffSelectionScreenKt$ColumnContent$1$2$1(onBackPressed, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.dropoff.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DropOffSelectionScreenKt.ColumnContent$lambda$8(state, action, padding, f14, onBackPressed, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ColumnContent$lambda$8(DropOffSelectionViewState dropOffSelectionViewState, Function1 function1, InterfaceC2006f1 interfaceC2006f1, float f14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ColumnContent(dropOffSelectionViewState, function1, interfaceC2006f1, f14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DropOffSelectionScreen(@org.jetbrains.annotations.NotNull final com.expedia.cars.dropoff.DropOffSelectionViewState r36, @org.jetbrains.annotations.NotNull aw3.InterfaceC5604i<? extends com.expedia.cars.dropoff.DropOffSelectionViewEffect> r37, float r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.dropoff.DropOffSelectionViewEvents, kotlin.Unit> r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.dropoff.DropOffSelectionScreenKt.DropOffSelectionScreen(com.expedia.cars.dropoff.DropOffSelectionViewState, aw3.i, float, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropOffSelectionScreen$lambda$4(DropOffSelectionViewState dropOffSelectionViewState, InterfaceC5604i interfaceC5604i, float f14, Function1 function1, Function1 function12, Function0 function0, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        DropOffSelectionScreen(dropOffSelectionViewState, interfaceC5604i, f14, function1, function12, function0, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void LazyColumnContent(@NotNull final DropOffSelection dropOffSelection, @NotNull final Function1<? super DropOffSelectionViewEvents, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dropOffSelection, "dropOffSelection");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1628472830);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(dropOffSelection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1628472830, i15, -1, "com.expedia.cars.dropoff.LazyColumnContent (DropOffSelectionScreen.kt:153)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, CarsTestingTags.LAZY_COLUMN);
            InterfaceC2006f1 interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b));
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            interfaceC3048aMo12172C.mo12271u(1387591370);
            boolean z14 = ((i15 & 14) == 4) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.dropoff.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DropOffSelectionScreenKt.LazyColumnContent$lambda$11$lambda$10(dropOffSelection, action, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM15206a, lazyListStateM7737c, interfaceC2006f1M7338a, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 6, 248);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.dropoff.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DropOffSelectionScreenKt.LazyColumnContent$lambda$12(dropOffSelection, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LazyColumnContent$lambda$11$lambda$10(final DropOffSelection dropOffSelection, final Function1 function1, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1990559382, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.dropoff.DropOffSelectionScreenKt$LazyColumnContent$1$1$1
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
                    C3049b.m12472S(1990559382, i14, -1, "com.expedia.cars.dropoff.LazyColumnContent.<anonymous>.<anonymous>.<anonymous> (DropOffSelectionScreen.kt:160)");
                }
                DropOffSelectionVehicleComponentKt.DropOffSelectionVehicleComponent(dropOffSelection.getCarDropOffOfferCard().get(0), dropOffSelection.getCarDropOffOfferCardTitle(), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 3, null);
        final List<CarDropOffOfferCard> carDropOffOfferCard = dropOffSelection.getCarDropOffOfferCard();
        LazyColumn.mo7967j(carDropOffOfferCard.size(), null, new Function1<Integer, Object>() { // from class: com.expedia.cars.dropoff.DropOffSelectionScreenKt$LazyColumnContent$lambda$11$lambda$10$$inlined$itemsIndexed$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                carDropOffOfferCard.get(i14);
                return null;
            }
        }, C76975c.m241306c(-1091073711, true, new Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.dropoff.DropOffSelectionScreenKt$LazyColumnContent$lambda$11$lambda$10$$inlined$itemsIndexed$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                if ((i15 & 6) == 0) {
                    i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 48) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                }
                CarDropOffOfferCard carDropOffOfferCard2 = (CarDropOffOfferCard) carDropOffOfferCard.get(i14);
                interfaceC3048a.mo12271u(-1980862595);
                DropOffSelectionCardKt.DropOffSelectionCard(carDropOffOfferCard2, function1, interfaceC3048a, 0);
                interfaceC3048a.mo12271u(-618083565);
                if (i14 < C41063f.m123529p(dropOffSelection.getCarDropOffOfferCard())) {
                    C18452r.m46347a(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 1, null), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-590283955, true, new DropOffSelectionScreenKt$LazyColumnContent$1$1$3(dropOffSelection, function1)), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LazyColumnContent$lambda$12(DropOffSelection dropOffSelection, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        LazyColumnContent(dropOffSelection, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void observeDetailEffect(@NotNull DropOffSelectionViewEffect effect, @NotNull Function1<? super String, Unit> onNavigate, @NotNull Function1<? super String, Unit> openWeb, @NotNull Function0<Unit> onBackPressed) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
        Intrinsics.checkNotNullParameter(openWeb, "openWeb");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        if (!(effect instanceof DropOffSelectionViewEffect.Navigate)) {
            throw new NoWhenBranchMatchedException();
        }
        DropOffSelectionViewEffect.Navigate navigate = (DropOffSelectionViewEffect.Navigate) effect;
        int i14 = WhenMappings.$EnumSwitchMapping$0[navigate.getAction().getActionType().ordinal()];
        if (i14 == 1) {
            openWeb.invoke(String.valueOf(navigate.getArgs()));
        } else if (i14 == 2) {
            onNavigate.invoke(Screen.CarDetail.INSTANCE.createRoute(String.valueOf(navigate.getArgs())));
        } else {
            if (i14 != 3) {
                return;
            }
            onBackPressed.invoke();
        }
    }
}
