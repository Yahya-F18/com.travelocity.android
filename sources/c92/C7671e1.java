package c92;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.common.composable.C9039d;
import d92.C21383b;
import du3.C23268a;
import e92.InsuranceTrackingData;
import f92.C26619d;
import f92.ModuleErrorEvent;
import ge.EgdsHeading;
import ge.EgdsParagraph;
import ge.EgdsPlainText;
import ge.EgdsStandardLink;
import ge.EgdsTextWrapper;
import java.util.Iterator;
import java.util.List;
import jm1.C37230g1;
import jm1.InterfaceC37222e1;
import k92.C38978a;
import ke.HttpURI;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import md0.io0;
import md0.um0;
import md0.xx1;
import md3.AbstractC52073a;
import nu.InsurtechIconListItem;
import nu.InsurtechTextList;
import o92.InsurtechUpdateProductSelectionData;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p390ku.InsurtechDialog;
import p390ku.InsurtechResidencyModuleFragment;
import p390ku.InsurtechSection;
import p518pu.InsuranceQuery;
import p607t1.C71326e;
import p92.C59781c;
import pc3.EnumC59867a;
import qq1.C62915c0;
import qq1.C62931l;
import qq1.C62940u;
import qr1.C62963h;
import rz2.C66903q;
import s92.C68096f;
import tc3.AbstractC72106j;
import tc3.EnumC72099c;
import tc3.EnumC72105i;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import vj0.InterfaceC77835d;
import x12.C81455a;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: InsurtechCoverageList.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a_\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0081\u0001\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001aS\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001aY\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a7\u0010%\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00132\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b%\u0010&\u001a'\u0010*\u001a\u0004\u0018\u00010)2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010(\u001a\u00020\u0004¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u0004H\u0003¢\u0006\u0004\b-\u0010.\u001aQ\u00102\u001a\u00020\u000f2\u0006\u00100\u001a\u00020/2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0001¢\u0006\u0004\b2\u00103\u001ak\u00108\u001a\u00020\u000f2\b\b\u0002\u00105\u001a\u0002042\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\b2\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0001¢\u0006\u0004\b8\u00109\u001aY\u0010;\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u001c2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00100\u001a\u00020/2\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0003¢\u0006\u0004\b;\u0010<\u001a9\u0010@\u001a\u0004\u0018\u00010\u000e2\u000e\u00107\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010A\u001a9\u0010B\u001a\u0004\u0018\u00010\u000e2\u000e\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bB\u0010A\u001a3\u0010F\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010?\u001a\u00020>2\n\u0010E\u001a\u00060Cj\u0002`DH\u0002¢\u0006\u0004\bF\u0010G¨\u0006I²\u0006\u0010\u0010H\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lo92/a;", "insurtechUpdateActionData", "Lku/m7;", "insurtechSection", "", "checkoutSessionId", "Lmd0/xx1;", "lineOfBusinessDomain", "", "Lpu/a$g;", "insurtechData", "Lku/o6;", "residencyCard", "Lkotlin/Function1;", "Le92/b;", "", "onLinkClick", "w", "(Lo92/a;Lku/m7;Ljava/lang/String;Lmd0/xx1;Ljava/util/List;Lku/o6;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lku/m7$b;", "elements", "openWebView", "F", "(Ljava/util/List;Lku/o6;Lo92/a;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;Lku/m7;Landroidx/compose/runtime/a;I)V", "Lnu/j3;", "textList", "J", "(Lnu/j3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lmd0/xx1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lge/x7;", "insurtechLink", "H", "(Lge/x7;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;Lku/m7;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ltz2/o;", "experimentProvider", "insurtechElement", "Lp92/c;", "insurtechUpdateProductSelectionViewModel", "D", "(Ltz2/o;Lku/m7$b;Ljava/util/List;Lp92/c;Landroidx/compose/runtime/a;I)V", "dialog", "dialogId", "Lku/h1;", "S", "(Ljava/util/List;Ljava/lang/String;)Lku/h1;", "insurtechContentSectionHeading", "r", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lnu/g0;", "insurtechIconListItem", "showWebView", "m", "(Lnu/g0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lku/m7$a;", "egClickStreamAnalytics", "t", "(Landroidx/compose/ui/Modifier;Lge/x7;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "standardLink", "o", "(Lge/x7;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;Lnu/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lnu/g0$b;", "Ltz2/u;", "telemetryProvider", "P", "(Ljava/util/List;Ljava/lang/String;Lmd0/xx1;Ltz2/u;)Le92/b;", "Q", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "R", "(Ljava/lang/String;Lmd0/xx1;Ltz2/u;Ljava/lang/Exception;)V", "webViewUrl", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c92.e1 */
/* loaded from: classes19.dex */
public final class C7671e1 {

    /* compiled from: InsurtechCoverageList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechCoverageListKt$CoverageListElementLink$1$1$1", m123675f = "InsurtechCoverageList.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: c92.e1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f39410d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechIconListItem f39411e;

        /* renamed from: f */
        public final /* synthetic */ String f39412f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f39413g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f39414h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InsuranceTrackingData, Unit> f39415i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InsurtechIconListItem insurtechIconListItem, String str, xx1 xx1Var, InterfaceC74589u interfaceC74589u, Function1<? super InsuranceTrackingData, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f39411e = insurtechIconListItem;
            this.f39412f = str;
            this.f39413g = xx1Var;
            this.f39414h = interfaceC74589u;
            this.f39415i = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f39411e, this.f39412f, this.f39413g, this.f39414h, this.f39415i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f39410d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f39415i.invoke(C7671e1.m31802P(this.f39411e.m174976b(), this.f39412f, this.f39413g, this.f39414h));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechCoverageList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechCoverageListKt$CoverageListLink$1$1$1", m123675f = "InsurtechCoverageList.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: c92.e1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f39416d;

        /* renamed from: e */
        public final /* synthetic */ List<InsurtechSection.EgClickStreamAnalytic> f39417e;

        /* renamed from: f */
        public final /* synthetic */ String f39418f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f39419g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f39420h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InsuranceTrackingData, Unit> f39421i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<InsurtechSection.EgClickStreamAnalytic> list, String str, xx1 xx1Var, InterfaceC74589u interfaceC74589u, Function1<? super InsuranceTrackingData, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f39417e = list;
            this.f39418f = str;
            this.f39419g = xx1Var;
            this.f39420h = interfaceC74589u;
            this.f39421i = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f39417e, this.f39418f, this.f39419g, this.f39420h, this.f39421i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f39416d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f39421i.invoke(C7671e1.m31803Q(this.f39417e, this.f39418f, this.f39419g, this.f39420h));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechCoverageList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c92.e1$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f39422d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f39423e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC37222e1 f39424f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f39425g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<String> f39426h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, InterfaceC74589u interfaceC74589u, InterfaceC53449i1<String> interfaceC53449i1) {
            super(1, Intrinsics.Kotlin.class, "openWebView", "InsurtechCoverageList$openWebView(Ljava/lang/String;Lcom/eg/android/core/signals/SignalProvider;Lcom/eg/shareduicomponents/checkout/common/NetworkStatusProvider;Lcom/eg/shareduicore/providers/TelemetryProvider;Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f39422d = str;
            this.f39423e = interfaceC77835d;
            this.f39424f = interfaceC37222e1;
            this.f39425g = interfaceC74589u;
            this.f39426h = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C7671e1.m31788B(this.f39422d, this.f39423e, this.f39424f, this.f39425g, this.f39426h, p04);
        }
    }

    /* compiled from: InsurtechCoverageList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c92.e1$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f39427d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeWebView", "InsurtechCoverageList$closeWebView(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f39427d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C7671e1.m31829x(this.f39427d);
        }
    }

    /* renamed from: A */
    public static final void m31787A(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: B */
    public static final void m31788B(String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, InterfaceC74589u interfaceC74589u, final InterfaceC53449i1<String> interfaceC53449i1, final String str2) {
        C9039d.m35723c("onInsuranceLinkSelection", "insurance", str, interfaceC77835d, interfaceC37222e1, interfaceC74589u, new Function0() { // from class: c92.z0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7671e1.m31789C(str2, interfaceC53449i1);
            }
        });
    }

    /* renamed from: C */
    public static final Unit m31789C(String str, InterfaceC53449i1 interfaceC53449i1) {
        m31787A(interfaceC53449i1, str);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31790D(final tz2.AbstractC74583o r25, final p390ku.InsurtechSection.Element r26, final java.util.List<p518pu.InsuranceQuery.Dialog> r27, final p92.C59781c r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7671e1.m31790D(tz2.o, ku.m7$b, java.util.List, p92.c, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: E */
    public static final Unit m31791E(AbstractC74583o abstractC74583o, InsurtechSection.Element element, List list, C59781c c59781c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31790D(abstractC74583o, element, list, c59781c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m31792F(final List<InsurtechSection.Element> list, final InsurtechResidencyModuleFragment insurtechResidencyModuleFragment, final InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, final List<InsuranceQuery.Dialog> list2, final Function1<? super InsuranceTrackingData, Unit> function1, final Function1<? super String, Unit> function12, final String str, final xx1 xx1Var, final InsurtechSection insurtechSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC74583o abstractC74583o;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1038595706);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(insurtechResidencyModuleFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(insurtechUpdateProductSelectionData) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 2048 : 1024;
        }
        Function1<? super InsuranceTrackingData, Unit> function13 = function1;
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function13) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        Function1<? super String, Unit> function14 = function12;
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function14) ? 131072 : 65536;
        }
        String str2 = str;
        if ((1572864 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        xx1 xx1Var2 = xx1Var;
        if ((12582912 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(xx1Var2) ? 8388608 : 4194304;
        }
        InsurtechSection insurtechSection2 = insurtechSection;
        if ((100663296 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(insurtechSection2) ? 67108864 : 33554432;
        }
        if ((38347923 & i16) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1038595706, i16, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechElements (InsurtechCoverageList.kt:138)");
            }
            AbstractC74583o abstractC74583o2 = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            boolean zM116447c = C38978a.m116447c(abstractC74583o2);
            boolean zM116449e = C38978a.m116449e(abstractC74583o2);
            for (InsurtechSection.Element element : list) {
                EgdsStandardLink egdsStandardLink = element.getInsurtechElement().getEgdsStandardLink();
                if (element.getInsurtechElement().getInsurtechTextList() != null) {
                    interfaceC3048aMo12172C.mo12271u(-79162951);
                    i15 = i16;
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    m31796J(element.getInsurtechElement().getInsurtechTextList(), function13, function14, xx1Var2, str2, interfaceC3048a2, ((i16 >> 6) & 57344) | ((i16 >> 9) & 1008) | ((i16 >> 12) & 7168));
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    i15 = i16;
                    if (egdsStandardLink != null && insurtechResidencyModuleFragment != null && !zM116447c) {
                        interfaceC3048aMo12172C.mo12271u(-78711963);
                        m31794H(egdsStandardLink, function12, str, xx1Var, insurtechSection2, function1, interfaceC3048aMo12172C, (65520 & (i15 >> 12)) | (458752 & (i15 << 3)));
                        interfaceC3048aMo12172C.mo12262r();
                    } else if (egdsStandardLink == null || zM116449e || zM116447c) {
                        interfaceC3048aMo12172C.mo12271u(-77863958);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-78247707);
                        m31794H(egdsStandardLink, function12, str, xx1Var, insurtechSection, function1, interfaceC3048aMo12172C, ((i15 >> 12) & 65520) | (458752 & (i15 << 3)));
                        interfaceC3048aMo12172C.mo12262r();
                    }
                }
                C59781c insurtechUpdateProductSelectionViewModel = insurtechUpdateProductSelectionData.getInsurtechUpdateProductSelectionViewModel();
                interfaceC3048aMo12172C.mo12271u(-2083125930);
                if (insurtechUpdateProductSelectionViewModel == null) {
                    abstractC74583o = abstractC74583o2;
                } else {
                    abstractC74583o = abstractC74583o2;
                    m31790D(abstractC74583o, element, list2, insurtechUpdateProductSelectionViewModel, interfaceC3048aMo12172C, AbstractC74583o.$stable | ((i15 >> 3) & 896));
                }
                interfaceC3048aMo12172C.mo12262r();
                function13 = function1;
                function14 = function12;
                str2 = str;
                xx1Var2 = xx1Var;
                insurtechSection2 = insurtechSection;
                abstractC74583o2 = abstractC74583o;
                i16 = i15;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7671e1.m31793G(list, insurtechResidencyModuleFragment, insurtechUpdateProductSelectionData, list2, function1, function12, str, xx1Var, insurtechSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m31793G(List list, InsurtechResidencyModuleFragment insurtechResidencyModuleFragment, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, List list2, Function1 function1, Function1 function12, String str, xx1 xx1Var, InsurtechSection insurtechSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31792F(list, insurtechResidencyModuleFragment, insurtechUpdateProductSelectionData, list2, function1, function12, str, xx1Var, insurtechSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m31794H(final EgdsStandardLink egdsStandardLink, final Function1<? super String, Unit> function1, final String str, final xx1 xx1Var, final InsurtechSection insurtechSection, final Function1<? super InsuranceTrackingData, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(524502351);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStandardLink) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechSection) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(524502351, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechLink (InsurtechCoverageList.kt:217)");
            }
            m31825t(null, egdsStandardLink, function1, str, xx1Var, insurtechSection.m132306a(), function12, interfaceC3048aMo12172C, (i15 << 3) & 3735536, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7671e1.m31795I(egdsStandardLink, function1, str, xx1Var, insurtechSection, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m31795I(EgdsStandardLink egdsStandardLink, Function1 function1, String str, xx1 xx1Var, InsurtechSection insurtechSection, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31794H(egdsStandardLink, function1, str, xx1Var, insurtechSection, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m31796J(final InsurtechTextList insurtechTextList, final Function1<? super InsuranceTrackingData, Unit> function1, final Function1<? super String, Unit> function12, final xx1 xx1Var, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-884286400);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechTextList) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        Function1<? super String, Unit> function13 = function12;
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 256 : 128;
        }
        xx1 xx1Var2 = xx1Var;
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var2) ? 2048 : 1024;
        }
        String str2 = str;
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-884286400, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechTextList (InsurtechCoverageList.kt:195)");
            }
            List<InsurtechTextList.Item> listM175038a = insurtechTextList != null ? insurtechTextList.m175038a() : null;
            if (listM175038a != null) {
                Iterator<T> it = listM175038a.iterator();
                while (it.hasNext()) {
                    InsurtechIconListItem insurtechIconListItem = ((InsurtechTextList.Item) it.next()).getInsurtechIconListItem();
                    interfaceC3048aMo12172C.mo12271u(-1017720243);
                    if (insurtechIconListItem != null) {
                        m31818m(insurtechIconListItem, function13, str2, xx1Var2, function1, interfaceC3048aMo12172C, ((i15 >> 3) & 112) | ((i15 >> 6) & 896) | (i15 & 7168) | ((i15 << 9) & 57344));
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    function13 = function12;
                    xx1Var2 = xx1Var;
                    str2 = str;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7671e1.m31797K(insurtechTextList, function1, function12, xx1Var, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m31797K(InsurtechTextList insurtechTextList, Function1 function1, Function1 function12, xx1 xx1Var, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31796J(insurtechTextList, function1, function12, xx1Var, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final InsuranceTrackingData m31802P(List<InsurtechIconListItem.EgClickStreamAnalytic> list, String str, xx1 xx1Var, InterfaceC74589u interfaceC74589u) {
        InsuranceTrackingData insuranceTrackingDataM62769c = null;
        if (list != null) {
            for (InsurtechIconListItem.EgClickStreamAnalytic egClickStreamAnalytic : list) {
                String eventName = egClickStreamAnalytic.getInsurtechClickstreamAnalyticsData().getEventName();
                String payload = egClickStreamAnalytic.getInsurtechClickstreamAnalyticsData().getPayload();
                if (eventName != null) {
                    try {
                        insuranceTrackingDataM62769c = C21383b.m62769c(eventName, payload);
                    } catch (Exception e14) {
                        m31804R(str, xx1Var, interfaceC74589u, e14);
                    }
                }
            }
        }
        return insuranceTrackingDataM62769c;
    }

    /* renamed from: Q */
    public static final InsuranceTrackingData m31803Q(List<InsurtechSection.EgClickStreamAnalytic> list, String str, xx1 xx1Var, InterfaceC74589u interfaceC74589u) {
        InsuranceTrackingData insuranceTrackingDataM62769c = null;
        if (list != null) {
            for (InsurtechSection.EgClickStreamAnalytic egClickStreamAnalytic : list) {
                String eventName = egClickStreamAnalytic.getInsurtechClickstreamAnalyticsData().getEventName();
                String payload = egClickStreamAnalytic.getInsurtechClickstreamAnalyticsData().getPayload();
                if (eventName != null) {
                    try {
                        insuranceTrackingDataM62769c = C21383b.m62769c(eventName, payload);
                    } catch (Exception e14) {
                        m31804R(str, xx1Var, interfaceC74589u, e14);
                    }
                }
            }
        }
        return insuranceTrackingDataM62769c;
    }

    /* renamed from: R */
    public static final void m31804R(String str, xx1 xx1Var, InterfaceC74589u interfaceC74589u, Exception exc) {
        C26619d.f97075a.m78980b(interfaceC74589u, new ModuleErrorEvent("insurance", null, null, str, xx1Var, null, C41063f.m123527n(), String.valueOf(exc.getMessage()), 0, null, 806, null), exc);
    }

    /* renamed from: S */
    public static final InsurtechDialog m31805S(List<InsuranceQuery.Dialog> list, @NotNull String dialogId) {
        Intrinsics.checkNotNullParameter(dialogId, "dialogId");
        InsurtechDialog insurtechDialog = null;
        if (list != null) {
            for (InsuranceQuery.Dialog dialog : list) {
                if (Intrinsics.m123810e(dialog.getInsurtechDialog().getDialogId(), dialogId)) {
                    insurtechDialog = dialog.getInsurtechDialog();
                }
            }
        }
        return insurtechDialog;
    }

    /* renamed from: m */
    public static final void m31818m(@NotNull final InsurtechIconListItem insurtechIconListItem, @NotNull final Function1<? super String, Unit> showWebView, @NotNull final String str, @NotNull final xx1 xx1Var, @NotNull final Function1<? super InsuranceTrackingData, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        C18518c c18518c;
        Modifier.Companion companion;
        int i17;
        String checkoutSessionId = str;
        xx1 lineOfBusinessDomain = xx1Var;
        Function1<? super InsuranceTrackingData, Unit> onLinkClick = function1;
        Intrinsics.checkNotNullParameter(insurtechIconListItem, "insurtechIconListItem");
        Intrinsics.checkNotNullParameter(showWebView, "showWebView");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1299261723);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechIconListItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(showWebView) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lineOfBusinessDomain) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1299261723, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.CoverageListElement (InsurtechCoverageList.kt:305)");
            }
            AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c2.m48112A5(interfaceC3048aMo12172C, i18));
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "CoverageListElement");
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, companion3.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Icon icon = insurtechIconListItem.getIcon().getIcon();
            Integer numM195972m = C62963h.m195972m(icon.getId(), "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12271u(1990263062);
            if (numM195972m == null) {
                c18518c = c18518c2;
                i16 = i18;
                companion = companion2;
            } else {
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0);
                String description = icon.getDescription();
                i16 = i18;
                c18518c = c18518c2;
                companion = companion2;
                C18470y.m46501b(abstractC31158cM223049c, EnumC59867a.f237976g, C3519q2.m15206a(companion2, "CoverageListElementIcon"), description, null, interfaceC3048aMo12172C, 432, 16);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16)), companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (C38978a.m116449e(abstractC74583o)) {
                interfaceC3048aMo12172C.mo12271u(-1838839355);
                C18465v0.m46468a(insurtechIconListItem.getLabel(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "CoverageListElementText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1838506756);
                C62931l.m195906b(C3519q2.m15206a(companion, "CoverageListElementHeading"), new EgdsHeading(insurtechIconListItem.getLabel(), null), null, um0.f202306m, 0, interfaceC3048aMo12172C, 3078, 20);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12271u(-474934595);
            Iterator<T> it = insurtechIconListItem.m174975a().iterator();
            while (it.hasNext()) {
                EgdsTextWrapper egdsTextWrapper = ((InsurtechIconListItem.Content) it.next()).getEgdsTextWrapper();
                EgdsPlainText egdsPlainText = egdsTextWrapper.getEgdsPlainText();
                EgdsStandardLink egdsStandardLink = egdsTextWrapper.getEgdsStandardLink();
                if (egdsPlainText != null) {
                    interfaceC3048aMo12172C.mo12271u(434606505);
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C62940u.m195924b(C3519q2.m15206a(Modifier.INSTANCE, "CoverageListElementParagraph"), null, true, null, null, 0, new EgdsParagraph(egdsPlainText.getText(), io0.f193082h), interfaceC3048a2, 390, 58);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    interfaceC3048aMo12172C.mo12262r();
                    i17 = i15;
                } else if (egdsStandardLink != null) {
                    interfaceC3048aMo12172C.mo12271u(435118067);
                    i17 = i15;
                    m31820o(egdsStandardLink, showWebView, checkoutSessionId, lineOfBusinessDomain, insurtechIconListItem, onLinkClick, interfaceC3048aMo12172C, (i15 & 8176) | ((i15 << 12) & 57344) | (458752 & (i15 << 3)));
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    i17 = i15;
                    interfaceC3048aMo12172C.mo12271u(435543790);
                    interfaceC3048aMo12172C.mo12262r();
                }
                checkoutSessionId = str;
                lineOfBusinessDomain = xx1Var;
                onLinkClick = function1;
                i15 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7671e1.m31819n(insurtechIconListItem, showWebView, str, xx1Var, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m31819n(InsurtechIconListItem insurtechIconListItem, Function1 function1, String str, xx1 xx1Var, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31818m(insurtechIconListItem, function1, str, xx1Var, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m31820o(final EgdsStandardLink egdsStandardLink, final Function1<? super String, Unit> function1, final String str, final xx1 xx1Var, final InsurtechIconListItem insurtechIconListItem, final Function1<? super InsuranceTrackingData, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        xx1 xx1Var2;
        Function1<? super InsuranceTrackingData, Unit> function13;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(71890905);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStandardLink) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i14 & 3072) == 0) {
            xx1Var2 = xx1Var;
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var2) ? 2048 : 1024;
        } else {
            xx1Var2 = xx1Var;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechIconListItem) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            function13 = function12;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 131072 : 65536;
        } else {
            function13 = function12;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(71890905, i16, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.CoverageListElementLink (InsurtechCoverageList.kt:420)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            interfaceC3048aMo12172C.mo12271u(-1030961853);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(insurtechIconListItem) | ((i16 & 896) == 256) | ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((458752 & i16) == 131072) | interfaceC3048aMo12172C.mo12203Q(egdsStandardLink) | ((i16 & 112) == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                final xx1 xx1Var3 = xx1Var2;
                final Function1<? super InsuranceTrackingData, Unit> function14 = function13;
                Function0 function0 = new Function0() { // from class: c92.t0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7671e1.m31821p(coroutineScope, egdsStandardLink, insurtechIconListItem, str2, xx1Var3, interfaceC74589u, function14, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O2 = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C62915c0.m195844f(egdsStandardLink, (Function0) objMo12199O2, C3519q2.m15206a(Modifier.INSTANCE, "CoverageListElementLink"), 0.0f, null, interfaceC3048a2, (i16 & 14) | 384, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7671e1.m31822q(egdsStandardLink, function1, str, xx1Var, insurtechIconListItem, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m31821p(InterfaceC84103o0 interfaceC84103o0, EgdsStandardLink egdsStandardLink, InsurtechIconListItem insurtechIconListItem, String str, xx1 xx1Var, InterfaceC74589u interfaceC74589u, Function1 function1, Function1 function12) {
        C84086k.m264625d(interfaceC84103o0, C84060e1.m264494a(), null, new a(insurtechIconListItem, str, xx1Var, interfaceC74589u, function1, null), 2, null);
        HttpURI httpURI = egdsStandardLink.getLinkAction().getUiLinkAction().getResource().getUri().getHttpURI();
        String value = httpURI != null ? httpURI.getValue() : null;
        if (value != null) {
            function12.invoke(value);
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m31822q(EgdsStandardLink egdsStandardLink, Function1 function1, String str, xx1 xx1Var, InsurtechIconListItem insurtechIconListItem, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31820o(egdsStandardLink, function1, str, xx1Var, insurtechIconListItem, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m31823r(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        um0 um0Var;
        String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1269412819);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1269412819, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.CoverageListHeading (InsurtechCoverageList.kt:276)");
            }
            if (C81455a.m257923f((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                um0Var = um0.f202305l;
                str2 = "CoverageListHeading Variant";
            } else {
                um0Var = um0.f202304k;
                str2 = "CoverageListHeading";
            }
            C62931l.m195906b(C3519q2.m15206a(Modifier.INSTANCE, str2), new EgdsHeading(str, null), null, um0Var, 0, interfaceC3048aMo12172C, 0, 20);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7671e1.m31824s(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m31824s(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31823r(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m31825t(Modifier modifier, @NotNull final EgdsStandardLink insurtechLink, @NotNull final Function1<? super String, Unit> openWebView, @NotNull final String checkoutSessionId, @NotNull final xx1 lineOfBusinessDomain, final List<InsurtechSection.EgClickStreamAnalytic> list, @NotNull final Function1<? super InsuranceTrackingData, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(insurtechLink, "insurtechLink");
        Intrinsics.checkNotNullParameter(openWebView, "openWebView");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-562237867);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(insurtechLink) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(openWebView) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(lineOfBusinessDomain) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 131072 : 65536;
        }
        if ((i15 & 64) != 0) {
            i16 |= 1572864;
        } else if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-562237867, i16, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.CoverageListLink (InsurtechCoverageList.kt:380)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            AbstractC72106j.d dVar = new AbstractC72106j.d(insurtechLink.getText(), EnumC72105i.f289076g, false, true, C18515R.drawable.icon__open_in_new, null, EnumC72099c.f289050d, 36, null);
            Modifier modifierM15206a = C3519q2.m15206a(modifier4, "InsurtechCoverageListLink");
            interfaceC3048aMo12172C.mo12271u(1508719882);
            boolean zMo12203Q = ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(list) | ((57344 & i16) == 16384) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((3670016 & i16) == 1048576) | interfaceC3048aMo12172C.mo12203Q(insurtechLink) | ((i16 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                Function0 function0 = new Function0() { // from class: c92.w0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7671e1.m31826u(coroutineScope, insurtechLink, list, checkoutSessionId, lineOfBusinessDomain, interfaceC74589u, onLinkClick, openWebView);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O2 = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18409b0.m45711a(dVar, modifierM15206a, (Function0) objMo12199O2, false, interfaceC3048a2, AbstractC72106j.d.f289106l, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7671e1.m31827v(modifier3, insurtechLink, openWebView, checkoutSessionId, lineOfBusinessDomain, list, onLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m31826u(InterfaceC84103o0 interfaceC84103o0, EgdsStandardLink egdsStandardLink, List list, String str, xx1 xx1Var, InterfaceC74589u interfaceC74589u, Function1 function1, Function1 function12) {
        C84086k.m264625d(interfaceC84103o0, C84060e1.m264494a(), null, new b(list, str, xx1Var, interfaceC74589u, function1, null), 2, null);
        HttpURI httpURI = egdsStandardLink.getLinkAction().getUiLinkAction().getResource().getUri().getHttpURI();
        String value = httpURI != null ? httpURI.getValue() : null;
        if (value != null) {
            function12.invoke(value);
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m31827v(Modifier modifier, EgdsStandardLink egdsStandardLink, Function1 function1, String str, xx1 xx1Var, List list, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31825t(modifier, egdsStandardLink, function1, str, xx1Var, list, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m31828w(@NotNull final InsurtechUpdateProductSelectionData insurtechUpdateActionData, @NotNull final InsurtechSection insurtechSection, @NotNull final String checkoutSessionId, @NotNull final xx1 lineOfBusinessDomain, final List<InsuranceQuery.Dialog> list, final InsurtechResidencyModuleFragment insurtechResidencyModuleFragment, @NotNull final Function1<? super InsuranceTrackingData, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14;
        InterfaceC53449i1 interfaceC53449i1;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(insurtechUpdateActionData, "insurtechUpdateActionData");
        Intrinsics.checkNotNullParameter(insurtechSection, "insurtechSection");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(857819470);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechUpdateActionData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechSection) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lineOfBusinessDomain) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechResidencyModuleFragment) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i16 = i15;
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(857819470, i16, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechCoverageList (InsurtechCoverageList.kt:78)");
            }
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            InterfaceC37222e1 interfaceC37222e1 = (InterfaceC37222e1) interfaceC3048aMo12172C.mo12231e(C37230g1.m111383c());
            interfaceC3048aMo12172C.mo12271u(-1035391575);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1035388966);
            C20520z c20520z = new C20520z();
            int i17 = C20520z.f70476c;
            c20520z.m59846d(interfaceC3048aMo12172C, i17);
            interfaceC3048aMo12172C.mo12262r();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i18));
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, c18518c.m48144E5(interfaceC3048aMo12172C, i18), 0.0f, 2, null), "InsurtechCoverageList");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            String heading = insurtechSection.getHeading();
            interfaceC3048aMo12172C.mo12271u(1223471192);
            if (heading == null) {
                z14 = false;
            } else {
                z14 = false;
                m31823r(heading, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<InsurtechSection.Element> listM132307b = insurtechSection.m132307b();
            interfaceC3048aMo12172C.mo12271u(1223484180);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | ((i16 & 896) == 256 ? true : z14) | interfaceC3048aMo12172C.mo12203Q(interfaceC37222e1) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                interfaceC53449i1 = interfaceC53449i12;
                c cVar = new c(checkoutSessionId, interfaceC77835d, interfaceC37222e1, interfaceC74589u, interfaceC53449i1);
                interfaceC3048aMo12172C.mo12187I(cVar);
                objMo12199O2 = cVar;
            } else {
                interfaceC53449i1 = interfaceC53449i12;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i19 = i16 << 12;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            InterfaceC53449i1 interfaceC53449i13 = interfaceC53449i1;
            m31792F(listM132307b, insurtechResidencyModuleFragment, insurtechUpdateActionData, list, onLinkClick, (Function1) ((KFunction) objMo12199O2), checkoutSessionId, lineOfBusinessDomain, insurtechSection, interfaceC3048a2, ((i16 >> 12) & 112) | ((i16 << 6) & 896) | ((i16 >> 3) & 7168) | (57344 & (i16 >> 6)) | (3670016 & i19) | (i19 & 29360128) | ((i16 << 21) & 234881024));
            String strM31830y = m31830y(interfaceC53449i13);
            interfaceC3048a2.mo12271u(1223490707);
            if (strM31830y != null) {
                interfaceC3048a2.mo12271u(1193022996);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new d(interfaceC53449i13);
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                C68096f.m213731o(strM31830y, c20520z, (Function0) ((KFunction) objMo12199O3), interfaceC3048a2, (i17 << 3) | 384);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7671e1.m31831z(insurtechUpdateActionData, insurtechSection, checkoutSessionId, lineOfBusinessDomain, list, insurtechResidencyModuleFragment, onLinkClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final void m31829x(InterfaceC53449i1<String> interfaceC53449i1) {
        m31787A(interfaceC53449i1, null);
    }

    /* renamed from: y */
    public static final String m31830y(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: z */
    public static final Unit m31831z(InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, InsurtechSection insurtechSection, String str, xx1 xx1Var, List list, InsurtechResidencyModuleFragment insurtechResidencyModuleFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31828w(insurtechUpdateProductSelectionData, insurtechSection, str, xx1Var, list, insurtechResidencyModuleFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
