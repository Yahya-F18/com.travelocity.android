package za3;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2007f2;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cd3.C7991e;
import cd3.C7992f;
import cd3.C7994h;
import cd3.C7995i;
import cd3.EnumC7989c;
import cd3.SheetPadding;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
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
import kotlin.ranges.C41123b;
import nb3.C53930f;
import nd3.EGDSToolBarActionElement;
import nd3.EGDSToolBarActionItem;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qd3.AbstractC62273b;

/* compiled from: EGDSCenteredSheet.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a;\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aE\u0010\r\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0097\u0001\u0010\u001f\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001a\u001a\u00020\u00122\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a¬\u0001\u0010(\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010!\u001a\u00020\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020%2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020'0\u001b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a'\u0010*\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010,\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b,\u0010-\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006."}, m122960d2 = {"Lcd3/d;", "style", "Landroidx/compose/ui/Modifier;", "modifier", "", "dismissOnGesture", "Lkotlin/Function0;", "", "onDismissRequest", "b", "(Lcd3/d;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lcd3/c;", "sheetSize", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcd3/d;Landroidx/compose/ui/Modifier;ZLcd3/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lcd3/g;", "contentPadding", "onCloseClick", "", "toolbarTitle", "toolbarSubtitle", "", "toolbarRating", "navigationTitle", "navigationItemEnabled", "navigationOnClickLabel", "toolbarButtonContentDescription", "", "Lnd3/e;", "actions", "content", "d", "(Landroidx/compose/ui/Modifier;Lcd3/g;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "navigationIconContentDescription", "viewHeadingTransitionEnabled", "Ll2/h;", "contentAboveViewHeadingHeight", "Lqd3/b;", "paddingAboveViewHeading", "Lnd3/a;", "e", "(Landroidx/compose/ui/Modifier;Lcd3/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;ZLjava/lang/String;ZFLqd3/b;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "j", "(Lcd3/c;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: za3.e */
/* loaded from: classes7.dex */
public final class C87005e {

    /* compiled from: EGDSCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.e$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final a f359421d = new a();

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

    /* compiled from: EGDSCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.e$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359422d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f359423e;

        /* renamed from: f */
        public final /* synthetic */ boolean f359424f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f359425g;

        /* renamed from: h */
        public final /* synthetic */ int f359426h;

        /* renamed from: i */
        public final /* synthetic */ int f359427i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC7990d abstractC7990d, Modifier modifier, boolean z14, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f359422d = abstractC7990d;
            this.f359423e = modifier;
            this.f359424f = z14;
            this.f359425g = function0;
            this.f359426h = i14;
            this.f359427i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87005e.m273034b(this.f359422d, this.f359423e, this.f359424f, this.f359425g, interfaceC3048a, C53512x1.m167679a(this.f359426h | 1), this.f359427i);
        }
    }

    /* compiled from: EGDSCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.e$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final c f359428d = new c();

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

    /* compiled from: EGDSCenteredSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.e$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359429d;

        /* renamed from: e */
        public final /* synthetic */ EnumC7989c f359430e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f359431f;

        /* compiled from: EGDSCenteredSheet.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: za3.e$d$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f359432d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC7990d f359433e;

            /* compiled from: EGDSCenteredSheet.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: za3.e$d$a$a, reason: collision with other inner class name */
            public static final class C90364a extends Lambda implements Function1<InterfaceC77038w, Unit> {

                /* renamed from: d */
                public final /* synthetic */ AbstractC7990d f359434d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90364a(AbstractC7990d abstractC7990d) {
                    super(1);
                    this.f359434d = abstractC7990d;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                    invoke2(interfaceC77038w);
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC77038w semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    C53930f.f216220a.m168951a(semantics, this.f359434d);
                    C77035t.m241666u0(semantics, "EGDSCenteredSheet");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Modifier modifier, AbstractC7990d abstractC7990d) {
                super(2);
                this.f359432d = modifier;
                this.f359433e = abstractC7990d;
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
                    C3049b.m12472S(-1465161713, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSCenteredSheet.<anonymous>.<anonymous> (EGDSCenteredSheet.kt:109)");
                }
                Modifier modifier = this.f359432d;
                interfaceC3048a.mo12271u(1875372739);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f359433e);
                AbstractC7990d abstractC7990d = this.f359433e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C90364a(abstractC7990d);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null);
                SheetPadding sheetPaddingM32984c = C7995i.m32984c(this.f359433e, interfaceC3048a, 0);
                Function2<InterfaceC3048a, Integer, Unit> function2M32925b = this.f359433e.m32925b();
                C87005e.m273036d(modifierM241498f, sheetPaddingM32984c, ((AbstractC7990d.e) this.f359433e).m32937j(), ((AbstractC7990d.e) this.f359433e).getToolbarTitle(), ((AbstractC7990d.e) this.f359433e).getToolbarSubtitle(), ((AbstractC7990d.e) this.f359433e).getToolbarRating(), ((AbstractC7990d.e) this.f359433e).getNavigationTitle(), ((AbstractC7990d.e) this.f359433e).getNavigationItemEnabled(), ((AbstractC7990d.e) this.f359433e).getNavigationOnClickLabel(), ((AbstractC7990d.e) this.f359433e).getNavigationButtonContentDescription(), ((AbstractC7990d.e) this.f359433e).m32930c(), function2M32925b, interfaceC3048a, 0, 8, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: EGDSCenteredSheet.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: za3.e$d$b */
        public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f359435d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC7990d f359436e;

            /* renamed from: f */
            public final /* synthetic */ SheetPadding f359437f;

            /* compiled from: EGDSCenteredSheet.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: za3.e$d$b$a */
            public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

                /* renamed from: d */
                public final /* synthetic */ AbstractC7990d f359438d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AbstractC7990d abstractC7990d) {
                    super(1);
                    this.f359438d = abstractC7990d;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                    invoke2(interfaceC77038w);
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC77038w semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    C53930f.f216220a.m168951a(semantics, this.f359438d);
                    C77035t.m241666u0(semantics, "EGDSCenteredSheet");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Modifier modifier, AbstractC7990d abstractC7990d, SheetPadding sheetPadding) {
                super(2);
                this.f359435d = modifier;
                this.f359436e = abstractC7990d;
                this.f359437f = sheetPadding;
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
                    C3049b.m12472S(397937542, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSCenteredSheet.<anonymous>.<anonymous> (EGDSCenteredSheet.kt:137)");
                }
                Modifier modifier = this.f359435d;
                interfaceC3048a.mo12271u(1875419779);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f359436e);
                AbstractC7990d abstractC7990d = this.f359436e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(abstractC7990d);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C87005e.m273037e(C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), this.f359437f, ((AbstractC7990d.f) this.f359436e).getToolbarTitle(), ((AbstractC7990d.f) this.f359436e).getToolbarSubtitle(), ((AbstractC7990d.f) this.f359436e).getToolbarRating(), ((AbstractC7990d.f) this.f359436e).getNavigationIconContentDescription(), ((AbstractC7990d.f) this.f359436e).getNavigationItemEnabled(), ((AbstractC7990d.f) this.f359436e).getNavigationOnClickLabel(), ((AbstractC7990d.f) this.f359436e).getViewHeadingTransitionEnabled(), C42759h.m134762p(((AbstractC7990d.f) this.f359436e).getContentAboveViewHeadingHeight() + this.f359437f.getTop()), ((AbstractC7990d.f) this.f359436e).getPaddingAboveViewHeading(), ((AbstractC7990d.f) this.f359436e).m32941c(), ((AbstractC7990d.f) this.f359436e).m32948j(), this.f359436e.m32925b(), interfaceC3048a, 0, 64, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: EGDSCenteredSheet.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: za3.e$d$c */
        public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f359439d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC7990d f359440e;

            /* compiled from: EGDSCenteredSheet.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: za3.e$d$c$a */
            public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

                /* renamed from: d */
                public final /* synthetic */ AbstractC7990d f359441d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AbstractC7990d abstractC7990d) {
                    super(1);
                    this.f359441d = abstractC7990d;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                    invoke2(interfaceC77038w);
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC77038w semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    C53930f.f216220a.m168951a(semantics, this.f359441d);
                    C77035t.m241666u0(semantics, "EGDSCenteredSheet");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Modifier modifier, AbstractC7990d abstractC7990d) {
                super(2);
                this.f359439d = modifier;
                this.f359440e = abstractC7990d;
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
                    C3049b.m12472S(1870216135, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSCenteredSheet.<anonymous>.<anonymous> (EGDSCenteredSheet.kt:166)");
                }
                Modifier modifierM7347j = C1998d1.m7347j(this.f359439d, C7994h.m32981a(C7995i.m32984c(this.f359440e, interfaceC3048a, 0)));
                interfaceC3048a.mo12271u(1875473603);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f359440e);
                AbstractC7990d abstractC7990d = this.f359440e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(abstractC7990d);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C87005e.m273035c(C77028m.m241498f(modifierM7347j, false, (Function1) objMo12199O, 1, null), this.f359440e.m32925b(), interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC7990d abstractC7990d, EnumC7989c enumC7989c, Modifier modifier) {
            super(2);
            this.f359429d = abstractC7990d;
            this.f359430e = enumC7989c;
            this.f359431f = modifier;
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
                C3049b.m12472S(1431808067, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSCenteredSheet.<anonymous> (EGDSCenteredSheet.kt:102)");
            }
            AbstractC7990d abstractC7990d = this.f359429d;
            if (abstractC7990d instanceof AbstractC7990d.e) {
                interfaceC3048a.mo12271u(-313384815);
                C2774l3.m10993a(C87005e.m273042j(this.f359430e, interfaceC3048a, 0), C2329e.m8720d(C18518c.f60317a.m48294X3(interfaceC3048a, C18518c.f60318b)), C7991e.f41064a.m32955b(interfaceC3048a, 6), 0L, null, 0.0f, C76975c.m241308e(-1465161713, true, new a(this.f359431f, this.f359429d), interfaceC3048a, 54), interfaceC3048a, 1572864, 56);
                interfaceC3048a.mo12262r();
            } else if (abstractC7990d instanceof AbstractC7990d.f) {
                interfaceC3048a.mo12271u(-311985816);
                SheetPadding sheetPaddingM32984c = C7995i.m32984c(this.f359429d, interfaceC3048a, 0);
                C2774l3.m10993a(C87005e.m273042j(this.f359430e, interfaceC3048a, 0), C2329e.m8720d(C18518c.f60317a.m48294X3(interfaceC3048a, C18518c.f60318b)), C7991e.f41064a.m32955b(interfaceC3048a, 6), 0L, null, 0.0f, C76975c.m241308e(397937542, true, new b(this.f359431f, this.f359429d, sheetPaddingM32984c), interfaceC3048a, 54), interfaceC3048a, 1572864, 56);
                interfaceC3048a.mo12262r();
            } else if (abstractC7990d instanceof AbstractC7990d.c) {
                interfaceC3048a.mo12271u(-310363028);
                C2774l3.m10993a(C87005e.m273042j(this.f359430e, interfaceC3048a, 0), C2329e.m8720d(C18518c.f60317a.m48294X3(interfaceC3048a, C18518c.f60318b)), C7991e.f41064a.m32955b(interfaceC3048a, 6), 0L, null, 0.0f, C76975c.m241308e(1870216135, true, new c(this.f359431f, this.f359429d), interfaceC3048a, 54), interfaceC3048a, 1572864, 56);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-309614471);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.e$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359442d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f359443e;

        /* renamed from: f */
        public final /* synthetic */ boolean f359444f;

        /* renamed from: g */
        public final /* synthetic */ EnumC7989c f359445g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f359446h;

        /* renamed from: i */
        public final /* synthetic */ int f359447i;

        /* renamed from: j */
        public final /* synthetic */ int f359448j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC7990d abstractC7990d, Modifier modifier, boolean z14, EnumC7989c enumC7989c, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f359442d = abstractC7990d;
            this.f359443e = modifier;
            this.f359444f = z14;
            this.f359445g = enumC7989c;
            this.f359446h = function0;
            this.f359447i = i14;
            this.f359448j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87005e.m273033a(this.f359442d, this.f359443e, this.f359444f, this.f359445g, this.f359446h, interfaceC3048a, C53512x1.m167679a(this.f359447i | 1), this.f359448j);
        }
    }

    /* compiled from: EGDSCenteredSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.e$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359449d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f359449d = function2;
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
                C3049b.m12472S(-1441347498, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EmptyCenteredSheet.<anonymous> (EGDSCenteredSheet.kt:267)");
            }
            this.f359449d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.e$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359450d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359451e;

        /* renamed from: f */
        public final /* synthetic */ int f359452f;

        /* renamed from: g */
        public final /* synthetic */ int f359453g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f359450d = modifier;
            this.f359451e = function2;
            this.f359452f = i14;
            this.f359453g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87005e.m273035c(this.f359450d, this.f359451e, interfaceC3048a, C53512x1.m167679a(this.f359452f | 1), this.f359453g);
        }
    }

    /* compiled from: EGDSCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.e$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359454d;

        /* renamed from: e */
        public final /* synthetic */ SheetPadding f359455e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f359456f;

        /* renamed from: g */
        public final /* synthetic */ String f359457g;

        /* renamed from: h */
        public final /* synthetic */ String f359458h;

        /* renamed from: i */
        public final /* synthetic */ Float f359459i;

        /* renamed from: j */
        public final /* synthetic */ String f359460j;

        /* renamed from: k */
        public final /* synthetic */ boolean f359461k;

        /* renamed from: l */
        public final /* synthetic */ String f359462l;

        /* renamed from: m */
        public final /* synthetic */ String f359463m;

        /* renamed from: n */
        public final /* synthetic */ List<EGDSToolBarActionItem> f359464n;

        /* renamed from: o */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359465o;

        /* renamed from: p */
        public final /* synthetic */ int f359466p;

        /* renamed from: q */
        public final /* synthetic */ int f359467q;

        /* renamed from: r */
        public final /* synthetic */ int f359468r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Modifier modifier, SheetPadding sheetPadding, Function0<Unit> function0, String str, String str2, Float f14, String str3, boolean z14, String str4, String str5, List<EGDSToolBarActionItem> list, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f359454d = modifier;
            this.f359455e = sheetPadding;
            this.f359456f = function0;
            this.f359457g = str;
            this.f359458h = str2;
            this.f359459i = f14;
            this.f359460j = str3;
            this.f359461k = z14;
            this.f359462l = str4;
            this.f359463m = str5;
            this.f359464n = list;
            this.f359465o = function2;
            this.f359466p = i14;
            this.f359467q = i15;
            this.f359468r = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87005e.m273036d(this.f359454d, this.f359455e, this.f359456f, this.f359457g, this.f359458h, this.f359459i, this.f359460j, this.f359461k, this.f359462l, this.f359463m, this.f359464n, this.f359465o, interfaceC3048a, C53512x1.m167679a(this.f359466p | 1), C53512x1.m167679a(this.f359467q), this.f359468r);
        }
    }

    /* compiled from: EGDSCenteredSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.e$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f359469d;

        /* renamed from: e */
        public final /* synthetic */ String f359470e;

        /* renamed from: f */
        public final /* synthetic */ Float f359471f;

        /* renamed from: g */
        public final /* synthetic */ SheetPadding f359472g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f359473h;

        /* renamed from: i */
        public final /* synthetic */ String f359474i;

        /* renamed from: j */
        public final /* synthetic */ boolean f359475j;

        /* renamed from: k */
        public final /* synthetic */ String f359476k;

        /* renamed from: l */
        public final /* synthetic */ boolean f359477l;

        /* renamed from: m */
        public final /* synthetic */ float f359478m;

        /* renamed from: n */
        public final /* synthetic */ AbstractC62273b f359479n;

        /* renamed from: o */
        public final /* synthetic */ List<EGDSToolBarActionElement> f359480o;

        /* renamed from: p */
        public final /* synthetic */ Function0<Unit> f359481p;

        /* renamed from: q */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359482q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(String str, String str2, Float f14, SheetPadding sheetPadding, Modifier modifier, String str3, boolean z14, String str4, boolean z15, float f15, AbstractC62273b abstractC62273b, List<EGDSToolBarActionElement> list, Function0<Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f359469d = str;
            this.f359470e = str2;
            this.f359471f = f14;
            this.f359472g = sheetPadding;
            this.f359473h = modifier;
            this.f359474i = str3;
            this.f359475j = z14;
            this.f359476k = str4;
            this.f359477l = z15;
            this.f359478m = f15;
            this.f359479n = abstractC62273b;
            this.f359480o = list;
            this.f359481p = function0;
            this.f359482q = function2;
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
                C3049b.m12472S(371683338, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.ToolbarCenteredSheet.<anonymous> (EGDSCenteredSheet.kt:238)");
            }
            C7992f.m32967g(this.f359469d, this.f359470e, this.f359471f, C7994h.m32981a(this.f359472g), this.f359473h, C3519q2.m15206a(Modifier.INSTANCE, "centeredSheetContent"), EnumC54971t.f217476f, this.f359474i, this.f359475j, this.f359476k, this.f359477l, this.f359478m, this.f359479n, this.f359480o, this.f359481p, null, this.f359482q, interfaceC3048a, 1769472, 4096, 32768);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.e$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359483d;

        /* renamed from: e */
        public final /* synthetic */ SheetPadding f359484e;

        /* renamed from: f */
        public final /* synthetic */ String f359485f;

        /* renamed from: g */
        public final /* synthetic */ String f359486g;

        /* renamed from: h */
        public final /* synthetic */ Float f359487h;

        /* renamed from: i */
        public final /* synthetic */ String f359488i;

        /* renamed from: j */
        public final /* synthetic */ boolean f359489j;

        /* renamed from: k */
        public final /* synthetic */ String f359490k;

        /* renamed from: l */
        public final /* synthetic */ boolean f359491l;

        /* renamed from: m */
        public final /* synthetic */ float f359492m;

        /* renamed from: n */
        public final /* synthetic */ AbstractC62273b f359493n;

        /* renamed from: o */
        public final /* synthetic */ List<EGDSToolBarActionElement> f359494o;

        /* renamed from: p */
        public final /* synthetic */ Function0<Unit> f359495p;

        /* renamed from: q */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359496q;

        /* renamed from: r */
        public final /* synthetic */ int f359497r;

        /* renamed from: s */
        public final /* synthetic */ int f359498s;

        /* renamed from: t */
        public final /* synthetic */ int f359499t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Modifier modifier, SheetPadding sheetPadding, String str, String str2, Float f14, String str3, boolean z14, String str4, boolean z15, float f15, AbstractC62273b abstractC62273b, List<EGDSToolBarActionElement> list, Function0<Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f359483d = modifier;
            this.f359484e = sheetPadding;
            this.f359485f = str;
            this.f359486g = str2;
            this.f359487h = f14;
            this.f359488i = str3;
            this.f359489j = z14;
            this.f359490k = str4;
            this.f359491l = z15;
            this.f359492m = f15;
            this.f359493n = abstractC62273b;
            this.f359494o = list;
            this.f359495p = function0;
            this.f359496q = function2;
            this.f359497r = i14;
            this.f359498s = i15;
            this.f359499t = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87005e.m273037e(this.f359483d, this.f359484e, this.f359485f, this.f359486g, this.f359487h, this.f359488i, this.f359489j, this.f359490k, this.f359491l, this.f359492m, this.f359493n, this.f359494o, this.f359495p, this.f359496q, interfaceC3048a, C53512x1.m167679a(this.f359497r | 1), C53512x1.m167679a(this.f359498s), this.f359499t);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273033a(@org.jetbrains.annotations.NotNull cd3.AbstractC7990d r18, androidx.compose.p019ui.Modifier r19, boolean r20, cd3.EnumC7989c r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87005e.m273033a(cd3.d, androidx.compose.ui.Modifier, boolean, cd3.c, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273034b(@org.jetbrains.annotations.NotNull cd3.AbstractC7990d r13, androidx.compose.p019ui.Modifier r14, boolean r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16, androidx.compose.runtime.InterfaceC3048a r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87005e.m273034b(cd3.d, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final void m273035c(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1880279306);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1880279306, i16, -1, "com.expediagroup.egds.components.core.composables.sheet.EmptyCenteredSheet (EGDSCenteredSheet.kt:263)");
            }
            C7992f.m32963c(C3519q2.m15206a(modifier, "centeredSheetContent"), C76975c.m241308e(-1441347498, true, new f(function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(modifier, function2, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273036d(androidx.compose.p019ui.Modifier r36, cd3.SheetPadding r37, kotlin.jvm.functions.Function0<kotlin.Unit> r38, java.lang.String r39, java.lang.String r40, java.lang.Float r41, java.lang.String r42, boolean r43, java.lang.String r44, java.lang.String r45, java.util.List<nd3.EGDSToolBarActionItem> r46, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, int r49, int r50, int r51) {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87005e.m273036d(androidx.compose.ui.Modifier, cd3.g, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, java.lang.Float, java.lang.String, boolean, java.lang.String, java.lang.String, java.util.List, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0128  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273037e(androidx.compose.p019ui.Modifier r32, cd3.SheetPadding r33, java.lang.String r34, java.lang.String r35, java.lang.Float r36, java.lang.String r37, boolean r38, java.lang.String r39, boolean r40, float r41, qd3.AbstractC62273b r42, java.util.List<nd3.EGDSToolBarActionElement> r43, kotlin.jvm.functions.Function0<kotlin.Unit> r44, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, int r47, int r48, int r49) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87005e.m273037e(androidx.compose.ui.Modifier, cd3.g, java.lang.String, java.lang.String, java.lang.Float, java.lang.String, boolean, java.lang.String, boolean, float, qd3.b, java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: j */
    public static final Modifier m273042j(EnumC7989c enumC7989c, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1625500654);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1625500654, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.centeredSheetSurfaceModifier (EGDSCenteredSheet.kt:274)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        Configuration configuration = (Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
        interfaceC3048a.mo12271u(790789166);
        InterfaceC2064y1.Companion companion = InterfaceC2064y1.INSTANCE;
        float fMo6764w = interfaceC42755d.mo6764w(C2007f2.m7417e(companion, interfaceC3048a, 8).mo7244d(interfaceC42755d));
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(790792469);
        float fMo6764w2 = interfaceC42755d.mo6764w(C2007f2.m7415c(companion, interfaceC3048a, 8).mo7242b(interfaceC42755d));
        interfaceC3048a.mo12262r();
        float fM134762p = C42759h.m134762p(configuration.screenHeightDp);
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        float f14 = 2;
        Modifier modifierM7591z = C2043r1.m7591z(Modifier.INSTANCE, enumC7989c.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MIN_WIDTH java.lang.String(), 0.0f, ((C42759h) C41123b.m123976n(C42759h.m134760k(enumC7989c.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String()), C42759h.m134760k(C42759h.m134762p(C42759h.m134762p(configuration.screenWidthDp) - C42759h.m134762p(c18518c.m48364g4(interfaceC3048a, i15) * f14))))).m134769v(), C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(fM134762p - C42759h.m134762p(c18518c.m48364g4(interfaceC3048a, i15) * f14)) - fMo6764w) - fMo6764w2), 2, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM7591z;
    }
}
