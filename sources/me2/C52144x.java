package me2;

import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.material.EnumC2754i3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import cd2.AbstractC7918j1;
import cd2.C7957s1;
import cd2.LodgingCardData;
import cd2.ShoppingJoinListActionsData;
import cd3.AbstractC7990d;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.lodging.C9324R;
import du3.C23268a;
import hb2.C31739k2;
import java.util.List;
import jr3.C37921a;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import kotlin.C20475j;
import kotlin.C20502s;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import me2.C52144x;
import nd3.EGDSToolBarActionItem;
import ne2.C54989a;
import oe2.C57401h;
import oe2.PropertyImage;
import oe2.PropertyVideo;
import oe2.QuickPreviewUiState;
import oe2.SaveTripToastForQuickPreview;
import p214em.ShoppingProductContent;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pe2.C59967a;
import pz2.InterfaceC61717d;
import qe2.C62284a;
import qr2.EnumC62975a;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import ye2.C85324a;

/* compiled from: QuickPreviewContent.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ah\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0095\u0001\u0010\u001c\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t0\u00042\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\t0\u00042\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u009b\u0001\u0010#\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\t0\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b#\u0010$\u001aÕ\u0001\u00104\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(2\b\u0010,\u001a\u0004\u0018\u00010+2\u0012\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0(0-2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000-2\f\u00103\u001a\b\u0012\u0004\u0012\u0002020-2\u0006\u0010\u001f\u001a\u00020\u001e2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\t0\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b4\u00105\u001aa\u0010<\u001a\u00020;2\u0006\u0010%\u001a\u00020\u00152\u0006\u00106\u001a\u00020\f2\b\b\u0002\u00107\u001a\u00020\f2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0003¢\u0006\u0004\b<\u0010=¨\u0006A²\u0006\f\u0010!\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\u000e\u0010>\u001a\u00020&8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010?\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010@\u001a\u00020&8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Loe2/h;", "viewModel", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "Lpz2/d;", "ugcSentimentExperiment", "", "fromPackages", "Lkotlin/Function0;", "onDismiss", "W", "(Landroidx/compose/ui/Modifier;Loe2/h;Lkotlin/jvm/functions/Function1;Lpz2/d;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Law3/s0;", "Loe2/c;", "quickPreviewUiState", "Lcd2/k;", "onSeeFullDetailsClick", "Lcd2/j1$l0;", "onSaveTripItem", "onToastDismissed", "onDismissSheet", "onSaveItemLoading", "C", "(Landroidx/compose/ui/Modifier;Law3/s0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lpz2/d;ZLandroidx/compose/runtime/a;II)V", "Landroidx/compose/material/f2;", "modalBottomSheetState", "lodgingCard", "quickPreviewData", "onDismissRequest", "x", "(Landroidx/compose/material/f2;Landroidx/compose/ui/Modifier;Lcd2/k;Loe2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lpz2/d;ZLandroidx/compose/runtime/a;III)V", "data", "", "searchResultIndex", "", "Lmd0/uz4;", "userSelectedFiltersInput", "", "regionId", "Luz2/d;", "Loe2/a;", "imageListResult", "Lem/x0;", "productHighlights", "Loe2/b;", "videoResult", "I", "(Landroidx/compose/ui/Modifier;Lcd2/k;ILjava/util/List;Ljava/lang/String;Luz2/d;Luz2/d;Luz2/d;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lpz2/d;ZLandroidx/compose/runtime/a;III)V", "isM3Experiment", "showShareAction", "onFavoriteChangedTrigger", "onSocialShareButtonClick", "content", "Lcd3/d;", "e0", "(Lcd2/k;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)Lcd3/d;", "sheetHeight", "showSocialShareSheet", "footerHeight", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: me2.x */
/* loaded from: classes19.dex */
public final class C52144x {

    /* compiled from: QuickPreviewContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewContentKt$DialogContent$1$1$1", m123675f = "QuickPreviewContent.kt", m123676l = {195}, m123677m = "invokeSuspend")
    /* renamed from: me2.x$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f208598d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f208599e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f208599e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f208599e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f208598d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f208599e;
                this.f208598d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QuickPreviewContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewContentKt$DialogContent$3$1$1$1", m123675f = "QuickPreviewContent.kt", m123676l = {232}, m123677m = "invokeSuspend")
    /* renamed from: me2.x$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f208600d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f208601e;

        /* renamed from: f */
        public final /* synthetic */ SaveTripToastForQuickPreview f208602f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f208603g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2749h3 c2749h3, SaveTripToastForQuickPreview saveTripToastForQuickPreview, Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f208601e = c2749h3;
            this.f208602f = saveTripToastForQuickPreview;
            this.f208603g = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f208601e, this.f208602f, this.f208603g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            b bVar;
            Function0<Unit> function0M179280b;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f208600d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.f208601e;
                String message = this.f208602f.getMessage();
                String action = this.f208602f.getAction();
                this.f208600d = 1;
                bVar = this;
                obj = C2749h3.m10859e(c2749h3, message, action, null, bVar, 4, null);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                bVar = this;
            }
            EnumC2754i3 enumC2754i3 = (EnumC2754i3) obj;
            bVar.f208603g.invoke();
            if (enumC2754i3 == EnumC2754i3.ActionPerformed && (function0M179280b = bVar.f208602f.m179280b()) != null) {
                function0M179280b.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"me2/x$c", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: me2.x$c */
    public static final class c implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ Function0 f208604a;

        public c(Function0 function0) {
            this.f208604a = function0;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f208604a.invoke();
        }
    }

    /* compiled from: QuickPreviewContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: me2.x$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f208605d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f208606e;

        /* renamed from: f */
        public final /* synthetic */ LodgingCardData f208607f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7918j1.l0, Unit> f208608g;

        /* renamed from: h */
        public final /* synthetic */ Function1<LodgingCardData, Unit> f208609h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f208610i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Boolean, Unit> f208611j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f208612k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC61717d f208613l;

        /* renamed from: m */
        public final /* synthetic */ boolean f208614m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53426d3<QuickPreviewUiState> f208615n;

        /* JADX WARN: Multi-variable type inference failed */
        public d(C2738f2 c2738f2, Modifier modifier, LodgingCardData lodgingCardData, Function1<? super AbstractC7918j1.l0, Unit> function1, Function1<? super LodgingCardData, Unit> function12, Function0<Unit> function0, Function1<? super Boolean, Unit> function13, Function0<Unit> function02, InterfaceC61717d interfaceC61717d, boolean z14, InterfaceC53426d3<QuickPreviewUiState> interfaceC53426d3) {
            this.f208605d = c2738f2;
            this.f208606e = modifier;
            this.f208607f = lodgingCardData;
            this.f208608g = function1;
            this.f208609h = function12;
            this.f208610i = function0;
            this.f208611j = function13;
            this.f208612k = function02;
            this.f208613l = interfaceC61717d;
            this.f208614m = z14;
            this.f208615n = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m163954a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1310332607, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewContent.<anonymous>.<anonymous> (QuickPreviewContent.kt:141)");
            }
            C52144x.m163951x(this.f208605d, this.f208606e, this.f208607f, C52144x.m163901F(this.f208615n), this.f208608g, this.f208609h, this.f208610i, this.f208611j, this.f208612k, this.f208613l, this.f208614m, interfaceC3048a, C2738f2.f14586e, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m163954a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QuickPreviewContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewContentKt$QuickPreviewContent$4$1$1", m123675f = "QuickPreviewContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: me2.x$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f208616d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f208617e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C20475j c20475j, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f208617e = c20475j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f208617e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f208616d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f208617e.m59708g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"me2/x$f", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: me2.x$f */
    public static final class f implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ Function0 f208618a;

        public f(Function0 function0) {
            this.f208618a = function0;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f208618a.invoke();
        }
    }

    /* compiled from: QuickPreviewContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewContentKt$QuickPreviewContentBottomSheet$10$1", m123675f = "QuickPreviewContent.kt", m123676l = {417}, m123677m = "invokeSuspend")
    /* renamed from: me2.x$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f208619d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f208620e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C3143y c3143y, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f208620e = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f208620e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f208619d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f208619d = 1;
                if (C84143y0.m264760b(1000L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f208620e.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QuickPreviewContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: me2.x$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC61717d f208621d;

        /* renamed from: e */
        public final /* synthetic */ LodgingCardData f208622e;

        /* renamed from: f */
        public final /* synthetic */ int f208623f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC76863d<List<PropertyImage>> f208624g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC76863d<PropertyVideo> f208625h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f208626i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f208627j;

        /* renamed from: k */
        public final /* synthetic */ C2738f2 f208628k;

        /* renamed from: l */
        public final /* synthetic */ AbstractC76863d<ShoppingProductContent> f208629l;

        /* renamed from: m */
        public final /* synthetic */ Function1<AbstractC7918j1.l0, Unit> f208630m;

        /* renamed from: n */
        public final /* synthetic */ Function1<Boolean, Unit> f208631n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC77835d f208632o;

        /* renamed from: p */
        public final /* synthetic */ Ref.ObjectRef<Function0<Unit>> f208633p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53434f1 f208634q;

        /* compiled from: QuickPreviewContent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: me2.x$h$a */
        public static final class a implements Function4<Function0<? extends Unit>, Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Ref.ObjectRef<Function0<Unit>> f208635d;

            public a(Ref.ObjectRef<Function0<Unit>> objectRef) {
                this.f208635d = objectRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: a */
            public final void m163972a(Function0<Unit> triggerChange, Function2<? super InterfaceC3048a, ? super Integer, Unit> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(triggerChange, "triggerChange");
                Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
                if ((i14 & 6) == 0) {
                    i14 |= interfaceC3048a.mo12203Q(triggerChange) ? 4 : 2;
                }
                if ((i14 & 131) == 130 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1789588422, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewContentBottomSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QuickPreviewContent.kt:313)");
                }
                this.f208635d.f160328d = triggerChange;
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
                m163972a(function0, function2, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public h(InterfaceC61717d interfaceC61717d, LodgingCardData lodgingCardData, int i14, AbstractC76863d<? extends List<PropertyImage>> abstractC76863d, AbstractC76863d<PropertyVideo> abstractC76863d2, Function0<Unit> function0, InterfaceC74590v interfaceC74590v, C2738f2 c2738f2, AbstractC76863d<ShoppingProductContent> abstractC76863d3, Function1<? super AbstractC7918j1.l0, Unit> function1, Function1<? super Boolean, Unit> function12, InterfaceC77835d interfaceC77835d, Ref.ObjectRef<Function0<Unit>> objectRef, InterfaceC53434f1 interfaceC53434f1) {
            this.f208621d = interfaceC61717d;
            this.f208622e = lodgingCardData;
            this.f208623f = i14;
            this.f208624g = abstractC76863d;
            this.f208625h = abstractC76863d2;
            this.f208626i = function0;
            this.f208627j = interfaceC74590v;
            this.f208628k = c2738f2;
            this.f208629l = abstractC76863d3;
            this.f208630m = function1;
            this.f208631n = function12;
            this.f208632o = interfaceC77835d;
            this.f208633p = objectRef;
            this.f208634q = interfaceC53434f1;
        }

        /* renamed from: C */
        public static final Unit m163955C(InterfaceC77835d interfaceC77835d, LodgingCardData lodgingCardData, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            interfaceC77835d.publish(new C7957s1("ShoppingJoinListOverlaysContainer_ShowDisclaimer", new ShoppingJoinListActionsData(it, lodgingCardData, true, false)));
            return Unit.f159932a;
        }

        /* renamed from: D */
        public static final Unit m163956D(Function1 function1, Function1 function12, TripsViewData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            function1.invoke(Boolean.FALSE);
            function12.invoke(new AbstractC7918j1.l0(data));
            return Unit.f159932a;
        }

        /* renamed from: E */
        public static final Unit m163957E(Function1 function1) {
            function1.invoke(Boolean.TRUE);
            return Unit.f159932a;
        }

        /* renamed from: F */
        public static final Unit m163958F(Function0 function0, InterfaceC74590v interfaceC74590v, LodgingCardData lodgingCardData, int i14) {
            function0.invoke();
            C85324a.m268121a(interfaceC74590v, lodgingCardData, i14, EnumC62975a.f251221f);
            return Unit.f159932a;
        }

        /* renamed from: G */
        public static final void m163959G(InterfaceC53434f1 interfaceC53434f1, int i14) {
            interfaceC53434f1.setIntValue(i14);
        }

        /* renamed from: v */
        public static final int m163967v(InterfaceC53434f1 interfaceC53434f1) {
            return interfaceC53434f1.getIntValue();
        }

        /* renamed from: w */
        public static final C42765n m163968w(C2738f2 c2738f2, InterfaceC53434f1 interfaceC53434f1, InterfaceC42755d offset) {
            Intrinsics.checkNotNullParameter(offset, "$this$offset");
            return C42765n.m134802b(C42766o.m134819a(0, C62284a.m194032a(c2738f2, C52144x.m163907L(interfaceC53434f1)) + offset.mo6757S0(C42759h.m134762p(128))));
        }

        /* renamed from: x */
        public static final Unit m163969x(InterfaceC53434f1 interfaceC53434f1, InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            m163959G(interfaceC53434f1, C42769r.m134845f(it.mo14052b()));
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m163970y(Function0 function0, LodgingCardData lodgingCardData, InterfaceC74590v interfaceC74590v, int i14, LodgingCardData it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function0.invoke();
            if (lodgingCardData.getMediaSection().getTravelAdsVideoContainer() != null) {
                C85324a.m268121a(interfaceC74590v, lodgingCardData, i14, EnumC62975a.f251222g);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m163971r(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m163971r(InterfaceC3048a interfaceC3048a, int i14) {
            Function1<AbstractC7918j1.l0, Unit> function1;
            Function1<Boolean, Unit> function12;
            int i15;
            InterfaceC53434f1 interfaceC53434f1;
            final Function0<Unit> function0;
            C2738f2 c2738f2;
            final InterfaceC74590v interfaceC74590v;
            InterfaceC53434f1 interfaceC53434f12;
            InterfaceC77835d interfaceC77835d;
            final LodgingCardData lodgingCardData;
            InterfaceC3048a.Companion companion;
            C2024l c2024l;
            InterfaceC61717d interfaceC61717d;
            AbstractC76863d<ShoppingProductContent> abstractC76863d;
            AbstractC76863d<PropertyVideo> abstractC76863d2;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1128152169, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewContentBottomSheet.<anonymous> (QuickPreviewContent.kt:290)");
            }
            interfaceC3048a2.mo12271u(-852629544);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            InterfaceC53434f1 interfaceC53434f13 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048a2.mo12262r();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM7569d = C2043r1.m7569d(companion3, 0.0f, 1, null);
            interfaceC3048a2.mo12271u(-852623521);
            float fM48112A5 = this.f208621d.isControl() ? C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b) : C42759h.m134762p(0);
            interfaceC3048a2.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7569d, 0.0f, fM48112A5, 0.0f, 0.0f, 13, null);
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c interfaceC3070cM12800c = companion4.m12800c();
            LodgingCardData lodgingCardData2 = this.f208622e;
            int i16 = this.f208623f;
            AbstractC76863d<List<PropertyImage>> abstractC76863d3 = this.f208624g;
            AbstractC76863d<PropertyVideo> abstractC76863d4 = this.f208625h;
            Function0<Unit> function02 = this.f208626i;
            InterfaceC74590v interfaceC74590v2 = this.f208627j;
            C2738f2 c2738f22 = this.f208628k;
            AbstractC76863d<ShoppingProductContent> abstractC76863d5 = this.f208629l;
            final Function1<AbstractC7918j1.l0, Unit> function13 = this.f208630m;
            final Function1<Boolean, Unit> function14 = this.f208631n;
            InterfaceC61717d interfaceC61717d2 = this.f208621d;
            InterfaceC77835d interfaceC77835d2 = this.f208632o;
            Ref.ObjectRef<Function0<Unit>> objectRef = this.f208633p;
            InterfaceC53434f1 interfaceC53434f14 = this.f208634q;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12800c, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2024l c2024l2 = C2024l.f10204a;
            TripsSaveItemVM saveTripItem = lodgingCardData2.getMediaSection().getSaveTripItem();
            interfaceC3048a2.mo12271u(1577205664);
            if (saveTripItem == null) {
                c2738f2 = c2738f22;
                interfaceC74590v = interfaceC74590v2;
                interfaceC53434f12 = interfaceC53434f14;
                function1 = function13;
                function12 = function14;
                interfaceC77835d = interfaceC77835d2;
                lodgingCardData = lodgingCardData2;
                i15 = i16;
                interfaceC61717d = interfaceC61717d2;
                companion = companion2;
                interfaceC53434f1 = interfaceC53434f13;
                abstractC76863d = abstractC76863d5;
                c2024l = c2024l2;
                abstractC76863d2 = abstractC76863d4;
                function0 = function02;
            } else {
                interfaceC3048a2.mo12271u(1768692940);
                boolean zMo12268t = interfaceC3048a2.mo12268t(function14) | interfaceC3048a2.mo12268t(function13);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: me2.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C52144x.h.m163956D(function14, function13, (TripsViewData) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                Function1 function15 = (Function1) objMo12199O2;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1768700164);
                boolean zMo12268t2 = interfaceC3048a2.mo12268t(function14);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12268t2 || objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: me2.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C52144x.h.m163957E(function14);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                function1 = function13;
                function12 = function14;
                i15 = i16;
                interfaceC53434f1 = interfaceC53434f13;
                function0 = function02;
                c2738f2 = c2738f22;
                interfaceC74590v = interfaceC74590v2;
                interfaceC53434f12 = interfaceC53434f14;
                interfaceC77835d = interfaceC77835d2;
                lodgingCardData = lodgingCardData2;
                companion = companion2;
                c2024l = c2024l2;
                interfaceC61717d = interfaceC61717d2;
                abstractC76863d = abstractC76863d5;
                abstractC76863d2 = abstractC76863d4;
                C31739k2.m94229R(null, saveTripItem, false, function15, null, null, (Function0) objMo12199O3, C76975c.m241308e(-1789588422, true, new a(objectRef), interfaceC3048a2, 54), interfaceC3048a, (TripsSaveItemVM.f151658p << 3) | 12582912, 53);
                interfaceC3048a2 = interfaceC3048a;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierMo7508d = c2024l.mo7508d(companion3, companion4.m12812o());
            int iM163967v = m163967v(interfaceC53434f1) - C20502s.m59794a(C42759h.m134762p(128), null, interfaceC3048a2, 6, 1);
            String id4 = lodgingCardData.getId();
            interfaceC3048a2.mo12271u(1577239447);
            final int i17 = i15;
            boolean zMo12268t3 = interfaceC3048a2.mo12268t(function0) | interfaceC3048a2.mo12203Q(interfaceC74590v) | interfaceC3048a2.mo12268t(lodgingCardData) | interfaceC3048a2.mo12283y(i17);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (zMo12268t3 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: me2.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C52144x.h.m163958F(function0, interfaceC74590v, lodgingCardData, i17);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            int i18 = AbstractC76863d.f311893d;
            C52108i0.m163808d(modifierMo7508d, id4, i17, abstractC76863d3, abstractC76863d2, iM163967v, (Function0) objMo12199O4, interfaceC3048a2, (i18 << 9) | (i18 << 12), 0);
            interfaceC3048a2.mo12271u(1577255993);
            final C2738f2 c2738f23 = c2738f2;
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(c2738f23);
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                final InterfaceC53434f1 interfaceC53434f15 = interfaceC53434f12;
                objMo12199O5 = new Function1() { // from class: me2.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52144x.h.m163968w(c2738f23, interfaceC53434f15, (InterfaceC42755d) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM7642c = C2066z0.m7642c(companion3, (Function1) objMo12199O5);
            interfaceC3048a2.mo12271u(1577268535);
            Object objMo12199O6 = interfaceC3048a2.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                final InterfaceC53434f1 interfaceC53434f16 = interfaceC53434f1;
                objMo12199O6 = new Function1() { // from class: me2.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52144x.h.m163969x(interfaceC53434f16, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O6);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM7642c, (Function1) objMo12199O6);
            ShoppingProductContent shoppingProductContentMo240752a = abstractC76863d.mo240752a();
            interfaceC3048a2.mo12271u(1577274661);
            boolean zMo12268t4 = interfaceC3048a2.mo12268t(function0) | interfaceC3048a2.mo12268t(lodgingCardData) | interfaceC3048a2.mo12203Q(interfaceC74590v) | interfaceC3048a2.mo12283y(i17);
            Object objMo12199O7 = interfaceC3048a2.mo12199O();
            if (zMo12268t4 || objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function1() { // from class: me2.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52144x.h.m163970y(function0, lodgingCardData, interfaceC74590v, i17, (LodgingCardData) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O7);
            }
            Function1 function16 = (Function1) objMo12199O7;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(1577297927);
            final InterfaceC77835d interfaceC77835d3 = interfaceC77835d;
            boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(interfaceC77835d3) | interfaceC3048a2.mo12268t(lodgingCardData);
            Object objMo12199O8 = interfaceC3048a2.mo12199O();
            if (zMo12203Q2 || objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = new Function1() { // from class: me2.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52144x.h.m163955C(interfaceC77835d3, lodgingCardData, (String) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O8);
            }
            interfaceC3048a2.mo12262r();
            C52115k1.m163833M(modifierM14150a, lodgingCardData, shoppingProductContentMo240752a, function16, function1, function12, interfaceC61717d, false, (Function1) objMo12199O8, interfaceC3048a, ShoppingProductContent.f90462i << 6, 128);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: QuickPreviewContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: me2.x$i */
    public /* synthetic */ class i extends FunctionReferenceImpl implements Function1<AbstractC7918j1.l0, Unit> {
        public i(Object obj) {
            super(1, obj, C57401h.class, "onSaveTripItemResponse", "onSaveTripItemResponse(Lcom/eg/shareduicomponents/lodging/propertyListing/PropertyListInteraction$SaveTripItemResponse;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC7918j1.l0 l0Var) {
            m163973r(l0Var);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m163973r(AbstractC7918j1.l0 p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C57401h) this.receiver).m179260G3(p04);
        }
    }

    /* compiled from: QuickPreviewContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: me2.x$j */
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function0<Unit> {
        public j(Object obj) {
            super(0, obj, C57401h.class, "onTripsToastDismissed", "onTripsToastDismissed()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C57401h) this.receiver).m179261H3();
        }
    }

    /* compiled from: QuickPreviewContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: me2.x$k */
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public k(Object obj) {
            super(1, obj, C57401h.class, "onSaveTripItemLoadingChanged", "onSaveTripItemLoadingChanged(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.f159932a;
        }

        public final void invoke(boolean z14) {
            ((C57401h) this.receiver).m179259F3(z14);
        }
    }

    /* compiled from: QuickPreviewContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: me2.x$l */
    public /* synthetic */ class l {

        /* renamed from: a */
        public static final /* synthetic */ int[] f208636a;

        static {
            int[] iArr = new int[EnumC2743g2.values().length];
            try {
                iArr[EnumC2743g2.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f208636a = iArr;
        }
    }

    /* renamed from: A */
    public static final InterfaceC53418c0 m163896A(QuickPreviewUiState quickPreviewUiState, InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, Function0 function0, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        SaveTripToastForQuickPreview saveTripToast = quickPreviewUiState.getSaveTripToast();
        if (saveTripToast != null) {
            C84086k.m264625d(interfaceC84103o0, null, null, new b(c2749h3, saveTripToast, function0, null), 3, null);
        }
        return new c(function0);
    }

    /* renamed from: B */
    public static final Unit m163897B(C2738f2 c2738f2, Modifier modifier, LodgingCardData lodgingCardData, QuickPreviewUiState quickPreviewUiState, Function1 function1, Function1 function12, Function0 function0, Function1 function13, Function0 function02, InterfaceC61717d interfaceC61717d, boolean z14, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m163951x(c2738f2, modifier, lodgingCardData, quickPreviewUiState, function1, function12, function0, function13, function02, interfaceC61717d, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0128  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m163898C(androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final aw3.InterfaceC5625s0<oe2.QuickPreviewUiState> r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.LodgingCardData, kotlin.Unit> r29, kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1.l0, kotlin.Unit> r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r33, @org.jetbrains.annotations.NotNull final pz2.InterfaceC61717d r34, boolean r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: me2.C52144x.m163898C(androidx.compose.ui.Modifier, aw3.s0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, pz2.d, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m163899D(AbstractC7918j1.l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m163900E() {
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final QuickPreviewUiState m163901F(InterfaceC53426d3<QuickPreviewUiState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: G */
    public static final InterfaceC53418c0 m163902G(C2738f2 c2738f2, Function0 function0, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        if (l.f208636a[c2738f2.m10805e().ordinal()] == 1) {
            function0.invoke();
        }
        return new f(function0);
    }

    /* renamed from: H */
    public static final Unit m163903H(Modifier modifier, InterfaceC5625s0 interfaceC5625s0, Function1 function1, Function1 function12, Function0 function0, Function0 function02, Function1 function13, InterfaceC61717d interfaceC61717d, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m163898C(modifier, interfaceC5625s0, function1, function12, function0, function02, function13, interfaceC61717d, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:262:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0124  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m163904I(androidx.compose.p019ui.Modifier r44, final cd2.LodgingCardData r45, final int r46, java.util.List<md0.UserSelectedFiltersInput> r47, java.lang.String r48, final uz2.AbstractC76863d<? extends java.util.List<oe2.PropertyImage>> r49, final uz2.AbstractC76863d<p214em.ShoppingProductContent> r50, final uz2.AbstractC76863d<oe2.PropertyVideo> r51, final androidx.compose.material.C2738f2 r52, kotlin.jvm.functions.Function0<kotlin.Unit> r53, kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1.l0, kotlin.Unit> r54, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r55, final kotlin.jvm.functions.Function0<kotlin.Unit> r56, final pz2.InterfaceC61717d r57, boolean r58, androidx.compose.runtime.InterfaceC3048a r59, final int r60, final int r61, final int r62) {
        /*
            Method dump skipped, instructions count: 1366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: me2.C52144x.m163904I(androidx.compose.ui.Modifier, cd2.k, int, java.util.List, java.lang.String, uz2.d, uz2.d, uz2.d, androidx.compose.material.f2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, pz2.d, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: J */
    public static final Unit m163905J() {
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m163906K(AbstractC7918j1.l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final int m163907L(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: M */
    public static final void m163908M(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: N */
    public static final boolean m163909N(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: O */
    public static final void m163910O(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: P */
    public static final Unit m163911P(Ref.ObjectRef objectRef) {
        Function0 function0 = (Function0) objectRef.f160328d;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m163912Q(InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        m163910O(interfaceC53449i1, !m163909N(interfaceC53449i1));
        if (m163909N(interfaceC53449i1)) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, "SRP.Preview.Share.Selected", "share button selected", vr0.f205001h.getRawValue(), null, 8, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m163913R(C2738f2 c2738f2, Context context, LodgingCardData lodgingCardData, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C59967a.m187347a(semantics, c2738f2.m10805e());
        C77035t.m241632d0(semantics, C37921a.m113653e(context.getResources().getString(C9324R.string.mosaic_gallery_accessibility)).m113662l("property_name", lodgingCardData.getPropertyName()).m113657b().toString());
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m163914S(InterfaceC53434f1 interfaceC53434f1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        m163908M(interfaceC53434f1, C42769r.m134845f(coordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m163915T() {
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m163916U(InterfaceC53449i1 interfaceC53449i1) {
        m163910O(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m163917V(Modifier modifier, LodgingCardData lodgingCardData, int i14, List list, String str, AbstractC76863d abstractC76863d, AbstractC76863d abstractC76863d2, AbstractC76863d abstractC76863d3, C2738f2 c2738f2, Function0 function0, Function1 function1, Function1 function12, Function0 function02, InterfaceC61717d interfaceC61717d, boolean z14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m163904I(modifier, lodgingCardData, i14, list, str, abstractC76863d, abstractC76863d2, abstractC76863d3, c2738f2, function0, function1, function12, function02, interfaceC61717d, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0147  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m163918W(androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final oe2.C57401h r18, kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r19, @org.jetbrains.annotations.NotNull final pz2.InterfaceC61717d r20, boolean r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: me2.C52144x.m163918W(androidx.compose.ui.Modifier, oe2.h, kotlin.jvm.functions.Function1, pz2.d, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: X */
    public static final Unit m163919X(AbstractC7918j1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m163920Y(C57401h c57401h, Function0 function0) {
        c57401h.m179266u3();
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m163921Z(Modifier modifier, C57401h c57401h, Function1 function1, InterfaceC61717d interfaceC61717d, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m163918W(modifier, c57401h, function1, interfaceC61717d, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m163923a0() {
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m163925b0(Function1 function1, C57401h c57401h, LodgingCardData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC7918j1.g0(it));
        c57401h.m179258E3();
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final AbstractC7990d m163931e0(final LodgingCardData lodgingCardData, boolean z14, boolean z15, final Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(467334105);
        boolean z16 = true;
        boolean z17 = (i15 & 4) != 0 ? true : z15;
        if (C3049b.m12463J()) {
            C3049b.m12472S(467334105, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.getBottomSheetStyle (QuickPreviewContent.kt:430)");
        }
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        if (!z14) {
            AbstractC7990d.d dVar = new AbstractC7990d.d(false, function2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return dVar;
        }
        List listM123516c = C41062e.m123516c();
        if (z17) {
            listM123516c.add(new EGDSToolBarActionItem(null, Integer.valueOf(C18515R.drawable.icon__share), null, null, null, false, function03, 61, null));
        }
        TripsSaveItemVM saveTripItem = lodgingCardData.getMediaSection().getSaveTripItem();
        interfaceC3048a.mo12271u(-1923389813);
        if (saveTripItem != null) {
            final boolean zBooleanValue = saveTripItem.m116839f().getValue().booleanValue();
            Integer numValueOf = Integer.valueOf(zBooleanValue ? C18515R.drawable.icon__favorite : C18515R.drawable.icon__favorite_border);
            String accessibility = zBooleanValue ? saveTripItem.getRemove().getAccessibility() : saveTripItem.getSave().getAccessibility();
            interfaceC3048a.mo12271u(1007452188);
            boolean zMo12274v = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(lodgingCardData)) || (i14 & 6) == 4) | interfaceC3048a.mo12274v(zBooleanValue) | interfaceC3048a.mo12203Q(tracking);
            if ((((i14 & 7168) ^ 3072) <= 2048 || !interfaceC3048a.mo12268t(function0)) && (i14 & 3072) != 2048) {
                z16 = false;
            }
            boolean z18 = zMo12274v | z16;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z18 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: me2.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C52144x.m163933f0(zBooleanValue, tracking, lodgingCardData, function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            listM123516c.add(new EGDSToolBarActionItem(null, numValueOf, null, accessibility, null, false, (Function0) objMo12199O, 53, null));
        }
        interfaceC3048a.mo12262r();
        AbstractC7990d.e eVar = new AbstractC7990d.e("", function02, null, null, C41062e.m123514a(listM123516c), null, false, function2, 44, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eVar;
    }

    /* renamed from: f0 */
    public static final Unit m163933f0(boolean z14, InterfaceC74590v interfaceC74590v, LodgingCardData lodgingCardData, Function0 function0) {
        if (z14) {
            InterfaceC74590v.a.m234668b(interfaceC74590v, C54989a.f217533a.m171152e(lodgingCardData.getId(), ClickstreamConstants.SEARCH_RESULTS_PAGE), null, 2, null);
        } else {
            InterfaceC74590v.a.m234668b(interfaceC74590v, C54989a.f217533a.m171151d(lodgingCardData.getId(), ClickstreamConstants.SEARCH_RESULTS_PAGE), null, 2, null);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:214:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0132  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m163951x(@org.jetbrains.annotations.NotNull final androidx.compose.material.C2738f2 r26, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final cd2.LodgingCardData r28, @org.jetbrains.annotations.NotNull oe2.QuickPreviewUiState r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1.l0, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.LodgingCardData, kotlin.Unit> r31, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r34, pz2.InterfaceC61717d r35, boolean r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 1028
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: me2.C52144x.m163951x(androidx.compose.material.f2, androidx.compose.ui.Modifier, cd2.k, oe2.c, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, pz2.d, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m163952y(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m163953z(Function1 function1, LodgingCardData lodgingCardData) {
        function1.invoke(lodgingCardData);
        return Unit.f159932a;
    }
}
