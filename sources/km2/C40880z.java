package km2;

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
import androidx.compose.foundation.lazy.grid.C2099c;
import androidx.compose.foundation.lazy.grid.C2108g0;
import androidx.compose.foundation.lazy.grid.InterfaceC2100c0;
import androidx.compose.foundation.lazy.grid.InterfaceC2119o;
import androidx.compose.foundation.lazy.grid.InterfaceC2121q;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import b22.C5886h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import dm2.C22464h0;
import du3.C23268a;
import fm2.AbstractC27554c;
import gm2.EnumC30350d;
import gm2.EnumC30361o;
import gm2.EnumC30365s;
import gm2.ProductGalleryAnalyticsData;
import gm2.ProductGroupImage;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.FontWeight;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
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
import kotlin.text.StringsKt;
import lm2.C44377d;
import lm2.C44381h;
import lm2.C44384k;
import md0.ProductIdentifierInput;
import mo.RandomAccessOneQuery;
import org.jetbrains.annotations.NotNull;
import p214em.ProductVideoCreator;
import p214em.ProductVideoInfo;
import p307i2.C33519j;
import p396l2.C42765n;
import p453ns.ProductCategorizedContent;
import p453ns.ProductCategorizedImages;
import p453ns.ProductImage;
import p485oo.ExperimentalMetadata;
import p485oo.RandomAccessOneContentResponse;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;
import uz2.AbstractC76863d;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import vq1.C78226i;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PhotoGalleryListView.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u009e\u0002\u0010&\u001a\u00020\u00172\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0014\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0013\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162#\b\u0002\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u00062\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00170\u001928\b\u0002\u0010%\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110#¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00170!H\u0007¢\u0006\u0004\b&\u0010'\u001aò\u0001\u0010+\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010)\u001a\u00020(2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00170\u00192!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u00192\b\b\u0002\u0010\u0013\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u000626\u0010*\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110#¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00170!H\u0007¢\u0006\u0004\b+\u0010,\u001a1\u00100\u001a\u00020\u0017*\u00020-2\u0006\u0010/\u001a\u00020.2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b0\u00101\u001a#\u00105\u001a\u00020\u0017*\u00020-2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020.H\u0002¢\u0006\u0004\b5\u00106\u001aº\u0001\u00107\u001a\u00020\u0017*\u00020-2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00170\u00192!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u001926\u0010*\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110#¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00170!H\u0002¢\u0006\u0004\b7\u00108\u001a#\u0010:\u001a\u00020\u00172\u0012\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u0007¢\u0006\u0004\b:\u0010;\u001a\u0015\u0010<\u001a\u0004\u0018\u00010\r*\u00020\u0004H\u0000¢\u0006\u0004\b<\u0010=\u001aS\u0010D\u001a\u00020\u0017*\u00020>2\b\b\u0002\u0010@\u001a\u00020?2\u0006\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00170\u00192\b\u0010B\u001a\u0004\u0018\u00010A2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0007¢\u0006\u0004\bD\u0010E\u001a!\u0010H\u001a\u00020\u00172\u0006\u0010@\u001a\u00020?2\b\u0010G\u001a\u0004\u0018\u00010FH\u0007¢\u0006\u0004\bH\u0010I¨\u0006L²\u0006\u0010\u0010J\u001a\u0004\u0018\u00010\r8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010K\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lgm2/t;", "productGroupImage", "Ln0/d3;", "Luz2/d;", "Lmo/a$b;", "ugcdata", "", "isPillClicked", "isImageGalleryDefaultGridEnabled", "Ll2/h;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "Lgm2/o;", "productGalleryListType", "", "gridCellCount", "cellSpacing", "Lv/n0;", "Ll2/n;", "animatedItemSpec", "reserveButtonHeightDp", "Lmd0/jx2;", "productIdentifierInput", "Lkotlin/Function0;", "", "onPillClicked", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "clickAction", "showSeeAllReviewsButton", "Lfm2/c;", "actionHandler", "Lkotlin/Function2;", "imageIndex", "Lgm2/l$a;", "productGalleryInteractionType", "galleryInteraction", "K", "(Lgm2/t;Ln0/d3;ZZFLgm2/o;IFLv/n0;FLmd0/jx2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "gridState", "galleryListImpression", "T", "(Lgm2/o;Ln0/d3;IFLandroidx/compose/foundation/lazy/grid/LazyGridState;FLgm2/t;Lv/n0;Lmd0/jx2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/foundation/lazy/grid/c0;", "", "groupName", "e0", "(Landroidx/compose/foundation/lazy/grid/c0;Ljava/lang/String;Lv/n0;Lgm2/o;)V", "Lns/m$c;", "seeAllReviewsButtonCLickData", "productId", "i0", "(Landroidx/compose/foundation/lazy/grid/c0;Lns/m$c;Ljava/lang/String;)V", "g0", "(Landroidx/compose/foundation/lazy/grid/c0;Lgm2/t;Lgm2/o;Ln0/d3;Lv/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "ugcContentOnImageGalleryState", "Z", "(Ln0/d3;Landroidx/compose/runtime/a;I)V", "d0", "(Lmo/a$b;)Ljava/lang/Integer;", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroidx/compose/ui/Modifier;", "modifier", "Lem/s;", "videoInfo", "onClick", "B", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/compose/ui/Modifier;Lgm2/o;Lkotlin/jvm/functions/Function1;Lem/s;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lem/p;", "creatorInfo", "y", "(Landroidx/compose/ui/Modifier;Lem/p;Landroidx/compose/runtime/a;I)V", "scrollIndex", "shouldAnimate", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: km2.z */
/* loaded from: classes2.dex */
public final class C40880z {

    /* compiled from: PhotoGalleryListView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.photoGalleryList.PhotoGalleryListViewKt$PhotoGalleryListView$6$1", m123675f = "PhotoGalleryListView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: km2.z$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f159023d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f159024e;

        /* renamed from: f */
        public final /* synthetic */ LazyGridState f159025f;

        /* compiled from: PhotoGalleryListView.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.photoGalleryList.PhotoGalleryListViewKt$PhotoGalleryListView$6$1$1", m123675f = "PhotoGalleryListView.kt", m123676l = {122}, m123677m = "invokeSuspend")
        /* renamed from: km2.z$a$a, reason: collision with other inner class name */
        public static final class C89885a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f159026d;

            /* renamed from: e */
            public final /* synthetic */ LazyGridState f159027e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89885a(LazyGridState lazyGridState, Continuation<? super C89885a> continuation) {
                super(2, continuation);
                this.f159027e = lazyGridState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89885a(this.f159027e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f159026d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    LazyGridState lazyGridState = this.f159027e;
                    this.f159026d = 1;
                    if (LazyGridState.m7770D(lazyGridState, 0, 0, this, 2, null) == objM68194g) {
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
                return ((C89885a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC84103o0 interfaceC84103o0, LazyGridState lazyGridState, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f159024e = interfaceC84103o0;
            this.f159025f = lazyGridState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f159024e, this.f159025f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f159023d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84086k.m264625d(this.f159024e, null, null, new C89885a(this.f159025f, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhotoGalleryListView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.photoGalleryList.PhotoGalleryListViewKt$PhotoGalleryListView$7$1", m123675f = "PhotoGalleryListView.kt", m123676l = {128}, m123677m = "invokeSuspend")
    /* renamed from: km2.z$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f159028d;

        /* renamed from: e */
        public final /* synthetic */ boolean f159029e;

        /* renamed from: f */
        public final /* synthetic */ boolean f159030f;

        /* renamed from: g */
        public final /* synthetic */ LazyGridState f159031g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f159032h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Integer> f159033i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, boolean z15, LazyGridState lazyGridState, Function0<Unit> function0, InterfaceC53449i1<Integer> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f159029e = z14;
            this.f159030f = z15;
            this.f159031g = lazyGridState;
            this.f159032h = function0;
            this.f159033i = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f159029e, this.f159030f, this.f159031g, this.f159032h, this.f159033i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            b bVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f159028d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f159029e && this.f159030f) {
                    LazyGridState lazyGridState = this.f159031g;
                    this.f159028d = 1;
                    bVar = this;
                    if (LazyGridState.m7770D(lazyGridState, 0, 0, bVar, 2, null) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            bVar = this;
            C40880z.m122578N(bVar.f159033i, Boxing.m123672d(0));
            bVar.f159032h.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhotoGalleryListView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.photoGalleryList.PhotoGalleryListViewKt$ShowGalleryListOrGridLayout$3$1", m123675f = "PhotoGalleryListView.kt", m123676l = {176, 178}, m123677m = "invokeSuspend")
    /* renamed from: km2.z$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f159034d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f159035e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f159035e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f159035e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
        
            if (xv3.C84143y0.m264760b(com.expedia.bookings.growth.p077vm.ScreenshotDetectorImpl.WAIT_TIME_TO_DETECT_SCREENSHOT_AGAIN, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f159034d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L3c
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto L2c
            L1e:
                kotlin.ResultKt.m122984b(r7)
                r6.f159034d = r3
                r4 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r7 = xv3.C84143y0.m264760b(r4, r6)
                if (r7 != r0) goto L2c
                goto L3b
            L2c:
                n0.i1<java.lang.Boolean> r7 = r6.f159035e
                km2.C40880z.m122596c0(r7, r3)
                r6.f159034d = r2
                r1 = 3000(0xbb8, double:1.482E-320)
                java.lang.Object r7 = xv3.C84143y0.m264760b(r1, r6)
                if (r7 != r0) goto L3c
            L3b:
                return r0
            L3c:
                n0.i1<java.lang.Boolean> r6 = r6.f159035e
                r7 = 0
                km2.C40880z.m122596c0(r6, r7)
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: km2.C40880z.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhotoGalleryListView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: km2.z$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f159036a;

        static {
            int[] iArr = new int[EnumC30361o.values().length];
            try {
                iArr[EnumC30361o.f113617d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC30361o.f113618e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f159036a = iArr;
        }
    }

    /* compiled from: PhotoGalleryListView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: km2.z$e */
    public static final class e implements Function3<InterfaceC2119o, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f159037d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC76931n0<C42765n> f159038e;

        /* renamed from: f */
        public final /* synthetic */ EnumC30361o f159039f;

        public e(String str, InterfaceC76931n0<C42765n> interfaceC76931n0, EnumC30361o enumC30361o) {
            this.f159037d = str;
            this.f159038e = interfaceC76931n0;
            this.f159039f = enumC30361o;
        }

        /* renamed from: a */
        public final void m122627a(InterfaceC2119o item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(item) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1842577542, i14, -1, "com.eg.shareduicomponents.product.gallery.photoGalleryList.groupHeader.<anonymous> (PhotoGalleryListView.kt:235)");
            }
            C44377d.m139728c(this.f159037d, item.m7901b(Modifier.INSTANCE, this.f159038e), this.f159039f, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, InterfaceC3048a interfaceC3048a, Integer num) {
            m122627a(interfaceC2119o, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyGridDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: km2.z$f */
    public static final class f extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function2 f159040d;

        /* renamed from: e */
        public final /* synthetic */ List f159041e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function2 function2, List list) {
            super(1);
            this.f159040d = function2;
            this.f159041e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @NotNull
        public final Object invoke(int i14) {
            return this.f159040d.invoke(Integer.valueOf(i14), this.f159041e.get(i14));
        }
    }

    /* compiled from: LazyGridDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: km2.z$g */
    public static final class g extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f159042d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(List list) {
            super(1);
            this.f159042d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f159042d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyGridDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/grid/o;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/o;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: km2.z$h */
    public static final class h extends Lambda implements Function4<InterfaceC2119o, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f159043d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC76931n0 f159044e;

        /* renamed from: f */
        public final /* synthetic */ Function1 f159045f;

        /* renamed from: g */
        public final /* synthetic */ Function2 f159046g;

        /* renamed from: h */
        public final /* synthetic */ EnumC30361o f159047h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f159048i;

        /* renamed from: j */
        public final /* synthetic */ ProductGroupImage f159049j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3 f159050k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(List list, InterfaceC76931n0 interfaceC76931n0, Function1 function1, Function2 function2, EnumC30361o enumC30361o, Function1 function12, ProductGroupImage productGroupImage, InterfaceC53426d3 interfaceC53426d3) {
            super(4);
            this.f159043d = list;
            this.f159044e = interfaceC76931n0;
            this.f159045f = function1;
            this.f159046g = function2;
            this.f159047h = enumC30361o;
            this.f159048i = function12;
            this.f159049j = productGroupImage;
            this.f159050k = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m122628a(@NotNull InterfaceC2119o interfaceC2119o, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            InterfaceC53426d3 interfaceC53426d3;
            AbstractC76863d abstractC76863d;
            RandomAccessOneQuery.Data data;
            Integer numM122598d0;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2119o) ? 4 : 2);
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
            ProductCategorizedImages.CategoryContent categoryContent = (ProductCategorizedImages.CategoryContent) this.f159043d.get(i14);
            interfaceC3048a.mo12271u(1033111573);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            Modifier modifierM15206a = C3519q2.m15206a(interfaceC2119o.m7901b(companion, this.f159044e), "imageItemGroup");
            String strValueOf = String.valueOf(i14);
            interfaceC3048a.mo12271u(1595722512);
            int i17 = (i16 & 112) ^ 48;
            boolean zMo12203Q = interfaceC3048a.mo12203Q(categoryContent) | interfaceC3048a.mo12268t(this.f159045f) | interfaceC3048a.mo12268t(this.f159046g) | ((i17 > 32 && interfaceC3048a.mo12283y(i14)) || (i16 & 48) == 32);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new i(categoryContent, this.f159045f, this.f159046g, i14);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM15206a, strValueOf, false, false, (Function0) objMo12199O, 6, null);
            EnumC30361o enumC30361o = this.f159047h;
            EnumC30361o enumC30361o2 = EnumC30361o.f113617d;
            boolean z14 = enumC30361o == enumC30361o2;
            boolean z15 = enumC30361o == enumC30361o2;
            Function1 function1 = this.f159045f;
            interfaceC3048a.mo12271u(1595761795);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f159048i) | ((i17 > 32 && interfaceC3048a.mo12283y(i14)) || (i16 & 48) == 32);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new j(this.f159048i, i14);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            EnumC30361o enumC30361o3 = this.f159047h;
            C44381h.m139734d(categoryContent, modifierM245677h, function1, (Function0) objMo12199O2, enumC30361o3, z15, z14, C76975c.m241308e(1647770269, true, new k(categoryContent, enumC30361o3, this.f159045f, this.f159048i, i14), interfaceC3048a, 54), interfaceC3048a, 12582912, 0);
            interfaceC3048a.mo12271u(1595787025);
            if (this.f159047h == enumC30361o2) {
                ProductCategorizedImages group = this.f159049j.getGroup();
                if (Intrinsics.m123810e(group != null ? group.getCategoryId() : null, EnumC30350d.f113550f.getValue()) && (interfaceC53426d3 = this.f159050k) != null && (abstractC76863d = (AbstractC76863d) interfaceC53426d3.getValue()) != null && (data = (RandomAccessOneQuery.Data) abstractC76863d.mo240752a()) != null && (numM122598d0 = C40880z.m122598d0(data)) != null && numM122598d0.intValue() == i14) {
                    C2049t1.m7612a(C2043r1.m7587v(companion, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                    C40880z.m122590Z(this.f159050k, interfaceC3048a, 0);
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m122628a(interfaceC2119o, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PhotoGalleryListView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: km2.z$i */
    public static final class i implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductCategorizedImages.CategoryContent f159051d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f159052e;

        /* renamed from: f */
        public final /* synthetic */ Function2<Integer, ProductGalleryAnalyticsData.a, Unit> f159053f;

        /* renamed from: g */
        public final /* synthetic */ int f159054g;

        /* JADX WARN: Multi-variable type inference failed */
        public i(ProductCategorizedImages.CategoryContent categoryContent, Function1<? super AbstractC27554c, Unit> function1, Function2<? super Integer, ? super ProductGalleryAnalyticsData.a, Unit> function2, int i14) {
            this.f159051d = categoryContent;
            this.f159052e = function1;
            this.f159053f = function2;
            this.f159054g = i14;
        }

        /* renamed from: a */
        public final void m122629a() {
            if (C22464h0.m65652p(this.f159051d.getProductCategorizedContent())) {
                this.f159052e.invoke(new AbstractC27554c.ProductGalleryVideoTracking(C22464h0.m65649m(this.f159051d.getProductCategorizedContent()), "PDP Image Gallery", null, null, EnumC30365s.f113629g, 12, null));
            } else {
                this.f159053f.invoke(Integer.valueOf(this.f159054g), ProductGalleryAnalyticsData.a.f113601j);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m122629a();
            return Unit.f159932a;
        }
    }

    /* compiled from: PhotoGalleryListView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: km2.z$j */
    public static final class j implements Function0<Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Unit> f159055d;

        /* renamed from: e */
        public final /* synthetic */ int f159056e;

        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super Integer, Unit> function1, int i14) {
            this.f159055d = function1;
            this.f159056e = i14;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            this.f159055d.invoke(Integer.valueOf(this.f159056e));
            return Boolean.TRUE;
        }
    }

    /* compiled from: PhotoGalleryListView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: km2.z$k */
    public static final class k implements Function4<ConstraintLayoutScope, C3662g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductCategorizedImages.CategoryContent f159057d;

        /* renamed from: e */
        public final /* synthetic */ EnumC30361o f159058e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f159059f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Integer, Unit> f159060g;

        /* renamed from: h */
        public final /* synthetic */ int f159061h;

        /* compiled from: PhotoGalleryListView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: km2.z$k$a */
        public static final class a implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f159062d;

            /* renamed from: e */
            public final /* synthetic */ int f159063e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1, int i14) {
                this.f159062d = function1;
                this.f159063e = i14;
            }

            /* renamed from: a */
            public final void m122632a() {
                this.f159062d.invoke(Integer.valueOf(this.f159063e));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m122632a();
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public k(ProductCategorizedImages.CategoryContent categoryContent, EnumC30361o enumC30361o, Function1<? super AbstractC27554c, Unit> function1, Function1<? super Integer, Unit> function12, int i14) {
            this.f159057d = categoryContent;
            this.f159058e = enumC30361o;
            this.f159059f = function1;
            this.f159060g = function12;
            this.f159061h = i14;
        }

        /* renamed from: a */
        public final void m122631a(ConstraintLayoutScope GroupImage, C3662g it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(GroupImage, "$this$GroupImage");
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(GroupImage) : interfaceC3048a.mo12203Q(GroupImage) ? 4 : 2;
            }
            if ((i14 & 131) == 130 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1647770269, i14, -1, "com.eg.shareduicomponents.product.gallery.photoGalleryList.groupImages.<anonymous>.<anonymous>.<anonymous> (PhotoGalleryListView.kt:318)");
            }
            if (C22464h0.m65652p(this.f159057d.getProductCategorizedContent())) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "videoPlayButton");
                EnumC30361o enumC30361o = this.f159058e;
                Function1<AbstractC27554c, Unit> function1 = this.f159059f;
                ProductCategorizedContent.OnProductVideoInfo onProductVideoInfo = this.f159057d.getProductCategorizedContent().getOnProductVideoInfo();
                ProductVideoInfo productVideoInfo = onProductVideoInfo != null ? onProductVideoInfo.getProductVideoInfo() : null;
                interfaceC3048a.mo12271u(-2115704555);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f159060g) | interfaceC3048a.mo12283y(this.f159061h);
                Function1<Integer, Unit> function12 = this.f159060g;
                int i15 = this.f159061h;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(function12, i15);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C40880z.m122566B(GroupImage, modifierM15206a, enumC30361o, function1, productVideoInfo, (Function0) objMo12199O, interfaceC3048a, ConstraintLayoutScope.f20191i | 48 | (i14 & 14), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, InterfaceC3048a interfaceC3048a, Integer num) {
            m122631a(constraintLayoutScope, c3662g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PhotoGalleryListView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: km2.z$l */
    public static final class l implements Function3<InterfaceC2119o, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductCategorizedImages.GalleryButton f159064d;

        /* renamed from: e */
        public final /* synthetic */ String f159065e;

        public l(ProductCategorizedImages.GalleryButton galleryButton, String str) {
            this.f159064d = galleryButton;
            this.f159065e = str;
        }

        /* renamed from: a */
        public final void m122633a(InterfaceC2119o item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1787801362, i14, -1, "com.eg.shareduicomponents.product.gallery.photoGalleryList.seeAllReviewsButton.<anonymous> (PhotoGalleryListView.kt:247)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            ProductCategorizedImages.GalleryButton galleryButton = this.f159064d;
            String str = this.f159065e;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C44384k.m139743c(C2043r1.m7565I(companion, null, false, 3, null), galleryButton, str, interfaceC3048a, 6);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, InterfaceC3048a interfaceC3048a, Integer num) {
            m122633a(interfaceC2119o, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m122565A(Modifier modifier, ProductVideoCreator productVideoCreator, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122625y(modifier, productVideoCreator, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0173  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122566B(@org.jetbrains.annotations.NotNull final androidx.constraintlayout.compose.ConstraintLayoutScope r24, androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final gm2.EnumC30361o r26, kotlin.jvm.functions.Function1<? super fm2.AbstractC27554c, kotlin.Unit> r27, final p214em.ProductVideoInfo r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: km2.C40880z.m122566B(androidx.constraintlayout.compose.ConstraintLayoutScope, androidx.compose.ui.Modifier, gm2.o, kotlin.jvm.functions.Function1, em.s, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m122567C(AbstractC27554c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m122568D(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m122569E(ProductVideoInfo productVideoInfo, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        String strM65648l = productVideoInfo != null ? C22464h0.m65648l(productVideoInfo) : null;
        if (strM65648l == null) {
            strM65648l = "";
        }
        C77035t.m241632d0(semantics, strM65648l);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m122570F(Function0 function0, Function1 function1, ProductVideoInfo productVideoInfo) {
        function0.invoke();
        function1.invoke(new AbstractC27554c.ProductGalleryVideoTracking(productVideoInfo != null ? C22464h0.m65647k(productVideoInfo) : null, "PDP Image Gallery", null, null, EnumC30365s.f113627e, 12, null));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m122571G(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final AbstractC77610d.Standard m122572H(boolean z14) {
        if (z14) {
            return new AbstractC77610d.Standard(EnumC77615i.f316545f, EnumC77608b.f316457k);
        }
        return new AbstractC77610d.Standard(EnumC77615i.f316545f, EnumC77608b.f316456j);
    }

    /* renamed from: I */
    public static final Unit m122573I(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m122574J(ConstraintLayoutScope constraintLayoutScope, Modifier modifier, EnumC30361o enumC30361o, Function1 function1, ProductVideoInfo productVideoInfo, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122566B(constraintLayoutScope, modifier, enumC30361o, function1, productVideoInfo, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:302:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:303:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0101  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122575K(final gm2.ProductGroupImage r34, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<mo.RandomAccessOneQuery.Data>> r35, boolean r36, boolean r37, final float r38, gm2.EnumC30361o r39, int r40, float r41, kotlin.InterfaceC76931n0<p396l2.C42765n> r42, float r43, md0.ProductIdentifierInput r44, kotlin.jvm.functions.Function0<kotlin.Unit> r45, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r46, boolean r47, kotlin.jvm.functions.Function1<? super fm2.AbstractC27554c, kotlin.Unit> r48, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super gm2.ProductGalleryAnalyticsData.a, kotlin.Unit> r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 1397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: km2.C40880z.m122575K(gm2.t, n0.d3, boolean, boolean, float, gm2.o, int, float, v.n0, float, md0.jx2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m122576L() {
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Integer m122577M(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: N */
    public static final void m122578N(InterfaceC53449i1<Integer> interfaceC53449i1, Integer num) {
        interfaceC53449i1.setValue(num);
    }

    /* renamed from: O */
    public static final Unit m122579O(ProductGroupImage productGroupImage, InterfaceC53426d3 interfaceC53426d3, boolean z14, boolean z15, float f14, EnumC30361o enumC30361o, int i14, float f15, InterfaceC76931n0 interfaceC76931n0, float f16, ProductIdentifierInput productIdentifierInput, Function0 function0, Function1 function1, boolean z16, Function1 function12, Function2 function2, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m122575K(productGroupImage, interfaceC53426d3, z14, z15, f14, enumC30361o, i14, f15, interfaceC76931n0, f16, productIdentifierInput, function0, function1, z16, function12, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m122580P(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m122581Q(AbstractC27554c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m122582R(int i14, ProductGalleryAnalyticsData.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m122583S(ProductGroupImage productGroupImage, InterfaceC53426d3 interfaceC53426d3, boolean z14, boolean z15, float f14, EnumC30361o enumC30361o, int i14, float f15, InterfaceC76931n0 interfaceC76931n0, float f16, ProductIdentifierInput productIdentifierInput, Function0 function0, Function1 function1, boolean z16, Function1 function12, Function2 function2, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m122575K(productGroupImage, interfaceC53426d3, z14, z15, f14, enumC30361o, i14, f15, interfaceC76931n0, f16, productIdentifierInput, function0, function1, z16, function12, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122584T(@org.jetbrains.annotations.NotNull final gm2.EnumC30361o r31, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<mo.RandomAccessOneQuery.Data>> r32, final int r33, final float r34, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.lazy.grid.LazyGridState r35, final float r36, @org.jetbrains.annotations.NotNull final gm2.ProductGroupImage r37, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC76931n0<p396l2.C42765n> r38, md0.ProductIdentifierInput r39, kotlin.jvm.functions.Function1<? super fm2.AbstractC27554c, kotlin.Unit> r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r41, float r42, final boolean r43, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super gm2.ProductGalleryAnalyticsData.a, kotlin.Unit> r44, androidx.compose.runtime.InterfaceC3048a r45, final int r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 1066
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: km2.C40880z.m122584T(gm2.o, n0.d3, int, float, androidx.compose.foundation.lazy.grid.LazyGridState, float, gm2.t, v.n0, md0.jx2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, float, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: U */
    public static final Unit m122585U(AbstractC27554c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m122586V(EnumC30361o enumC30361o, InterfaceC53426d3 interfaceC53426d3, int i14, float f14, LazyGridState lazyGridState, float f15, ProductGroupImage productGroupImage, InterfaceC76931n0 interfaceC76931n0, ProductIdentifierInput productIdentifierInput, Function1 function1, Function1 function12, float f16, boolean z14, Function2 function2, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m122584T(enumC30361o, interfaceC53426d3, i14, f14, lazyGridState, f15, productGroupImage, interfaceC76931n0, productIdentifierInput, function1, function12, f16, z14, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m122587W(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: X */
    public static final Unit m122588X(ProductGroupImage productGroupImage, InterfaceC76931n0 interfaceC76931n0, EnumC30361o enumC30361o, boolean z14, ProductCategorizedImages.GalleryButton galleryButton, InterfaceC53426d3 interfaceC53426d3, Function1 function1, Function1 function12, Function2 function2, InterfaceC2100c0 LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        m122600e0(LazyVerticalGrid, productGroupImage.getGroup().getCategoryName(), interfaceC76931n0, enumC30361o);
        if (z14 && galleryButton != null) {
            String productId = productGroupImage.getProductId();
            if (productId == null) {
                productId = "";
            }
            m122608i0(LazyVerticalGrid, galleryButton, productId);
        }
        m122604g0(LazyVerticalGrid, productGroupImage, enumC30361o, interfaceC53426d3, interfaceC76931n0, function1, function12, function2);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m122589Y(EnumC30361o enumC30361o, InterfaceC53426d3 interfaceC53426d3, int i14, float f14, LazyGridState lazyGridState, float f15, ProductGroupImage productGroupImage, InterfaceC76931n0 interfaceC76931n0, ProductIdentifierInput productIdentifierInput, Function1 function1, Function1 function12, float f16, boolean z14, Function2 function2, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m122584T(enumC30361o, interfaceC53426d3, i14, f14, lazyGridState, f15, productGroupImage, interfaceC76931n0, productIdentifierInput, function1, function12, f16, z14, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final void m122590Z(@NotNull InterfaceC53426d3<? extends AbstractC76863d<RandomAccessOneQuery.Data>> ugcContentOnImageGalleryState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC53426d3<? extends AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d3;
        Intrinsics.checkNotNullParameter(ugcContentOnImageGalleryState, "ugcContentOnImageGalleryState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(936167041);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(ugcContentOnImageGalleryState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC53426d3 = ugcContentOnImageGalleryState;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(936167041, i15, -1, "com.eg.shareduicomponents.product.gallery.photoGalleryList.UGCContentOnImageGallery (PhotoGalleryListView.kt:345)");
            }
            interfaceC53426d3 = ugcContentOnImageGalleryState;
            C5886h.m26539c(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "ugcContentOnImageGallery"), C40855a.f158917a.m122563a(), interfaceC53426d3, null, interfaceC3048aMo12172C, ((i15 << 6) & 896) | 3126, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: km2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40880z.m122592a0(interfaceC53426d3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a0 */
    public static final Unit m122592a0(InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122590Z(interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Integer m122598d0(@NotNull RandomAccessOneQuery.Data data) {
        ExperimentalMetadata experimentalMetadata;
        String name;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(data, "<this>");
        RandomAccessOneContentResponse.Metadata metadata = data.getRandomAccessOne().getRandomAccessOneContentResponse().getMetadata();
        if (metadata == null || (experimentalMetadata = metadata.getExperimentalMetadata()) == null || (name = experimentalMetadata.getName()) == null || (intOrNull = StringsKt.toIntOrNull(name)) == null) {
            return null;
        }
        return Integer.valueOf(intOrNull.intValue() - 1);
    }

    /* renamed from: e0 */
    public static final void m122600e0(InterfaceC2100c0 interfaceC2100c0, String str, InterfaceC76931n0<C42765n> interfaceC76931n0, EnumC30361o enumC30361o) {
        InterfaceC2100c0.m7824c(interfaceC2100c0, str + "Header", new Function1() { // from class: km2.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C40880z.m122602f0((InterfaceC2121q) obj);
            }
        }, null, C76975c.m241306c(1842577542, true, new e(str, interfaceC76931n0, enumC30361o)), 4, null);
    }

    /* renamed from: f0 */
    public static final C2099c m122602f0(InterfaceC2121q item) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        return C2099c.m7817a(C2108g0.m7849a(item.mo7866a()));
    }

    /* renamed from: g0 */
    public static final void m122604g0(InterfaceC2100c0 interfaceC2100c0, final ProductGroupImage productGroupImage, EnumC30361o enumC30361o, InterfaceC53426d3<? extends AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d3, InterfaceC76931n0<C42765n> interfaceC76931n0, Function1<? super AbstractC27554c, Unit> function1, Function1<? super Integer, Unit> function12, Function2<? super Integer, ? super ProductGalleryAnalyticsData.a, Unit> function2) {
        List<ProductCategorizedImages.CategoryContent> listM174580d;
        if (productGroupImage == null || productGroupImage.getGroup() == null || (listM174580d = productGroupImage.getGroup().m174580d()) == null) {
            return;
        }
        interfaceC2100c0.mo7827i(listM174580d.size(), new f(new Function2() { // from class: km2.q
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C40880z.m122606h0(productGroupImage, ((Integer) obj).intValue(), (ProductCategorizedImages.CategoryContent) obj2);
            }
        }, listM174580d), null, new g(listM174580d), C76975c.m241306c(1229287273, true, new h(listM174580d, interfaceC76931n0, function1, function2, enumC30361o, function12, productGroupImage, interfaceC53426d3)));
    }

    /* renamed from: h0 */
    public static final Object m122606h0(ProductGroupImage productGroupImage, int i14, ProductCategorizedImages.CategoryContent categoryContent) {
        Intrinsics.checkNotNullParameter(categoryContent, "<unused var>");
        return productGroupImage.getGroup().getCategoryName() + "singleColumn" + i14;
    }

    /* renamed from: i0 */
    public static final void m122608i0(InterfaceC2100c0 interfaceC2100c0, ProductCategorizedImages.GalleryButton galleryButton, String str) {
        InterfaceC2100c0.m7824c(interfaceC2100c0, null, new Function1() { // from class: km2.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C40880z.m122610j0((InterfaceC2121q) obj);
            }
        }, null, C76975c.m241306c(-1787801362, true, new l(galleryButton, str)), 5, null);
    }

    /* renamed from: j0 */
    public static final C2099c m122610j0(InterfaceC2121q item) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        return C2099c.m7817a(C2108g0.m7849a(item.mo7866a()));
    }

    /* renamed from: y */
    public static final void m122625y(@NotNull final Modifier modifier, final ProductVideoCreator productVideoCreator, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ProductImage productImage;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1416290189);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productVideoCreator) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1416290189, i15, -1, "com.eg.shareduicomponents.product.gallery.photoGalleryList.CreatorInformationOnListView (PhotoGalleryListView.kt:464)");
            }
            if (productVideoCreator == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: km2.y
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C40880z.m122626z(modifier, productVideoCreator, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            ProductVideoCreator.ProfileImage profileImage = productVideoCreator.getProfileImage();
            String url = (profileImage == null || (productImage = profileImage.getProductImage()) == null) ? null : productImage.getUrl();
            interfaceC3048aMo12172C.mo12271u(1868610979);
            if (url != null) {
                C18407a.m45697b(new AbstractC75423c.b(new AbstractC62206h.Remote(url, false, null, false, 14, null), null, 2, null), EnumC75422b.f305394j, Modifier.INSTANCE, false, interfaceC3048aMo12172C, 432, 8);
            }
            interfaceC3048aMo12172C.mo12262r();
            String authorName = productVideoCreator.getAuthorName();
            interfaceC3048aMo12172C.mo12271u(1868618762);
            if (authorName != null) {
                C2711a4.m10603b(authorName, C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 1, null), Color.INSTANCE.m13139i(), 0L, null, FontWeight.INSTANCE.m31081g(), null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0L, 0, false, 0, 0, null, null, interfaceC3048aMo12172C, 100860288, 0, 130264);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: km2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40880z.m122565A(modifier, productVideoCreator, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m122626z(Modifier modifier, ProductVideoCreator productVideoCreator, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122625y(modifier, productVideoCreator, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
