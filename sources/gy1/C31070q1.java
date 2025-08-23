package gy1;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import iz2.InterfaceC35841c;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45611a1;
import ly1.C45616c0;
import ly1.C45622e0;
import ly1.C45635i1;
import ly1.C45637j0;
import ly1.C45670z0;
import ly1.LoginResultHandler;
import md0.ContextInput;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.DestinationRecommendationCard;
import p183dn.DestinationRecommendationCardImage;
import p183dn.DestinationUILinkAction;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p692w4.AbstractC78835a;
import p709wm.AddDestinationToWishlistMutation;
import p709wm.DeleteDestinationFromWishlistMutation;
import p709wm.DestinationCategoryQuery;
import p727x4.C81550a;
import p727x4.C81552c;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vq1.C78233p;
import vq1.ComposableSize;
import xv3.InterfaceC84103o0;
import xy1.C84365g0;
import xy1.WishlistButton;

/* compiled from: DestinationCategoryView.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a{\u0010\u000f\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00060\u00042!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001ax\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0018\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a°\u0001\u0010(\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"2\u0018\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u00140\u00132\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060&H\u0003¢\u0006\u0004\b(\u0010)\u001a\u0098\u0001\u0010*\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"2\u0018\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u00140\u00132\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b*\u0010+\u001a¤\u0001\u0010/\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"2\u0018\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u00140\u00132\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010-\u001a\u00020,2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b/\u00100¨\u0006:²\u0006\u000e\u00101\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u0016\u00104\u001a\f\u0012\u0006\u0012\u0004\u0018\u000103\u0018\u0001028\nX\u008a\u0084\u0002²\u0006\u0016\u00106\u001a\f\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u0001028\nX\u008a\u0084\u0002²\u0006\u000e\u00108\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00109\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010-\u001a\u00020,8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwm/d$d;", "data", "Liz2/c;", "forceRefresh", "Lkotlin/Function1;", "", "", "onCardClick", "Lkotlin/ParameterName;", "name", "deeplink", "onSuccessClick", "Lly1/l0;", "onLoginResult", "onLoginFlow", "p", "(Lwm/d$d;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lwm/d$b;", "card", "Ln0/d3;", "", "", "savedDestinations", "Lly1/z0;", "wishlistViewModel", "x", "(Lwm/d$b;Ln0/d3;Lly1/z0;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "title", "badge", "subTitle", "imageUrl", "imageContentDescription", "Ltz2/v;", "tracking", "Lxy1/i1;", "wishlistToggleData", "Lkotlin/Function0;", "onClick", "G", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ltz2/v;Ln0/d3;Lxy1/i1;Lly1/z0;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "I", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ltz2/v;Ln0/d3;Lxy1/i1;Lly1/z0;Liz2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "traversalIndexItem", "onTraversalIndexChange", "O", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ltz2/v;Ln0/d3;Lxy1/i1;Lly1/z0;Liz2/c;Lkotlin/jvm/functions/Function1;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "triggerScrollAnalytics", "Luz2/d;", "Lwm/b$b;", "deleteMutationState", "Lwm/a$c;", "addMutationState", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gy1.q1 */
/* loaded from: classes18.dex */
public final class C31070q1 {

    /* compiled from: DestinationCategoryView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.category.DestinationCategoryViewKt$DestinationCategoryContainer$1$1$1", m123675f = "DestinationCategoryView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gy1.q1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f116295d;

        /* renamed from: e */
        public final /* synthetic */ C45670z0 f116296e;

        /* renamed from: f */
        public final /* synthetic */ DestinationCategoryQuery.Data f116297f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f116298g;

        /* renamed from: h */
        public final /* synthetic */ ClientSideAnalytics f116299h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C45670z0 c45670z0, DestinationCategoryQuery.Data data, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f116296e = c45670z0;
            this.f116297f = data;
            this.f116298g = interfaceC74590v;
            this.f116299h = clientSideAnalytics;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f116296e, this.f116297f, this.f116298g, this.f116299h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f116295d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f116296e.m143911a4(this.f116297f.getDestinationCategory().m252472b());
            C45622e0.m143643B1(this.f116298g, this.f116299h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DestinationCategoryView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gy1.q1$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DestinationCategoryQuery.DestinationCategory f116300d;

        public b(DestinationCategoryQuery.DestinationCategory destinationCategory) {
            this.f116300d = destinationCategory;
        }

        /* renamed from: a */
        public final void m92692a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1876672969, i14, -1, "com.eg.shareduicomponents.destination.category.DestinationCategoryContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationCategoryView.kt:119)");
            }
            String strM143684V0 = C45622e0.m143684V0(this.f116300d);
            if (strM143684V0 == null) {
                strM143684V0 = "";
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C45637j0.m143803e(strM143684V0, C3519q2.m15206a(C1998d1.m7350m(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 2, null), "EnhancedDestinationsSuperHeading"), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m92692a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationCategoryView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gy1.q1$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74590v f116301d;

        /* renamed from: e */
        public final /* synthetic */ ClientSideAnalytics f116302e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f116303f;

        /* compiled from: DestinationCategoryView.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.category.DestinationCategoryViewKt$DestinationCategoryContainer$1$3$1$1$3$1$1", m123675f = "DestinationCategoryView.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: gy1.q1$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f116304d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f116305e;

            /* renamed from: f */
            public final /* synthetic */ ClientSideAnalytics f116306f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f116307g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f116305e = interfaceC74590v;
                this.f116306f = clientSideAnalytics;
                this.f116307g = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f116305e, this.f116306f, this.f116307g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f116304d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                if (C31070q1.m92682q(this.f116307g)) {
                    C31070q1.m92684s(this.f116307g, false);
                    C45622e0.m143643B1(this.f116305e, this.f116306f);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public c(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f116301d = interfaceC74590v;
            this.f116302e = clientSideAnalytics;
            this.f116303f = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m92693a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-100368736, i14, -1, "com.eg.shareduicomponents.destination.category.DestinationCategoryContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationCategoryView.kt:140)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(1524309278);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f116301d) | interfaceC3048a.mo12203Q(this.f116302e);
            InterfaceC74590v interfaceC74590v = this.f116301d;
            ClientSideAnalytics clientSideAnalytics = this.f116302e;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f116303f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(interfaceC74590v, clientSideAnalytics, interfaceC53449i1, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m92693a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: gy1.q1$d */
    public static final class d extends Lambda implements Function1 {

        /* renamed from: d */
        public static final d f116308d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((DestinationCategoryQuery.Card) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(DestinationCategoryQuery.Card card) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: gy1.q1$e */
    public static final class e extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f116309d;

        /* renamed from: e */
        public final /* synthetic */ List f116310e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function1 function1, List list) {
            super(1);
            this.f116309d = function1;
            this.f116310e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f116309d.invoke(this.f116310e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: gy1.q1$f */
    public static final class f extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f116311d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3 f116312e;

        /* renamed from: f */
        public final /* synthetic */ C45670z0 f116313f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC35841c f116314g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f116315h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f116316i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List list, InterfaceC53426d3 interfaceC53426d3, C45670z0 c45670z0, InterfaceC35841c interfaceC35841c, Function1 function1, Function1 function12) {
            super(4);
            this.f116311d = list;
            this.f116312e = interfaceC53426d3;
            this.f116313f = c45670z0;
            this.f116314g = interfaceC35841c;
            this.f116315h = function1;
            this.f116316i = function12;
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
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            DestinationCategoryQuery.Card card = (DestinationCategoryQuery.Card) this.f116311d.get(i14);
            interfaceC3048a.mo12271u(8508312);
            C31070q1.m92689x(card, this.f116312e, this.f116313f, this.f116314g, this.f116315h, this.f116316i, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"gy1/q1$g", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gy1.q1$g */
    public static final class g implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ C45670z0 f116317a;

        public g(C45670z0 c45670z0) {
            this.f116317a = c45670z0;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f116317a.m143910Z3();
        }
    }

    /* compiled from: DestinationCategoryView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gy1.q1$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f116318d;

        /* renamed from: e */
        public final /* synthetic */ String f116319e;

        /* renamed from: f */
        public final /* synthetic */ String f116320f;

        /* renamed from: g */
        public final /* synthetic */ String f116321g;

        /* renamed from: h */
        public final /* synthetic */ String f116322h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f116323i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53426d3<Map<String, Boolean>> f116324j;

        /* renamed from: k */
        public final /* synthetic */ WishlistButton f116325k;

        /* renamed from: l */
        public final /* synthetic */ C45670z0 f116326l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC35841c f116327m;

        /* renamed from: n */
        public final /* synthetic */ Function1<LoginResultHandler, Unit> f116328n;

        /* JADX WARN: Multi-variable type inference failed */
        public h(String str, String str2, String str3, String str4, String str5, InterfaceC74590v interfaceC74590v, InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, WishlistButton wishlistButton, C45670z0 c45670z0, InterfaceC35841c interfaceC35841c, Function1<? super LoginResultHandler, Unit> function1) {
            this.f116318d = str;
            this.f116319e = str2;
            this.f116320f = str3;
            this.f116321g = str4;
            this.f116322h = str5;
            this.f116323i = interfaceC74590v;
            this.f116324j = interfaceC53426d3;
            this.f116325k = wishlistButton;
            this.f116326l = c45670z0;
            this.f116327m = interfaceC35841c;
            this.f116328n = function1;
        }

        /* renamed from: a */
        public final void m92694a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2133647392, i14, -1, "com.eg.shareduicomponents.destination.category.DestinationCategoryItemCardContent.<anonymous> (DestinationCategoryView.kt:246)");
            }
            C31070q1.m92651I(this.f116318d, this.f116319e, this.f116320f, this.f116321g, this.f116322h, this.f116323i, this.f116324j, this.f116325k, this.f116326l, this.f116327m, this.f116328n, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92694a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final int m92643A(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: B */
    public static final void m92644B(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: C */
    public static final Unit m92645C(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m92644B(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m92691z(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m92646D(InterfaceC74590v interfaceC74590v, DestinationRecommendationAnalytics destinationRecommendationAnalytics, WishlistButton wishlistButton) {
        ClientSideAnalytics analytics;
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, null);
        if (wishlistButton != null && (analytics = wishlistButton.getAnalytics()) != null) {
            C45622e0.m143643B1(interfaceC74590v, analytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m92647E(DestinationUILinkAction destinationUILinkAction, InterfaceC74590v interfaceC74590v, Function1 function1, DestinationCategoryQuery.Card card) {
        C45622e0.m143640A1(interfaceC74590v, C45622e0.m143702d(destinationUILinkAction), null);
        function1.invoke(C45622e0.m143716h1(card));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m92648F(DestinationCategoryQuery.Card card, InterfaceC53426d3 interfaceC53426d3, C45670z0 c45670z0, InterfaceC35841c interfaceC35841c, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92689x(card, interfaceC53426d3, c45670z0, interfaceC35841c, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0101  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92649G(androidx.compose.p019ui.Modifier r29, final java.lang.String r30, final java.lang.String r31, final java.lang.String r32, final java.lang.String r33, final java.lang.String r34, final tz2.InterfaceC74590v r35, final kotlin.InterfaceC53426d3<? extends java.util.Map<java.lang.String, java.lang.Boolean>> r36, final xy1.WishlistButton r37, final ly1.C45670z0 r38, final iz2.InterfaceC35841c r39, final kotlin.jvm.functions.Function1<? super ly1.LoginResultHandler, kotlin.Unit> r40, final kotlin.jvm.functions.Function0<kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gy1.C31070q1.m92649G(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, tz2.v, n0.d3, xy1.i1, ly1.z0, iz2.c, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m92650H(Modifier modifier, String str, String str2, String str3, String str4, String str5, InterfaceC74590v interfaceC74590v, InterfaceC53426d3 interfaceC53426d3, WishlistButton wishlistButton, C45670z0 c45670z0, InterfaceC35841c interfaceC35841c, Function1 function1, Function0 function0, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m92649G(modifier, str, str2, str3, str4, str5, interfaceC74590v, interfaceC53426d3, wishlistButton, c45670z0, interfaceC35841c, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m92651I(final String str, final String str2, final String str3, final String str4, final String str5, final InterfaceC74590v interfaceC74590v, final InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, final WishlistButton wishlistButton, final C45670z0 c45670z0, final InterfaceC35841c interfaceC35841c, final Function1<? super LoginResultHandler, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1504308749);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str4) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str5) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(wishlistButton) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c45670z0) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i16 & 306783379) == 306783378 && (i17 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1504308749, i16, i17, "com.eg.shareduicomponents.destination.category.DestinationCategoryItemContent (DestinationCategoryView.kt:285)");
            }
            interfaceC3048aMo12172C.mo12271u(-1066399127);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            int i18 = i17;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Float.valueOf(0.0f), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1066396427);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: gy1.o1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31070q1.m92654L(interfaceC53449i1, ((Float) obj).floatValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final Function1 function12 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1066391417);
            boolean z14 = ((i16 & 14) == 4) | ((i16 & 896) == 256) | ((i16 & 57344) == 16384);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion.m12453a()) {
                Function1 function13 = new Function1() { // from class: gy1.p1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31070q1.m92655M(str, str3, str5, function12, interfaceC53449i1, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function13);
                objMo12199O3 = function13;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(companion2, (Function1) objMo12199O3);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            float fM92652J = m92652J(interfaceC53449i1);
            int i19 = i16 & 1022;
            int i24 = i16 >> 6;
            m92657O(str, str2, str3, interfaceC74590v, interfaceC53426d3, wishlistButton, c45670z0, interfaceC35841c, function1, fM92652J, function12, interfaceC3048aMo12172C, (i24 & 29360128) | i19 | (i24 & 7168) | (i24 & 57344) | (458752 & i24) | (3670016 & i24) | ((i18 << 24) & 234881024), 6);
            C18399a0.m45666b(new AbstractC62206h.Remote(str4, false, null, false, 14, null), C1998d1.m7352o(C3519q2.m15206a(companion2, "DestinationCategoryItemImage"), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), null, new AbstractC62205g.FillMaximumSize(0.0f, 1, null), EnumC62199a.f247569f, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1597440, 0, 8100);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gy1.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31070q1.m92656N(str, str2, str3, str4, str5, interfaceC74590v, interfaceC53426d3, wishlistButton, c45670z0, interfaceC35841c, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final float m92652J(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue().floatValue();
    }

    /* renamed from: K */
    public static final void m92653K(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(Float.valueOf(f14));
    }

    /* renamed from: L */
    public static final Unit m92654L(InterfaceC53449i1 interfaceC53449i1, float f14) {
        m92653K(interfaceC53449i1, f14);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m92655M(String str, String str2, String str3, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str + ", " + str2 + ", " + str3);
        C77035t.m241598D0(clearAndSetSemantics, true);
        C77035t.m241600E0(clearAndSetSemantics, m92652J(interfaceC53449i1));
        function1.invoke(Float.valueOf(m92652J(interfaceC53449i1) + ((float) 1)));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m92656N(String str, String str2, String str3, String str4, String str5, InterfaceC74590v interfaceC74590v, InterfaceC53426d3 interfaceC53426d3, WishlistButton wishlistButton, C45670z0 c45670z0, InterfaceC35841c interfaceC35841c, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92651I(str, str2, str3, str4, str5, interfaceC74590v, interfaceC53426d3, wishlistButton, c45670z0, interfaceC35841c, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m92657O(final String str, final String str2, final String str3, final InterfaceC74590v interfaceC74590v, final InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, final WishlistButton wishlistButton, final C45670z0 c45670z0, final InterfaceC35841c interfaceC35841c, final Function1<? super LoginResultHandler, Unit> function1, final float f14, final Function1<? super Float, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1622700186);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(wishlistButton) ? 131072 : 65536;
        }
        if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c45670z0) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12203Q(function12) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i16 & 306783379) == 306783378 && (i17 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1622700186, i16, i17, "com.eg.shareduicomponents.destination.category.DestinationCategoryItemHeader (DestinationCategoryView.kt:343)");
            }
            int i18 = i16;
            final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            int i19 = i17;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-997529101);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: gy1.d1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31070q1.m92658P((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(C1998d1.m7352o(modifierM241498f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i24), 0.0f, 0.0f, 13, null), c18518c.m48120B5(interfaceC3048aMo12172C, i24), 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C45637j0.m143801c(str, str2, C3519q2.m15206a(companion, "DestinationCategoryItemHeading"), interfaceC3048aMo12172C, (i18 & 14) | 384 | (i18 & 112), 0);
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1656912706);
            if (wishlistButton == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048aMo12172C.mo12271u(-2110597116);
                boolean z14 = ((i18 & 1879048192) == 536870912) | ((i19 & 14) == 4);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: gy1.e1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C31070q1.m92659Q(f14, function12, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f2 = C77028m.m241498f(companion, false, (Function1) objMo12199O2, 1, null);
                interfaceC3048aMo12172C.mo12271u(-2110586476);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c45670z0) | interfaceC3048aMo12172C.mo12203Q(wishlistButton) | interfaceC3048aMo12172C.mo12203Q(contextInputM209675E) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) | ((i18 & 234881024) == 67108864);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
                    Function0 function0 = new Function0() { // from class: gy1.f1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31070q1.m92660R(c45670z0, wishlistButton, contextInputM209675E, interfaceC74590v, interfaceC35841c, function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function0);
                    objMo12199O3 = function0;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C45635i1.m143789q(modifierM241498f2, wishlistButton, interfaceC53426d3, (Function0) objMo12199O3, interfaceC3048a2, (i18 >> 6) & 896, 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            C18465v0.m46468a(str3, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7350m(C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, c18518c.m48517z5(interfaceC3048a2, i24), 0.0f, 0.0f, 13, null), c18518c.m48120B5(interfaceC3048a2, i24), 0.0f, 2, null), "DestinationCategoryItemBody"), 0, 0, null, interfaceC3048a4, ((i18 >> 6) & 14) | (AbstractC52073a.c.f208127f << 3), 56);
            interfaceC3048a3 = interfaceC3048a4;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gy1.g1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31070q1.m92661S(str, str2, str3, interfaceC74590v, interfaceC53426d3, wishlistButton, c45670z0, interfaceC35841c, function1, f14, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m92658P(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m92659Q(float f14, Function1 function1, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        C77035t.m241600E0(semantics, f14);
        function1.invoke(Float.valueOf(f14 + 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m92660R(C45670z0 c45670z0, WishlistButton wishlistButton, ContextInput contextInput, InterfaceC74590v interfaceC74590v, InterfaceC35841c interfaceC35841c, Function1 function1) {
        c45670z0.m143905O3(wishlistButton, contextInput, interfaceC74590v, interfaceC35841c, function1);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m92661S(String str, String str2, String str3, InterfaceC74590v interfaceC74590v, InterfaceC53426d3 interfaceC53426d3, WishlistButton wishlistButton, C45670z0 c45670z0, InterfaceC35841c interfaceC35841c, Function1 function1, float f14, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92657O(str, str2, str3, interfaceC74590v, interfaceC53426d3, wishlistButton, c45670z0, interfaceC35841c, function1, f14, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* renamed from: p */
    public static final void m92681p(final DestinationCategoryQuery.Data data, @NotNull final InterfaceC35841c forceRefresh, @NotNull final Function1<? super String, Unit> onCardClick, @NotNull final Function1<? super String, Unit> onSuccessClick, @NotNull final Function1<? super LoginResultHandler, Unit> onLoginFlow, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object aVar;
        int i16;
        int i17;
        InterfaceC74590v interfaceC74590v;
        DestinationCategoryQuery.DestinationCategory destinationCategory;
        final C45670z0 c45670z0;
        ?? r122;
        Modifier.Companion companion;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(forceRefresh, "forceRefresh");
        Intrinsics.checkNotNullParameter(onCardClick, "onCardClick");
        Intrinsics.checkNotNullParameter(onSuccessClick, "onSuccessClick");
        Intrinsics.checkNotNullParameter(onLoginFlow, "onLoginFlow");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-857622322);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(forceRefresh) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCardClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSuccessClick) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLoginFlow) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-857622322, i15, -1, "com.eg.shareduicomponents.destination.category.DestinationCategoryContainer (DestinationCategoryView.kt:86)");
            }
            Unit unit = null;
            DestinationCategoryQuery.DestinationCategory destinationCategory2 = data != null ? data.getDestinationCategory() : null;
            if (destinationCategory2 == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                DestinationCategoryQuery.DestinationCategory destinationCategory3 = destinationCategory2;
                ClientSideAnalytics clientSideAnalyticsM143704d1 = C45622e0.m143704d1(destinationCategory3);
                final ClientSideAnalytics clientSideAnalyticsM143719i1 = C45622e0.m143719i1(destinationCategory3);
                interfaceC3048aMo12172C.mo12271u(639963589);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                C45611a1 c45611a1 = new C45611a1(C66892f0.m209693r(interfaceC3048aMo12172C, 0), C66892f0.m209693r(interfaceC3048aMo12172C, 0));
                interfaceC3048aMo12172C.mo12197N(1729797275);
                InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
                if (interfaceC4101i1M258235a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C45670z0.class), interfaceC4101i1M258235a, null, c45611a1, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12221Z();
                C45670z0 c45670z02 = (C45670z0) abstractC4086d1M258242e;
                Unit unit2 = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(639975154);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c45670z02) | interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalyticsM143704d1);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                    i16 = i15;
                    i17 = 6;
                    interfaceC74590v = tracking;
                    destinationCategory = destinationCategory3;
                    c45670z0 = c45670z02;
                    r122 = 0;
                    aVar = new a(c45670z0, data, interfaceC74590v, clientSideAnalyticsM143704d1, null);
                    interfaceC3048aMo12172C.mo12187I(aVar);
                } else {
                    interfaceC74590v = tracking;
                    aVar = objMo12199O2;
                    i16 = i15;
                    i17 = 6;
                    c45670z0 = c45670z02;
                    destinationCategory = destinationCategory3;
                    r122 = 0;
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit2, (Function2) aVar, interfaceC3048aMo12172C, i17);
                InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(c45670z0.m143899F3(), null, interfaceC3048aMo12172C, r122, 1);
                InterfaceC53426d3 interfaceC53426d3M167615b2 = C53493s2.m167615b(c45670z0.m143898E3(), null, interfaceC3048aMo12172C, r122, 1);
                final InterfaceC53426d3 interfaceC53426d3M167615b3 = C53493s2.m167615b(c45670z0.m143901J3(), null, interfaceC3048aMo12172C, r122, 1);
                interfaceC3048aMo12172C.mo12271u(639989933);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c45670z0);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: gy1.b1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C31070q1.m92687v(c45670z0, (C53423d0) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167423c(unit2, (Function1) objMo12199O3, interfaceC3048aMo12172C, i17);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM7571f = C2043r1.m7571f(companion3, 0.0f, 1, null);
                InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion4.m12812o(), r122);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, r122);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
                InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion5.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
                C2024l c2024l = C2024l.f10204a;
                Modifier modifierM15206a = C3519q2.m15206a(companion3, "DestinationCategoryLazyColumn");
                interfaceC3048aMo12172C.mo12271u(1899277868);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(destinationCategory) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M167615b3) | interfaceC3048aMo12172C.mo12203Q(c45670z0) | interfaceC3048aMo12172C.mo12203Q(forceRefresh) | ((i16 & 896) == 256) | ((57344 & i16) == 16384) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalyticsM143719i1);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O4 == companion2.m12453a()) {
                    final InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
                    companion = companion3;
                    final C45670z0 c45670z03 = c45670z0;
                    final DestinationCategoryQuery.DestinationCategory destinationCategory4 = destinationCategory;
                    Function1 function1 = new Function1() { // from class: gy1.h1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C31070q1.m92683r(destinationCategory4, interfaceC53426d3M167615b3, c45670z03, forceRefresh, onCardClick, onLoginFlow, interfaceC74590v2, clientSideAnalyticsM143719i1, interfaceC53449i1, (InterfaceC2252x) obj);
                        }
                    };
                    c45670z0 = c45670z03;
                    interfaceC74590v = interfaceC74590v2;
                    interfaceC3048aMo12172C.mo12187I(function1);
                    objMo12199O4 = function1;
                } else {
                    companion = companion3;
                }
                interfaceC3048aMo12172C.mo12262r();
                int i18 = i16;
                C2080b.m7739a(modifierM15206a, null, null, false, null, null, null, false, (Function1) objMo12199O4, interfaceC3048aMo12172C, 6, 254);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                Modifier modifierMo7508d = c2024l.mo7508d(companion, companion4.m12799b());
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion4.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierMo7508d);
                Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion5.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
                AbstractC76863d<DeleteDestinationFromWishlistMutation.Data> abstractC76863dM92685t = m92685t(interfaceC53426d3M167615b);
                AbstractC76863d<AddDestinationToWishlistMutation.Data> abstractC76863dM92686u = m92686u(interfaceC53426d3M167615b2);
                Function0<Unit> function0M143900G3 = c45670z0.m143900G3();
                int i19 = AbstractC76863d.f311893d;
                C45616c0.m143623i(interfaceC74590v, abstractC76863dM92685t, abstractC76863dM92686u, onSuccessClick, function0M143900G3, interfaceC3048a2, (i19 << 6) | (i19 << 3) | (i18 & 7168), 0);
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12244l();
                unit = unit2;
            }
            if (unit == null) {
                Unit unit3 = Unit.f159932a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gy1.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31070q1.m92688w(data, forceRefresh, onCardClick, onSuccessClick, onLoginFlow, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final boolean m92682q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final Unit m92683r(DestinationCategoryQuery.DestinationCategory destinationCategory, InterfaceC53426d3 interfaceC53426d3, C45670z0 c45670z0, InterfaceC35841c interfaceC35841c, Function1 function1, Function1 function12, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, InterfaceC53449i1 interfaceC53449i1, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1876672969, true, new b(destinationCategory)), 3, null);
        List<DestinationCategoryQuery.Card> listM252472b = destinationCategory.m252472b();
        LazyColumn.mo7967j(listM252472b.size(), null, new e(d.f116308d, listM252472b), C76975c.m241306c(-632812321, true, new f(listM252472b, interfaceC53426d3, c45670z0, interfaceC35841c, function1, function12)));
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-100368736, true, new c(interfaceC74590v, clientSideAnalytics, interfaceC53449i1)), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m92684s(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public static final AbstractC76863d<DeleteDestinationFromWishlistMutation.Data> m92685t(InterfaceC53426d3<? extends AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: u */
    public static final AbstractC76863d<AddDestinationToWishlistMutation.Data> m92686u(InterfaceC53426d3<? extends AbstractC76863d<AddDestinationToWishlistMutation.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: v */
    public static final InterfaceC53418c0 m92687v(C45670z0 c45670z0, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new g(c45670z0);
    }

    /* renamed from: w */
    public static final Unit m92688w(DestinationCategoryQuery.Data data, InterfaceC35841c interfaceC35841c, Function1 function1, Function1 function12, Function1 function13, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92681p(data, interfaceC35841c, function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m92689x(final DestinationCategoryQuery.Card card, final InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, final C45670z0 c45670z0, final InterfaceC35841c interfaceC35841c, final Function1<? super String, Unit> function1, final Function1<? super LoginResultHandler, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C45670z0 c45670z02;
        InterfaceC35841c interfaceC35841c2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1219467552);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            c45670z02 = c45670z0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(c45670z02) ? 256 : 128;
        } else {
            c45670z02 = c45670z0;
        }
        if ((i14 & 3072) == 0) {
            interfaceC35841c2 = interfaceC35841c;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c2) ? 2048 : 1024;
        } else {
            interfaceC35841c2 = interfaceC35841c;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i14 & 196608) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1219467552, i15, -1, "com.eg.shareduicomponents.destination.category.DestinationCategoryItem (DestinationCategoryView.kt:178)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143701c1 = C45622e0.m143701c1(card);
            final DestinationUILinkAction destinationUILinkActionM143699c = C45622e0.m143699c(card);
            DestinationRecommendationCard.Badge badge = card.getDestinationRecommendationCard().getBadge();
            String text = badge != null ? badge.getText() : null;
            interfaceC3048aMo12172C.mo12271u(2088795437);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            int i16 = i15;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2088797005);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final WishlistButton wishlistButtonM265579i = C84365g0.m265579i(card.getDestinationRecommendationCard());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(2088804031);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: gy1.j1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31070q1.m92645C(interfaceC53449i12, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(companion2, (Function1) objMo12199O3);
            String referrerId = destinationRecommendationAnalyticsM143701c1.getReferrerId();
            ComposableSize composableSize = new ComposableSize(m92643A(interfaceC53449i12), m92690y(interfaceC53449i1));
            interfaceC3048aMo12172C.mo12271u(2088816458);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(destinationRecommendationAnalyticsM143701c1) | interfaceC3048aMo12172C.mo12203Q(wishlistButtonM265579i);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: gy1.k1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31070q1.m92646D(tracking, destinationRecommendationAnalyticsM143701c1, wishlistButtonM265579i);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, referrerId, composableSize, false, false, false, null, (Function0) objMo12199O4, 60, null);
            String strM143737o1 = C45622e0.m143737o1(card);
            if (strM143737o1 == null) {
                strM143737o1 = "";
            }
            String strM143728l1 = C45622e0.m143728l1(card);
            String str = strM143728l1 == null ? "" : strM143728l1;
            DestinationRecommendationCardImage.Image imageM143690Y0 = C45622e0.m143690Y0(card);
            String url = imageM143690Y0 != null ? imageM143690Y0.getUrl() : null;
            String str2 = url == null ? "" : url;
            interfaceC3048aMo12172C.mo12271u(2088835983);
            String str3 = strM143737o1;
            boolean zMo12203Q2 = ((i16 & 57344) == 16384) | interfaceC3048aMo12172C.mo12203Q(destinationUILinkActionM143699c) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(card);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: gy1.l1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31070q1.m92647E(destinationUILinkActionM143699c, tracking, function1, card);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            m92649G(modifierM245735z, str3, text, str, str2, "", tracking, interfaceC53426d3, wishlistButtonM265579i, c45670z02, interfaceC35841c2, function12, (Function0) objMo12199O5, interfaceC3048a2, ((i16 << 18) & 29360128) | 196608 | ((i16 << 21) & 1879048192), ((i16 >> 9) & 14) | ((i16 >> 12) & 112), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gy1.m1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31070q1.m92648F(card, interfaceC53426d3, c45670z0, interfaceC35841c, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final int m92690y(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: z */
    public static final void m92691z(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }
}
