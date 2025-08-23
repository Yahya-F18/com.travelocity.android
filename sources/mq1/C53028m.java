package mq1;

import androidx.compose.animation.C1835r0;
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
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C76878a;
import kotlin.C76882b;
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
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CarouselPagerDots.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aQ\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a3\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0010\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a9\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a-\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a?\u0010%\u001a\u00020\n2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u001f2\u0006\u0010#\u001a\u00020\u001f2\b\b\u0002\u0010$\u001a\u00020\u0000H\u0002¢\u0006\u0004\b%\u0010&\u001a?\u0010(\u001a\u00020\n2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020'0\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0006\u0010#\u001a\u00020\u00072\b\b\u0002\u0010$\u001a\u00020\u0000H\u0002¢\u0006\u0004\b(\u0010)\u001a=\u0010+\u001a\u00020\n2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b+\u0010,\u001aG\u0010-\u001a\u00020\n2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020'0\u001e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0010\u001a\u00020\rH\u0003¢\u0006\u0004\b-\u0010.\u001a[\u00100\u001a\u00020\n2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020'0\u001e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b0\u00101\u001a?\u00102\u001a\u00020\n2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020'0\u001e2\u0006\u0010/\u001a\u00020\u0000H\u0002¢\u0006\u0004\b2\u00103\u001a?\u00104\u001a\u00020\n2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020'0\u001e2\u0006\u0010/\u001a\u00020\u0000H\u0002¢\u0006\u0004\b4\u00103\u001a?\u00105\u001a\u00020\n2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020'0\u001e2\u0006\u0010/\u001a\u00020\u0000H\u0002¢\u0006\u0004\b5\u00103\u001a1\u00109\u001a\u00020\n*\u0002062\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u0017072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b9\u0010:\u001a'\u0010>\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u0000H\u0002¢\u0006\u0004\b>\u0010?\u001a/\u0010A\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u0000H\u0002¢\u0006\u0004\bA\u0010B\u001a/\u0010D\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0000H\u0002¢\u0006\u0004\bD\u0010B\"\u0016\u0010G\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F\"\u0016\u0010I\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010F\"\u0016\u0010K\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010F\"\u0016\u0010N\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M\"\u0016\u0010P\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010M\"\u0016\u0010R\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010M\"\u0016\u0010V\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006W"}, m122960d2 = {"", "currentIndex", "previousIndex", "pageCount", "Landroidx/compose/ui/Modifier;", "modifier", "maxTotalDots", "Landroidx/compose/ui/graphics/Color;", "selectedColor", "unSelectedColor", "", "m", "(ILjava/lang/Integer;ILandroidx/compose/ui/Modifier;IJJLandroidx/compose/runtime/a;II)V", "", "offsetAnimationEnabled", "indexDifference", "lastDot", "D", "(IZLjava/lang/Integer;ZLandroidx/compose/runtime/a;II)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "dotIndex", "t", "(IIIZLjava/lang/Integer;Landroidx/compose/runtime/a;I)V", "Ll2/h;", "size", "color", "", "testTag", "r", "(FJLjava/lang/String;Landroidx/compose/runtime/a;II)V", "Lv/a;", "", "Lv/m;", "item", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "O", "(Lv/a;Ljava/lang/Float;FI)V", "Lv/p;", "M", "(Lv/a;Landroidx/compose/ui/graphics/Color;JI)V", "offset", Defaults.ABLY_VERSION_PARAM, "(Lv/a;IZLjava/lang/Integer;Landroidx/compose/runtime/a;I)V", "y", "(Lv/a;IZLjava/lang/Integer;ZLandroidx/compose/runtime/a;II)V", "distanceFromSelected", "p", "(Lv/a;Lv/a;IZILjava/lang/Integer;Landroidx/compose/runtime/a;II)V", "W", "(Lv/a;Lv/a;I)V", "V", "S", "Landroidx/compose/foundation/lazy/x;", "", "dotSizeList", "U", "(Landroidx/compose/foundation/lazy/x;Ljava/util/List;JJ)V", "itemIndex", "totalItems", "totalIndicators", "R", "(III)I", "middleRight", "Q", "(IIII)I", "middle", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "touchTargetSize", "b", "activeSize", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "moreIndicatorSize", "d", "J", "selectedFillColor", "e", "unselectedFillColor", PhoneLaunchActivity.TAG, "transparentFillColor", "Lxv3/o0;", "g", "Lxv3/o0;", "scope", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mq1.m */
/* loaded from: classes18.dex */
public final class C53028m {

    /* renamed from: a */
    public static float f212644a;

    /* renamed from: b */
    public static float f212645b;

    /* renamed from: c */
    public static float f212646c;

    /* renamed from: d */
    public static long f212647d;

    /* renamed from: e */
    public static long f212648e;

    /* renamed from: f */
    public static long f212649f;

    /* renamed from: g */
    public static InterfaceC84103o0 f212650g;

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mq1.m$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f212651d;

        /* renamed from: e */
        public final /* synthetic */ boolean f212652e;

        /* renamed from: f */
        public final /* synthetic */ Integer f212653f;

        public a(int i14, boolean z14, Integer num) {
            this.f212651d = i14;
            this.f212652e = z14;
            this.f212653f = num;
        }

        /* renamed from: a */
        public final void m166553a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1167460093, i14, -1, "com.eg.shareduicomponents.common.composable.egds.carousel.pagerdots.CarouselPagerDots.<anonymous>.<anonymous>.<anonymous> (CarouselPagerDots.kt:111)");
            }
            C53028m.m166507D(this.f212651d, this.f212652e, this.f212653f, false, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m166553a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mq1.m$b */
    public static final class b implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f212654d;

        /* renamed from: e */
        public final /* synthetic */ int f212655e;

        /* renamed from: f */
        public final /* synthetic */ boolean f212656f;

        /* renamed from: g */
        public final /* synthetic */ Integer f212657g;

        public b(int i14, int i15, boolean z14, Integer num) {
            this.f212654d = i14;
            this.f212655e = i15;
            this.f212656f = z14;
            this.f212657g = num;
        }

        /* renamed from: a */
        public final void m166554a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(297586388, i15, -1, "com.eg.shareduicomponents.common.composable.egds.carousel.pagerdots.CarouselPagerDots.<anonymous>.<anonymous>.<anonymous> (CarouselPagerDots.kt:114)");
            }
            C53028m.m166546t(i14, this.f212654d, this.f212655e, this.f212656f, this.f212657g, interfaceC3048a, (i15 >> 3) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m166554a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mq1.m$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f212658d;

        /* renamed from: e */
        public final /* synthetic */ boolean f212659e;

        /* renamed from: f */
        public final /* synthetic */ Integer f212660f;

        public c(int i14, boolean z14, Integer num) {
            this.f212658d = i14;
            this.f212659e = z14;
            this.f212660f = num;
        }

        /* renamed from: a */
        public final void m166555a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(703418278, i14, -1, "com.eg.shareduicomponents.common.composable.egds.carousel.pagerdots.CarouselPagerDots.<anonymous>.<anonymous>.<anonymous> (CarouselPagerDots.kt:117)");
            }
            C53028m.m166507D(this.f212658d, this.f212659e, this.f212660f, true, interfaceC3048a, 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m166555a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.egds.carousel.pagerdots.CarouselPagerDotsKt$DotAnimation$1$1", m123675f = "CarouselPagerDots.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mq1.m$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f212661d;

        /* renamed from: e */
        public final /* synthetic */ boolean f212662e;

        /* renamed from: f */
        public final /* synthetic */ Integer f212663f;

        /* renamed from: g */
        public final /* synthetic */ C76878a<Float, C76926m> f212664g;

        /* renamed from: h */
        public final /* synthetic */ C76878a<Color, C76938p> f212665h;

        /* renamed from: i */
        public final /* synthetic */ int f212666i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, Integer num, C76878a<Float, C76926m> c76878a, C76878a<Color, C76938p> c76878a2, int i14, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f212662e = z14;
            this.f212663f = num;
            this.f212664g = c76878a;
            this.f212665h = c76878a2;
            this.f212666i = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f212662e, this.f212663f, this.f212664g, this.f212665h, this.f212666i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f212661d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f212662e) {
                Integer num = this.f212663f;
                if (num == null) {
                    return Unit.f159932a;
                }
                if (num.intValue() < 0) {
                    C53028m.m166525V(this.f212664g, this.f212665h, this.f212666i);
                } else {
                    C53028m.m166522S(this.f212664g, this.f212665h, this.f212666i);
                }
            } else {
                C53028m.m166526W(this.f212664g, this.f212665h, this.f212666i);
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
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.egds.carousel.pagerdots.CarouselPagerDotsKt$OffsetAnimation$2$1", m123675f = "CarouselPagerDots.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mq1.m$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f212667d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f212668e;

        /* renamed from: f */
        public final /* synthetic */ float f212669f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C76878a<Float, C76926m> c76878a, float f14, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f212668e = c76878a;
            this.f212669f = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f212668e, this.f212669f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f212667d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C53028m.m166519P(this.f212668e, Boxing.m123671c(0.0f), this.f212669f, 0, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.egds.carousel.pagerdots.CarouselPagerDotsKt$SideDotAnimation$4$1", m123675f = "CarouselPagerDots.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mq1.m$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f212670d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Color, C76938p> f212671e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C76878a<Color, C76938p> c76878a, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f212671e = c76878a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f212671e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f212670d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C53028m.m166517N(this.f212671e, Color.m13116j(C53028m.f212649f), C53028m.f212648e, 0, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.egds.carousel.pagerdots.CarouselPagerDotsKt$animateColor$1", m123675f = "CarouselPagerDots.kt", m123676l = {245, 246}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mq1.m$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f212672d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Color, C76938p> f212673e;

        /* renamed from: f */
        public final /* synthetic */ long f212674f;

        /* renamed from: g */
        public final /* synthetic */ int f212675g;

        /* renamed from: h */
        public final /* synthetic */ Color f212676h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C76878a<Color, C76938p> c76878a, long j14, int i14, Color color, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f212673e = c76878a;
            this.f212674f = j14;
            this.f212675g = i14;
            this.f212676h = color;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f212673e, this.f212674f, this.f212675g, this.f212676h, continuation);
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
                int r0 = r13.f212672d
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
                v.a<androidx.compose.ui.graphics.Color, v.p> r0 = r13.f212673e
                long r2 = r13.f212674f
                androidx.compose.ui.graphics.Color r2 = androidx.compose.p019ui.graphics.Color.m13116j(r2)
                int r3 = r13.f212675g
                v.y1 r3 = kotlin.C76914j.m240974n(r3, r11, r12, r9, r12)
                r13.f212672d = r1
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
                androidx.compose.ui.graphics.Color r0 = r13.f212676h
                if (r0 == 0) goto L65
                r1 = r0
                v.a<androidx.compose.ui.graphics.Color, v.p> r0 = r13.f212673e
                long r1 = r1.getValue()
                androidx.compose.ui.graphics.Color r1 = androidx.compose.p019ui.graphics.Color.m13116j(r1)
                v.y1 r2 = kotlin.C76914j.m240974n(r11, r11, r12, r9, r12)
                r13.f212672d = r10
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
            throw new UnsupportedOperationException("Method not decompiled: mq1.C53028m.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarouselPagerDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.egds.carousel.pagerdots.CarouselPagerDotsKt$animateValue$1", m123675f = "CarouselPagerDots.kt", m123676l = {226, 227}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mq1.m$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f212677d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f212678e;

        /* renamed from: f */
        public final /* synthetic */ float f212679f;

        /* renamed from: g */
        public final /* synthetic */ int f212680g;

        /* renamed from: h */
        public final /* synthetic */ Float f212681h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C76878a<Float, C76926m> c76878a, float f14, int i14, Float f15, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f212678e = c76878a;
            this.f212679f = f14;
            this.f212680g = i14;
            this.f212681h = f15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f212678e, this.f212679f, this.f212680g, this.f212681h, continuation);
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
                int r0 = r13.f212677d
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
                v.a<java.lang.Float, v.m> r0 = r13.f212678e
                float r2 = r13.f212679f
                java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r2)
                int r3 = r13.f212680g
                v.y1 r3 = kotlin.C76914j.m240974n(r3, r11, r12, r9, r12)
                r13.f212677d = r1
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
                java.lang.Float r0 = r13.f212681h
                if (r0 == 0) goto L65
                r1 = r0
                v.a<java.lang.Float, v.m> r0 = r13.f212678e
                float r1 = r1.floatValue()
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r1)
                v.y1 r2 = kotlin.C76914j.m240974n(r11, r11, r12, r9, r12)
                r13.f212677d = r10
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
            throw new UnsupportedOperationException("Method not decompiled: mq1.C53028m.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: mq1.m$i */
    public static final class i extends Lambda implements Function1 {

        /* renamed from: d */
        public static final i f212682d = new i();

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
    /* renamed from: mq1.m$j */
    public static final class j extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f212683d;

        /* renamed from: e */
        public final /* synthetic */ List f212684e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Function1 function1, List list) {
            super(1);
            this.f212683d = function1;
            this.f212684e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f212683d.invoke(this.f212684e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: mq1.m$k */
    public static final class k extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f212685d;

        /* renamed from: e */
        public final /* synthetic */ List f212686e;

        /* renamed from: f */
        public final /* synthetic */ long f212687f;

        /* renamed from: g */
        public final /* synthetic */ long f212688g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(List list, List list2, long j14, long j15) {
            super(4);
            this.f212685d = list;
            this.f212686e = list2;
            this.f212687f = j14;
            this.f212688g = j15;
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
            int iIntValue = ((Number) this.f212685d.get(i14)).intValue();
            interfaceC3048a.mo12271u(-446882904);
            BoxKt.m7200a(C3519q2.m15206a(C1882e.m6778d(C3080h.m12843a(C2043r1.m7587v(Modifier.INSTANCE, ((C42759h) this.f212686e.get(iIntValue)).m134769v()), C2329e.m8723g()), iIntValue == 0 ? this.f212687f : this.f212688g, null, 2, null), "imageCarouselPagerDot"), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    static {
        Color.Companion companion = Color.INSTANCE;
        f212647d = companion.m13138h();
        f212648e = companion.m13138h();
        f212649f = companion.m13138h();
    }

    /* renamed from: A */
    public static final Unit m166504A(C76878a c76878a, int i14, boolean z14, Integer num, boolean z15, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m166551y(c76878a, i14, z14, num, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m166505B(C76878a c76878a, int i14, boolean z14, Integer num, boolean z15, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m166551y(c76878a, i14, z14, num, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m166506C(C76878a c76878a, int i14, boolean z14, Integer num, boolean z15, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m166551y(c76878a, i14, z14, num, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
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
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m166507D(final int r14, final boolean r15, final java.lang.Integer r16, boolean r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mq1.C53028m.m166507D(int, boolean, java.lang.Integer, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final Unit m166508E(int i14, boolean z14, Integer num, boolean z15, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m166507D(i14, z14, num, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m166516M(C76878a<Color, C76938p> c76878a, Color color, long j14, int i14) {
        InterfaceC84103o0 interfaceC84103o0 = f212650g;
        if (interfaceC84103o0 == null) {
            Intrinsics.m123828w("scope");
            interfaceC84103o0 = null;
        }
        C84086k.m264625d(interfaceC84103o0, null, null, new g(c76878a, j14, i14, color, null), 3, null);
    }

    /* renamed from: N */
    public static /* synthetic */ void m166517N(C76878a c76878a, Color color, long j14, int i14, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            i14 = 150;
        }
        m166516M(c76878a, color, j14, i14);
    }

    /* renamed from: O */
    public static final void m166518O(C76878a<Float, C76926m> c76878a, Float f14, float f15, int i14) {
        InterfaceC84103o0 interfaceC84103o0 = f212650g;
        if (interfaceC84103o0 == null) {
            Intrinsics.m123828w("scope");
            interfaceC84103o0 = null;
        }
        C84086k.m264625d(interfaceC84103o0, null, null, new h(c76878a, f15, i14, f14, null), 3, null);
    }

    /* renamed from: P */
    public static /* synthetic */ void m166519P(C76878a c76878a, Float f14, float f15, int i14, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            i14 = 150;
        }
        m166518O(c76878a, f14, f15, i14);
    }

    /* renamed from: Q */
    public static final int m166520Q(int i14, int i15, int i16, int i17) {
        int i18 = i17 - 1;
        if (i14 < i18) {
            return i14;
        }
        int i19 = i15 - i14;
        return i19 <= i18 ? i16 - i19 : i14 < ((int) Math.floor(((double) i15) / 2.0d)) ? i18 : i17;
    }

    /* renamed from: R */
    public static final int m166521R(int i14, int i15, int i16) {
        if (i15 == i16) {
            return i14;
        }
        int iFloor = (int) Math.floor(i16 / 2.0d);
        return i16 % 2 == 0 ? m166520Q(i14, i15, i16, iFloor) : m166523T(i14, i15, i16, iFloor);
    }

    /* renamed from: S */
    public static final void m166522S(C76878a<Float, C76926m> c76878a, C76878a<Color, C76938p> c76878a2, int i14) {
        if (i14 == -2) {
            m166519P(c76878a, Float.valueOf(f212646c), f212645b, 0, 8, null);
            return;
        }
        if (i14 == -1) {
            m166517N(c76878a2, Color.m13116j(f212648e), f212647d, 0, 8, null);
            m166519P(c76878a, Float.valueOf(f212645b), f212644a, 0, 8, null);
        } else if (i14 == 0) {
            m166517N(c76878a2, Color.m13116j(f212647d), f212648e, 0, 8, null);
            m166519P(c76878a, Float.valueOf(f212644a), f212645b, 0, 8, null);
        } else if (i14 == 1) {
            m166519P(c76878a, Float.valueOf(f212645b), f212646c, 0, 8, null);
        } else {
            if (i14 != 2) {
                return;
            }
            m166517N(c76878a2, Color.m13116j(f212648e), f212649f, 0, 8, null);
        }
    }

    /* renamed from: T */
    public static final int m166523T(int i14, int i15, int i16, int i17) {
        if (i14 < i17) {
            return i14;
        }
        int i18 = i15 - i14;
        return i18 <= i17 ? i16 - i18 : i17;
    }

    /* renamed from: U */
    public static final void m166524U(InterfaceC2252x interfaceC2252x, List<C42759h> list, long j14, long j15) {
        List listM123530q = C41063f.m123530q(2, 1, 0, 1, 2);
        interfaceC2252x.mo7967j(listM123530q.size(), null, new j(i.f212682d, listM123530q), C76975c.m241306c(-632812321, true, new k(listM123530q, list, j14, j15)));
    }

    /* renamed from: V */
    public static final void m166525V(C76878a<Float, C76926m> c76878a, C76878a<Color, C76938p> c76878a2, int i14) {
        if (i14 == -2) {
            m166517N(c76878a2, Color.m13116j(f212648e), f212649f, 0, 8, null);
            return;
        }
        if (i14 == -1) {
            m166519P(c76878a, Float.valueOf(f212645b), f212646c, 0, 8, null);
            return;
        }
        if (i14 == 0) {
            m166517N(c76878a2, Color.m13116j(f212647d), f212648e, 0, 8, null);
            m166519P(c76878a, Float.valueOf(f212644a), f212645b, 0, 8, null);
        } else if (i14 == 1) {
            m166517N(c76878a2, Color.m13116j(f212648e), f212647d, 0, 8, null);
            m166519P(c76878a, Float.valueOf(f212645b), f212644a, 0, 8, null);
        } else {
            if (i14 != 2) {
                return;
            }
            m166519P(c76878a, Float.valueOf(f212646c), f212645b, 0, 8, null);
        }
    }

    /* renamed from: W */
    public static final void m166526W(C76878a<Float, C76926m> c76878a, C76878a<Color, C76938p> c76878a2, int i14) {
        if (i14 != -1) {
            if (i14 == 0) {
                m166517N(c76878a2, null, f212647d, 0, 8, null);
                m166519P(c76878a, null, f212644a, 0, 8, null);
                return;
            } else if (i14 != 1) {
                m166517N(c76878a2, null, f212648e, 0, 8, null);
                m166519P(c76878a, null, f212646c, 0, 8, null);
                return;
            }
        }
        m166517N(c76878a2, null, f212648e, 0, 8, null);
        m166519P(c76878a, null, f212645b, 0, 8, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011b  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m166539m(final int r39, final java.lang.Integer r40, final int r41, androidx.compose.p019ui.Modifier r42, int r43, long r44, long r46, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mq1.C53028m.m166539m(int, java.lang.Integer, int, androidx.compose.ui.Modifier, int, long, long, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m166540n(boolean z14, long j14, long j15, int i14, int i15, boolean z15, Integer num, int i16, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        if (z14) {
            m166524U(LazyRow, C41063f.m123530q(C42759h.m134760k(C42759h.m134762p(10)), C42759h.m134760k(C42759h.m134762p(12)), C42759h.m134760k(C42759h.m134762p(14))), j14, j15);
            return Unit.f159932a;
        }
        InterfaceC2252x.m8447f(LazyRow, null, null, C76975c.m241306c(1167460093, true, new a(i15, z15, num)), 3, null);
        InterfaceC2252x.m8446e(LazyRow, i14, null, null, C76975c.m241306c(297586388, true, new b(i15, i16, z15, num)), 6, null);
        InterfaceC2252x.m8447f(LazyRow, null, null, C76975c.m241306c(703418278, true, new c(i15, z15, num)), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m166541o(int i14, Integer num, int i15, Modifier modifier, int i16, long j14, long j15, int i17, int i18, InterfaceC3048a interfaceC3048a, int i19) {
        m166539m(i14, num, i15, modifier, i16, j14, j15, interfaceC3048a, C53512x1.m167679a(i17 | 1), i18);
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
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m166542p(final kotlin.C76878a<java.lang.Float, kotlin.C76926m> r17, final kotlin.C76878a<androidx.compose.p019ui.graphics.Color, kotlin.C76938p> r18, int r19, final boolean r20, final int r21, java.lang.Integer r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mq1.C53028m.m166542p(v.a, v.a, int, boolean, int, java.lang.Integer, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m166543q(C76878a c76878a, C76878a c76878a2, int i14, boolean z14, int i15, Integer num, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m166542p(c76878a, c76878a2, i14, z14, i15, num, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m166544r(float r15, long r16, java.lang.String r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mq1.C53028m.m166544r(float, long, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m166545s(float f14, long j14, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m166544r(f14, j14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m166546t(final int i14, final int i15, final int i16, final boolean z14, final Integer num, InterfaceC3048a interfaceC3048a, final int i17) {
        int i18;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-929767763);
        if ((i17 & 6) == 0) {
            i18 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i17;
        } else {
            i18 = i17;
        }
        if ((i17 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i15) ? 32 : 16;
        }
        if ((i17 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i16) ? 256 : 128;
        }
        if ((i17 & 3072) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i17 & 24576) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(num) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i18 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-929767763, i18, -1, "com.eg.shareduicomponents.common.composable.egds.carousel.pagerdots.DotItem (CarouselPagerDots.kt:165)");
            }
            int i19 = i14 - i16;
            interfaceC3048aMo12172C.mo12271u(74912086);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C76882b.m240842b(f212646c, 0.0f, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C76878a c76878a = (C76878a) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(74913977);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C1835r0.m6485a(f212649f);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C76878a c76878a2 = (C76878a) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            int i24 = C76878a.f312035o;
            int i25 = i18 << 3;
            m166542p(c76878a, c76878a2, i15, z14, i19, num, interfaceC3048aMo12172C, (i18 & 7168) | i24 | (i24 << 3) | (i25 & 896) | (458752 & i25), 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            m166544r(C42759h.m134762p(((Number) c76878a.m240822n()).floatValue()), ((Color) c76878a2.m240822n()).getValue(), null, interfaceC3048aMo12172C, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53028m.m166547u(i14, i15, i16, z14, num, i17, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m166547u(int i14, int i15, int i16, boolean z14, Integer num, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m166546t(i14, i15, i16, z14, num, interfaceC3048a, C53512x1.m167679a(i17 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m166548v(final C76878a<Float, C76926m> c76878a, final int i14, final boolean z14, final Integer num, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1645614814);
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
                C3049b.m12472S(-1645614814, i16, -1, "com.eg.shareduicomponents.common.composable.egds.carousel.pagerdots.OffsetAnimation (CarouselPagerDots.kt:262)");
            }
            if (!z14 || num == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq1.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C53028m.m166549w(c76878a, i14, z14, num, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            float f14 = num.intValue() > 0 ? 16.0f : -16.0f;
            Integer numValueOf = Integer.valueOf(i14);
            interfaceC3048aMo12172C.mo12271u(-1366012147);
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
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: mq1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53028m.m166550x(c76878a, i14, z14, num, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m166549w(C76878a c76878a, int i14, boolean z14, Integer num, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m166548v(c76878a, i14, z14, num, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m166550x(C76878a c76878a, int i14, boolean z14, Integer num, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m166548v(c76878a, i14, z14, num, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m166551y(final C76878a<Color, C76938p> c76878a, final int i14, final boolean z14, final Integer num, boolean z15, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        final boolean z16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1252080163);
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
                C3049b.m12472S(1252080163, i17, -1, "com.eg.shareduicomponents.common.composable.egds.carousel.pagerdots.SideDotAnimation (CarouselPagerDots.kt:286)");
            }
            if (!z14 || num == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq1.j
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C53028m.m166552z(c76878a, i14, z14, num, z16, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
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
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: mq1.k
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C53028m.m166504A(c76878a, i14, z14, num, z16, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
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
                    interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: mq1.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C53028m.m166505B(c76878a, i14, z14, num, z16, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Integer numValueOf = Integer.valueOf(i14);
            interfaceC3048aMo12172C.mo12271u(-1998239664);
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
            interfaceC53450i2Mo12181F4.mo12535a(new Function2() { // from class: mq1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53028m.m166506C(c76878a, i14, z14, num, z16, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m166552z(C76878a c76878a, int i14, boolean z14, Integer num, boolean z15, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m166551y(c76878a, i14, z14, num, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
