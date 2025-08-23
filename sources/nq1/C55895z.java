package nq1;

import android.content.res.Resources;
import androidx.compose.animation.C1825m;
import androidx.compose.foundation.gestures.C1944v0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2774l3;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.data.SuggestionResultType;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.p063eg.shareduicomponents.lodging.C9324R;
import db3.C21571b;
import db3.C21585p;
import db3.EGDSColorTheme;
import du3.C23268a;
import eb3.C24469a;
import ik3.InterfaceC34871d;
import ik3.PagerState;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.C76936o1;
import kotlin.C76945q2;
import kotlin.C76960v1;
import kotlin.C76963w1;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC76972z1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import lu3.C45420c;
import md0.uh1;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import nq1.AbstractC55875h0;
import nq1.C55895z;
import of2.AbstractC57466a;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p196e1.AbstractC23811c;
import p396l2.C42759h;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p607t1.C71323b;
import p607t1.C71327f;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qr1.C62959d;
import qr1.C62963h;
import rf2.AbstractC65360e0;
import s72.C68042r;
import sc2.C68226j0;
import tc2.C72095a;
import tc2.C72096b;
import tz2.InterfaceC74590v;
import vc2.C77628d;
import vc2.PropertyGalleryAnalyticsData;
import vc2.PropertyGalleryData;
import vc2.PropertyGalleryFullScreenData;
import wa3.C79048f;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ImageCarousel.kt */
@Metadata(m122959d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a·\u0002\u0010'\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042F\b\u0002\u0010\u000f\u001a@\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006j\u0004\u0018\u0001`\u000e2'\b\u0002\u0010\u0012\u001a!\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\r0\u0010j\u0002`\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u00192\b\b\u0002\u0010\u001f\u001a\u00020\u00192\b\b\u0002\u0010 \u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020\u00192#\b\u0002\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\"¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\r0\u00102\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010%H\u0007¢\u0006\u0004\b'\u0010(\u001aR\u0010-\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00132\u0006\u0010,\u001a\u00020+2!\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\"¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\r0\u0010H\u0002¢\u0006\u0004\b-\u0010.\u001ap\u00101\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020/2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u00100\u001a\u00020\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u00192'\b\u0002\u0010\u0012\u001a!\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\r0\u0010j\u0002`\u0011H\u0001¢\u0006\u0004\b1\u00102\u001a9\u00108\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00132\b\u00105\u001a\u0004\u0018\u0001042\u000e\u00106\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010%2\u0006\u00107\u001a\u00020\u0004H\u0003¢\u0006\u0004\b8\u00109\u001a~\u0010@\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u00010\u00132\b\u0010;\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u00192\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010%2#\b\u0002\u0010?\u001a\u001d\u0012\u0013\u0012\u00110>¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020\r0\u0010H\u0003¢\u0006\u0004\b@\u0010A\u001a#\u0010B\u001a\u00020\u00002\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\r0\u0010H\u0002¢\u0006\u0004\bB\u0010C\u001a5\u0010J\u001a\u00020\r2\u0006\u0010E\u001a\u00020D2\b\b\u0002\u0010F\u001a\u00020\u00042\b\b\u0002\u0010H\u001a\u00020G2\b\b\u0002\u0010I\u001a\u00020GH\u0003¢\u0006\u0004\bJ\u0010K\u001a+\u0010M\u001a\u00020\r2\u0006\u0010E\u001a\u00020D2\b\b\u0002\u0010L\u001a\u00020\u00042\b\b\u0002\u0010H\u001a\u00020GH\u0003¢\u0006\u0004\bM\u0010N\u001a'\u0010R\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020\u0004H\u0002¢\u0006\u0004\bR\u0010S\u001a/\u0010U\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\u0004H\u0002¢\u0006\u0004\bU\u0010V\u001a/\u0010X\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u0004H\u0002¢\u0006\u0004\bX\u0010V*v\u0010Y\"8\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u000628\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006*@\u0010Z\"\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\r0\u00102\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\r0\u0010¨\u0006c²\u0006\u000e\u0010[\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010]\u001a\u00020\\8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010^\u001a\u00020\\8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010_\u001a\u00020\\8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010`\u001a\u00020G8\nX\u008a\u0084\u0002²\u0006\f\u0010b\u001a\u00020a8\nX\u008a\u0084\u0002²\u0006\f\u0010`\u001a\u00020G8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lvc2/c;", "data", "", "startIndex", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "Lnq1/b;", "photos", "", "Lcom/eg/shareduicomponents/common/composable/egds/imagecarousel/ImageCarouselImageTapHandler;", "customImageTapHandler", "Lkotlin/Function1;", "Lcom/eg/shareduicomponents/common/composable/egds/imagecarousel/ImageCarouselPageChanged;", "onPageChanged", "", "testTag", "Lqc3/a;", "imageAspectRatio", "Lqc3/c;", "imageContentMode", "", "displaysImageCounter", "Lnq1/i0;", "pagerIndexType", "displaysLabel", "isPinchToZoomEnabled", "isRoomsAndRates", "isFullScreenMode", "isInRoomCard", "Lrf2/e0;", "propertyInteraction", "propertyUnitCategorizationInteraction", "Lkotlin/Function0;", "onImageClick", "u", "(Landroidx/compose/ui/Modifier;Lvc2/c;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lqc3/a;Lqc3/c;ZLnq1/i0;ZZZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "currentPage", "trigger", "Lvc2/b$a;", "roomInteractionType", "m0", "(Lvc2/c;ILjava/lang/String;Lvc2/b$a;Lkotlin/jvm/functions/Function1;)V", "Lvc2/e;", "show3x2ImageRatio", "G", "(Landroidx/compose/ui/Modifier;Lvc2/e;ILjava/lang/String;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "counterText", "Lqr1/d;", "iconData", "onClick", "imageCount", "J", "(Ljava/lang/String;Lqr1/d;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/a;I)V", "imageUrl", "imageContentDescription", "placeHolderResId", "onClickListener", "Lnq1/h0;", "interaction", "M", "(Ljava/lang/String;Ljava/lang/String;Lqc3/a;Lqc3/c;Ljava/lang/Integer;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "n0", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "Lik3/f;", "pagerState", "maxTotalDots", "Landroidx/compose/ui/graphics/Color;", "selectedColor", "unSelectedColor", "X", "(Lik3/f;IJJLandroidx/compose/runtime/a;II)V", "maxTotalLines", "a0", "(Lik3/f;IJLandroidx/compose/runtime/a;II)V", "itemIndex", "totalItems", "totalIndicators", "p0", "(III)I", "middleRight", "o0", "(IIII)I", "middle", "q0", "ImageCarouselImageTapHandler", "ImageCarouselPageChanged", "isOnScreenElementsVisible", "", "scale", "offsetX", "offsetY", "colorAnimation", "Ll2/h;", "sizeAnimation", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nq1.z */
/* loaded from: classes18.dex */
public final class C55895z {

    /* compiled from: ImageCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nq1.z$a */
    public static final class a implements Function4<InterfaceC34871d, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ImageCarouselData> f221723d;

        /* renamed from: e */
        public final /* synthetic */ EnumC62199a f221724e;

        /* renamed from: f */
        public final /* synthetic */ EnumC62201c f221725f;

        /* renamed from: g */
        public final /* synthetic */ boolean f221726g;

        /* renamed from: h */
        public final /* synthetic */ boolean f221727h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f221728i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC65360e0, Unit> f221729j;

        /* renamed from: k */
        public final /* synthetic */ PagerState f221730k;

        /* renamed from: l */
        public final /* synthetic */ PropertyGalleryData f221731l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC84103o0 f221732m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f221733n;

        /* renamed from: o */
        public final /* synthetic */ boolean f221734o;

        /* compiled from: ImageCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.egds.imagecarousel.ImageCarouselKt$ImageCarousel$4$1$2$1$2$1$1", m123675f = "ImageCarousel.kt", m123676l = {356}, m123677m = "invokeSuspend")
        /* renamed from: nq1.z$a$a, reason: collision with other inner class name */
        public static final class C90011a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f221735d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f221736e;

            /* renamed from: f */
            public final /* synthetic */ int f221737f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90011a(PagerState pagerState, int i14, Continuation<? super C90011a> continuation) {
                super(2, continuation);
                this.f221736e = pagerState;
                this.f221737f = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90011a(this.f221736e, this.f221737f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f221735d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    PagerState pagerState = this.f221736e;
                    int i15 = this.f221737f;
                    this.f221735d = 1;
                    if (PagerState.m104306e(pagerState, i15, 0.0f, this, 2, null) == objM68194g) {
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
                return ((C90011a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<ImageCarouselData> list, EnumC62199a enumC62199a, EnumC62201c enumC62201c, boolean z14, boolean z15, Function0<Unit> function0, Function1<? super AbstractC65360e0, Unit> function1, PagerState pagerState, PropertyGalleryData propertyGalleryData, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z16) {
            this.f221723d = list;
            this.f221724e = enumC62199a;
            this.f221725f = enumC62201c;
            this.f221726g = z14;
            this.f221727h = z15;
            this.f221728i = function0;
            this.f221729j = function1;
            this.f221730k = pagerState;
            this.f221731l = propertyGalleryData;
            this.f221732m = interfaceC84103o0;
            this.f221733n = interfaceC53449i1;
            this.f221734o = z16;
        }

        /* renamed from: i */
        public static final Unit m174401i(Function0 function0, Function1 function1, int i14) {
            if (function0 != null) {
                function0.invoke();
            }
            function1.invoke(new AbstractC65360e0.i(i14));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m174402k(PagerState pagerState, PropertyGalleryData propertyGalleryData, Function1 function1, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, AbstractC55875h0 interaction) {
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            if (interaction instanceof AbstractC55875h0.b) {
                int iM104309f = pagerState.m104309f();
                boolean isSwipeLeft = ((AbstractC55875h0.b) interaction).getIsSwipeLeft();
                if (!isSwipeLeft ? iM104309f > 0 : iM104309f < pagerState.m104316m() - 1) {
                    int i14 = isSwipeLeft ? iM104309f + 1 : iM104309f - 1;
                    ImageCarouselData imageCarouselData = (ImageCarouselData) CollectionsKt.m123365x0(propertyGalleryData.m243525g(), pagerState.m104309f());
                    ClientSideAnalytics analytics = imageCarouselData != null ? imageCarouselData.getAnalytics() : null;
                    String strM243528a = C77628d.m243528a(propertyGalleryData, analytics != null ? analytics.getReferrerId() : null, "MediaGallery", "click" + (isSwipeLeft ? "Left" : "Right") + TypeaheadConstants.DOT_VALUE + iM104309f);
                    String propertyId = propertyGalleryData.getPropertyId();
                    int size = propertyGalleryData.m243525g().size();
                    List<CarouselImageTrackingData> listM243520b = propertyGalleryData.m243520b();
                    function1.invoke(new AbstractC65360e0.o(new PropertyGalleryAnalyticsData(strM243528a, propertyId, analytics != null ? analytics.getLinkName() : null, Integer.valueOf(iM104309f), Integer.valueOf(size), null, listM243520b != null ? (CarouselImageTrackingData) CollectionsKt.m123365x0(listM243520b, iM104309f) : null, PropertyGalleryAnalyticsData.a.f316618t, 32, null)));
                    C84086k.m264625d(interfaceC84103o0, null, null, new C90011a(pagerState, i14, null), 3, null);
                }
            } else {
                if (!(interaction instanceof AbstractC55875h0.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                C55895z.m174335F(interfaceC53449i1, !((AbstractC55875h0.a) interaction).getIsZoomedIn());
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m174403h(InterfaceC34871d HorizontalPager, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            final InterfaceC53449i1<Boolean> interfaceC53449i1;
            Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
            if ((i15 & 48) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
            } else {
                i16 = i15;
            }
            if ((i16 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1973771119, i16, -1, "com.eg.shareduicomponents.common.composable.egds.imagecarousel.ImageCarousel.<anonymous>.<anonymous>.<anonymous> (ImageCarousel.kt:300)");
            }
            List<ImageCarouselData> list = this.f221723d;
            EnumC62199a enumC62199a = this.f221724e;
            EnumC62201c enumC62201c = this.f221725f;
            boolean z14 = this.f221726g;
            boolean z15 = this.f221727h;
            final Function0<Unit> function0 = this.f221728i;
            final Function1<AbstractC65360e0, Unit> function1 = this.f221729j;
            final PagerState pagerState = this.f221730k;
            final PropertyGalleryData propertyGalleryData = this.f221731l;
            final InterfaceC84103o0 interfaceC84103o0 = this.f221732m;
            InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f221733n;
            boolean z16 = this.f221734o;
            Modifier.Companion companion = Modifier.INSTANCE;
            int i17 = i16;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            String url = list.get(i14).getUrl();
            String description = list.get(i14).getDescription();
            Integer placeHolderResId = list.get(i14).getPlaceHolderResId();
            boolean z17 = z14 && z15;
            interfaceC3048a.mo12271u(924809212);
            boolean zMo12268t = ((i17 & 112) == 32) | interfaceC3048a.mo12268t(function0) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nq1.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55895z.a.m174401i(function0, function1, i14);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(924821595);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(pagerState) | interfaceC3048a.mo12203Q(propertyGalleryData) | interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(interfaceC84103o0);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                interfaceC53449i1 = interfaceC53449i12;
                Object obj = new Function1() { // from class: nq1.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C55895z.a.m174402k(pagerState, propertyGalleryData, function1, interfaceC84103o0, interfaceC53449i1, (AbstractC55875h0) obj2);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O2 = obj;
            } else {
                interfaceC53449i1 = interfaceC53449i12;
            }
            interfaceC3048a.mo12262r();
            C55895z.m174342M(url, description, enumC62199a, enumC62201c, placeHolderResId, z17, function02, (Function1) objMo12199O2, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12271u(924915743);
            if (C55895z.m174334E(interfaceC53449i1)) {
                String description2 = list.get(i14).getDescription();
                if (description2 == null || !z16) {
                    description2 = null;
                }
                if (description2 != null) {
                    C18465v0.m46468a(description2, new AbstractC52073a.c(null, EnumC52075c.f208134e, 0, null, 13, null), C1998d1.m7348k(companion, C18518c.f60317a.m48143E4(interfaceC3048a, C18518c.f60318b)), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC34871d interfaceC34871d, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m174403h(interfaceC34871d, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ImageCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.egds.imagecarousel.ImageCarouselKt$ImageCarousel$5$1", m123675f = "ImageCarousel.kt", m123676l = {418}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: nq1.z$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f221738d;

        /* renamed from: e */
        public final /* synthetic */ int f221739e;

        /* renamed from: f */
        public final /* synthetic */ List<ImageCarouselData> f221740f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f221741g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, List<ImageCarouselData> list, PagerState pagerState, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f221739e = i14;
            this.f221740f = list;
            this.f221741g = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f221739e, this.f221740f, this.f221741g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f221738d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Integer numM123672d = Boxing.m123672d(this.f221739e);
                List<ImageCarouselData> list = this.f221740f;
                int iIntValue = numM123672d.intValue();
                if (iIntValue <= 0 || iIntValue >= list.size()) {
                    numM123672d = null;
                }
                if (numM123672d != null) {
                    PagerState pagerState = this.f221741g;
                    int iIntValue2 = numM123672d.intValue();
                    if (pagerState.m104316m() != 0) {
                        this.f221738d = 1;
                        if (PagerState.m104307s(pagerState, iIntValue2, 0.0f, this, 2, null) == objM68194g) {
                            return objM68194g;
                        }
                    }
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ImageCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.egds.imagecarousel.ImageCarouselKt$ImageCarousel$6$1", m123675f = "ImageCarousel.kt", m123676l = {424}, m123677m = "invokeSuspend")
    /* renamed from: nq1.z$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f221742d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f221743e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f221744f;

        /* compiled from: ImageCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nq1.z$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f221745d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1) {
                this.f221745d = function1;
            }

            /* renamed from: a */
            public final Object m174406a(int i14, Continuation<? super Unit> continuation) {
                this.f221745d.invoke(Boxing.m123672d(i14));
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m174406a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(PagerState pagerState, Function1<? super Integer, Unit> function1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f221743e = pagerState;
            this.f221744f = function1;
        }

        /* renamed from: n */
        public static final int m174405n(PagerState pagerState) {
            return pagerState.m104309f();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f221743e, this.f221744f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f221742d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final PagerState pagerState = this.f221743e;
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: nq1.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C55895z.c.m174405n(pagerState));
                    }
                }));
                a aVar = new a(this.f221744f);
                this.f221742d = 1;
                if (interfaceC5604iM25707t.collect(aVar, this) == objM68194g) {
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

    /* compiled from: ImageCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nq1.z$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f221746d;

        /* renamed from: e */
        public final /* synthetic */ PropertyGalleryData f221747e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f221748f;

        /* renamed from: g */
        public final /* synthetic */ boolean f221749g;

        /* renamed from: h */
        public final /* synthetic */ boolean f221750h;

        /* renamed from: i */
        public final /* synthetic */ C20520z f221751i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC65360e0, Unit> f221752j;

        /* compiled from: ImageCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: nq1.z$d$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PropertyGalleryData f221753d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f221754e;

            /* renamed from: f */
            public final /* synthetic */ boolean f221755f;

            /* renamed from: g */
            public final /* synthetic */ boolean f221756g;

            /* renamed from: h */
            public final /* synthetic */ C20520z f221757h;

            /* renamed from: i */
            public final /* synthetic */ Function1<AbstractC65360e0, Unit> f221758i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(PropertyGalleryData propertyGalleryData, PagerState pagerState, boolean z14, boolean z15, C20520z c20520z, Function1<? super AbstractC65360e0, Unit> function1) {
                this.f221753d = propertyGalleryData;
                this.f221754e = pagerState;
                this.f221755f = z14;
                this.f221756g = z15;
                this.f221757h = c20520z;
                this.f221758i = function1;
            }

            /* renamed from: i */
            public static final Unit m174410i(C20520z c20520z, Function1 function1, int i14) {
                c20520z.m59847g();
                function1.invoke(new AbstractC65360e0.f(i14));
                return Unit.f159932a;
            }

            /* renamed from: k */
            public static final Unit m174411k(Function1 function1, AbstractC57466a it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof AbstractC57466a.c) {
                    function1.invoke(new AbstractC65360e0.p(((AbstractC57466a.c) it).getAnalytics()));
                } else if (it instanceof AbstractC57466a.a) {
                    AbstractC57466a.a aVar = (AbstractC57466a.a) it;
                    function1.invoke(new AbstractC65360e0.h(aVar.getIndex(), aVar.getSwipeDirection()));
                } else if (it instanceof AbstractC57466a.b) {
                    function1.invoke(new AbstractC65360e0.g(((AbstractC57466a.b) it).getIndex()));
                }
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m174412h(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1377381831, i14, -1, "com.eg.shareduicomponents.common.composable.egds.imagecarousel.ImageCarousel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ImageCarousel.kt:202)");
                }
                List<ImageCarouselData> listM243525g = this.f221753d.m243525g();
                int iM104309f = this.f221754e.m104309f();
                Integer roomTypeCode = this.f221753d.getRoomTypeCode();
                Integer ratePlanCode = this.f221753d.getRatePlanCode();
                boolean z14 = this.f221755f;
                boolean z15 = this.f221756g;
                interfaceC3048a.mo12271u(924652234);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f221757h) | interfaceC3048a.mo12268t(this.f221758i);
                final C20520z c20520z = this.f221757h;
                final Function1<AbstractC65360e0, Unit> function1 = this.f221758i;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: nq1.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C55895z.d.a.m174410i(c20520z, function1, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function1 function12 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(924667138);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f221758i);
                final Function1<AbstractC65360e0, Unit> function13 = this.f221758i;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: nq1.c0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C55895z.d.a.m174411k(function13, (AbstractC57466a) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C68226j0.m214068z(null, null, null, listM243525g, iM104309f, z14, z15, roomTypeCode, ratePlanCode, function12, null, null, (Function1) objMo12199O2, interfaceC3048a, 0, 0, 3079);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m174412h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(boolean z14, PropertyGalleryData propertyGalleryData, PagerState pagerState, boolean z15, boolean z16, C20520z c20520z, Function1<? super AbstractC65360e0, Unit> function1) {
            this.f221746d = z14;
            this.f221747e = propertyGalleryData;
            this.f221748f = pagerState;
            this.f221749g = z15;
            this.f221750h = z16;
            this.f221751i = c20520z;
            this.f221752j = function1;
        }

        /* renamed from: a */
        public final void m174407a(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSColorTheme eGDSColorThemeM63344a;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(909858574, i14, -1, "com.eg.shareduicomponents.common.composable.egds.imagecarousel.ImageCarousel.<anonymous>.<anonymous>.<anonymous> (ImageCarousel.kt:196)");
            }
            if (this.f221746d) {
                interfaceC3048a.mo12271u(-1317276829);
                eGDSColorThemeM63344a = C21571b.m63344a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1317182031);
                eGDSColorThemeM63344a = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
                interfaceC3048a.mo12262r();
            }
            C24469a.m72288b(eGDSColorThemeM63344a, null, false, C76975c.m241308e(1377381831, true, new a(this.f221747e, this.f221748f, this.f221749g, this.f221750h, this.f221751i, this.f221752j), interfaceC3048a, 54), interfaceC3048a, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m174407a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ImageCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nq1.z$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C62959d f221759d;

        /* renamed from: e */
        public final /* synthetic */ String f221760e;

        public e(C62959d c62959d, String str) {
            this.f221759d = c62959d;
            this.f221760e = str;
        }

        /* renamed from: a */
        public final void m174413a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1754542321, i14, -1, "com.eg.shareduicomponents.common.composable.egds.imagecarousel.ImageCounter.<anonymous>.<anonymous> (ImageCarousel.kt:537)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C62959d c62959d = this.f221759d;
            String str = this.f221760e;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C62963h.m195963d(C1998d1.m7352o(C2043r1.m7587v(companion, C71327f.m223050a(C18515R.dimen.badge__large__sizing, interfaceC3048a, 0)), C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a, 0), C71327f.m223050a(C18515R.dimen.spacing__0x__half, interfaceC3048a, 0), 0.0f, 0.0f, 12, null), c62959d == null ? new C62959d("icon__photo_library", "icon__photo_library", uh1.MEDIUM, null, null, null, 56, null) : c62959d, Integer.valueOf(C18515R.color.neutral__white), null, null, null, interfaceC3048a, C62959d.f251130g << 3, 56);
            if (str.length() <= 0) {
                str = null;
            }
            interfaceC3048a.mo12271u(-1516979997);
            if (str != null) {
                interfaceC3048a.mo12271u(-1516978270);
                C81400d.a aVar = new C81400d.a(0, 1, null);
                int iM257456o = aVar.m257456o(new SpanStyle(C71323b.m223039a(C18515R.color.neutral__white, interfaceC3048a, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
                try {
                    aVar.m257448g(str);
                    Unit unit = Unit.f159932a;
                    aVar.m257453l(iM257456o);
                    C81400d c81400dM257458q = aVar.m257458q();
                    interfaceC3048a.mo12262r();
                    C18465v0.m46469b(c81400dM257458q, new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7349l(companion, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a, 0), C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a, 0)), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                } catch (Throwable th4) {
                    aVar.m257453l(iM257456o);
                    throw th4;
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m174413a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ImageCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.egds.imagecarousel.ImageCarouselKt$ImageView$4$4$1", m123675f = "ImageCarousel.kt", m123676l = {645}, m123677m = "invokeSuspend")
    /* renamed from: nq1.z$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f221761d;

        /* renamed from: e */
        public /* synthetic */ Object f221762e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC55875h0, Unit> f221763f;

        /* renamed from: g */
        public final /* synthetic */ float f221764g;

        /* renamed from: h */
        public final /* synthetic */ float f221765h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Float> f221766i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Float> f221767j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Float> f221768k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super AbstractC55875h0, Unit> function1, float f14, float f15, InterfaceC53449i1<Float> interfaceC53449i1, InterfaceC53449i1<Float> interfaceC53449i12, InterfaceC53449i1<Float> interfaceC53449i13, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f221763f = function1;
            this.f221764g = f14;
            this.f221765h = f15;
            this.f221766i = interfaceC53449i1;
            this.f221767j = interfaceC53449i12;
            this.f221768k = interfaceC53449i13;
        }

        /* renamed from: n */
        public static final Unit m174415n(Function1 function1, float f14, float f15, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, C21061g c21061g, C21061g c21061g2, float f16, float f17) {
            if (C55895z.m174348S(interfaceC53449i1) == 0.0f && C55895z.m174346Q(interfaceC53449i12) == 0.0f && f16 == 1.0f && C55895z.m174344O(interfaceC53449i13) == 1.0f) {
                function1.invoke(new AbstractC55875h0.a(false));
                if (Math.abs(C21061g.m61896m(c21061g2.getPackedValue())) > 27.5f) {
                    if (C21061g.m61896m(c21061g2.getPackedValue()) < 0.0f) {
                        function1.invoke(new AbstractC55875h0.b(true));
                    } else if (C21061g.m61896m(c21061g2.getPackedValue()) > 0.0f) {
                        function1.invoke(new AbstractC55875h0.b(false));
                    }
                }
            } else {
                function1.invoke(new AbstractC55875h0.a(true));
                C55895z.m174345P(interfaceC53449i13, ((Number) C41123b.m123984v(Float.valueOf(C55895z.m174344O(interfaceC53449i13) * f16), C45420c.m143229b(1.0f, 4.0f))).floatValue());
                if (C55895z.m174344O(interfaceC53449i13) > 1.0f) {
                    float fM61896m = C21061g.m61896m(c21061g2.getPackedValue()) * C55895z.m174344O(interfaceC53449i13);
                    float fM61897n = C21061g.m61897n(c21061g2.getPackedValue()) * C55895z.m174344O(interfaceC53449i13);
                    float fM174344O = (float) (C55895z.m174344O(interfaceC53449i13) * 0.5d);
                    float f18 = f14 * fM174344O;
                    C55895z.m174347R(interfaceC53449i12, ((Number) C41123b.m123984v(Float.valueOf(C55895z.m174346Q(interfaceC53449i12) + fM61896m), C45420c.m143229b(-f18, f18))).floatValue());
                    float f19 = f15 * fM174344O;
                    C55895z.m174349T(interfaceC53449i1, ((Number) C41123b.m123984v(Float.valueOf(C55895z.m174348S(interfaceC53449i1) + fM61897n), C45420c.m143229b(-f19, f19))).floatValue());
                } else {
                    function1.invoke(new AbstractC55875h0.a(false));
                    C55895z.m174347R(interfaceC53449i12, 0.0f);
                    C55895z.m174349T(interfaceC53449i1, 0.0f);
                    C55895z.m174345P(interfaceC53449i13, 1.0f);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f221763f, this.f221764g, this.f221765h, this.f221766i, this.f221767j, this.f221768k, continuation);
            fVar.f221762e = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f221761d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f221762e;
                final Function1<AbstractC55875h0, Unit> function1 = this.f221763f;
                final float f14 = this.f221764g;
                final float f15 = this.f221765h;
                final InterfaceC53449i1<Float> interfaceC53449i1 = this.f221766i;
                final InterfaceC53449i1<Float> interfaceC53449i12 = this.f221767j;
                final InterfaceC53449i1<Float> interfaceC53449i13 = this.f221768k;
                Function4 function4 = new Function4() { // from class: nq1.d0
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        return C55895z.f.m174415n(function1, f14, f15, interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, (C21061g) obj2, (C21061g) obj3, ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                    }
                };
                this.f221761d = 1;
                if (C1944v0.m7109h(interfaceC45853e0, false, function4, this, 1, null) == objM68194g) {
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

    /* compiled from: ImageCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nq1.z$g */
    public static final class g implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f221769d;

        /* renamed from: e */
        public final /* synthetic */ int f221770e;

        /* renamed from: f */
        public final /* synthetic */ long f221771f;

        /* renamed from: g */
        public final /* synthetic */ long f221772g;

        /* renamed from: h */
        public final /* synthetic */ List<C42759h> f221773h;

        /* compiled from: Transition.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nq1.z$g$a */
        public static final class a extends Lambda implements Function3<C76960v1.b<Integer>, InterfaceC3048a, Integer, C76936o1<Color>> {

            /* renamed from: d */
            public static final a f221774d = new a();

            public a() {
                super(3);
            }

            @NotNull
            /* renamed from: a */
            public final C76936o1<Color> m174419a(@NotNull C76960v1.b<Integer> bVar, InterfaceC3048a interfaceC3048a, int i14) {
                interfaceC3048a.mo12271u(-1457805428);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1457805428, i14, -1, "androidx.compose.animation.animateColor.<anonymous> (Transition.kt:64)");
                }
                C76936o1<Color> c76936o1M240972l = C76914j.m240972l(0.0f, 0.0f, null, 7, null);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return c76936o1M240972l;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ C76936o1<Color> invoke(C76960v1.b<Integer> bVar, InterfaceC3048a interfaceC3048a, Integer num) {
                return m174419a(bVar, interfaceC3048a, num.intValue());
            }
        }

        /* compiled from: Transition.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nq1.z$g$b */
        public static final class b extends Lambda implements Function3<C76960v1.b<Integer>, InterfaceC3048a, Integer, C76936o1<C42759h>> {

            /* renamed from: d */
            public static final b f221775d = new b();

            public b() {
                super(3);
            }

            @NotNull
            /* renamed from: a */
            public final C76936o1<C42759h> m174420a(@NotNull C76960v1.b<Integer> bVar, InterfaceC3048a interfaceC3048a, int i14) {
                interfaceC3048a.mo12271u(-575880366);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-575880366, i14, -1, "androidx.compose.animation.core.animateDp.<anonymous> (Transition.kt:1994)");
                }
                C76936o1<C42759h> c76936o1M240972l = C76914j.m240972l(0.0f, 0.0f, C42759h.m134760k(C76945q2.m241073a(C42759h.INSTANCE)), 3, null);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return c76936o1M240972l;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ C76936o1<C42759h> invoke(C76960v1.b<Integer> bVar, InterfaceC3048a interfaceC3048a, Integer num) {
                return m174420a(bVar, interfaceC3048a, num.intValue());
            }
        }

        public g(PagerState pagerState, int i14, long j14, long j15, List<C42759h> list) {
            this.f221769d = pagerState;
            this.f221770e = i14;
            this.f221771f = j14;
            this.f221772g = j15;
            this.f221773h = list;
        }

        /* renamed from: g */
        public static final long m174416g(InterfaceC53426d3<Color> interfaceC53426d3) {
            return interfaceC53426d3.getValue().getValue();
        }

        /* renamed from: h */
        private static final float m174417h(InterfaceC53426d3<C42759h> interfaceC53426d3) {
            return interfaceC53426d3.getValue().m134769v();
        }

        /* JADX WARN: Removed duplicated region for block: B:61:0x017b  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01ca  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m174418a(androidx.compose.foundation.lazy.InterfaceC2082c r24, int r25, androidx.compose.runtime.InterfaceC3048a r26, int r27) {
            /*
                Method dump skipped, instructions count: 559
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: nq1.C55895z.g.m174418a(androidx.compose.foundation.lazy.c, int, androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m174418a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ImageCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nq1.z$h */
    public static final class h implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f221776d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f221777e;

        /* renamed from: f */
        public final /* synthetic */ long f221778f;

        /* compiled from: ImageCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: nq1.z$h$a */
        public static final class a implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f221779d;

            /* renamed from: e */
            public final /* synthetic */ int f221780e;

            /* renamed from: f */
            public final /* synthetic */ float f221781f;

            /* renamed from: g */
            public final /* synthetic */ long f221782g;

            /* compiled from: Transition.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: nq1.z$h$a$a, reason: collision with other inner class name */
            public static final class C90012a extends Lambda implements Function3<C76960v1.b<Integer>, InterfaceC3048a, Integer, C76936o1<Color>> {

                /* renamed from: d */
                public static final C90012a f221783d = new C90012a();

                public C90012a() {
                    super(3);
                }

                @NotNull
                /* renamed from: a */
                public final C76936o1<Color> m174426a(@NotNull C76960v1.b<Integer> bVar, InterfaceC3048a interfaceC3048a, int i14) {
                    interfaceC3048a.mo12271u(-1457805428);
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1457805428, i14, -1, "androidx.compose.animation.animateColor.<anonymous> (Transition.kt:64)");
                    }
                    C76936o1<Color> c76936o1M240972l = C76914j.m240972l(0.0f, 0.0f, null, 7, null);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    interfaceC3048a.mo12262r();
                    return c76936o1M240972l;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ C76936o1<Color> invoke(C76960v1.b<Integer> bVar, InterfaceC3048a interfaceC3048a, Integer num) {
                    return m174426a(bVar, interfaceC3048a, num.intValue());
                }
            }

            public a(PagerState pagerState, int i14, float f14, long j14) {
                this.f221779d = pagerState;
                this.f221780e = i14;
                this.f221781f = f14;
                this.f221782g = j14;
            }

            /* renamed from: g */
            private static final long m174424g(InterfaceC53426d3<Color> interfaceC53426d3) {
                return interfaceC53426d3.getValue().getValue();
            }

            /* renamed from: a */
            public final void m174425a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i15 & 48) == 0) {
                    i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
                } else {
                    i16 = i15;
                }
                if ((i16 & 145) == 144 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(29450798, i16, -1, "com.eg.shareduicomponents.common.composable.egds.imagecarousel.PagerLines.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ImageCarousel.kt:789)");
                }
                C76960v1 c76960v1M241262g = C76963w1.m241262g(Integer.valueOf(C55895z.m174387p0(this.f221779d.m104309f(), this.f221779d.m104316m(), this.f221780e)), "lineTransition", interfaceC3048a, 48, 0);
                long jM13137g = this.f221782g;
                C90012a c90012a = C90012a.f221783d;
                int iIntValue = ((Number) c76960v1M241262g.m241205o()).intValue();
                interfaceC3048a.mo12271u(1194372052);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1194372052, 0, -1, "com.eg.shareduicomponents.common.composable.egds.imagecarousel.PagerLines.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ImageCarousel.kt:794)");
                }
                long jM13137g2 = iIntValue == i14 ? jM13137g : Color.INSTANCE.m13137g();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                AbstractC23811c abstractC23811cM13125s = Color.m13125s(jM13137g2);
                boolean zMo12268t = interfaceC3048a.mo12268t(abstractC23811cM13125s);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = (InterfaceC76972z1) C1825m.m6459a(Color.INSTANCE).invoke(abstractC23811cM13125s);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                InterfaceC76972z1 interfaceC76972z1 = (InterfaceC76972z1) objMo12199O;
                int iIntValue2 = ((Number) c76960v1M241262g.m241198h()).intValue();
                interfaceC3048a.mo12271u(1194372052);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1194372052, 0, -1, "com.eg.shareduicomponents.common.composable.egds.imagecarousel.PagerLines.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ImageCarousel.kt:794)");
                }
                long jM13137g3 = iIntValue2 == i14 ? jM13137g : Color.INSTANCE.m13137g();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                Color colorM13116j = Color.m13116j(jM13137g3);
                int iIntValue3 = ((Number) c76960v1M241262g.m241205o()).intValue();
                interfaceC3048a.mo12271u(1194372052);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1194372052, 0, -1, "com.eg.shareduicomponents.common.composable.egds.imagecarousel.PagerLines.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ImageCarousel.kt:794)");
                }
                if (iIntValue3 != i14) {
                    jM13137g = Color.INSTANCE.m13137g();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                InterfaceC53426d3 interfaceC53426d3M241259d = C76963w1.m241259d(c76960v1M241262g, colorM13116j, Color.m13116j(jM13137g), c90012a.invoke(c76960v1M241262g.m241203m(), interfaceC3048a, 0), interfaceC76972z1, "lineColorAnimation", interfaceC3048a, 196608);
                Modifier modifierM7557A = C2043r1.m7557A(Modifier.INSTANCE, C42759h.m134762p(this.f221781f));
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                C2809s0.m11172a(C3519q2.m15206a(C1998d1.m7352o(modifierM7557A, 0.0f, c18518c.m48215N4(interfaceC3048a, i17), 0.0f, c18518c.m48444q4(interfaceC3048a, i17), 5, null), "imageCarouselPagerLines"), m174424g(interfaceC53426d3M241259d), c18518c.m48388j4(interfaceC3048a, i17), 0.0f, interfaceC3048a, 0, 8);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                m174425a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        public h(int i14, PagerState pagerState, long j14) {
            this.f221776d = i14;
            this.f221777e = pagerState;
            this.f221778f = j14;
        }

        /* renamed from: h */
        public static final Unit m174422h(int i14, PagerState pagerState, float f14, long j14, InterfaceC2252x LazyRow) {
            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
            InterfaceC2252x.m8446e(LazyRow, i14, null, null, C76975c.m241306c(29450798, true, new a(pagerState, i14, f14, j14)), 6, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m174423g(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-811171143, i14, -1, "com.eg.shareduicomponents.common.composable.egds.imagecarousel.PagerLines.<anonymous> (ImageCarousel.kt:785)");
            }
            final float fMo7530f = BoxWithConstraints.mo7530f() / this.f221776d;
            interfaceC3048a.mo12271u(1220739917);
            boolean zMo12283y = interfaceC3048a.mo12283y(this.f221776d) | interfaceC3048a.mo12268t(this.f221777e) | interfaceC3048a.mo12286z(this.f221778f) | interfaceC3048a.mo12277w(fMo7530f);
            final int i15 = this.f221776d;
            final PagerState pagerState = this.f221777e;
            final long j14 = this.f221778f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function1 = new Function1() { // from class: nq1.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C55895z.h.m174422h(i15, pagerState, fMo7530f, j14, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048a.mo12187I(function1);
                objMo12199O = function1;
            }
            interfaceC3048a.mo12262r();
            C2080b.m7740b(null, null, null, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048a, 0, SuggestionResultType.REGION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m174423g(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ImageCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nq1.z$i */
    public /* synthetic */ class i {

        /* renamed from: a */
        public static final /* synthetic */ int[] f221784a;

        static {
            int[] iArr = new int[EnumC55877i0.values().length];
            try {
                iArr[EnumC55877i0.f221620e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC55877i0.f221621f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f221784a = iArr;
        }
    }

    /* compiled from: ImageCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.egds.imagecarousel.ImageCarouselKt$detectSwipeGestures$1", m123675f = "ImageCarousel.kt", m123676l = {702}, m123677m = "invokeSuspend")
    /* renamed from: nq1.z$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f221785d;

        /* renamed from: e */
        public /* synthetic */ Object f221786e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC55875h0, Unit> f221787f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super AbstractC55875h0, Unit> function1, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f221787f = function1;
        }

        /* renamed from: n */
        public static final Unit m174428n(Ref.BooleanRef booleanRef, Function1 function1, C21061g c21061g, C21061g c21061g2, float f14, float f15) {
            if (!booleanRef.f160321d && Math.abs(C21061g.m61896m(c21061g2.getPackedValue())) > 27.5f) {
                if (C21061g.m61896m(c21061g2.getPackedValue()) < 0.0f) {
                    function1.invoke(new AbstractC55875h0.b(true));
                } else if (C21061g.m61896m(c21061g2.getPackedValue()) > 0.0f) {
                    function1.invoke(new AbstractC55875h0.b(false));
                }
                booleanRef.f160321d = true;
            } else if (booleanRef.f160321d && Math.abs(C21061g.m61896m(c21061g2.getPackedValue())) <= 27.5f) {
                booleanRef.f160321d = false;
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.f221787f, continuation);
            jVar.f221786e = obj;
            return jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f221785d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f221786e;
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                final Function1<AbstractC55875h0, Unit> function1 = this.f221787f;
                Function4 function4 = new Function4() { // from class: nq1.f0
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        return C55895z.j.m174428n(booleanRef, function1, (C21061g) obj2, (C21061g) obj3, ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                    }
                };
                this.f221785d = 1;
                if (C1944v0.m7109h(interfaceC45853e0, false, function4, this, 1, null) == objM68194g) {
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
            return ((j) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m174330A(Function0 function0, Function1 function1, PagerState pagerState) {
        if (function0 != null) {
            function0.invoke();
        }
        function1.invoke(new AbstractC65360e0.j(pagerState.m104309f()));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m174331B(Modifier modifier, PropertyGalleryData propertyGalleryData, int i14, Function2 function2, Function1 function1, String str, EnumC62199a enumC62199a, EnumC62201c enumC62201c, boolean z14, EnumC55877i0 enumC55877i0, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, Function1 function12, Function0 function0, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m174393u(modifier, propertyGalleryData, i14, function2, function1, str, enumC62199a, enumC62201c, z14, enumC55877i0, z15, z16, z17, z18, z19, function12, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m174332C(AbstractC65360e0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m174333D(Modifier modifier, PropertyGalleryData propertyGalleryData, int i14, Function2 function2, Function1 function1, String str, EnumC62199a enumC62199a, EnumC62201c enumC62201c, boolean z14, EnumC55877i0 enumC55877i0, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, Function1 function12, Function0 function0, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m174393u(modifier, propertyGalleryData, i14, function2, function1, str, enumC62199a, enumC62201c, z14, enumC55877i0, z15, z16, z17, z18, z19, function12, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final boolean m174334E(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: F */
    public static final void m174335F(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0123  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m174336G(androidx.compose.p019ui.Modifier r36, @org.jetbrains.annotations.NotNull final vc2.PropertyGalleryFullScreenData r37, final int r38, java.lang.String r39, final boolean r40, boolean r41, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nq1.C55895z.m174336G(androidx.compose.ui.Modifier, vc2.e, int, java.lang.String, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m174337H(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m174338I(Modifier modifier, PropertyGalleryFullScreenData propertyGalleryFullScreenData, int i14, String str, boolean z14, boolean z15, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m174336G(modifier, propertyGalleryFullScreenData, i14, str, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m174339J(final String str, final C62959d c62959d, final Function0<Unit> function0, final int i14, InterfaceC3048a interfaceC3048a, final int i15) throws Resources.NotFoundException {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-924432751);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= (i15 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(c62959d) : interfaceC3048aMo12172C.mo12203Q(c62959d) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-924432751, i16, -1, "com.eg.shareduicomponents.common.composable.egds.imagecarousel.ImageCounter (ImageCarousel.kt:517)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            final String strM223056a = C71330i.m223056a(C9324R.plurals.floating_label_accessibility, i14, new Object[]{Integer.valueOf(i14)}, interfaceC3048aMo12172C, (i16 >> 6) & 112);
            long jM223039a = C71323b.m223039a(C18515R.color.gradient__6, interfaceC3048aMo12172C, 0);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C79048f.m248150d(C3080h.m12843a(C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17)), C2329e.m8720d(c18518c.m48329c1(interfaceC3048aMo12172C, i17))), function0, null, 2, null), "ImageCarouselImageCounter");
            interfaceC3048aMo12172C.mo12271u(-1925219524);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM223056a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: nq1.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C55895z.m174340K(strM223056a, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2774l3.m10993a(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), null, jM223039a, 0L, null, 0.0f, C76975c.m241308e(-1754542321, true, new e(c62959d, str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 58);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nq1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55895z.m174341L(str, c62959d, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m174340K(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m174341L(String str, C62959d c62959d, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m174339J(str, c62959d, function0, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0117  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m174342M(final java.lang.String r59, final java.lang.String r60, final qc3.EnumC62199a r61, final qc3.EnumC62201c r62, java.lang.Integer r63, final boolean r64, kotlin.jvm.functions.Function0<kotlin.Unit> r65, kotlin.jvm.functions.Function1<? super nq1.AbstractC55875h0, kotlin.Unit> r66, androidx.compose.runtime.InterfaceC3048a r67, final int r68, final int r69) {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nq1.C55895z.m174342M(java.lang.String, java.lang.String, qc3.a, qc3.c, java.lang.Integer, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final Unit m174343N(AbstractC55875h0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final float m174344O(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue().floatValue();
    }

    /* renamed from: P */
    public static final void m174345P(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(Float.valueOf(f14));
    }

    /* renamed from: Q */
    public static final float m174346Q(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue().floatValue();
    }

    /* renamed from: R */
    public static final void m174347R(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(Float.valueOf(f14));
    }

    /* renamed from: S */
    public static final float m174348S(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue().floatValue();
    }

    /* renamed from: T */
    public static final void m174349T(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(Float.valueOf(f14));
    }

    /* renamed from: U */
    public static final Unit m174350U(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13) {
        if (m174344O(interfaceC53449i1) > 1.0f) {
            function1.invoke(new AbstractC55875h0.a(false));
            m174345P(interfaceC53449i1, 1.0f);
            m174347R(interfaceC53449i12, 0.0f);
            m174349T(interfaceC53449i13, 0.0f);
        } else {
            function1.invoke(new AbstractC55875h0.a(true));
            m174345P(interfaceC53449i1, 2.0f);
        }
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m174351V() {
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m174352W(String str, String str2, EnumC62199a enumC62199a, EnumC62201c enumC62201c, Integer num, boolean z14, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m174342M(str, str2, enumC62199a, enumC62201c, num, z14, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018d  */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m174353X(final ik3.PagerState r25, int r26, long r27, long r29, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nq1.C55895z.m174353X(ik3.f, int, long, long, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Y */
    public static final Unit m174354Y(int i14, PagerState pagerState, long j14, long j15, List list, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        InterfaceC2252x.m8446e(LazyRow, i14, null, null, C76975c.m241306c(-365492368, true, new g(pagerState, i14, j14, j15, list)), 6, null);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m174355Z(PagerState pagerState, int i14, long j14, long j15, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m174353X(pagerState, i14, j14, j15, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cd  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m174357a0(final ik3.PagerState r13, int r14, long r15, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nq1.C55895z.m174357a0(ik3.f, int, long, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b0 */
    public static final Unit m174359b0(PagerState pagerState, int i14, long j14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m174357a0(pagerState, i14, j14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final void m174381m0(PropertyGalleryData propertyGalleryData, int i14, String str, PropertyGalleryAnalyticsData.a aVar, Function1<? super AbstractC65360e0, Unit> function1) {
        ImageCarouselData imageCarouselData;
        List<ImageCarouselData> listM243525g = propertyGalleryData.m243525g();
        ClientSideAnalytics analytics = (listM243525g == null || (imageCarouselData = (ImageCarouselData) CollectionsKt.m123365x0(listM243525g, i14)) == null) ? null : imageCarouselData.getAnalytics();
        String strM243528a = C77628d.m243528a(propertyGalleryData, analytics != null ? analytics.getReferrerId() : null, str, String.valueOf(i14));
        String propertyId = propertyGalleryData.getPropertyId();
        String linkName = analytics != null ? analytics.getLinkName() : null;
        List<CarouselImageTrackingData> listM243520b = propertyGalleryData.m243520b();
        CarouselImageTrackingData carouselImageTrackingData = listM243520b != null ? (CarouselImageTrackingData) CollectionsKt.m123365x0(listM243520b, i14) : null;
        List<ImageCarouselData> listM243525g2 = propertyGalleryData.m243525g();
        function1.invoke(new AbstractC65360e0.o(new PropertyGalleryAnalyticsData(strM243528a, propertyId, linkName, Integer.valueOf(i14), listM243525g2 != null ? Integer.valueOf(listM243525g2.size()) : null, null, carouselImageTrackingData, aVar, 32, null)));
    }

    /* renamed from: n0 */
    public static final Modifier m174383n0(Function1<? super AbstractC55875h0, Unit> function1) {
        return C45869m0.m144485d(Modifier.INSTANCE, Unit.f159932a, new j(function1, null));
    }

    /* renamed from: o0 */
    public static final int m174385o0(int i14, int i15, int i16, int i17) {
        int i18 = i17 - 1;
        if (i14 < i18) {
            return i14;
        }
        int i19 = i15 - i14;
        return i19 <= i18 ? i16 - i19 : i14 < ((int) Math.floor(((double) i15) / 2.0d)) ? i18 : i17;
    }

    /* renamed from: p0 */
    public static final int m174387p0(int i14, int i15, int i16) {
        if (i15 == i16) {
            return i14;
        }
        int iFloor = (int) Math.floor(i16 / 2.0d);
        return i16 % 2 == 0 ? m174385o0(i14, i15, i16, iFloor) : m174389q0(i14, i15, i16, iFloor);
    }

    /* renamed from: q0 */
    public static final int m174389q0(int i14, int i15, int i16, int i17) {
        if (i14 < i17) {
            return i14;
        }
        int i18 = i15 - i14;
        return i18 <= i17 ? i16 - i18 : i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0898  */
    /* JADX WARN: Removed duplicated region for block: B:425:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:426:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0125  */
    @kotlin.Deprecated
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m174393u(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r43, @org.jetbrains.annotations.NotNull final vc2.PropertyGalleryData r44, int r45, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.util.List<nq1.ImageCarouselData>, kotlin.Unit> r46, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r47, java.lang.String r48, qc3.EnumC62199a r49, qc3.EnumC62201c r50, boolean r51, nq1.EnumC55877i0 r52, boolean r53, boolean r54, boolean r55, boolean r56, boolean r57, kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r58, kotlin.jvm.functions.Function0<kotlin.Unit> r59, androidx.compose.runtime.InterfaceC3048a r60, final int r61, final int r62, final int r63) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nq1.C55895z.m174393u(androidx.compose.ui.Modifier, vc2.c, int, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, java.lang.String, qc3.a, qc3.c, boolean, nq1.i0, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m174394v(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m174395w(Function0 function0, boolean z14, final InterfaceC74590v interfaceC74590v, final PropertyGalleryData propertyGalleryData, Function2 function2, PagerState pagerState, List list, C20520z c20520z, boolean z15, boolean z16, Function1 function1) {
        if (function0 != null) {
            function0.invoke();
        }
        if (!z14) {
            C68042r.m213549l(interfaceC74590v, propertyGalleryData.getDialogTriggerData().getAnalytics());
        }
        if (function2 != null) {
            function2.invoke(Integer.valueOf(pagerState.m104309f()), list);
        } else if (c20520z != null) {
            c20520z.m59848h(new FullScreenDialogData(null, null, null, null, null, new Function0() { // from class: nq1.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C55895z.m174396x(interfaceC74590v, propertyGalleryData);
                }
            }, C76975c.m241306c(909858574, true, new d(z14, propertyGalleryData, pagerState, z15, z16, c20520z, function1)), 0, null, 407, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m174396x(InterfaceC74590v interfaceC74590v, PropertyGalleryData propertyGalleryData) {
        C68042r.m213549l(interfaceC74590v, propertyGalleryData.getDialogToolbarData().getAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m174397y(boolean z14, PropertyGalleryData propertyGalleryData, PagerState pagerState, Function1 function1, InterfaceC74590v interfaceC74590v, Function0 function0) {
        if (z14) {
            m174381m0(propertyGalleryData, pagerState.m104309f(), "MediaGallery", PropertyGalleryAnalyticsData.a.f316616r, function1);
        } else {
            C72096b c72096bM224955f = C72095a.f289039a.m224955f();
            InterfaceC74590v.a.m234672f(interfaceC74590v, c72096bM224955f.getEventName(), c72096bM224955f.getCom.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME java.lang.String(), null, null, 12, null);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m174398z(PropertyGalleryData propertyGalleryData, PagerState pagerState, Function1 function1, Function0 function0) {
        m174381m0(propertyGalleryData, pagerState.m104309f(), "MediaGalleryTrigger", PropertyGalleryAnalyticsData.a.f316617s, function1);
        function0.invoke();
        return Unit.f159932a;
    }
}
