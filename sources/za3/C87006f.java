package za3;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cd3.C7991e;
import cd3.C7992f;
import cd3.C7994h;
import cd3.C7995i;
import cd3.SheetPadding;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nb3.C53930f;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSFullSheet.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001aC\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aK\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aM\u0010\u0012\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0014\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001c\u0010\u0018\u001a'\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001d\u0010\u001b\u001a%\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a%\u0010!\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b!\u0010 ¨\u0006\""}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lnd3/t;", "navigationIcon", "Lkotlin/Function0;", "", "onDismissRequest", "Lcd3/d;", "style", "", "overlay", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lnd3/t;Lkotlin/jvm/functions/Function0;Lcd3/d;ZLandroidx/compose/runtime/a;II)V", "insetPaddingEnabled", "b", "(Landroidx/compose/ui/Modifier;Lnd3/t;Lkotlin/jvm/functions/Function0;Lcd3/d;ZZLandroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/window/f;", "dialogProperties", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcd3/d;ZLandroidx/compose/ui/Modifier;Lnd3/t;Landroidx/compose/ui/window/f;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "e", "(Lcd3/d;ZLnd3/t;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lcd3/d$e;", "i", "(Lnd3/t;Lcd3/d$e;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lcd3/d$f;", "j", "(Lnd3/t;Lcd3/d$f;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "g", "h", "content", "d", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: za3.f */
/* loaded from: classes7.dex */
public final class C87006f {

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.f$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final a f359500d = new a();

        public a() {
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

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.f$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359501d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f359502e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f359503f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7990d f359504g;

        /* renamed from: h */
        public final /* synthetic */ boolean f359505h;

        /* renamed from: i */
        public final /* synthetic */ int f359506i;

        /* renamed from: j */
        public final /* synthetic */ int f359507j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Modifier modifier, EnumC54971t enumC54971t, Function0<Unit> function0, AbstractC7990d abstractC7990d, boolean z14, int i14, int i15) {
            super(2);
            this.f359501d = modifier;
            this.f359502e = enumC54971t;
            this.f359503f = function0;
            this.f359504g = abstractC7990d;
            this.f359505h = z14;
            this.f359506i = i14;
            this.f359507j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87006f.m273043a(this.f359501d, this.f359502e, this.f359503f, this.f359504g, this.f359505h, interfaceC3048a, C53512x1.m167679a(this.f359506i | 1), this.f359507j);
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.f$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final c f359508d = new c();

        public c() {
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

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.f$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359509d;

        /* renamed from: e */
        public final /* synthetic */ boolean f359510e;

        /* renamed from: f */
        public final /* synthetic */ EnumC54971t f359511f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f359512g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC7990d abstractC7990d, boolean z14, EnumC54971t enumC54971t, Modifier modifier) {
            super(2);
            this.f359509d = abstractC7990d;
            this.f359510e = z14;
            this.f359511f = enumC54971t;
            this.f359512g = modifier;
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
                C3049b.m12472S(-1842951802, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSFullSheet.<anonymous> (EGDSFullSheet.kt:103)");
            }
            C87006f.m273047e(this.f359509d, this.f359510e, this.f359511f, this.f359512g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.f$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359513d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f359514e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f359515f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7990d f359516g;

        /* renamed from: h */
        public final /* synthetic */ boolean f359517h;

        /* renamed from: i */
        public final /* synthetic */ boolean f359518i;

        /* renamed from: j */
        public final /* synthetic */ int f359519j;

        /* renamed from: k */
        public final /* synthetic */ int f359520k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Modifier modifier, EnumC54971t enumC54971t, Function0<Unit> function0, AbstractC7990d abstractC7990d, boolean z14, boolean z15, int i14, int i15) {
            super(2);
            this.f359513d = modifier;
            this.f359514e = enumC54971t;
            this.f359515f = function0;
            this.f359516g = abstractC7990d;
            this.f359517h = z14;
            this.f359518i = z15;
            this.f359519j = i14;
            this.f359520k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87006f.m273044b(this.f359513d, this.f359514e, this.f359515f, this.f359516g, this.f359517h, this.f359518i, interfaceC3048a, C53512x1.m167679a(this.f359519j | 1), this.f359520k);
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.f$f */
    public static final class f extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final f f359521d = new f();

        public f() {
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

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.f$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359522d;

        /* renamed from: e */
        public final /* synthetic */ boolean f359523e;

        /* renamed from: f */
        public final /* synthetic */ EnumC54971t f359524f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f359525g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AbstractC7990d abstractC7990d, boolean z14, EnumC54971t enumC54971t, Modifier modifier) {
            super(2);
            this.f359522d = abstractC7990d;
            this.f359523e = z14;
            this.f359524f = enumC54971t;
            this.f359525g = modifier;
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
                C3049b.m12472S(1355392620, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSFullSheet.<anonymous> (EGDSFullSheet.kt:144)");
            }
            C87006f.m273047e(this.f359522d, this.f359523e, this.f359524f, this.f359525g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.f$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359526d;

        /* renamed from: e */
        public final /* synthetic */ boolean f359527e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f359528f;

        /* renamed from: g */
        public final /* synthetic */ EnumC54971t f359529g;

        /* renamed from: h */
        public final /* synthetic */ C3632f f359530h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f359531i;

        /* renamed from: j */
        public final /* synthetic */ int f359532j;

        /* renamed from: k */
        public final /* synthetic */ int f359533k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AbstractC7990d abstractC7990d, boolean z14, Modifier modifier, EnumC54971t enumC54971t, C3632f c3632f, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f359526d = abstractC7990d;
            this.f359527e = z14;
            this.f359528f = modifier;
            this.f359529g = enumC54971t;
            this.f359530h = c3632f;
            this.f359531i = function0;
            this.f359532j = i14;
            this.f359533k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87006f.m273045c(this.f359526d, this.f359527e, this.f359528f, this.f359529g, this.f359530h, this.f359531i, interfaceC3048a, C53512x1.m167679a(this.f359532j | 1), this.f359533k);
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.f$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359534d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359535e;

        /* compiled from: EGDSFullSheet.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: za3.f$i$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359536d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f359536d = function2;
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
                    C3049b.m12472S(-1492603654, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EmptyFullSheet.<anonymous>.<anonymous> (EGDSFullSheet.kt:356)");
                }
                this.f359536d.invoke(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f359534d = modifier;
            this.f359535e = function2;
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
                C3049b.m12472S(772969050, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EmptyFullSheet.<anonymous> (EGDSFullSheet.kt:353)");
            }
            C7992f.m32963c(this.f359534d, C76975c.m241308e(-1492603654, true, new a(this.f359535e), interfaceC3048a, 54), interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.f$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359537d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359538e;

        /* renamed from: f */
        public final /* synthetic */ int f359539f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f359537d = modifier;
            this.f359538e = function2;
            this.f359539f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87006f.m273046d(this.f359537d, this.f359538e, interfaceC3048a, C53512x1.m167679a(this.f359539f | 1));
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.f$k */
    public static final class k extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359540d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(AbstractC7990d abstractC7990d) {
            super(1);
            this.f359540d = abstractC7990d;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53930f.f216220a.m168951a(semantics, this.f359540d);
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.f$l */
    public static final class l extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359541d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(AbstractC7990d abstractC7990d) {
            super(1);
            this.f359541d = abstractC7990d;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53930f.f216220a.m168951a(semantics, this.f359541d);
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.f$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359542d;

        /* renamed from: e */
        public final /* synthetic */ boolean f359543e;

        /* renamed from: f */
        public final /* synthetic */ EnumC54971t f359544f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f359545g;

        /* renamed from: h */
        public final /* synthetic */ int f359546h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(AbstractC7990d abstractC7990d, boolean z14, EnumC54971t enumC54971t, Modifier modifier, int i14) {
            super(2);
            this.f359542d = abstractC7990d;
            this.f359543e = z14;
            this.f359544f = enumC54971t;
            this.f359545g = modifier;
            this.f359546h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87006f.m273047e(this.f359542d, this.f359543e, this.f359544f, this.f359545g, interfaceC3048a, C53512x1.m167679a(this.f359546h | 1));
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.f$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359547d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359548e;

        /* compiled from: EGDSFullSheet.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: za3.f$n$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359549d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f359549d = function2;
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
                    C3049b.m12472S(-625659386, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.OverlayEmptyFullSheet.<anonymous>.<anonymous> (EGDSFullSheet.kt:373)");
                }
                this.f359549d.invoke(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f359547d = modifier;
            this.f359548e = function2;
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
                C3049b.m12472S(1763737766, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.OverlayEmptyFullSheet.<anonymous> (EGDSFullSheet.kt:370)");
            }
            C7992f.m32963c(this.f359547d, C76975c.m241308e(-625659386, true, new a(this.f359548e), interfaceC3048a, 54), interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.f$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359550d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359551e;

        /* renamed from: f */
        public final /* synthetic */ int f359552f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f359550d = modifier;
            this.f359551e = function2;
            this.f359552f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87006f.m273048f(this.f359550d, this.f359551e, interfaceC3048a, C53512x1.m167679a(this.f359552f | 1));
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.f$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d.e f359553d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f359554e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f359555f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(AbstractC7990d.e eVar, EnumC54971t enumC54971t, Modifier modifier) {
            super(2);
            this.f359553d = eVar;
            this.f359554e = enumC54971t;
            this.f359555f = modifier;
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
                C3049b.m12472S(1928648254, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.OverlayToolbarFullSheet.<anonymous> (EGDSFullSheet.kt:295)");
            }
            String toolbarTitle = this.f359553d.getToolbarTitle();
            InterfaceC2006f1 interfaceC2006f1M32981a = C7994h.m32981a(C7995i.m32984c(this.f359553d, interfaceC3048a, 8));
            Function0<Unit> function0M32937j = this.f359553d.m32937j();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "FullSheetContent");
            String navigationButtonContentDescription = this.f359553d.getNavigationButtonContentDescription();
            String toolbarSubtitle = this.f359553d.getToolbarSubtitle();
            Float toolbarRating = this.f359553d.getToolbarRating();
            String navigationTitle = this.f359553d.getNavigationTitle();
            boolean navigationItemEnabled = this.f359553d.getNavigationItemEnabled();
            String navigationOnClickLabel = this.f359553d.getNavigationOnClickLabel();
            Function2<InterfaceC3048a, Integer, Unit> function2M32925b = this.f359553d.m32925b();
            C7992f.m32968h(toolbarTitle, this.f359554e, interfaceC2006f1M32981a, this.f359555f, modifierM15206a, navigationButtonContentDescription, toolbarSubtitle, toolbarRating, navigationTitle, navigationItemEnabled, navigationOnClickLabel, this.f359553d.m32930c(), function0M32937j, this.f359553d.m32931d(), function2M32925b, interfaceC3048a, 24576, 64, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.f$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC54971t f359556d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC7990d.e f359557e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f359558f;

        /* renamed from: g */
        public final /* synthetic */ int f359559g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(EnumC54971t enumC54971t, AbstractC7990d.e eVar, Modifier modifier, int i14) {
            super(2);
            this.f359556d = enumC54971t;
            this.f359557e = eVar;
            this.f359558f = modifier;
            this.f359559g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87006f.m273049g(this.f359556d, this.f359557e, this.f359558f, interfaceC3048a, C53512x1.m167679a(this.f359559g | 1));
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.f$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d.f f359560d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f359561e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f359562f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(AbstractC7990d.f fVar, EnumC54971t enumC54971t, Modifier modifier) {
            super(2);
            this.f359560d = fVar;
            this.f359561e = enumC54971t;
            this.f359562f = modifier;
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
                C3049b.m12472S(343634074, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.OverlayToolbarFullSheet.<anonymous> (EGDSFullSheet.kt:325)");
            }
            String toolbarTitle = this.f359560d.getToolbarTitle();
            InterfaceC2006f1 interfaceC2006f1M32981a = C7994h.m32981a(C7995i.m32984c(this.f359560d, interfaceC3048a, 8));
            Function0<Unit> function0M32948j = this.f359560d.m32948j();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "FullSheetContent");
            String navigationIconContentDescription = this.f359560d.getNavigationIconContentDescription();
            String toolbarSubtitle = this.f359560d.getToolbarSubtitle();
            Float toolbarRating = this.f359560d.getToolbarRating();
            boolean navigationItemEnabled = this.f359560d.getNavigationItemEnabled();
            String navigationOnClickLabel = this.f359560d.getNavigationOnClickLabel();
            Function2<InterfaceC3048a, Integer, Unit> function2M32925b = this.f359560d.m32925b();
            C7992f.m32969i(toolbarTitle, this.f359561e, interfaceC2006f1M32981a, this.f359562f, modifierM15206a, navigationIconContentDescription, toolbarSubtitle, toolbarRating, navigationItemEnabled, navigationOnClickLabel, false, 0.0f, null, this.f359560d.m32941c(), function0M32948j, this.f359560d.m32943e(), function2M32925b, interfaceC3048a, 24576, 4096, 7168);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.f$s */
    public static final class s extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC54971t f359563d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC7990d.f f359564e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f359565f;

        /* renamed from: g */
        public final /* synthetic */ int f359566g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(EnumC54971t enumC54971t, AbstractC7990d.f fVar, Modifier modifier, int i14) {
            super(2);
            this.f359563d = enumC54971t;
            this.f359564e = fVar;
            this.f359565f = modifier;
            this.f359566g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87006f.m273050h(this.f359563d, this.f359564e, this.f359565f, interfaceC3048a, C53512x1.m167679a(this.f359566g | 1));
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.f$t */
    public static final class t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d.e f359567d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f359568e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f359569f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(AbstractC7990d.e eVar, EnumC54971t enumC54971t, Modifier modifier) {
            super(2);
            this.f359567d = eVar;
            this.f359568e = enumC54971t;
            this.f359569f = modifier;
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
                C3049b.m12472S(-1132237070, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.ToolbarFullSheet.<anonymous> (EGDSFullSheet.kt:228)");
            }
            String toolbarTitle = this.f359567d.getToolbarTitle();
            InterfaceC2006f1 interfaceC2006f1M32981a = C7994h.m32981a(C7995i.m32984c(this.f359567d, interfaceC3048a, 8));
            Function0<Unit> function0M32937j = this.f359567d.m32937j();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "FullSheetContent");
            String navigationButtonContentDescription = this.f359567d.getNavigationButtonContentDescription();
            String toolbarSubtitle = this.f359567d.getToolbarSubtitle();
            Float toolbarRating = this.f359567d.getToolbarRating();
            String navigationTitle = this.f359567d.getNavigationTitle();
            boolean navigationItemEnabled = this.f359567d.getNavigationItemEnabled();
            String navigationOnClickLabel = this.f359567d.getNavigationOnClickLabel();
            Function2<InterfaceC3048a, Integer, Unit> function2M32925b = this.f359567d.m32925b();
            C7992f.m32966f(toolbarTitle, this.f359568e, interfaceC2006f1M32981a, this.f359569f, modifierM15206a, navigationButtonContentDescription, toolbarSubtitle, toolbarRating, navigationTitle, navigationItemEnabled, navigationOnClickLabel, this.f359567d.m32930c(), function0M32937j, this.f359567d.m32931d(), function2M32925b, interfaceC3048a, 24576, 64, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.f$u */
    public static final class u extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC54971t f359570d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC7990d.e f359571e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f359572f;

        /* renamed from: g */
        public final /* synthetic */ int f359573g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(EnumC54971t enumC54971t, AbstractC7990d.e eVar, Modifier modifier, int i14) {
            super(2);
            this.f359570d = enumC54971t;
            this.f359571e = eVar;
            this.f359572f = modifier;
            this.f359573g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87006f.m273051i(this.f359570d, this.f359571e, this.f359572f, interfaceC3048a, C53512x1.m167679a(this.f359573g | 1));
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: za3.f$v */
    public static final class v extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d.f f359574d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f359575e;

        /* renamed from: f */
        public final /* synthetic */ EnumC54971t f359576f;

        /* compiled from: EGDSFullSheet.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: za3.f$v$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC7990d.f f359577d;

            /* renamed from: e */
            public final /* synthetic */ Modifier f359578e;

            /* renamed from: f */
            public final /* synthetic */ EnumC54971t f359579f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC7990d.f fVar, Modifier modifier, EnumC54971t enumC54971t) {
                super(2);
                this.f359577d = fVar;
                this.f359578e = modifier;
                this.f359579f = enumC54971t;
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
                    C3049b.m12472S(1125179662, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.ToolbarFullSheet.<anonymous>.<anonymous> (EGDSFullSheet.kt:261)");
                }
                SheetPadding sheetPaddingM32984c = C7995i.m32984c(this.f359577d, interfaceC3048a, 8);
                C7992f.m32967g(this.f359577d.getToolbarTitle(), this.f359577d.getToolbarSubtitle(), this.f359577d.getToolbarRating(), C7994h.m32981a(sheetPaddingM32984c), this.f359578e, C3519q2.m15206a(Modifier.INSTANCE, "FullSheetContent"), this.f359579f, this.f359577d.getNavigationIconContentDescription(), this.f359577d.getNavigationItemEnabled(), this.f359577d.getNavigationOnClickLabel(), this.f359577d.getViewHeadingTransitionEnabled(), C42759h.m134762p(this.f359577d.getContentAboveViewHeadingHeight() + sheetPaddingM32984c.getTop()), this.f359577d.getPaddingAboveViewHeading(), this.f359577d.m32941c(), this.f359577d.m32948j(), this.f359577d.m32943e(), this.f359577d.m32925b(), interfaceC3048a, 196608, 4096, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(AbstractC7990d.f fVar, Modifier modifier, EnumC54971t enumC54971t) {
            super(2);
            this.f359574d = fVar;
            this.f359575e = modifier;
            this.f359576f = enumC54971t;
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
                C3049b.m12472S(885435470, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.ToolbarFullSheet.<anonymous> (EGDSFullSheet.kt:258)");
            }
            C53482q.m167585a(C21585p.m63426g().m167645d(Color.m13116j(((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getSurface())), C76975c.m241308e(1125179662, true, new a(this.f359574d, this.f359575e, this.f359576f), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.f$w */
    public static final class w extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC54971t f359580d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC7990d.f f359581e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f359582f;

        /* renamed from: g */
        public final /* synthetic */ int f359583g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(EnumC54971t enumC54971t, AbstractC7990d.f fVar, Modifier modifier, int i14) {
            super(2);
            this.f359580d = enumC54971t;
            this.f359581e = fVar;
            this.f359582f = modifier;
            this.f359583g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87006f.m273052j(this.f359580d, this.f359581e, this.f359582f, interfaceC3048a, C53512x1.m167679a(this.f359583g | 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273043a(androidx.compose.p019ui.Modifier r12, nd3.EnumC54971t r13, kotlin.jvm.functions.Function0<kotlin.Unit> r14, @org.jetbrains.annotations.NotNull cd3.AbstractC7990d r15, boolean r16, androidx.compose.runtime.InterfaceC3048a r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87006f.m273043a(androidx.compose.ui.Modifier, nd3.t, kotlin.jvm.functions.Function0, cd3.d, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273044b(androidx.compose.p019ui.Modifier r14, nd3.EnumC54971t r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16, @org.jetbrains.annotations.NotNull cd3.AbstractC7990d r17, boolean r18, boolean r19, androidx.compose.runtime.InterfaceC3048a r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87006f.m273044b(androidx.compose.ui.Modifier, nd3.t, kotlin.jvm.functions.Function0, cd3.d, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273045c(@org.jetbrains.annotations.NotNull cd3.AbstractC7990d r20, boolean r21, androidx.compose.p019ui.Modifier r22, nd3.EnumC54971t r23, androidx.compose.p019ui.window.C3632f r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87006f.m273045c(cd3.d, boolean, androidx.compose.ui.Modifier, nd3.t, androidx.compose.ui.window.f, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final void m273046d(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1655460842);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1655460842, i15, -1, "com.expediagroup.egds.components.core.composables.sheet.EmptyFullSheet (EGDSFullSheet.kt:348)");
            }
            C2774l3.m10993a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, C7991e.f41064a.m32959f(interfaceC3048aMo12172C, 6), 0L, null, 0.0f, C76975c.m241308e(772969050, true, new i(modifier, function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 58);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(modifier, function2, i14));
        }
    }

    /* renamed from: e */
    public static final void m273047e(AbstractC7990d abstractC7990d, boolean z14, EnumC54971t enumC54971t, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1744029560);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC7990d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC54971t) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1744029560, i15, -1, "com.expediagroup.egds.components.core.composables.sheet.FullSheetContent (EGDSFullSheet.kt:154)");
            }
            if (abstractC7990d instanceof AbstractC7990d.e) {
                interfaceC3048aMo12172C.mo12271u(-2008031270);
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(-2008013135);
                    m273049g(enumC54971t, (AbstractC7990d.e) abstractC7990d, C3519q2.m15206a(modifier, "EGDSFullSheet"), interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 64);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-2007766344);
                    m273051i(enumC54971t, (AbstractC7990d.e) abstractC7990d, C3519q2.m15206a(modifier, "EGDSFullSheet"), interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 64);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC7990d instanceof AbstractC7990d.f) {
                interfaceC3048aMo12172C.mo12271u(-2007472774);
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(-2007454639);
                    m273050h(enumC54971t, (AbstractC7990d.f) abstractC7990d, C3519q2.m15206a(modifier, "EGDSFullSheet"), interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 64);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-2007207848);
                    m273052j(enumC54971t, (AbstractC7990d.f) abstractC7990d, C3519q2.m15206a(modifier, "EGDSFullSheet"), interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 64);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC7990d instanceof AbstractC7990d.c) {
                interfaceC3048aMo12172C.mo12271u(-2006907086);
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(-2006894531);
                    int i16 = i15 & 14;
                    Modifier modifierM7347j = C1998d1.m7347j(modifier, C7994h.m32981a(C7995i.m32984c(abstractC7990d, interfaceC3048aMo12172C, i16)));
                    interfaceC3048aMo12172C.mo12271u(-1865847768);
                    boolean z15 = i16 == 4;
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new k(abstractC7990d);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m273048f(C3519q2.m15206a(C77028m.m241498f(modifierM7347j, false, (Function1) objMo12199O, 1, null), "EGDSFullSheet"), abstractC7990d.m32925b(), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-2006469180);
                    int i17 = i15 & 14;
                    Modifier modifierM7347j2 = C1998d1.m7347j(modifier, C7994h.m32981a(C7995i.m32984c(abstractC7990d, interfaceC3048aMo12172C, i17)));
                    interfaceC3048aMo12172C.mo12271u(-1865834264);
                    boolean z16 = i17 == 4;
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new l(abstractC7990d);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m273046d(C3519q2.m15206a(C77028m.m241498f(modifierM7347j2, false, (Function1) objMo12199O2, 1, null), "EGDSFullSheet"), abstractC7990d.m32925b(), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-2006039365);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m(abstractC7990d, z14, enumC54971t, modifier, i14));
        }
    }

    /* renamed from: f */
    public static final void m273048f(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-981582998);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-981582998, i15, -1, "com.expediagroup.egds.components.core.composables.sheet.OverlayEmptyFullSheet (EGDSFullSheet.kt:365)");
            }
            C2774l3.m10993a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, C7991e.f41064a.m32959f(interfaceC3048aMo12172C, 6), 0L, null, 0.0f, C76975c.m241308e(1763737766, true, new n(modifier, function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 58);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new o(modifier, function2, i14));
        }
    }

    /* renamed from: g */
    public static final void m273049g(EnumC54971t enumC54971t, AbstractC7990d.e eVar, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1387338750);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1387338750, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.OverlayToolbarFullSheet (EGDSFullSheet.kt:290)");
        }
        C2774l3.m10993a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, C7991e.f41064a.m32957d(interfaceC3048aMo12172C, 6), 0L, null, 0.0f, C76975c.m241308e(1928648254, true, new p(eVar, enumC54971t, modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 58);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new q(enumC54971t, eVar, modifier, i14));
        }
    }

    /* renamed from: h */
    public static final void m273050h(EnumC54971t enumC54971t, AbstractC7990d.f fVar, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(545856862);
        if (C3049b.m12463J()) {
            C3049b.m12472S(545856862, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.OverlayToolbarFullSheet (EGDSFullSheet.kt:320)");
        }
        C2774l3.m10993a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, C7991e.f41064a.m32957d(interfaceC3048aMo12172C, 6), 0L, null, 0.0f, C76975c.m241308e(343634074, true, new r(fVar, enumC54971t, modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 58);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new s(enumC54971t, fVar, modifier, i14));
        }
    }

    /* renamed from: i */
    public static final void m273051i(EnumC54971t enumC54971t, AbstractC7990d.e eVar, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1364224594);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1364224594, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.ToolbarFullSheet (EGDSFullSheet.kt:223)");
        }
        C2774l3.m10993a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, C7991e.f41064a.m32959f(interfaceC3048aMo12172C, 6), 0L, null, 0.0f, C76975c.m241308e(-1132237070, true, new t(eVar, enumC54971t, modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 58);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new u(enumC54971t, eVar, modifier, i14));
        }
    }

    /* renamed from: j */
    public static final void m273052j(EnumC54971t enumC54971t, AbstractC7990d.f fVar, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1283724298);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1283724298, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.ToolbarFullSheet (EGDSFullSheet.kt:253)");
        }
        C2774l3.m10993a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, C7991e.f41064a.m32959f(interfaceC3048aMo12172C, 6), 0L, null, 0.0f, C76975c.m241308e(885435470, true, new v(fVar, modifier, enumC54971t), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 58);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new w(enumC54971t, fVar, modifier, i14));
        }
    }
}
