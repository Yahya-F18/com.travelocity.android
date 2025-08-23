package za3;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.window.C3640n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cd3.C7991e;
import cd3.C7992f;
import cd3.C7994h;
import cd3.C7995i;
import cd3.SheetPadding;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18526k;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nb3.C53929e;
import nb3.C53930f;
import nd3.EGDSToolBarActionElement;
import nd3.EGDSToolBarActionItem;
import nd3.EnumC54971t;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qd3.AbstractC62273b;

/* compiled from: EGDSPopoverSheet.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\\\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0097\u0001\u0010#\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001e\u001a\u00020\u00152\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b#\u0010$\u001a¬\u0001\u0010+\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010%\u001a\u00020\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010&\u001a\u00020\u001b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020(2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020*0\u001f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001aC\u0010/\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b/\u00100\u001aC\u00101\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010.\u001a\u00020\u00152\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b1\u00102\u001a\"\u00103\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b3\u00104\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, m122960d2 = {"Lcd3/d;", "style", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/n;", "popupProperties", "Ll2/n;", "offset", "Landroidx/compose/ui/c;", "popupAlignment", "Ll2/h;", "maxHeight", OTUXParamsKeys.OT_UX_WIDTH, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcd3/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/n;JLandroidx/compose/ui/c;FFLandroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lcd3/g;", "contentPadding", "onCloseClick", "", "toolbarTitle", "toolbarSubtitle", "", "toolbarRating", "navigationTitle", "", "navigationItemEnabled", "navigationOnClickLabel", "toolbarCloseContentDescription", "", "Lnd3/e;", "actions", "content", "d", "(Landroidx/compose/ui/Modifier;Lcd3/g;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "navigationIconContentDescription", "viewHeadingTransitionEnabled", "contentAboveViewHeadingHeight", "Lqd3/b;", "paddingAboveViewHeading", "Lnd3/a;", "e", "(Landroidx/compose/ui/Modifier;Lcd3/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;ZLjava/lang/String;ZFLqd3/b;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/foundation/layout/f1;", "closeButtonContentDescription", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lcd3/g;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "k", "(FFLandroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: za3.g */
/* loaded from: classes7.dex */
public final class C87007g {

    /* compiled from: EGDSPopoverSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.g$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359584d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f359584d = function2;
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
                C3049b.m12472S(2031626191, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.CloseFullHeightPopover.<anonymous> (EGDSPopoverSheet.kt:270)");
            }
            this.f359584d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSPopoverSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.g$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359585d;

        /* renamed from: e */
        public final /* synthetic */ SheetPadding f359586e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f359587f;

        /* renamed from: g */
        public final /* synthetic */ String f359588g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359589h;

        /* renamed from: i */
        public final /* synthetic */ int f359590i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, SheetPadding sheetPadding, Function0<Unit> function0, String str, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f359585d = modifier;
            this.f359586e = sheetPadding;
            this.f359587f = function0;
            this.f359588g = str;
            this.f359589h = function2;
            this.f359590i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87007g.m273060a(this.f359585d, this.f359586e, this.f359587f, this.f359588g, this.f359589h, interfaceC3048a, C53512x1.m167679a(this.f359590i | 1));
        }
    }

    /* compiled from: EGDSPopoverSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.g$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359591d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2006f1 f359592e;

        /* renamed from: f */
        public final /* synthetic */ String f359593f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f359594g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359595h;

        /* renamed from: i */
        public final /* synthetic */ int f359596i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Modifier modifier, InterfaceC2006f1 interfaceC2006f1, String str, Function0<Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f359591d = modifier;
            this.f359592e = interfaceC2006f1;
            this.f359593f = str;
            this.f359594g = function0;
            this.f359595h = function2;
            this.f359596i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87007g.m273061b(this.f359591d, this.f359592e, this.f359593f, this.f359594g, this.f359595h, interfaceC3048a, C53512x1.m167679a(this.f359596i | 1));
        }
    }

    /* compiled from: EGDSPopoverSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.g$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final d f359597d = new d();

        public d() {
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

    /* compiled from: EGDSPopoverSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: za3.g$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f359598d;

        /* renamed from: e */
        public final /* synthetic */ float f359599e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3070c f359600f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7990d f359601g;

        /* compiled from: EGDSPopoverSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: za3.g$e$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC7990d f359602d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC7990d abstractC7990d) {
                super(1);
                this.f359602d = abstractC7990d;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C53930f.f216220a.m168951a(semantics, this.f359602d);
            }
        }

        /* compiled from: EGDSPopoverSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: za3.g$e$b */
        public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC7990d f359603d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AbstractC7990d abstractC7990d) {
                super(1);
                this.f359603d = abstractC7990d;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C53930f.f216220a.m168951a(semantics, this.f359603d);
            }
        }

        /* compiled from: EGDSPopoverSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: za3.g$e$c */
        public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC7990d f359604d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AbstractC7990d abstractC7990d) {
                super(1);
                this.f359604d = abstractC7990d;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C53930f.f216220a.m168951a(semantics, this.f359604d);
            }
        }

        /* compiled from: EGDSPopoverSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: za3.g$e$d */
        public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC7990d f359605d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(AbstractC7990d abstractC7990d) {
                super(1);
                this.f359605d = abstractC7990d;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C53930f.f216220a.m168951a(semantics, this.f359605d);
            }
        }

        /* compiled from: EGDSPopoverSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: za3.g$e$e, reason: collision with other inner class name */
        public static final class C90365e extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC7990d f359606d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90365e(AbstractC7990d abstractC7990d) {
                super(1);
                this.f359606d = abstractC7990d;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C53930f.f216220a.m168951a(semantics, this.f359606d);
            }
        }

        /* compiled from: EGDSPopoverSheet.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: za3.g$e$f */
        public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC7990d f359607d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(AbstractC7990d abstractC7990d) {
                super(2);
                this.f359607d = abstractC7990d;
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
                    C3049b.m12472S(75852907, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSPopoverSheet.<anonymous>.<anonymous>.<anonymous> (EGDSPopoverSheet.kt:147)");
                }
                this.f359607d.m32925b().invoke(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: EGDSPopoverSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: za3.g$e$g */
        public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC3070c f359608d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(InterfaceC3070c interfaceC3070c) {
                super(1);
                this.f359608d = interfaceC3070c;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C53929e.f216213a.m168948a(semantics, this.f359608d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(float f14, float f15, InterfaceC3070c interfaceC3070c, AbstractC7990d abstractC7990d) {
            super(2);
            this.f359598d = f14;
            this.f359599e = f15;
            this.f359600f = interfaceC3070c;
            this.f359601g = abstractC7990d;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 11) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(48673167, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSPopoverSheet.<anonymous> (EGDSPopoverSheet.kt:66)");
            }
            Modifier modifierM12877b = C3091s.m12877b(Modifier.INSTANCE, C18526k.f60332a.m48612e(interfaceC3048a2, C18526k.f60333b).getElevation(), null, false, 0L, 0L, 30, null);
            float f14 = this.f359598d;
            float f15 = this.f359599e;
            InterfaceC3070c interfaceC3070c = this.f359600f;
            AbstractC7990d abstractC7990d = this.f359601g;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM12877b);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM273070k = C87007g.m273070k(f14, f15, interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(-2069532411);
            boolean zMo12268t = interfaceC3048a2.mo12268t(interfaceC3070c);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new g(interfaceC3070c);
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM273070k, false, (Function1) objMo12199O, 1, null);
            if (abstractC7990d instanceof AbstractC7990d.e) {
                interfaceC3048a2.mo12271u(269174116);
                interfaceC3048a2.mo12271u(-2069524876);
                boolean zMo12268t2 = interfaceC3048a2.mo12268t(abstractC7990d);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new a(abstractC7990d);
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM241498f2 = C77028m.m241498f(modifierM241498f, false, (Function1) objMo12199O2, 1, null);
                SheetPadding sheetPaddingM32984c = C7995i.m32984c(abstractC7990d, interfaceC3048a2, 0);
                Function2<InterfaceC3048a, Integer, Unit> function2M32925b = abstractC7990d.m32925b();
                AbstractC7990d.e eVar = (AbstractC7990d.e) abstractC7990d;
                String toolbarTitle = eVar.getToolbarTitle();
                String toolbarSubtitle = eVar.getToolbarSubtitle();
                Float toolbarRating = eVar.getToolbarRating();
                String navigationTitle = eVar.getNavigationTitle();
                boolean navigationItemEnabled = eVar.getNavigationItemEnabled();
                String navigationOnClickLabel = eVar.getNavigationOnClickLabel();
                C87007g.m273063d(modifierM241498f2, sheetPaddingM32984c, eVar.m32937j(), toolbarTitle, toolbarSubtitle, toolbarRating, navigationTitle, navigationItemEnabled, navigationOnClickLabel, eVar.getNavigationButtonContentDescription(), eVar.m32930c(), function2M32925b, interfaceC3048a, 0, 8, 0);
                interfaceC3048a2 = interfaceC3048a;
                interfaceC3048a2.mo12262r();
            } else if (abstractC7990d instanceof AbstractC7990d.f) {
                interfaceC3048a2.mo12271u(270130652);
                SheetPadding sheetPaddingM32984c2 = C7995i.m32984c(abstractC7990d, interfaceC3048a2, 0);
                interfaceC3048a2.mo12271u(-2069491404);
                boolean zMo12268t3 = interfaceC3048a2.mo12268t(abstractC7990d);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new b(abstractC7990d);
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM241498f3 = C77028m.m241498f(modifierM241498f, false, (Function1) objMo12199O3, 1, null);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM12843a = C3080h.m12843a(modifierM241498f3, C2329e.m8722f(c18518c.m48324b4(interfaceC3048a2, i15), c18518c.m48324b4(interfaceC3048a2, i15), 0.0f, 0.0f, 12, null));
                AbstractC7990d.f fVar = (AbstractC7990d.f) abstractC7990d;
                C87007g.m273064e(modifierM12843a, sheetPaddingM32984c2, fVar.getToolbarTitle(), fVar.getToolbarSubtitle(), fVar.getToolbarRating(), fVar.getNavigationIconContentDescription(), fVar.getNavigationItemEnabled(), fVar.getNavigationOnClickLabel(), fVar.getViewHeadingTransitionEnabled(), C42759h.m134762p(fVar.getContentAboveViewHeadingHeight() + sheetPaddingM32984c2.getTop()), fVar.getPaddingAboveViewHeading(), fVar.m32941c(), fVar.m32948j(), abstractC7990d.m32925b(), interfaceC3048a, 0, 64, 0);
                interfaceC3048a2 = interfaceC3048a;
                interfaceC3048a2.mo12262r();
            } else if (abstractC7990d instanceof AbstractC7990d.a) {
                interfaceC3048a2.mo12271u(271651977);
                interfaceC3048a2.mo12271u(-2069444236);
                boolean zMo12268t4 = interfaceC3048a2.mo12268t(abstractC7990d);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new c(abstractC7990d);
                    interfaceC3048a2.mo12187I(objMo12199O4);
                }
                interfaceC3048a2.mo12262r();
                AbstractC7990d.a aVar = (AbstractC7990d.a) abstractC7990d;
                C87007g.m273060a(C77028m.m241498f(modifierM241498f, false, (Function1) objMo12199O4, 1, null), C7995i.m32984c(abstractC7990d, interfaceC3048a2, 0), aVar.m32927d(), aVar.getCloseButtonContentDescription(), abstractC7990d.m32925b(), interfaceC3048a2, 0);
                interfaceC3048a2.mo12262r();
            } else if (abstractC7990d instanceof AbstractC7990d.b) {
                interfaceC3048a2.mo12271u(272147140);
                interfaceC3048a2.mo12271u(-2069428312);
                boolean zMo12268t5 = interfaceC3048a2.mo12268t(abstractC7990d);
                Object objMo12199O5 = interfaceC3048a2.mo12199O();
                if (zMo12268t5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new d(abstractC7990d);
                    interfaceC3048a2.mo12187I(objMo12199O5);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM241498f4 = C77028m.m241498f(modifierM241498f, false, (Function1) objMo12199O5, 1, null);
                AbstractC7990d.b bVar = (AbstractC7990d.b) abstractC7990d;
                String closeButtonContentDescription = bVar.getCloseButtonContentDescription();
                C87007g.m273061b(modifierM241498f4, C7994h.m32981a(C7995i.m32984c(abstractC7990d, interfaceC3048a2, 0)), closeButtonContentDescription, bVar.m32929d(), abstractC7990d.m32925b(), interfaceC3048a2, 0);
                interfaceC3048a2.mo12262r();
            } else if (abstractC7990d instanceof AbstractC7990d.c) {
                interfaceC3048a2.mo12271u(272696119);
                Modifier modifierM7347j = C1998d1.m7347j(modifierM241498f, C7994h.m32981a(C7995i.m32984c(abstractC7990d, interfaceC3048a2, 0)));
                interfaceC3048a2.mo12271u(-2069407056);
                boolean zMo12268t6 = interfaceC3048a2.mo12268t(abstractC7990d);
                Object objMo12199O6 = interfaceC3048a2.mo12199O();
                if (zMo12268t6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new C90365e(abstractC7990d);
                    interfaceC3048a2.mo12187I(objMo12199O6);
                }
                interfaceC3048a2.mo12262r();
                C7992f.m32963c(C77028m.m241498f(modifierM7347j, false, (Function1) objMo12199O6, 1, null), C76975c.m241308e(75852907, true, new f(abstractC7990d), interfaceC3048a2, 54), interfaceC3048a2, 48, 0);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2.mo12271u(273105939);
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSPopoverSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.g$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7990d f359609d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f359610e;

        /* renamed from: f */
        public final /* synthetic */ C3640n f359611f;

        /* renamed from: g */
        public final /* synthetic */ long f359612g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3070c f359613h;

        /* renamed from: i */
        public final /* synthetic */ float f359614i;

        /* renamed from: j */
        public final /* synthetic */ float f359615j;

        /* renamed from: k */
        public final /* synthetic */ int f359616k;

        /* renamed from: l */
        public final /* synthetic */ int f359617l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC7990d abstractC7990d, Function0<Unit> function0, C3640n c3640n, long j14, InterfaceC3070c interfaceC3070c, float f14, float f15, int i14, int i15) {
            super(2);
            this.f359609d = abstractC7990d;
            this.f359610e = function0;
            this.f359611f = c3640n;
            this.f359612g = j14;
            this.f359613h = interfaceC3070c;
            this.f359614i = f14;
            this.f359615j = f15;
            this.f359616k = i14;
            this.f359617l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87007g.m273062c(this.f359609d, this.f359610e, this.f359611f, this.f359612g, this.f359613h, this.f359614i, this.f359615j, interfaceC3048a, C53512x1.m167679a(this.f359616k | 1), this.f359617l);
        }
    }

    /* compiled from: EGDSPopoverSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.g$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359618d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f359618d = function2;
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
                C3049b.m12472S(-1199960890, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.ToolbarPopover.<anonymous> (EGDSPopoverSheet.kt:189)");
            }
            this.f359618d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSPopoverSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.g$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359619d;

        /* renamed from: e */
        public final /* synthetic */ SheetPadding f359620e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f359621f;

        /* renamed from: g */
        public final /* synthetic */ String f359622g;

        /* renamed from: h */
        public final /* synthetic */ String f359623h;

        /* renamed from: i */
        public final /* synthetic */ Float f359624i;

        /* renamed from: j */
        public final /* synthetic */ String f359625j;

        /* renamed from: k */
        public final /* synthetic */ boolean f359626k;

        /* renamed from: l */
        public final /* synthetic */ String f359627l;

        /* renamed from: m */
        public final /* synthetic */ String f359628m;

        /* renamed from: n */
        public final /* synthetic */ List<EGDSToolBarActionItem> f359629n;

        /* renamed from: o */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359630o;

        /* renamed from: p */
        public final /* synthetic */ int f359631p;

        /* renamed from: q */
        public final /* synthetic */ int f359632q;

        /* renamed from: r */
        public final /* synthetic */ int f359633r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Modifier modifier, SheetPadding sheetPadding, Function0<Unit> function0, String str, String str2, Float f14, String str3, boolean z14, String str4, String str5, List<EGDSToolBarActionItem> list, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f359619d = modifier;
            this.f359620e = sheetPadding;
            this.f359621f = function0;
            this.f359622g = str;
            this.f359623h = str2;
            this.f359624i = f14;
            this.f359625j = str3;
            this.f359626k = z14;
            this.f359627l = str4;
            this.f359628m = str5;
            this.f359629n = list;
            this.f359630o = function2;
            this.f359631p = i14;
            this.f359632q = i15;
            this.f359633r = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87007g.m273063d(this.f359619d, this.f359620e, this.f359621f, this.f359622g, this.f359623h, this.f359624i, this.f359625j, this.f359626k, this.f359627l, this.f359628m, this.f359629n, this.f359630o, interfaceC3048a, C53512x1.m167679a(this.f359631p | 1), C53512x1.m167679a(this.f359632q), this.f359633r);
        }
    }

    /* compiled from: EGDSPopoverSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.g$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f359634d;

        /* renamed from: e */
        public final /* synthetic */ String f359635e;

        /* renamed from: f */
        public final /* synthetic */ Float f359636f;

        /* renamed from: g */
        public final /* synthetic */ SheetPadding f359637g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f359638h;

        /* renamed from: i */
        public final /* synthetic */ String f359639i;

        /* renamed from: j */
        public final /* synthetic */ boolean f359640j;

        /* renamed from: k */
        public final /* synthetic */ String f359641k;

        /* renamed from: l */
        public final /* synthetic */ boolean f359642l;

        /* renamed from: m */
        public final /* synthetic */ float f359643m;

        /* renamed from: n */
        public final /* synthetic */ AbstractC62273b f359644n;

        /* renamed from: o */
        public final /* synthetic */ List<EGDSToolBarActionElement> f359645o;

        /* renamed from: p */
        public final /* synthetic */ Function0<Unit> f359646p;

        /* renamed from: q */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359647q;

        /* compiled from: EGDSPopoverSheet.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: za3.g$i$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359648d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f359648d = function2;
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
                    C3049b.m12472S(-1897265403, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.ToolbarPopover.<anonymous>.<anonymous> (EGDSPopoverSheet.kt:230)");
                }
                this.f359648d.invoke(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(String str, String str2, Float f14, SheetPadding sheetPadding, Modifier modifier, String str3, boolean z14, String str4, boolean z15, float f15, AbstractC62273b abstractC62273b, List<EGDSToolBarActionElement> list, Function0<Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f359634d = str;
            this.f359635e = str2;
            this.f359636f = f14;
            this.f359637g = sheetPadding;
            this.f359638h = modifier;
            this.f359639i = str3;
            this.f359640j = z14;
            this.f359641k = str4;
            this.f359642l = z15;
            this.f359643m = f15;
            this.f359644n = abstractC62273b;
            this.f359645o = list;
            this.f359646p = function0;
            this.f359647q = function2;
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
                C3049b.m12472S(1234448869, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.ToolbarPopover.<anonymous> (EGDSPopoverSheet.kt:213)");
            }
            C7992f.m32967g(this.f359634d, this.f359635e, this.f359636f, C7994h.m32981a(this.f359637g), this.f359638h, C3519q2.m15206a(Modifier.INSTANCE, "popoverContent"), EnumC54971t.f217476f, this.f359639i, this.f359640j, this.f359641k, this.f359642l, this.f359643m, this.f359644n, this.f359645o, this.f359646p, null, C76975c.m241308e(-1897265403, true, new a(this.f359647q), interfaceC3048a, 54), interfaceC3048a, 1769472, 1576960, 32768);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSPopoverSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: za3.g$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359649d;

        /* renamed from: e */
        public final /* synthetic */ SheetPadding f359650e;

        /* renamed from: f */
        public final /* synthetic */ String f359651f;

        /* renamed from: g */
        public final /* synthetic */ String f359652g;

        /* renamed from: h */
        public final /* synthetic */ Float f359653h;

        /* renamed from: i */
        public final /* synthetic */ String f359654i;

        /* renamed from: j */
        public final /* synthetic */ boolean f359655j;

        /* renamed from: k */
        public final /* synthetic */ String f359656k;

        /* renamed from: l */
        public final /* synthetic */ boolean f359657l;

        /* renamed from: m */
        public final /* synthetic */ float f359658m;

        /* renamed from: n */
        public final /* synthetic */ AbstractC62273b f359659n;

        /* renamed from: o */
        public final /* synthetic */ List<EGDSToolBarActionElement> f359660o;

        /* renamed from: p */
        public final /* synthetic */ Function0<Unit> f359661p;

        /* renamed from: q */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f359662q;

        /* renamed from: r */
        public final /* synthetic */ int f359663r;

        /* renamed from: s */
        public final /* synthetic */ int f359664s;

        /* renamed from: t */
        public final /* synthetic */ int f359665t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Modifier modifier, SheetPadding sheetPadding, String str, String str2, Float f14, String str3, boolean z14, String str4, boolean z15, float f15, AbstractC62273b abstractC62273b, List<EGDSToolBarActionElement> list, Function0<Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f359649d = modifier;
            this.f359650e = sheetPadding;
            this.f359651f = str;
            this.f359652g = str2;
            this.f359653h = f14;
            this.f359654i = str3;
            this.f359655j = z14;
            this.f359656k = str4;
            this.f359657l = z15;
            this.f359658m = f15;
            this.f359659n = abstractC62273b;
            this.f359660o = list;
            this.f359661p = function0;
            this.f359662q = function2;
            this.f359663r = i14;
            this.f359664s = i15;
            this.f359665t = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C87007g.m273064e(this.f359649d, this.f359650e, this.f359651f, this.f359652g, this.f359653h, this.f359654i, this.f359655j, this.f359656k, this.f359657l, this.f359658m, this.f359659n, this.f359660o, this.f359661p, this.f359662q, interfaceC3048a, C53512x1.m167679a(this.f359663r | 1), C53512x1.m167679a(this.f359664s), this.f359665t);
        }
    }

    /* compiled from: EGDSPopoverSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: za3.g$k */
    public static final class k extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final k f359666d = new k();

        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSPopover");
        }
    }

    /* renamed from: a */
    public static final void m273060a(Modifier modifier, SheetPadding sheetPadding, Function0<Unit> function0, String str, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Modifier modifier2;
        String str2;
        Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1760083821);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(sheetPadding) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((57344 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((46811 & i15) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            str2 = str;
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1760083821, i15, -1, "com.expediagroup.egds.components.core.composables.sheet.CloseFullHeightPopover (EGDSPopoverSheet.kt:261)");
            }
            modifier2 = modifier;
            str2 = str;
            C7992f.m32961a(modifier2, C1998d1.m7347j(C3519q2.m15206a(Modifier.INSTANCE, "popoverContent"), C7994h.m32981a(sheetPadding)), function0, str2, C76975c.m241308e(2031626191, true, new a(function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 24576 | (i15 & 896) | (i15 & 7168), 0);
            function02 = function0;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(modifier2, sheetPadding, function02, str2, function2, i14));
        }
    }

    /* renamed from: b */
    public static final void m273061b(Modifier modifier, InterfaceC2006f1 interfaceC2006f1, String str, Function0<Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Modifier modifier2;
        Function0<Unit> function02;
        String str2;
        Function2<? super InterfaceC3048a, ? super Integer, Unit> function22;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-768801669);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 57344) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((46811 & i15) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            function22 = function2;
            function02 = function0;
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-768801669, i15, -1, "com.expediagroup.egds.components.core.composables.sheet.CloseFullWidthPopover (EGDSPopoverSheet.kt:242)");
            }
            modifier2 = modifier;
            C7992f.m32962b(modifier2, C3519q2.m15206a(C1998d1.m7347j(Modifier.INSTANCE, interfaceC2006f1), "popoverContent"), function0, str, function2, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 896) | ((i15 << 3) & 7168) | (i15 & 57344), 0);
            function02 = function0;
            str2 = str;
            function22 = function2;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(modifier2, interfaceC2006f1, str2, function02, function22, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011a  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273062c(@org.jetbrains.annotations.NotNull cd3.AbstractC7990d r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.p019ui.window.C3640n r29, long r30, androidx.compose.p019ui.InterfaceC3070c r32, float r33, float r34, androidx.compose.runtime.InterfaceC3048a r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87007g.m273062c(cd3.d, kotlin.jvm.functions.Function0, androidx.compose.ui.window.n, long, androidx.compose.ui.c, float, float, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010d  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273063d(androidx.compose.p019ui.Modifier r36, cd3.SheetPadding r37, kotlin.jvm.functions.Function0<kotlin.Unit> r38, java.lang.String r39, java.lang.String r40, java.lang.Float r41, java.lang.String r42, boolean r43, java.lang.String r44, java.lang.String r45, java.util.List<nd3.EGDSToolBarActionItem> r46, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, int r49, int r50, int r51) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87007g.m273063d(androidx.compose.ui.Modifier, cd3.g, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, java.lang.Float, java.lang.String, boolean, java.lang.String, java.lang.String, java.util.List, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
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
    public static final void m273064e(androidx.compose.p019ui.Modifier r32, cd3.SheetPadding r33, java.lang.String r34, java.lang.String r35, java.lang.Float r36, java.lang.String r37, boolean r38, java.lang.String r39, boolean r40, float r41, qd3.AbstractC62273b r42, java.util.List<nd3.EGDSToolBarActionElement> r43, kotlin.jvm.functions.Function0<kotlin.Unit> r44, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, int r47, int r48, int r49) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za3.C87007g.m273064e(androidx.compose.ui.Modifier, cd3.g, java.lang.String, java.lang.String, java.lang.Float, java.lang.String, boolean, java.lang.String, boolean, float, qd3.b, java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: k */
    public static final Modifier m273070k(float f14, float f15, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1464308685);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1464308685, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.popoverModifier (EGDSPopoverSheet.kt:275)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        long jM32958e = C7991e.f41064a.m32958e(interfaceC3048a, 6);
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        Modifier modifierM241498f = C77028m.m241498f(C2043r1.m7557A(C2043r1.m7575j(C2043r1.m7559C(C1882e.m6777c(companion, jM32958e, C2329e.m8720d(c18518c.m48324b4(interfaceC3048a, i15))), c18518c.m48444q4(interfaceC3048a, i15), 0.0f, 2, null), c18518c.m48444q4(interfaceC3048a, i15), f14), f15), false, k.f359666d, 1, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM241498f;
    }
}
