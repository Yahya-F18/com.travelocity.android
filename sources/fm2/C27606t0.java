package fm2;

import android.content.Context;
import android.content.res.Configuration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.utils.Constants;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import db3.C21571b;
import db3.C21585p;
import dd3.EnumC21639b;
import dm2.C22464h0;
import dm2.C22473q;
import du3.C23268a;
import eb3.C24469a;
import em2.C25173a;
import fm2.AbstractC27554c;
import fm2.C27606t0;
import ge.EgdsOverlayButton;
import gm2.EnumC30359m;
import gm2.EnumC30361o;
import gm2.EnumC30365s;
import gm2.MainProductGalleryData;
import gm2.OpenSingleImageData;
import gm2.ProductFullGalleryConfig;
import gm2.ProductFullGalleryData;
import gm2.ProductGalleryAnalyticsData;
import gm2.ProductGalleryOpenImageSignal;
import gm2.ProductGalleryOpenSignal;
import gm2.ProductGallerySignal;
import gm2.ProductGroupImage;
import hm2.C32394b;
import im2.C34963z;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C20520z;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.EnumC43634c;
import md0.ProductIdentifierInput;
import mo.RandomAccessOneQuery;
import mr1.C53095d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p214em.ProductVideoInfo;
import p265g9.C29135a;
import p265g9.InterfaceC29139e;
import p396l2.C42759h;
import p453ns.EgdsToolbarActionButton;
import p453ns.ProductCategorizedContent;
import p453ns.ProductCategorizedImages;
import p453ns.ProductDialogToolbar;
import p453ns.ProductImage;
import p453ns.ProductImageGallery;
import p453ns.ProductImageInfo;
import p469o9.C57178i;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import pq1.C60875j;
import rz2.C66903q;
import tm2.C73742t0;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vq1.C78228k;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import yn2.C85777a;

/* compiled from: ProductCarousel.kt */
@Metadata(m122959d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001aW\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0089\u0001\u0010\u001f\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00152\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0017\u001a\u00020\u00062\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010\u001b\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000b\u0018\u00010\u001cH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010!\u001a\u00020\u00102\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u0018H\u0007¢\u0006\u0004\b!\u0010\"\u001aW\u0010)\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010#2\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010'\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010%H\u0003¢\u0006\u0004\b)\u0010*\u001au\u0010.\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010'\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u00022\b\u0010(\u001a\u0004\u0018\u00010%2\b\u0010-\u001a\u0004\u0018\u00010,2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H\u0003¢\u0006\u0004\b.\u0010/\u001a\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020100H\u0000¢\u0006\u0004\b2\u00103\u001aE\u0010:\u001a\u00020\u0010*\u0002042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u00182\b\u00106\u001a\u0004\u0018\u0001052\b\u00108\u001a\u0004\u0018\u0001072\b\u00109\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b:\u0010;\u001aI\u0010?\u001a\u00020\u00102\u0006\u0010=\u001a\u00020<2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u00182\b\u00106\u001a\u0004\u0018\u0001052\b\u00108\u001a\u0004\u0018\u0001072\b\u00109\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b?\u0010@\u001a=\u0010I\u001a\u0004\u0018\u00010H2\b\u00108\u001a\u0004\u0018\u0001072\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020\u00022\b\u0010G\u001a\u0004\u0018\u00010FH\u0000¢\u0006\u0004\bI\u0010J\u001a\u0081\u0001\u0010M\u001a\u00020\u00102\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00022\b\u00108\u001a\u0004\u0018\u0001072\u0006\u0010\u001b\u001a\u00020\u00042\u0014\u0010\u001e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000b\u0018\u00010\u001c2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010K\u001a\u0004\u0018\u00010%2\u0006\u0010'\u001a\u00020\t2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u00182\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H\u0003¢\u0006\u0004\bM\u0010N\u001a'\u0010Q\u001a\u00020\u0010*\u00020O2\b\u0010P\u001a\u0004\u0018\u00010\u00022\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\bQ\u0010R\u001au\u0010V\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010%2\f\u0010S\u001a\b\u0012\u0004\u0012\u000201002\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010T\u001a\u00020C2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00152\u000e\b\u0002\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H\u0003¢\u0006\u0004\bV\u0010W\u001aS\u0010Y\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010X\u001a\u00020C2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010'\u001a\u00020\t2\f\u0010S\u001a\b\u0012\u0004\u0012\u000201002\b\u0010(\u001a\u0004\u0018\u00010%H\u0003¢\u0006\u0004\bY\u0010Z\u001a)\u0010^\u001a\u00020\u00022\u0006\u0010[\u001a\u00020C2\u0006\u0010\\\u001a\u00020C2\b\u0010]\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b^\u0010_\u001a\u0013\u0010`\u001a\u000201*\u00020\u0002H\u0000¢\u0006\u0004\b`\u0010a\u001a\u0019\u0010d\u001a\u00020\u0010*\u00020b2\u0006\u0010c\u001a\u00020H¢\u0006\u0004\bd\u0010e\u001a!\u0010g\u001a\u0004\u0018\u00010H2\u0006\u0010f\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\bg\u0010h¨\u0006p²\u0006\u000e\u0010j\u001a\u00020i8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010k\u001a\u00020i8\nX\u008a\u0084\u0002²\u0006\u000e\u0010$\u001a\u0004\u0018\u00010#8\nX\u008a\u0084\u0002²\u0006\u000e\u0010K\u001a\u0004\u0018\u00010%8\nX\u008a\u0084\u0002²\u0006\f\u0010m\u001a\u00020l8\nX\u008a\u0084\u0002²\u0006\u000e\u0010n\u001a\u00020i8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010X\u001a\u00020C8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010o\u001a\u0004\u0018\u00010C8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "productId", "Lmd0/jx2;", "productIdentifier", "Lyn2/a;", "productCarouselViewModel", "Law3/s0;", "Lfm2/d;", "carouselConfigState", "Luz2/d;", "Lls/a$b;", "result", "Liz2/c;", "forceRefresh", "", "c0", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/jx2;Lyn2/a;Law3/s0;Luz2/d;Liz2/c;Landroidx/compose/runtime/a;II)V", "s0", "(Landroidx/compose/ui/Modifier;Law3/s0;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "onImageLoadSuccess", "carouselViewModel", "Lkotlin/Function1;", "Lfm2/c;", "actionHandler", "productIdentifierInput", "Ln0/d3;", "Lmo/a$b;", "ugcdata", "k0", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Luz2/d;Lyn2/a;Lkotlin/jvm/functions/Function1;Lmd0/jx2;Law3/s0;Ln0/d3;Landroidx/compose/runtime/a;II)V", "G0", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lfm2/c$a;", "dialogData", "Lgm2/k;", "getFullGalleryData", "configState", "fullscreenGalleryData", "J0", "(Lfm2/c$a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lfm2/d;Ljava/lang/String;Lgm2/k;Landroidx/compose/runtime/a;I)V", "seeAllAccessibilityText", "Lg9/e;", "imageLoader", "O", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lfm2/d;Luz2/d;Ljava/lang/String;Lgm2/k;Lg9/e;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "Lns/m$a;", "Y0", "()Ljava/util/List;", "Lvj0/d;", "Lns/m0;", "data", "Lns/s;", "toolbardata", "productIdentifierId", "D0", "(Lvj0/d;Lkotlin/jvm/functions/Function1;Lns/m0;Lns/s;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lgm2/e;", "galleryData", "galleryAction", "c1", "(Lgm2/e;Lkotlin/jvm/functions/Function1;Lns/m0;Lns/s;Ljava/lang/String;)V", "Lgm2/l$a;", "productGalleryInteractionType", "", "imageIndex", "filterSelection", "Lgm2/o;", "listType", "Lke/l;", "Z0", "(Lns/s;Lgm2/l$a;ILjava/lang/String;Lgm2/o;)Lke/l;", "fullGalleryData", "onDismiss", "A0", "(Ljava/lang/String;Lns/s;Lmd0/jx2;Ln0/d3;Lfm2/c$a;Lgm2/k;Lfm2/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "url", "b1", "(Landroid/content/Context;Ljava/lang/String;Lg9/e;)V", "items", "itemIndex", "onClick", "J", "(Landroidx/compose/ui/Modifier;Lfm2/d;Lgm2/k;Ljava/util/List;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "currentIndex", "w0", "(Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;Lfm2/d;Ljava/util/List;Lgm2/k;Landroidx/compose/runtime/a;I)V", "currentItem", "totalItems", "itemDescription", "X0", "(IILjava/lang/String;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "e1", "(Ljava/lang/String;)Lns/m$a;", "Ltz2/v;", "event", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Ltz2/v;Lke/l;)V", "elementId", "a1", "(Ljava/lang/String;Lns/s;)Lke/l;", "", "isFirstImageLoaded", "shouldShowDialog", "", "overlayAlphaValue", "talkbackEnabled", "previousIndex", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fm2.t0 */
/* loaded from: classes2.dex */
public final class C27606t0 {

    /* compiled from: ProductCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselKt$CarouselItemContent$3$1", m123675f = "ProductCarousel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fm2.t0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101615d;

        /* renamed from: e */
        public final /* synthetic */ ProductCategorizedContent f101616e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f101617f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ProductCategorizedContent productCategorizedContent, Function1<? super AbstractC27554c, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f101616e = productCategorizedContent;
            this.f101617f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f101616e, this.f101617f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f101615d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C22464h0.m65652p(this.f101616e)) {
                this.f101617f.invoke(new AbstractC27554c.ProductGalleryVideoTracking(C22464h0.m65649m(this.f101616e), "PDP Image Mosaic", null, null, EnumC30365s.f113629g, 12, null));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.t0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductCategorizedContent f101618d;

        /* renamed from: e */
        public final /* synthetic */ int f101619e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f101620f;

        /* renamed from: g */
        public final /* synthetic */ ProductCarouselConfigState f101621g;

        /* renamed from: h */
        public final /* synthetic */ List<ProductCategorizedImages.CategoryContent> f101622h;

        /* renamed from: i */
        public final /* synthetic */ ProductFullGalleryData f101623i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ProductCategorizedContent productCategorizedContent, int i14, Function1<? super AbstractC27554c, Unit> function1, ProductCarouselConfigState productCarouselConfigState, List<ProductCategorizedImages.CategoryContent> list, ProductFullGalleryData productFullGalleryData) {
            this.f101618d = productCategorizedContent;
            this.f101619e = i14;
            this.f101620f = function1;
            this.f101621g = productCarouselConfigState;
            this.f101622h = list;
            this.f101623i = productFullGalleryData;
        }

        /* renamed from: a */
        public final void m82059a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1825617413, i14, -1, "com.eg.shareduicomponents.product.gallery.carousel.CarouselItemContent.<anonymous> (ProductCarousel.kt:824)");
            }
            if (C22464h0.m65652p(this.f101618d)) {
                C27606t0.m82052w0(C3519q2.m15206a(Modifier.INSTANCE, "videoPlayButton"), this.f101619e, this.f101620f, this.f101621g, this.f101622h, this.f101623i, interfaceC3048a, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m82059a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselKt$LoadCarouselWithConstraintOverlay$2$1", m123675f = "ProductCarousel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fm2.t0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101624d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f101625e;

        /* renamed from: f */
        public final /* synthetic */ List<ProductCategorizedImages.CategoryContent> f101626f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53434f1 f101627g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Integer> f101628h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f101629i;

        /* renamed from: j */
        public final /* synthetic */ ProductImageGallery f101630j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f101631k;

        /* renamed from: l */
        public final /* synthetic */ AccessibilityManager f101632l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(PagerState pagerState, List<ProductCategorizedImages.CategoryContent> list, InterfaceC53434f1 interfaceC53434f1, InterfaceC53449i1<Integer> interfaceC53449i1, Function1<? super AbstractC27554c, Unit> function1, ProductImageGallery productImageGallery, InterfaceC53449i1<Boolean> interfaceC53449i12, AccessibilityManager accessibilityManager, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f101625e = pagerState;
            this.f101626f = list;
            this.f101627g = interfaceC53434f1;
            this.f101628h = interfaceC53449i1;
            this.f101629i = function1;
            this.f101630j = productImageGallery;
            this.f101631k = interfaceC53449i12;
            this.f101632l = accessibilityManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f101625e, this.f101626f, this.f101627g, this.f101628h, this.f101629i, this.f101630j, this.f101631k, this.f101632l, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProductCategorizedContent productCategorizedContent;
            ProductCategorizedContent productCategorizedContent2;
            ProductCategorizedContent.OnProductImageInfo onProductImageInfo;
            ProductImageInfo productImageInfo;
            C23268a.m68194g();
            if (this.f101624d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C27606t0.m81988T(this.f101627g) != this.f101625e.getCurrentPage()) {
                C27606t0.m81994W(this.f101628h, Boxing.m123672d(C27606t0.m81988T(this.f101627g)));
                C27606t0.m81990U(this.f101627g, this.f101625e.getCurrentPage());
                Integer numM81992V = C27606t0.m81992V(this.f101628h);
                String strM65640d = null;
                if (numM81992V != null) {
                    InterfaceC53434f1 interfaceC53434f1 = this.f101627g;
                    Function1<AbstractC27554c, Unit> function1 = this.f101629i;
                    ProductImageGallery productImageGallery = this.f101630j;
                    List<ProductCategorizedImages.CategoryContent> list = this.f101626f;
                    int iIntValue = numM81992V.intValue();
                    ClientSideAnalytics clientSideAnalyticsM74839k = iIntValue > C27606t0.m81988T(interfaceC53434f1) ? C25173a.f90559a.m74839k(C27606t0.m81988T(interfaceC53434f1)) : C27606t0.m81988T(interfaceC53434f1) > iIntValue ? C25173a.f90559a.m74840l(C27606t0.m81988T(interfaceC53434f1)) : null;
                    if (clientSideAnalyticsM74839k != null) {
                        String productIdentifierId = productImageGallery != null ? productImageGallery.getProductIdentifierId() : null;
                        String linkName = clientSideAnalyticsM74839k.getLinkName();
                        String referrerId = clientSideAnalyticsM74839k.getReferrerId();
                        int iM81988T = C27606t0.m81988T(interfaceC53434f1);
                        int size = list.size();
                        ProductCategorizedImages.CategoryContent categoryContent = (ProductCategorizedImages.CategoryContent) CollectionsKt.m123365x0(list, C27606t0.m81988T(interfaceC53434f1));
                        function1.invoke(new AbstractC27554c.b(new ProductGalleryAnalyticsData(referrerId, productIdentifierId, linkName, Boxing.m123672d(iM81988T), Boxing.m123672d(size), null, (categoryContent == null || (productCategorizedContent2 = categoryContent.getProductCategorizedContent()) == null || (onProductImageInfo = productCategorizedContent2.getOnProductImageInfo()) == null || (productImageInfo = onProductImageInfo.getProductImageInfo()) == null) ? null : productImageInfo.getAnalytics(), ProductGalleryAnalyticsData.a.f113596e, 32, null)));
                    }
                }
                if (C27606t0.m81982Q(this.f101631k)) {
                    ProductCategorizedImages.CategoryContent categoryContent2 = (ProductCategorizedImages.CategoryContent) CollectionsKt.m123365x0(this.f101626f, C27606t0.m81988T(this.f101627g));
                    if (categoryContent2 != null && (productCategorizedContent = categoryContent2.getProductCategorizedContent()) != null) {
                        strM65640d = C22464h0.m65640d(productCategorizedContent);
                    }
                    if (strM65640d != null) {
                        AccessibilityManager accessibilityManager = this.f101632l;
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(Http2.INITIAL_MAX_FRAME_SIZE);
                        accessibilityEventObtain.getText().add(strM65640d);
                        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                    }
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fm2.t0$d */
    public static final class d implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ProductCategorizedImages.CategoryContent> f101633d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC29139e f101634e;

        /* renamed from: f */
        public final /* synthetic */ ProductCarouselConfigState f101635f;

        /* renamed from: g */
        public final /* synthetic */ ProductFullGalleryData f101636g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f101637h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f101638i;

        /* renamed from: j */
        public final /* synthetic */ ProductImageGallery f101639j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53434f1 f101640k;

        /* JADX WARN: Multi-variable type inference failed */
        public d(List<ProductCategorizedImages.CategoryContent> list, InterfaceC29139e interfaceC29139e, ProductCarouselConfigState productCarouselConfigState, ProductFullGalleryData productFullGalleryData, Function1<? super AbstractC27554c, Unit> function1, Function0<Unit> function0, ProductImageGallery productImageGallery, InterfaceC53434f1 interfaceC53434f1) {
            this.f101633d = list;
            this.f101634e = interfaceC29139e;
            this.f101635f = productCarouselConfigState;
            this.f101636g = productFullGalleryData;
            this.f101637h = function1;
            this.f101638i = function0;
            this.f101639j = productImageGallery;
            this.f101640k = interfaceC53434f1;
        }

        /* renamed from: h */
        public static final Unit m82061h(ProductFullGalleryData productFullGalleryData, List list, Function1 function1, ProductCategorizedContent productCategorizedContent, ProductImageGallery productImageGallery, int i14, InterfaceC53434f1 interfaceC53434f1) {
            ProductCategorizedContent productCategorizedContent2;
            if (productFullGalleryData == null) {
                return Unit.f159932a;
            }
            if (C22464h0.m65652p(((ProductCategorizedImages.CategoryContent) list.get(C27606t0.m81988T(interfaceC53434f1))).getProductCategorizedContent())) {
                function1.invoke(new AbstractC27554c.ProductGalleryVideoTracking(C22464h0.m65650n(productCategorizedContent), "PDP Image Mosaic", null, null, EnumC30365s.f113630h, 12, null));
            } else {
                ProductImageInfo.Analytics analyticsM65642f = null;
                String productIdentifierId = productImageGallery != null ? productImageGallery.getProductIdentifierId() : null;
                C25173a c25173a = C25173a.f90559a;
                String linkName = c25173a.m74833e().getLinkName();
                String referrerId = c25173a.m74833e().getReferrerId();
                int size = list.size();
                ProductCategorizedImages.CategoryContent categoryContent = (ProductCategorizedImages.CategoryContent) CollectionsKt.m123365x0(list, i14);
                if (categoryContent != null && (productCategorizedContent2 = categoryContent.getProductCategorizedContent()) != null) {
                    analyticsM65642f = C22464h0.m65642f(productCategorizedContent2);
                }
                function1.invoke(new AbstractC27554c.b(new ProductGalleryAnalyticsData(referrerId, productIdentifierId, linkName, Integer.valueOf(i14), Integer.valueOf(size), null, analyticsM65642f, ProductGalleryAnalyticsData.a.f113600i, 32, null)));
            }
            function1.invoke(new AbstractC27554c.GalleryDialog(EnumC30361o.f113617d, i14, null, false, null, 28, null));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m82062g(final int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            ProductCategorizedContent productCategorizedContent;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i16 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1878074630, i16, -1, "com.eg.shareduicomponents.product.gallery.carousel.LoadCarouselWithConstraintOverlay.<anonymous>.<anonymous> (ProductCarousel.kt:526)");
            }
            final ProductCategorizedContent productCategorizedContent2 = this.f101633d.get(i14).getProductCategorizedContent();
            Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            ProductCategorizedImages.CategoryContent categoryContent = (ProductCategorizedImages.CategoryContent) CollectionsKt.m123365x0(this.f101633d, i14 + 1);
            C27606t0.m82007b1(context, (categoryContent == null || (productCategorizedContent = categoryContent.getProductCategorizedContent()) == null) ? null : C22464h0.m65639c(productCategorizedContent), this.f101634e);
            ProductCarouselConfigState productCarouselConfigState = this.f101635f;
            ProductFullGalleryData productFullGalleryData = this.f101636g;
            List<ProductCategorizedImages.CategoryContent> list = this.f101633d;
            Function1<AbstractC27554c, Unit> function1 = this.f101637h;
            Function0<Unit> function0 = this.f101638i;
            interfaceC3048a.mo12271u(1653041480);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f101636g) | interfaceC3048a.mo12203Q(this.f101633d) | interfaceC3048a.mo12268t(this.f101637h) | interfaceC3048a.mo12203Q(productCategorizedContent2) | interfaceC3048a.mo12203Q(this.f101639j) | ((i16 & 14) == 4);
            final ProductFullGalleryData productFullGalleryData2 = this.f101636g;
            final List<ProductCategorizedImages.CategoryContent> list2 = this.f101633d;
            final Function1<AbstractC27554c, Unit> function12 = this.f101637h;
            final ProductImageGallery productImageGallery = this.f101639j;
            final InterfaceC53434f1 interfaceC53434f1 = this.f101640k;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function0() { // from class: fm2.u0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27606t0.d.m82061h(productFullGalleryData2, list2, function12, productCategorizedContent2, productImageGallery, i14, interfaceC53434f1);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O = obj;
            }
            interfaceC3048a.mo12262r();
            C27606t0.m81968J(null, productCarouselConfigState, productFullGalleryData, list, function1, i14, function0, (Function0) objMo12199O, interfaceC3048a, (i16 << 15) & 458752, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m82062g(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fm2.t0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101641d;

        /* renamed from: e */
        public /* synthetic */ Object f101642e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f101643f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f101644g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f101645h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f101646i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f101643f = interfaceC77835d;
            this.f101644g = coroutineContext;
            this.f101645h = function1;
            this.f101646i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f101643f, this.f101644g, this.f101645h, this.f101646i, continuation);
            eVar.f101642e = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f101641d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f101642e;
            this.f101643f.subscribe(Reflection.m123839c(C53095d.class), interfaceC84103o0, this.f101644g, this.f101645h, this.f101646i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselKt$ProductCarousel$2$2$1$1", m123675f = "ProductCarousel.kt", m123676l = {192}, m123677m = "invokeSuspend")
    /* renamed from: fm2.t0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101647d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f101648e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f101648e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f101648e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f101647d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f101647d = 1;
                if (C84143y0.m264760b(150L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C27606t0.m82026j0(this.f101648e, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselKt$ProductCarouselContent$2$1", m123675f = "ProductCarousel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fm2.t0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101649d;

        /* renamed from: e */
        public final /* synthetic */ boolean f101650e;

        /* renamed from: f */
        public final /* synthetic */ ProductCategorizedImages f101651f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f101652g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z14, ProductCategorizedImages productCategorizedImages, InterfaceC74590v interfaceC74590v, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f101650e = z14;
            this.f101651f = productCategorizedImages;
            this.f101652g = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f101650e, this.f101651f, this.f101652g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProductCategorizedImages productCategorizedImages;
            ProductCategorizedImages.ClientSideAnalytics clientSideAnalytics;
            ClientSideAnalytics clientSideAnalytics2;
            C23268a.m68194g();
            if (this.f101649d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f101650e && (productCategorizedImages = this.f101651f) != null && (clientSideAnalytics = productCategorizedImages.getClientSideAnalytics()) != null && (clientSideAnalytics2 = clientSideAnalytics.getClientSideAnalytics()) != null) {
                C27606t0.m82013d1(this.f101652g, clientSideAnalytics2);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.t0$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductCarouselConfigState f101653d;

        /* renamed from: e */
        public final /* synthetic */ List<ProductCategorizedImages.CategoryContent> f101654e;

        /* renamed from: f */
        public final /* synthetic */ int f101655f;

        /* renamed from: g */
        public final /* synthetic */ C20520z f101656g;

        /* renamed from: h */
        public final /* synthetic */ ProductFullGalleryData f101657h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f101658i;

        /* compiled from: ProductCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: fm2.t0$h$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ProductCarouselConfigState f101659d;

            /* renamed from: e */
            public final /* synthetic */ List<ProductCategorizedImages.CategoryContent> f101660e;

            /* renamed from: f */
            public final /* synthetic */ int f101661f;

            /* renamed from: g */
            public final /* synthetic */ C20520z f101662g;

            /* renamed from: h */
            public final /* synthetic */ ProductFullGalleryData f101663h;

            /* renamed from: i */
            public final /* synthetic */ Function1<AbstractC27554c, Unit> f101664i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(ProductCarouselConfigState productCarouselConfigState, List<ProductCategorizedImages.CategoryContent> list, int i14, C20520z c20520z, ProductFullGalleryData productFullGalleryData, Function1<? super AbstractC27554c, Unit> function1) {
                this.f101659d = productCarouselConfigState;
                this.f101660e = list;
                this.f101661f = i14;
                this.f101662g = c20520z;
                this.f101663h = productFullGalleryData;
                this.f101664i = function1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: i */
            public static final Unit m82066i(C20520z c20520z) {
                c20520z.m59847g();
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: k */
            public static final Unit m82067k(C20520z c20520z, Function1 function1, AbstractC27554c action) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (action instanceof AbstractC27554c.e) {
                    c20520z.m59847g();
                }
                function1.invoke(action);
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m82068h(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(702396736, i14, -1, "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselOverlay.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductCarousel.kt:864)");
                }
                boolean isZoomEnabled = this.f101659d.getIsZoomEnabled();
                List<ProductCategorizedImages.CategoryContent> list = this.f101660e;
                int i15 = this.f101661f;
                interfaceC3048a.mo12271u(-243091829);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f101662g);
                final C20520z c20520z = this.f101662g;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: fm2.v0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C27606t0.h.a.m82066i(c20520z);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                ProductFullGalleryData productFullGalleryData = this.f101663h;
                interfaceC3048a.mo12271u(-243087105);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f101662g) | interfaceC3048a.mo12268t(this.f101664i);
                final C20520z c20520z2 = this.f101662g;
                final Function1<AbstractC27554c, Unit> function1 = this.f101664i;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: fm2.w0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C27606t0.h.a.m82067k(c20520z2, function1, (AbstractC27554c) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C34963z.m104528v(null, list, i15, isZoomEnabled, function0, productFullGalleryData, (Function1) objMo12199O2, interfaceC3048a, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m82068h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public h(ProductCarouselConfigState productCarouselConfigState, List<ProductCategorizedImages.CategoryContent> list, int i14, C20520z c20520z, ProductFullGalleryData productFullGalleryData, Function1<? super AbstractC27554c, Unit> function1) {
            this.f101653d = productCarouselConfigState;
            this.f101654e = list;
            this.f101655f = i14;
            this.f101656g = c20520z;
            this.f101657h = productFullGalleryData;
            this.f101658i = function1;
        }

        /* renamed from: a */
        public final void m82063a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-659227303, i14, -1, "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselOverlay.<anonymous>.<anonymous>.<anonymous> (ProductCarousel.kt:863)");
            }
            C24469a.m72288b(C21571b.m63344a(interfaceC3048a, 0), null, false, C76975c.m241308e(702396736, true, new a(this.f101653d, this.f101654e, this.f101655f, this.f101656g, this.f101657h, this.f101658i), interfaceC3048a, 54), interfaceC3048a, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m82063a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fm2.t0$i */
    public static final class i implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f101665d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC27554c.GalleryDialog f101666e;

        /* renamed from: f */
        public final /* synthetic */ ProductCarouselConfigState f101667f;

        /* renamed from: g */
        public final /* synthetic */ ProductFullGalleryData f101668g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> f101669h;

        /* renamed from: i */
        public final /* synthetic */ ProductDialogToolbar f101670i;

        /* renamed from: j */
        public final /* synthetic */ ProductIdentifierInput f101671j;

        /* renamed from: k */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f101672k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f101673l;

        /* JADX WARN: Multi-variable type inference failed */
        public i(String str, AbstractC27554c.GalleryDialog galleryDialog, ProductCarouselConfigState productCarouselConfigState, ProductFullGalleryData productFullGalleryData, InterfaceC53426d3<? extends AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d3, ProductDialogToolbar productDialogToolbar, ProductIdentifierInput productIdentifierInput, Function1<? super AbstractC27554c, Unit> function1, Function0<Unit> function0) {
            this.f101665d = str;
            this.f101666e = galleryDialog;
            this.f101667f = productCarouselConfigState;
            this.f101668g = productFullGalleryData;
            this.f101669h = interfaceC53426d3;
            this.f101670i = productDialogToolbar;
            this.f101671j = productIdentifierInput;
            this.f101672k = function1;
            this.f101673l = function0;
        }

        /* renamed from: h */
        public static final Unit m82070h(InterfaceC74590v interfaceC74590v, Function0 function0) {
            C27606t0.m82013d1(interfaceC74590v, C25173a.f90559a.m74830b());
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m82071g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1765511109, i14, -1, "com.eg.shareduicomponents.product.gallery.carousel.ShowFullScreenDialog.<anonymous> (ProductCarousel.kt:736)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "FullScreenGalleryDialog");
            String str = this.f101665d;
            if (str == null) {
                str = "";
            }
            ProductFullGalleryConfig productFullGalleryConfig = new ProductFullGalleryConfig(this.f101667f.getIsZoomEnabled(), this.f101666e.getCurrentIndex(), this.f101666e.getProductGalleryListType(), this.f101666e.getSelectedLabel(), this.f101666e.getShowSeeAllReviewsButton(), this.f101666e.getNavigationIconData());
            ProductFullGalleryData productFullGalleryData = this.f101668g;
            InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d3 = this.f101669h;
            ProductDialogToolbar productDialogToolbar = this.f101670i;
            ProductIdentifierInput productIdentifierInput = this.f101671j;
            Function1<AbstractC27554c, Unit> function1 = this.f101672k;
            interfaceC3048a.mo12271u(-756603475);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590vM234673a) | interfaceC3048a.mo12268t(this.f101673l);
            final Function0<Unit> function0 = this.f101673l;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fm2.x0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27606t0.i.m82070h(interfaceC74590vM234673a, function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C22473q.m65686x(modifierM15206a, productFullGalleryData, interfaceC53426d3, str, productDialogToolbar, productFullGalleryConfig, productIdentifierInput, function1, (Function0) objMo12199O, interfaceC3048a, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m82071g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fm2.t0$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101674d;

        /* renamed from: e */
        public /* synthetic */ Object f101675e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f101676f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f101677g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f101678h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f101679i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f101676f = interfaceC77835d;
            this.f101677g = coroutineContext;
            this.f101678h = function1;
            this.f101679i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.f101676f, this.f101677g, this.f101678h, this.f101679i, continuation);
            jVar.f101675e = obj;
            return jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f101674d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f101675e;
            this.f101676f.subscribe(Reflection.m123839c(ProductGallerySignal.class), interfaceC84103o0, this.f101677g, this.f101678h, this.f101679i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fm2.t0$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101680d;

        /* renamed from: e */
        public /* synthetic */ Object f101681e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f101682f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f101683g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f101684h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f101685i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f101682f = interfaceC77835d;
            this.f101683g = coroutineContext;
            this.f101684h = function1;
            this.f101685i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = new k(this.f101682f, this.f101683g, this.f101684h, this.f101685i, continuation);
            kVar.f101681e = obj;
            return kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f101680d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f101681e;
            this.f101682f.subscribe(Reflection.m123839c(ProductGalleryOpenSignal.class), interfaceC84103o0, this.f101683g, this.f101684h, this.f101685i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fm2.t0$l */
    public static final class l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101686d;

        /* renamed from: e */
        public /* synthetic */ Object f101687e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f101688f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f101689g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f101690h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f101691i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f101688f = interfaceC77835d;
            this.f101689g = coroutineContext;
            this.f101690h = function1;
            this.f101691i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            l lVar = new l(this.f101688f, this.f101689g, this.f101690h, this.f101691i, continuation);
            lVar.f101687e = obj;
            return lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f101686d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f101687e;
            this.f101688f.subscribe(Reflection.m123839c(ProductGalleryOpenImageSignal.class), interfaceC84103o0, this.f101689g, this.f101690h, this.f101691i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.t0$m */
    public static final class m implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductFullGalleryConfig f101692d;

        /* renamed from: e */
        public final /* synthetic */ List<ProductCategorizedImages.CategoryContent> f101693e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f101694f;

        /* renamed from: g */
        public final /* synthetic */ ProductFullGalleryData f101695g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f101696h;

        /* compiled from: ProductCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: fm2.t0$m$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ProductFullGalleryConfig f101697d;

            /* renamed from: e */
            public final /* synthetic */ List<ProductCategorizedImages.CategoryContent> f101698e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f101699f;

            /* renamed from: g */
            public final /* synthetic */ ProductFullGalleryData f101700g;

            /* renamed from: h */
            public final /* synthetic */ Function1<AbstractC27554c, Unit> f101701h;

            /* JADX WARN: Multi-variable type inference failed */
            public a(ProductFullGalleryConfig productFullGalleryConfig, List<ProductCategorizedImages.CategoryContent> list, Function0<Unit> function0, ProductFullGalleryData productFullGalleryData, Function1<? super AbstractC27554c, Unit> function1) {
                this.f101697d = productFullGalleryConfig;
                this.f101698e = list;
                this.f101699f = function0;
                this.f101700g = productFullGalleryData;
                this.f101701h = function1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: i */
            public static final Unit m82075i(Function0 function0) {
                function0.invoke();
                return Unit.f159932a;
            }

            /* renamed from: k */
            public static final Unit m82076k(Function0 function0, Function1 function1, AbstractC27554c action) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (action instanceof AbstractC27554c.e) {
                    function0.invoke();
                }
                function1.invoke(action);
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m82077h(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-999306918, i14, -1, "com.eg.shareduicomponents.product.gallery.carousel.SubscribeToOpenSingleImageSignal.<anonymous>.<anonymous> (ProductCarousel.kt:392)");
                }
                int currentIndex = this.f101697d.getCurrentIndex();
                boolean isPinchToZoomEnabled = this.f101697d.getIsPinchToZoomEnabled();
                List<ProductCategorizedImages.CategoryContent> list = this.f101698e;
                interfaceC3048a.mo12271u(926587977);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f101699f);
                final Function0<Unit> function0 = this.f101699f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: fm2.y0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C27606t0.m.a.m82075i(function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function02 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                ProductFullGalleryData productFullGalleryData = this.f101700g;
                interfaceC3048a.mo12271u(926592081);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f101699f) | interfaceC3048a.mo12268t(this.f101701h);
                final Function0<Unit> function03 = this.f101699f;
                final Function1<AbstractC27554c, Unit> function1 = this.f101701h;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: fm2.z0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C27606t0.m.a.m82076k(function03, function1, (AbstractC27554c) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C34963z.m104528v(null, list, currentIndex, isPinchToZoomEnabled, function02, productFullGalleryData, (Function1) objMo12199O2, interfaceC3048a, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m82077h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public m(ProductFullGalleryConfig productFullGalleryConfig, List<ProductCategorizedImages.CategoryContent> list, Function0<Unit> function0, ProductFullGalleryData productFullGalleryData, Function1<? super AbstractC27554c, Unit> function1) {
            this.f101692d = productFullGalleryConfig;
            this.f101693e = list;
            this.f101694f = function0;
            this.f101695g = productFullGalleryData;
            this.f101696h = function1;
        }

        /* renamed from: a */
        public final void m82072a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1017505055, i14, -1, "com.eg.shareduicomponents.product.gallery.carousel.SubscribeToOpenSingleImageSignal.<anonymous> (ProductCarousel.kt:391)");
            }
            C24469a.m72288b(C21571b.m63344a(interfaceC3048a, 0), null, false, C76975c.m241308e(-999306918, true, new a(this.f101692d, this.f101693e, this.f101694f, this.f101695g, this.f101696h), interfaceC3048a, 54), interfaceC3048a, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m82072a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.t0$n */
    public /* synthetic */ class n {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101702a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f101703b;

        static {
            int[] iArr = new int[EnumC30361o.values().length];
            try {
                iArr[EnumC30361o.f113618e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC30361o.f113617d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f101702a = iArr;
            int[] iArr2 = new int[ProductGalleryAnalyticsData.a.values().length];
            try {
                iArr2[ProductGalleryAnalyticsData.a.f113601j.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ProductGalleryAnalyticsData.a.f113602k.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ProductGalleryAnalyticsData.a.f113603l.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ProductGalleryAnalyticsData.a.f113604m.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f101703b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f2  */
    /* renamed from: A0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m81951A0(java.lang.String r24, final p453ns.ProductDialogToolbar r25, final md0.ProductIdentifierInput r26, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<mo.RandomAccessOneQuery.Data>> r27, final fm2.AbstractC27554c.GalleryDialog r28, final gm2.ProductFullGalleryData r29, final fm2.ProductCarouselConfigState r30, final kotlin.jvm.functions.Function1<? super fm2.AbstractC27554c, kotlin.Unit> r31, final kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fm2.C27606t0.m81951A0(java.lang.String, ns.s, md0.jx2, n0.d3, fm2.c$a, gm2.k, fm2.d, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B0 */
    public static final Unit m81953B0(String str, ProductDialogToolbar productDialogToolbar, ProductIdentifierInput productIdentifierInput, InterfaceC53426d3 interfaceC53426d3, AbstractC27554c.GalleryDialog galleryDialog, ProductFullGalleryData productFullGalleryData, ProductCarouselConfigState productCarouselConfigState, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81951A0(str, productDialogToolbar, productIdentifierInput, interfaceC53426d3, galleryDialog, productFullGalleryData, productCarouselConfigState, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final Unit m81955C0(String str, ProductDialogToolbar productDialogToolbar, ProductIdentifierInput productIdentifierInput, InterfaceC53426d3 interfaceC53426d3, AbstractC27554c.GalleryDialog galleryDialog, ProductFullGalleryData productFullGalleryData, ProductCarouselConfigState productCarouselConfigState, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81951A0(str, productDialogToolbar, productIdentifierInput, interfaceC53426d3, galleryDialog, productFullGalleryData, productCarouselConfigState, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final void m81957D0(final InterfaceC77835d interfaceC77835d, final Function1<? super AbstractC27554c, Unit> function1, final ProductImageGallery productImageGallery, final ProductDialogToolbar productDialogToolbar, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2132534372);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productImageGallery) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productDialogToolbar) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2132534372, i15, -1, "com.eg.shareduicomponents.product.gallery.carousel.SubscribeToImageTrackingSignal (ProductCarousel.kt:624)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-806788632);
            boolean z14 = true;
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(productImageGallery) | interfaceC3048aMo12172C.mo12203Q(productDialogToolbar) | ((57344 & i15) == 16384);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: fm2.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27606t0.m81959E0(function1, productImageGallery, productDialogToolbar, str, (ProductGallerySignal) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function12 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(-780939221);
            int i16 = i15;
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048aMo12172C.mo12197N(-1623276805);
            if ((((i16 & 14) ^ 6) <= 4 || !interfaceC3048aMo12172C.mo12203Q(interfaceC77835d)) && (i16 & 6) != 4) {
                z14 = false;
            }
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | z14 | interfaceC3048aMo12172C.mo12268t(null) | interfaceC3048aMo12172C.mo12268t(function12);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                j jVar = new j(interfaceC77835d, abstractC84089k2M264496c, null, function12, null);
                interfaceC3048aMo12172C.mo12187I(jVar);
                objMo12199O3 = jVar;
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167427g(coroutineScope, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fm2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27606t0.m81961F0(interfaceC77835d, function1, productImageGallery, productDialogToolbar, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E0 */
    public static final Unit m81959E0(Function1 function1, ProductImageGallery productImageGallery, ProductDialogToolbar productDialogToolbar, String str, ProductGallerySignal mainGalleryData) {
        Intrinsics.checkNotNullParameter(mainGalleryData, "mainGalleryData");
        MainProductGalleryData payload = mainGalleryData.getPayload();
        if (payload != null) {
            m82010c1(payload, function1, productImageGallery, productDialogToolbar, str);
        }
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final Unit m81961F0(InterfaceC77835d interfaceC77835d, Function1 function1, ProductImageGallery productImageGallery, ProductDialogToolbar productDialogToolbar, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m81957D0(interfaceC77835d, function1, productImageGallery, productDialogToolbar, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final void m81963G0(@NotNull final Function1<? super AbstractC27554c, Unit> actionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-854549806);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-854549806, i15, -1, "com.eg.shareduicomponents.product.gallery.carousel.SubscribeToOpenGallerySignal (ProductCarousel.kt:339)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(196707115);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: fm2.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27606t0.m81965H0(actionHandler, (ProductGalleryOpenSignal) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(-780939221);
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048aMo12172C.mo12197N(-1623276805);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | interfaceC3048aMo12172C.mo12268t(null) | interfaceC3048aMo12172C.mo12268t(function1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                k kVar = new k(interfaceC77835d, abstractC84089k2M264496c, null, function1, null);
                interfaceC3048aMo12172C.mo12187I(kVar);
                objMo12199O3 = kVar;
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167427g(coroutineScope, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fm2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27606t0.m81967I0(actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H0 */
    public static final Unit m81965H0(Function1 function1, ProductGalleryOpenSignal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC27554c.GalleryDialog(EnumC30361o.f113617d, 0, it.getPayload().getSelectedLabel(), false, it.getPayload().getNavigationIconData()));
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final Unit m81967I0(Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m81963G0(function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010d  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m81968J(androidx.compose.p019ui.Modifier r29, final fm2.ProductCarouselConfigState r30, final gm2.ProductFullGalleryData r31, final java.util.List<p453ns.ProductCategorizedImages.CategoryContent> r32, final kotlin.jvm.functions.Function1<? super fm2.AbstractC27554c, kotlin.Unit> r33, final int r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35, kotlin.jvm.functions.Function0<kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fm2.C27606t0.m81968J(androidx.compose.ui.Modifier, fm2.d, gm2.k, java.util.List, kotlin.jvm.functions.Function1, int, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J0 */
    public static final void m81969J0(final AbstractC27554c.GalleryDialog galleryDialog, Function0<ProductFullGalleryData> function0, final Function1<? super AbstractC27554c, Unit> function1, ProductCarouselConfigState productCarouselConfigState, final String str, final ProductFullGalleryData productFullGalleryData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<ProductFullGalleryData> function02;
        ProductCarouselConfigState productCarouselConfigState2;
        EnumC30361o productGalleryListType;
        ProductCategorizedImages group;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-112998532);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(galleryDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 32 : 16;
        } else {
            function02 = function0;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            productCarouselConfigState2 = productCarouselConfigState;
            i15 |= interfaceC3048aMo12172C.mo12268t(productCarouselConfigState2) ? 2048 : 1024;
        } else {
            productCarouselConfigState2 = productCarouselConfigState;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productFullGalleryData) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-112998532, i15, -1, "com.eg.shareduicomponents.product.gallery.carousel.SubscribeToOpenSingleImageSignal (ProductCarousel.kt:362)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(-32988367);
            final C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-32986303);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-32983296);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O3 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O3).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-32979058);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: fm2.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27606t0.m81971K0(interfaceC53449i12, interfaceC53449i1, (ProductGalleryOpenImageSignal) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function1 function12 = (Function1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(-780939221);
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048aMo12172C.mo12197N(-1623276805);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | interfaceC3048aMo12172C.mo12268t(null);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                Object lVar = new l(interfaceC77835d, abstractC84089k2M264496c, null, function12, null);
                interfaceC3048aMo12172C.mo12187I(lVar);
                objMo12199O5 = lVar;
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167427g(coroutineScope, (Function2) objMo12199O5, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                OpenSingleImageData openSingleImageData = (OpenSingleImageData) interfaceC53449i12.getValue();
                String selectedLabel = openSingleImageData != null ? openSingleImageData.getSelectedLabel() : null;
                if (selectedLabel == null) {
                    selectedLabel = "";
                }
                OpenSingleImageData openSingleImageData2 = (OpenSingleImageData) interfaceC53449i12.getValue();
                int imageIndex = openSingleImageData2 != null ? openSingleImageData2.getImageIndex() : 0;
                if (galleryDialog == null || (productGalleryListType = galleryDialog.getProductGalleryListType()) == null) {
                    productGalleryListType = EnumC30361o.f113618e;
                }
                ProductFullGalleryConfig productFullGalleryConfig = new ProductFullGalleryConfig(productCarouselConfigState2.getIsZoomEnabled(), imageIndex, productGalleryListType, null, false, null, 56, null);
                ProductFullGalleryData productFullGalleryDataInvoke = function02.invoke();
                ProductGroupImage productGroupImageM95945e = productFullGalleryDataInvoke != null ? C32394b.m95945e(productFullGalleryDataInvoke, selectedLabel, productFullGalleryConfig, str) : null;
                List<ProductCategorizedImages.CategoryContent> listM174580d = (productGroupImageM95945e == null || (group = productGroupImageM95945e.getGroup()) == null) ? null : group.m174580d();
                interfaceC3048aMo12172C.mo12271u(-32957137);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c20520z);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: fm2.b0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C27606t0.m81973L0(c20520z, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                final Function0 function03 = (Function0) objMo12199O6;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-32920077);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(function03);
                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O7 == companion.m12453a()) {
                    objMo12199O7 = new Function0() { // from class: fm2.c0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C27606t0.m81975M0(function03);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                }
                interfaceC3048aMo12172C.mo12262r();
                c20520z.m59848h(new FullScreenDialogData(null, null, null, null, null, (Function0) objMo12199O7, C76975c.m241308e(-1017505055, true, new m(productFullGalleryConfig, listM174580d, function03, productFullGalleryData, function1), interfaceC3048aMo12172C, 54), 0, null, 407, null));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function0<ProductFullGalleryData> function04 = function02;
            final ProductCarouselConfigState productCarouselConfigState3 = productCarouselConfigState2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fm2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27606t0.m81977N0(galleryDialog, function04, function1, productCarouselConfigState3, str, productFullGalleryData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m81970K() {
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final Unit m81971K0(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, ProductGalleryOpenImageSignal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it.getPayload());
        interfaceC53449i12.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m81972L() {
        return Unit.f159932a;
    }

    /* renamed from: L0 */
    public static final Unit m81973L0(C20520z c20520z, InterfaceC53449i1 interfaceC53449i1) {
        c20520z.m59847g();
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m81974M(Modifier modifier, ProductCarouselConfigState productCarouselConfigState, ProductFullGalleryData productFullGalleryData, List list, Function1 function1, int i14, Function0 function0, Function0 function02, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m81968J(modifier, productCarouselConfigState, productFullGalleryData, list, function1, i14, function0, function02, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: M0 */
    public static final Unit m81975M0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m81976N(Modifier modifier, ProductCarouselConfigState productCarouselConfigState, ProductFullGalleryData productFullGalleryData, List list, Function1 function1, int i14, Function0 function0, Function0 function02, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m81968J(modifier, productCarouselConfigState, productFullGalleryData, list, function1, i14, function0, function02, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: N0 */
    public static final Unit m81977N0(AbstractC27554c.GalleryDialog galleryDialog, Function0 function0, Function1 function1, ProductCarouselConfigState productCarouselConfigState, String str, ProductFullGalleryData productFullGalleryData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m81969J0(galleryDialog, function0, function1, productCarouselConfigState, str, productFullGalleryData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04ae  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m81978O(final androidx.compose.p019ui.Modifier r35, java.lang.String r36, kotlin.jvm.functions.Function1<? super fm2.AbstractC27554c, kotlin.Unit> r37, final fm2.ProductCarouselConfigState r38, final uz2.AbstractC76863d<ls.ProductGalleryQuery.Data> r39, final java.lang.String r40, final gm2.ProductFullGalleryData r41, final p265g9.InterfaceC29139e r42, final kotlin.jvm.functions.Function0<kotlin.Unit> r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fm2.C27606t0.m81978O(androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function1, fm2.d, uz2.d, java.lang.String, gm2.k, g9.e, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: P */
    public static final float m81980P(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: Q */
    public static final boolean m81982Q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: R */
    public static final void m81984R(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: S */
    public static final void m81986S(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m81984R(interfaceC53449i1, z14);
    }

    /* renamed from: T */
    public static final int m81988T(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: U */
    public static final void m81990U(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: V */
    public static final Integer m81992V(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: W */
    public static final void m81994W(InterfaceC53449i1<Integer> interfaceC53449i1, Integer num) {
        interfaceC53449i1.setValue(num);
    }

    /* renamed from: X */
    public static final int m81996X(List list) {
        return list.size();
    }

    @NotNull
    /* renamed from: X0 */
    public static final String m81997X0(int i14, int i15, String str, InterfaceC3048a interfaceC3048a, int i16) {
        interfaceC3048a.mo12271u(-599317021);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-599317021, i16, -1, "com.eg.shareduicomponents.product.gallery.carousel.getCarouselContentDescription (ProductCarousel.kt:901)");
        }
        String str2 = (i15 == 0 ? 0 : i14 + 1) + " of " + i15 + " photos.";
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str2);
        if (str != null) {
            sb4.append(" " + str);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return string;
    }

    /* renamed from: Y */
    public static final Modifier m81998Y(int i14, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C2043r1.m7576k(conditional, 0.0f, C42759h.m134762p(i14), 1, null);
    }

    @NotNull
    /* renamed from: Y0 */
    public static final List<ProductCategorizedImages.CategoryContent> m81999Y0() {
        return C41062e.m123518e(m82016e1(""));
    }

    /* renamed from: Z */
    public static final Unit m82000Z(Function1 function1, ProductImageGallery productImageGallery, List list, InterfaceC53434f1 interfaceC53434f1) {
        ProductCategorizedContent productCategorizedContent;
        ClientSideAnalytics clientSideAnalyticsM74835g = C25173a.f90559a.m74835g(m81988T(interfaceC53434f1));
        ProductImageInfo.Analytics analyticsM65642f = null;
        String productIdentifierId = productImageGallery != null ? productImageGallery.getProductIdentifierId() : null;
        String referrerId = clientSideAnalyticsM74835g.getReferrerId();
        String linkName = clientSideAnalyticsM74835g.getLinkName();
        ProductCategorizedImages.CategoryContent categoryContent = (ProductCategorizedImages.CategoryContent) CollectionsKt.m123365x0(list, m81988T(interfaceC53434f1));
        if (categoryContent != null && (productCategorizedContent = categoryContent.getProductCategorizedContent()) != null) {
            analyticsM65642f = C22464h0.m65642f(productCategorizedContent);
        }
        function1.invoke(new AbstractC27554c.b(new ProductGalleryAnalyticsData(referrerId, productIdentifierId, linkName, Integer.valueOf(m81988T(interfaceC53434f1)), Integer.valueOf(list.size()), null, analyticsM65642f, ProductGalleryAnalyticsData.a.f113595d, 32, null)));
        return Unit.f159932a;
    }

    /* renamed from: Z0 */
    public static final ClientSideAnalytics m82001Z0(ProductDialogToolbar productDialogToolbar, @NotNull ProductGalleryAnalyticsData.a productGalleryInteractionType, int i14, @NotNull String filterSelection, EnumC30361o enumC30361o) {
        Intrinsics.checkNotNullParameter(productGalleryInteractionType, "productGalleryInteractionType");
        Intrinsics.checkNotNullParameter(filterSelection, "filterSelection");
        int i15 = n.f101703b[productGalleryInteractionType.ordinal()];
        if (i15 == 1) {
            return C25173a.f90559a.m74836h(filterSelection, i14);
        }
        if (i15 == 2) {
            return C25173a.f90559a.m74831c(filterSelection);
        }
        if (i15 == 3) {
            return C25173a.f90559a.m74834f(filterSelection, i14);
        }
        if (i15 != 4) {
            return null;
        }
        int i16 = enumC30361o == null ? -1 : n.f101702a[enumC30361o.ordinal()];
        if (i16 == 1) {
            return m82004a1(EnumC30359m.f113610f.getValue(), productDialogToolbar);
        }
        if (i16 != 2) {
            return null;
        }
        return m82004a1(EnumC30359m.f113609e.getValue(), productDialogToolbar);
    }

    /* renamed from: a0 */
    public static final Unit m82003a0(ProductFullGalleryData productFullGalleryData, Function1 function1, ProductImageGallery productImageGallery, InterfaceC53434f1 interfaceC53434f1) {
        if (productFullGalleryData == null || productFullGalleryData.m90698a() == null) {
            return Unit.f159932a;
        }
        String productIdentifierId = productImageGallery.getProductIdentifierId();
        C25173a c25173a = C25173a.f90559a;
        function1.invoke(new AbstractC27554c.b(new ProductGalleryAnalyticsData(c25173a.m74832d().getReferrerId(), productIdentifierId, c25173a.m74832d().getLinkName(), null, null, null, null, ProductGalleryAnalyticsData.a.f113599h, Constants.SWIPE_MIN_DISTANCE, null)));
        function1.invoke(new AbstractC27554c.GalleryDialog(EnumC30361o.f113618e, m81988T(interfaceC53434f1), null, false, null, 28, null));
        return Unit.f159932a;
    }

    /* renamed from: a1 */
    public static final ClientSideAnalytics m82004a1(@NotNull String elementId, ProductDialogToolbar productDialogToolbar) {
        List<ProductDialogToolbar.Action> listM174638a;
        Object next;
        EgdsToolbarActionButton egdsToolbarActionButton;
        EgdsToolbarActionButton.OnEGDSOverlayButton onEGDSOverlayButton;
        EgdsOverlayButton egdsOverlayButton;
        EgdsOverlayButton.Analytics analytics;
        EgdsOverlayButton egdsOverlayButton2;
        Intrinsics.checkNotNullParameter(elementId, "elementId");
        if (productDialogToolbar != null && (listM174638a = productDialogToolbar.m174638a()) != null) {
            Iterator<T> it = listM174638a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EgdsToolbarActionButton.OnEGDSOverlayButton onEGDSOverlayButton2 = ((ProductDialogToolbar.Action) next).getEgdsToolbarActionButton().getOnEGDSOverlayButton();
                if (Intrinsics.m123810e((onEGDSOverlayButton2 == null || (egdsOverlayButton2 = onEGDSOverlayButton2.getEgdsOverlayButton()) == null) ? null : egdsOverlayButton2.getEgdsElementId(), elementId)) {
                    break;
                }
            }
            ProductDialogToolbar.Action action = (ProductDialogToolbar.Action) next;
            if (action != null && (egdsToolbarActionButton = action.getEgdsToolbarActionButton()) != null && (onEGDSOverlayButton = egdsToolbarActionButton.getOnEGDSOverlayButton()) != null && (egdsOverlayButton = onEGDSOverlayButton.getEgdsOverlayButton()) != null && (analytics = egdsOverlayButton.getAnalytics()) != null) {
                return analytics.getClientSideAnalytics();
            }
        }
        return null;
    }

    /* renamed from: b0 */
    public static final Unit m82006b0(Modifier modifier, String str, Function1 function1, ProductCarouselConfigState productCarouselConfigState, AbstractC76863d abstractC76863d, String str2, ProductFullGalleryData productFullGalleryData, InterfaceC29139e interfaceC29139e, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m81978O(modifier, str, function1, productCarouselConfigState, abstractC76863d, str2, productFullGalleryData, interfaceC29139e, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: b1 */
    public static final void m82007b1(Context context, String str, InterfaceC29139e interfaceC29139e) {
        if (str != null) {
            C57178i c57178iM178252a = new C57178i.a(context).m178255d(str).m178252a();
            if (interfaceC29139e == null || interfaceC29139e.mo86755b(c57178iM178252a) == null) {
                C29135a.m86713a(context).mo86755b(c57178iM178252a);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0488  */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82009c0(androidx.compose.p019ui.Modifier r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, @org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r28, @org.jetbrains.annotations.NotNull final yn2.C85777a r29, @org.jetbrains.annotations.NotNull final aw3.InterfaceC5625s0<fm2.ProductCarouselConfigState> r30, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<ls.ProductGalleryQuery.Data> r31, iz2.InterfaceC35841c r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 1194
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fm2.C27606t0.m82009c0(androidx.compose.ui.Modifier, java.lang.String, md0.jx2, yn2.a, aw3.s0, uz2.d, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c1 */
    public static final void m82010c1(@NotNull MainProductGalleryData galleryData, @NotNull Function1<? super AbstractC27554c, Unit> galleryAction, ProductImageGallery productImageGallery, ProductDialogToolbar productDialogToolbar, String str) {
        List<ProductImageGallery.CategorizedImage> listM174598d;
        ProductCategorizedImages productCategorizedImages;
        List<ProductCategorizedImages.Image> listM174585i;
        Intrinsics.checkNotNullParameter(galleryData, "galleryData");
        Intrinsics.checkNotNullParameter(galleryAction, "galleryAction");
        ClientSideAnalytics clientSideAnalyticsM82001Z0 = m82001Z0(productDialogToolbar, galleryData.getProductGalleryInteractionType(), galleryData.getImageIndex(), galleryData.getFilterSelection(), galleryData.getListType());
        ProductImageInfo.Analytics analytics = null;
        String linkName = clientSideAnalyticsM82001Z0 != null ? clientSideAnalyticsM82001Z0.getLinkName() : null;
        String referrerId = clientSideAnalyticsM82001Z0 != null ? clientSideAnalyticsM82001Z0.getReferrerId() : null;
        Integer imageSize = galleryData.getImageSize();
        int imageIndex = galleryData.getImageIndex();
        String filterSelection = galleryData.getFilterSelection();
        if (productImageGallery != null && (listM174598d = productImageGallery.m174598d()) != null) {
            Iterator<ProductImageGallery.CategorizedImage> it = productImageGallery.m174598d().iterator();
            int i14 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i14 = -1;
                    break;
                } else if (Intrinsics.m123810e(it.next().getProductCategorizedImages().getCategoryId(), galleryData.getFilterSelection())) {
                    break;
                } else {
                    i14++;
                }
            }
            ProductImageGallery.CategorizedImage categorizedImage = (ProductImageGallery.CategorizedImage) CollectionsKt.m123365x0(listM174598d, i14);
            if (categorizedImage != null && (productCategorizedImages = categorizedImage.getProductCategorizedImages()) != null && (listM174585i = productCategorizedImages.m174585i()) != null) {
                List<ProductCategorizedImages.Image> list = listM174585i;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    arrayList.add(((ProductCategorizedImages.Image) it4.next()).getProductImageInfo().getAnalytics());
                }
                analytics = (ProductImageInfo.Analytics) CollectionsKt.m123365x0(arrayList, galleryData.getImageIndex());
            }
        }
        galleryAction.invoke(new AbstractC27554c.b(new ProductGalleryAnalyticsData(referrerId, str, linkName, Integer.valueOf(imageIndex), imageSize, filterSelection, analytics, galleryData.getProductGalleryInteractionType())));
    }

    /* renamed from: d0 */
    public static final Unit m82012d0(InterfaceC35841c interfaceC35841c, C53095d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: d1 */
    public static final void m82013d1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull ClientSideAnalytics event) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC74590v.a.m234672f(interfaceC74590v, event.getReferrerId(), event.getLinkName(), String.valueOf(event.getEventType()), null, 8, null);
    }

    /* renamed from: e0 */
    public static final Unit m82015e0(InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1) {
        C84086k.m264625d(interfaceC84103o0, null, null, new f(interfaceC53449i1, null), 3, null);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: e1 */
    public static final ProductCategorizedImages.CategoryContent m82016e1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new ProductCategorizedImages.CategoryContent("CategoryContent", new ProductCategorizedContent("ProductCategorizedContent", new ProductCategorizedContent.OnProductImageInfo("ProductImageInfo", new ProductImageInfo(new ProductImageInfo.Image("", new ProductImage(null, str, "", null)), new ProductImageInfo.LowResImage("", new ProductImage(null, str, "", null)), null, null, null, "")), null));
    }

    /* renamed from: f0 */
    public static final Unit m82018f0(C85777a c85777a, AbstractC27554c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c85777a.m269338u3(it);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m82020g0(C85777a c85777a, AbstractC27554c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c85777a.m269338u3(it);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m82022h0(Modifier modifier, String str, ProductIdentifierInput productIdentifierInput, C85777a c85777a, InterfaceC5625s0 interfaceC5625s0, AbstractC76863d abstractC76863d, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82009c0(modifier, str, productIdentifierInput, c85777a, interfaceC5625s0, abstractC76863d, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final boolean m82024i0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: j0 */
    public static final void m82026j0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f9  */
    /* renamed from: k0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82028k0(androidx.compose.p019ui.Modifier r27, final java.lang.String r28, kotlin.jvm.functions.Function0<kotlin.Unit> r29, final uz2.AbstractC76863d<ls.ProductGalleryQuery.Data> r30, final yn2.C85777a r31, final kotlin.jvm.functions.Function1<? super fm2.AbstractC27554c, kotlin.Unit> r32, final md0.ProductIdentifierInput r33, final aw3.InterfaceC5625s0<fm2.ProductCarouselConfigState> r34, kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<mo.RandomAccessOneQuery.Data>> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fm2.C27606t0.m82028k0(androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function0, uz2.d, yn2.a, kotlin.jvm.functions.Function1, md0.jx2, aw3.s0, n0.d3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l0 */
    public static final Unit m82030l0() {
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final boolean m82032m0(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: n0 */
    public static final AbstractC27554c.GalleryDialog m82034n0(InterfaceC53426d3<AbstractC27554c.GalleryDialog> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: o0 */
    public static final ProductFullGalleryData m82036o0(InterfaceC53426d3<ProductFullGalleryData> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: p0 */
    public static final ProductFullGalleryData m82038p0(InterfaceC53426d3 interfaceC53426d3) {
        return m82036o0(interfaceC53426d3);
    }

    /* renamed from: q0 */
    public static final Unit m82040q0(C85777a c85777a) {
        c85777a.m269343z3(false, null);
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final Unit m82042r0(Modifier modifier, String str, Function0 function0, AbstractC76863d abstractC76863d, C85777a c85777a, Function1 function1, ProductIdentifierInput productIdentifierInput, InterfaceC5625s0 interfaceC5625s0, InterfaceC53426d3 interfaceC53426d3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82028k0(modifier, str, function0, abstractC76863d, c85777a, function1, productIdentifierInput, interfaceC5625s0, interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final void m82044s0(Modifier modifier, @NotNull final InterfaceC5625s0<ProductCarouselConfigState> carouselConfigState, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(carouselConfigState, "carouselConfigState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1521682002);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(carouselConfigState) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1521682002, i16, -1, "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselLoadingSkeleton (ProductCarousel.kt:227)");
            }
            final ProductCarouselConfigState productCarouselConfigState = (ProductCarouselConfigState) C77246a.m242495c(carouselConfigState, null, null, null, interfaceC3048aMo12172C, (i16 >> 3) & 14, 7).getValue();
            boolean zM232451W = C73742t0.m232451W((EnumC43634c) interfaceC3048aMo12172C.mo12231e(C21585p.m63427h()));
            final int i18 = ((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp / 2;
            Modifier modifierM7573h = C2043r1.m7573h(modifier4, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(897212078);
            boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(i18);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fm2.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27606t0.m82046t0(i18, (Modifier) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245701d = C78228k.m245701d(modifierM7573h, zM232451W, (Function1) objMo12199O);
            boolean z14 = !zM232451W;
            interfaceC3048aMo12172C.mo12271u(897214846);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(productCarouselConfigState);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: fm2.p0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27606t0.m82048u0(productCarouselConfigState, (Modifier) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245701d2 = C78228k.m245701d(modifierM245701d, z14, (Function1) objMo12199O2);
            modifier3 = modifier4;
            C60875j.m190233i(modifierM245701d2, EnumC21639b.f74830d, 0.0f, 0.0f, 0.0f, null, true, null, interfaceC3048aMo12172C, 1572912, 188);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fm2.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27606t0.m82050v0(modifier3, carouselConfigState, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t0 */
    public static final Modifier m82046t0(int i14, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C2043r1.m7574i(conditional, C42759h.m134762p(i14));
    }

    /* renamed from: u0 */
    public static final Modifier m82048u0(ProductCarouselConfigState productCarouselConfigState, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C2012h.m7455b(conditional, productCarouselConfigState.getAspectRatio().getValue(), false, 2, null);
    }

    /* renamed from: v0 */
    public static final Unit m82050v0(Modifier modifier, InterfaceC5625s0 interfaceC5625s0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82044s0(modifier, interfaceC5625s0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final void m82052w0(final Modifier modifier, final int i14, final Function1<? super AbstractC27554c, Unit> function1, final ProductCarouselConfigState productCarouselConfigState, final List<ProductCategorizedImages.CategoryContent> list, final ProductFullGalleryData productFullGalleryData, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Function1<? super AbstractC27554c, Unit> function12;
        ProductCarouselConfigState productCarouselConfigState2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1369690124);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            function12 = function1;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        } else {
            function12 = function1;
        }
        if ((i15 & 3072) == 0) {
            productCarouselConfigState2 = productCarouselConfigState;
            i16 |= interfaceC3048aMo12172C.mo12268t(productCarouselConfigState2) ? 2048 : 1024;
        } else {
            productCarouselConfigState2 = productCarouselConfigState;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(productFullGalleryData) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1369690124, i16, -1, "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselOverlay (ProductCarousel.kt:847)");
            }
            interfaceC3048aMo12172C.mo12271u(1527284326);
            final C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1527287332);
            int i17 = i16 & 112;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list) | (i17 == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fm2.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27606t0.m82054x0(list, i14, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null);
            AbstractC82441k.Overlay overlay = new AbstractC82441k.Overlay(EnumC82438h.f340257k);
            AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(C18376R.drawable.icon__play_arrow, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(1527302967);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c20520z) | ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(list) | (i17 == 32) | interfaceC3048aMo12172C.mo12203Q(productFullGalleryData) | ((i16 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                final Function1<? super AbstractC27554c, Unit> function13 = function12;
                final ProductCarouselConfigState productCarouselConfigState3 = productCarouselConfigState2;
                Object obj = new Function0() { // from class: fm2.k0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27606t0.m82056y0(c20520z, function13, list, i14, productCarouselConfigState3, productFullGalleryData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
                objMo12199O2 = obj;
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(overlay, (Function0) objMo12199O2, modifierM241498f, iconOnly, null, null, false, false, false, null, interfaceC3048aMo12172C, 6, 1008);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fm2.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C27606t0.m82058z0(modifier, i14, function1, productCarouselConfigState, list, productFullGalleryData, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: x0 */
    public static final Unit m82054x0(List list, int i14, InterfaceC77038w semantics) {
        ProductCategorizedContent productCategorizedContent;
        ProductCategorizedContent.OnProductVideoInfo onProductVideoInfo;
        ProductVideoInfo productVideoInfo;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        ProductCategorizedImages.CategoryContent categoryContent = (ProductCategorizedImages.CategoryContent) CollectionsKt.m123365x0(list, i14);
        String strM65648l = (categoryContent == null || (productCategorizedContent = categoryContent.getProductCategorizedContent()) == null || (onProductVideoInfo = productCategorizedContent.getOnProductVideoInfo()) == null || (productVideoInfo = onProductVideoInfo.getProductVideoInfo()) == null) ? null : C22464h0.m65648l(productVideoInfo);
        if (strM65648l == null) {
            strM65648l = "";
        }
        C77035t.m241632d0(semantics, strM65648l);
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final Unit m82056y0(C20520z c20520z, Function1 function1, List list, int i14, ProductCarouselConfigState productCarouselConfigState, ProductFullGalleryData productFullGalleryData) {
        ProductCategorizedContent productCategorizedContent;
        ProductCategorizedContent.OnProductVideoInfo onProductVideoInfo;
        ProductVideoInfo productVideoInfo;
        c20520z.m59848h(new FullScreenDialogData(null, null, null, null, null, null, C76975c.m241306c(-659227303, true, new h(productCarouselConfigState, list, i14, c20520z, productFullGalleryData, function1)), 0, null, 439, null));
        ProductCategorizedImages.CategoryContent categoryContent = (ProductCategorizedImages.CategoryContent) CollectionsKt.m123365x0(list, i14);
        function1.invoke(new AbstractC27554c.ProductGalleryVideoTracking((categoryContent == null || (productCategorizedContent = categoryContent.getProductCategorizedContent()) == null || (onProductVideoInfo = productCategorizedContent.getOnProductVideoInfo()) == null || (productVideoInfo = onProductVideoInfo.getProductVideoInfo()) == null) ? null : C22464h0.m65647k(productVideoInfo), "PDP Image Mosaic", null, null, EnumC30365s.f113627e, 12, null));
        return Unit.f159932a;
    }

    /* renamed from: z0 */
    public static final Unit m82058z0(Modifier modifier, int i14, Function1 function1, ProductCarouselConfigState productCarouselConfigState, List list, ProductFullGalleryData productFullGalleryData, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82052w0(modifier, i14, function1, productCarouselConfigState, list, productFullGalleryData, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }
}
