package com.expediagroup.egds.components.core.composables;

import android.content.res.Configuration;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.psr.common.MapConstants;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.AbstractC18438k;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import ic3.EnumC34049a;
import ik3.C34869b;
import ik3.InterfaceC34871d;
import ik3.PagerState;
import io.ably.lib.transport.Defaults;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zr3.C88486b;
import zr3.SnapperLayoutItemInfo;

/* compiled from: EGDSCarousel.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a²\u0001\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u00102#\b\u0002\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00140\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a/\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a/\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001d\u001a3\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u001f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b \u0010!\u001a'\u0010$\u001a\u00020#2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b$\u0010%\u001a\u008d\u0001\u0010.\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010&\u001a\u00020\u00002\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010*\u001a\u00020)2,\u0010\u0015\u001a(\u0012\u0004\u0012\u00020,\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140+¢\u0006\u0002\b-2\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00140\u0010H\u0007¢\u0006\u0004\b.\u0010/\u001aE\u00103\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\u0006\u00102\u001a\u0002012\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00140\u0010H\u0003¢\u0006\u0004\b3\u00104\u001a\u0019\u00106\u001a\b\u0012\u0004\u0012\u00020\u000005*\u00020'H\u0003¢\u0006\u0004\b6\u00107\u001a\u001f\u00108\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\u0000H\u0003¢\u0006\u0004\b8\u00109\u001a2\u0010<\u001a\u00020\n2\u0006\u0010:\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0003ø\u0001\u0000¢\u0006\u0004\b<\u0010=\u001a7\u0010>\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010:\u001a\u00020\u0000H\u0002¢\u0006\u0004\b>\u0010?\u001a\u001f\u0010A\u001a\u00020@2\u0006\u0010(\u001a\u00020'2\u0006\u0010:\u001a\u00020\u0000H\u0002¢\u0006\u0004\bA\u0010B\u001a'\u0010C\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u0000H\u0002¢\u0006\u0004\bC\u0010D\u001a'\u0010E\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u0000H\u0002¢\u0006\u0004\bE\u0010D\u001a5\u0010F\u001a\b\u0012\u0004\u0012\u00020\f052\u0006\u0010(\u001a\u00020'2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u0000H\u0003¢\u0006\u0004\bF\u0010G\u001a%\u0010H\u001a\b\u0012\u0004\u0012\u00020\f052\u0006\u0010(\u001a\u00020'2\u0006\u0010\u000e\u001a\u00020\fH\u0003¢\u0006\u0004\bH\u0010I\u001a/\u0010J\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\bJ\u0010K\u001a\u0017\u0010L\u001a\u00020\f2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\bL\u0010M\u001a\u0017\u0010N\u001a\u00020\f2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\bN\u0010M\u001a-\u0010R\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010O\u001a\u00020\f2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00140PH\u0003¢\u0006\u0004\bR\u0010S\u001a-\u0010T\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010O\u001a\u00020\f2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00140PH\u0003¢\u0006\u0004\bT\u0010S\u001a.\u0010V\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010U\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\bV\u0010W\u001a>\u0010^\u001a\u00020\u0014*\u00020X2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020\u00002\u0006\u0010[\u001a\u00020\n2\u0006\u0010]\u001a\u00020\\H\u0002ø\u0001\u0000¢\u0006\u0004\b^\u0010_\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006c²\u0006\f\u0010`\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\f\u0010a\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\f\u0010b\u001a\u00020\f8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "itemCount", "Landroidx/compose/ui/Modifier;", "modifier", "Lik3/f;", "pagerState", "Lcom/expediagroup/egds/components/core/composables/k;", DialogElement.JSON_PROPERTY_ANIMATION, "Lic3/a;", "buttonPosition", "Ll2/h;", CarouselElement.JSON_PROPERTY_ITEM_SPACING, "", "withPeek", "loopEnabled", "userScrollEnabled", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "carouselContent", "pageIndex", "onPageChanged", "e", "(ILandroidx/compose/ui/Modifier;Lik3/f;Lcom/expediagroup/egds/components/core/composables/k;Lic3/a;FZZZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lxv3/o0;", "scope", "O", "(Lik3/f;Lxv3/o0;IZ)V", "M", "Lkotlin/Pair;", "z", "(ZLic3/a;I)Lkotlin/Pair;", "currentPage", "Landroidx/compose/foundation/layout/f1;", "C", "(ZIILandroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "initialPage", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Lcom/expediagroup/egds/components/core/composables/m;", "style", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/k;", "Lkotlin/ExtensionFunctionType;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/ui/Modifier;ILandroidx/compose/foundation/lazy/LazyListState;Lic3/a;Lcom/expediagroup/egds/components/core/composables/m;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "dynamicVisibleItemCount", "Lzr3/b;", "lazyListSnapperLayoutInfo", "g", "(IZLandroidx/compose/foundation/lazy/LazyListState;Lzr3/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ln0/d3;", "D", "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/runtime/a;I)Ln0/d3;", "i", "(Landroidx/compose/foundation/lazy/LazyListState;ILandroidx/compose/runtime/a;I)V", "viewportSizeInPx", CarouselElement.JSON_PROPERTY_VISIBLE_ITEM_COUNT, "B", "(IZIFLandroidx/compose/runtime/a;I)F", "L", "(Landroidx/compose/foundation/lazy/LazyListState;Lxv3/o0;IZI)V", "", "K", "(Landroidx/compose/foundation/lazy/LazyListState;I)F", "J", "(Landroidx/compose/foundation/lazy/LazyListState;II)Z", "I", "E", "(Landroidx/compose/foundation/lazy/LazyListState;ZIILandroidx/compose/runtime/a;I)Ln0/d3;", "F", "(Landroidx/compose/foundation/lazy/LazyListState;ZLandroidx/compose/runtime/a;I)Ln0/d3;", "N", "(Landroidx/compose/foundation/lazy/LazyListState;Lxv3/o0;IZ)V", "H", "(Landroidx/compose/foundation/lazy/LazyListState;)Z", "G", "isEnabled", "Lkotlin/Function0;", "onClick", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "h", SpacingElement.JSON_PROPERTY_PADDING, "y", "(Landroidx/compose/ui/Modifier;Lic3/a;FZ)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/z0;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "pagerStatePage", "pageWidth", "Lik3/d;", "pagerScope", "A", "(Landroidx/compose/ui/graphics/z0;Lcom/expediagroup/egds/components/core/composables/k;IIFLik3/d;)V", "carouselViewportSizeInPx", "previousButtonEnabled", "nextButtonEnabled", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.n */
/* loaded from: classes7.dex */
public final class C18444n {

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$onPreviousButtonClick$1", m123675f = "EGDSCarousel.kt", m123676l = {187}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.n$a0 */
    public static final class a0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f57421d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f57422e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(PagerState pagerState, Continuation<? super a0> continuation) {
            super(2, continuation);
            this.f57422e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a0(this.f57422e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f57421d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f57422e;
                int iM104309f = pagerState.m104309f() - 1;
                this.f57421d = 1;
                if (PagerState.m104306e(pagerState, iM104309f, 0.0f, this, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lik3/d;", "", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lik3/d;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.n$b */
    public static final class b extends Lambda implements Function4<InterfaceC34871d, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f57423d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC18438k f57424e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f57425f;

        /* renamed from: g */
        public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f57426g;

        /* compiled from: EGDSCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.n$b$a */
        public static final class a extends Lambda implements Function1<InterfaceC3247z0, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC18438k f57427d;

            /* renamed from: e */
            public final /* synthetic */ int f57428e;

            /* renamed from: f */
            public final /* synthetic */ PagerState f57429f;

            /* renamed from: g */
            public final /* synthetic */ float f57430g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC34871d f57431h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC18438k abstractC18438k, int i14, PagerState pagerState, float f14, InterfaceC34871d interfaceC34871d) {
                super(1);
                this.f57427d = abstractC18438k;
                this.f57428e = i14;
                this.f57429f = pagerState;
                this.f57430g = f14;
                this.f57431h = interfaceC34871d;
            }

            /* renamed from: a */
            public final void m46161a(@NotNull InterfaceC3247z0 graphicsLayer) {
                Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
                C18444n.m46118A(graphicsLayer, this.f57427d, this.f57428e, this.f57429f.m104309f(), this.f57430g, this.f57431h);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
                m46161a(interfaceC3247z0);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(float f14, AbstractC18438k abstractC18438k, PagerState pagerState, Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(4);
            this.f57423d = f14;
            this.f57424e = abstractC18438k;
            this.f57425f = pagerState;
            this.f57426g = function3;
        }

        /* renamed from: a */
        public final void m46160a(@NotNull InterfaceC34871d pagerScope, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            int i17;
            Intrinsics.checkNotNullParameter(pagerScope, "$this$pagerScope");
            if ((i15 & 14) == 0) {
                i16 = (interfaceC3048a.mo12268t(pagerScope) ? 4 : 2) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 112) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 731) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1175018030, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSCarousel.<anonymous>.<anonymous> (EGDSCarousel.kt:138)");
            }
            float fM134762p = C42759h.m134762p(C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp) - C42759h.m134762p(this.f57423d * 2));
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            Modifier modifierM6657c = FocusableKt.m6657c(Modifier.INSTANCE, true, null, 2, null);
            interfaceC3048a.mo12271u(1885126137);
            boolean zMo12268t = ((i16 & 112) == 32) | interfaceC3048a.mo12268t(this.f57424e) | interfaceC3048a.mo12268t(this.f57425f) | interfaceC3048a.mo12277w(fM134762p) | ((i16 & 14) == 4);
            AbstractC18438k abstractC18438k = this.f57424e;
            PagerState pagerState = this.f57425f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                i17 = i14;
                a aVar = new a(abstractC18438k, i17, pagerState, fM134762p, pagerScope);
                interfaceC3048a.mo12187I(aVar);
                objMo12199O = aVar;
            } else {
                i17 = i14;
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM13758a = C3244y0.m13758a(modifierM6657c, (Function1) objMo12199O);
            Function3<Integer, InterfaceC3048a, Integer, Unit> function3 = this.f57426g;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM13758a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            function3.invoke(Integer.valueOf(i17), interfaceC3048a, Integer.valueOf((i16 >> 3) & 14));
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC34871d interfaceC34871d, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m46160a(interfaceC34871d, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$onPreviousButtonClick$2", m123675f = "EGDSCarousel.kt", m123676l = {191}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.n$b0 */
    public static final class b0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f57432d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f57433e;

        /* renamed from: f */
        public final /* synthetic */ int f57434f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b0(PagerState pagerState, int i14, Continuation<? super b0> continuation) {
            super(2, continuation);
            this.f57433e = pagerState;
            this.f57434f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b0(this.f57433e, this.f57434f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f57432d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f57433e;
                int i15 = this.f57434f - 1;
                this.f57432d = 1;
                if (PagerState.m104306e(pagerState, i15, 0.0f, this, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f57435d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f57436e;

        /* renamed from: f */
        public final /* synthetic */ int f57437f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57438g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, int i14, boolean z14) {
            super(0);
            this.f57435d = pagerState;
            this.f57436e = interfaceC84103o0;
            this.f57437f = i14;
            this.f57438g = z14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C18444n.m46132O(this.f57435d, this.f57436e, this.f57437f, this.f57438g);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$onPreviousButtonClick$3", m123675f = "EGDSCarousel.kt", m123676l = {591, 593}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.n$c0 */
    public static final class c0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f57439d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f57440e;

        /* renamed from: f */
        public final /* synthetic */ int f57441f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(LazyListState lazyListState, int i14, Continuation<? super c0> continuation) {
            super(2, continuation);
            this.f57440e = lazyListState;
            this.f57441f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c0(this.f57440e, this.f57441f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
        
            if (androidx.compose.foundation.gestures.C1914g0.m6875b(r4, r5, null, r10, 2, null) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
        
            if (androidx.compose.foundation.lazy.LazyListState.m7693h(r1, r10, 0, r10, 2, null) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r10.f57439d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L17:
                kotlin.ResultKt.m122984b(r11)
                goto L4e
            L1b:
                kotlin.ResultKt.m122984b(r11)
                androidx.compose.foundation.lazy.LazyListState r11 = r10.f57440e
                boolean r11 = com.expediagroup.egds.components.core.composables.C18444n.m46149q(r11)
                if (r11 == 0) goto L3b
                androidx.compose.foundation.lazy.LazyListState r4 = r10.f57440e
                int r11 = r4.m7713o()
                float r11 = (float) r11
                float r5 = -r11
                r10.f57439d = r3
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r10
                java.lang.Object r10 = androidx.compose.foundation.gestures.C1914g0.m6875b(r4, r5, r6, r7, r8, r9)
                if (r10 != r0) goto L4e
                goto L4d
            L3b:
                r4 = r10
                androidx.compose.foundation.lazy.LazyListState r1 = r4.f57440e
                int r10 = r4.f57441f
                int r10 = r10 - r3
                r4.f57439d = r2
                r3 = 0
                r5 = 2
                r6 = 0
                r2 = r10
                java.lang.Object r10 = androidx.compose.foundation.lazy.LazyListState.m7693h(r1, r2, r3, r4, r5, r6)
                if (r10 != r0) goto L4e
            L4d:
                return r0
            L4e:
                kotlin.Unit r10 = kotlin.Unit.f159932a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18444n.c0.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f57442d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f57443e;

        /* renamed from: f */
        public final /* synthetic */ int f57444f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57445g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, int i14, boolean z14) {
            super(0);
            this.f57442d = pagerState;
            this.f57443e = interfaceC84103o0;
            this.f57444f = i14;
            this.f57445g = z14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C18444n.m46130M(this.f57442d, this.f57443e, this.f57444f, this.f57445g);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$onPreviousButtonClick$4", m123675f = "EGDSCarousel.kt", m123676l = {598}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.n$d0 */
    public static final class d0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f57446d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f57447e;

        /* renamed from: f */
        public final /* synthetic */ int f57448f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d0(LazyListState lazyListState, int i14, Continuation<? super d0> continuation) {
            super(2, continuation);
            this.f57447e = lazyListState;
            this.f57448f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new d0(this.f57447e, this.f57448f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f57446d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LazyListState lazyListState = this.f57447e;
                int i15 = this.f57448f - 1;
                this.f57446d = 1;
                if (LazyListState.m7693h(lazyListState, i15, 0, this, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$EGDSCarousel$2$4$1", m123675f = "EGDSCarousel.kt", m123676l = {MapConstants.MAP_PADDING}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.n$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f57449d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f57450e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f57451f;

        /* compiled from: EGDSCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.n$e$a */
        public static final class a extends Lambda implements Function0<Integer> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f57452d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PagerState pagerState) {
                super(0);
                this.f57452d = pagerState;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(this.f57452d.m104309f());
            }
        }

        /* compiled from: EGDSCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.n$e$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f57453d;

            /* JADX WARN: Multi-variable type inference failed */
            public b(Function1<? super Integer, Unit> function1) {
                this.f57453d = function1;
            }

            /* renamed from: a */
            public final Object m46163a(int i14, @NotNull Continuation<? super Unit> continuation) {
                this.f57453d.invoke(Boxing.m123672d(i14));
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m46163a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(PagerState pagerState, Function1<? super Integer, Unit> function1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f57450e = pagerState;
            this.f57451f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new e(this.f57450e, this.f57451f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f57449d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new a(this.f57450e)));
                b bVar = new b(this.f57451f);
                this.f57449d = 1;
                if (interfaceC5604iM25707t.collect(bVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f57454d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57455e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f57456f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC18438k f57457g;

        /* renamed from: h */
        public final /* synthetic */ EnumC34049a f57458h;

        /* renamed from: i */
        public final /* synthetic */ float f57459i;

        /* renamed from: j */
        public final /* synthetic */ boolean f57460j;

        /* renamed from: k */
        public final /* synthetic */ boolean f57461k;

        /* renamed from: l */
        public final /* synthetic */ boolean f57462l;

        /* renamed from: m */
        public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f57463m;

        /* renamed from: n */
        public final /* synthetic */ Function1<Integer, Unit> f57464n;

        /* renamed from: o */
        public final /* synthetic */ int f57465o;

        /* renamed from: p */
        public final /* synthetic */ int f57466p;

        /* renamed from: q */
        public final /* synthetic */ int f57467q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(int i14, Modifier modifier, PagerState pagerState, AbstractC18438k abstractC18438k, EnumC34049a enumC34049a, float f14, boolean z14, boolean z15, boolean z16, Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function1<? super Integer, Unit> function1, int i15, int i16, int i17) {
            super(2);
            this.f57454d = i14;
            this.f57455e = modifier;
            this.f57456f = pagerState;
            this.f57457g = abstractC18438k;
            this.f57458h = enumC34049a;
            this.f57459i = f14;
            this.f57460j = z14;
            this.f57461k = z15;
            this.f57462l = z16;
            this.f57463m = function3;
            this.f57464n = function1;
            this.f57465o = i15;
            this.f57466p = i16;
            this.f57467q = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18444n.m46137e(this.f57454d, this.f57455e, this.f57456f, this.f57457g, this.f57458h, this.f57459i, this.f57460j, this.f57461k, this.f57462l, this.f57463m, this.f57464n, interfaceC3048a, C53512x1.m167679a(this.f57465o | 1), C53512x1.m167679a(this.f57466p), this.f57467q);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "invoke", "(Landroidx/compose/foundation/lazy/x;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.n$h */
    public static final class h extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f57469d;

        /* renamed from: e */
        public final /* synthetic */ float f57470e;

        /* renamed from: f */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f57471f;

        /* compiled from: EGDSCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/c;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: com.expediagroup.egds.components.core.composables.n$h$a */
        public static final class a extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ float f57472d;

            /* renamed from: e */
            public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f57473e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(float f14, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
                super(4);
                this.f57472d = f14;
                this.f57473e = function4;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i15 & 112) == 0) {
                    i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i15 & 721) == 144 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1147238848, i15, -1, "com.expediagroup.egds.components.core.composables.EGDSCarousel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EGDSCarousel.kt:348)");
                }
                Modifier modifierM7557A = C2043r1.m7557A(Modifier.INSTANCE, this.f57472d);
                Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> function4 = this.f57473e;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7557A);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                function4.invoke(C2024l.f10204a, Integer.valueOf(i14), interfaceC3048a, Integer.valueOf((i15 & 112) | 6));
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(int i14, float f14, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
            super(1);
            this.f57469d = i14;
            this.f57470e = f14;
            this.f57471f = function4;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyRow) {
            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
            InterfaceC2252x.m8446e(LazyRow, this.f57469d, null, null, C76975c.m241306c(-1147238848, true, new a(this.f57470e, this.f57471f)), 6, null);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n$i */
    public static final class i extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ LazyListState f57474d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f57475e;

        /* renamed from: f */
        public final /* synthetic */ int f57476f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57477g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(LazyListState lazyListState, InterfaceC84103o0 interfaceC84103o0, int i14, boolean z14) {
            super(0);
            this.f57474d = lazyListState;
            this.f57475e = interfaceC84103o0;
            this.f57476f = i14;
            this.f57477g = z14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C18444n.m46131N(this.f57474d, this.f57475e, this.f57476f, this.f57477g);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n$j */
    public static final class j extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ LazyListState f57478d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f57479e;

        /* renamed from: f */
        public final /* synthetic */ int f57480f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57481g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<Integer> f57482h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(LazyListState lazyListState, InterfaceC84103o0 interfaceC84103o0, int i14, boolean z14, InterfaceC53426d3<Integer> interfaceC53426d3) {
            super(0);
            this.f57478d = lazyListState;
            this.f57479e = interfaceC84103o0;
            this.f57480f = i14;
            this.f57481g = z14;
            this.f57482h = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C18444n.m46129L(this.f57478d, this.f57479e, this.f57480f, this.f57481g, C18444n.m46134b(this.f57482h));
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f57483d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57484e;

        /* renamed from: f */
        public final /* synthetic */ int f57485f;

        /* renamed from: g */
        public final /* synthetic */ LazyListState f57486g;

        /* renamed from: h */
        public final /* synthetic */ EnumC34049a f57487h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC18442m f57488i;

        /* renamed from: j */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f57489j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Integer, Unit> f57490k;

        /* renamed from: l */
        public final /* synthetic */ int f57491l;

        /* renamed from: m */
        public final /* synthetic */ int f57492m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(int i14, Modifier modifier, int i15, LazyListState lazyListState, EnumC34049a enumC34049a, AbstractC18442m abstractC18442m, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, Function1<? super Integer, Unit> function1, int i16, int i17) {
            super(2);
            this.f57483d = i14;
            this.f57484e = modifier;
            this.f57485f = i15;
            this.f57486g = lazyListState;
            this.f57487h = enumC34049a;
            this.f57488i = abstractC18442m;
            this.f57489j = function4;
            this.f57490k = function1;
            this.f57491l = i16;
            this.f57492m = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18444n.m46133a(this.f57483d, this.f57484e, this.f57485f, this.f57486g, this.f57487h, this.f57488i, this.f57489j, this.f57490k, interfaceC3048a, C53512x1.m167679a(this.f57491l | 1), this.f57492m);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n$l */
    public static final class l extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f57493d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Function0<Unit> function0) {
            super(0);
            this.f57493d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f57493d.invoke();
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f57494d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57495e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f57496f;

        /* renamed from: g */
        public final /* synthetic */ int f57497g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Modifier modifier, boolean z14, Function0<Unit> function0, int i14) {
            super(2);
            this.f57494d = modifier;
            this.f57495e = z14;
            this.f57496f = function0;
            this.f57497g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18444n.m46138f(this.f57494d, this.f57495e, this.f57496f, interfaceC3048a, C53512x1.m167679a(this.f57497g | 1));
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$ObservePageChanges$1", m123675f = "EGDSCarousel.kt", m123676l = {427}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.n$n */
    public static final class n extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f57498d;

        /* renamed from: e */
        public final /* synthetic */ C88486b f57499e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f57500f;

        /* renamed from: g */
        public final /* synthetic */ int f57501g;

        /* renamed from: h */
        public final /* synthetic */ boolean f57502h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Integer, Unit> f57503i;

        /* compiled from: EGDSCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Pair;", "", "", "g", "()Lkotlin/Pair;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.n$n$a */
        public static final class a extends Lambda implements Function0<Pair<? extends Integer, ? extends Boolean>> {

            /* renamed from: d */
            public final /* synthetic */ C88486b f57504d;

            /* renamed from: e */
            public final /* synthetic */ LazyListState f57505e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C88486b c88486b, LazyListState lazyListState) {
                super(0);
                this.f57504d = c88486b;
                this.f57505e = lazyListState;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Pair<Integer, Boolean> invoke() {
                SnapperLayoutItemInfo snapperLayoutItemInfoMo278326e = this.f57504d.mo278326e();
                return new Pair<>(snapperLayoutItemInfoMo278326e != null ? Integer.valueOf(snapperLayoutItemInfoMo278326e.mo278336a()) : null, Boolean.valueOf(this.f57505e.isScrollInProgress()));
            }
        }

        /* compiled from: EGDSCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", "", ""}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$ObservePageChanges$1$3", m123675f = "EGDSCarousel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expediagroup.egds.components.core.composables.n$n$b */
        public static final class b extends SuspendLambda implements Function2<Pair<? extends Integer, ? extends Boolean>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f57506d;

            /* renamed from: e */
            public /* synthetic */ Object f57507e;

            /* renamed from: f */
            public final /* synthetic */ int f57508f;

            /* renamed from: g */
            public final /* synthetic */ boolean f57509g;

            /* renamed from: h */
            public final /* synthetic */ Function1<Integer, Unit> f57510h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(int i14, boolean z14, Function1<? super Integer, Unit> function1, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f57508f = i14;
                this.f57509g = z14;
                this.f57510h = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                b bVar = new b(this.f57508f, this.f57509g, this.f57510h, continuation);
                bVar.f57507e = obj;
                return bVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Pair<? extends Integer, ? extends Boolean> pair, Continuation<? super Unit> continuation) {
                return invoke2((Pair<Integer, Boolean>) pair, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f57506d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                Integer num = (Integer) ((Pair) this.f57507e).m122970e();
                if (this.f57508f > 1 || this.f57509g) {
                    num = null;
                }
                this.f57510h.invoke(num);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@NotNull Pair<Integer, Boolean> pair, Continuation<? super Unit> continuation) {
                return ((b) create(pair, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expediagroup.egds.components.core.composables.n$n$c */
        public static final class c implements InterfaceC5604i<Pair<? extends Integer, ? extends Boolean>> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f57511d;

            /* compiled from: Emitters.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: com.expediagroup.egds.components.core.composables.n$n$c$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f57512d;

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$ObservePageChanges$1$invokeSuspend$$inlined$filter$1$2", m123675f = "EGDSCarousel.kt", m123676l = {223}, m123677m = "emit")
                @SourceDebugExtension
                /* renamed from: com.expediagroup.egds.components.core.composables.n$n$c$a$a, reason: collision with other inner class name */
                public static final class C89582a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f57513d;

                    /* renamed from: e */
                    public int f57514e;

                    public C89582a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f57513d = obj;
                        this.f57514e |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC5606j interfaceC5606j) {
                    this.f57512d = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expediagroup.egds.components.core.composables.C18444n.n.c.a.C89582a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expediagroup.egds.components.core.composables.n$n$c$a$a r0 = (com.expediagroup.egds.components.core.composables.C18444n.n.c.a.C89582a) r0
                        int r1 = r0.f57514e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f57514e = r1
                        goto L18
                    L13:
                        com.expediagroup.egds.components.core.composables.n$n$c$a$a r0 = new com.expediagroup.egds.components.core.composables.n$n$c$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f57513d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f57514e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L56
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f57512d
                        r6 = r5
                        kotlin.Pair r6 = (kotlin.Pair) r6
                        java.lang.Object r2 = r6.m122970e()
                        java.lang.Integer r2 = (java.lang.Integer) r2
                        java.lang.Object r6 = r6.m122971f()
                        java.lang.Boolean r6 = (java.lang.Boolean) r6
                        boolean r6 = r6.booleanValue()
                        if (r2 == 0) goto L56
                        if (r6 != 0) goto L56
                        r0.f57514e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L56
                        return r1
                    L56:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18444n.n.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public c(InterfaceC5604i interfaceC5604i) {
                this.f57511d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(@NotNull InterfaceC5606j<? super Pair<? extends Integer, ? extends Boolean>> interfaceC5606j, @NotNull Continuation continuation) {
                Object objCollect = this.f57511d.collect(new a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(C88486b c88486b, LazyListState lazyListState, int i14, boolean z14, Function1<? super Integer, Unit> function1, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f57499e = c88486b;
            this.f57500f = lazyListState;
            this.f57501g = i14;
            this.f57502h = z14;
            this.f57503i = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new n(this.f57499e, this.f57500f, this.f57501g, this.f57502h, this.f57503i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f57498d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C5608k.m25652C(new c(C5608k.m25710w(C53493s2.m167632s(new a(this.f57499e, this.f57500f)), 2))));
                b bVar = new b(this.f57501g, this.f57502h, this.f57503i, null);
                this.f57498d = 1;
                if (C5608k.m25696k(interfaceC5604iM25707t, bVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((n) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f57516d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57517e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f57518f;

        /* renamed from: g */
        public final /* synthetic */ C88486b f57519g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f57520h;

        /* renamed from: i */
        public final /* synthetic */ int f57521i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(int i14, boolean z14, LazyListState lazyListState, C88486b c88486b, Function1<? super Integer, Unit> function1, int i15) {
            super(2);
            this.f57516d = i14;
            this.f57517e = z14;
            this.f57518f = lazyListState;
            this.f57519g = c88486b;
            this.f57520h = function1;
            this.f57521i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18444n.m46139g(this.f57516d, this.f57517e, this.f57518f, this.f57519g, this.f57520h, interfaceC3048a, C53512x1.m167679a(this.f57521i | 1));
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n$p */
    public static final class p extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f57522d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Function0<Unit> function0) {
            super(0);
            this.f57522d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f57522d.invoke();
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f57523d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57524e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f57525f;

        /* renamed from: g */
        public final /* synthetic */ int f57526g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Modifier modifier, boolean z14, Function0<Unit> function0, int i14) {
            super(2);
            this.f57523d = modifier;
            this.f57524e = z14;
            this.f57525f = function0;
            this.f57526g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18444n.m46140h(this.f57523d, this.f57524e, this.f57525f, interfaceC3048a, C53512x1.m167679a(this.f57526g | 1));
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$ScrollTo$1$1", m123675f = "EGDSCarousel.kt", m123676l = {451}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.n$r */
    public static final class r extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f57527d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f57528e;

        /* renamed from: f */
        public final /* synthetic */ int f57529f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(LazyListState lazyListState, int i14, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f57528e = lazyListState;
            this.f57529f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new r(this.f57528e, this.f57529f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f57527d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LazyListState lazyListState = this.f57528e;
                int i15 = this.f57529f;
                this.f57527d = 1;
                if (LazyListState.m7693h(lazyListState, i15, 0, this, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((r) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n$s */
    public static final class s extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LazyListState f57530d;

        /* renamed from: e */
        public final /* synthetic */ int f57531e;

        /* renamed from: f */
        public final /* synthetic */ int f57532f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(LazyListState lazyListState, int i14, int i15) {
            super(2);
            this.f57530d = lazyListState;
            this.f57531e = i14;
            this.f57532f = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18444n.m46141i(this.f57530d, this.f57531e, interfaceC3048a, C53512x1.m167679a(this.f57532f | 1));
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$collectCarouselViewportSizeAsState$1$1", m123675f = "EGDSCarousel.kt", m123676l = {Defaults.TLS_PORT}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.n$t */
    public static final class t extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f57533d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f57534e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Integer> f57535f;

        /* compiled from: EGDSCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.n$t$a */
        public static final class a extends Lambda implements Function0<Integer> {

            /* renamed from: d */
            public final /* synthetic */ LazyListState f57536d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyListState lazyListState) {
                super(0);
                this.f57536d = lazyListState;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(C42769r.m134846g(this.f57536d.m7718t().mo7667b()));
            }
        }

        /* compiled from: EGDSCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.n$t$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Integer> f57537d;

            public b(InterfaceC53449i1<Integer> interfaceC53449i1) {
                this.f57537d = interfaceC53449i1;
            }

            /* renamed from: a */
            public final Object m46167a(int i14, @NotNull Continuation<? super Unit> continuation) {
                this.f57537d.setValue(Boxing.m123672d(i14));
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m46167a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(LazyListState lazyListState, InterfaceC53449i1<Integer> interfaceC53449i1, Continuation<? super t> continuation) {
            super(2, continuation);
            this.f57534e = lazyListState;
            this.f57535f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new t(this.f57534e, this.f57535f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f57533d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new a(this.f57534e)));
                b bVar = new b(this.f57535f);
                this.f57533d = 1;
                if (interfaceC5604iM25707t.collect(bVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((t) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$collectIsNextButtonEnabledAsState$1$1", m123675f = "EGDSCarousel.kt", m123676l = {553}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.n$u */
    public static final class u extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f57538d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f57539e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f57540f;

        /* renamed from: g */
        public final /* synthetic */ int f57541g;

        /* renamed from: h */
        public final /* synthetic */ int f57542h;

        /* renamed from: i */
        public final /* synthetic */ boolean f57543i;

        /* compiled from: EGDSCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: com.expediagroup.egds.components.core.composables.n$u$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ LazyListState f57544d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyListState lazyListState) {
                super(0);
                this.f57544d = lazyListState;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(this.f57544d.isScrollInProgress());
            }
        }

        /* compiled from: EGDSCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.n$u$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f57545d;

            /* renamed from: e */
            public final /* synthetic */ LazyListState f57546e;

            /* renamed from: f */
            public final /* synthetic */ int f57547f;

            /* renamed from: g */
            public final /* synthetic */ int f57548g;

            /* renamed from: h */
            public final /* synthetic */ boolean f57549h;

            public b(InterfaceC53449i1<Boolean> interfaceC53449i1, LazyListState lazyListState, int i14, int i15, boolean z14) {
                this.f57545d = interfaceC53449i1;
                this.f57546e = lazyListState;
                this.f57547f = i14;
                this.f57548g = i15;
                this.f57549h = z14;
            }

            /* renamed from: a */
            public final Object m46168a(boolean z14, @NotNull Continuation<? super Unit> continuation) {
                this.f57545d.setValue(Boxing.m123669a(!C18444n.m46126I(this.f57546e, this.f57547f, this.f57548g) || this.f57549h));
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m46168a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(LazyListState lazyListState, InterfaceC53449i1<Boolean> interfaceC53449i1, int i14, int i15, boolean z14, Continuation<? super u> continuation) {
            super(2, continuation);
            this.f57539e = lazyListState;
            this.f57540f = interfaceC53449i1;
            this.f57541g = i14;
            this.f57542h = i15;
            this.f57543i = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new u(this.f57539e, this.f57540f, this.f57541g, this.f57542h, this.f57543i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f57538d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new a(this.f57539e)));
                b bVar = new b(this.f57540f, this.f57539e, this.f57541g, this.f57542h, this.f57543i);
                this.f57538d = 1;
                if (interfaceC5604iM25707t.collect(bVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((u) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$collectIsPreviousButtonEnabledAsState$1$1", m123675f = "EGDSCarousel.kt", m123676l = {573}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.n$v */
    public static final class v extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f57550d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f57551e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f57552f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57553g;

        /* compiled from: EGDSCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: com.expediagroup.egds.components.core.composables.n$v$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ LazyListState f57554d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyListState lazyListState) {
                super(0);
                this.f57554d = lazyListState;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(this.f57554d.isScrollInProgress());
            }
        }

        /* compiled from: EGDSCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.n$v$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f57555d;

            /* renamed from: e */
            public final /* synthetic */ LazyListState f57556e;

            /* renamed from: f */
            public final /* synthetic */ boolean f57557f;

            public b(InterfaceC53449i1<Boolean> interfaceC53449i1, LazyListState lazyListState, boolean z14) {
                this.f57555d = interfaceC53449i1;
                this.f57556e = lazyListState;
                this.f57557f = z14;
            }

            /* renamed from: a */
            public final Object m46169a(boolean z14, @NotNull Continuation<? super Unit> continuation) {
                this.f57555d.setValue(Boxing.m123669a(!C18444n.m46124G(this.f57556e) || this.f57557f));
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m46169a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(LazyListState lazyListState, InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14, Continuation<? super v> continuation) {
            super(2, continuation);
            this.f57551e = lazyListState;
            this.f57552f = interfaceC53449i1;
            this.f57553g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new v(this.f57551e, this.f57552f, this.f57553g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f57550d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new a(this.f57551e)));
                b bVar = new b(this.f57552f, this.f57551e, this.f57553g);
                this.f57550d = 1;
                if (interfaceC5604iM25707t.collect(bVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((v) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$onNextButtonClick$1", m123675f = "EGDSCarousel.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.n$w */
    public static final class w extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f57558d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f57559e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(PagerState pagerState, Continuation<? super w> continuation) {
            super(2, continuation);
            this.f57559e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new w(this.f57559e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f57558d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f57559e;
                int iM104309f = pagerState.m104309f() + 1;
                this.f57558d = 1;
                if (PagerState.m104306e(pagerState, iM104309f, 0.0f, this, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((w) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$onNextButtonClick$2", m123675f = "EGDSCarousel.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.n$x */
    public static final class x extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f57560d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f57561e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(PagerState pagerState, Continuation<? super x> continuation) {
            super(2, continuation);
            this.f57561e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new x(this.f57561e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f57560d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f57561e;
                this.f57560d = 1;
                if (PagerState.m104306e(pagerState, 0, 0.0f, this, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((x) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$onNextButtonClick$3", m123675f = "EGDSCarousel.kt", m123676l = {485, 487}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.n$y */
    public static final class y extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f57562d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f57563e;

        /* renamed from: f */
        public final /* synthetic */ int f57564f;

        /* renamed from: g */
        public final /* synthetic */ int f57565g;

        /* renamed from: h */
        public final /* synthetic */ int f57566h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(LazyListState lazyListState, int i14, int i15, int i16, Continuation<? super y> continuation) {
            super(2, continuation);
            this.f57563e = lazyListState;
            this.f57564f = i14;
            this.f57565g = i15;
            this.f57566h = i16;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new y(this.f57563e, this.f57564f, this.f57565g, this.f57566h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
        
            if (androidx.compose.foundation.gestures.C1914g0.m6875b(r4, r5, null, r10, 2, null) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
        
            if (androidx.compose.foundation.lazy.LazyListState.m7693h(r1, r10, 0, r10, 2, null) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r10.f57562d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L17:
                kotlin.ResultKt.m122984b(r11)
                goto L54
            L1b:
                kotlin.ResultKt.m122984b(r11)
                androidx.compose.foundation.lazy.LazyListState r11 = r10.f57563e
                int r1 = r10.f57564f
                int r4 = r10.f57565g
                boolean r11 = com.expediagroup.egds.components.core.composables.C18444n.m46151s(r11, r1, r4)
                if (r11 == 0) goto L41
                androidx.compose.foundation.lazy.LazyListState r11 = r10.f57563e
                int r1 = r10.f57565g
                float r5 = com.expediagroup.egds.components.core.composables.C18444n.m46152t(r11, r1)
                androidx.compose.foundation.lazy.LazyListState r4 = r10.f57563e
                r10.f57562d = r3
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r10
                java.lang.Object r10 = androidx.compose.foundation.gestures.C1914g0.m6875b(r4, r5, r6, r7, r8, r9)
                if (r10 != r0) goto L54
                goto L53
            L41:
                r4 = r10
                androidx.compose.foundation.lazy.LazyListState r1 = r4.f57563e
                int r10 = r4.f57566h
                int r10 = r10 + r3
                r4.f57562d = r2
                r3 = 0
                r5 = 2
                r6 = 0
                r2 = r10
                java.lang.Object r10 = androidx.compose.foundation.lazy.LazyListState.m7693h(r1, r2, r3, r4, r5, r6)
                if (r10 != r0) goto L54
            L53:
                return r0
            L54:
                kotlin.Unit r10 = kotlin.Unit.f159932a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18444n.y.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((y) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSCarouselKt$onNextButtonClick$4", m123675f = "EGDSCarousel.kt", m123676l = {497}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.n$z */
    public static final class z extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f57567d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f57568e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(LazyListState lazyListState, Continuation<? super z> continuation) {
            super(2, continuation);
            this.f57568e = lazyListState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new z(this.f57568e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f57567d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LazyListState lazyListState = this.f57568e;
                this.f57567d = 1;
                if (LazyListState.m7693h(lazyListState, 0, 0, this, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((z) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m46118A(InterfaceC3247z0 interfaceC3247z0, AbstractC18438k abstractC18438k, int i14, int i15, float f14, InterfaceC34871d interfaceC34871d) {
        if (Intrinsics.m123810e(abstractC18438k, AbstractC18438k.c.f57239b)) {
            return;
        }
        float fM104291e = C34869b.m104291e(interfaceC34871d, i14);
        if (abstractC18438k instanceof AbstractC18438k.a) {
            C18440l.m46063a(interfaceC3247z0, fM104291e, f14);
        } else if (abstractC18438k instanceof AbstractC18438k.b) {
            ((AbstractC18438k.b) abstractC18438k).m46041a().invoke(interfaceC3247z0, Float.valueOf(fM104291e), Integer.valueOf(i14), Integer.valueOf(i15), C42759h.m134760k(f14));
        }
    }

    /* renamed from: B */
    public static final float m46119B(int i14, boolean z14, int i15, float f14, InterfaceC3048a interfaceC3048a, int i16) {
        interfaceC3048a.mo12271u(1532686538);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1532686538, i16, -1, "com.expediagroup.egds.components.core.composables.calculatePageWidth (EGDSCarousel.kt:460)");
        }
        interfaceC3048a.mo12271u(-484504299);
        float fM134762p = z14 ? C42759h.m134762p(C42759h.m134762p(f14 * i15) + C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b)) : C42759h.m134762p(f14 * (i15 - 1));
        interfaceC3048a.mo12262r();
        float fMo6766x = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6766x((i14 - ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(fM134762p)) / i15);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fMo6766x;
    }

    /* renamed from: C */
    public static final InterfaceC2006f1 m46120C(boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        InterfaceC2006f1 interfaceC2006f1M7338a;
        interfaceC3048a.mo12271u(571582774);
        if (C3049b.m12463J()) {
            C3049b.m12472S(571582774, i16, -1, "com.expediagroup.egds.components.core.composables.carouselContentPadding (EGDSCarousel.kt:228)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-440243802);
            if (i14 == i15 - 1) {
                interfaceC3048a.mo12271u(-440203936);
                interfaceC2006f1M7338a = C1998d1.m7342e(C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-440130590);
                interfaceC2006f1M7338a = C1998d1.m7342e(0.0f, 0.0f, C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-440053679);
            interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7338a;
    }

    /* renamed from: D */
    public static final InterfaceC53426d3<Integer> m46121D(LazyListState lazyListState, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1635614009);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1635614009, i14, -1, "com.expediagroup.egds.components.core.composables.collectCarouselViewportSizeAsState (EGDSCarousel.kt:437)");
        }
        interfaceC3048a.mo12271u(1659660722);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(0, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1659662675);
        int i15 = i14 & 14;
        boolean z14 = ((i15 ^ 6) > 4 && interfaceC3048a.mo12268t(lazyListState)) || (i14 & 6) == 4;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new t(lazyListState, interfaceC53449i1, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(lazyListState, (Function2) objMo12199O2, interfaceC3048a, i15 | 64);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53449i1;
    }

    /* renamed from: E */
    public static final InterfaceC53426d3<Boolean> m46122E(LazyListState lazyListState, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        interfaceC3048a.mo12271u(1982743426);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1982743426, i16, -1, "com.expediagroup.egds.components.core.composables.collectIsNextButtonEnabledAsState (EGDSCarousel.kt:547)");
        }
        interfaceC3048a.mo12271u(-1489920045);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        Object[] objArr = {lazyListState, Boolean.valueOf(z14), Integer.valueOf(i14), Integer.valueOf(i15)};
        interfaceC3048a.mo12271u(-1489916176);
        boolean z15 = ((((i16 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(lazyListState)) || (i16 & 6) == 4) | ((((i16 & 896) ^ 384) > 256 && interfaceC3048a.mo12283y(i14)) || (i16 & 384) == 256) | ((((i16 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12283y(i15)) || (i16 & 3072) == 2048) | ((((i16 & 112) ^ 48) > 32 && interfaceC3048a.mo12274v(z14)) || (i16 & 48) == 32);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new u(lazyListState, interfaceC53449i1, i14, i15, z14, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167428h(objArr, (Function2) objMo12199O2, interfaceC3048a, 72);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53449i1;
    }

    /* renamed from: F */
    public static final InterfaceC53426d3<Boolean> m46123F(LazyListState lazyListState, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1594866180);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1594866180, i14, -1, "com.expediagroup.egds.components.core.composables.collectIsPreviousButtonEnabledAsState (EGDSCarousel.kt:567)");
        }
        interfaceC3048a.mo12271u(-2053316233);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        Boolean boolValueOf = Boolean.valueOf(z14);
        interfaceC3048a.mo12271u(-2053313374);
        int i15 = i14 & 14;
        int i16 = i14 & 112;
        boolean z15 = (((i15 ^ 6) > 4 && interfaceC3048a.mo12268t(lazyListState)) || (i14 & 6) == 4) | (((i16 ^ 48) > 32 && interfaceC3048a.mo12274v(z14)) || (i14 & 48) == 32);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new v(lazyListState, interfaceC53449i1, z14, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167426f(lazyListState, boolValueOf, (Function2) objMo12199O2, interfaceC3048a, i15 | 512 | i16);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53449i1;
    }

    /* renamed from: G */
    public static final boolean m46124G(LazyListState lazyListState) {
        return lazyListState.m7712n() == 0 && lazyListState.m7713o() <= 0;
    }

    /* renamed from: H */
    public static final boolean m46125H(LazyListState lazyListState) {
        return lazyListState.m7713o() > 0 && lazyListState.m7712n() == 0;
    }

    /* renamed from: I */
    public static final boolean m46126I(LazyListState lazyListState, int i14, int i15) {
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123306I0(lazyListState.m7718t().mo7673h());
        if (interfaceC2135l == null) {
            return false;
        }
        return interfaceC2135l.getOffset() == i15 - interfaceC2135l.getSize() && (interfaceC2135l.getIndex() == i14 - 1);
    }

    /* renamed from: J */
    public static final boolean m46127J(LazyListState lazyListState, int i14, int i15) {
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123306I0(lazyListState.m7718t().mo7673h());
        if (interfaceC2135l == null) {
            return false;
        }
        return interfaceC2135l.getOffset() > i15 - interfaceC2135l.getSize() && (interfaceC2135l.getIndex() == i14 - 1);
    }

    /* renamed from: K */
    public static final float m46128K(LazyListState lazyListState, int i14) {
        if (((InterfaceC2135l) CollectionsKt.m123306I0(lazyListState.m7718t().mo7673h())) == null) {
            return 0.0f;
        }
        return r1.getSize() - (i14 - r1.getOffset());
    }

    /* renamed from: L */
    public static final void m46129L(LazyListState lazyListState, InterfaceC84103o0 interfaceC84103o0, int i14, boolean z14, int i15) {
        int iM7712n = lazyListState.m7712n();
        if (!m46126I(lazyListState, i14, i15)) {
            C84086k.m264625d(interfaceC84103o0, null, null, new y(lazyListState, i14, i15, iM7712n, null), 3, null);
        } else if (m46126I(lazyListState, i14, i15) && z14) {
            C84086k.m264625d(interfaceC84103o0, null, null, new z(lazyListState, null), 3, null);
        }
    }

    /* renamed from: M */
    public static final void m46130M(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, int i14, boolean z14) {
        int i15 = i14 - 1;
        if (pagerState.m104309f() < i15) {
            C84086k.m264625d(interfaceC84103o0, null, null, new w(pagerState, null), 3, null);
        } else if (pagerState.m104309f() == i15 && z14) {
            C84086k.m264625d(interfaceC84103o0, null, null, new x(pagerState, null), 3, null);
        }
    }

    /* renamed from: N */
    public static final void m46131N(LazyListState lazyListState, InterfaceC84103o0 interfaceC84103o0, int i14, boolean z14) {
        int iM7712n = lazyListState.m7712n();
        if (!m46124G(lazyListState)) {
            C84086k.m264625d(interfaceC84103o0, null, null, new c0(lazyListState, iM7712n, null), 3, null);
        } else if (m46124G(lazyListState) && z14) {
            C84086k.m264625d(interfaceC84103o0, null, null, new d0(lazyListState, i14, null), 3, null);
        }
    }

    /* renamed from: O */
    public static final void m46132O(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, int i14, boolean z14) {
        if (pagerState.m104309f() != 0) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a0(pagerState, null), 3, null);
        } else if (z14) {
            C84086k.m264625d(interfaceC84103o0, null, null, new b0(pagerState, i14, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0117  */
    @kotlin.Deprecated
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46133a(int r29, androidx.compose.p019ui.Modifier r30, int r31, androidx.compose.foundation.lazy.LazyListState r32, ic3.EnumC34049a r33, @org.jetbrains.annotations.NotNull com.expediagroup.egds.components.core.composables.AbstractC18442m r34, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 943
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18444n.m46133a(int, androidx.compose.ui.Modifier, int, androidx.compose.foundation.lazy.LazyListState, ic3.a, com.expediagroup.egds.components.core.composables.m, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final int m46134b(InterfaceC53426d3<Integer> interfaceC53426d3) {
        return interfaceC53426d3.getValue().intValue();
    }

    /* renamed from: c */
    public static final boolean m46135c(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: d */
    public static final boolean m46136d(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0123  */
    @kotlin.Deprecated
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46137e(int r36, androidx.compose.p019ui.Modifier r37, ik3.PagerState r38, com.expediagroup.egds.components.core.composables.AbstractC18438k r39, ic3.EnumC34049a r40, float r41, boolean r42, boolean r43, boolean r44, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, int r48, int r49, int r50) {
        /*
            Method dump skipped, instructions count: 1083
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18444n.m46137e(int, androidx.compose.ui.Modifier, ik3.f, com.expediagroup.egds.components.core.composables.k, ic3.a, float, boolean, boolean, boolean, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: f */
    public static final void m46138f(Modifier modifier, boolean z14, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1183595981);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1183595981, i15, -1, "com.expediagroup.egds.components.core.composables.NextButton (EGDSCarousel.kt:615)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(modifier, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), "pagingButtonNext");
            AbstractC82441k.f fVar = AbstractC82441k.f.f340294b;
            AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(C18376R.drawable.icon__chevron_right, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-232593812);
            boolean z15 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new l(function0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(fVar, (Function0) objMo12199O, modifierM15206a, iconOnly, null, null, false, z14, false, null, interfaceC3048aMo12172C, ((i15 << 18) & 29360128) | 6, 880);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m(modifier, z14, function0, i14));
        }
    }

    /* renamed from: g */
    public static final void m46139g(int i14, boolean z14, LazyListState lazyListState, C88486b c88486b, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1606053515);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(lazyListState) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c88486b) ? 2048 : 1024;
        }
        if ((57344 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((46811 & i16) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1606053515, i16, -1, "com.expediagroup.egds.components.core.composables.ObservePageChanges (EGDSCarousel.kt:409)");
            }
            C90423g0.m167427g(Integer.valueOf(i14), new n(c88486b, lazyListState, i14, z14, function1, null), interfaceC3048aMo12172C, (i16 & 14) | 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new o(i14, z14, lazyListState, c88486b, function1, i15));
        }
    }

    /* renamed from: h */
    public static final void m46140h(Modifier modifier, boolean z14, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1551961681);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1551961681, i15, -1, "com.expediagroup.egds.components.core.composables.PreviousButton (EGDSCarousel.kt:636)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(modifier, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), "pagingButtonPrevious");
            AbstractC82441k.f fVar = AbstractC82441k.f.f340294b;
            AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(C18376R.drawable.icon__chevron_left, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-827236432);
            boolean z15 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new p(function0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(fVar, (Function0) objMo12199O, modifierM15206a, iconOnly, null, null, false, z14, false, null, interfaceC3048aMo12172C, ((i15 << 18) & 29360128) | 6, 880);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new q(modifier, z14, function0, i14));
        }
    }

    /* renamed from: i */
    public static final void m46141i(LazyListState lazyListState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(302535215);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(lazyListState) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(302535215, i16, -1, "com.expediagroup.egds.components.core.composables.ScrollTo (EGDSCarousel.kt:448)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(859928268);
            boolean z14 = ((i16 & 14) == 4) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new r(lazyListState, i14, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 70);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new s(lazyListState, i14, i15));
        }
    }

    /* renamed from: y */
    public static final Modifier m46157y(Modifier modifier, EnumC34049a enumC34049a, float f14, boolean z14) {
        if (enumC34049a == EnumC34049a.f129296e && !z14) {
            modifier = C1998d1.m7350m(modifier, f14, 0.0f, 2, null);
        }
        return C3519q2.m15206a(modifier, "EGDSCarousel");
    }

    /* renamed from: z */
    public static final Pair<Boolean, EnumC34049a> m46158z(boolean z14, EnumC34049a enumC34049a, int i14) {
        boolean z15 = false;
        boolean z16 = i14 > 1;
        if (z14 && z16) {
            z15 = true;
        }
        if (!z16) {
            enumC34049a = EnumC34049a.f129297f;
        }
        return new Pair<>(Boolean.valueOf(z15), enumC34049a);
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n$a */
    public static final class a extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public static final a f57420d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m46159a(num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m46159a(int i14) {
        }
    }

    /* compiled from: EGDSCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n$g */
    public static final class g extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public static final g f57468d = new g();

        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m46164a(num);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m46164a(Integer num) {
        }
    }
}
