package cd3;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import gb3.C29279h;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.EnumC46542e;
import nb3.C53929e;
import nd3.AbstractC54976y;
import nd3.EGDSToolBarActionElement;
import nd3.EGDSToolBarActionItem;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qd3.AbstractC62273b;

/* compiled from: SheetLayouts.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aÈ\u0001\u0010\u001e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0019\b\u0002\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u001a¢\u0006\u0002\b\u001c2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001aÝ\u0001\u0010'\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010 \u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010!\u001a\u00020\u00132\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020&0\u00162\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0019\b\u0002\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u001a¢\u0006\u0002\b\u001c2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001aÈ\u0001\u0010)\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0019\b\u0002\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u001a¢\u0006\u0002\b\u001c2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b)\u0010\u001f\u001aÝ\u0001\u0010*\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010!\u001a\u00020\u00132\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020&0\u00162\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0019\b\u0002\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u001a¢\u0006\u0002\b\u001c2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a1\u0010,\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b,\u0010-\u001a\u0013\u0010/\u001a\u00020\u0003*\u00020.H\u0003¢\u0006\u0004\b/\u00100\u001aG\u00102\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u00101\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b2\u00103\u001aG\u00104\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u00101\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b4\u00103\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "sheetContent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "toolbarTitle", "Lnd3/t;", "navigationIcon", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "contentModifier", "navigationButtonContentDescription", "toolbarSubtitle", "", "toolbarRating", "navigationTitle", "", "navigationItemEnabled", "navigationOnClickLabel", "", "Lnd3/e;", "actions", "onCloseClick", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/o1;", "Lkotlin/ExtensionFunctionType;", "flexibleContent", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Lnd3/t;Landroidx/compose/foundation/layout/f1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "navigationIconContentDescription", "viewHeadingTransitionEnabled", "Ll2/h;", "contentAboveViewHeadingHeight", "Lqd3/b;", "paddingAboveViewHeading", "Lnd3/a;", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Landroidx/compose/foundation/layout/f1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Lnd3/t;Ljava/lang/String;ZLjava/lang/String;ZFLqd3/b;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "h", "i", "(Ljava/lang/String;Lnd3/t;Landroidx/compose/foundation/layout/f1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;ZLjava/lang/String;ZFLqd3/b;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "d", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/q;", "e", "(Landroidx/compose/foundation/layout/q;Landroidx/compose/runtime/a;I)V", "closeButtonContentDescription", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "b", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cd3.f */
/* loaded from: classes7.dex */
public final class C7992f {

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: cd3.f$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f41065d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14) {
            super(1);
            this.f41065d = i14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53929e.f216213a.m168949b(semantics, this.f41065d);
            C77035t.m241666u0(semantics, "sheetCloseButton");
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cd3.f$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f41066d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f41067e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f41068f;

        /* renamed from: g */
        public final /* synthetic */ String f41069g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f41070h;

        /* renamed from: i */
        public final /* synthetic */ int f41071i;

        /* renamed from: j */
        public final /* synthetic */ int f41072j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, Modifier modifier2, Function0<Unit> function0, String str, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f41066d = modifier;
            this.f41067e = modifier2;
            this.f41068f = function0;
            this.f41069g = str;
            this.f41070h = function2;
            this.f41071i = i14;
            this.f41072j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7992f.m32961a(this.f41066d, this.f41067e, this.f41068f, this.f41069g, this.f41070h, interfaceC3048a, C53512x1.m167679a(this.f41071i | 1), this.f41072j);
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: cd3.f$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f41073d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i14) {
            super(1);
            this.f41073d = i14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "sheetCloseButton");
            C53929e.f216213a.m168949b(semantics, this.f41073d);
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cd3.f$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f41074d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f41075e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f41076f;

        /* renamed from: g */
        public final /* synthetic */ String f41077g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f41078h;

        /* renamed from: i */
        public final /* synthetic */ int f41079i;

        /* renamed from: j */
        public final /* synthetic */ int f41080j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Modifier modifier, Modifier modifier2, Function0<Unit> function0, String str, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f41074d = modifier;
            this.f41075e = modifier2;
            this.f41076f = function0;
            this.f41077g = str;
            this.f41078h = function2;
            this.f41079i = i14;
            this.f41080j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7992f.m32962b(this.f41074d, this.f41075e, this.f41076f, this.f41077g, this.f41078h, interfaceC3048a, C53512x1.m167679a(this.f41079i | 1), this.f41080j);
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cd3.f$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f41081d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f41082e;

        /* renamed from: f */
        public final /* synthetic */ int f41083f;

        /* renamed from: g */
        public final /* synthetic */ int f41084g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f41081d = modifier;
            this.f41082e = function2;
            this.f41083f = i14;
            this.f41084g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7992f.m32963c(this.f41081d, this.f41082e, interfaceC3048a, C53512x1.m167679a(this.f41083f | 1), this.f41084g);
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cd3.f$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f41085d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f41086e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f41087f;

        /* renamed from: g */
        public final /* synthetic */ int f41088g;

        /* renamed from: h */
        public final /* synthetic */ int f41089h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Modifier modifier, Modifier modifier2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f41085d = modifier;
            this.f41086e = modifier2;
            this.f41087f = function2;
            this.f41088g = i14;
            this.f41089h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7992f.m32964d(this.f41085d, this.f41086e, this.f41087f, interfaceC3048a, C53512x1.m167679a(this.f41088g | 1), this.f41089h);
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cd3.f$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2039q f41090d;

        /* renamed from: e */
        public final /* synthetic */ int f41091e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC2039q interfaceC2039q, int i14) {
            super(2);
            this.f41090d = interfaceC2039q;
            this.f41091e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7992f.m32965e(this.f41090d, interfaceC3048a, C53512x1.m167679a(this.f41091e | 1));
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cd3.f$h */
    public static final class h extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final h f41092d = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnd3/e;", "action", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnd3/e;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: cd3.f$i */
    public static final class i extends Lambda implements Function1<EGDSToolBarActionItem, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSToolBarActionItem> f41093d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(List<EGDSToolBarActionItem> list) {
            super(1);
            this.f41093d = list;
        }

        /* renamed from: a */
        public final void m32971a(@NotNull EGDSToolBarActionItem action) {
            Intrinsics.checkNotNullParameter(action, "action");
            for (EGDSToolBarActionItem eGDSToolBarActionItem : this.f41093d) {
                if (Intrinsics.m123810e(eGDSToolBarActionItem, action)) {
                    eGDSToolBarActionItem.m171038a().invoke();
                    return;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EGDSToolBarActionItem eGDSToolBarActionItem) {
            m32971a(eGDSToolBarActionItem);
            return Unit.f159932a;
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cd3.f$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f41094d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f41095e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2006f1 f41096f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f41097g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f41098h;

        /* renamed from: i */
        public final /* synthetic */ String f41099i;

        /* renamed from: j */
        public final /* synthetic */ String f41100j;

        /* renamed from: k */
        public final /* synthetic */ Float f41101k;

        /* renamed from: l */
        public final /* synthetic */ String f41102l;

        /* renamed from: m */
        public final /* synthetic */ boolean f41103m;

        /* renamed from: n */
        public final /* synthetic */ String f41104n;

        /* renamed from: o */
        public final /* synthetic */ List<EGDSToolBarActionItem> f41105o;

        /* renamed from: p */
        public final /* synthetic */ Function0<Unit> f41106p;

        /* renamed from: q */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f41107q;

        /* renamed from: r */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f41108r;

        /* renamed from: s */
        public final /* synthetic */ int f41109s;

        /* renamed from: t */
        public final /* synthetic */ int f41110t;

        /* renamed from: u */
        public final /* synthetic */ int f41111u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(String str, EnumC54971t enumC54971t, InterfaceC2006f1 interfaceC2006f1, Modifier modifier, Modifier modifier2, String str2, String str3, Float f14, String str4, boolean z14, String str5, List<EGDSToolBarActionItem> list, Function0<Unit> function0, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f41094d = str;
            this.f41095e = enumC54971t;
            this.f41096f = interfaceC2006f1;
            this.f41097g = modifier;
            this.f41098h = modifier2;
            this.f41099i = str2;
            this.f41100j = str3;
            this.f41101k = f14;
            this.f41102l = str4;
            this.f41103m = z14;
            this.f41104n = str5;
            this.f41105o = list;
            this.f41106p = function0;
            this.f41107q = function3;
            this.f41108r = function2;
            this.f41109s = i14;
            this.f41110t = i15;
            this.f41111u = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7992f.m32966f(this.f41094d, this.f41095e, this.f41096f, this.f41097g, this.f41098h, this.f41099i, this.f41100j, this.f41101k, this.f41102l, this.f41103m, this.f41104n, this.f41105o, this.f41106p, this.f41107q, this.f41108r, interfaceC3048a, C53512x1.m167679a(this.f41109s | 1), C53512x1.m167679a(this.f41110t), this.f41111u);
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cd3.f$k */
    public static final class k extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final k f41112d = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: cd3.f$l */
    public static final class l extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC54971t f41113d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f41114e;

        /* renamed from: f */
        public final /* synthetic */ String f41115f;

        /* renamed from: g */
        public final /* synthetic */ String f41116g;

        /* renamed from: h */
        public final /* synthetic */ Float f41117h;

        /* renamed from: i */
        public final /* synthetic */ boolean f41118i;

        /* renamed from: j */
        public final /* synthetic */ String f41119j;

        /* renamed from: k */
        public final /* synthetic */ String f41120k;

        /* renamed from: l */
        public final /* synthetic */ boolean f41121l;

        /* renamed from: m */
        public final /* synthetic */ float f41122m;

        /* renamed from: n */
        public final /* synthetic */ AbstractC62273b f41123n;

        /* renamed from: o */
        public final /* synthetic */ List<EGDSToolBarActionElement> f41124o;

        /* renamed from: p */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f41125p;

        /* renamed from: q */
        public final /* synthetic */ Modifier f41126q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC2006f1 f41127r;

        /* renamed from: s */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f41128s;

        /* compiled from: SheetLayouts.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnd3/a;", "action", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnd3/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: cd3.f$l$a */
        public static final class a extends Lambda implements Function1<EGDSToolBarActionElement, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<EGDSToolBarActionElement> f41129d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<EGDSToolBarActionElement> list) {
                super(1);
                this.f41129d = list;
            }

            /* renamed from: a */
            public final void m32973a(@NotNull EGDSToolBarActionElement action) {
                Intrinsics.checkNotNullParameter(action, "action");
                for (EGDSToolBarActionElement eGDSToolBarActionElement : this.f41129d) {
                    if (Intrinsics.m123810e(eGDSToolBarActionElement, action)) {
                        eGDSToolBarActionElement.m171011a().invoke();
                        return;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EGDSToolBarActionElement eGDSToolBarActionElement) {
                m32973a(eGDSToolBarActionElement);
                return Unit.f159932a;
            }
        }

        /* compiled from: SheetLayouts.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: cd3.f$l$b */
        public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f41130d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2006f1 f41131e;

            /* renamed from: f */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f41132f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Modifier modifier, InterfaceC2006f1 interfaceC2006f1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f41130d = modifier;
                this.f41131e = interfaceC2006f1;
                this.f41132f = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1620507994, i14, -1, "com.expediagroup.egds.components.core.model.sheet.SheetWithToolbar.<anonymous>.<anonymous>.<anonymous> (SheetLayouts.kt:150)");
                }
                Modifier modifierM7347j = C1998d1.m7347j(this.f41130d, this.f41131e);
                Function2<InterfaceC3048a, Integer, Unit> function2 = this.f41132f;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                function2.invoke(interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(EnumC54971t enumC54971t, Function0<Unit> function0, String str, String str2, Float f14, boolean z14, String str3, String str4, boolean z15, float f15, AbstractC62273b abstractC62273b, List<EGDSToolBarActionElement> list, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Modifier modifier, InterfaceC2006f1 interfaceC2006f1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(3);
            this.f41113d = enumC54971t;
            this.f41114e = function0;
            this.f41115f = str;
            this.f41116g = str2;
            this.f41117h = f14;
            this.f41118i = z14;
            this.f41119j = str3;
            this.f41120k = str4;
            this.f41121l = z15;
            this.f41122m = f15;
            this.f41123n = abstractC62273b;
            this.f41124o = list;
            this.f41125p = function3;
            this.f41126q = modifier;
            this.f41127r = interfaceC2006f1;
            this.f41128s = function2;
        }

        /* renamed from: a */
        public final void m32972a(@NotNull InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 14) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1840404163, i15, -1, "com.expediagroup.egds.components.core.model.sheet.SheetWithToolbar.<anonymous> (SheetLayouts.kt:125)");
            }
            EnumC54973v enumC54973v = C42759h.m134761m(BoxWithConstraints.mo7530f(), EnumC46542e.f187004e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String()) < 0 ? EnumC54973v.f217488e : EnumC54973v.f217489f;
            EnumC54971t enumC54971t = this.f41113d;
            Function0<Unit> function0 = this.f41114e;
            String str = this.f41115f;
            String str2 = this.f41116g;
            Float f14 = this.f41117h;
            boolean z14 = this.f41118i;
            String str3 = this.f41119j;
            String str4 = this.f41120k;
            boolean z15 = this.f41121l;
            float f15 = this.f41122m;
            AbstractC62273b abstractC62273b = this.f41123n;
            List<EGDSToolBarActionElement> list = this.f41124o;
            Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> function3 = this.f41125p;
            Modifier modifier = this.f41126q;
            InterfaceC2006f1 interfaceC2006f1 = this.f41127r;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f41128s;
            Modifier.Companion companion = Modifier.INSTANCE;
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
            C29279h.m87162c(new AbstractC54976y.a(enumC54973v), enumC54971t, function0, C3519q2.m15206a(companion, "sheetToolbar"), companion, str, str2, f14, z14, str3, str4, z15, f15, abstractC62273b, list, new a(list), function3, C76975c.m241308e(1620507994, true, new b(modifier, interfaceC2006f1, function2), interfaceC3048a, 54), interfaceC3048a, 27648, 12615680, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m32972a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cd3.f$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f41133d;

        /* renamed from: e */
        public final /* synthetic */ String f41134e;

        /* renamed from: f */
        public final /* synthetic */ Float f41135f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2006f1 f41136g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f41137h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f41138i;

        /* renamed from: j */
        public final /* synthetic */ EnumC54971t f41139j;

        /* renamed from: k */
        public final /* synthetic */ String f41140k;

        /* renamed from: l */
        public final /* synthetic */ boolean f41141l;

        /* renamed from: m */
        public final /* synthetic */ String f41142m;

        /* renamed from: n */
        public final /* synthetic */ boolean f41143n;

        /* renamed from: o */
        public final /* synthetic */ float f41144o;

        /* renamed from: p */
        public final /* synthetic */ AbstractC62273b f41145p;

        /* renamed from: q */
        public final /* synthetic */ List<EGDSToolBarActionElement> f41146q;

        /* renamed from: r */
        public final /* synthetic */ Function0<Unit> f41147r;

        /* renamed from: s */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f41148s;

        /* renamed from: t */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f41149t;

        /* renamed from: u */
        public final /* synthetic */ int f41150u;

        /* renamed from: v */
        public final /* synthetic */ int f41151v;

        /* renamed from: w */
        public final /* synthetic */ int f41152w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(String str, String str2, Float f14, InterfaceC2006f1 interfaceC2006f1, Modifier modifier, Modifier modifier2, EnumC54971t enumC54971t, String str3, boolean z14, String str4, boolean z15, float f15, AbstractC62273b abstractC62273b, List<EGDSToolBarActionElement> list, Function0<Unit> function0, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f41133d = str;
            this.f41134e = str2;
            this.f41135f = f14;
            this.f41136g = interfaceC2006f1;
            this.f41137h = modifier;
            this.f41138i = modifier2;
            this.f41139j = enumC54971t;
            this.f41140k = str3;
            this.f41141l = z14;
            this.f41142m = str4;
            this.f41143n = z15;
            this.f41144o = f15;
            this.f41145p = abstractC62273b;
            this.f41146q = list;
            this.f41147r = function0;
            this.f41148s = function3;
            this.f41149t = function2;
            this.f41150u = i14;
            this.f41151v = i15;
            this.f41152w = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7992f.m32967g(this.f41133d, this.f41134e, this.f41135f, this.f41136g, this.f41137h, this.f41138i, this.f41139j, this.f41140k, this.f41141l, this.f41142m, this.f41143n, this.f41144o, this.f41145p, this.f41146q, this.f41147r, this.f41148s, this.f41149t, interfaceC3048a, C53512x1.m167679a(this.f41150u | 1), C53512x1.m167679a(this.f41151v), this.f41152w);
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cd3.f$n */
    public static final class n extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final n f41153d = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnd3/e;", "action", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnd3/e;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: cd3.f$o */
    public static final class o extends Lambda implements Function1<EGDSToolBarActionItem, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSToolBarActionItem> f41154d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(List<EGDSToolBarActionItem> list) {
            super(1);
            this.f41154d = list;
        }

        /* renamed from: a */
        public final void m32974a(@NotNull EGDSToolBarActionItem action) {
            Intrinsics.checkNotNullParameter(action, "action");
            for (EGDSToolBarActionItem eGDSToolBarActionItem : this.f41154d) {
                if (Intrinsics.m123810e(eGDSToolBarActionItem, action)) {
                    eGDSToolBarActionItem.m171038a().invoke();
                    return;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EGDSToolBarActionItem eGDSToolBarActionItem) {
            m32974a(eGDSToolBarActionItem);
            return Unit.f159932a;
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cd3.f$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f41155d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f41156e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2006f1 f41157f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f41158g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f41159h;

        /* renamed from: i */
        public final /* synthetic */ String f41160i;

        /* renamed from: j */
        public final /* synthetic */ String f41161j;

        /* renamed from: k */
        public final /* synthetic */ Float f41162k;

        /* renamed from: l */
        public final /* synthetic */ String f41163l;

        /* renamed from: m */
        public final /* synthetic */ boolean f41164m;

        /* renamed from: n */
        public final /* synthetic */ String f41165n;

        /* renamed from: o */
        public final /* synthetic */ List<EGDSToolBarActionItem> f41166o;

        /* renamed from: p */
        public final /* synthetic */ Function0<Unit> f41167p;

        /* renamed from: q */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f41168q;

        /* renamed from: r */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f41169r;

        /* renamed from: s */
        public final /* synthetic */ int f41170s;

        /* renamed from: t */
        public final /* synthetic */ int f41171t;

        /* renamed from: u */
        public final /* synthetic */ int f41172u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(String str, EnumC54971t enumC54971t, InterfaceC2006f1 interfaceC2006f1, Modifier modifier, Modifier modifier2, String str2, String str3, Float f14, String str4, boolean z14, String str5, List<EGDSToolBarActionItem> list, Function0<Unit> function0, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f41155d = str;
            this.f41156e = enumC54971t;
            this.f41157f = interfaceC2006f1;
            this.f41158g = modifier;
            this.f41159h = modifier2;
            this.f41160i = str2;
            this.f41161j = str3;
            this.f41162k = f14;
            this.f41163l = str4;
            this.f41164m = z14;
            this.f41165n = str5;
            this.f41166o = list;
            this.f41167p = function0;
            this.f41168q = function3;
            this.f41169r = function2;
            this.f41170s = i14;
            this.f41171t = i15;
            this.f41172u = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7992f.m32968h(this.f41155d, this.f41156e, this.f41157f, this.f41158g, this.f41159h, this.f41160i, this.f41161j, this.f41162k, this.f41163l, this.f41164m, this.f41165n, this.f41166o, this.f41167p, this.f41168q, this.f41169r, interfaceC3048a, C53512x1.m167679a(this.f41170s | 1), C53512x1.m167679a(this.f41171t), this.f41172u);
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cd3.f$q */
    public static final class q extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final q f41173d = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: cd3.f$r */
    public static final class r extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f41174d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f41175e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f41176f;

        /* renamed from: g */
        public final /* synthetic */ String f41177g;

        /* renamed from: h */
        public final /* synthetic */ String f41178h;

        /* renamed from: i */
        public final /* synthetic */ Float f41179i;

        /* renamed from: j */
        public final /* synthetic */ boolean f41180j;

        /* renamed from: k */
        public final /* synthetic */ String f41181k;

        /* renamed from: l */
        public final /* synthetic */ String f41182l;

        /* renamed from: m */
        public final /* synthetic */ boolean f41183m;

        /* renamed from: n */
        public final /* synthetic */ float f41184n;

        /* renamed from: o */
        public final /* synthetic */ AbstractC62273b f41185o;

        /* renamed from: p */
        public final /* synthetic */ List<EGDSToolBarActionElement> f41186p;

        /* renamed from: q */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f41187q;

        /* renamed from: r */
        public final /* synthetic */ Modifier f41188r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC2006f1 f41189s;

        /* renamed from: t */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f41190t;

        /* compiled from: SheetLayouts.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnd3/a;", "action", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnd3/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: cd3.f$r$a */
        public static final class a extends Lambda implements Function1<EGDSToolBarActionElement, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<EGDSToolBarActionElement> f41191d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<EGDSToolBarActionElement> list) {
                super(1);
                this.f41191d = list;
            }

            /* renamed from: a */
            public final void m32976a(@NotNull EGDSToolBarActionElement action) {
                Intrinsics.checkNotNullParameter(action, "action");
                for (EGDSToolBarActionElement eGDSToolBarActionElement : this.f41191d) {
                    if (Intrinsics.m123810e(eGDSToolBarActionElement, action)) {
                        eGDSToolBarActionElement.m171011a().invoke();
                        return;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EGDSToolBarActionElement eGDSToolBarActionElement) {
                m32976a(eGDSToolBarActionElement);
                return Unit.f159932a;
            }
        }

        /* compiled from: SheetLayouts.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: cd3.f$r$b */
        public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f41192d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2006f1 f41193e;

            /* renamed from: f */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f41194f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Modifier modifier, InterfaceC2006f1 interfaceC2006f1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f41192d = modifier;
                this.f41193e = interfaceC2006f1;
                this.f41194f = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(201818376, i14, -1, "com.expediagroup.egds.components.core.model.sheet.SheetWithTransparentToolbar.<anonymous>.<anonymous>.<anonymous> (SheetLayouts.kt:247)");
                }
                Modifier modifierM7347j = C1998d1.m7347j(this.f41192d, this.f41193e);
                Function2<InterfaceC3048a, Integer, Unit> function2 = this.f41194f;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                function2.invoke(interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(Modifier modifier, EnumC54971t enumC54971t, Function0<Unit> function0, String str, String str2, Float f14, boolean z14, String str3, String str4, boolean z15, float f15, AbstractC62273b abstractC62273b, List<EGDSToolBarActionElement> list, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Modifier modifier2, InterfaceC2006f1 interfaceC2006f1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(3);
            this.f41174d = modifier;
            this.f41175e = enumC54971t;
            this.f41176f = function0;
            this.f41177g = str;
            this.f41178h = str2;
            this.f41179i = f14;
            this.f41180j = z14;
            this.f41181k = str3;
            this.f41182l = str4;
            this.f41183m = z15;
            this.f41184n = f15;
            this.f41185o = abstractC62273b;
            this.f41186p = list;
            this.f41187q = function3;
            this.f41188r = modifier2;
            this.f41189s = interfaceC2006f1;
            this.f41190t = function2;
        }

        /* renamed from: a */
        public final void m32975a(@NotNull InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 14) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(979852287, i15, -1, "com.expediagroup.egds.components.core.model.sheet.SheetWithTransparentToolbar.<anonymous> (SheetLayouts.kt:222)");
            }
            EnumC54973v enumC54973v = C42759h.m134761m(BoxWithConstraints.mo7530f(), EnumC46542e.f187004e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String()) < 0 ? EnumC54973v.f217488e : EnumC54973v.f217489f;
            Modifier modifier = this.f41174d;
            EnumC54971t enumC54971t = this.f41175e;
            Function0<Unit> function0 = this.f41176f;
            String str = this.f41177g;
            String str2 = this.f41178h;
            Float f14 = this.f41179i;
            boolean z14 = this.f41180j;
            String str3 = this.f41181k;
            String str4 = this.f41182l;
            boolean z15 = this.f41183m;
            float f15 = this.f41184n;
            AbstractC62273b abstractC62273b = this.f41185o;
            List<EGDSToolBarActionElement> list = this.f41186p;
            Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> function3 = this.f41187q;
            Modifier modifier2 = this.f41188r;
            InterfaceC2006f1 interfaceC2006f1 = this.f41189s;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f41190t;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C29279h.m87162c(new AbstractC54976y.d(enumC54973v), enumC54971t, function0, C3519q2.m15206a(companion2, "sheetToolbar"), companion2, str, str2, f14, z14, str3, str4, z15, f15, abstractC62273b, list, new a(list), function3, C76975c.m241308e(201818376, true, new b(modifier2, interfaceC2006f1, function2), interfaceC3048a, 54), interfaceC3048a, 27648, 12615680, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m32975a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SheetLayouts.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cd3.f$s */
    public static final class s extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f41195d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f41196e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2006f1 f41197f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f41198g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f41199h;

        /* renamed from: i */
        public final /* synthetic */ String f41200i;

        /* renamed from: j */
        public final /* synthetic */ String f41201j;

        /* renamed from: k */
        public final /* synthetic */ Float f41202k;

        /* renamed from: l */
        public final /* synthetic */ boolean f41203l;

        /* renamed from: m */
        public final /* synthetic */ String f41204m;

        /* renamed from: n */
        public final /* synthetic */ boolean f41205n;

        /* renamed from: o */
        public final /* synthetic */ float f41206o;

        /* renamed from: p */
        public final /* synthetic */ AbstractC62273b f41207p;

        /* renamed from: q */
        public final /* synthetic */ List<EGDSToolBarActionElement> f41208q;

        /* renamed from: r */
        public final /* synthetic */ Function0<Unit> f41209r;

        /* renamed from: s */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f41210s;

        /* renamed from: t */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f41211t;

        /* renamed from: u */
        public final /* synthetic */ int f41212u;

        /* renamed from: v */
        public final /* synthetic */ int f41213v;

        /* renamed from: w */
        public final /* synthetic */ int f41214w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public s(String str, EnumC54971t enumC54971t, InterfaceC2006f1 interfaceC2006f1, Modifier modifier, Modifier modifier2, String str2, String str3, Float f14, boolean z14, String str4, boolean z15, float f15, AbstractC62273b abstractC62273b, List<EGDSToolBarActionElement> list, Function0<Unit> function0, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f41195d = str;
            this.f41196e = enumC54971t;
            this.f41197f = interfaceC2006f1;
            this.f41198g = modifier;
            this.f41199h = modifier2;
            this.f41200i = str2;
            this.f41201j = str3;
            this.f41202k = f14;
            this.f41203l = z14;
            this.f41204m = str4;
            this.f41205n = z15;
            this.f41206o = f15;
            this.f41207p = abstractC62273b;
            this.f41208q = list;
            this.f41209r = function0;
            this.f41210s = function3;
            this.f41211t = function2;
            this.f41212u = i14;
            this.f41213v = i15;
            this.f41214w = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7992f.m32969i(this.f41195d, this.f41196e, this.f41197f, this.f41198g, this.f41199h, this.f41200i, this.f41201j, this.f41202k, this.f41203l, this.f41204m, this.f41205n, this.f41206o, this.f41207p, this.f41208q, this.f41209r, this.f41210s, this.f41211t, interfaceC3048a, C53512x1.m167679a(this.f41212u | 1), C53512x1.m167679a(this.f41213v), this.f41214w);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0211  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32961a(androidx.compose.p019ui.Modifier r22, androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r24, @org.jetbrains.annotations.NotNull java.lang.String r25, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd3.C7992f.m32961a(androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x020d  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32962b(androidx.compose.p019ui.Modifier r22, androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r24, @org.jetbrains.annotations.NotNull java.lang.String r25, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd3.C7992f.m32962b(androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final void m32963c(Modifier modifier, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> sheetContent, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(sheetContent, "sheetContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2076322531);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(sheetContent) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2076322531, i16, -1, "com.expediagroup.egds.components.core.model.sheet.EmptySheet (SheetLayouts.kt:51)");
            }
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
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
            sheetContent.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 3) & 14));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(modifier, sheetContent, i14, i15));
        }
    }

    /* renamed from: d */
    public static final void m32964d(Modifier modifier, Modifier modifier2, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> sheetContent, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(sheetContent, "sheetContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-988455326);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(sheetContent) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-988455326, i16, -1, "com.expediagroup.egds.components.core.model.sheet.ExpandableSheetWithGrabber (SheetLayouts.kt:260)");
            }
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            m32965e(C2044s.f10280a, interfaceC3048aMo12172C, 6);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifier2);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            sheetContent.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 6) & 14));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        Modifier modifier3 = modifier;
        Modifier modifier4 = modifier2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(modifier3, modifier4, sheetContent, i14, i15));
        }
    }

    /* renamed from: e */
    public static final void m32965e(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2079257768);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2039q) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2079257768, i15, -1, "com.expediagroup.egds.components.core.model.sheet.SheetGrabber (SheetLayouts.kt:270)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            BoxKt.m7200a(C3519q2.m15206a(interfaceC2039q.mo7548c(C2043r1.m7557A(C2043r1.m7574i(C1882e.m6777c(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), C7991e.f41064a.m32956c(interfaceC3048aMo12172C, 6), C2329e.m8720d(c18518c.m48361g1(interfaceC3048aMo12172C, i16))), c18518c.m48516z4(interfaceC3048aMo12172C, i16)), c18518c.m48247R4(interfaceC3048aMo12172C, i16)), InterfaceC3070c.INSTANCE.m12804g()), "sheetGrabber"), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(interfaceC2039q, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0142  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32966f(@org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull nd3.EnumC54971t r40, @org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.InterfaceC2006f1 r41, androidx.compose.p019ui.Modifier r42, androidx.compose.p019ui.Modifier r43, java.lang.String r44, java.lang.String r45, java.lang.Float r46, java.lang.String r47, boolean r48, java.lang.String r49, java.util.List<nd3.EGDSToolBarActionItem> r50, kotlin.jvm.functions.Function0<kotlin.Unit> r51, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r53, androidx.compose.runtime.InterfaceC3048a r54, int r55, int r56, int r57) {
        /*
            Method dump skipped, instructions count: 1035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd3.C7992f.m32966f(java.lang.String, nd3.t, androidx.compose.foundation.layout.f1, androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.Float, java.lang.String, boolean, java.lang.String, java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:235:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013b  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32967g(@org.jetbrains.annotations.NotNull java.lang.String r34, java.lang.String r35, java.lang.Float r36, @org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.InterfaceC2006f1 r37, androidx.compose.p019ui.Modifier r38, androidx.compose.p019ui.Modifier r39, @org.jetbrains.annotations.NotNull nd3.EnumC54971t r40, java.lang.String r41, boolean r42, java.lang.String r43, boolean r44, float r45, qd3.AbstractC62273b r46, java.util.List<nd3.EGDSToolBarActionElement> r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r49, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r50, androidx.compose.runtime.InterfaceC3048a r51, int r52, int r53, int r54) {
        /*
            Method dump skipped, instructions count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd3.C7992f.m32967g(java.lang.String, java.lang.String, java.lang.Float, androidx.compose.foundation.layout.f1, androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, nd3.t, java.lang.String, boolean, java.lang.String, boolean, float, qd3.b, java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0142  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32968h(@org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull nd3.EnumC54971t r40, @org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.InterfaceC2006f1 r41, androidx.compose.p019ui.Modifier r42, androidx.compose.p019ui.Modifier r43, java.lang.String r44, java.lang.String r45, java.lang.Float r46, java.lang.String r47, boolean r48, java.lang.String r49, java.util.List<nd3.EGDSToolBarActionItem> r50, kotlin.jvm.functions.Function0<kotlin.Unit> r51, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r53, androidx.compose.runtime.InterfaceC3048a r54, int r55, int r56, int r57) {
        /*
            Method dump skipped, instructions count: 1035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd3.C7992f.m32968h(java.lang.String, nd3.t, androidx.compose.foundation.layout.f1, androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.Float, java.lang.String, boolean, java.lang.String, java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0142  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32969i(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull nd3.EnumC54971t r37, @org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.InterfaceC2006f1 r38, androidx.compose.p019ui.Modifier r39, androidx.compose.p019ui.Modifier r40, java.lang.String r41, java.lang.String r42, java.lang.Float r43, boolean r44, java.lang.String r45, boolean r46, float r47, qd3.AbstractC62273b r48, java.util.List<nd3.EGDSToolBarActionElement> r49, kotlin.jvm.functions.Function0<kotlin.Unit> r50, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r51, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r52, androidx.compose.runtime.InterfaceC3048a r53, int r54, int r55, int r56) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd3.C7992f.m32969i(java.lang.String, nd3.t, androidx.compose.foundation.layout.f1, androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.Float, boolean, java.lang.String, boolean, float, qd3.b, java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }
}
