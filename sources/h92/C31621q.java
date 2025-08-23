package h92;

import ad3.EGDSRadioButtonAttributes;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsRadioButton;
import ge.EgdsStandardLink;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k92.C38978a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.FontWeight;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nu.InsurtechClickstreamAnalyticsData;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p390ku.CheckoutInsurtechShoppingModuleSection;
import p390ku.InsurtechBenefitSection;
import p390ku.InsurtechDialog;
import p390ku.InsurtechPriceRadioButton;
import p390ku.InsurtechRadioButton;
import p390ku.InsurtechRadioGroup;
import p390ku.InsurtechRadioGroupWrapper;
import p390ku.InsurtechShoppingRadioButton;
import p390ku.InsurtechShoppingRadioButtonSection;
import p390ku.InsurtechStandardLinkWrapper;
import p390ku.InsurtechTextWrapper;
import p390ku.InsurtechTextWrapperElement;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p92.C59781c;
import rz2.C66903q;
import tz2.AbstractC74583o;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: InsurtechRadioGroupWrapper.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÉ\u0001\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u00112\u001c\b\u0002\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00120\u0018H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001aµ\u0001\u0010\u001e\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u001c\b\u0002\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u00162\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u00112\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00120\u0018H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a¯\u0001\u0010#\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u00112\u001c\b\u0002\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00120\u0018H\u0007¢\u0006\u0004\b#\u0010$\u001a\u0099\u0001\u0010-\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010\"\u001a\u00020!2\u0006\u0010*\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00042\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0'2\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0018H\u0003¢\u0006\u0004\b-\u0010.\u001aW\u00101\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010/2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u001c\b\u0002\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u0016H\u0003¢\u0006\u0004\b1\u00102\u001a{\u00105\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0'2\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u00104\u001a\u0002032\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0018H\u0002¢\u0006\u0004\b5\u00106\u001a3\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006082\u0006\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u00062\u0006\u00107\u001a\u00020\u0006H\u0003¢\u0006\u0004\b9\u0010:\u001a\u001f\u0010<\u001a\b\u0012\u0004\u0012\u00020(0'*\b\u0012\u0004\u0012\u00020;0'H\u0002¢\u0006\u0004\b<\u0010=\u001a\u001d\u0010>\u001a\u0004\u0018\u00010/*\n\u0012\u0004\u0012\u00020;\u0018\u00010'H\u0002¢\u0006\u0004\b>\u0010?\u001a\u0015\u0010@\u001a\u0004\u0018\u00010\u001a*\u00020;H\u0002¢\u0006\u0004\b@\u0010A\u001a\u001f\u0010E\u001a\u00020\u00122\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020BH\u0003¢\u0006\u0004\bE\u0010F\u001a\u0017\u0010G\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\bG\u0010H\u001aS\u0010M\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\u00062\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u00182\b\b\u0002\u0010L\u001a\u00020KH\u0003¢\u0006\u0004\bM\u0010N¨\u0006O²\u0006\u000e\u0010D\u001a\u00020B8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010C\u001a\u00020B8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00107\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lku/e6;", "insurtechRadioGroupWrapper", "", "isRadioGroupLoading", "", "selectedRadioIndex", "isError", "", "errorMessage", "Lku/h1;", "insurtechDialog", "Lp92/c;", "insurtechUpdateProductSelectionViewModel", "Landroidx/compose/foundation/relocation/b;", "bringIntoViewRequester", "Lkotlin/Function3;", "", "handleInsuranceOptIn", "Ljava/util/ArrayList;", "Lnu/r;", "Lkotlin/collections/ArrayList;", "clickStream", "Lkotlin/Function1;", "onIndexChange", "Lge/x7;", "insurtechCoverageLink", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Lku/e6;ZIZLjava/lang/String;Lku/h1;Lp92/c;Landroidx/compose/foundation/relocation/b;Lkotlin/jvm/functions/Function3;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "E", "(ZLjava/lang/String;Lku/e6;ILku/h1;Lp92/c;Landroidx/compose/foundation/relocation/b;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "selectedIndexRadioOne", "Ln0/f1;", "globalSelectedIndex", "t", "(Landroidx/compose/ui/Modifier;Lku/e6;Lku/h1;ILn0/f1;Lp92/c;Lkotlin/jvm/functions/Function3;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "selectedRadioButtonIndex", "selectedIndexRadio", "", "Lad3/a;", "optionList", "radioTwo", "radioOne", "valuesList", "q", "(Landroidx/compose/ui/Modifier;IILjava/util/List;Ln0/f1;ZZLjava/util/List;Lkotlin/jvm/functions/Function3;Lku/e6;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lku/u0;", "insurtechBenefitSection", "o", "(Landroidx/compose/ui/Modifier;Lku/u0;Lku/h1;Lp92/c;Ljava/util/ArrayList;Landroidx/compose/runtime/a;II)V", "Lxv3/o0;", "coroutineScope", "V", "(Ln0/f1;Ljava/util/List;Lkotlin/jvm/functions/Function3;Lku/e6;ZZLxv3/o0;Lkotlin/jvm/functions/Function1;)V", "selectedIndexRadioTwo", "Lkotlin/Pair;", "W", "(Ln0/f1;IILandroidx/compose/runtime/a;I)Lkotlin/Pair;", "Lku/a6$a;", "X", "(Ljava/util/List;)Ljava/util/List;", "Z", "(Ljava/util/List;)Lku/u0;", "Y", "(Lku/a6$a;)Lge/x7;", "Ll2/h;", "boxWidth", "boxHeight", "P", "(FFLandroidx/compose/runtime/a;I)V", "C", "(Lku/e6;Landroidx/compose/runtime/a;I)V", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "onClickRadio", "Lc2/d0;", "fontWeight", "M", "(ILandroidx/compose/ui/Modifier;ILjava/util/List;Lkotlin/jvm/functions/Function1;Lc2/d0;Landroidx/compose/runtime/a;II)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h92.q */
/* loaded from: classes19.dex */
public final class C31621q {

    /* compiled from: InsurtechRadioGroupWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.common.InsurtechRadioGroupWrapperKt$RadioButtonSection$1$1", m123675f = "InsurtechRadioGroupWrapper.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: h92.q$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f118850d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f118851e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53434f1 f118852f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Integer, Unit> function1, InterfaceC53434f1 interfaceC53434f1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f118851e = function1;
            this.f118852f = interfaceC53434f1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f118851e, this.f118852f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f118850d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f118851e.invoke(Boxing.m123672d(this.f118852f.getIntValue()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechRadioGroupWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h92.q$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechRadioGroupWrapper f118853d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechDialog f118854e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53434f1 f118855f;

        /* renamed from: g */
        public final /* synthetic */ C59781c f118856g;

        /* renamed from: h */
        public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f118857h;

        /* renamed from: i */
        public final /* synthetic */ ArrayList<InsurtechClickstreamAnalyticsData> f118858i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Integer, Unit> f118859j;

        /* renamed from: k */
        public final /* synthetic */ Function3<EgdsStandardLink, InterfaceC3048a, Integer, Unit> f118860k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53434f1 f118861l;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InsurtechDialog insurtechDialog, InterfaceC53434f1 interfaceC53434f1, C59781c c59781c, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, ArrayList<InsurtechClickstreamAnalyticsData> arrayList, Function1<? super Integer, Unit> function1, Function3<? super EgdsStandardLink, ? super InterfaceC3048a, ? super Integer, Unit> function32, InterfaceC53434f1 interfaceC53434f12) {
            this.f118853d = insurtechRadioGroupWrapper;
            this.f118854e = insurtechDialog;
            this.f118855f = interfaceC53434f1;
            this.f118856g = c59781c;
            this.f118857h = function3;
            this.f118858i = arrayList;
            this.f118859j = function1;
            this.f118860k = function32;
            this.f118861l = interfaceC53434f12;
        }

        /* renamed from: a */
        public final void m94016a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(paddingValues) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(766825656, i15, -1, "com.eg.shareduicomponents.insurtech.common.RadioButtonSection.<anonymous>.<anonymous> (InsurtechRadioGroupWrapper.kt:205)");
            }
            C31621q.m94009t(C1998d1.m7347j(Modifier.INSTANCE, paddingValues), this.f118853d, this.f118854e, C31621q.m93969F(this.f118861l), this.f118855f, this.f118856g, this.f118857h, this.f118858i, this.f118859j, this.f118860k, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m94016a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechRadioGroupWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h92.q$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechRadioGroupWrapper f118862d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechDialog f118863e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53434f1 f118864f;

        /* renamed from: g */
        public final /* synthetic */ C59781c f118865g;

        /* renamed from: h */
        public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f118866h;

        /* renamed from: i */
        public final /* synthetic */ ArrayList<InsurtechClickstreamAnalyticsData> f118867i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Integer, Unit> f118868j;

        /* renamed from: k */
        public final /* synthetic */ Function3<EgdsStandardLink, InterfaceC3048a, Integer, Unit> f118869k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53434f1 f118870l;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InsurtechDialog insurtechDialog, InterfaceC53434f1 interfaceC53434f1, C59781c c59781c, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, ArrayList<InsurtechClickstreamAnalyticsData> arrayList, Function1<? super Integer, Unit> function1, Function3<? super EgdsStandardLink, ? super InterfaceC3048a, ? super Integer, Unit> function32, InterfaceC53434f1 interfaceC53434f12) {
            this.f118862d = insurtechRadioGroupWrapper;
            this.f118863e = insurtechDialog;
            this.f118864f = interfaceC53434f1;
            this.f118865g = c59781c;
            this.f118866h = function3;
            this.f118867i = arrayList;
            this.f118868j = function1;
            this.f118869k = function32;
            this.f118870l = interfaceC53434f12;
        }

        /* renamed from: a */
        public final void m94017a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(28335121, i14, -1, "com.eg.shareduicomponents.insurtech.common.RadioButtonSection.<anonymous>.<anonymous> (InsurtechRadioGroupWrapper.kt:237)");
            }
            C31621q.m94009t(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b)), this.f118862d, this.f118863e, C31621q.m93969F(this.f118870l), this.f118864f, this.f118865g, this.f118866h, this.f118867i, this.f118868j, this.f118869k, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m94017a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechRadioGroupWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: h92.q$d */
    public static final class d implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSRadioButtonAttributes> f118871d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53434f1 f118872e;

        /* renamed from: f */
        public final /* synthetic */ List<String> f118873f;

        /* renamed from: g */
        public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f118874g;

        /* renamed from: h */
        public final /* synthetic */ InsurtechRadioGroupWrapper f118875h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Integer, Unit> f118876i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53434f1 f118877j;

        /* JADX WARN: Multi-variable type inference failed */
        public d(List<EGDSRadioButtonAttributes> list, InterfaceC53434f1 interfaceC53434f1, List<String> list2, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, Function1<? super Integer, Unit> function1, InterfaceC53434f1 interfaceC53434f12) {
            this.f118871d = list;
            this.f118872e = interfaceC53434f1;
            this.f118873f = list2;
            this.f118874g = function3;
            this.f118875h = insurtechRadioGroupWrapper;
            this.f118876i = function1;
            this.f118877j = interfaceC53434f12;
        }

        /* renamed from: a */
        public final void m94018a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(paddingValues) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(494290029, i15, -1, "com.eg.shareduicomponents.insurtech.common.RadioButtonSection.<anonymous>.<anonymous> (InsurtechRadioGroupWrapper.kt:257)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, paddingValues);
            List<EGDSRadioButtonAttributes> list = this.f118871d;
            InterfaceC53434f1 interfaceC53434f1 = this.f118872e;
            List<String> list2 = this.f118873f;
            Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> function3 = this.f118874g;
            InsurtechRadioGroupWrapper insurtechRadioGroupWrapper = this.f118875h;
            Function1<Integer, Unit> function1 = this.f118876i;
            InterfaceC53434f1 interfaceC53434f12 = this.f118877j;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C31621q.m94006q(C3519q2.m15206a(companion, "InsurtechRadioButtonSectionTwo"), 1, C31621q.m93971H(interfaceC53434f12), list, interfaceC53434f1, true, false, list2, function3, insurtechRadioGroupWrapper, function1, interfaceC3048a, 1769526, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m94018a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechRadioGroupWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.common.InsurtechRadioGroupWrapperKt$handleClickRadio$1", m123675f = "InsurtechRadioGroupWrapper.kt", m123676l = {419}, m123677m = "invokeSuspend")
    /* renamed from: h92.q$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f118878d;

        /* renamed from: e */
        public final /* synthetic */ List<String> f118879e;

        /* renamed from: f */
        public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f118880f;

        /* renamed from: g */
        public final /* synthetic */ InsurtechRadioGroupWrapper f118881g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f118882h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(List<String> list, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC53434f1 interfaceC53434f1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f118879e = list;
            this.f118880f = function3;
            this.f118881g = insurtechRadioGroupWrapper;
            this.f118882h = interfaceC53434f1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f118879e, this.f118880f, this.f118881g, this.f118882h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f118878d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f118878d = 1;
                if (C84143y0.m264760b(300L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            String str = this.f118879e.get(1);
            if (str != null) {
                this.f118880f.invoke(str, this.f118881g, Boxing.m123672d(this.f118882h.getIntValue()));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechRadioGroupWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.common.InsurtechRadioGroupWrapperKt$handleClickRadio$2", m123675f = "InsurtechRadioGroupWrapper.kt", m123676l = {432}, m123677m = "invokeSuspend")
    /* renamed from: h92.q$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f118883d;

        /* renamed from: e */
        public final /* synthetic */ List<String> f118884e;

        /* renamed from: f */
        public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f118885f;

        /* renamed from: g */
        public final /* synthetic */ InsurtechRadioGroupWrapper f118886g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f118887h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(List<String> list, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC53434f1 interfaceC53434f1, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f118884e = list;
            this.f118885f = function3;
            this.f118886g = insurtechRadioGroupWrapper;
            this.f118887h = interfaceC53434f1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f118884e, this.f118885f, this.f118886g, this.f118887h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f118883d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f118883d = 1;
                if (C84143y0.m264760b(300L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            String str = this.f118884e.get(0);
            if (str != null) {
                this.f118885f.invoke(str, this.f118886g, Boxing.m123672d(this.f118887h.getIntValue()));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m93964A(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: B */
    public static final Unit m93965B(InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w boxCoordinates) {
        Intrinsics.checkNotNullParameter(boxCoordinates, "boxCoordinates");
        m94014y(interfaceC53449i1, interfaceC42755d.mo6764w(C42769r.m134845f(boxCoordinates.mo14052b())));
        m93964A(interfaceC53449i12, interfaceC42755d.mo6764w(C42769r.m134846g(boxCoordinates.mo14052b())));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m93966C(final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2051465260);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechRadioGroupWrapper) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2051465260, i15, -1, "com.eg.shareduicomponents.insurtech.common.PriceDetailsSection (InsurtechRadioGroupWrapper.kt:521)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(880681707);
            Iterator<T> it = insurtechRadioGroupWrapper.getInsurtechRadioGroup().getInsurtechRadioGroup().m131693a().iterator();
            while (it.hasNext()) {
                InsurtechShoppingRadioButton insurtechShoppingRadioButton = ((InsurtechRadioGroup.Option) it.next()).getInsurtechRadioButton().getInsurtechShoppingRadioButton();
                InsurtechShoppingRadioButton.Price price = insurtechShoppingRadioButton != null ? insurtechShoppingRadioButton.getPrice() : null;
                interfaceC3048aMo12172C.mo12271u(880685475);
                if (price != null) {
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    Modifier modifierM15206a = C3519q2.m15206a(companion3, "InsurtechPrice");
                    InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
                    C18465v0.m46468a(price.getInsurancePricePresentation().getText(), new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), c2044s.mo7548c(modifierM15206a, companion4.m12807j()), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
                    C18465v0.m46468a(price.getInsurancePricePresentation().getSubstring(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(c2044s.mo7548c(companion3, companion4.m12807j()), "InsurtechPriceMessage"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h92.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31621q.m93967D(insurtechRadioGroupWrapper, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m93967D(InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93966C(insurtechRadioGroupWrapper, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0231 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:256:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0111 A[PHI: r20
  0x0111: PHI (r20v8 int) = (r20v0 int), (r20v3 int), (r20v4 int) binds: [B:97:0x010f, B:104:0x0121, B:103:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0114  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93968E(final boolean r36, java.lang.String r37, final p390ku.InsurtechRadioGroupWrapper r38, final int r39, final p390ku.InsurtechDialog r40, final p92.C59781c r41, final androidx.compose.foundation.relocation.InterfaceC2306b r42, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r43, final kotlin.jvm.functions.Function3<? super java.lang.String, ? super p390ku.InsurtechRadioGroupWrapper, ? super java.lang.Integer, kotlin.Unit> r44, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r45, final kotlin.jvm.functions.Function3<? super ge.EgdsStandardLink, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 1446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h92.C31621q.m93968E(boolean, java.lang.String, ku.e6, int, ku.h1, p92.c, androidx.compose.foundation.relocation.b, java.util.ArrayList, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: F */
    public static final int m93969F(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: G */
    public static final void m93970G(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: H */
    public static final int m93971H(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: I */
    public static final void m93972I(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: J */
    public static final Unit m93973J(InterfaceC53434f1 interfaceC53434f1, List list, Function3 function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC84103o0 interfaceC84103o0, Function1 function1) {
        m93985V(interfaceC53434f1, list, function3, insurtechRadioGroupWrapper, true, false, interfaceC84103o0, function1);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m93974K(InterfaceC53434f1 interfaceC53434f1, List list, Function3 function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC84103o0 interfaceC84103o0, Function1 function1) {
        m93985V(interfaceC53434f1, list, function3, insurtechRadioGroupWrapper, true, false, interfaceC84103o0, function1);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m93975L(boolean z14, String str, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, int i14, InsurtechDialog insurtechDialog, C59781c c59781c, InterfaceC2306b interfaceC2306b, ArrayList arrayList, Function3 function3, Function1 function1, Function3 function32, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m93968E(z14, str, insurtechRadioGroupWrapper, i14, insurtechDialog, c59781c, interfaceC2306b, arrayList, function3, function1, function32, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93976M(final int r17, final androidx.compose.p019ui.Modifier r18, final int r19, final java.util.List<ad3.EGDSRadioButtonAttributes> r20, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r21, kotlin.FontWeight r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h92.C31621q.m93976M(int, androidx.compose.ui.Modifier, int, java.util.List, kotlin.jvm.functions.Function1, c2.d0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final Unit m93977N(Function1 function1, int i14) {
        function1.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m93978O(int i14, Modifier modifier, int i15, List list, Function1 function1, FontWeight fontWeight, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m93976M(i14, modifier, i15, list, function1, fontWeight, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m93979P(final float f14, final float f15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-810904460);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-810904460, i15, -1, "com.eg.shareduicomponents.insurtech.common.RadioGroupScrim (InsurtechRadioGroupWrapper.kt:508)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7589x(C3519q2.m15206a(Modifier.INSTANCE, "RadioGroupScrimComponent"), f14, f15), Color.INSTANCE.m13137g(), null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-1310035602);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: h92.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31621q.m93980Q();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM6778d, false, null, null, (Function0) objMo12199O, 7, null);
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
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h92.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31621q.m93981R(f14, f15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m93980Q() {
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m93981R(float f14, float f15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93979P(f14, f15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final void m93985V(InterfaceC53434f1 interfaceC53434f1, List<String> list, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, boolean z14, boolean z15, InterfaceC84103o0 interfaceC84103o0, Function1<? super Integer, Unit> function1) {
        if (1 != interfaceC53434f1.getIntValue() && z15) {
            interfaceC53434f1.setIntValue(1);
            function1.invoke(1);
            C84086k.m264625d(interfaceC84103o0, null, null, new e(list, function3, insurtechRadioGroupWrapper, interfaceC53434f1, null), 3, null);
        } else {
            if (interfaceC53434f1.getIntValue() == 0 || !z14) {
                return;
            }
            interfaceC53434f1.setIntValue(0);
            function1.invoke(0);
            C84086k.m264625d(interfaceC84103o0, null, null, new f(list, function3, insurtechRadioGroupWrapper, interfaceC53434f1, null), 3, null);
        }
    }

    /* renamed from: W */
    public static final Pair<Integer, Integer> m93986W(InterfaceC53434f1 interfaceC53434f1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        int i17;
        interfaceC3048a.mo12271u(416812286);
        int i18 = -1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(416812286, i16, -1, "com.eg.shareduicomponents.insurtech.common.setIndex (InsurtechRadioGroupWrapper.kt:448)");
        }
        int intValue = interfaceC53434f1.getIntValue();
        if (intValue != -1) {
            i17 = 0;
            if (intValue == 0) {
                i18 = 0;
                i17 = -1;
            }
        } else {
            i17 = -1;
        }
        Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(i18), Integer.valueOf(i17));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair;
    }

    /* renamed from: X */
    public static final List<EGDSRadioButtonAttributes> m93987X(List<InsurtechRadioGroup.Option> list) {
        String label;
        InsurtechPriceRadioButton.Item item;
        EgdsRadioButton egdsRadioButton;
        InsurtechPriceRadioButton.Item item2;
        EgdsRadioButton egdsRadioButton2;
        InsurtechShoppingRadioButton.Item item3;
        EgdsRadioButton egdsRadioButton3;
        InsurtechPriceRadioButton.Item item4;
        EgdsRadioButton egdsRadioButton4;
        InsurtechShoppingRadioButton.Item item5;
        EgdsRadioButton egdsRadioButton5;
        List<InsurtechRadioGroup.Option> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (InsurtechRadioGroup.Option option : list2) {
            InsurtechShoppingRadioButton insurtechShoppingRadioButton = option.getInsurtechRadioButton().getInsurtechShoppingRadioButton();
            String description = null;
            if (insurtechShoppingRadioButton == null || (item5 = insurtechShoppingRadioButton.getItem()) == null || (egdsRadioButton5 = item5.getEgdsRadioButton()) == null || (label = egdsRadioButton5.getLabel()) == null) {
                InsurtechPriceRadioButton insurtechPriceRadioButton = option.getInsurtechRadioButton().getInsurtechPriceRadioButton();
                label = (insurtechPriceRadioButton == null || (item = insurtechPriceRadioButton.getItem()) == null || (egdsRadioButton = item.getEgdsRadioButton()) == null) ? null : egdsRadioButton.getLabel();
                if (label == null) {
                    label = "";
                }
            }
            InsurtechPriceRadioButton insurtechPriceRadioButton2 = option.getInsurtechRadioButton().getInsurtechPriceRadioButton();
            if (insurtechPriceRadioButton2 != null && (item4 = insurtechPriceRadioButton2.getItem()) != null && (egdsRadioButton4 = item4.getEgdsRadioButton()) != null) {
                description = egdsRadioButton4.getDescription();
            }
            String str = description;
            InsurtechShoppingRadioButton insurtechShoppingRadioButton2 = option.getInsurtechRadioButton().getInsurtechShoppingRadioButton();
            boolean disabled = true;
            if (insurtechShoppingRadioButton2 == null || (item3 = insurtechShoppingRadioButton2.getItem()) == null || (egdsRadioButton3 = item3.getEgdsRadioButton()) == null) {
                InsurtechPriceRadioButton insurtechPriceRadioButton3 = option.getInsurtechRadioButton().getInsurtechPriceRadioButton();
                if (insurtechPriceRadioButton3 != null && (item2 = insurtechPriceRadioButton3.getItem()) != null && (egdsRadioButton2 = item2.getEgdsRadioButton()) != null && egdsRadioButton2.getDisabled()) {
                    disabled = false;
                }
            } else {
                disabled = true ^ egdsRadioButton3.getDisabled();
            }
            arrayList.add(new EGDSRadioButtonAttributes(label, (String) null, str, disabled, 2, (DefaultConstructorMarker) null));
        }
        return arrayList;
    }

    /* renamed from: Y */
    public static final EgdsStandardLink m93988Y(InsurtechRadioGroup.Option option) {
        InsurtechShoppingRadioButton.Body body;
        InsurtechShoppingRadioButtonSection insurtechShoppingRadioButtonSection;
        List<InsurtechShoppingRadioButtonSection.Content> listM132820a;
        Object next;
        CheckoutInsurtechShoppingModuleSection checkoutInsurtechShoppingModuleSection;
        InsurtechTextWrapper insurtechTextWrapper;
        InsurtechTextWrapper.Text text;
        InsurtechTextWrapperElement insurtechTextWrapperElement;
        InsurtechStandardLinkWrapper insurtechStandardLinkWrapper;
        InsurtechStandardLinkWrapper.Link link;
        InsurtechShoppingRadioButton insurtechShoppingRadioButton = option.getInsurtechRadioButton().getInsurtechShoppingRadioButton();
        if (insurtechShoppingRadioButton != null && (body = insurtechShoppingRadioButton.getBody()) != null && (insurtechShoppingRadioButtonSection = body.getInsurtechShoppingRadioButtonSection()) != null && (listM132820a = insurtechShoppingRadioButtonSection.m132820a()) != null) {
            Iterator<T> it = listM132820a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((InsurtechShoppingRadioButtonSection.Content) next).getCheckoutInsurtechShoppingModuleSection().getInsurtechTextWrapper() != null) {
                    break;
                }
            }
            InsurtechShoppingRadioButtonSection.Content content = (InsurtechShoppingRadioButtonSection.Content) next;
            if (content != null && (checkoutInsurtechShoppingModuleSection = content.getCheckoutInsurtechShoppingModuleSection()) != null && (insurtechTextWrapper = checkoutInsurtechShoppingModuleSection.getInsurtechTextWrapper()) != null && (text = insurtechTextWrapper.getText()) != null && (insurtechTextWrapperElement = text.getInsurtechTextWrapperElement()) != null && (insurtechStandardLinkWrapper = insurtechTextWrapperElement.getInsurtechStandardLinkWrapper()) != null && (link = insurtechStandardLinkWrapper.getLink()) != null) {
                return link.getEgdsStandardLink();
            }
        }
        return null;
    }

    /* renamed from: Z */
    public static final InsurtechBenefitSection m93989Z(List<InsurtechRadioGroup.Option> list) {
        InsurtechRadioGroup.Option option;
        InsurtechRadioButton insurtechRadioButton;
        InsurtechShoppingRadioButton insurtechShoppingRadioButton;
        InsurtechShoppingRadioButton.Body body;
        InsurtechShoppingRadioButtonSection insurtechShoppingRadioButtonSection;
        List<InsurtechShoppingRadioButtonSection.Content> listM132820a;
        if (list != null && (option = (InsurtechRadioGroup.Option) CollectionsKt.firstOrNull(list)) != null && (insurtechRadioButton = option.getInsurtechRadioButton()) != null && (insurtechShoppingRadioButton = insurtechRadioButton.getInsurtechShoppingRadioButton()) != null && (body = insurtechShoppingRadioButton.getBody()) != null && (insurtechShoppingRadioButtonSection = body.getInsurtechShoppingRadioButtonSection()) != null && (listM132820a = insurtechShoppingRadioButtonSection.m132820a()) != null) {
            Iterator<T> it = listM132820a.iterator();
            while (it.hasNext()) {
                InsurtechBenefitSection insurtechBenefitSection = ((InsurtechShoppingRadioButtonSection.Content) it.next()).getCheckoutInsurtechShoppingModuleSection().getInsurtechBenefitSection();
                if (insurtechBenefitSection != null) {
                    return insurtechBenefitSection;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94004o(androidx.compose.p019ui.Modifier r14, final p390ku.InsurtechBenefitSection r15, final p390ku.InsurtechDialog r16, p92.C59781c r17, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h92.C31621q.m94004o(androidx.compose.ui.Modifier, ku.u0, ku.h1, p92.c, java.util.ArrayList, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m94005p(Modifier modifier, InsurtechBenefitSection insurtechBenefitSection, InsurtechDialog insurtechDialog, C59781c c59781c, ArrayList arrayList, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94004o(modifier, insurtechBenefitSection, insurtechDialog, c59781c, arrayList, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m94006q(final Modifier modifier, final int i14, final int i15, final List<EGDSRadioButtonAttributes> list, final InterfaceC53434f1 interfaceC53434f1, final boolean z14, final boolean z15, final List<String> list2, final Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, final Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, final int i16, final int i17) {
        int i18;
        InterfaceC53434f1 interfaceC53434f12;
        boolean z16;
        int i19;
        int i24;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(16376491);
        if ((i16 & 6) == 0) {
            i18 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i16;
        } else {
            i18 = i16;
        }
        if ((i16 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i15) ? 256 : 128;
        }
        if ((i16 & 3072) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(list) ? 2048 : 1024;
        }
        if ((i16 & 24576) == 0) {
            interfaceC53434f12 = interfaceC53434f1;
            i18 |= interfaceC3048aMo12172C.mo12268t(interfaceC53434f12) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            interfaceC53434f12 = interfaceC53434f1;
        }
        if ((196608 & i16) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        if ((1572864 & i16) == 0) {
            z16 = z15;
            i18 |= interfaceC3048aMo12172C.mo12274v(z16) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            z16 = z15;
        }
        if ((i16 & 12582912) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 8388608 : 4194304;
        }
        if ((i16 & 100663296) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 67108864 : 33554432;
        }
        if ((i16 & 805306368) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(insurtechRadioGroupWrapper) ? 536870912 : 268435456;
        }
        if ((i17 & 6) == 0) {
            i19 = i17 | (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2);
        } else {
            i19 = i17;
        }
        if ((i18 & 306783379) == 306783378 && (i19 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(16376491, i18, i19, "com.eg.shareduicomponents.insurtech.common.InsurtechRadioButton (InsurtechRadioGroupWrapper.kt:358)");
            }
            boolean zM116445a = C38978a.m116445a((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            int i25 = i19;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-1093714543);
            int i26 = i18;
            boolean zMo12203Q = ((57344 & i18) == 16384) | interfaceC3048aMo12172C.mo12203Q(list2) | ((i26 & 234881024) == 67108864) | interfaceC3048aMo12172C.mo12203Q(insurtechRadioGroupWrapper) | ((i26 & 3670016) == 1048576) | ((i26 & 458752) == 131072) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i25 & 14) == 4);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                final InterfaceC53434f1 interfaceC53434f13 = interfaceC53434f12;
                final boolean z17 = z16;
                i24 = i26;
                Function1 function12 = new Function1() { // from class: h92.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31621q.m94007r(interfaceC53434f13, list2, function3, insurtechRadioGroupWrapper, z17, z14, coroutineScope, function1, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function12);
                objMo12199O2 = function12;
            } else {
                i24 = i26;
            }
            Function1 function13 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            m93976M(i14, modifier, i15, list, function13, (zM116445a && z14) ? FontWeight.INSTANCE.m31078d() : FontWeight.INSTANCE.m31075a(), interfaceC3048a2, ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | (i24 & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h92.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31621q.m94008s(modifier, i14, i15, list, interfaceC53434f1, z14, z15, list2, function3, insurtechRadioGroupWrapper, function1, i16, i17, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m94007r(InterfaceC53434f1 interfaceC53434f1, List list, Function3 function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, boolean z14, boolean z15, InterfaceC84103o0 interfaceC84103o0, Function1 function1, int i14) {
        m93985V(interfaceC53434f1, list, function3, insurtechRadioGroupWrapper, z14, z15, interfaceC84103o0, function1);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m94008s(Modifier modifier, int i14, int i15, List list, InterfaceC53434f1 interfaceC53434f1, boolean z14, boolean z15, List list2, Function3 function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, Function1 function1, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m94006q(modifier, i14, i15, list, interfaceC53434f1, z14, z15, list2, function3, insurtechRadioGroupWrapper, function1, interfaceC3048a, C53512x1.m167679a(i16 | 1), C53512x1.m167679a(i17));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012b  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94009t(androidx.compose.p019ui.Modifier r36, @org.jetbrains.annotations.NotNull final p390ku.InsurtechRadioGroupWrapper r37, p390ku.InsurtechDialog r38, final int r39, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53434f1 r40, p92.C59781c r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.String, ? super p390ku.InsurtechRadioGroupWrapper, ? super java.lang.Integer, kotlin.Unit> r42, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r43, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r44, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super ge.EgdsStandardLink, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 1079
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h92.C31621q.m94009t(androidx.compose.ui.Modifier, ku.e6, ku.h1, int, n0.f1, p92.c, kotlin.jvm.functions.Function3, java.util.ArrayList, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m94010u(Modifier modifier, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InsurtechDialog insurtechDialog, int i14, InterfaceC53434f1 interfaceC53434f1, C59781c c59781c, Function3 function3, ArrayList arrayList, Function1 function1, Function3 function32, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m94009t(modifier, insurtechRadioGroupWrapper, insurtechDialog, i14, interfaceC53434f1, c59781c, function3, arrayList, function1, function32, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0140  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94011v(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final p390ku.InsurtechRadioGroupWrapper r29, final boolean r30, final int r31, final boolean r32, java.lang.String r33, p390ku.InsurtechDialog r34, p92.C59781c r35, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.relocation.InterfaceC2306b r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.String, ? super p390ku.InsurtechRadioGroupWrapper, ? super java.lang.Integer, kotlin.Unit> r37, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super ge.EgdsStandardLink, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h92.C31621q.m94011v(androidx.compose.ui.Modifier, ku.e6, boolean, int, boolean, java.lang.String, ku.h1, p92.c, androidx.compose.foundation.relocation.b, kotlin.jvm.functions.Function3, java.util.ArrayList, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: w */
    public static final float m94012w(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: x */
    public static final Unit m94013x(Modifier modifier, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, boolean z14, int i14, boolean z15, String str, InsurtechDialog insurtechDialog, C59781c c59781c, InterfaceC2306b interfaceC2306b, Function3 function3, ArrayList arrayList, Function1 function1, Function3 function32, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m94011v(modifier, insurtechRadioGroupWrapper, z14, i14, z15, str, insurtechDialog, c59781c, interfaceC2306b, function3, arrayList, function1, function32, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m94014y(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: z */
    public static final float m94015z(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }
}
