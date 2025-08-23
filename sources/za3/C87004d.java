package za3;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cd3.C7992f;
import cd3.C7994h;
import cd3.C7995i;
import cd3.SheetPadding;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import db3.C21585p;
import du3.C23268a;
import fb3.C26725a;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nb3.C53930f;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aY\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a<\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a/\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aG\u0010 \u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b \u0010!\u001aI\u0010#\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\"2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b#\u0010$\u001a!\u0010&\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020%2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b&\u0010'\u001a!\u0010)\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020(2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b)\u0010*\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006+"}, m122960d2 = {"Lcd3/d;", "style", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material/f2;", "state", "", "modal", "Lkotlin/Function0;", "", "otherContent", "d", "(Lcd3/d;Landroidx/compose/ui/Modifier;Landroidx/compose/material/f2;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "isThemeBase", "hasGradient", "e", "(Lcd3/d;Landroidx/compose/ui/Modifier;Landroidx/compose/material/f2;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "fitMidScreen", "Ll2/h;", "sheetPeekHeight", "closeSheet", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcd3/d;ZFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lcd3/d$c;", "sheetContent", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lcd3/d$c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lcd3/g;", "contentPadding", "onCloseClick", "", "closeButtonContentDescription", "b", "(Lcd3/g;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/f1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/layout/f1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lcd3/d$e;", "g", "(Lcd3/d$e;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lcd3/d$f;", "h", "(Lcd3/d$f;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: za3.d */
/* loaded from: classes7.dex */
public final class C87004d {

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.d$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359342d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7990d abstractC7990d) {
            super(1);
            this.f359342d = abstractC7990d;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "bottomSheetContent");
            C53930f.f216220a.m168951a(semantics, this.f359342d);
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.d$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f359343d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC7990d f359344e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, AbstractC7990d abstractC7990d) {
            super(0);
            this.f359343d = function0;
            this.f359344e = abstractC7990d;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f359343d.invoke();
            ((AbstractC7990d.a) this.f359344e).m32927d().invoke();
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.d$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359345d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC7990d abstractC7990d) {
            super(1);
            this.f359345d = abstractC7990d;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53930f.f216220a.m168951a(semantics, this.f359345d);
            C77035t.m241666u0(semantics, "bottomSheetContent");
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.d$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359346d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC7990d abstractC7990d) {
            super(1);
            this.f359346d = abstractC7990d;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53930f.f216220a.m168951a(semantics, this.f359346d);
            C77035t.m241666u0(semantics, "bottomSheetContent");
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.d$e */
    public static final class e extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f359347d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC7990d f359348e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0<Unit> function0, AbstractC7990d abstractC7990d) {
            super(0);
            this.f359347d = function0;
            this.f359348e = abstractC7990d;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f359347d.invoke();
            ((AbstractC7990d.b) this.f359348e).m32929d().invoke();
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.d$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359349d;

        /* renamed from: e */
        public final /* synthetic */ boolean f359350e;

        /* renamed from: f */
        public final /* synthetic */ float f359351f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f359352g;

        /* renamed from: h */
        public final /* synthetic */ int f359353h;

        /* renamed from: i */
        public final /* synthetic */ int f359354i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC7990d abstractC7990d, boolean z14, float f14, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f359349d = abstractC7990d;
            this.f359350e = z14;
            this.f359351f = f14;
            this.f359352g = function0;
            this.f359353h = i14;
            this.f359354i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87004d.m273020a(this.f359349d, this.f359350e, this.f359351f, this.f359352g, interfaceC3048a, C53512x1.m167679a(this.f359353h | 1), this.f359354i);
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.d$g */
    public static final class g extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f359355d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0<Unit> function0) {
            super(0);
            this.f359355d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f359355d.invoke();
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.d$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SheetPadding f359356d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f359357e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f359358f;

        /* renamed from: g */
        public final /* synthetic */ String f359359g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359360h;

        /* renamed from: i */
        public final /* synthetic */ int f359361i;

        /* renamed from: j */
        public final /* synthetic */ int f359362j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(SheetPadding sheetPadding, Function0<Unit> function0, Modifier modifier, String str, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f359356d = sheetPadding;
            this.f359357e = function0;
            this.f359358f = modifier;
            this.f359359g = str;
            this.f359360h = function2;
            this.f359361i = i14;
            this.f359362j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87004d.m273021b(this.f359356d, this.f359357e, this.f359358f, this.f359359g, this.f359360h, interfaceC3048a, C53512x1.m167679a(this.f359361i | 1), this.f359362j);
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.d$i */
    public static final class i extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final i f359363d = new i();

        public i() {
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

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.d$j */
    public static final class j extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f359364d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Function0<Unit> function0) {
            super(0);
            this.f359364d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f359364d.invoke();
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.d$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2006f1 f359365d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f359366e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f359367f;

        /* renamed from: g */
        public final /* synthetic */ String f359368g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359369h;

        /* renamed from: i */
        public final /* synthetic */ int f359370i;

        /* renamed from: j */
        public final /* synthetic */ int f359371j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(InterfaceC2006f1 interfaceC2006f1, Modifier modifier, Function0<Unit> function0, String str, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f359365d = interfaceC2006f1;
            this.f359366e = modifier;
            this.f359367f = function0;
            this.f359368g = str;
            this.f359369h = function2;
            this.f359370i = i14;
            this.f359371j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87004d.m273022c(this.f359365d, this.f359366e, this.f359367f, this.f359368g, this.f359369h, interfaceC3048a, C53512x1.m167679a(this.f359370i | 1), this.f359371j);
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.d$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359372d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f359373e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f359374f;

        /* renamed from: g */
        public final /* synthetic */ boolean f359375g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359376h;

        /* renamed from: i */
        public final /* synthetic */ int f359377i;

        /* renamed from: j */
        public final /* synthetic */ int f359378j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(AbstractC7990d abstractC7990d, Modifier modifier, C2738f2 c2738f2, boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f359372d = abstractC7990d;
            this.f359373e = modifier;
            this.f359374f = c2738f2;
            this.f359375g = z14;
            this.f359376h = function2;
            this.f359377i = i14;
            this.f359378j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87004d.m273023d(this.f359372d, this.f359373e, this.f359374f, this.f359375g, this.f359376h, interfaceC3048a, C53512x1.m167679a(this.f359377i | 1), this.f359378j);
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/q;", "", "invoke", "(Landroidx/compose/foundation/layout/q;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.d$m */
    public static final class m extends Lambda implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f359379d;

        /* renamed from: e */
        public final /* synthetic */ boolean f359380e;

        /* renamed from: f */
        public final /* synthetic */ long f359381f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7990d f359382g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f359383h;

        /* renamed from: i */
        public final /* synthetic */ C2738f2 f359384i;

        /* compiled from: EGDSBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: za3.d$m$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ long f359385d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC7990d f359386e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84103o0 f359387f;

            /* renamed from: g */
            public final /* synthetic */ C2738f2 f359388g;

            /* compiled from: EGDSBottomSheet.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: za3.d$m$a$a, reason: collision with other inner class name */
            public static final class C90361a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ AbstractC7990d f359389d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC84103o0 f359390e;

                /* renamed from: f */
                public final /* synthetic */ C2738f2 f359391f;

                /* compiled from: EGDSBottomSheet.kt */
                @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
                /* renamed from: za3.d$m$a$a$a, reason: collision with other inner class name */
                public static final class C90362a extends Lambda implements Function0<Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ InterfaceC84103o0 f359392d;

                    /* renamed from: e */
                    public final /* synthetic */ C2738f2 f359393e;

                    /* compiled from: EGDSBottomSheet.kt */
                    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
                    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.sheet.EGDSBottomSheetKt$EGDSBottomSheet$2$1$1$1$1", m123675f = "EGDSBottomSheet.kt", m123676l = {163}, m123677m = "invokeSuspend")
                    /* renamed from: za3.d$m$a$a$a$a, reason: collision with other inner class name */
                    public static final class C90363a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                        /* renamed from: d */
                        public int f359394d;

                        /* renamed from: e */
                        public final /* synthetic */ C2738f2 f359395e;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C90363a(C2738f2 c2738f2, Continuation<? super C90363a> continuation) {
                            super(2, continuation);
                            this.f359395e = c2738f2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                            return new C90363a(this.f359395e, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(@NotNull Object obj) {
                            Object objM68194g = C23268a.m68194g();
                            int i14 = this.f359394d;
                            if (i14 == 0) {
                                ResultKt.m122984b(obj);
                                C2738f2 c2738f2 = this.f359395e;
                                this.f359394d = 1;
                                if (c2738f2.m10810j(this) == objM68194g) {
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
                        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                            return ((C90363a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C90362a(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
                        super(0);
                        this.f359392d = interfaceC84103o0;
                        this.f359393e = c2738f2;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        C84086k.m264625d(this.f359392d, null, null, new C90363a(this.f359393e, null), 3, null);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90361a(AbstractC7990d abstractC7990d, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
                    super(2);
                    this.f359389d = abstractC7990d;
                    this.f359390e = interfaceC84103o0;
                    this.f359391f = c2738f2;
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
                        C3049b.m12472S(-910518661, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSBottomSheet.<anonymous>.<anonymous>.<anonymous> (EGDSBottomSheet.kt:160)");
                    }
                    C87004d.m273020a(this.f359389d, false, 0.0f, new C90362a(this.f359390e, this.f359391f), interfaceC3048a, 0, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j14, AbstractC7990d abstractC7990d, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
                super(2);
                this.f359385d = j14;
                this.f359386e = abstractC7990d;
                this.f359387f = interfaceC84103o0;
                this.f359388g = c2738f2;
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
                    C3049b.m12472S(-647806533, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSBottomSheet.<anonymous>.<anonymous> (EGDSBottomSheet.kt:159)");
                }
                C53482q.m167585a(C21585p.m63426g().m167645d(Color.m13116j(this.f359385d)), C76975c.m241308e(-910518661, true, new C90361a(this.f359386e, this.f359387f, this.f359388g), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(long j14, boolean z14, long j15, AbstractC7990d abstractC7990d, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
            super(3);
            this.f359379d = j14;
            this.f359380e = z14;
            this.f359381f = j15;
            this.f359382g = abstractC7990d;
            this.f359383h = interfaceC84103o0;
            this.f359384i = c2738f2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2039q ModalBottomSheetLayout, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(ModalBottomSheetLayout, "$this$ModalBottomSheetLayout");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(320872947, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSBottomSheet.<anonymous> (EGDSBottomSheet.kt:158)");
            }
            C26725a.m79243a(this.f359379d, null, this.f359380e, C76975c.m241308e(-647806533, true, new a(this.f359381f, this.f359382g, this.f359383h, this.f359384i), interfaceC3048a, 54), interfaceC3048a, 3072, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.d$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359396d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f359397e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f359398f;

        /* renamed from: g */
        public final /* synthetic */ boolean f359399g;

        /* renamed from: h */
        public final /* synthetic */ boolean f359400h;

        /* renamed from: i */
        public final /* synthetic */ boolean f359401i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359402j;

        /* renamed from: k */
        public final /* synthetic */ int f359403k;

        /* renamed from: l */
        public final /* synthetic */ int f359404l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(AbstractC7990d abstractC7990d, Modifier modifier, C2738f2 c2738f2, boolean z14, boolean z15, boolean z16, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f359396d = abstractC7990d;
            this.f359397e = modifier;
            this.f359398f = c2738f2;
            this.f359399g = z14;
            this.f359400h = z15;
            this.f359401i = z16;
            this.f359402j = function2;
            this.f359403k = i14;
            this.f359404l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87004d.m273024e(this.f359396d, this.f359397e, this.f359398f, this.f359399g, this.f359400h, this.f359401i, this.f359402j, interfaceC3048a, C53512x1.m167679a(this.f359403k | 1), this.f359404l);
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.d$o */
    public static final class o extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d.c f359405d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(AbstractC7990d.c cVar) {
            super(1);
            this.f359405d = cVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53930f.f216220a.m168951a(semantics, this.f359405d);
            C77035t.m241666u0(semantics, "bottomSheetContent");
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.d$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359406d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC7990d.c f359407e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359408f;

        /* renamed from: g */
        public final /* synthetic */ int f359409g;

        /* renamed from: h */
        public final /* synthetic */ int f359410h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(Modifier modifier, AbstractC7990d.c cVar, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f359406d = modifier;
            this.f359407e = cVar;
            this.f359408f = function2;
            this.f359409g = i14;
            this.f359410h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87004d.m273025f(this.f359406d, this.f359407e, this.f359408f, interfaceC3048a, C53512x1.m167679a(this.f359409g | 1), this.f359410h);
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.d$q */
    public static final class q extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d.e f359411d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(AbstractC7990d.e eVar) {
            super(1);
            this.f359411d = eVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53930f.f216220a.m168951a(semantics, this.f359411d);
            C77035t.m241666u0(semantics, "bottomSheetContent");
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.d$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d.e f359412d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f359413e;

        /* renamed from: f */
        public final /* synthetic */ int f359414f;

        /* renamed from: g */
        public final /* synthetic */ int f359415g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(AbstractC7990d.e eVar, Modifier modifier, int i14, int i15) {
            super(2);
            this.f359412d = eVar;
            this.f359413e = modifier;
            this.f359414f = i14;
            this.f359415g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87004d.m273026g(this.f359412d, this.f359413e, interfaceC3048a, C53512x1.m167679a(this.f359414f | 1), this.f359415g);
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.d$s */
    public static final class s extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d.f f359416d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(AbstractC7990d.f fVar) {
            super(1);
            this.f359416d = fVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53930f.f216220a.m168951a(semantics, this.f359416d);
            C77035t.m241666u0(semantics, "bottomSheetContent");
        }
    }

    /* compiled from: EGDSBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.d$t */
    public static final class t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d.f f359417d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f359418e;

        /* renamed from: f */
        public final /* synthetic */ int f359419f;

        /* renamed from: g */
        public final /* synthetic */ int f359420g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(AbstractC7990d.f fVar, Modifier modifier, int i14, int i15) {
            super(2);
            this.f359417d = fVar;
            this.f359418e = modifier;
            this.f359419f = i14;
            this.f359420g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87004d.m273027h(this.f359417d, this.f359418e, interfaceC3048a, C53512x1.m167679a(this.f359419f | 1), this.f359420g);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0114  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273020a(cd3.AbstractC7990d r17, boolean r18, float r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87004d.m273020a(cd3.d, boolean, float, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273021b(cd3.SheetPadding r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, androidx.compose.p019ui.Modifier r18, java.lang.String r19, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87004d.m273021b(cd3.g, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273022c(androidx.compose.foundation.layout.InterfaceC2006f1 r16, androidx.compose.p019ui.Modifier r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, java.lang.String r19, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87004d.m273022c(androidx.compose.foundation.layout.f1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273023d(@org.jetbrains.annotations.NotNull cd3.AbstractC7990d r16, androidx.compose.p019ui.Modifier r17, androidx.compose.material.C2738f2 r18, boolean r19, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87004d.m273023d(cd3.d, androidx.compose.ui.Modifier, androidx.compose.material.f2, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0116  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273024e(@org.jetbrains.annotations.NotNull cd3.AbstractC7990d r27, androidx.compose.p019ui.Modifier r28, androidx.compose.material.C2738f2 r29, boolean r30, boolean r31, boolean r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87004d.m273024e(cd3.d, androidx.compose.ui.Modifier, androidx.compose.material.f2, boolean, boolean, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final void m273025f(Modifier modifier, @NotNull AbstractC7990d.c style, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> sheetContent, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(sheetContent, "sheetContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-835959051);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(style) ? 32 : 16;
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
            if (C3049b.m12463J()) {
                C3049b.m12472S(-835959051, i16, -1, "com.expediagroup.egds.components.core.composables.sheet.EmptyBottomSheet (EGDSBottomSheet.kt:319)");
            }
            int i18 = i16 >> 3;
            Modifier modifierM7347j = C1998d1.m7347j(modifier, C7994h.m32981a(C7995i.m32984c(style, interfaceC3048aMo12172C, i18 & 14)));
            interfaceC3048aMo12172C.mo12271u(-988237912);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new o(style);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C7992f.m32963c(C77028m.m241498f(modifierM7347j, false, (Function1) objMo12199O, 1, null), sheetContent, interfaceC3048aMo12172C, i18 & 112, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new p(modifier2, style, sheetContent, i14, i15));
        }
    }

    /* renamed from: g */
    public static final void m273026g(AbstractC7990d.e eVar, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-123635165);
        Modifier modifier2 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-123635165, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.ToolbarBottomSheet (EGDSBottomSheet.kt:374)");
        }
        String toolbarTitle = eVar.getToolbarTitle();
        String navigationButtonContentDescription = eVar.getNavigationButtonContentDescription();
        Modifier modifier3 = modifier2;
        C7992f.m32966f(toolbarTitle, eVar.getNavigationIcon(), C7994h.m32981a(C7995i.m32984c(eVar, interfaceC3048aMo12172C, 8)), null, C77028m.m241498f(modifier2, false, new q(eVar), 1, null), navigationButtonContentDescription, eVar.getToolbarSubtitle(), eVar.getToolbarRating(), eVar.getNavigationTitle(), eVar.getNavigationItemEnabled(), eVar.getNavigationOnClickLabel(), eVar.m32930c(), eVar.m32937j(), null, eVar.m32925b(), interfaceC3048aMo12172C, 0, 64, 8200);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new r(eVar, modifier3, i14, i15));
        }
    }

    /* renamed from: h */
    public static final void m273027h(AbstractC7990d.f fVar, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1354461377);
        Modifier modifier2 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1354461377, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.ToolbarBottomSheet (EGDSBottomSheet.kt:396)");
        }
        SheetPadding sheetPaddingM32984c = C7995i.m32984c(fVar, interfaceC3048aMo12172C, 8);
        Modifier modifier3 = modifier2;
        C7992f.m32967g(fVar.getToolbarTitle(), fVar.getToolbarSubtitle(), fVar.getToolbarRating(), C7994h.m32981a(sheetPaddingM32984c), null, C77028m.m241498f(modifier2, false, new s(fVar), 1, null), fVar.getNavigationIcon(), fVar.getNavigationIconContentDescription(), fVar.getNavigationItemEnabled(), fVar.getNavigationOnClickLabel(), fVar.getViewHeadingTransitionEnabled(), C42759h.m134762p(fVar.getContentAboveViewHeadingHeight() + sheetPaddingM32984c.getTop()), fVar.getPaddingAboveViewHeading(), fVar.m32941c(), fVar.m32948j(), null, fVar.m32925b(), interfaceC3048aMo12172C, 0, 4096, 32784);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new t(fVar, modifier3, i14, i15));
        }
    }
}
