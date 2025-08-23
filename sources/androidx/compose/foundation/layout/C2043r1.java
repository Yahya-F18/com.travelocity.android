package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.WrapContentElement;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42762k;

/* compiled from: Size.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u001e\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001e\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001e\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a&\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001e\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a*\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\n\u001a*\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\n\u001a>\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001e\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0004\u001a\u001e\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0004\u001a\u001e\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0004\u001a&\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\n\u001a*\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\n\u001a*\u0010\u001d\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\n\u001a>\u0010\u001e\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u0017\u001a\u001d\u0010!\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\u0004\u001a\u001d\u0010\"\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b\"\u0010\u0004\u001a\u001d\u0010#\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b#\u0010\u0004\u001a'\u0010(\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)\u001a'\u0010+\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010%\u001a\u00020*2\b\b\u0002\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b+\u0010,\u001a'\u0010.\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010%\u001a\u00020-2\b\b\u0002\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b.\u0010/\u001a*\u00100\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b0\u0010\n\"\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00102\"\u0014\u00105\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102\"\u0014\u00106\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00102\"\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109\"\u0014\u0010;\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00109\"\u0014\u0010=\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00109\"\u0014\u0010>\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00109\"\u0014\u0010@\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00109\"\u0014\u0010A\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00109\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006B"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Ll2/h;", OTUXParamsKeys.OT_UX_WIDTH, "A", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", OTUXParamsKeys.OT_UX_HEIGHT, "i", "size", Defaults.ABLY_VERSION_PARAM, "x", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "Ll2/k;", "w", "(Landroidx/compose/ui/Modifier;J)Landroidx/compose/ui/Modifier;", "min", "max", "B", "j", LayoutFlexItemElement.JSON_PROPERTY_MIN_WIDTH, "minHeight", LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, "maxHeight", "y", "(Landroidx/compose/ui/Modifier;FFFF)Landroidx/compose/ui/Modifier;", "s", "l", "o", "p", "t", "m", "q", "", "fraction", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Landroidx/compose/ui/c$b;", "align", "", "unbounded", "H", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/c$b;Z)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/c$c;", "D", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/c$c;Z)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/c;", "F", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/c;Z)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/layout/FillElement;", "Landroidx/compose/foundation/layout/FillElement;", "FillWholeMaxWidth", "b", "FillWholeMaxHeight", "FillWholeMaxSize", "Landroidx/compose/foundation/layout/WrapContentElement;", "d", "Landroidx/compose/foundation/layout/WrapContentElement;", "WrapContentWidthCenter", "WrapContentWidthStart", PhoneLaunchActivity.TAG, "WrapContentHeightCenter", "WrapContentHeightTop", "h", "WrapContentSizeCenter", "WrapContentSizeTopStart", "foundation-layout_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.r1 */
/* loaded from: classes.dex */
public final class C2043r1 {

    /* renamed from: a */
    @NotNull
    public static final FillElement f10245a;

    /* renamed from: b */
    @NotNull
    public static final FillElement f10246b;

    /* renamed from: c */
    @NotNull
    public static final FillElement f10247c;

    /* renamed from: d */
    @NotNull
    public static final WrapContentElement f10248d;

    /* renamed from: e */
    @NotNull
    public static final WrapContentElement f10249e;

    /* renamed from: f */
    @NotNull
    public static final WrapContentElement f10250f;

    /* renamed from: g */
    @NotNull
    public static final WrapContentElement f10251g;

    /* renamed from: h */
    @NotNull
    public static final WrapContentElement f10252h;

    /* renamed from: i */
    @NotNull
    public static final WrapContentElement f10253i;

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r1$a */
    public static final class a extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10254d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14) {
            super(1);
            this.f10254d = f14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d(OTUXParamsKeys.OT_UX_HEIGHT);
            c3523r1.m15215e(C42759h.m134760k(this.f10254d));
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r1$b */
    public static final class b extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10255d;

        /* renamed from: e */
        public final /* synthetic */ float f10256e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, float f15) {
            super(1);
            this.f10255d = f14;
            this.f10256e = f15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("heightIn");
            c3523r1.getProperties().m15356c("min", C42759h.m134760k(this.f10255d));
            c3523r1.getProperties().m15356c("max", C42759h.m134760k(this.f10256e));
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r1$c */
    public static final class c extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10257d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f14) {
            super(1);
            this.f10257d = f14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("requiredHeight");
            c3523r1.m15215e(C42759h.m134760k(this.f10257d));
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r1$d */
    public static final class d extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10258d;

        /* renamed from: e */
        public final /* synthetic */ float f10259e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f14, float f15) {
            super(1);
            this.f10258d = f14;
            this.f10259e = f15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("requiredHeightIn");
            c3523r1.getProperties().m15356c("min", C42759h.m134760k(this.f10258d));
            c3523r1.getProperties().m15356c("max", C42759h.m134760k(this.f10259e));
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r1$e */
    public static final class e extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10260d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(float f14) {
            super(1);
            this.f10260d = f14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("requiredSize");
            c3523r1.m15215e(C42759h.m134760k(this.f10260d));
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r1$f */
    public static final class f extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10261d;

        /* renamed from: e */
        public final /* synthetic */ float f10262e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(float f14, float f15) {
            super(1);
            this.f10261d = f14;
            this.f10262e = f15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("requiredSize");
            c3523r1.getProperties().m15356c(OTUXParamsKeys.OT_UX_WIDTH, C42759h.m134760k(this.f10261d));
            c3523r1.getProperties().m15356c(OTUXParamsKeys.OT_UX_HEIGHT, C42759h.m134760k(this.f10262e));
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r1$g */
    public static final class g extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10263d;

        /* renamed from: e */
        public final /* synthetic */ float f10264e;

        /* renamed from: f */
        public final /* synthetic */ float f10265f;

        /* renamed from: g */
        public final /* synthetic */ float f10266g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(float f14, float f15, float f16, float f17) {
            super(1);
            this.f10263d = f14;
            this.f10264e = f15;
            this.f10265f = f16;
            this.f10266g = f17;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("requiredSizeIn");
            c3523r1.getProperties().m15356c(LayoutFlexItemElement.JSON_PROPERTY_MIN_WIDTH, C42759h.m134760k(this.f10263d));
            c3523r1.getProperties().m15356c("minHeight", C42759h.m134760k(this.f10264e));
            c3523r1.getProperties().m15356c(LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, C42759h.m134760k(this.f10265f));
            c3523r1.getProperties().m15356c("maxHeight", C42759h.m134760k(this.f10266g));
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r1$h */
    public static final class h extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10267d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(float f14) {
            super(1);
            this.f10267d = f14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("requiredWidth");
            c3523r1.m15215e(C42759h.m134760k(this.f10267d));
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r1$i */
    public static final class i extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10268d;

        /* renamed from: e */
        public final /* synthetic */ float f10269e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(float f14, float f15) {
            super(1);
            this.f10268d = f14;
            this.f10269e = f15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("requiredWidthIn");
            c3523r1.getProperties().m15356c("min", C42759h.m134760k(this.f10268d));
            c3523r1.getProperties().m15356c("max", C42759h.m134760k(this.f10269e));
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r1$j */
    public static final class j extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10270d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(float f14) {
            super(1);
            this.f10270d = f14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("size");
            c3523r1.m15215e(C42759h.m134760k(this.f10270d));
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r1$k */
    public static final class k extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10271d;

        /* renamed from: e */
        public final /* synthetic */ float f10272e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(float f14, float f15) {
            super(1);
            this.f10271d = f14;
            this.f10272e = f15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("size");
            c3523r1.getProperties().m15356c(OTUXParamsKeys.OT_UX_WIDTH, C42759h.m134760k(this.f10271d));
            c3523r1.getProperties().m15356c(OTUXParamsKeys.OT_UX_HEIGHT, C42759h.m134760k(this.f10272e));
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r1$l */
    public static final class l extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10273d;

        /* renamed from: e */
        public final /* synthetic */ float f10274e;

        /* renamed from: f */
        public final /* synthetic */ float f10275f;

        /* renamed from: g */
        public final /* synthetic */ float f10276g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(float f14, float f15, float f16, float f17) {
            super(1);
            this.f10273d = f14;
            this.f10274e = f15;
            this.f10275f = f16;
            this.f10276g = f17;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("sizeIn");
            c3523r1.getProperties().m15356c(LayoutFlexItemElement.JSON_PROPERTY_MIN_WIDTH, C42759h.m134760k(this.f10273d));
            c3523r1.getProperties().m15356c("minHeight", C42759h.m134760k(this.f10274e));
            c3523r1.getProperties().m15356c(LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, C42759h.m134760k(this.f10275f));
            c3523r1.getProperties().m15356c("maxHeight", C42759h.m134760k(this.f10276g));
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r1$m */
    public static final class m extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10277d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(float f14) {
            super(1);
            this.f10277d = f14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d(OTUXParamsKeys.OT_UX_WIDTH);
            c3523r1.m15215e(C42759h.m134760k(this.f10277d));
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r1$n */
    public static final class n extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10278d;

        /* renamed from: e */
        public final /* synthetic */ float f10279e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(float f14, float f15) {
            super(1);
            this.f10278d = f14;
            this.f10279e = f15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("widthIn");
            c3523r1.getProperties().m15356c("min", C42759h.m134760k(this.f10278d));
            c3523r1.getProperties().m15356c("max", C42759h.m134760k(this.f10279e));
        }
    }

    static {
        FillElement.Companion c1978a = FillElement.INSTANCE;
        f10245a = c1978a.m7229c(1.0f);
        f10246b = c1978a.m7227a(1.0f);
        f10247c = c1978a.m7228b(1.0f);
        WrapContentElement.Companion c1983a = WrapContentElement.INSTANCE;
        InterfaceC3070c.Companion aVar = InterfaceC3070c.INSTANCE;
        f10248d = c1983a.m7237c(aVar.m12804g(), false);
        f10249e = c1983a.m7237c(aVar.m12808k(), false);
        f10250f = c1983a.m7235a(aVar.m12806i(), false);
        f10251g = c1983a.m7235a(aVar.m12809l(), false);
        f10252h = c1983a.m7236b(aVar.m12802e(), false);
        f10253i = c1983a.m7236b(aVar.m12812o(), false);
    }

    @NotNull
    /* renamed from: A */
    public static final Modifier m7557A(@NotNull Modifier modifier, float f14) {
        return modifier.then(new SizeElement(f14, 0.0f, f14, 0.0f, true, C3513p1.m15203b() ? new m(f14) : C3513p1.m15202a(), 10, null));
    }

    @NotNull
    /* renamed from: B */
    public static final Modifier m7558B(@NotNull Modifier modifier, float f14, float f15) {
        return modifier.then(new SizeElement(f14, 0.0f, f15, 0.0f, true, C3513p1.m15203b() ? new n(f14, f15) : C3513p1.m15202a(), 10, null));
    }

    /* renamed from: C */
    public static /* synthetic */ Modifier m7559C(Modifier modifier, float f14, float f15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.INSTANCE.m134772c();
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.INSTANCE.m134772c();
        }
        return m7558B(modifier, f14, f15);
    }

    @NotNull
    /* renamed from: D */
    public static final Modifier m7560D(@NotNull Modifier modifier, @NotNull InterfaceC3070c.c cVar, boolean z14) {
        InterfaceC3070c.Companion aVar = InterfaceC3070c.INSTANCE;
        return modifier.then((!Intrinsics.m123810e(cVar, aVar.m12806i()) || z14) ? (!Intrinsics.m123810e(cVar, aVar.m12809l()) || z14) ? WrapContentElement.INSTANCE.m7235a(cVar, z14) : f10251g : f10250f);
    }

    /* renamed from: E */
    public static /* synthetic */ Modifier m7561E(Modifier modifier, InterfaceC3070c.c cVar, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            cVar = InterfaceC3070c.INSTANCE.m12806i();
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m7560D(modifier, cVar, z14);
    }

    @NotNull
    /* renamed from: F */
    public static final Modifier m7562F(@NotNull Modifier modifier, @NotNull InterfaceC3070c interfaceC3070c, boolean z14) {
        InterfaceC3070c.Companion aVar = InterfaceC3070c.INSTANCE;
        return modifier.then((!Intrinsics.m123810e(interfaceC3070c, aVar.m12802e()) || z14) ? (!Intrinsics.m123810e(interfaceC3070c, aVar.m12812o()) || z14) ? WrapContentElement.INSTANCE.m7236b(interfaceC3070c, z14) : f10253i : f10252h);
    }

    /* renamed from: G */
    public static /* synthetic */ Modifier m7563G(Modifier modifier, InterfaceC3070c interfaceC3070c, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC3070c = InterfaceC3070c.INSTANCE.m12802e();
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m7562F(modifier, interfaceC3070c, z14);
    }

    @NotNull
    /* renamed from: H */
    public static final Modifier m7564H(@NotNull Modifier modifier, @NotNull InterfaceC3070c.b bVar, boolean z14) {
        InterfaceC3070c.Companion aVar = InterfaceC3070c.INSTANCE;
        return modifier.then((!Intrinsics.m123810e(bVar, aVar.m12804g()) || z14) ? (!Intrinsics.m123810e(bVar, aVar.m12808k()) || z14) ? WrapContentElement.INSTANCE.m7237c(bVar, z14) : f10249e : f10248d);
    }

    /* renamed from: I */
    public static /* synthetic */ Modifier m7565I(Modifier modifier, InterfaceC3070c.b bVar, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bVar = InterfaceC3070c.INSTANCE.m12804g();
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m7564H(modifier, bVar, z14);
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m7566a(@NotNull Modifier modifier, float f14, float f15) {
        return modifier.then(new UnspecifiedConstraintsElement(f14, f15, null));
    }

    /* renamed from: b */
    public static /* synthetic */ Modifier m7567b(Modifier modifier, float f14, float f15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.INSTANCE.m134772c();
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.INSTANCE.m134772c();
        }
        return m7566a(modifier, f14, f15);
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m7568c(@NotNull Modifier modifier, float f14) {
        return modifier.then(f14 == 1.0f ? f10246b : FillElement.INSTANCE.m7227a(f14));
    }

    /* renamed from: d */
    public static /* synthetic */ Modifier m7569d(Modifier modifier, float f14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = 1.0f;
        }
        return m7568c(modifier, f14);
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m7570e(@NotNull Modifier modifier, float f14) {
        return modifier.then(f14 == 1.0f ? f10247c : FillElement.INSTANCE.m7228b(f14));
    }

    /* renamed from: f */
    public static /* synthetic */ Modifier m7571f(Modifier modifier, float f14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = 1.0f;
        }
        return m7570e(modifier, f14);
    }

    @NotNull
    /* renamed from: g */
    public static final Modifier m7572g(@NotNull Modifier modifier, float f14) {
        return modifier.then(f14 == 1.0f ? f10245a : FillElement.INSTANCE.m7229c(f14));
    }

    /* renamed from: h */
    public static /* synthetic */ Modifier m7573h(Modifier modifier, float f14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = 1.0f;
        }
        return m7572g(modifier, f14);
    }

    @NotNull
    /* renamed from: i */
    public static final Modifier m7574i(@NotNull Modifier modifier, float f14) {
        return modifier.then(new SizeElement(0.0f, f14, 0.0f, f14, true, C3513p1.m15203b() ? new a(f14) : C3513p1.m15202a(), 5, null));
    }

    @NotNull
    /* renamed from: j */
    public static final Modifier m7575j(@NotNull Modifier modifier, float f14, float f15) {
        return modifier.then(new SizeElement(0.0f, f14, 0.0f, f15, true, C3513p1.m15203b() ? new b(f14, f15) : C3513p1.m15202a(), 5, null));
    }

    /* renamed from: k */
    public static /* synthetic */ Modifier m7576k(Modifier modifier, float f14, float f15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.INSTANCE.m134772c();
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.INSTANCE.m134772c();
        }
        return m7575j(modifier, f14, f15);
    }

    @NotNull
    /* renamed from: l */
    public static final Modifier m7577l(@NotNull Modifier modifier, float f14) {
        return modifier.then(new SizeElement(0.0f, f14, 0.0f, f14, false, C3513p1.m15203b() ? new c(f14) : C3513p1.m15202a(), 5, null));
    }

    @NotNull
    /* renamed from: m */
    public static final Modifier m7578m(@NotNull Modifier modifier, float f14, float f15) {
        return modifier.then(new SizeElement(0.0f, f14, 0.0f, f15, false, C3513p1.m15203b() ? new d(f14, f15) : C3513p1.m15202a(), 5, null));
    }

    /* renamed from: n */
    public static /* synthetic */ Modifier m7579n(Modifier modifier, float f14, float f15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.INSTANCE.m134772c();
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.INSTANCE.m134772c();
        }
        return m7578m(modifier, f14, f15);
    }

    @NotNull
    /* renamed from: o */
    public static final Modifier m7580o(@NotNull Modifier modifier, float f14) {
        return modifier.then(new SizeElement(f14, f14, f14, f14, false, C3513p1.m15203b() ? new e(f14) : C3513p1.m15202a(), null));
    }

    @NotNull
    /* renamed from: p */
    public static final Modifier m7581p(@NotNull Modifier modifier, float f14, float f15) {
        return modifier.then(new SizeElement(f14, f15, f14, f15, false, C3513p1.m15203b() ? new f(f14, f15) : C3513p1.m15202a(), null));
    }

    @NotNull
    /* renamed from: q */
    public static final Modifier m7582q(@NotNull Modifier modifier, float f14, float f15, float f16, float f17) {
        return modifier.then(new SizeElement(f14, f15, f16, f17, false, C3513p1.m15203b() ? new g(f14, f15, f16, f17) : C3513p1.m15202a(), null));
    }

    /* renamed from: r */
    public static /* synthetic */ Modifier m7583r(Modifier modifier, float f14, float f15, float f16, float f17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.INSTANCE.m134772c();
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.INSTANCE.m134772c();
        }
        if ((i14 & 4) != 0) {
            f16 = C42759h.INSTANCE.m134772c();
        }
        if ((i14 & 8) != 0) {
            f17 = C42759h.INSTANCE.m134772c();
        }
        return m7582q(modifier, f14, f15, f16, f17);
    }

    @NotNull
    /* renamed from: s */
    public static final Modifier m7584s(@NotNull Modifier modifier, float f14) {
        return modifier.then(new SizeElement(f14, 0.0f, f14, 0.0f, false, C3513p1.m15203b() ? new h(f14) : C3513p1.m15202a(), 10, null));
    }

    @NotNull
    /* renamed from: t */
    public static final Modifier m7585t(@NotNull Modifier modifier, float f14, float f15) {
        return modifier.then(new SizeElement(f14, 0.0f, f15, 0.0f, false, C3513p1.m15203b() ? new i(f14, f15) : C3513p1.m15202a(), 10, null));
    }

    /* renamed from: u */
    public static /* synthetic */ Modifier m7586u(Modifier modifier, float f14, float f15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.INSTANCE.m134772c();
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.INSTANCE.m134772c();
        }
        return m7585t(modifier, f14, f15);
    }

    @NotNull
    /* renamed from: v */
    public static final Modifier m7587v(@NotNull Modifier modifier, float f14) {
        return modifier.then(new SizeElement(f14, f14, f14, f14, true, C3513p1.m15203b() ? new j(f14) : C3513p1.m15202a(), null));
    }

    @NotNull
    /* renamed from: w */
    public static final Modifier m7588w(@NotNull Modifier modifier, long j14) {
        return m7589x(modifier, C42762k.m134793j(j14), C42762k.m134792i(j14));
    }

    @NotNull
    /* renamed from: x */
    public static final Modifier m7589x(@NotNull Modifier modifier, float f14, float f15) {
        return modifier.then(new SizeElement(f14, f15, f14, f15, true, C3513p1.m15203b() ? new k(f14, f15) : C3513p1.m15202a(), null));
    }

    @NotNull
    /* renamed from: y */
    public static final Modifier m7590y(@NotNull Modifier modifier, float f14, float f15, float f16, float f17) {
        return modifier.then(new SizeElement(f14, f15, f16, f17, true, C3513p1.m15203b() ? new l(f14, f15, f16, f17) : C3513p1.m15202a(), null));
    }

    /* renamed from: z */
    public static /* synthetic */ Modifier m7591z(Modifier modifier, float f14, float f15, float f16, float f17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.INSTANCE.m134772c();
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.INSTANCE.m134772c();
        }
        if ((i14 & 4) != 0) {
            f16 = C42759h.INSTANCE.m134772c();
        }
        if ((i14 & 8) != 0) {
            f17 = C42759h.INSTANCE.m134772c();
        }
        return m7590y(modifier, f14, f15, f16, f17);
    }
}
