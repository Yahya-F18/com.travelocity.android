package kotlin;

import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.gestures.InterfaceC1908d0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import br2.InterfaceC6925j;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC32855r0;
import kotlin.AbstractC32873v0;
import kotlin.AbstractC32877w0;
import kotlin.AbstractC32881x0;
import kotlin.C32853q3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import ma.AbstractC46506w0;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.RangeValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.vr0;
import nr2.C55921b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p421m1.InterfaceC45853e0;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p813zj.ShoppingTextInputField;
import qr1.C62959d;
import qr1.C62963h;
import r72.C63815d;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EGDSButtonLabelDimens;
import xb3.EGDSButtonSpacing;
import xb3.EGDSButtonSpacingDimens;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import zc3.EGDSPillAttributes;
import zq2.AbstractC88319h;

/* compiled from: ShoppingQuickAccessFilterBar.kt */
@Metadata(m122959d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aä\u0001\u0010#\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2-\b\u0002\u0010\u0012\u001a'\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000bj\u0002`\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152 \b\u0002\u0010\u001c\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019\u0012\u0004\u0012\u00020\u00100\u00182\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00100\u0018H\u0007¢\u0006\u0004\b#\u0010$\u001a?\u0010)\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u001b2\u001e\u0010(\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019\u0012\u0004\u0012\u00020\u00100\u0018H\u0002¢\u0006\u0004\b)\u0010*\u001a?\u00104\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020\u001b2\u0006\u00103\u001a\u000202H\u0003¢\u0006\u0004\b4\u00105\u001a©\u0001\u0010@\u001a\u00020\u00102\u0006\u00107\u001a\u0002062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u00152\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00150:2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00150:2\u001e\u0010\u001c\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019\u0012\u0004\u0012\u00020\u00100\u00182\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00100\u00182\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00100\u0018H\u0001¢\u0006\u0004\b@\u0010A\u001aK\u0010H\u001a\u00020\u00102\u0006\u00107\u001a\u0002062\b\b\u0002\u0010B\u001a\u00020.2\u0006\u0010D\u001a\u00020C2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00100E2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u0018H\u0001¢\u0006\u0004\bH\u0010I\u001ac\u0010M\u001a\u00020\u00102\u0006\u00107\u001a\u0002062\f\u0010K\u001a\b\u0012\u0004\u0012\u00020J0:2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00150:2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00100\u00182\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u00109\u001a\u00020\u0015H\u0001¢\u0006\u0004\bM\u0010N\u001ac\u0010O\u001a\u00020\u00102\u0006\u00107\u001a\u0002062\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00150:2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00100\u00182\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u00109\u001a\u00020\u0015H\u0001¢\u0006\u0004\bO\u0010N\u001a\u0017\u0010P\u001a\u00020\u00152\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bP\u0010Q\u001a9\u0010W\u001a\u0004\u0018\u00010\u001b2\u0006\u0010R\u001a\u00020\u001b2\u0006\u0010S\u001a\u0002022\u0006\u0010T\u001a\u00020\u001b2\u0006\u0010U\u001a\u00020\u001b2\u0006\u0010V\u001a\u00020\u0015H\u0002¢\u0006\u0004\bW\u0010X\u001a9\u0010_\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020C2\u0006\u0010Z\u001a\u00020C2\b\u0010\\\u001a\u0004\u0018\u00010[2\u0006\u0010^\u001a\u00020]H\u0002¢\u0006\u0004\b_\u0010`\u001aM\u0010e\u001a\b\u0012\u0004\u0012\u00020c0b2\u0014\u0010d\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020c\u0018\u00010b0a2\u0006\u0010Y\u001a\u00020C2\u0006\u0010Z\u001a\u00020C2\b\u0010\\\u001a\u0004\u0018\u00010[2\u0006\u0010^\u001a\u00020]H\u0002¢\u0006\u0004\be\u0010f\u001a\u0019\u0010g\u001a\u0004\u0018\u00010\u001b2\u0006\u00107\u001a\u000206H\u0003¢\u0006\u0004\bg\u0010h\u001a\u0017\u0010k\u001a\u00020j2\u0006\u0010i\u001a\u00020CH\u0007¢\u0006\u0004\bk\u0010l¨\u0006m"}, m122960d2 = {"Lhr2/s0;", "quickAccessFilters", "Lmd0/ge3;", "searchCriteriaInput", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "Lbr2/j;", "sortAndFilterFooterProvider", "Law3/s0;", "Lzj/wb;", "textInput", "Lkotlin/Function2;", "Lzq2/h;", "Lkotlin/ParameterName;", "name", "inputType", "", "Lcom/eg/shareduicomponents/sortandfilter/OnTextInputFieldClicked;", "onTextInputFieldClicked", "Lhr2/q0;", "lobTracking", "", "isFromMap", "isScrollable", "Lkotlin/Function1;", "Lkotlin/Pair;", "Ld1/g;", "", "onAllFilterPillPositionDataChanged", "Lmd0/w23;", "propertySearchCriteriaInput", "Lmd0/ty2;", "productShoppingCriteriaInput", "Lhr2/w0;", "onQuickFilterEvent", "T", "(Lhr2/s0;Lmd0/ge3;Landroidx/compose/foundation/layout/f1;Lbr2/j;Law3/s0;Lkotlin/jvm/functions/Function2;Lhr2/q0;ZZLkotlin/jvm/functions/Function1;Lmd0/w23;Lmd0/ty2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/ui/layout/w;", "coordinates", "position", "allFilterPillPositionData", "q0", "(Landroidx/compose/ui/layout/w;ILkotlin/jvm/functions/Function1;)V", "Landroidx/compose/foundation/ScrollState;", "scrollState", "shouldShowScrollButtons", "Landroidx/compose/ui/Modifier;", "scrollBackModifier", "scrollForwardModifier", "pillContainerWidth", "", "pillWidths", "P", "(Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;I[ILandroidx/compose/runtime/a;I)V", "Lhr2/r0;", "filter", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "sizesInitialized", "Ln0/i1;", "Lhr2/x0$c;", "filterContentState", "bottomSheetState", "shouldShowScrollButtonsFocus", "pillWidth", "K", "(Lhr2/r0;Lhr2/q0;Lmd0/ge3;IZLn0/i1;Ln0/i1;Ln0/i1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "modifier", "", "testTag", "Lkotlin/Function0;", "onClickAction", "aiVisualIdentityExperiment", "R", "(Lhr2/r0;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lhr2/x0$a;", "aiSearchButtonPayload", "showCenteredSheet", "C", "(Lhr2/r0;Ln0/i1;Ln0/i1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;I)V", "G", "o0", "(Lhr2/r0;)Z", "filterBarWidth", "filterPillWidths", "currentScrollPosition", "pillSpacing", "scrollingForward", "m0", "(I[IIIZ)Ljava/lang/Integer;", "selectedId", "selectedValue", "Lhr2/v0;", "quickFilterAnalytics", "Ltz2/v;", "tracking", "r0", "(Lmd0/ge3;Ljava/lang/String;Ljava/lang/String;Lhr2/v0;Ltz2/v;)Lmd0/ge3;", "Lma/w0;", "", "Lmd0/t93;", "currentSelections", "s0", "(Lma/w0;Ljava/lang/String;Ljava/lang/String;Lhr2/v0;Ltz2/v;)Ljava/util/List;", "n0", "(Lhr2/r0;Landroidx/compose/runtime/a;I)Ljava/lang/Integer;", TextNodeElement.JSON_PROPERTY_TEXT, "Ll2/h;", "p0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)F", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hr2.q3 */
/* loaded from: classes2.dex */
public final class C32853q3 {

    /* compiled from: ShoppingQuickAccessFilterBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hr2.q3$a */
    public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84103o0 f123743d;

        /* renamed from: e */
        public final /* synthetic */ int f123744e;

        /* renamed from: f */
        public final /* synthetic */ int[] f123745f;

        /* renamed from: g */
        public final /* synthetic */ ScrollState f123746g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f123747h;

        /* renamed from: i */
        public final /* synthetic */ int f123748i;

        /* compiled from: ShoppingQuickAccessFilterBar.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessFilterBarKt$QuickFilterBarScrollButtons$1$1$1$1", m123675f = "ShoppingQuickAccessFilterBar.kt", m123676l = {427, 428}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: hr2.q3$a$a, reason: collision with other inner class name */
        public static final class C89765a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f123749d;

            /* renamed from: e */
            public final /* synthetic */ int f123750e;

            /* renamed from: f */
            public final /* synthetic */ int[] f123751f;

            /* renamed from: g */
            public final /* synthetic */ ScrollState f123752g;

            /* renamed from: h */
            public final /* synthetic */ int f123753h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC74590v f123754i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89765a(int i14, int[] iArr, ScrollState scrollState, int i15, InterfaceC74590v interfaceC74590v, Continuation<? super C89765a> continuation) {
                super(2, continuation);
                this.f123750e = i14;
                this.f123751f = iArr;
                this.f123752g = scrollState;
                this.f123753h = i15;
                this.f123754i = interfaceC74590v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89765a(this.f123750e, this.f123751f, this.f123752g, this.f123753h, this.f123754i, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
            
                if (r10 == r0) goto L18;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
            
                if (androidx.compose.foundation.gestures.C1914g0.m6875b(r1, -500.0f, null, r4, 2, null) == r0) goto L18;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r10.f123749d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L20
                    if (r1 == r3) goto L1b
                    if (r1 != r2) goto L13
                    kotlin.ResultKt.m122984b(r11)
                    r4 = r10
                    goto L5e
                L13:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L1b:
                    kotlin.ResultKt.m122984b(r11)
                    r4 = r10
                    goto L4a
                L20:
                    kotlin.ResultKt.m122984b(r11)
                    int r11 = r10.f123750e
                    int[] r1 = r10.f123751f
                    androidx.compose.foundation.ScrollState r4 = r10.f123752g
                    int r4 = r4.m6678j()
                    int r5 = r10.f123753h
                    r6 = 0
                    java.lang.Integer r11 = kotlin.C32853q3.m97467l0(r11, r1, r4, r5, r6)
                    if (r11 == 0) goto L4d
                    androidx.compose.foundation.ScrollState r4 = r10.f123752g
                    int r5 = r11.intValue()
                    r10.f123749d = r3
                    r6 = 0
                    r8 = 2
                    r9 = 0
                    r7 = r10
                    java.lang.Object r10 = androidx.compose.foundation.ScrollState.m6674g(r4, r5, r6, r7, r8, r9)
                    r4 = r7
                    if (r10 != r0) goto L4a
                    goto L5d
                L4a:
                    kotlin.Unit r10 = kotlin.Unit.f159932a
                    goto L5e
                L4d:
                    r4 = r10
                    androidx.compose.foundation.ScrollState r1 = r4.f123752g
                    r4.f123749d = r2
                    r2 = -1007026176(0xffffffffc3fa0000, float:-500.0)
                    r3 = 0
                    r5 = 2
                    r6 = 0
                    java.lang.Object r10 = androidx.compose.foundation.gestures.C1914g0.m6875b(r1, r2, r3, r4, r5, r6)
                    if (r10 != r0) goto L5e
                L5d:
                    return r0
                L5e:
                    tz2.v r1 = r4.f123754i
                    r6 = 14
                    r7 = 0
                    java.lang.String r2 = "QuickFilters.clickLeft"
                    r3 = 0
                    r4 = 0
                    r5 = 0
                    tz2.InterfaceC74590v.a.m234672f(r1, r2, r3, r4, r5, r6, r7)
                    kotlin.Unit r10 = kotlin.Unit.f159932a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C32853q3.a.C89765a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89765a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(InterfaceC84103o0 interfaceC84103o0, int i14, int[] iArr, ScrollState scrollState, InterfaceC74590v interfaceC74590v, int i15) {
            this.f123743d = interfaceC84103o0;
            this.f123744e = i14;
            this.f123745f = iArr;
            this.f123746g = scrollState;
            this.f123747h = interfaceC74590v;
            this.f123748i = i15;
        }

        /* renamed from: h */
        public static final Unit m97490h(InterfaceC84103o0 interfaceC84103o0, int i14, int[] iArr, ScrollState scrollState, int i15, InterfaceC74590v interfaceC74590v) {
            C84086k.m264625d(interfaceC84103o0, null, null, new C89765a(i14, iArr, scrollState, i15, interfaceC74590v, null), 3, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m97491g(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1863803427, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.QuickFilterBarScrollButtons.<anonymous> (ShoppingQuickAccessFilterBar.kt:416)");
            }
            AbstractC82441k.f fVar = AbstractC82441k.f.f340294b;
            interfaceC3048a.mo12271u(-1570116271);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f123743d) | interfaceC3048a.mo12283y(this.f123744e) | interfaceC3048a.mo12203Q(this.f123745f) | interfaceC3048a.mo12268t(this.f123746g) | interfaceC3048a.mo12203Q(this.f123747h);
            final InterfaceC84103o0 interfaceC84103o0 = this.f123743d;
            final int i15 = this.f123744e;
            final int[] iArr = this.f123745f;
            final ScrollState scrollState = this.f123746g;
            final int i16 = this.f123748i;
            final InterfaceC74590v interfaceC74590v = this.f123747h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: hr2.p3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32853q3.a.m97490h(interfaceC84103o0, i15, iArr, scrollState, i16, interfaceC74590v);
                    }
                };
                interfaceC3048a.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45618g(fVar, (Function0) objMo12199O, null, new AbstractC82436f.IconOnly(C18515R.drawable.icon__chevron_left, null, 2, null), null, null, false, false, false, null, interfaceC3048a, 6, 1012);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m97491g(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingQuickAccessFilterBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hr2.q3$b */
    public static final class b implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84103o0 f123755d;

        /* renamed from: e */
        public final /* synthetic */ int f123756e;

        /* renamed from: f */
        public final /* synthetic */ int[] f123757f;

        /* renamed from: g */
        public final /* synthetic */ ScrollState f123758g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f123759h;

        /* renamed from: i */
        public final /* synthetic */ int f123760i;

        /* compiled from: ShoppingQuickAccessFilterBar.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessFilterBarKt$QuickFilterBarScrollButtons$2$1$1$1", m123675f = "ShoppingQuickAccessFilterBar.kt", m123676l = {453, 454}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: hr2.q3$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f123761d;

            /* renamed from: e */
            public final /* synthetic */ int f123762e;

            /* renamed from: f */
            public final /* synthetic */ int[] f123763f;

            /* renamed from: g */
            public final /* synthetic */ ScrollState f123764g;

            /* renamed from: h */
            public final /* synthetic */ int f123765h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC74590v f123766i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i14, int[] iArr, ScrollState scrollState, int i15, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f123762e = i14;
                this.f123763f = iArr;
                this.f123764g = scrollState;
                this.f123765h = i15;
                this.f123766i = interfaceC74590v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f123762e, this.f123763f, this.f123764g, this.f123765h, this.f123766i, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
            
                if (r10 == r0) goto L18;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
            
                if (androidx.compose.foundation.gestures.C1914g0.m6875b(r1, 500.0f, null, r4, 2, null) == r0) goto L18;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r10.f123761d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L20
                    if (r1 == r3) goto L1b
                    if (r1 != r2) goto L13
                    kotlin.ResultKt.m122984b(r11)
                    r4 = r10
                    goto L5d
                L13:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L1b:
                    kotlin.ResultKt.m122984b(r11)
                    r4 = r10
                    goto L49
                L20:
                    kotlin.ResultKt.m122984b(r11)
                    int r11 = r10.f123762e
                    int[] r1 = r10.f123763f
                    androidx.compose.foundation.ScrollState r4 = r10.f123764g
                    int r4 = r4.m6678j()
                    int r5 = r10.f123765h
                    java.lang.Integer r11 = kotlin.C32853q3.m97467l0(r11, r1, r4, r5, r3)
                    if (r11 == 0) goto L4c
                    androidx.compose.foundation.ScrollState r4 = r10.f123764g
                    int r5 = r11.intValue()
                    r10.f123761d = r3
                    r6 = 0
                    r8 = 2
                    r9 = 0
                    r7 = r10
                    java.lang.Object r10 = androidx.compose.foundation.ScrollState.m6674g(r4, r5, r6, r7, r8, r9)
                    r4 = r7
                    if (r10 != r0) goto L49
                    goto L5c
                L49:
                    kotlin.Unit r10 = kotlin.Unit.f159932a
                    goto L5d
                L4c:
                    r4 = r10
                    androidx.compose.foundation.ScrollState r1 = r4.f123764g
                    r4.f123761d = r2
                    r2 = 1140457472(0x43fa0000, float:500.0)
                    r3 = 0
                    r5 = 2
                    r6 = 0
                    java.lang.Object r10 = androidx.compose.foundation.gestures.C1914g0.m6875b(r1, r2, r3, r4, r5, r6)
                    if (r10 != r0) goto L5d
                L5c:
                    return r0
                L5d:
                    tz2.v r1 = r4.f123766i
                    r6 = 14
                    r7 = 0
                    java.lang.String r2 = "QuickFilters.clickRight"
                    r3 = 0
                    r4 = 0
                    r5 = 0
                    tz2.InterfaceC74590v.a.m234672f(r1, r2, r3, r4, r5, r6, r7)
                    kotlin.Unit r10 = kotlin.Unit.f159932a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C32853q3.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public b(InterfaceC84103o0 interfaceC84103o0, int i14, int[] iArr, ScrollState scrollState, InterfaceC74590v interfaceC74590v, int i15) {
            this.f123755d = interfaceC84103o0;
            this.f123756e = i14;
            this.f123757f = iArr;
            this.f123758g = scrollState;
            this.f123759h = interfaceC74590v;
            this.f123760i = i15;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m97493h(InterfaceC84103o0 interfaceC84103o0, int i14, int[] iArr, ScrollState scrollState, int i15, InterfaceC74590v interfaceC74590v) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(i14, iArr, scrollState, i15, interfaceC74590v, null), 3, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m97494g(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1385946938, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.QuickFilterBarScrollButtons.<anonymous> (ShoppingQuickAccessFilterBar.kt:442)");
            }
            AbstractC82441k.f fVar = AbstractC82441k.f.f340294b;
            interfaceC3048a.mo12271u(-1570081520);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f123755d) | interfaceC3048a.mo12283y(this.f123756e) | interfaceC3048a.mo12203Q(this.f123757f) | interfaceC3048a.mo12268t(this.f123758g) | interfaceC3048a.mo12203Q(this.f123759h);
            final InterfaceC84103o0 interfaceC84103o0 = this.f123755d;
            final int i15 = this.f123756e;
            final int[] iArr = this.f123757f;
            final ScrollState scrollState = this.f123758g;
            final int i16 = this.f123760i;
            final InterfaceC74590v interfaceC74590v = this.f123759h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: hr2.r3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32853q3.b.m97493h(interfaceC84103o0, i15, iArr, scrollState, i16, interfaceC74590v);
                    }
                };
                interfaceC3048a.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45618g(fVar, (Function0) objMo12199O, null, new AbstractC82436f.IconOnly(C18515R.drawable.icon__chevron_right, null, 2, null), null, null, false, false, false, null, interfaceC3048a, 6, 1012);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m97494g(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingQuickAccessFilterBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hr2.q3$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f123767d;

        /* renamed from: e */
        public final /* synthetic */ String f123768e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f123769f;

        /* renamed from: g */
        public final /* synthetic */ float f123770g;

        /* renamed from: h */
        public final /* synthetic */ String f123771h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f123772i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f123773j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC32855r0 f123774k;

        public c(int i14, String str, Modifier modifier, float f14, String str2, Function0<Unit> function0, InterfaceC74590v interfaceC74590v, AbstractC32855r0 abstractC32855r0) {
            this.f123767d = i14;
            this.f123768e = str;
            this.f123769f = modifier;
            this.f123770g = f14;
            this.f123771h = str2;
            this.f123772i = function0;
            this.f123773j = interfaceC74590v;
            this.f123774k = abstractC32855r0;
        }

        /* renamed from: h */
        public static final Unit m97496h(Function0 function0, InterfaceC74590v interfaceC74590v, AbstractC32855r0 abstractC32855r0) {
            function0.invoke();
            AbstractC32873v0 quickFilterAnalytics = abstractC32855r0.getClickAction().getQuickFilterAnalytics();
            C68042r.m213549l(interfaceC74590v, quickFilterAnalytics != null ? quickFilterAnalytics.getSelectAnalytics() : null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m97497g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1795991744, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.SharedAiButton.<anonymous> (ShoppingQuickAccessFilterBar.kt:581)");
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340252f), new AbstractC82436f.Leading(this.f123767d, null, 2, null), this.f123768e, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7567b(this.f123769f, this.f123770g, 0.0f, 2, null), this.f123771h);
            interfaceC3048a.mo12271u(561623424);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f123772i) | interfaceC3048a.mo12203Q(this.f123773j) | interfaceC3048a.mo12203Q(this.f123774k);
            final Function0<Unit> function0 = this.f123772i;
            final InterfaceC74590v interfaceC74590v = this.f123773j;
            final AbstractC32855r0 abstractC32855r0 = this.f123774k;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hr2.s3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32853q3.c.m97496h(function0, interfaceC74590v, abstractC32855r0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m97497g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingQuickAccessFilterBar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessFilterBarKt$ShoppingQuickAccessFilterBar$3$1", m123675f = "ShoppingQuickAccessFilterBar.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hr2.q3$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f123775d;

        /* renamed from: e */
        public final /* synthetic */ ScrollState f123776e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f123777f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ScrollState scrollState, InterfaceC74590v interfaceC74590v, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f123776e = scrollState;
            this.f123777f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f123776e, this.f123777f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f123775d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (!this.f123776e.getCanScrollForward()) {
                InterfaceC74590v.a.m234672f(this.f123777f, "QUICKFILTERS.End.Scroll", null, null, null, 14, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingQuickAccessFilterBar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessFilterBarKt$ShoppingQuickAccessFilterBar$4$1", m123675f = "ShoppingQuickAccessFilterBar.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hr2.q3$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f123778d;

        /* renamed from: e */
        public final /* synthetic */ EnumC32850q0 f123779e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f123780f;

        /* compiled from: ShoppingQuickAccessFilterBar.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hr2.q3$e$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f123781a;

            static {
                int[] iArr = new int[EnumC32850q0.values().length];
                try {
                    iArr[EnumC32850q0.f123733d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC32850q0.f123734e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC32850q0.f123735f.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f123781a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(EnumC32850q0 enumC32850q0, InterfaceC74590v interfaceC74590v, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f123779e = enumC32850q0;
            this.f123780f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f123779e, this.f123780f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f123778d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            int i14 = a.f123781a[this.f123779e.ordinal()];
            if (i14 == 1) {
                InterfaceC74590v.a.m234672f(this.f123780f, "HOT.SR.FilterBar.Presented", null, vr0.f205001h.getRawValue(), null, 10, null);
            } else if (i14 == 2) {
                InterfaceC74590v.a.m234672f(this.f123780f, "FLT.SR.FilterBar.Presented", null, vr0.f205001h.getRawValue(), null, 10, null);
            } else if (i14 == 3) {
                InterfaceC74590v.a.m234672f(this.f123780f, "CAR.SR.FilterBar.Presented", null, vr0.f205001h.getRawValue(), null, 10, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingQuickAccessFilterBar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessFilterBarKt$ShoppingQuickAccessFilterBar$6$2", m123675f = "ShoppingQuickAccessFilterBar.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED}, m123677m = "invokeSuspend")
    /* renamed from: hr2.q3$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f123782d;

        /* renamed from: e */
        public /* synthetic */ Object f123783e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f123784f;

        /* renamed from: g */
        public final /* synthetic */ Ref.IntRef f123785g;

        /* compiled from: ShoppingQuickAccessFilterBar.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/gestures/d0;", "Ld1/g;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d0;Ld1/g;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessFilterBarKt$ShoppingQuickAccessFilterBar$6$2$1", m123675f = "ShoppingQuickAccessFilterBar.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED}, m123677m = "invokeSuspend")
        /* renamed from: hr2.q3$f$a */
        public static final class a extends SuspendLambda implements Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f123786d;

            /* renamed from: e */
            public /* synthetic */ Object f123787e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f123788f;

            /* renamed from: g */
            public final /* synthetic */ Ref.IntRef f123789g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<Boolean> interfaceC53449i1, Ref.IntRef intRef, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f123788f = interfaceC53449i1;
                this.f123789g = intRef;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC1908d0 interfaceC1908d0, C21061g c21061g, Continuation<? super Unit> continuation) {
                return m280297invoked4ec7I(interfaceC1908d0, c21061g.getPackedValue(), continuation);
            }

            /* renamed from: invoke-d-4ec7I, reason: not valid java name */
            public final Object m280297invoked4ec7I(InterfaceC1908d0 interfaceC1908d0, long j14, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f123788f, this.f123789g, continuation);
                aVar.f123787e = interfaceC1908d0;
                return aVar.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f123786d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC1908d0 interfaceC1908d0 = (InterfaceC1908d0) this.f123787e;
                    this.f123788f.setValue(Boxing.m123669a(true));
                    this.f123789g.f160326d++;
                    this.f123786d = 1;
                    if (interfaceC1908d0.mo6864k1(this) == objM68194g) {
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
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC53449i1<Boolean> interfaceC53449i1, Ref.IntRef intRef, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f123784f = interfaceC53449i1;
            this.f123785g = intRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f123784f, this.f123785g, continuation);
            fVar.f123783e = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f123782d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f123783e;
                a aVar = new a(this.f123784f, this.f123785g, null);
                this.f123782d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, null, aVar, null, this, 11, null) == objM68194g) {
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
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingQuickAccessFilterBar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessFilterBarKt$ShoppingQuickAccessFilterBar$7$1", m123675f = "ShoppingQuickAccessFilterBar.kt", m123676l = {312}, m123677m = "invokeSuspend")
    /* renamed from: hr2.q3$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f123790d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f123791e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f123791e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f123791e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f123790d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Duration.Companion companion = Duration.INSTANCE;
                long jM130508s = DurationKt.m130508s(2, DurationUnit.f164534h);
                this.f123790d = 1;
                if (C84143y0.m264761c(jM130508s, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f123791e.setValue(Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: C */
    public static final void m97420C(@NotNull final AbstractC32855r0 filter, @NotNull final InterfaceC53449i1<AbstractC32881x0.a> aiSearchButtonPayload, @NotNull final InterfaceC53449i1<Boolean> showCenteredSheet, @NotNull final Function1<? super Integer, Unit> pillWidth, @NotNull final Function1<? super Boolean, Unit> aiVisualIdentityExperiment, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(aiSearchButtonPayload, "aiSearchButtonPayload");
        Intrinsics.checkNotNullParameter(showCenteredSheet, "showCenteredSheet");
        Intrinsics.checkNotNullParameter(pillWidth, "pillWidth");
        Intrinsics.checkNotNullParameter(aiVisualIdentityExperiment, "aiVisualIdentityExperiment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2116774535);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(filter) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(aiSearchButtonPayload) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showCenteredSheet) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(pillWidth) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(aiVisualIdentityExperiment) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2116774535, i15, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.AiV3Button (ShoppingQuickAccessFilterBar.kt:604)");
            }
            AbstractC32881x0 clickAction = filter.getClickAction();
            Intrinsics.m123813h(clickAction, "null cannot be cast to non-null type com.eg.shareduicomponents.sortandfilter.quickaccess.QuickFilterInteractionPayload.AiFilterPayload");
            aiSearchButtonPayload.setValue((AbstractC32881x0.a) clickAction);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-689961840);
            boolean z15 = ((458752 & i15) == 131072) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hr2.v2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32853q3.m97421D(z14, pillWidth, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(companion, (Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(-689955129);
            boolean z16 = (i15 & 896) == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: hr2.w2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32853q3.m97422E(showCenteredSheet);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m97435R(filter, modifierM14150a, "QuickAccessFilterBarAISearchButton", (Function0) objMo12199O2, aiVisualIdentityExperiment, interfaceC3048aMo12172C, (i15 & 14) | 384 | (i15 & 57344), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.x2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32853q3.m97423F(filter, aiSearchButtonPayload, showCenteredSheet, pillWidth, aiVisualIdentityExperiment, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m97421D(boolean z14, Function1 function1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        if (!z14) {
            function1.invoke(Integer.valueOf(C42769r.m134846g(coordinates.mo14052b())));
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m97422E(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m97423F(AbstractC32855r0 abstractC32855r0, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function1 function1, Function1 function12, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97420C(abstractC32855r0, interfaceC53449i1, interfaceC53449i12, function1, function12, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m97424G(@NotNull final AbstractC32855r0 filter, @NotNull final InterfaceC53449i1<AbstractC32881x0.c> filterContentState, @NotNull final InterfaceC53449i1<Boolean> bottomSheetState, @NotNull final Function1<? super Integer, Unit> pillWidth, @NotNull final Function1<? super Boolean, Unit> aiVisualIdentityExperiment, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(filterContentState, "filterContentState");
        Intrinsics.checkNotNullParameter(bottomSheetState, "bottomSheetState");
        Intrinsics.checkNotNullParameter(pillWidth, "pillWidth");
        Intrinsics.checkNotNullParameter(aiVisualIdentityExperiment, "aiVisualIdentityExperiment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(848104456);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(filter) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(filterContentState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(bottomSheetState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(pillWidth) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(aiVisualIdentityExperiment) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(848104456, i15, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.AiV4Button (ShoppingQuickAccessFilterBar.kt:630)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1797575153);
            boolean z15 = ((458752 & i15) == 131072) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hr2.d3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32853q3.m97425H(z14, pillWidth, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(companion, (Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(1797581989);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(filter) | ((i15 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: hr2.e3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32853q3.m97426I(filterContentState, filter, bottomSheetState);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m97435R(filter, modifierM14150a, "QuickAccessFilterBarAISearchV4Button", (Function0) objMo12199O2, aiVisualIdentityExperiment, interfaceC3048aMo12172C, (i15 & 14) | 384 | (i15 & 57344), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.f3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32853q3.m97427J(filter, filterContentState, bottomSheetState, pillWidth, aiVisualIdentityExperiment, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m97425H(boolean z14, Function1 function1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        if (!z14) {
            function1.invoke(Integer.valueOf(C42769r.m134846g(coordinates.mo14052b())));
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m97426I(InterfaceC53449i1 interfaceC53449i1, AbstractC32855r0 abstractC32855r0, InterfaceC53449i1 interfaceC53449i12) {
        AbstractC32881x0 clickAction = abstractC32855r0.getClickAction();
        Intrinsics.m123813h(clickAction, "null cannot be cast to non-null type com.eg.shareduicomponents.sortandfilter.quickaccess.QuickFilterInteractionPayload.QuickFilterPayload");
        interfaceC53449i1.setValue((AbstractC32881x0.c) clickAction);
        interfaceC53449i12.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m97427J(AbstractC32855r0 abstractC32855r0, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function1 function1, Function1 function12, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97424G(abstractC32855r0, interfaceC53449i1, interfaceC53449i12, function1, function12, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m97428K(@NotNull final AbstractC32855r0 abstractC32855r0, @NotNull final EnumC32850q0 lobTracking, @NotNull final ShoppingSearchCriteriaInput searchCriteriaInput, final int i14, final boolean z14, @NotNull final InterfaceC53449i1<AbstractC32881x0.c> filterContentState, @NotNull final InterfaceC53449i1<Boolean> bottomSheetState, @NotNull final InterfaceC53449i1<Boolean> shouldShowScrollButtonsFocus, @NotNull final Function1<? super Pair<C21061g, Integer>, Unit> onAllFilterPillPositionDataChanged, @NotNull final Function1<? super Integer, Unit> pillWidth, @NotNull final Function1<? super AbstractC32877w0, Unit> onQuickFilterEvent, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        int i18;
        boolean z15;
        int i19;
        InterfaceC74590v interfaceC74590v;
        InterfaceC74590v interfaceC74590v2;
        int i24;
        Modifier.Companion companion;
        InterfaceC53449i1 interfaceC53449i1;
        int i25;
        int i26;
        InterfaceC3048a interfaceC3048a2;
        final AbstractC32855r0 filter = abstractC32855r0;
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(lobTracking, "lobTracking");
        Intrinsics.checkNotNullParameter(searchCriteriaInput, "searchCriteriaInput");
        Intrinsics.checkNotNullParameter(filterContentState, "filterContentState");
        Intrinsics.checkNotNullParameter(bottomSheetState, "bottomSheetState");
        Intrinsics.checkNotNullParameter(shouldShowScrollButtonsFocus, "shouldShowScrollButtonsFocus");
        Intrinsics.checkNotNullParameter(onAllFilterPillPositionDataChanged, "onAllFilterPillPositionDataChanged");
        Intrinsics.checkNotNullParameter(pillWidth, "pillWidth");
        Intrinsics.checkNotNullParameter(onQuickFilterEvent, "onQuickFilterEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1507178994);
        if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(filter) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(lobTracking) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(searchCriteriaInput) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i18 = i14;
            i17 |= interfaceC3048aMo12172C.mo12283y(i18) ? 2048 : 1024;
        } else {
            i18 = i14;
        }
        if ((i15 & 24576) == 0) {
            z15 = z14;
            i17 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            z15 = z14;
        }
        if ((i15 & 196608) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(filterContentState) ? 131072 : 65536;
        }
        if ((i15 & 1572864) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(bottomSheetState) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 12582912) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(shouldShowScrollButtonsFocus) ? 8388608 : 4194304;
        }
        if ((i15 & 100663296) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onAllFilterPillPositionDataChanged) ? 67108864 : 33554432;
        }
        if ((i15 & 805306368) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(pillWidth) ? 536870912 : 268435456;
        }
        if ((i16 & 6) == 0) {
            i19 = i16 | (interfaceC3048aMo12172C.mo12203Q(onQuickFilterEvent) ? 4 : 2);
        } else {
            i19 = i16;
        }
        if ((i17 & 306783379) == 306783378 && (i19 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1507178994, i17, i19, "com.eg.shareduicomponents.sortandfilter.quickaccess.QuickAccessEGDSPill (ShoppingQuickAccessFilterBar.kt:476)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            boolean isActive = filter.getIsActive();
            interfaceC3048aMo12172C.mo12271u(-876834498);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(isActive);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                interfaceC74590v = tracking;
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(filter.getIsActive()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            } else {
                interfaceC74590v = tracking;
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v interfaceC74590v3 = interfaceC74590v;
            String accessibilityDescription = filter.getAccessibilityDescription();
            EGDSPillAttributes eGDSPillAttributes = new EGDSPillAttributes(filter.getLabel(), m97471n0(filter, interfaceC3048aMo12172C, i17 & 14), filter.getType(), false, 8, null);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-876760958);
            boolean zMo12203Q = ((57344 & i17) == 16384) | ((1879048192 & i17) == 536870912) | interfaceC3048aMo12172C.mo12203Q(filter) | ((i17 & 7168) == 2048) | ((234881024 & i17) == 67108864);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                final int i27 = i18;
                interfaceC74590v2 = interfaceC74590v3;
                i24 = i19;
                final boolean z16 = z15;
                companion = companion2;
                interfaceC53449i1 = interfaceC53449i12;
                i25 = 131072;
                i26 = i17;
                Function1 function1 = new Function1() { // from class: hr2.z2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32853q3.m97429L(z16, pillWidth, filter, i27, onAllFilterPillPositionDataChanged, (InterfaceC3348w) obj);
                    }
                };
                filter = filter;
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O2 = function1;
            } else {
                i26 = i17;
                interfaceC74590v2 = interfaceC74590v3;
                i24 = i19;
                companion = companion2;
                interfaceC53449i1 = interfaceC53449i12;
                i25 = 131072;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(companion, (Function1) objMo12199O2);
            interfaceC3048aMo12172C.mo12271u(-876744047);
            boolean z17 = (29360128 & i26) == 8388608;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: hr2.a3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32853q3.m97430M(shouldShowScrollButtonsFocus, (InterfaceC3114f0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM12936a = C3107c.m12936a(modifierM14150a, (Function1) objMo12199O3);
            interfaceC3048aMo12172C.mo12271u(-876829701);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12203Q(filter) | ((i24 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) | ((i26 & 112) == 32) | ((458752 & i26) == i25) | ((3670016 & i26) == 1048576) | interfaceC3048aMo12172C.mo12203Q(searchCriteriaInput);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                final InterfaceC53449i1 interfaceC53449i13 = interfaceC53449i1;
                final InterfaceC74590v interfaceC74590v4 = interfaceC74590v2;
                Function0 function0 = new Function0() { // from class: hr2.b3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32853q3.m97431N(interfaceC53449i13, filter, onQuickFilterEvent, interfaceC74590v4, lobTracking, filterContentState, bottomSheetState, searchCriteriaInput);
                    }
                };
                interfaceC53449i1 = interfaceC53449i13;
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O4 = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18439k0.m46045d(eGDSPillAttributes, modifierM12936a, (Function0) objMo12199O4, interfaceC53449i1, false, accessibilityDescription, null, interfaceC3048a2, 0, 80);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.c3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32853q3.m97432O(abstractC32855r0, lobTracking, searchCriteriaInput, i14, z14, filterContentState, bottomSheetState, shouldShowScrollButtonsFocus, onAllFilterPillPositionDataChanged, pillWidth, onQuickFilterEvent, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m97429L(boolean z14, Function1 function1, AbstractC32855r0 abstractC32855r0, int i14, Function1 function12, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!z14) {
            function1.invoke(Integer.valueOf(C42769r.m134846g(it.mo14052b())));
        }
        if ((abstractC32855r0.getClickAction() instanceof AbstractC32881x0.b) && !Intrinsics.m123810e(abstractC32855r0.getId(), "popularFilterTriggerPill")) {
            m97477q0(it, i14, function12);
        }
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m97430M(InterfaceC53449i1 interfaceC53449i1, InterfaceC3114f0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(Boolean.valueOf(it.mo12973b()));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m97431N(InterfaceC53449i1 interfaceC53449i1, AbstractC32855r0 abstractC32855r0, Function1 function1, InterfaceC74590v interfaceC74590v, EnumC32850q0 enumC32850q0, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        interfaceC53449i1.setValue(Boolean.valueOf(abstractC32855r0.getIsActive()));
        AbstractC32881x0 clickAction = abstractC32855r0.getClickAction();
        if (clickAction instanceof AbstractC32881x0.b) {
            function1.invoke(AbstractC32877w0.a.f123915a);
            C55921b.m174486c(interfaceC74590v, C55921b.m174484a(enumC32850q0), null, 2, null);
            AbstractC32873v0 quickFilterAnalytics = abstractC32855r0.getClickAction().getQuickFilterAnalytics();
            C68042r.m213549l(interfaceC74590v, quickFilterAnalytics != null ? quickFilterAnalytics.getSelectAnalytics() : null);
        } else if (clickAction instanceof AbstractC32881x0.c) {
            interfaceC53449i12.setValue(abstractC32855r0.getClickAction());
            interfaceC53449i13.setValue(Boolean.TRUE);
            AbstractC32873v0 quickFilterAnalytics2 = abstractC32855r0.getClickAction().getQuickFilterAnalytics();
            C68042r.m213549l(interfaceC74590v, quickFilterAnalytics2 != null ? quickFilterAnalytics2.getSelectAnalytics() : null);
        } else if (clickAction instanceof AbstractC32881x0.d) {
            function1.invoke(new AbstractC32877w0.b(AbstractC46506w0.INSTANCE.m146519c(m97479r0(shoppingSearchCriteriaInput, ((AbstractC32881x0.d) abstractC32855r0.getClickAction()).getId(), ((AbstractC32881x0.d) abstractC32855r0.getClickAction()).getValue(), abstractC32855r0.getClickAction().getQuickFilterAnalytics(), interfaceC74590v))));
        }
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m97432O(AbstractC32855r0 abstractC32855r0, EnumC32850q0 enumC32850q0, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, int i14, boolean z14, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, Function1 function1, Function1 function12, Function1 function13, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m97428K(abstractC32855r0, enumC32850q0, shoppingSearchCriteriaInput, i14, z14, interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m97433P(final ScrollState scrollState, final boolean z14, final Modifier modifier, final Modifier modifier2, final int i14, final int[] iArr, InterfaceC3048a interfaceC3048a, final int i15) {
        ScrollState scrollState2;
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1477312949);
        if ((i15 & 6) == 0) {
            scrollState2 = scrollState;
            i16 = (interfaceC3048aMo12172C.mo12268t(scrollState2) ? 4 : 2) | i15;
        } else {
            scrollState2 = scrollState;
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            i17 = i14;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(iArr) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1477312949, i16, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.QuickFilterBarScrollButtons (ShoppingQuickAccessFilterBar.kt:401)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            float fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
            interfaceC3048aMo12172C.mo12271u(2144362366);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = Integer.valueOf(interfaceC42755d.mo6757S0(fM48112A5));
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            int iIntValue = ((Number) objMo12199O2).intValue();
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            C1811f.m6367g(scrollState2.getCanScrollBackward() && z14, C3519q2.m15206a(modifier, "QuickAccessFilterBarScrollBackwards"), C1836s.m6522o(null, 0.0f, 3, null), C1836s.m6524q(null, 0.0f, 3, null), null, C76975c.m241308e(-1863803427, true, new a(coroutineScope, i17, iArr, scrollState2, tracking, iIntValue), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 200064, 16);
            C1811f.m6367g(scrollState.getCanScrollForward() && z14, C3519q2.m15206a(modifier2, "QuickAccessFilterBarScrollForwards"), C1836s.m6522o(null, 0.0f, 3, null), C1836s.m6524q(null, 0.0f, 3, null), null, C76975c.m241308e(-1385946938, true, new b(coroutineScope, i14, iArr, scrollState, tracking, iIntValue), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 200064, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.u2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32853q3.m97434Q(scrollState, z14, modifier, modifier2, i14, iArr, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m97434Q(ScrollState scrollState, boolean z14, Modifier modifier, Modifier modifier2, int i14, int[] iArr, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97433P(scrollState, z14, modifier, modifier2, i14, iArr, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a3  */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97435R(@org.jetbrains.annotations.NotNull final kotlin.AbstractC32855r0 r15, androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final java.lang.String r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32853q3.m97435R(hr2.r0, androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: S */
    public static final Unit m97436S(AbstractC32855r0 abstractC32855r0, Modifier modifier, String str, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97435R(abstractC32855r0, modifier, str, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0b1a  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0b6c  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0b82  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0b99  */
    /* JADX WARN: Removed duplicated region for block: B:410:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0113  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97437T(@org.jetbrains.annotations.NotNull final kotlin.QuickAccessFilterPillData r56, @org.jetbrains.annotations.NotNull md0.ShoppingSearchCriteriaInput r57, androidx.compose.foundation.layout.InterfaceC2006f1 r58, br2.InterfaceC6925j r59, aw3.InterfaceC5625s0<p813zj.ShoppingTextInputField> r60, kotlin.jvm.functions.Function2<? super p813zj.ShoppingTextInputField, ? super zq2.AbstractC88319h, kotlin.Unit> r61, kotlin.EnumC32850q0 r62, boolean r63, boolean r64, kotlin.jvm.functions.Function1<? super kotlin.Pair<p165d1.C21061g, java.lang.Integer>, kotlin.Unit> r65, md0.PropertySearchCriteriaInput r66, md0.ProductShoppingCriteriaInput r67, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.AbstractC32877w0, kotlin.Unit> r68, androidx.compose.runtime.InterfaceC3048a r69, final int r70, final int r71, final int r72) {
        /*
            Method dump skipped, instructions count: 2977
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32853q3.m97437T(hr2.s0, md0.ge3, androidx.compose.foundation.layout.f1, br2.j, aw3.s0, kotlin.jvm.functions.Function2, hr2.q0, boolean, boolean, kotlin.jvm.functions.Function1, md0.w23, md0.ty2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: U */
    public static final Unit m97438U(ShoppingTextInputField shoppingTextInputField, AbstractC88319h abstractC88319h) {
        Intrinsics.checkNotNullParameter(shoppingTextInputField, "<unused var>");
        Intrinsics.checkNotNullParameter(abstractC88319h, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m97439V(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m97440W(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(Integer.valueOf(C42769r.m134846g(it.mo14052b())));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m97441X(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        new Pair(C21061g.m61887d(C21061g.INSTANCE.m61908c()), 0);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m97442Y(Ref.BooleanRef booleanRef, int i14, Function1 function1, int[] iArr, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        if (!booleanRef.f160321d) {
            m97465k0(iArr, booleanRef, C42769r.m134846g(coordinates.mo14052b()), i14);
        }
        m97477q0(coordinates, i14, function1);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m97443Z(Function1 function1, InterfaceC74590v interfaceC74590v, EnumC32850q0 enumC32850q0, AbstractC32855r0 abstractC32855r0) {
        function1.invoke(AbstractC32877w0.a.f123915a);
        C55921b.m174486c(interfaceC74590v, C55921b.m174484a(enumC32850q0), null, 2, null);
        AbstractC32873v0 quickFilterAnalytics = abstractC32855r0.getClickAction().getQuickFilterAnalytics();
        C68042r.m213549l(interfaceC74590v, quickFilterAnalytics != null ? quickFilterAnalytics.getSelectAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m97445a0(int i14, int[] iArr, Ref.BooleanRef booleanRef, int i15) {
        m97465k0(iArr, booleanRef, i15, i14);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m97447b0(Ref.BooleanRef booleanRef, boolean z14) {
        booleanRef.f160321d = z14;
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m97449c0(int i14, int[] iArr, Ref.BooleanRef booleanRef, int i15) {
        m97465k0(iArr, booleanRef, i15, i14);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m97451d0(Ref.BooleanRef booleanRef, boolean z14) {
        booleanRef.f160321d = z14;
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m97453e0(int i14, int[] iArr, Ref.BooleanRef booleanRef, int i15) {
        m97465k0(iArr, booleanRef, i15, i14);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m97455f0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m97457g0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m97459h0(InterfaceC53449i1 interfaceC53449i1, Function1 function1, AbstractC46506w0 abstractC46506w0) {
        if (abstractC46506w0 != null) {
            function1.invoke(new AbstractC32877w0.b(abstractC46506w0));
        }
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m97461i0(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC74590v interfaceC74590v, Function1 function1, String selectedId, String selectedValue) {
        Intrinsics.checkNotNullParameter(selectedId, "selectedId");
        Intrinsics.checkNotNullParameter(selectedValue, "selectedValue");
        function1.invoke(new AbstractC32877w0.b(AbstractC46506w0.INSTANCE.m146519c(m97479r0(shoppingSearchCriteriaInput, selectedId, selectedValue, null, interfaceC74590v))));
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m97463j0(QuickAccessFilterPillData quickAccessFilterPillData, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC2006f1 interfaceC2006f1, InterfaceC6925j interfaceC6925j, InterfaceC5625s0 interfaceC5625s0, Function2 function2, EnumC32850q0 enumC32850q0, boolean z14, boolean z15, Function1 function1, PropertySearchCriteriaInput propertySearchCriteriaInput, ProductShoppingCriteriaInput productShoppingCriteriaInput, Function1 function12, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m97437T(quickAccessFilterPillData, shoppingSearchCriteriaInput, interfaceC2006f1, interfaceC6925j, interfaceC5625s0, function2, enumC32850q0, z14, z15, function1, propertySearchCriteriaInput, productShoppingCriteriaInput, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final void m97465k0(int[] iArr, Ref.BooleanRef booleanRef, int i14, int i15) {
        iArr[i15] = i14;
        if (booleanRef.f160321d) {
            return;
        }
        for (int i16 : iArr) {
            if (i16 == 0) {
                return;
            }
        }
        booleanRef.f160321d = true;
    }

    /* renamed from: m0 */
    public static final Integer m97469m0(int i14, int[] iArr, int i15, int i16, boolean z14) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int i17 = 0;
        iArr2[0] = iArr[0];
        int length2 = iArr.length;
        for (int i18 = 1; i18 < length2; i18++) {
            iArr2[i18] = iArr2[i18 - 1] + iArr[i18] + i16;
        }
        int i19 = -1;
        if (z14) {
            int i24 = i15 + i14;
            while (true) {
                if (i17 >= length) {
                    break;
                }
                if (iArr2[i17] > i24) {
                    i19 = i17;
                    break;
                }
                i17++;
            }
            if (i19 <= 0 || i19 == length - 1) {
                return null;
            }
            int i25 = iArr2[i19];
            return Integer.valueOf((i25 + ((iArr2[i19 + 1] - i25) / 2)) - i14);
        }
        int i26 = length - 1;
        if (i26 >= 0) {
            while (true) {
                int i27 = i26 - 1;
                if (iArr2[i26] < i15) {
                    i19 = i26;
                    break;
                }
                if (i27 < 0) {
                    break;
                }
                i26 = i27;
            }
        }
        if (i19 <= 0) {
            return null;
        }
        int i28 = iArr2[i19 - 1];
        return Integer.valueOf(i28 + ((iArr2[i19] - i28) / 2));
    }

    /* renamed from: n0 */
    public static final Integer m97471n0(AbstractC32855r0 abstractC32855r0, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(379995621);
        if (C3049b.m12463J()) {
            C3049b.m12472S(379995621, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.getPillIcon (ShoppingQuickAccessFilterBar.kt:768)");
        }
        if (abstractC32855r0 instanceof AbstractC32855r0.e) {
            interfaceC3048a.mo12271u(-885794577);
            C62959d c62959d = ((AbstractC32855r0.e) abstractC32855r0).getCom.expediagroup.ui.platform.mojo.protocol.model.IconElement.JSON_PROPERTY_ICON java.lang.String();
            String token = c62959d != null ? c62959d.getToken() : null;
            numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048a, 48, 0) : null;
            interfaceC3048a.mo12262r();
        } else if (abstractC32855r0 instanceof AbstractC32855r0.a) {
            interfaceC3048a.mo12271u(-885674545);
            C62959d c62959d2 = ((AbstractC32855r0.a) abstractC32855r0).getCom.expediagroup.ui.platform.mojo.protocol.model.IconElement.JSON_PROPERTY_ICON java.lang.String();
            String token2 = c62959d2 != null ? c62959d2.getToken() : null;
            numM195972m = token2 != null ? C62963h.m195972m(token2, "icon__", interfaceC3048a, 48, 0) : null;
            interfaceC3048a.mo12262r();
        } else if (abstractC32855r0 instanceof AbstractC32855r0.b) {
            interfaceC3048a.mo12271u(-885553521);
            C62959d c62959d3 = ((AbstractC32855r0.b) abstractC32855r0).getCom.expediagroup.ui.platform.mojo.protocol.model.IconElement.JSON_PROPERTY_ICON java.lang.String();
            String token3 = c62959d3 != null ? c62959d3.getToken() : null;
            numM195972m = token3 != null ? C62963h.m195972m(token3, "icon__", interfaceC3048a, 48, 0) : null;
            interfaceC3048a.mo12262r();
        } else if (abstractC32855r0 instanceof AbstractC32855r0.d) {
            interfaceC3048a.mo12271u(-885431877);
            if (Intrinsics.m123810e(abstractC32855r0.getId(), "AllFilters")) {
                C62959d c62959d4 = ((AbstractC32855r0.d) abstractC32855r0).getCom.expediagroup.ui.platform.mojo.protocol.model.IconElement.JSON_PROPERTY_ICON java.lang.String();
                String token4 = c62959d4 != null ? c62959d4.getToken() : null;
                if (token4 != null) {
                    numM195972m = C62963h.m195972m(token4, "icon__", interfaceC3048a, 48, 0);
                }
            }
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-885236113);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return numM195972m;
    }

    /* renamed from: o0 */
    public static final boolean m97473o0(AbstractC32855r0 abstractC32855r0) {
        return (abstractC32855r0 instanceof AbstractC32855r0.d) && Intrinsics.m123810e(abstractC32855r0.getId(), "ai_v4_filter_pill");
    }

    /* renamed from: p0 */
    public static final float m97475p0(@NotNull String text, InterfaceC3048a interfaceC3048a, int i14) {
        EGDSButtonSpacingDimens innerSpacing;
        Intrinsics.checkNotNullParameter(text, "text");
        interfaceC3048a.mo12271u(-1248311526);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1248311526, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.measureTextWidth (ShoppingQuickAccessFilterBar.kt:797)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        EnumC82438h enumC82438h = EnumC82438h.f340252f;
        EGDSButtonLabelDimens labelDimens = new AbstractC82441k.Secondary(enumC82438h).getSize().getDimens().getLabelDimens();
        long jM198564a = C63815d.m198564a(labelDimens != null ? labelDimens.getFontSize() : 0, interfaceC3048a, 0);
        float fM223050a = C71327f.m223050a(enumC82438h.getDimens().getIconDimens().getIconSize(), interfaceC3048a, 0);
        Integer iconSpacing = enumC82438h.getDimens().getIconDimens().getIconSpacing();
        float fM223050a2 = C71327f.m223050a(iconSpacing != null ? iconSpacing.intValue() : 0, interfaceC3048a, 0);
        EGDSButtonSpacing spacing = enumC82438h.getDimens().getSpacing();
        float fM223050a3 = C71327f.m223050a((spacing == null || (innerSpacing = spacing.getInnerSpacing()) == null) ? 0 : innerSpacing.getHorizontal(), interfaceC3048a, 0);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(Float.valueOf(interfaceC42755d.mo6758X0(jM198564a)).floatValue());
        textPaint.setTypeface(Typeface.defaultFromStyle(1));
        float f14 = 2;
        float fM134769v = ((C42759h) C41123b.m123971i(C42759h.m134760k(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6766x(textPaint.measureText(text)) + fM223050a) + C42759h.m134762p(fM223050a3 * f14)) + C42759h.m134762p(fM223050a2 * f14))), C42759h.m134760k(C18518c.f60317a.m48127C4(interfaceC3048a, C18518c.f60318b)))).m134769v();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134769v;
    }

    /* renamed from: q0 */
    public static final void m97477q0(InterfaceC3348w interfaceC3348w, int i14, Function1<? super Pair<C21061g, Integer>, Unit> function1) {
        long jMo14050Z = interfaceC3348w.mo14050Z(C21061g.INSTANCE.m61908c());
        function1.invoke(new Pair(C21061g.m61887d(C21062h.m61909a(i14 > 1 ? C21061g.m61896m(jMo14050Z) / 3 : C21061g.m61896m(jMo14050Z), C21061g.m61897n(jMo14050Z))), Integer.valueOf(i14)));
    }

    /* renamed from: r0 */
    public static final ShoppingSearchCriteriaInput m97479r0(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, String str, String str2, AbstractC32873v0 abstractC32873v0, InterfaceC74590v interfaceC74590v) {
        Map mapM123589B;
        List<RangeValueInput> listM146515a = shoppingSearchCriteriaInput.m150481f().m146515a();
        if (listM146515a != null) {
            List<RangeValueInput> list = listM146515a;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(((RangeValueInput) obj).getId(), obj);
            }
            mapM123589B = C41077t.m123589B(linkedHashMap);
        } else {
            mapM123589B = null;
        }
        if (mapM123589B != null) {
            if (!mapM123589B.keySet().contains(str)) {
                mapM123589B = null;
            }
            if (mapM123589B != null) {
                mapM123589B.remove(str);
                if ((abstractC32873v0 instanceof AbstractC32873v0.a ? (AbstractC32873v0.a) abstractC32873v0 : null) != null) {
                    C68042r.m213549l(interfaceC74590v, ((AbstractC32873v0.a) abstractC32873v0).getDeselectAnalytics());
                }
                return ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInput, null, null, null, AbstractC46506w0.INSTANCE.m146519c(CollectionsKt.m123352q1(mapM123589B.values())), null, 23, null);
            }
        }
        return ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInput, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(m97481s0(shoppingSearchCriteriaInput.m150482g(), str, str2, abstractC32873v0, interfaceC74590v)), 15, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* renamed from: s0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<md0.SelectedValueInput> m97481s0(ma.AbstractC46506w0<? extends java.util.List<md0.SelectedValueInput>> r3, java.lang.String r4, java.lang.String r5, kotlin.AbstractC32873v0 r6, tz2.InterfaceC74590v r7) {
        /*
            java.lang.Object r3 = r3.m146515a()
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L3a
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r0 = 10
            int r0 = kotlin.collections.C41064g.m123540y(r3, r0)
            int r0 = kotlin.collections.C41076s.m123583e(r0)
            r1 = 16
            int r0 = kotlin.ranges.C41123b.m123969g(r0, r1)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>(r0)
            java.util.Iterator r3 = r3.iterator()
        L23:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r3.next()
            r2 = r0
            md0.t93 r2 = (md0.SelectedValueInput) r2
            r1.put(r2, r0)
            goto L23
        L34:
            java.util.Map r3 = kotlin.collections.C41077t.m123589B(r1)
            if (r3 != 0) goto L3f
        L3a:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
        L3f:
            md0.t93 r0 = new md0.t93
            r0.<init>(r4, r5)
            java.util.Set r1 = r3.keySet()
            boolean r1 = r1.contains(r0)
            r2 = 0
            if (r1 == 0) goto L9c
            r3.remove(r0)
            java.lang.String r5 = "hotelName"
            boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r5)
            if (r4 == 0) goto L89
            java.util.Set r4 = r3.keySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L64:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L7e
            java.lang.Object r5 = r4.next()
            r0 = r5
            md0.t93 r0 = (md0.SelectedValueInput) r0
            java.lang.String r0 = r0.getId()
            java.lang.String r1 = "hotelId"
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r0, r1)
            if (r0 == 0) goto L64
            goto L7f
        L7e:
            r5 = r2
        L7f:
            md0.t93 r5 = (md0.SelectedValueInput) r5
            if (r5 == 0) goto L89
            java.lang.Object r4 = r3.remove(r5)
            md0.t93 r4 = (md0.SelectedValueInput) r4
        L89:
            boolean r4 = r6 instanceof kotlin.AbstractC32873v0.a
            if (r4 == 0) goto L90
            r2 = r6
            hr2.v0$a r2 = (kotlin.AbstractC32873v0.a) r2
        L90:
            if (r2 == 0) goto Lb6
            hr2.v0$a r6 = (kotlin.AbstractC32873v0.a) r6
            ke.l r4 = r6.getDeselectAnalytics()
            s72.C68042r.m213549l(r7, r4)
            goto Lb6
        L9c:
            md0.t93 r1 = new md0.t93
            r1.<init>(r4, r5)
            r3.put(r0, r1)
            boolean r4 = r6 instanceof kotlin.AbstractC32873v0.a
            if (r4 == 0) goto Lab
            r2 = r6
            hr2.v0$a r2 = (kotlin.AbstractC32873v0.a) r2
        Lab:
            if (r2 == 0) goto Lb6
            hr2.v0$a r6 = (kotlin.AbstractC32873v0.a) r6
            ke.l r4 = r6.getSelectAnalytics()
            s72.C68042r.m213549l(r7, r4)
        Lb6:
            java.util.Collection r3 = r3.values()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r3 = kotlin.collections.CollectionsKt.m123352q1(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32853q3.m97481s0(ma.w0, java.lang.String, java.lang.String, hr2.v0, tz2.v):java.util.List");
    }
}
