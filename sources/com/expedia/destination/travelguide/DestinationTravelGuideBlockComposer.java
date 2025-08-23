package com.expedia.destination.travelguide;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.DeepLinkAction;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.DestinationTravelGuideItem;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.destination.travelguide.DestinationTravelGuideBlockComposer;
import com.expedia.destination.viewmodel.DestinationViewModel;
import com.expediagroup.egds.tokens.C18518c;
import hz2.C33416e;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.EnumC45615c;
import ly1.ExternalDestinationAnalyticsData;
import ly1.InterfaceC45644m0;
import ly1.LoginResultHandler;
import ly1.TravelGuideRecommendationHandler;
import org.jetbrains.annotations.NotNull;
import p183dn.WishlistToast;
import p658v0.C76975c;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xy1.C84359e0;
import xy1.C84365g0;
import xy1.DestinationTravelGuideRecommendationData;

/* compiled from: DestinationTravelGuideBlockComposer.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JG\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0015¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/destination/travelguide/DestinationTravelGuideBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/DestinationTravelGuideItem;", "Lcom/expedia/destination/viewmodel/DestinationViewModel;", "destinationViewModel", "<init>", "(Lcom/expedia/destination/viewmodel/DestinationViewModel;)V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/DestinationTravelGuideItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/destination/viewmodel/DestinationViewModel;", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DestinationTravelGuideBlockComposer extends AbstractBlockComposer<DestinationTravelGuideItem> {
    public static final int $stable = 0;

    @NotNull
    private final DestinationViewModel destinationViewModel;

    /* compiled from: DestinationTravelGuideBlockComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.destination.travelguide.DestinationTravelGuideBlockComposer$Content$1 */
    public static final class C143531 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ DestinationTravelGuideItem $block;
        final /* synthetic */ Context $context;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<Object, Unit> $onAction;
        final /* synthetic */ InterfaceC74590v $tracking;
        final /* synthetic */ DestinationTravelGuideBlockComposer this$0;

        public C143531(Modifier modifier, DestinationTravelGuideItem destinationTravelGuideItem, DestinationTravelGuideBlockComposer destinationTravelGuideBlockComposer, Context context, InterfaceC74590v interfaceC74590v, Function1<Object, Unit> function1) {
            this.$modifier = modifier;
            this.$block = destinationTravelGuideItem;
            this.this$0 = destinationTravelGuideBlockComposer;
            this.$context = context;
            this.$tracking = interfaceC74590v;
            this.$onAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(DestinationTravelGuideBlockComposer destinationTravelGuideBlockComposer, Context context, InterfaceC74590v interfaceC74590v, Function1 function1, WishlistToast toast) {
            Intrinsics.checkNotNullParameter(toast, "toast");
            destinationTravelGuideBlockComposer.destinationViewModel.handleWishlistToastSuccessAction$destination_release(toast, context, interfaceC74590v, function1);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(DestinationTravelGuideBlockComposer destinationTravelGuideBlockComposer, InterfaceC74590v interfaceC74590v, Function1 function1, WishlistToast toast, Function0 function0) {
            Intrinsics.checkNotNullParameter(toast, "toast");
            destinationTravelGuideBlockComposer.destinationViewModel.handleWishlistToastErrorAction$destination_release(toast, interfaceC74590v, function0, function1);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(DestinationTravelGuideBlockComposer destinationTravelGuideBlockComposer) {
            destinationTravelGuideBlockComposer.destinationViewModel.refreshTravelGuideCarousel$destination_release();
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(DestinationTravelGuideBlockComposer destinationTravelGuideBlockComposer, Context context, LoginResultHandler loginHandler) {
            Intrinsics.checkNotNullParameter(loginHandler, "loginHandler");
            destinationTravelGuideBlockComposer.destinationViewModel.wishlistToggleSignIn(loginHandler, context);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-692712199, i14, -1, "com.expedia.destination.travelguide.DestinationTravelGuideBlockComposer.Content.<anonymous> (DestinationTravelGuideBlockComposer.kt:39)");
            }
            Modifier modifier = this.$modifier;
            DestinationTravelGuideRecommendationData destinationTravelGuideRecommendationDataM265578h = C84365g0.m265578h(this.$block.getData());
            final Function1<Object, Unit> function1 = this.$onAction;
            InterfaceC45644m0 interfaceC45644m0 = new InterfaceC45644m0() { // from class: com.expedia.destination.travelguide.DestinationTravelGuideBlockComposer.Content.1.1
                @Override // ly1.InterfaceC45644m0
                public void onLinkClicked(EnumC45615c target, String uri) {
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    function1.invoke(new DeepLinkAction(uri, new SDUIAnalytics("", "", (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null)));
                }
            };
            ExternalDestinationAnalyticsData externalDestinationAnalyticsData = new ExternalDestinationAnalyticsData(10, "U", "App.LaunchScreen");
            interfaceC3048a.mo12271u(1952759700);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.this$0) | interfaceC3048a.mo12203Q(this.$context) | interfaceC3048a.mo12203Q(this.$tracking) | interfaceC3048a.mo12268t(this.$onAction);
            final DestinationTravelGuideBlockComposer destinationTravelGuideBlockComposer = this.this$0;
            final Context context = this.$context;
            final InterfaceC74590v interfaceC74590v = this.$tracking;
            final Function1<Object, Unit> function12 = this.$onAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.destination.travelguide.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DestinationTravelGuideBlockComposer.C143531.invoke$lambda$1$lambda$0(destinationTravelGuideBlockComposer, context, interfaceC74590v, function12, (WishlistToast) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function13 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1952771105);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.this$0) | interfaceC3048a.mo12203Q(this.$tracking) | interfaceC3048a.mo12268t(this.$onAction);
            final DestinationTravelGuideBlockComposer destinationTravelGuideBlockComposer2 = this.this$0;
            final InterfaceC74590v interfaceC74590v2 = this.$tracking;
            final Function1<Object, Unit> function14 = this.$onAction;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function2() { // from class: com.expedia.destination.travelguide.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DestinationTravelGuideBlockComposer.C143531.invoke$lambda$3$lambda$2(destinationTravelGuideBlockComposer2, interfaceC74590v2, function14, (WishlistToast) obj, (Function0) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            TravelGuideRecommendationHandler travelGuideRecommendationHandler = new TravelGuideRecommendationHandler(function13, (Function2) objMo12199O2);
            interfaceC3048a.mo12271u(1952783113);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(this.this$0);
            final DestinationTravelGuideBlockComposer destinationTravelGuideBlockComposer3 = this.this$0;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.destination.travelguide.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DestinationTravelGuideBlockComposer.C143531.invoke$lambda$5$lambda$4(destinationTravelGuideBlockComposer3);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1952787111);
            boolean zMo12268t4 = interfaceC3048a.mo12268t(this.this$0) | interfaceC3048a.mo12203Q(this.$context);
            final DestinationTravelGuideBlockComposer destinationTravelGuideBlockComposer4 = this.this$0;
            final Context context2 = this.$context;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.expedia.destination.travelguide.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DestinationTravelGuideBlockComposer.C143531.invoke$lambda$7$lambda$6(destinationTravelGuideBlockComposer4, context2, (LoginResultHandler) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C84359e0.m265427A(modifier, destinationTravelGuideRecommendationDataM265578h, interfaceC45644m0, externalDestinationAnalyticsData, true, travelGuideRecommendationHandler, function0, (Function1) objMo12199O4, interfaceC3048a, (TravelGuideRecommendationHandler.f183291c << 15) | (DestinationTravelGuideRecommendationData.f347601h << 3) | 24576 | (ExternalDestinationAnalyticsData.f183234d << 9), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public DestinationTravelGuideBlockComposer(@NotNull DestinationViewModel destinationViewModel) {
        Intrinsics.checkNotNullParameter(destinationViewModel, "destinationViewModel");
        this.destinationViewModel = destinationViewModel;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((DestinationTravelGuideItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull DestinationTravelGuideItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(349740369);
        if (C3049b.m12463J()) {
            C3049b.m12472S(349740369, i14, -1, "com.expedia.destination.travelguide.DestinationTravelGuideBlockComposer.Content (DestinationTravelGuideBlockComposer.kt:34)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
        C33416e.f126056a.m99020b(C76975c.m241308e(-692712199, true, new C143531(modifier, block, this, context, tracking, onAction), interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
