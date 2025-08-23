package ry1;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import ik3.PagerState;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C76878a;
import kotlin.C76926m;
import kotlin.C76938p;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77037v;
import p659v1.InterfaceC77038w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CarouselPagerDots.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aM\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a3\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001aQ\u0010\u001d\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010#\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b#\u0010$\u001a?\u0010)\u001a\u00020\t2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\b\u0010&\u001a\u0004\u0018\u00010\u001a2\u0006\u0010'\u001a\u00020\u001a2\b\b\u0002\u0010(\u001a\u00020\u0002H\u0002¢\u0006\u0004\b)\u0010*\u001a?\u0010,\u001a\u00020\t2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020+0\u00192\b\u0010&\u001a\u0004\u0018\u00010\u00062\u0006\u0010'\u001a\u00020\u00062\b\b\u0002\u0010(\u001a\u00020\u0002H\u0002¢\u0006\u0004\b,\u0010-\u001a=\u0010/\u001a\u00020\t2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b/\u00100\u001aG\u00101\u001a\u00020\t2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020+0\u00192\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0010H\u0003¢\u0006\u0004\b1\u00102\u001a[\u00104\u001a\u00020\t2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020+0\u00192\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b4\u00105\u001a?\u00106\u001a\u00020\t2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020+0\u00192\u0006\u00103\u001a\u00020\u0002H\u0002¢\u0006\u0004\b6\u00107\u001a?\u00108\u001a\u00020\t2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020+0\u00192\u0006\u00103\u001a\u00020\u0002H\u0002¢\u0006\u0004\b8\u00107\u001a?\u00109\u001a\u00020\t2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020+0\u00192\u0006\u00103\u001a\u00020\u0002H\u0002¢\u0006\u0004\b9\u00107\u001a1\u0010=\u001a\u00020\t*\u00020:2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010>\u001a'\u0010B\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\u0002H\u0002¢\u0006\u0004\bB\u0010C\u001a/\u0010E\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\u0002H\u0002¢\u0006\u0004\bE\u0010F\u001a/\u0010H\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\u00022\u0006\u0010G\u001a\u00020\u0002H\u0002¢\u0006\u0004\bH\u0010F\"\u0016\u0010K\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010J\"\u0016\u0010M\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010J\"\u0016\u0010O\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010J\"\u0016\u0010R\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010Q\"\u0016\u0010T\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010Q\"\u0016\u0010V\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010Q\"\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006["}, m122960d2 = {"Lik3/f;", "pagerState", "", "previousIndex", "pageCount", "maxTotalDots", "Landroidx/compose/ui/graphics/Color;", "selectedColor", "unSelectedColor", "", "o", "(Lik3/f;Ljava/lang/Integer;IIJJLandroidx/compose/runtime/a;II)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "currentPage", "offsetIntPart", "dotIndex", "", "offsetAnimationEnabled", "indexDifference", "B", "(ILik3/f;IIIZLjava/lang/Integer;Landroidx/compose/runtime/a;II)V", "currentIndex", "lastDot", "I", "(IZLjava/lang/Integer;ZLandroidx/compose/runtime/a;II)V", "Lv/a;", "", "Lv/m;", "size", "w", "(IIIZLjava/lang/Integer;Lv/a;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "color", "", "testTag", "t", "(FJLjava/lang/String;Landroidx/compose/runtime/a;II)V", "item", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "T", "(Lv/a;Ljava/lang/Float;FI)V", "Lv/p;", "R", "(Lv/a;Landroidx/compose/ui/graphics/Color;JI)V", "offset", "y", "(Lv/a;IZLjava/lang/Integer;Landroidx/compose/runtime/a;I)V", "D", "(Lv/a;IZLjava/lang/Integer;ZLandroidx/compose/runtime/a;II)V", "distanceFromSelected", "r", "(Lv/a;Lv/a;IZILjava/lang/Integer;Landroidx/compose/runtime/a;II)V", "b0", "(Lv/a;Lv/a;I)V", "a0", "X", "Landroidx/compose/foundation/lazy/x;", "", "dotSizeList", "Z", "(Landroidx/compose/foundation/lazy/x;Ljava/util/List;JJ)V", "itemIndex", "totalItems", "totalIndicators", "W", "(III)I", "middleRight", "V", "(IIII)I", "middle", "Y", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "touchTargetSize", "b", "activeSize", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "moreIndicatorSize", "d", "J", "selectedFillColor", "e", "unselectedFillColor", PhoneLaunchActivity.TAG, "transparentFillColor", "Lxv3/o0;", "g", "Lxv3/o0;", "scope", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ry1.o */
/* loaded from: classes18.dex */
public final class C66870o {

    /* renamed from: a */
    public static float f267811a;

    /* renamed from: b */
    public static float f267812b;

    /* renamed from: c */
    public static float f267813c;

    /* renamed from: d */
    public static long f267814d;

    /* renamed from: e */
    public static long f267815e;

    /* renamed from: f */
    public static long f267816f;

    /* renamed from: g */
    public static InterfaceC84103o0 f267817g;

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ry1.o$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f267818d;

        /* renamed from: e */
        public final /* synthetic */ boolean f267819e;

        /* renamed from: f */
        public final /* synthetic */ Integer f267820f;

        public a(int i14, boolean z14, Integer num) {
            this.f267818d = i14;
            this.f267819e = z14;
            this.f267820f = num;
        }

        /* renamed from: a */
        public final void m209646a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(610781448, i14, -1, "com.eg.shareduicomponents.destination.heading.subcomponent.carouseldots.CarouselPagerDots.<anonymous>.<anonymous>.<anonymous> (CarouselPagerDots.kt:120)");
            }
            C66870o.m209600I(this.f267818d, this.f267819e, this.f267820f, false, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m209646a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ry1.o$b */
    public static final class b implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f267821d;

        /* renamed from: e */
        public final /* synthetic */ int f267822e;

        /* renamed from: f */
        public final /* synthetic */ int f267823f;

        /* renamed from: g */
        public final /* synthetic */ int f267824g;

        /* renamed from: h */
        public final /* synthetic */ boolean f267825h;

        /* renamed from: i */
        public final /* synthetic */ Integer f267826i;

        public b(PagerState pagerState, int i14, int i15, int i16, boolean z14, Integer num) {
            this.f267821d = pagerState;
            this.f267822e = i14;
            this.f267823f = i15;
            this.f267824g = i16;
            this.f267825h = z14;
            this.f267826i = num;
        }

        /* renamed from: a */
        public final void m209647a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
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
                C3049b.m12472S(-2114193633, i16, -1, "com.eg.shareduicomponents.destination.heading.subcomponent.carouseldots.CarouselPagerDots.<anonymous>.<anonymous>.<anonymous> (CarouselPagerDots.kt:123)");
            }
            C66870o.m209593B(i14, this.f267821d, this.f267822e, this.f267823f, this.f267824g, this.f267825h, this.f267826i, interfaceC3048a, (i16 >> 3) & 14, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m209647a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ry1.o$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f267827d;

        /* renamed from: e */
        public final /* synthetic */ boolean f267828e;

        /* renamed from: f */
        public final /* synthetic */ Integer f267829f;

        public c(int i14, boolean z14, Integer num) {
            this.f267827d = i14;
            this.f267828e = z14;
            this.f267829f = num;
        }

        /* renamed from: a */
        public final void m209648a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1343196017, i14, -1, "com.eg.shareduicomponents.destination.heading.subcomponent.carouseldots.CarouselPagerDots.<anonymous>.<anonymous>.<anonymous> (CarouselPagerDots.kt:134)");
            }
            C66870o.m209600I(this.f267827d, this.f267828e, this.f267829f, true, interfaceC3048a, 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m209648a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.heading.subcomponent.carouseldots.CarouselPagerDotsKt$DotAnimation$1$1", m123675f = "CarouselPagerDots.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ry1.o$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f267830d;

        /* renamed from: e */
        public final /* synthetic */ boolean f267831e;

        /* renamed from: f */
        public final /* synthetic */ Integer f267832f;

        /* renamed from: g */
        public final /* synthetic */ C76878a<Float, C76926m> f267833g;

        /* renamed from: h */
        public final /* synthetic */ C76878a<Color, C76938p> f267834h;

        /* renamed from: i */
        public final /* synthetic */ int f267835i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, Integer num, C76878a<Float, C76926m> c76878a, C76878a<Color, C76938p> c76878a2, int i14, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f267831e = z14;
            this.f267832f = num;
            this.f267833g = c76878a;
            this.f267834h = c76878a2;
            this.f267835i = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f267831e, this.f267832f, this.f267833g, this.f267834h, this.f267835i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f267830d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f267831e) {
                Integer num = this.f267832f;
                if (num == null) {
                    return Unit.f159932a;
                }
                if (num.intValue() < 0) {
                    C66870o.m209619a0(this.f267833g, this.f267834h, this.f267835i);
                } else {
                    C66870o.m209615X(this.f267833g, this.f267834h, this.f267835i);
                }
            } else {
                C66870o.m209621b0(this.f267833g, this.f267834h, this.f267835i);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.heading.subcomponent.carouseldots.CarouselPagerDotsKt$OffsetAnimation$2$1", m123675f = "CarouselPagerDots.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ry1.o$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f267836d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f267837e;

        /* renamed from: f */
        public final /* synthetic */ float f267838f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C76878a<Float, C76926m> c76878a, float f14, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f267837e = c76878a;
            this.f267838f = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f267837e, this.f267838f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f267836d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C66870o.m209612U(this.f267837e, Boxing.m123671c(0.0f), this.f267838f, 0, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.heading.subcomponent.carouseldots.CarouselPagerDotsKt$SideDotAnimation$4$1", m123675f = "CarouselPagerDots.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ry1.o$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f267839d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Color, C76938p> f267840e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C76878a<Color, C76938p> c76878a, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f267840e = c76878a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f267840e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f267839d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C66870o.m209610S(this.f267840e, Color.m13116j(C66870o.f267816f), C66870o.f267815e, 0, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.heading.subcomponent.carouseldots.CarouselPagerDotsKt$animateColor$1", m123675f = "CarouselPagerDots.kt", m123676l = {304, 305}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ry1.o$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f267841d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Color, C76938p> f267842e;

        /* renamed from: f */
        public final /* synthetic */ long f267843f;

        /* renamed from: g */
        public final /* synthetic */ int f267844g;

        /* renamed from: h */
        public final /* synthetic */ Color f267845h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C76878a<Color, C76938p> c76878a, long j14, int i14, Color color, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f267842e = c76878a;
            this.f267843f = j14;
            this.f267844g = i14;
            this.f267845h = color;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f267842e, this.f267843f, this.f267844g, this.f267845h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0062, code lost:
        
            if (kotlin.C76878a.m240813g(r0, r1, r2, null, null, r13, 12, null) == r8) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r8 = du3.C23268a.m68194g()
                int r0 = r13.f267841d
                r9 = 6
                r10 = 2
                r1 = 1
                r11 = 0
                r12 = 0
                if (r0 == 0) goto L21
                if (r0 == r1) goto L1d
                if (r0 != r10) goto L15
                kotlin.ResultKt.m122984b(r14)
                goto L65
            L15:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1d:
                kotlin.ResultKt.m122984b(r14)
                goto L43
            L21:
                kotlin.ResultKt.m122984b(r14)
                v.a<androidx.compose.ui.graphics.Color, v.p> r0 = r13.f267842e
                long r2 = r13.f267843f
                androidx.compose.ui.graphics.Color r2 = androidx.compose.p019ui.graphics.Color.m13116j(r2)
                int r3 = r13.f267844g
                v.y1 r3 = kotlin.C76914j.m240974n(r3, r11, r12, r9, r12)
                r13.f267841d = r1
                r1 = r2
                r2 = r3
                r3 = 0
                r4 = 0
                r6 = 12
                r7 = 0
                r5 = r13
                java.lang.Object r0 = kotlin.C76878a.m240813g(r0, r1, r2, r3, r4, r5, r6, r7)
                if (r0 != r8) goto L43
                goto L64
            L43:
                androidx.compose.ui.graphics.Color r0 = r13.f267845h
                if (r0 == 0) goto L65
                r1 = r0
                v.a<androidx.compose.ui.graphics.Color, v.p> r0 = r13.f267842e
                long r1 = r1.getValue()
                androidx.compose.ui.graphics.Color r1 = androidx.compose.p019ui.graphics.Color.m13116j(r1)
                v.y1 r2 = kotlin.C76914j.m240974n(r11, r11, r12, r9, r12)
                r13.f267841d = r10
                r3 = 0
                r4 = 0
                r6 = 12
                r7 = 0
                r5 = r13
                java.lang.Object r0 = kotlin.C76878a.m240813g(r0, r1, r2, r3, r4, r5, r6, r7)
                if (r0 != r8) goto L65
            L64:
                return r8
            L65:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ry1.C66870o.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.heading.subcomponent.carouseldots.CarouselPagerDotsKt$animateValue$1", m123675f = "CarouselPagerDots.kt", m123676l = {285, 286}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ry1.o$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f267846d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f267847e;

        /* renamed from: f */
        public final /* synthetic */ float f267848f;

        /* renamed from: g */
        public final /* synthetic */ int f267849g;

        /* renamed from: h */
        public final /* synthetic */ Float f267850h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C76878a<Float, C76926m> c76878a, float f14, int i14, Float f15, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f267847e = c76878a;
            this.f267848f = f14;
            this.f267849g = i14;
            this.f267850h = f15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f267847e, this.f267848f, this.f267849g, this.f267850h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0062, code lost:
        
            if (kotlin.C76878a.m240813g(r0, r1, r2, null, null, r13, 12, null) == r8) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r8 = du3.C23268a.m68194g()
                int r0 = r13.f267846d
                r9 = 6
                r10 = 2
                r1 = 1
                r11 = 0
                r12 = 0
                if (r0 == 0) goto L21
                if (r0 == r1) goto L1d
                if (r0 != r10) goto L15
                kotlin.ResultKt.m122984b(r14)
                goto L65
            L15:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1d:
                kotlin.ResultKt.m122984b(r14)
                goto L43
            L21:
                kotlin.ResultKt.m122984b(r14)
                v.a<java.lang.Float, v.m> r0 = r13.f267847e
                float r2 = r13.f267848f
                java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r2)
                int r3 = r13.f267849g
                v.y1 r3 = kotlin.C76914j.m240974n(r3, r11, r12, r9, r12)
                r13.f267846d = r1
                r1 = r2
                r2 = r3
                r3 = 0
                r4 = 0
                r6 = 12
                r7 = 0
                r5 = r13
                java.lang.Object r0 = kotlin.C76878a.m240813g(r0, r1, r2, r3, r4, r5, r6, r7)
                if (r0 != r8) goto L43
                goto L64
            L43:
                java.lang.Float r0 = r13.f267850h
                if (r0 == 0) goto L65
                r1 = r0
                v.a<java.lang.Float, v.m> r0 = r13.f267847e
                float r1 = r1.floatValue()
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r1)
                v.y1 r2 = kotlin.C76914j.m240974n(r11, r11, r12, r9, r12)
                r13.f267846d = r10
                r3 = 0
                r4 = 0
                r6 = 12
                r7 = 0
                r5 = r13
                java.lang.Object r0 = kotlin.C76878a.m240813g(r0, r1, r2, r3, r4, r5, r6, r7)
                if (r0 != r8) goto L65
            L64:
                return r8
            L65:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ry1.C66870o.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: ry1.o$i */
    public static final class i extends Lambda implements Function1 {

        /* renamed from: d */
        public static final i f267851d = new i();

        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((Integer) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(Integer num) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: ry1.o$j */
    public static final class j extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f267852d;

        /* renamed from: e */
        public final /* synthetic */ List f267853e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Function1 function1, List list) {
            super(1);
            this.f267852d = function1;
            this.f267853e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f267852d.invoke(this.f267853e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: ry1.o$k */
    public static final class k extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f267854d;

        /* renamed from: e */
        public final /* synthetic */ List f267855e;

        /* renamed from: f */
        public final /* synthetic */ long f267856f;

        /* renamed from: g */
        public final /* synthetic */ long f267857g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(List list, List list2, long j14, long j15) {
            super(4);
            this.f267854d = list;
            this.f267855e = list2;
            this.f267856f = j14;
            this.f267857g = j15;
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
            int iIntValue = ((Number) this.f267854d.get(i14)).intValue();
            interfaceC3048a.mo12271u(-23437671);
            BoxKt.m7200a(C3519q2.m15206a(C1882e.m6778d(C3080h.m12843a(C2043r1.m7587v(Modifier.INSTANCE, ((C42759h) this.f267855e.get(iIntValue)).m134769v()), C2329e.m8723g()), iIntValue == 0 ? this.f267856f : this.f267857g, null, 2, null), "imageCarouselPagerDot"), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    static {
        Color.Companion companion = Color.INSTANCE;
        f267814d = companion.m13138h();
        f267815e = companion.m13138h();
        f267816f = companion.m13138h();
    }

    /* renamed from: A */
    public static final Unit m209592A(C76878a c76878a, int i14, boolean z14, Integer num, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m209644y(c76878a, i14, z14, num, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0135  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m209593B(int r19, ik3.PagerState r20, int r21, final int r22, final int r23, final boolean r24, final java.lang.Integer r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry1.C66870o.m209593B(int, ik3.f, int, int, int, boolean, java.lang.Integer, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m209594C(int i14, PagerState pagerState, int i15, int i16, int i17, boolean z14, Integer num, int i18, int i19, InterfaceC3048a interfaceC3048a, int i24) {
        m209593B(i14, pagerState, i15, i16, i17, z14, num, interfaceC3048a, C53512x1.m167679a(i18 | 1), i19);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m209595D(final C76878a<Color, C76938p> c76878a, final int i14, final boolean z14, final Integer num, boolean z15, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        final boolean z16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-966355980);
        if ((i16 & 1) != 0) {
            i17 = i15 | 6;
        } else if ((i15 & 6) == 0) {
            i17 = ((i15 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c76878a) : interfaceC3048aMo12172C.mo12203Q(c76878a) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 8) != 0) {
            i17 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(num) ? 2048 : 1024;
        }
        int i18 = i16 & 16;
        if (i18 != 0) {
            i17 |= 24576;
        } else if ((i15 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i17 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z16 = z15;
        } else {
            boolean z17 = false;
            z16 = i18 != 0 ? false : z15;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-966355980, i17, -1, "com.eg.shareduicomponents.destination.heading.subcomponent.carouseldots.SideDotAnimation (CarouselPagerDots.kt:345)");
            }
            if (!z14 || num == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ry1.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C66870o.m209596E(c76878a, i14, z14, num, z16, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (z16 && num.intValue() > 0) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ry1.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C66870o.m209597F(c76878a, i14, z14, num, z16, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (!z16 && num.intValue() < 0) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F3 != null) {
                    interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: ry1.n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C66870o.m209598G(c76878a, i14, z14, num, z16, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Integer numValueOf = Integer.valueOf(i14);
            interfaceC3048aMo12172C.mo12271u(-1784356513);
            if ((i17 & 14) == 4 || ((i17 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(c76878a))) {
                z17 = true;
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new f(c76878a, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(numValueOf, (Function2) objMo12199O, interfaceC3048aMo12172C, (i17 >> 3) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F4 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F4 != null) {
            interfaceC53450i2Mo12181F4.mo12535a(new Function2() { // from class: ry1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66870o.m209599H(c76878a, i14, z14, num, z16, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m209596E(C76878a c76878a, int i14, boolean z14, Integer num, boolean z15, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m209595D(c76878a, i14, z14, num, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m209597F(C76878a c76878a, int i14, boolean z14, Integer num, boolean z15, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m209595D(c76878a, i14, z14, num, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m209598G(C76878a c76878a, int i14, boolean z14, Integer num, boolean z15, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m209595D(c76878a, i14, z14, num, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m209599H(C76878a c76878a, int i14, boolean z14, Integer num, boolean z15, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m209595D(c76878a, i14, z14, num, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m209600I(final int r14, final boolean r15, final java.lang.Integer r16, boolean r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry1.C66870o.m209600I(int, boolean, java.lang.Integer, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J */
    public static final Unit m209601J(int i14, boolean z14, Integer num, boolean z15, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m209600I(i14, z14, num, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m209609R(C76878a<Color, C76938p> c76878a, Color color, long j14, int i14) {
        InterfaceC84103o0 interfaceC84103o0 = f267817g;
        if (interfaceC84103o0 == null) {
            Intrinsics.m123828w("scope");
            interfaceC84103o0 = null;
        }
        C84086k.m264625d(interfaceC84103o0, null, null, new g(c76878a, j14, i14, color, null), 3, null);
    }

    /* renamed from: S */
    public static /* synthetic */ void m209610S(C76878a c76878a, Color color, long j14, int i14, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            i14 = 150;
        }
        m209609R(c76878a, color, j14, i14);
    }

    /* renamed from: T */
    public static final void m209611T(C76878a<Float, C76926m> c76878a, Float f14, float f15, int i14) {
        InterfaceC84103o0 interfaceC84103o0 = f267817g;
        if (interfaceC84103o0 == null) {
            Intrinsics.m123828w("scope");
            interfaceC84103o0 = null;
        }
        C84086k.m264625d(interfaceC84103o0, null, null, new h(c76878a, f15, i14, f14, null), 3, null);
    }

    /* renamed from: U */
    public static /* synthetic */ void m209612U(C76878a c76878a, Float f14, float f15, int i14, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            i14 = 150;
        }
        m209611T(c76878a, f14, f15, i14);
    }

    /* renamed from: V */
    public static final int m209613V(int i14, int i15, int i16, int i17) {
        int i18 = i17 - 1;
        if (i14 < i18) {
            return i14;
        }
        int i19 = i15 - i14;
        return i19 <= i18 ? i16 - i19 : i14 < ((int) Math.floor(((double) i15) / 2.0d)) ? i18 : i17;
    }

    /* renamed from: W */
    public static final int m209614W(int i14, int i15, int i16) {
        if (i15 == i16) {
            return i14;
        }
        int iFloor = (int) Math.floor(i16 / 2.0d);
        return i16 % 2 == 0 ? m209613V(i14, i15, i16, iFloor) : m209616Y(i14, i15, i16, iFloor);
    }

    /* renamed from: X */
    public static final void m209615X(C76878a<Float, C76926m> c76878a, C76878a<Color, C76938p> c76878a2, int i14) {
        if (i14 == -2) {
            m209612U(c76878a, Float.valueOf(f267813c), f267812b, 0, 8, null);
            return;
        }
        if (i14 == -1) {
            m209610S(c76878a2, Color.m13116j(f267815e), f267814d, 0, 8, null);
            m209612U(c76878a, Float.valueOf(f267812b), f267811a, 0, 8, null);
        } else if (i14 == 0) {
            m209610S(c76878a2, Color.m13116j(f267814d), f267815e, 0, 8, null);
            m209612U(c76878a, Float.valueOf(f267811a), f267812b, 0, 8, null);
        } else if (i14 == 1) {
            m209612U(c76878a, Float.valueOf(f267812b), f267813c, 0, 8, null);
        } else {
            if (i14 != 2) {
                return;
            }
            m209610S(c76878a2, Color.m13116j(f267815e), f267816f, 0, 8, null);
        }
    }

    /* renamed from: Y */
    public static final int m209616Y(int i14, int i15, int i16, int i17) {
        if (i14 < i17) {
            return i14;
        }
        int i18 = i15 - i14;
        return i18 <= i17 ? i16 - i18 : i17;
    }

    /* renamed from: Z */
    public static final void m209617Z(InterfaceC2252x interfaceC2252x, List<C42759h> list, long j14, long j15) {
        List listM123530q = C41063f.m123530q(2, 1, 0, 1, 2);
        interfaceC2252x.mo7967j(listM123530q.size(), null, new j(i.f267851d, listM123530q), C76975c.m241306c(-632812321, true, new k(listM123530q, list, j14, j15)));
    }

    /* renamed from: a0 */
    public static final void m209619a0(C76878a<Float, C76926m> c76878a, C76878a<Color, C76938p> c76878a2, int i14) {
        if (i14 == -2) {
            m209610S(c76878a2, Color.m13116j(f267815e), f267816f, 0, 8, null);
            return;
        }
        if (i14 == -1) {
            m209612U(c76878a, Float.valueOf(f267812b), f267813c, 0, 8, null);
            return;
        }
        if (i14 == 0) {
            m209610S(c76878a2, Color.m13116j(f267814d), f267815e, 0, 8, null);
            m209612U(c76878a, Float.valueOf(f267811a), f267812b, 0, 8, null);
        } else if (i14 == 1) {
            m209610S(c76878a2, Color.m13116j(f267815e), f267814d, 0, 8, null);
            m209612U(c76878a, Float.valueOf(f267812b), f267811a, 0, 8, null);
        } else {
            if (i14 != 2) {
                return;
            }
            m209612U(c76878a, Float.valueOf(f267813c), f267812b, 0, 8, null);
        }
    }

    /* renamed from: b0 */
    public static final void m209621b0(C76878a<Float, C76926m> c76878a, C76878a<Color, C76938p> c76878a2, int i14) {
        if (i14 != -1) {
            if (i14 == 0) {
                m209610S(c76878a2, null, f267814d, 0, 8, null);
                m209612U(c76878a, null, f267811a, 0, 8, null);
                return;
            } else if (i14 != 1) {
                m209610S(c76878a2, null, f267815e, 0, 8, null);
                m209612U(c76878a, null, f267813c, 0, 8, null);
                return;
            }
        }
        m209610S(c76878a2, null, f267815e, 0, 8, null);
        m209612U(c76878a, null, f267812b, 0, 8, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015f  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m209634o(@org.jetbrains.annotations.NotNull final ik3.PagerState r41, java.lang.Integer r42, final int r43, int r44, long r45, long r47, androidx.compose.runtime.InterfaceC3048a r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 793
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry1.C66870o.m209634o(ik3.f, java.lang.Integer, int, int, long, long, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m209635p(boolean z14, long j14, long j15, int i14, int i15, boolean z15, Integer num, PagerState pagerState, int i16, int i17, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        if (z14) {
            m209617Z(LazyRow, C41063f.m123530q(C42759h.m134760k(C42759h.m134762p(10)), C42759h.m134760k(C42759h.m134762p(12)), C42759h.m134760k(C42759h.m134762p(14))), j14, j15);
            return Unit.f159932a;
        }
        InterfaceC2252x.m8447f(LazyRow, null, null, C76975c.m241306c(610781448, true, new a(i15, z15, num)), 3, null);
        InterfaceC2252x.m8446e(LazyRow, i14, null, null, C76975c.m241306c(-2114193633, true, new b(pagerState, i15, i16, i17, z15, num)), 6, null);
        InterfaceC2252x.m8447f(LazyRow, null, null, C76975c.m241306c(1343196017, true, new c(i15, z15, num)), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m209636q(PagerState pagerState, Integer num, int i14, int i15, long j14, long j15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m209634o(pagerState, num, i14, i15, j14, j15, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0114  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m209637r(final kotlin.C76878a<java.lang.Float, kotlin.C76926m> r17, final kotlin.C76878a<androidx.compose.p019ui.graphics.Color, kotlin.C76938p> r18, int r19, final boolean r20, final int r21, java.lang.Integer r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry1.C66870o.m209637r(v.a, v.a, int, boolean, int, java.lang.Integer, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m209638s(C76878a c76878a, C76878a c76878a2, int i14, boolean z14, int i15, Integer num, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m209637r(c76878a, c76878a2, i14, z14, i15, num, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m209639t(float r17, long r18, java.lang.String r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry1.C66870o.m209639t(float, long, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m209640u(long j14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        semantics.mo241479b(new C77037v("backgroundColor", null, 2, null), Color.m13116j(j14));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m209641v(float f14, long j14, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m209639t(f14, j14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m209642w(int r13, int r14, final int r15, final boolean r16, final java.lang.Integer r17, final kotlin.C76878a<java.lang.Float, kotlin.C76926m> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry1.C66870o.m209642w(int, int, int, boolean, java.lang.Integer, v.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m209643x(int i14, int i15, int i16, boolean z14, Integer num, C76878a c76878a, int i17, int i18, InterfaceC3048a interfaceC3048a, int i19) {
        m209642w(i14, i15, i16, z14, num, c76878a, interfaceC3048a, C53512x1.m167679a(i17 | 1), i18);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m209644y(final C76878a<Float, C76926m> c76878a, final int i14, final boolean z14, final Integer num, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-676222093);
        if ((i15 & 6) == 0) {
            i16 = ((i15 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c76878a) : interfaceC3048aMo12172C.mo12203Q(c76878a) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(num) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-676222093, i16, -1, "com.eg.shareduicomponents.destination.heading.subcomponent.carouseldots.OffsetAnimation (CarouselPagerDots.kt:321)");
            }
            if (!z14 || num == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ry1.i
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C66870o.m209645z(c76878a, i14, z14, num, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            float f14 = num.intValue() > 0 ? 16.0f : -16.0f;
            Integer numValueOf = Integer.valueOf(i14);
            interfaceC3048aMo12172C.mo12271u(-1359053666);
            boolean zMo12277w = ((i16 & 14) == 4 || ((i16 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(c76878a))) | interfaceC3048aMo12172C.mo12277w(f14);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new e(c76878a, f14, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(numValueOf, (Function2) objMo12199O, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ry1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66870o.m209592A(c76878a, i14, z14, num, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m209645z(C76878a c76878a, int i14, boolean z14, Integer num, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m209644y(c76878a, i14, z14, num, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }
}
