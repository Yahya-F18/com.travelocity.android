package iu2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.grid.C2099c;
import androidx.compose.foundation.lazy.grid.C2108g0;
import androidx.compose.foundation.lazy.grid.InterfaceC2100c0;
import androidx.compose.foundation.lazy.grid.InterfaceC2119o;
import androidx.compose.foundation.lazy.grid.InterfaceC2121q;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import du3.C23268a;
import fv2.InterfaceC28089c;
import io.ably.lib.transport.Defaults;
import iu2.C35636x0;
import iu2.GalleryToggleIcons;
import iu2.InterfaceC35609k;
import iu2.InterfaceC35613m;
import iz2.InterfaceC35841c;
import java.util.List;
import ju2.C38161c;
import ju2.C38169k;
import k50.TripsUIClickstreamAnalytics;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ku2.EnumC42182a;
import md0.uq4;
import md0.vr0;
import mv2.C53253h;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pq1.C60875j;
import pt2.InterfaceC60972b;
import t50.TripsUIButton;
import uz2.AbstractC76863d;
import v60.SharedUIAndroid_TripItemImageGalleryQuery;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import x60.RetryButton;
import xv3.InterfaceC84103o0;

/* compiled from: TripsUIImageGallerySheet.kt */
@Metadata(m122959d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a?\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010 \u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b \u0010!\u001ae\u0010,\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010$\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020%2\u001c\b\u0002\u0010+\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\n0(H\u0007¢\u0006\u0004\b,\u0010-\u001a3\u00102\u001a\u00020\n2\u0006\u0010/\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u00101\u001a\u000200H\u0007¢\u0006\u0004\b2\u00103\u001a\u001b\u00106\u001a\u00020\n*\u0002042\u0006\u00105\u001a\u00020\u0019H\u0002¢\u0006\u0004\b6\u00107\u001aA\u00108\u001a\u00020\n*\u0002042\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\b2\u001c\b\u0002\u0010+\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\n0(H\u0002¢\u0006\u0004\b8\u00109\"\u0015\u0010=\u001a\u00020\u0019*\u00020:8F¢\u0006\u0006\u001a\u0004\b;\u0010<\"\u0015\u0010A\u001a\u00020>*\u00020:8F¢\u0006\u0006\u001a\u0004\b?\u0010@\"\u0017\u0010E\u001a\u0004\u0018\u00010\u0019*\u00020B8F¢\u0006\u0006\u001a\u0004\bC\u0010D\"\u0017\u0010H\u001a\u0004\u0018\u00010)*\u00020B8F¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006K²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\u000e\u0010I\u001a\u0004\u0018\u00010\u00198\nX\u008a\u0084\u0002²\u0006\u000e\u0010J\u001a\u00020B8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\u000e\u0010I\u001a\u0004\u0018\u00010\u00198\nX\u008a\u0084\u0002²\u0006\u000e\u0010J\u001a\u00020B8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lv60/a$b;", "state", "Liu2/n;", "galleryViewModel", "Liz2/c;", "forceRefresh", "Lku2/a;", "initialLayout", "", "T", "(Ln0/d3;Liu2/n;Liz2/c;Lku2/a;Landroidx/compose/runtime/a;II)V", "Liu2/m;", "uiState", "galleryLayoutType", "Lkotlin/Function0;", "onErrorView", "L", "(Liu2/m;Liu2/n;Lku2/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "O", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "G", "", TextNodeElement.JSON_PROPERTY_TEXT, "R", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Liu2/m$d;", "retry", "viewModel", "I", "(Liu2/m$d;Liu2/n;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Liu2/m$b;", "gallery", "galleryListType", "Ll2/h;", "cellSpacing", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "Lkotlin/Function2;", "Lk50/c;", "Liu2/k;", "trackEvent", "A", "(Liu2/m$b;Landroidx/compose/ui/Modifier;Lku2/a;Liu2/n;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Liu2/l;", "floatingButton", "Lwt2/b;", "navigator", Defaults.ABLY_VERSION_PARAM, "(Liu2/l;Liu2/n;Landroidx/compose/ui/Modifier;Lwt2/b;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/lazy/grid/c0;", "title", "h0", "(Landroidx/compose/foundation/lazy/grid/c0;Ljava/lang/String;)V", "j0", "(Landroidx/compose/foundation/lazy/grid/c0;Liu2/m$b;Lku2/a;Lkotlin/jvm/functions/Function2;)V", "Lpt2/b$a;", "g0", "(Lpt2/b$a;)Ljava/lang/String;", "url", "", "e0", "(Lpt2/b$a;)Z", "openExternally", "Liu2/e$b;", "f0", "(Liu2/e$b;)Ljava/lang/String;", "token", "d0", "(Liu2/e$b;)Lk50/c;", "clickStreamAnalytics", "toast", "galleryLayout", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iu2.x0 */
/* loaded from: classes2.dex */
public final class C35636x0 {

    /* compiled from: TripsUIImageGallerySheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.gallery.TripsUIImageGallerySheetKt$ImageGalleryContent$2$1", m123675f = "TripsUIImageGallerySheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: iu2.x0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f136240d;

        /* renamed from: e */
        public final /* synthetic */ Function2<TripsUIClickstreamAnalytics, InterfaceC35609k, Unit> f136241e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC35613m.Gallery f136242f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super TripsUIClickstreamAnalytics, ? super InterfaceC35609k, Unit> function2, InterfaceC35613m.Gallery gallery, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f136241e = function2;
            this.f136242f = gallery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f136241e, this.f136242f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f136240d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f136241e.invoke(this.f136242f.getImpressionAnalytics(), InterfaceC35609k.b.f136138a);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIImageGallerySheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.gallery.TripsUIImageGallerySheetKt$ImageGalleryRetry$1$1", m123675f = "TripsUIImageGallerySheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: iu2.x0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f136243d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC35613m.Retry f136244e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC35615n f136245f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC35613m.Retry retry, InterfaceC35615n interfaceC35615n, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f136244e = retry;
            this.f136245f = interfaceC35615n;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f136244e, this.f136245f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f136243d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = this.f136244e.getData().getImpressionAnalytics().getClientSideImpressionEventAnalytics();
            InterfaceC35615n interfaceC35615n = this.f136245f;
            String referrerId = clientSideImpressionEventAnalytics.getReferrerId();
            String linkName = clientSideImpressionEventAnalytics.getLinkName();
            if (linkName == null) {
                linkName = "";
            }
            interfaceC35615n.mo106342a(new ClientSideAnalytics(linkName, referrerId, vr0.f205001h));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIImageGallerySheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.gallery.TripsUIImageGallerySheetKt$ShowEmptyImageGalleryToast$1$1", m123675f = "TripsUIImageGallerySheet.kt", m123676l = {297}, m123677m = "invokeSuspend")
    /* renamed from: iu2.x0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f136246d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f136247e;

        /* renamed from: f */
        public final /* synthetic */ String f136248f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2749h3 c2749h3, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f136247e = c2749h3;
            this.f136248f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f136247e, this.f136248f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f136246d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.f136247e;
                String str = this.f136248f;
                this.f136246d = 1;
                if (C2749h3.m10859e(c2749h3, str, null, null, this, 6, null) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIImageGallerySheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.gallery.TripsUIImageGallerySheetKt$TripsUIImageGallerySheet$1$1", m123675f = "TripsUIImageGallerySheet.kt", m123676l = {100}, m123677m = "invokeSuspend")
    /* renamed from: iu2.x0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f136249d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC35615n f136250e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<SharedUIAndroid_TripItemImageGalleryQuery.Data>> f136251f;

        /* compiled from: TripsUIImageGallerySheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: iu2.x0$d$a */
        public /* synthetic */ class a extends AdaptedFunctionReference implements Function2<AbstractC76863d<? extends SharedUIAndroid_TripItemImageGalleryQuery.Data>, Continuation<? super Unit>, Object>, SuspendFunction {
            public a(Object obj) {
                super(2, obj, InterfaceC35615n.class, "mapToUIState", "mapToUIState(Lcom/eg/shareduicore/services/EGResult;)V", 4);
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AbstractC76863d<SharedUIAndroid_TripItemImageGalleryQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return d.m106438x((InterfaceC35615n) this.receiver, abstractC76863d, continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC35615n interfaceC35615n, InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripItemImageGalleryQuery.Data>> interfaceC53426d3, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f136250e = interfaceC35615n;
            this.f136251f = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: w */
        public static final AbstractC76863d m106437w(InterfaceC53426d3 interfaceC53426d3) {
            return (AbstractC76863d) interfaceC53426d3.getValue();
        }

        /* renamed from: x */
        public static final /* synthetic */ Object m106438x(InterfaceC35615n interfaceC35615n, AbstractC76863d abstractC76863d, Continuation continuation) {
            interfaceC35615n.mo106344c(abstractC76863d);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f136250e, this.f136251f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f136249d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC53426d3<AbstractC76863d<SharedUIAndroid_TripItemImageGalleryQuery.Data>> interfaceC53426d3 = this.f136251f;
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new Function0() { // from class: iu2.y0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35636x0.d.m106437w(interfaceC53426d3);
                    }
                });
                a aVar = new a(this.f136250e);
                this.f136249d = 1;
                if (C5608k.m25696k(interfaceC5604iM167632s, aVar, this) == objM68194g) {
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIImageGallerySheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iu2.x0$e */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Unit> {
        public e(Object obj) {
            super(0, obj, InterfaceC35615n.class, "dismiss", "dismiss()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((InterfaceC35615n) this.receiver).dismiss();
        }
    }

    /* compiled from: TripsUIImageGallerySheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iu2.x0$f */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {
        public f(Object obj) {
            super(0, obj, InterfaceC35615n.class, "dismiss", "dismiss()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((InterfaceC35615n) this.receiver).dismiss();
        }
    }

    /* compiled from: TripsUIImageGallerySheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: iu2.x0$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC35615n f136252d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<InterfaceC35613m> f136253e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<GalleryToggleIcons.GalleryLayoutToggleIcon> f136254f;

        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC35615n interfaceC35615n, InterfaceC53426d3<? extends InterfaceC35613m> interfaceC53426d3, InterfaceC53449i1<GalleryToggleIcons.GalleryLayoutToggleIcon> interfaceC53449i1) {
            this.f136252d = interfaceC35615n;
            this.f136253e = interfaceC53426d3;
            this.f136254f = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m106441h() {
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m106442g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-605563976, i14, -1, "com.eg.shareduicomponents.trips.gallery.TripsUIImageGallerySheet.<anonymous> (TripsUIImageGallerySheet.kt:148)");
            }
            InterfaceC35613m interfaceC35613mM106392U = C35636x0.m106392U(this.f136253e);
            InterfaceC35615n interfaceC35615n = this.f136252d;
            EnumC42182a type = C35636x0.m106395X(this.f136254f).getType();
            interfaceC3048a.mo12271u(754774851);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: iu2.z0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35636x0.g.m106441h();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C35636x0.m106383L(interfaceC35613mM106392U, interfaceC35615n, type, (Function0) objMo12199O, interfaceC3048a, 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m106442g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsUIImageGallerySheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iu2.x0$h */
    public /* synthetic */ class h {

        /* renamed from: a */
        public static final /* synthetic */ int[] f136255a;

        static {
            int[] iArr = new int[EnumC42182a.values().length];
            try {
                iArr[EnumC42182a.f167301e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC42182a.f167302f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f136255a = iArr;
        }
    }

    /* compiled from: TripsUIImageGallerySheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iu2.x0$i */
    public static final class i implements Function3<InterfaceC2119o, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f136256d;

        public i(String str) {
            this.f136256d = str;
        }

        /* renamed from: a */
        public final void m106443a(InterfaceC2119o item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1330117587, i14, -1, "com.eg.shareduicomponents.trips.gallery.groupHeader.<anonymous> (TripsUIImageGallerySheet.kt:468)");
            }
            C38161c.m114330c(this.f136256d, null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, InterfaceC3048a interfaceC3048a, Integer num) {
            m106443a(interfaceC2119o, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyGridDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: iu2.x0$j */
    public static final class j extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function2 f136257d;

        /* renamed from: e */
        public final /* synthetic */ List f136258e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Function2 function2, List list) {
            super(1);
            this.f136257d = function2;
            this.f136258e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @NotNull
        public final Object invoke(int i14) {
            return this.f136257d.invoke(Integer.valueOf(i14), this.f136258e.get(i14));
        }
    }

    /* compiled from: LazyGridDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: iu2.x0$k */
    public static final class k extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f136259d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(List list) {
            super(1);
            this.f136259d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f136259d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyGridDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/grid/o;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/o;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: iu2.x0$l */
    public static final class l extends Lambda implements Function4<InterfaceC2119o, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f136260d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC35613m.Gallery f136261e;

        /* renamed from: f */
        public final /* synthetic */ EnumC42182a f136262f;

        /* renamed from: g */
        public final /* synthetic */ Function2 f136263g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(List list, InterfaceC35613m.Gallery gallery, EnumC42182a enumC42182a, Function2 function2) {
            super(4);
            this.f136260d = list;
            this.f136261e = gallery;
            this.f136262f = enumC42182a;
            this.f136263g = function2;
        }

        /* renamed from: a */
        public final void m106444a(@NotNull InterfaceC2119o interfaceC2119o, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            float fM48461s5;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2119o) ? 4 : 2) | i15;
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
                C3049b.m12472S(1229287273, i16, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:498)");
            }
            GalleryMedia galleryMedia = (GalleryMedia) this.f136260d.get(i14);
            interfaceC3048a.mo12271u(406764375);
            if (i14 == this.f136261e.m106337b().size() - 1) {
                interfaceC3048a.mo12271u(406801915);
                fM48461s5 = C18518c.f60317a.m48509y5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(705861251);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            float f14 = fM48461s5;
            EnumC42182a enumC42182a = this.f136262f;
            EnumC42182a enumC42182a2 = EnumC42182a.f167301e;
            boolean z14 = enumC42182a == enumC42182a2;
            boolean z15 = z14;
            C38169k.m114340h(galleryMedia, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, f14, 7, null), "gallery-item-tag"), this.f136262f, z15, enumC42182a == enumC42182a2 && i14 != 0, false, this.f136261e.getCarouselSheet(), this.f136263g, interfaceC3048a, 0, 32);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m106444a(interfaceC2119o, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0120  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m106372A(@org.jetbrains.annotations.NotNull final iu2.InterfaceC35613m.Gallery r26, androidx.compose.p019ui.Modifier r27, ku2.EnumC42182a r28, @org.jetbrains.annotations.NotNull final iu2.InterfaceC35615n r29, float r30, float r31, kotlin.jvm.functions.Function2<? super k50.TripsUIClickstreamAnalytics, ? super iu2.InterfaceC35609k, kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iu2.C35636x0.m106372A(iu2.m$b, androidx.compose.ui.Modifier, ku2.a, iu2.n, float, float, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m106373B(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics, InterfaceC35609k interfaceC35609k) {
        Intrinsics.checkNotNullParameter(interfaceC35609k, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m106374C(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m106375D(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m106376E(InterfaceC35613m.Gallery gallery, EnumC42182a enumC42182a, Function2 function2, InterfaceC2100c0 LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        m106413h0(LazyVerticalGrid, gallery.getTitle());
        m106417j0(LazyVerticalGrid, gallery, enumC42182a, function2);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m106377F(InterfaceC35613m.Gallery gallery, Modifier modifier, EnumC42182a enumC42182a, InterfaceC35615n interfaceC35615n, float f14, float f15, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106372A(gallery, modifier, enumC42182a, interfaceC35615n, f14, f15, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m106378G(Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-606064678);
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
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-606064678, i16, -1, "com.eg.shareduicomponents.trips.gallery.ImageGalleryItemSkeleton (TripsUIImageGallerySheet.kt:276)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EnumC21639b enumC21639b = EnumC21639b.f74830d;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C60875j.m190233i(null, enumC21639b, 0.0f, c18518c.m48207M4(interfaceC3048a2, i18), 0.0f, Float.valueOf(1.0f), false, null, interfaceC3048a2, 196656, 213);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48349e5(interfaceC3048a2, i18)), interfaceC3048a2, 0);
            C18449p0.m46231a(EnumC21643f.f74847e, EnumC21639b.f74831e, null, interfaceC3048a2, 54, 4);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48144E5(interfaceC3048a2, i18)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iu2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35636x0.m106379H(modifier3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m106379H(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106378G(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01bd A[LOOP:0: B:76:0x01b7->B:78:0x01bd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0273  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m106380I(@org.jetbrains.annotations.NotNull final iu2.InterfaceC35613m.Retry r26, @org.jetbrains.annotations.NotNull final iu2.InterfaceC35615n r27, androidx.compose.p019ui.Modifier r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iu2.C35636x0.m106380I(iu2.m$d, iu2.n, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J */
    public static final Unit m106381J(RetryButton.Button button, InterfaceC35615n interfaceC35615n, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        ClientSideAnalytics clientSideAnalytics;
        RetryButton.Analytics analytics = button.getAnalytics();
        if (analytics != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            interfaceC35615n.mo106342a(clientSideAnalytics);
        }
        interfaceC35615n.mo106348g();
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m106382K(InterfaceC35613m.Retry retry, InterfaceC35615n interfaceC35615n, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106380I(retry, interfaceC35615n, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0147  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m106383L(final iu2.InterfaceC35613m r13, final iu2.InterfaceC35615n r14, ku2.EnumC42182a r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iu2.C35636x0.m106383L(iu2.m, iu2.n, ku2.a, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m106384M(InterfaceC35615n interfaceC35615n, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics, InterfaceC35609k eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        interfaceC35615n.mo106347f(tripsUIClickstreamAnalytics, eventType);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m106385N(InterfaceC35613m interfaceC35613m, InterfaceC35615n interfaceC35615n, EnumC42182a enumC42182a, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106383L(interfaceC35613m, interfaceC35615n, enumC42182a, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m106386O(Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1703607955);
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
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1703607955, i16, -1, "com.eg.shareduicomponents.trips.gallery.ImageGallerySkeleton (TripsUIImageGallerySheet.kt:252)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(C3519q2.m15206a(modifier3, "loading-content-tag"), C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12271u(1230158762);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: iu2.s0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35636x0.m106387P((InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM7348k, null, null, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 100663296, 254);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iu2.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35636x0.m106388Q(modifier3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m106387P(InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C35591b.f136061a.m106272a(), 3, null);
        for (int i14 = 0; i14 < 3; i14++) {
            InterfaceC2252x.m8447f(LazyColumn, Integer.valueOf(i14), null, C35591b.f136061a.m106273b(), 2, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m106388Q(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106386O(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m106389R(@NotNull final String text, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1597144565);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1597144565, i15, -1, "com.eg.shareduicomponents.trips.gallery.ShowEmptyImageGalleryToast (TripsUIImageGallerySheet.kt:293)");
            }
            C2749h3 c2749h3M167048d = C53253h.m167048d(interfaceC3048aMo12172C, 0);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1713188314);
            boolean zMo12268t = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12268t(c2749h3M167048d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(c2749h3M167048d, text, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iu2.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35636x0.m106390S(text, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m106390S(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106389R(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017c  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m106391T(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<v60.SharedUIAndroid_TripItemImageGalleryQuery.Data>> r39, @org.jetbrains.annotations.NotNull final iu2.InterfaceC35615n r40, iz2.InterfaceC35841c r41, ku2.EnumC42182a r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iu2.C35636x0.m106391T(n0.d3, iu2.n, iz2.c, ku2.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: U */
    public static final InterfaceC35613m m106392U(InterfaceC53426d3<? extends InterfaceC35613m> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: V */
    public static final Unit m106393V(InterfaceC53426d3 interfaceC53426d3, InterfaceC35615n interfaceC35615n, InterfaceC35841c interfaceC35841c, EnumC42182a enumC42182a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106391T(interfaceC53426d3, interfaceC35615n, interfaceC35841c, enumC42182a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final String m106394W(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: X */
    public static final GalleryToggleIcons.GalleryLayoutToggleIcon m106395X(InterfaceC53449i1<GalleryToggleIcons.GalleryLayoutToggleIcon> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: Y */
    public static final void m106396Y(InterfaceC53449i1<GalleryToggleIcons.GalleryLayoutToggleIcon> interfaceC53449i1, GalleryToggleIcons.GalleryLayoutToggleIcon galleryLayoutToggleIcon) {
        interfaceC53449i1.setValue(galleryLayoutToggleIcon);
    }

    /* renamed from: Z */
    public static final Unit m106397Z(InterfaceC35615n interfaceC35615n, GalleryToggleIcons.GalleryLayoutToggleIcon galleryLayoutToggleIcon, GalleryToggleIcons.GalleryLayoutToggleIcon galleryLayoutToggleIcon2, InterfaceC53449i1 interfaceC53449i1) {
        interfaceC35615n.mo106347f(m106405d0(m106395X(interfaceC53449i1)), InterfaceC35609k.c.f136139a);
        if (m106395X(interfaceC53449i1).getType() != EnumC42182a.f167301e) {
            galleryLayoutToggleIcon = galleryLayoutToggleIcon2;
        }
        m106396Y(interfaceC53449i1, galleryLayoutToggleIcon);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final TripsUIClickstreamAnalytics m106405d0(@NotNull GalleryToggleIcons.GalleryLayoutToggleIcon galleryLayoutToggleIcon) {
        Intrinsics.checkNotNullParameter(galleryLayoutToggleIcon, "<this>");
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = galleryLayoutToggleIcon.getButton().getClickstreamAnalytics();
        if (clickstreamAnalytics != null) {
            return clickstreamAnalytics.getTripsUIClickstreamAnalytics();
        }
        return null;
    }

    /* renamed from: e0 */
    public static final boolean m106407e0(@NotNull InterfaceC60972b.Link link) {
        Intrinsics.checkNotNullParameter(link, "<this>");
        return link.getTarget() == uq4.f202406g;
    }

    /* renamed from: f0 */
    public static final String m106409f0(@NotNull GalleryToggleIcons.GalleryLayoutToggleIcon galleryLayoutToggleIcon) {
        Intrinsics.checkNotNullParameter(galleryLayoutToggleIcon, "<this>");
        TripsUIButton.Icon icon = galleryLayoutToggleIcon.getButton().getIcon();
        if (icon != null) {
            return icon.getIcon().getToken();
        }
        return null;
    }

    @NotNull
    /* renamed from: g0 */
    public static final String m106411g0(@NotNull InterfaceC60972b.Link link) {
        Intrinsics.checkNotNullParameter(link, "<this>");
        return link.getResource().getUri().getValue();
    }

    /* renamed from: h0 */
    public static final void m106413h0(InterfaceC2100c0 interfaceC2100c0, String str) {
        InterfaceC2100c0.m7824c(interfaceC2100c0, null, new Function1() { // from class: iu2.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C35636x0.m106415i0((InterfaceC2121q) obj);
            }
        }, null, C76975c.m241306c(1330117587, true, new i(str)), 5, null);
    }

    /* renamed from: i0 */
    public static final C2099c m106415i0(InterfaceC2121q item) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        return C2099c.m7817a(C2108g0.m7849a(item.mo7866a()));
    }

    /* renamed from: j0 */
    public static final void m106417j0(InterfaceC2100c0 interfaceC2100c0, InterfaceC35613m.Gallery gallery, EnumC42182a enumC42182a, Function2<? super TripsUIClickstreamAnalytics, ? super InterfaceC35609k, Unit> function2) {
        List<GalleryMedia> listM106337b = gallery.m106337b();
        interfaceC2100c0.mo7827i(listM106337b.size(), new j(new Function2() { // from class: iu2.o0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C35636x0.m106419k0(((Integer) obj).intValue(), (GalleryMedia) obj2);
            }
        }, listM106337b), null, new k(listM106337b), C76975c.m241306c(1229287273, true, new l(listM106337b, gallery, enumC42182a, function2)));
    }

    /* renamed from: k0 */
    public static final Object m106419k0(int i14, GalleryMedia item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getUrl() + i14;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0131  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m106430v(@org.jetbrains.annotations.NotNull final iu2.ImageGalleryFloatingButton r26, @org.jetbrains.annotations.NotNull final iu2.InterfaceC35615n r27, androidx.compose.p019ui.Modifier r28, wt2.InterfaceC80867b r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iu2.C35636x0.m106430v(iu2.l, iu2.n, androidx.compose.ui.Modifier, wt2.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m106431w(InterfaceC28089c interfaceC28089c) {
        interfaceC28089c.resetState();
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m106432x(ImageGalleryFloatingButton imageGalleryFloatingButton, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = imageGalleryFloatingButton.getButton().getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m106433y(ImageGalleryFloatingButton imageGalleryFloatingButton, InterfaceC35615n interfaceC35615n, InterfaceC80867b interfaceC80867b, InterfaceC28089c interfaceC28089c) {
        InterfaceC60972b action = imageGalleryFloatingButton.getAction();
        if (action != null) {
            interfaceC35615n.mo106342a(action.getAnalytics());
            if (action instanceof InterfaceC60972b.Link) {
                InterfaceC60972b.Link link = (InterfaceC60972b.Link) action;
                interfaceC80867b.navigate(new InterfaceC80868c.e(m106411g0(link), m106407e0(link), false, false, false, 28, null));
            } else {
                if (!(action instanceof InterfaceC60972b.TripsViewPackage)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (interfaceC28089c != null) {
                    interfaceC28089c.execute();
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m106434z(ImageGalleryFloatingButton imageGalleryFloatingButton, InterfaceC35615n interfaceC35615n, Modifier modifier, InterfaceC80867b interfaceC80867b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106430v(imageGalleryFloatingButton, interfaceC35615n, modifier, interfaceC80867b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
