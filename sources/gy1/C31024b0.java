package gy1;

import android.content.res.Resources;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import gy1.C31024b0;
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
import kotlin.C88926f;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45611a1;
import ly1.C45616c0;
import ly1.C45622e0;
import ly1.C45635i1;
import ly1.C45670z0;
import ly1.LoginResultHandler;
import md0.ContextInput;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.DestinationRecommendationCardImage;
import p307i2.C33529t;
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
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vq1.C78233p;
import vq1.ComposableSize;
import xv3.InterfaceC84103o0;
import xy1.C84365g0;
import xy1.WishlistButton;

/* compiled from: DestinationCategoryFilters.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0095\u0001\u0010\u0013\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\u00042!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u008f\u0001\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\u00042!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a3\u0010 \u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018H\u0003¢\u0006\u0004\b \u0010!\u001a\u0082\u0001\u0010(\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\"2\u0018\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190$0\u00002\u0006\u0010'\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b(\u0010)\u001a9\u0010,\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0016\b\u0002\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0003¢\u0006\u0004\b,\u0010-\u001a\u0019\u0010.\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b.\u0010/\u001a9\u00100\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0016\b\u0002\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0003¢\u0006\u0004\b0\u0010-\u001a\u0094\u0001\u00108\u001a\u00020\u00062\u0006\u00102\u001a\u0002012\b\u00104\u001a\u0004\u0018\u0001032\u0006\u00105\u001a\u00020\u00192\u0018\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190$0\u00002\b\u00107\u001a\u0004\u0018\u0001062\u0006\u0010'\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b8\u00109¨\u0006B²\u0006\u0016\u0010;\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010:\u0018\u00010\u00018\nX\u008a\u0084\u0002²\u0006\u0016\u0010=\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010<\u0018\u00010\u00018\nX\u008a\u0084\u0002²\u0006\u000e\u0010?\u001a\u00020>8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010@\u001a\u00020>8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010A\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010?\u001a\u00020>8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010@\u001a\u00020>8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwm/d$d;", "state", "Lkotlin/Function1;", "", "", "onTravelGuideClick", "Lkotlin/Function0;", "onBackClick", "Liz2/c;", "forceRefresh", "Lkotlin/ParameterName;", "name", "deeplink", "onToastAction", "Lly1/l0;", "onLoginResult", "onLoginFlow", "y", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "data", "Ltz2/v;", "tracking", "Ln0/i1;", "", "topImageVisible", "C", "(Lwm/d$d;Ltz2/v;Ln0/i1;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "toolbarTitle", "k0", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Lwm/d$e;", "cards", "", "savedDestinations", "Lly1/z0;", "wishlistViewModel", "S", "(Ltz2/v;Lwm/d$e;Ln0/d3;Lly1/z0;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "pageInfo", "onHeadingImageVisible", "w", "(Lwm/d$d;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "I", "(Lwm/d$d;Landroidx/compose/runtime/a;I)V", "M", "Lwm/d$b;", "card", "Lke/l;", "scrollAnalytics", "isLastElement", "Lxy1/i1;", "wishlistToggleData", "a0", "(Lwm/d$b;Lke/l;ZLn0/d3;Lxy1/i1;Lly1/z0;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lwm/b$b;", "deleteMutationState", "Lwm/a$c;", "addMutationState", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "isVisible", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gy1.b0 */
/* loaded from: classes18.dex */
public final class C31024b0 {

    /* compiled from: DestinationCategoryFilters.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.category.DestinationCategoryFiltersKt$DestinationCategoryFilters$1$1", m123675f = "DestinationCategoryFilters.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gy1.b0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f116112d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f116113e;

        /* renamed from: f */
        public final /* synthetic */ DestinationCategoryQuery.Data f116114f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, DestinationCategoryQuery.Data data, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f116113e = interfaceC74590v;
            this.f116114f = data;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f116113e, this.f116114f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DestinationCategoryQuery.DestinationCategory destinationCategory;
            DestinationCategoryQuery.Impression impression;
            C23268a.m68194g();
            if (this.f116112d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f116113e;
            DestinationCategoryQuery.Data data = this.f116114f;
            C68042r.m213549l(interfaceC74590v, (data == null || (destinationCategory = data.getDestinationCategory()) == null || (impression = destinationCategory.getImpression()) == null) ? null : impression.getClientSideAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DestinationCategoryFilters.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.category.DestinationCategoryFiltersKt$DestinationCategoryFiltersContainer$1$1", m123675f = "DestinationCategoryFilters.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gy1.b0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f116115d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC35841c f116116e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC35841c interfaceC35841c, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f116116e = interfaceC35841c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f116116e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f116115d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f116116e.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DestinationCategoryFilters.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.category.DestinationCategoryFiltersKt$DestinationCategoryFiltersContainerConten$1$1", m123675f = "DestinationCategoryFilters.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: gy1.b0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f116117d;

        /* renamed from: e */
        public final /* synthetic */ DestinationCategoryQuery.Data f116118e;

        /* renamed from: f */
        public final /* synthetic */ C45670z0 f116119f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(DestinationCategoryQuery.Data data, C45670z0 c45670z0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f116118e = data;
            this.f116119f = c45670z0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f116118e, this.f116119f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<DestinationCategoryQuery.Card> listM252472b;
            C23268a.m68194g();
            if (this.f116117d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            DestinationCategoryQuery.DestinationCategory destinationCategory = this.f116118e.getDestinationCategory();
            if (destinationCategory != null && (listM252472b = destinationCategory.m252472b()) != null) {
                this.f116119f.m143911a4(listM252472b);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"gy1/b0$d", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gy1.b0$d */
    public static final class d implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ C45670z0 f116120a;

        public d(C45670z0 c45670z0) {
            this.f116120a = c45670z0;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f116120a.m143910Z3();
        }
    }

    /* compiled from: DestinationCategoryFilters.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gy1.b0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DestinationCategoryQuery.Card f116121d;

        /* renamed from: e */
        public final /* synthetic */ Ref.FloatRef f116122e;

        /* renamed from: f */
        public final /* synthetic */ WishlistButton f116123f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<Map<String, Boolean>> f116124g;

        /* renamed from: h */
        public final /* synthetic */ C45670z0 f116125h;

        /* renamed from: i */
        public final /* synthetic */ ContextInput f116126i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f116127j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC35841c f116128k;

        /* renamed from: l */
        public final /* synthetic */ Function1<LoginResultHandler, Unit> f116129l;

        /* JADX WARN: Multi-variable type inference failed */
        public e(DestinationCategoryQuery.Card card, Ref.FloatRef floatRef, WishlistButton wishlistButton, InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, C45670z0 c45670z0, ContextInput contextInput, InterfaceC74590v interfaceC74590v, InterfaceC35841c interfaceC35841c, Function1<? super LoginResultHandler, Unit> function1) {
            this.f116121d = card;
            this.f116122e = floatRef;
            this.f116123f = wishlistButton;
            this.f116124g = interfaceC53426d3;
            this.f116125h = c45670z0;
            this.f116126i = contextInput;
            this.f116127j = interfaceC74590v;
            this.f116128k = interfaceC35841c;
            this.f116129l = function1;
        }

        /* renamed from: m */
        public static final Unit m92602m(DestinationCategoryQuery.Card card, Ref.FloatRef floatRef, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, C45622e0.m143737o1(card) + ", " + C45622e0.m143728l1(card) + ", " + C45622e0.m143692Z0(card));
            C77035t.m241598D0(clearAndSetSemantics, true);
            C77035t.m241600E0(clearAndSetSemantics, floatRef.f160325d);
            floatRef.f160325d = floatRef.f160325d + 1.0f;
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m92603n(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m92604r(Ref.FloatRef floatRef, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            C77035t.m241600E0(semantics, floatRef.f160325d);
            floatRef.f160325d += 1.0f;
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m92605v(C45670z0 c45670z0, WishlistButton wishlistButton, ContextInput contextInput, InterfaceC74590v interfaceC74590v, InterfaceC35841c interfaceC35841c, Function1 function1) {
            c45670z0.m143905O3(wishlistButton, contextInput, interfaceC74590v, interfaceC35841c, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92606k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* JADX WARN: Type inference failed for: r12v3 */
        /* JADX WARN: Type inference failed for: r12v4, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r12v5 */
        /* renamed from: k */
        public final void m92606k(InterfaceC3048a interfaceC3048a, int i14) {
            Modifier.Companion companion;
            InterfaceC3070c.c cVar;
            ?? r122;
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1312812230, i14, -1, "com.eg.shareduicomponents.destination.category.FiltersCard.<anonymous> (DestinationCategoryFilters.kt:459)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            final DestinationCategoryQuery.Card card = this.f116121d;
            final Ref.FloatRef floatRef = this.f116122e;
            Modifier modifierM241495c = C77028m.m241495c(companion2, new Function1() { // from class: gy1.c0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C31024b0.e.m92602m(card, floatRef, (InterfaceC77038w) obj);
                }
            });
            DestinationCategoryQuery.Card card2 = this.f116121d;
            final WishlistButton wishlistButton = this.f116123f;
            InterfaceC53426d3<Map<String, Boolean>> interfaceC53426d3 = this.f116124g;
            final C45670z0 c45670z0 = this.f116125h;
            final ContextInput contextInput = this.f116126i;
            final InterfaceC74590v interfaceC74590v = this.f116127j;
            final InterfaceC35841c interfaceC35841c = this.f116128k;
            final Function1<LoginResultHandler, Unit> function1 = this.f116129l;
            final Ref.FloatRef floatRef2 = this.f116122e;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion3.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241495c);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion2, 0.333f, false, 2, null);
            interfaceC3048a.mo12271u(-66144552);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion5 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion5.m12453a()) {
                objMo12199O = new Function1() { // from class: gy1.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31024b0.e.m92603n((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7538e, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM241498f);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7571f = C2043r1.m7571f(companion2, 0.0f, 1, null);
            DestinationRecommendationCardImage.Image imageM143690Y0 = C45622e0.m143690Y0(card2);
            String url = imageM143690Y0 != null ? imageM143690Y0.getUrl() : null;
            C18399a0.m45666b(new AbstractC62206h.Remote(url == null ? "" : url, false, null, false, 14, null), modifierM7571f, null, null, EnumC62199a.f247571h, null, null, 0, false, null, null, null, null, interfaceC3048a, 24624, 0, 8172);
            interfaceC3048a.mo12271u(1015565227);
            if (wishlistButton == null) {
                interfaceC3048a2 = interfaceC3048a;
                companion = companion2;
                cVar = null;
                r122 = 0;
            } else {
                companion = companion2;
                Modifier modifierM6657c = FocusableKt.m6657c(C77028m.m241498f(companion, false, new Function1() { // from class: gy1.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31024b0.e.m92604r(floatRef2, (InterfaceC77038w) obj);
                    }
                }, 1, null), false, null, 3, null);
                interfaceC3048a.mo12271u(-526112271);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(c45670z0) | interfaceC3048a.mo12203Q(wishlistButton) | interfaceC3048a.mo12203Q(contextInput) | interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(interfaceC35841c) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion5.m12453a()) {
                    Function0 function0 = new Function0() { // from class: gy1.f0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31024b0.e.m92605v(c45670z0, wishlistButton, contextInput, interfaceC74590v, interfaceC35841c, function1);
                        }
                    };
                    interfaceC3048a.mo12187I(function0);
                    objMo12199O2 = function0;
                }
                interfaceC3048a.mo12262r();
                cVar = null;
                r122 = 0;
                C45635i1.m143789q(modifierM6657c, wishlistButton, interfaceC53426d3, (Function0) objMo12199O2, interfaceC3048a, 0, 0);
                interfaceC3048a2 = interfaceC3048a;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            Modifier.Companion companion6 = companion;
            Modifier modifierM7538e2 = InterfaceC2035o1.m7538e(c2038p1, companion6, 0.666f, false, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7561E = C2043r1.m7561E(C1998d1.m7348k(modifierM7538e2, c18518c.m48120B5(interfaceC3048a2, i15)), cVar, r122, 3, cVar);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048a2, r122);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, r122);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7561E);
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String strM143737o1 = C45622e0.m143737o1(card2);
            C18400a1.m45685a(null, new EGDSTypographyAttributes(strM143737o1 == null ? "" : strM143737o1, null, true, null, null, 0, 58, null), AbstractC52077e.h.f208223b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.h.f208232k << 6), 1);
            Modifier modifierM7352o = C1998d1.m7352o(companion6, 0.0f, c18518c.m48517z5(interfaceC3048a2, i15), 0.0f, 0.0f, 13, null);
            String strM143728l1 = C45622e0.m143728l1(card2);
            if (strM143728l1 == null) {
                strM143728l1 = "";
            }
            C18465v0.m46468a(strM143728l1, new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), modifierM7352o, 0, 0, null, interfaceC3048a2, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: A */
    public static final Unit m92534A(Function0 function0, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        InterfaceC74590v.a.m234672f(interfaceC74590v, "App.Destinations.back.interaction", "back button click", MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, null, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m92535B(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m92536C(final DestinationCategoryQuery.Data data, final InterfaceC74590v interfaceC74590v, final InterfaceC53449i1<Boolean> interfaceC53449i1, final InterfaceC35841c interfaceC35841c, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function12, final Function1<? super LoginResultHandler, Unit> function13, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(714684040);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(714684040, i15, -1, "com.eg.shareduicomponents.destination.category.DestinationCategoryFiltersContainerConten (DestinationCategoryFilters.kt:190)");
            }
            C45611a1 c45611a1 = new C45611a1(C66892f0.m209693r(interfaceC3048aMo12172C, 0), C66892f0.m209693r(interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C45670z0.class), interfaceC4101i1M258235a, null, c45611a1, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12221Z();
            final C45670z0 c45670z0 = (C45670z0) abstractC4086d1M258242e;
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-2048411936);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(c45670z0);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(data, c45670z0, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(c45670z0.m143901J3(), null, interfaceC3048aMo12172C, 0, 1);
            InterfaceC53426d3 interfaceC53426d3M167615b2 = C53493s2.m167615b(c45670z0.m143899F3(), null, interfaceC3048aMo12172C, 0, 1);
            InterfaceC53426d3 interfaceC53426d3M167615b3 = C53493s2.m167615b(c45670z0.m143898E3(), null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(-2048399402);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c45670z0);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: gy1.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31024b0.m92539F(c45670z0, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O2, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM6667f = ScrollKt.m6667f(C2043r1.m7571f(companion, 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(953422929);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: gy1.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31024b0.m92540G(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15;
            m92594w(data, interfaceC74590v, (Function1) objMo12199O3, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT, 0);
            int i17 = (i16 >> 3) & 14;
            int i18 = i16 << 3;
            m92552S(interfaceC74590v, data.getDestinationCategory(), interfaceC53426d3M167615b, c45670z0, interfaceC35841c, function1, function13, interfaceC3048aMo12172C, (i18 & 458752) | (57344 & i18) | i17 | (i16 & 3670016));
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12799b());
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            AbstractC76863d<DeleteDestinationFromWishlistMutation.Data> abstractC76863dM92537D = m92537D(interfaceC53426d3M167615b2);
            AbstractC76863d<AddDestinationToWishlistMutation.Data> abstractC76863dM92538E = m92538E(interfaceC53426d3M167615b3);
            Function0<Unit> function0M143900G3 = c45670z0.m143900G3();
            int i19 = AbstractC76863d.f311893d;
            C45616c0.m143623i(interfaceC74590v, abstractC76863dM92537D, abstractC76863dM92538E, function12, function0M143900G3, interfaceC3048aMo12172C, (i19 << 6) | i17 | (i19 << 3) | ((i16 >> 6) & 7168), 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gy1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31024b0.m92541H(data, interfaceC74590v, interfaceC53449i1, interfaceC35841c, function1, function12, function13, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final AbstractC76863d<DeleteDestinationFromWishlistMutation.Data> m92537D(InterfaceC53426d3<? extends AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: E */
    public static final AbstractC76863d<AddDestinationToWishlistMutation.Data> m92538E(InterfaceC53426d3<? extends AbstractC76863d<AddDestinationToWishlistMutation.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: F */
    public static final InterfaceC53418c0 m92539F(C45670z0 c45670z0, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new d(c45670z0);
    }

    /* renamed from: G */
    public static final Unit m92540G(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m92541H(DestinationCategoryQuery.Data data, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, InterfaceC35841c interfaceC35841c, Function1 function1, Function1 function12, Function1 function13, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92536C(data, interfaceC74590v, interfaceC53449i1, interfaceC35841c, function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m92542I(final DestinationCategoryQuery.Data data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        DestinationCategoryQuery.DestinationCategory destinationCategory;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(104970008);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(104970008, i15, -1, "com.eg.shareduicomponents.destination.category.DestinationCategoryFiltersHeading (DestinationCategoryFilters.kt:337)");
            }
            if (data != null && (destinationCategory = data.getDestinationCategory()) != null) {
                destinationCategory.getBackgroundImage();
            }
            String strM143670O0 = C45622e0.m143670O0(data);
            interfaceC3048aMo12172C.mo12271u(-482647064);
            if (strM143670O0 != null) {
                AbstractC52073a.f fVar = new AbstractC52073a.f(EnumC52076d.f208150g, null, 0, null, 14, null);
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "DestinationFiltersTitle"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                interfaceC3048aMo12172C.mo12271u(775204815);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: gy1.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C31024b0.m92543J((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(strM143670O0, fVar, C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.f.f208130f << 3) | 27648, 32);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String strM143668N0 = C45622e0.m143668N0(data);
            if (strM143668N0 != null) {
                AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null);
                Modifier modifierM7352o2 = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "DestinationFiltersSubtitle"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                interfaceC3048aMo12172C.mo12271u(775219503);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: gy1.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C31024b0.m92544K((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(strM143668N0, dVar, C77028m.m241497e(modifierM7352o2, true, (Function1) objMo12199O2), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 27648, 32);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gy1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31024b0.m92545L(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m92543J(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m92544K(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m92545L(DestinationCategoryQuery.Data data, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92542I(data, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92546M(final p709wm.DestinationCategoryQuery.Data r32, final tz2.InterfaceC74590v r33, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gy1.C31024b0.m92546M(wm.d$d, tz2.v, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final boolean m92547N(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: O */
    public static final void m92548O(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: P */
    public static final Unit m92549P(InterfaceC74590v interfaceC74590v, DestinationCategoryQuery.Data data) {
        C68042r.m213549l(interfaceC74590v, C45622e0.m143744r(data));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m92550Q(float f14, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        C21063i c21063iM14158c = C3350x.m14158c(coordinates);
        InterfaceC3348w interfaceC3348wMo14055k0 = coordinates.mo14055k0();
        boolean z14 = false;
        int iM134845f = interfaceC3348wMo14055k0 != null ? C42769r.m134845f(interfaceC3348wMo14055k0.mo14052b()) : 0;
        float fM61933r = c21063iM14158c.m61933r() / f14;
        float fM61924i = c21063iM14158c.m61924i() / f14;
        if (fM61933r < iM134845f && fM61924i > 0.0f) {
            z14 = true;
        }
        if (z14 != m92547N(interfaceC53449i1)) {
            m92548O(interfaceC53449i1, z14);
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(m92547N(interfaceC53449i1)));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m92551R(DestinationCategoryQuery.Data data, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92546M(data, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m92552S(final InterfaceC74590v interfaceC74590v, final DestinationCategoryQuery.DestinationCategory destinationCategory, final InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, final C45670z0 c45670z0, final InterfaceC35841c interfaceC35841c, final Function1<? super String, Unit> function1, final Function1<? super LoginResultHandler, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        Function1<? super String, Unit> function13;
        Function1<? super LoginResultHandler, Unit> function14;
        InterfaceC3048a interfaceC3048a2;
        DestinationCategoryQuery.Interaction interaction;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1186715057);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(destinationCategory) ? 32 : 16;
        }
        InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d32 = interfaceC53426d3;
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d32) ? 256 : 128;
        }
        C45670z0 c45670z02 = c45670z0;
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c45670z02) ? 2048 : 1024;
        }
        InterfaceC35841c interfaceC35841c2 = interfaceC35841c;
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            function13 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 131072 : 65536;
        } else {
            function13 = function1;
        }
        if ((1572864 & i14) == 0) {
            function14 = function12;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            function14 = function12;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1186715057, i15, -1, "com.eg.shareduicomponents.destination.category.ExploreAllGuidesFilterCard (DestinationCategoryFilters.kt:273)");
            }
            final ClientSideAnalytics clientSideAnalytics = (destinationCategory == null || (interaction = destinationCategory.getInteraction()) == null) ? null : interaction.getClientSideAnalytics();
            interfaceC3048aMo12172C.mo12271u(1193456315);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1193457851);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7561E = C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM7561E, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 2, null), "FiltersCardList");
            interfaceC3048aMo12172C.mo12271u(1193469165);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: gy1.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31024b0.m92557X(interfaceC53449i12, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O3);
            String referrerId = clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null;
            if (referrerId == null) {
                referrerId = "";
            }
            String str = referrerId;
            ComposableSize composableSize = new ComposableSize(m92553T(interfaceC53449i1), m92555V(interfaceC53449i12));
            interfaceC3048aMo12172C.mo12271u(1193482876);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: gy1.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31024b0.m92558Y(interfaceC74590v, clientSideAnalytics);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, str, composableSize, false, false, true, null, (Function0) objMo12199O4, 44, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245735z);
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
            List<DestinationCategoryQuery.Card> listM252472b = destinationCategory != null ? destinationCategory.m252472b() : null;
            interfaceC3048aMo12172C.mo12271u(-2113927499);
            if (listM252472b != null) {
                int i17 = 0;
                for (Object obj : listM252472b) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        C41063f.m123537x();
                    }
                    DestinationCategoryQuery.Card card = (DestinationCategoryQuery.Card) obj;
                    int i19 = i15 << 6;
                    Function1<? super LoginResultHandler, Unit> function15 = function14;
                    ClientSideAnalytics clientSideAnalytics2 = clientSideAnalytics;
                    m92561a0(card, clientSideAnalytics2, i17 == destinationCategory.m252472b().size() - 1, interfaceC53426d32, C84365g0.m265579i(card.getDestinationRecommendationCard()), c45670z02, interfaceC35841c2, function13, function15, interfaceC3048aMo12172C, ((i15 << 3) & 7168) | (i19 & 458752) | (i19 & 3670016) | (i19 & 29360128) | (i19 & 234881024));
                    interfaceC53426d32 = interfaceC53426d3;
                    c45670z02 = c45670z0;
                    interfaceC35841c2 = interfaceC35841c;
                    function13 = function1;
                    i17 = i18;
                    clientSideAnalytics = clientSideAnalytics2;
                    function14 = function12;
                }
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gy1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C31024b0.m92559Z(interfaceC74590v, destinationCategory, interfaceC53426d3, c45670z0, interfaceC35841c, function1, function12, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final int m92553T(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: U */
    public static final void m92554U(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: V */
    public static final int m92555V(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: W */
    public static final void m92556W(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: X */
    public static final Unit m92557X(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m92556W(interfaceC53449i1, C42769r.m134846g(layoutCoordinates.mo14052b()));
        m92554U(interfaceC53449i12, C42769r.m134845f(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m92558Y(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m92559Z(InterfaceC74590v interfaceC74590v, DestinationCategoryQuery.DestinationCategory destinationCategory, InterfaceC53426d3 interfaceC53426d3, C45670z0 c45670z0, InterfaceC35841c interfaceC35841c, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92552S(interfaceC74590v, destinationCategory, interfaceC53426d3, c45670z0, interfaceC35841c, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m92561a0(@NotNull final DestinationCategoryQuery.Card card, final ClientSideAnalytics clientSideAnalytics, final boolean z14, @NotNull final InterfaceC53426d3<? extends Map<String, Boolean>> savedDestinations, final WishlistButton wishlistButton, @NotNull final C45670z0 wishlistViewModel, @NotNull final InterfaceC35841c forceRefresh, @NotNull final Function1<? super String, Unit> onTravelGuideClick, @NotNull final Function1<? super LoginResultHandler, Unit> onLoginFlow, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z15;
        final DestinationRecommendationAnalytics destinationRecommendationAnalytics;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(savedDestinations, "savedDestinations");
        Intrinsics.checkNotNullParameter(wishlistViewModel, "wishlistViewModel");
        Intrinsics.checkNotNullParameter(forceRefresh, "forceRefresh");
        Intrinsics.checkNotNullParameter(onTravelGuideClick, "onTravelGuideClick");
        Intrinsics.checkNotNullParameter(onLoginFlow, "onLoginFlow");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1590177365);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        } else {
            z15 = z14;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(savedDestinations) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(wishlistButton) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(wishlistViewModel) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(forceRefresh) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTravelGuideClick) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLoginFlow) ? 67108864 : 33554432;
        }
        int i16 = i15;
        if ((38347923 & i16) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1590177365, i16, -1, "com.eg.shareduicomponents.destination.category.FiltersCard (DestinationCategoryFilters.kt:420)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143701c1 = C45622e0.m143701c1(card);
            DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143702d = C45622e0.m143702d(C45622e0.m143699c(card));
            interfaceC3048aMo12172C.mo12271u(1292552697);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1292554233);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            Ref.FloatRef floatRef = new Ref.FloatRef();
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "DestinationFiltersCards");
            interfaceC3048aMo12172C.mo12271u(1292562642);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: gy1.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31024b0.m92571f0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O3, 1, null);
            interfaceC3048aMo12172C.mo12271u(1292565611);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: gy1.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31024b0.m92573g0(interfaceC53449i1, interfaceC53449i12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM241498f, (Function1) objMo12199O4);
            String referrerId = destinationRecommendationAnalyticsM143701c1.getReferrerId();
            ComposableSize composableSize = new ComposableSize(m92563b0(interfaceC53449i1), m92567d0(interfaceC53449i12));
            interfaceC3048aMo12172C.mo12271u(1292576925);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(destinationRecommendationAnalyticsM143701c1) | ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | interfaceC3048aMo12172C.mo12203Q(wishlistButton);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                final boolean z16 = z15;
                destinationRecommendationAnalytics = destinationRecommendationAnalyticsM143702d;
                Function0 function0 = new Function0() { // from class: gy1.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31024b0.m92575h0(tracking, destinationRecommendationAnalyticsM143701c1, z16, clientSideAnalytics, wishlistButton);
                    }
                };
                tracking = tracking;
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O5 = function0;
            } else {
                destinationRecommendationAnalytics = destinationRecommendationAnalyticsM143702d;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, referrerId, composableSize, false, false, true, null, (Function0) objMo12199O5, 44, null);
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-1312812230, true, new e(card, floatRef, wishlistButton, savedDestinations, wishlistViewModel, contextInputM209675E, tracking, forceRefresh, onLoginFlow), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null);
            interfaceC3048aMo12172C.mo12271u(1292706683);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(destinationRecommendationAnalytics) | ((29360128 & i16) == 8388608) | interfaceC3048aMo12172C.mo12203Q(card);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function0() { // from class: gy1.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31024b0.m92577i0(tracking, destinationRecommendationAnalytics, onTravelGuideClick, card);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46018h(eGDSCardAttributes, modifierM245735z, (Function0) objMo12199O6, interfaceC3048a2, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gy1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31024b0.m92579j0(card, clientSideAnalytics, z14, savedDestinations, wishlistButton, wishlistViewModel, forceRefresh, onTravelGuideClick, onLoginFlow, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: b0 */
    public static final int m92563b0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: c0 */
    public static final void m92565c0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: d0 */
    public static final int m92567d0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: e0 */
    public static final void m92569e0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: f0 */
    public static final Unit m92571f0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m92573g0(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m92565c0(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m92569e0(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m92575h0(InterfaceC74590v interfaceC74590v, DestinationRecommendationAnalytics destinationRecommendationAnalytics, boolean z14, ClientSideAnalytics clientSideAnalytics, WishlistButton wishlistButton) {
        ClientSideAnalytics analytics;
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, null);
        if (z14) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        if (wishlistButton != null && (analytics = wishlistButton.getAnalytics()) != null) {
            C45622e0.m143643B1(interfaceC74590v, analytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m92577i0(InterfaceC74590v interfaceC74590v, DestinationRecommendationAnalytics destinationRecommendationAnalytics, Function1 function1, DestinationCategoryQuery.Card card) {
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, null);
        function1.invoke(C45622e0.m143699c(card).getResource().getValue());
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m92579j0(DestinationCategoryQuery.Card card, ClientSideAnalytics clientSideAnalytics, boolean z14, InterfaceC53426d3 interfaceC53426d3, WishlistButton wishlistButton, C45670z0 c45670z0, InterfaceC35841c interfaceC35841c, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92561a0(card, clientSideAnalytics, z14, interfaceC53426d3, wishlistButton, c45670z0, interfaceC35841c, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final void m92581k0(final Modifier modifier, Function0<Unit> function0, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final Function0<Unit> function02;
        final InterfaceC53449i1<String> interfaceC53449i12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(894349932);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
            interfaceC53449i12 = interfaceC53449i1;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(894349932, i15, -1, "com.eg.shareduicomponents.destination.category.Toolbar (DestinationCategoryFilters.kt:253)");
            }
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            function02 = function0;
            interfaceC53449i12 = interfaceC53449i1;
            C88926f.m279426d(null, function02, C31020a.f116102a.m92515a(), null, null, interfaceC53449i12, interfaceC3048aMo12172C, (i15 & 112) | 390 | ((i15 << 9) & 458752), 24);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gy1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31024b0.m92583l0(modifier, function02, interfaceC53449i12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l0 */
    public static final Unit m92583l0(Modifier modifier, Function0 function0, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m92581k0(modifier, function0, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92594w(final p709wm.DestinationCategoryQuery.Data r18, final tz2.InterfaceC74590v r19, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gy1.C31024b0.m92594w(wm.d$d, tz2.v, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m92595x(DestinationCategoryQuery.Data data, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92594w(data, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e3  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92596y(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p709wm.DestinationCategoryQuery.Data>> r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r24, iz2.InterfaceC35841c r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ly1.LoginResultHandler, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gy1.C31024b0.m92596y(n0.d3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, iz2.c, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m92597z(InterfaceC53426d3 interfaceC53426d3, Function1 function1, Function0 function0, InterfaceC35841c interfaceC35841c, Function1 function12, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m92596y(interfaceC53426d3, function1, function0, interfaceC35841c, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
