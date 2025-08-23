package sl2;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bb3.C6305f;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kd3.AbstractC40124b;
import kd3.EGDSTab;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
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
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ProductIdentifierInput;
import md0.vr0;
import md0.xa3;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingActionTrigger;
import p214em.ShoppingButton;
import p214em.ShoppingProductContentSection;
import p214em.ShoppingProductContentSectionAction;
import p214em.ShoppingProductContentSectionGroup;
import p214em.ShoppingProductContentSectionGroupContainer;
import p214em.ShoppingProductContentSectionGroupContent;
import p214em.ShoppingProductContentSheetTabsContent;
import p214em.ShoppingProductHeader;
import p497oy.ShoppingLink;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextLayoutResult;
import p825zx.ShoppingScrollsToView;
import ql2.C62638s;
import qr1.C62959d;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68042r;
import sl2.AbstractC69301z;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import vm2.C78061o;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yn2.C85786j;
import zl2.C87985c;

/* compiled from: ShoppingProductContentSection.kt */
@Metadata(m122959d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001aA\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a!\u0010\u001d\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a5\u0010$\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b$\u0010%\u001a%\u0010*\u001a\u00020\n2\u0006\u0010'\u001a\u00020&2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020 0(H\u0003¢\u0006\u0004\b*\u0010+\u001a-\u00101\u001a\u00020\n2\u0006\u0010,\u001a\u00020&2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\b\b\u0002\u00100\u001a\u00020/H\u0001¢\u0006\u0004\b1\u00102\u001a\u0019\u00104\u001a\u00020\n2\b\u00103\u001a\u0004\u0018\u00010&H\u0003¢\u0006\u0004\b4\u00105\u001a\u008d\u0001\u0010=\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u00107\u001a\u0004\u0018\u0001062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u00108\u001a\u00020\u00172\b\b\u0002\u00109\u001a\u00020/2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\u0014\b\u0002\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020&0:2\b\b\u0002\u0010<\u001a\u00020\u00172\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b=\u0010>\u001a;\u0010A\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010@\u001a\u0004\u0018\u00010?2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\u0019\u001a\u00020\u0017H\u0007¢\u0006\u0004\bA\u0010B\u001a#\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u00102\f\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u0010H\u0002¢\u0006\u0004\bF\u0010G\u001a#\u0010J\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010I\u001a\u0004\u0018\u00010HH\u0001¢\u0006\u0004\bJ\u0010K\u001a\u001b\u0010P\u001a\u00020O*\u00020L2\u0006\u0010N\u001a\u00020MH\u0000¢\u0006\u0004\bP\u0010Q\u001a\u001b\u0010V\u001a\u00020U*\u00020R2\u0006\u0010T\u001a\u00020SH\u0001¢\u0006\u0004\bV\u0010W¨\u0006Y²\u0006\u000e\u0010X\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00109\u001a\u00020/8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lem/y1;", "data", "Lmd0/jx2;", "productIdentifierInput", "Lyn2/j;", "shoppingViewModel", "Lkotlin/Function1;", "Lsl2/z;", "", "interaction", "L", "(Landroidx/compose/ui/Modifier;Lem/y1;Lmd0/jx2;Lyn2/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lem/z1;", "dialogContentData", "", "Lem/y1$a;", "contents", "Y", "(Lem/z1;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lem/c2;", "contentData", "", "isDialogContent", "isNativePLVCEnabled", "R", "(Landroidx/compose/ui/Modifier;Lem/c2;Ljava/util/List;ZZLandroidx/compose/runtime/a;II)V", "Lem/l0;", "A", "(Landroidx/compose/ui/Modifier;Lem/l0;Landroidx/compose/runtime/a;II)V", "Lem/b3;", "Lmd3/e;", "headerStyle", "Landroidx/compose/ui/c$c;", "verticalAlignment", "a0", "(Landroidx/compose/ui/Modifier;Lem/b3;Lmd3/e;Landroidx/compose/ui/c$c;Landroidx/compose/runtime/a;II)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "Ln0/i1;", "headerTextStyle", "n0", "(Ljava/lang/String;Ln0/i1;Landroidx/compose/runtime/a;I)V", "subText", "Loy/ce;", "link", "", "maxLines", "g0", "(Ljava/lang/String;Loy/ce;ILandroidx/compose/runtime/a;II)V", "additionalText", "e0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lem/t1;", "sectionData", "hasTabsContent", "selectedTabIndex", "Lkotlin/Pair;", "ugcState", "alternateIconRequired", "D", "(Landroidx/compose/ui/Modifier;Lem/t1;Lmd0/jx2;ZIZZLkotlin/Pair;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lem/r2;", "sectionTabData", "T", "(Landroidx/compose/ui/Modifier;Lem/r2;Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "Lem/r2$c;", "tabs", "Lkd3/a;", "p0", "(Ljava/util/List;)Ljava/util/List;", "Lem/t1$a;", "actionData", "G", "(Landroidx/compose/ui/Modifier;Lem/t1$a;Landroidx/compose/runtime/a;II)V", "Lmd0/xa3;", "Lxb3/h;", "size", "Lxb3/k;", "r0", "(Lmd0/xa3;Lxb3/h;)Lxb3/k;", "Lke/n;", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lke/l;", "q0", "(Lke/n;Lmd0/vr0;)Lke/l;", "showLink", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sl2.v1 */
/* loaded from: classes2.dex */
public final class C69291v1 {

    /* compiled from: ShoppingProductContentSection.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.common.ShoppingProductContentSectionKt$ShoppingProductContentSection$2$1$1", m123675f = "ShoppingProductContentSection.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sl2.v1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f277708d;

        /* renamed from: e */
        public final /* synthetic */ ShoppingProductContentSection f277709e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f277710f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ShoppingProductContentSection shoppingProductContentSection, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f277709e = shoppingProductContentSection;
            this.f277710f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f277709e, this.f277710f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f277708d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ShoppingProductContentSection.ImpressionAnalytics impressionAnalytics = this.f277709e.getImpressionAnalytics();
            if (impressionAnalytics != null) {
                C68042r.m213549l(this.f277710f, C69291v1.m216486q0(impressionAnalytics.getClientSideImpressionEventAnalytics(), vr0.f205001h));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sl2.v1$b */
    public static final class b implements Function1<C87985c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C62638s f277711d;

        public b(C62638s c62638s) {
            this.f277711d = c62638s;
        }

        /* renamed from: a */
        public final void m216497a(C87985c signal) {
            Intrinsics.checkNotNullParameter(signal, "signal");
            this.f277711d.m194942a(signal.getActionId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C87985c c87985c) {
            m216497a(c87985c);
            return Unit.f159932a;
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: sl2.v1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f277712d;

        /* renamed from: e */
        public /* synthetic */ Object f277713e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f277714f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f277715g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f277716h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f277717i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f277714f = interfaceC77835d;
            this.f277715g = coroutineContext;
            this.f277716h = function1;
            this.f277717i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f277714f, this.f277715g, this.f277716h, this.f277717i, continuation);
            cVar.f277713e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f277712d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f277713e;
            this.f277714f.subscribe(Reflection.m123839c(C87985c.class), interfaceC84103o0, this.f277715g, this.f277716h, this.f277717i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingProductContentSection.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.common.ShoppingProductContentSectionKt$ShoppingProductContentSectionTab$2$1$1$1", m123675f = "ShoppingProductContentSection.kt", m123676l = {498}, m123677m = "invokeSuspend")
    /* renamed from: sl2.v1$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f277718d;

        /* renamed from: e */
        public final /* synthetic */ ScrollState f277719e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f277720f;

        /* renamed from: g */
        public final /* synthetic */ List<ShoppingProductContentSheetTabsContent.Tab> f277721g;

        /* renamed from: h */
        public final /* synthetic */ int f277722h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ScrollState scrollState, InterfaceC74590v interfaceC74590v, List<ShoppingProductContentSheetTabsContent.Tab> list, int i14, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f277719e = scrollState;
            this.f277720f = interfaceC74590v;
            this.f277721g = list;
            this.f277722h = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f277719e, this.f277720f, this.f277721g, this.f277722h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            d dVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f277718d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ScrollState scrollState = this.f277719e;
                this.f277718d = 1;
                dVar = this;
                if (ScrollState.m6674g(scrollState, 0, null, dVar, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                dVar = this;
            }
            C68042r.m213549l(dVar.f277720f, dVar.f277721g.get(dVar.f277722h).getProductShoppingTab().getClickAnalytics().getClientSideAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingProductContentSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sl2.v1$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f277723a;

        static {
            int[] iArr = new int[xa3.values().length];
            try {
                iArr[xa3.f206000g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xa3.f206001h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[xa3.f206002i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f277723a = iArr;
        }
    }

    /* renamed from: A */
    public static final void m216427A(Modifier modifier, @NotNull final ShoppingButton data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-307534366);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-307534366, i16, -1, "com.eg.shareduicomponents.product.common.ShoppingButton (ShoppingProductContentSection.kt:245)");
            }
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            String primary = data.getPrimary();
            if (primary == null) {
                primary = "";
            }
            String str = primary;
            int i18 = i16;
            Modifier modifier4 = modifier3;
            AbstractC82441k.b bVar = AbstractC82441k.b.f340271b;
            interfaceC3048aMo12172C.mo12271u(-1782357152);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sl2.c1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69291v1.m216428B(data, interfaceC77835d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(bVar, (Function0) objMo12199O, modifier4, null, str, null, false, false, false, null, interfaceC3048aMo12172C, ((i18 << 6) & 896) | 6, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sl2.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69291v1.m216429C(modifier2, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m216428B(ShoppingButton shoppingButton, InterfaceC77835d interfaceC77835d) {
        ShoppingButton.Action action;
        ShoppingActionTrigger shoppingActionTrigger;
        String actionId;
        List<ShoppingButton.Action> listM74597b = shoppingButton.m74597b();
        if (listM74597b != null && (action = (ShoppingButton.Action) CollectionsKt.firstOrNull(listM74597b)) != null && (shoppingActionTrigger = action.getShoppingActionTrigger()) != null && (actionId = shoppingActionTrigger.getActionId()) != null) {
            interfaceC77835d.publish(new C87985c(actionId));
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m216429C(Modifier modifier, ShoppingButton shoppingButton, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216427A(modifier, shoppingButton, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fa  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216430D(androidx.compose.p019ui.Modifier r25, final p214em.ShoppingProductContentSection r26, md0.ProductIdentifierInput r27, boolean r28, int r29, boolean r30, boolean r31, kotlin.Pair<java.lang.Boolean, java.lang.String> r32, boolean r33, kotlin.jvm.functions.Function1<? super sl2.AbstractC69301z, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 909
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl2.C69291v1.m216430D(androidx.compose.ui.Modifier, em.t1, md0.jx2, boolean, int, boolean, boolean, kotlin.Pair, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final Unit m216431E(AbstractC69301z it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m216432F(Modifier modifier, ShoppingProductContentSection shoppingProductContentSection, ProductIdentifierInput productIdentifierInput, boolean z14, int i14, boolean z15, boolean z16, Pair pair, boolean z17, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m216430D(modifier, shoppingProductContentSection, productIdentifierInput, z14, i14, z15, z16, pair, z17, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m216433G(Modifier modifier, final ShoppingProductContentSection.Action action, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        Modifier modifier3;
        final InterfaceC77835d interfaceC77835d;
        final ShoppingLink shoppingLink;
        Icon icon;
        ShoppingProductContentSectionAction shoppingProductContentSectionAction;
        ShoppingProductContentSectionAction.OnShoppingButton onShoppingButton;
        ShoppingProductContentSectionAction shoppingProductContentSectionAction2;
        ShoppingProductContentSectionAction.OnShoppingLink onShoppingLink;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1835755409);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1835755409, i16, -1, "com.eg.shareduicomponents.product.common.ShoppingProductContentSectionAction (ShoppingProductContentSection.kt:535)");
            }
            ShoppingLink shoppingLink2 = (action == null || (shoppingProductContentSectionAction2 = action.getShoppingProductContentSectionAction()) == null || (onShoppingLink = shoppingProductContentSectionAction2.getOnShoppingLink()) == null) ? null : onShoppingLink.getShoppingLink();
            final ShoppingButton shoppingButton = (action == null || (shoppingProductContentSectionAction = action.getShoppingProductContentSectionAction()) == null || (onShoppingButton = shoppingProductContentSectionAction.getOnShoppingButton()) == null) ? null : onShoppingButton.getShoppingButton();
            final InterfaceC77835d interfaceC77835d2 = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(-358657325);
            if (shoppingButton == null) {
                modifier3 = modifier4;
                shoppingLink = shoppingLink2;
                interfaceC77835d = interfaceC77835d2;
            } else {
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(C2043r1.m7573h(modifier4, 0.0f, 1, null), "productAmenitiesSeeAllButton"), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(834139225);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(shoppingButton);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sl2.f1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C69291v1.m216434H(shoppingButton, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(modifierM7352o, (Function1) objMo12199O);
                String primary = shoppingButton.getPrimary();
                if (primary == null) {
                    primary = "";
                }
                AbstractC82441k abstractC82441kM216488r0 = m216488r0(shoppingButton.getButtonType(), EnumC82438h.f340253g);
                interfaceC3048aMo12172C.mo12271u(834150579);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d2) | interfaceC3048aMo12172C.mo12203Q(shoppingButton);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: sl2.h1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69291v1.m216435I(interfaceC77835d2, shoppingButton);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier3 = modifier4;
                interfaceC77835d = interfaceC77835d2;
                shoppingLink = shoppingLink2;
                EGDSButtonKt.m45618g(abstractC82441kM216488r0, (Function0) objMo12199O2, modifierM241495c, null, primary, null, false, false, false, null, interfaceC3048aMo12172C, 0, 1000);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (shoppingLink != null) {
                Modifier modifierM7352o2 = C1998d1.m7352o(modifier3, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                String text = shoppingLink.getText();
                ShoppingLink.TrailingIcon trailingIcon = shoppingLink.getTrailingIcon();
                C62959d c62959dM195969j = (trailingIcon == null || (icon = trailingIcon.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 3, null);
                interfaceC3048aMo12172C.mo12271u(834162799);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(shoppingLink);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: sl2.i1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69291v1.m216436J(interfaceC77835d, shoppingLink);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C69295x.m216505h(modifierM7352o2, text, c62959dM195969j, false, (Function0) objMo12199O3, interfaceC3048aMo12172C, C62959d.f251130g << 6, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sl2.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69291v1.m216437K(modifier2, action, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m216434H(ShoppingButton shoppingButton, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = shoppingButton.getAccessibility();
        if (accessibility == null && (accessibility = shoppingButton.getPrimary()) == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m216435I(InterfaceC77835d interfaceC77835d, ShoppingButton shoppingButton) {
        interfaceC77835d.publish(new C87985c(C78061o.m245245E(shoppingButton)));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m216436J(InterfaceC77835d interfaceC77835d, ShoppingLink shoppingLink) {
        interfaceC77835d.publish(new C87985c(shoppingLink.getActionId()));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m216437K(Modifier modifier, ShoppingProductContentSection.Action action, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216433G(modifier, action, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0116  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216438L(androidx.compose.p019ui.Modifier r26, @org.jetbrains.annotations.NotNull final p214em.ShoppingProductContentSectionGroup r27, md0.ProductIdentifierInput r28, @org.jetbrains.annotations.NotNull final yn2.C85786j r29, kotlin.jvm.functions.Function1<? super sl2.AbstractC69301z, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 857
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl2.C69291v1.m216438L(androidx.compose.ui.Modifier, em.y1, md0.jx2, yn2.j, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m216439M(AbstractC69301z it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m216440N(Modifier modifier, ShoppingProductContentSectionGroup shoppingProductContentSectionGroup, ProductIdentifierInput productIdentifierInput, C85786j c85786j, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216438L(modifier, shoppingProductContentSectionGroup, productIdentifierInput, c85786j, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m216441O(Function1 function1, String str) {
        function1.invoke(new AbstractC69301z.OnActionInvoked(str));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m216442P(Function1 function1, ShoppingScrollsToView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC69301z.OnShoppingScrollsToViewInvoked(it));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m216443Q(Modifier modifier, ShoppingProductContentSectionGroup shoppingProductContentSectionGroup, ProductIdentifierInput productIdentifierInput, C85786j c85786j, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216438L(modifier, shoppingProductContentSectionGroup, productIdentifierInput, c85786j, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216444R(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final p214em.ShoppingProductContentSectionGroupContent r21, final java.util.List<p214em.ShoppingProductContentSectionGroup.Content> r22, boolean r23, final boolean r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl2.C69291v1.m216444R(androidx.compose.ui.Modifier, em.c2, java.util.List, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: S */
    public static final Unit m216445S(Modifier modifier, ShoppingProductContentSectionGroupContent shoppingProductContentSectionGroupContent, List list, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216444R(modifier, shoppingProductContentSectionGroupContent, list, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m216446T(Modifier modifier, final ShoppingProductContentSheetTabsContent shoppingProductContentSheetTabsContent, final List<ShoppingProductContentSectionGroup.Content> list, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Modifier modifierM7349l;
        List<ShoppingProductContentSheetTabsContent.Tab> list2;
        InterfaceC3048a interfaceC3048a2;
        ShoppingProductContentSheetTabsContent.Body body;
        ShoppingProductContentSheetTabsContent.OnShoppingTabs onShoppingTabs;
        List<ShoppingProductContentSheetTabsContent.Tab> listM74684c;
        ShoppingProductContentSheetTabsContent.Body body2;
        ShoppingProductContentSheetTabsContent.OnShoppingTabs onShoppingTabs2;
        List<ShoppingProductContentSheetTabsContent.Tab> listM74684c2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1879495310);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(shoppingProductContentSheetTabsContent) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            int i18 = -1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1879495310, i16, -1, "com.eg.shareduicomponents.product.common.ShoppingProductContentSectionTab (ShoppingProductContentSection.kt:465)");
            }
            interfaceC3048aMo12172C.mo12271u(-565810283);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                if (shoppingProductContentSheetTabsContent == null || (body2 = shoppingProductContentSheetTabsContent.getBody()) == null || (onShoppingTabs2 = body2.getOnShoppingTabs()) == null || (listM74684c2 = onShoppingTabs2.m74684c()) == null) {
                    i18 = 0;
                } else {
                    Iterator<ShoppingProductContentSheetTabsContent.Tab> it = listM74684c2.iterator();
                    int i19 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (Intrinsics.m123810e(shoppingProductContentSheetTabsContent.getBody().getOnShoppingTabs().getSelectedTabId(), it.next().getProductShoppingTab().getTabId())) {
                            i18 = i19;
                            break;
                        }
                        i19++;
                    }
                }
                objMo12199O = C53473n2.m167575a(i18);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 6, 0);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            if (C69244g.m216362b(interfaceC3048aMo12172C, 0) && z14) {
                interfaceC3048aMo12172C.mo12271u(-359784370);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i24 = C18518c.f60318b;
                modifierM7349l = C1998d1.m7349l(companion2, c18518c.m48493w5(interfaceC3048aMo12172C, i24), c18518c.m48152F5(interfaceC3048aMo12172C, i24));
                interfaceC3048aMo12172C.mo12262r();
            } else if (z14) {
                interfaceC3048aMo12172C.mo12271u(-565790487);
                modifierM7349l = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-565788047);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c2 = C18518c.f60317a;
                int i25 = C18518c.f60318b;
                modifierM7349l = C1998d1.m7349l(companion3, c18518c2.m48128C5(interfaceC3048aMo12172C, i25), c18518c2.m48144E5(interfaceC3048aMo12172C, i25));
                interfaceC3048aMo12172C.mo12262r();
            }
            List<ShoppingProductContentSheetTabsContent.Tab> list3 = null;
            if (shoppingProductContentSheetTabsContent != null && (body = shoppingProductContentSheetTabsContent.getBody()) != null && (onShoppingTabs = body.getOnShoppingTabs()) != null && (listM74684c = onShoppingTabs.m74684c()) != null && !listM74684c.isEmpty()) {
                list3 = listM74684c;
            }
            if (list3 == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                AbstractC40124b.c cVar = AbstractC40124b.c.f156113f;
                int iM216447U = m216447U(interfaceC53434f1);
                List<EGDSTab> listM216484p0 = m216484p0(list3);
                interfaceC3048aMo12172C.mo12271u(-276355496);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12268t(scrollStateM6664c) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(list3);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    final List<ShoppingProductContentSheetTabsContent.Tab> list4 = list3;
                    objMo12199O3 = new Function1() { // from class: sl2.l1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C69291v1.m216449W(coroutineScope, interfaceC53434f1, scrollStateM6664c, interfaceC74590vM234673a, list4, ((Integer) obj).intValue());
                        }
                    };
                    list2 = list4;
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                } else {
                    list2 = list3;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C6305f.m27639c(cVar, listM216484p0, iM216447U, null, 0.0f, (Function1) objMo12199O3, interfaceC3048a2, AbstractC40124b.c.f156115h, 24);
                Modifier modifierThen = ScrollKt.m6667f(C3519q2.m15206a(modifier3, "productContentSectionTabContent"), scrollStateM6664c, false, null, false, 14, null).then(modifierM7349l);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierThen);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048a2.mo12271u(1589060390);
                if (list != null) {
                    for (ShoppingProductContentSectionGroup.Content content : list) {
                        interfaceC3048a2.mo12271u(1589061523);
                        if (Intrinsics.m123810e(content.getShoppingProductContentSectionGroupContainer().getContentId(), list2.get(m216447U(interfaceC53434f1)).getProductShoppingTab().getContentId())) {
                            InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                            C69240e2.m216346k(content.getShoppingProductContentSectionGroupContainer(), true, false, m216447U(interfaceC53434f1), interfaceC3048a3, 48, 4);
                            interfaceC3048a2 = interfaceC3048a3;
                        }
                        interfaceC3048a2.mo12262r();
                    }
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sl2.m1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69291v1.m216450X(modifier3, shoppingProductContentSheetTabsContent, list, z14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final int m216447U(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: V */
    public static final void m216448V(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: W */
    public static final Unit m216449W(InterfaceC84103o0 interfaceC84103o0, InterfaceC53434f1 interfaceC53434f1, ScrollState scrollState, InterfaceC74590v interfaceC74590v, List list, int i14) {
        m216448V(interfaceC53434f1, i14);
        C84086k.m264625d(interfaceC84103o0, null, null, new d(scrollState, interfaceC74590v, list, i14, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m216450X(Modifier modifier, ShoppingProductContentSheetTabsContent shoppingProductContentSheetTabsContent, List list, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216446T(modifier, shoppingProductContentSheetTabsContent, list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0282  */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216451Y(@org.jetbrains.annotations.NotNull final p214em.ShoppingProductContentSectionGroupContainer r23, final java.util.List<p214em.ShoppingProductContentSectionGroup.Content> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl2.C69291v1.m216451Y(em.z1, java.util.List, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: Z */
    public static final Unit m216452Z(ShoppingProductContentSectionGroupContainer shoppingProductContentSectionGroupContainer, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m216451Y(shoppingProductContentSectionGroupContainer, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d3  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216454a0(androidx.compose.p019ui.Modifier r24, final p214em.ShoppingProductHeader r25, @org.jetbrains.annotations.NotNull final md3.AbstractC52077e r26, androidx.compose.p019ui.InterfaceC3070c.c r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 897
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl2.C69291v1.m216454a0(androidx.compose.ui.Modifier, em.b3, md3.e, androidx.compose.ui.c$c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b0 */
    public static final Unit m216456b0(Modifier modifier, ShoppingProductHeader shoppingProductHeader, AbstractC52077e abstractC52077e, InterfaceC3070c.c cVar, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216454a0(modifier, shoppingProductHeader, abstractC52077e, cVar, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m216458c0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m216460d0(Modifier modifier, ShoppingProductHeader shoppingProductHeader, AbstractC52077e abstractC52077e, InterfaceC3070c.c cVar, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216454a0(modifier, shoppingProductHeader, abstractC52077e, cVar, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final void m216462e0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1943824494);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1943824494, i15, -1, "com.eg.shareduicomponents.product.common.ShoppingProductHeaderAdditionalText (ShoppingProductContentSection.kt:395)");
            }
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sl2.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69291v1.m216464f0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f0 */
    public static final Unit m216464f0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m216462e0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216466g0(@org.jetbrains.annotations.NotNull final java.lang.String r26, p497oy.ShoppingLink r27, int r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl2.C69291v1.m216466g0(java.lang.String, oy.ce, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h0 */
    public static final boolean m216468h0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: i0 */
    public static final void m216470i0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: j0 */
    public static final Unit m216472j0(int i14, InterfaceC53449i1 interfaceC53449i1, TextLayoutResult textLayoutResult) {
        Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
        m216470i0(interfaceC53449i1, textLayoutResult.m257703n() >= i14);
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m216474k0(ShoppingLink shoppingLink, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = shoppingLink.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m216476l0(InterfaceC77835d interfaceC77835d, ShoppingLink shoppingLink) {
        interfaceC77835d.publish(new C87985c(shoppingLink.getActionId()));
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m216478m0(String str, ShoppingLink shoppingLink, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m216466g0(str, shoppingLink, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m216480n0(String str, final InterfaceC53449i1<AbstractC52077e> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1968780356);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1968780356, i15, -1, "com.eg.shareduicomponents.product.common.ShoppingProductHeaderText (ShoppingProductContentSection.kt:331)");
            }
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str, null, true, null, null, 0, 58, null);
            str2 = str;
            AbstractC52077e value = interfaceC53449i1.getValue();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "productContentSectionHeaderText"), 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), eGDSTypographyAttributes, value, interfaceC3048a2, (AbstractC52077e.f208154a << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sl2.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69291v1.m216482o0(str2, interfaceC53449i1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final Unit m216482o0(String str, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m216480n0(str, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final List<EGDSTab> m216484p0(List<ShoppingProductContentSheetTabsContent.Tab> list) {
        List<ShoppingProductContentSheetTabsContent.Tab> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new EGDSTab(((ShoppingProductContentSheetTabsContent.Tab) it.next()).getProductShoppingTab().getLabel(), false, 2, null));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: q0 */
    public static final ClientSideAnalytics m216486q0(@NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, @NotNull vr0 eventType) {
        Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String referrerId = clientSideImpressionEventAnalytics.getReferrerId();
        String linkName = clientSideImpressionEventAnalytics.getLinkName();
        if (linkName == null) {
            linkName = "";
        }
        return new ClientSideAnalytics(linkName, referrerId, eventType);
    }

    @NotNull
    /* renamed from: r0 */
    public static final AbstractC82441k m216488r0(@NotNull xa3 xa3Var, @NotNull EnumC82438h size) {
        Intrinsics.checkNotNullParameter(xa3Var, "<this>");
        Intrinsics.checkNotNullParameter(size, "size");
        int i14 = e.f277723a[xa3Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? new AbstractC82441k.Secondary(size) : new AbstractC82441k.Tertiary(size, null, 2, null) : new AbstractC82441k.Secondary(size) : new AbstractC82441k.Primary(size);
    }
}
