package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.shape.C2327c;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.C3183i1;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.C3189k;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nb3.C53926b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p226f1.C26248j;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import p275h1.AbstractC31158c;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;
import vc3.AbstractC77646c;
import vc3.C77654k;
import vc3.InterfaceC77647d;
import vc3.InterfaceC77658o;

/* compiled from: EGDSMapPin.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001au\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\"\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a7\u0010#\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0007H\u0003¢\u0006\u0004\b#\u0010$\u001a/\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0007H\u0003¢\u0006\u0004\b&\u0010'\u001a'\u0010(\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b(\u0010)\u001a\"\u0010+\u001a\u00020\u0000*\u00020\u00002\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a\u0017\u0010-\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0007H\u0003¢\u0006\u0004\b-\u0010.\"\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00100\"\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00103\"\u0018\u00107\u001a\u00020\u0012*\u00020\u00058CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106\"\u0014\u0010:\u001a\u00020\u00128CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006;"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "pinText", "pinSubText", "Lvc3/c;", "pinType", "", "selected", "saved", "", "contentDescription", "onClickLabel", "Lkotlin/Function1;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lvc3/c;ZZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "ringRadius", "b", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "d", "(Lvc3/c;Ljava/lang/String;ZZLandroidx/compose/runtime/a;I)V", "isSelected", "Lvc3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLvc3/d;Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lvc3/c;Landroidx/compose/runtime/a;I)V", "e", "(Ljava/lang/String;ZLvc3/c;Landroidx/compose/runtime/a;I)V", PillElement.JSON_PROPERTY_LABEL, "subLabel", "i", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lvc3/c;ZLandroidx/compose/runtime/a;I)V", "isLabel", "h", "(ZLjava/lang/String;Lvc3/c;ZLandroidx/compose/runtime/a;I)V", "g", "(ZLvc3/c;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "cornersRadius", "u", "(Landroidx/compose/ui/Modifier;Ll2/h;)Landroidx/compose/ui/Modifier;", "r", "(ZLandroidx/compose/runtime/a;I)Ljava/lang/String;", "Landroidx/compose/foundation/shape/c;", "Landroidx/compose/foundation/shape/c;", "mapPinTailShape", "Landroidx/compose/ui/graphics/d2;", "Landroidx/compose/ui/graphics/d2;", "mapPinShadow", "t", "(Lvc3/c;Landroidx/compose/runtime/a;I)F", "labelOffset", "s", "(Landroidx/compose/runtime/a;I)F", "defaultRingDiameter", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.f0 */
/* loaded from: classes7.dex */
public final class C18425f0 {

    /* renamed from: a */
    @NotNull
    public static final C2327c f56675a = new C2327c(u.f56746d);

    /* renamed from: b */
    @NotNull
    public static final Shadow f56676b = new Shadow(ColorKt.Color(856690704), C21062h.m61909a(0.0f, 2.0f), 4.0f, null);

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56677d;

        /* renamed from: e */
        public final /* synthetic */ String f56678e;

        /* renamed from: f */
        public final /* synthetic */ boolean f56679f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, boolean z14) {
            super(1);
            this.f56677d = str;
            this.f56678e = str2;
            this.f56679f = z14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String str = this.f56677d;
            if (str == null) {
                str = this.f56678e;
            }
            C77035t.m241632d0(semantics, str);
            C77035t.m241656p0(semantics, this.f56679f);
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Boolean, Unit> f56680d;

        /* renamed from: e */
        public final /* synthetic */ boolean f56681e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super Boolean, Unit> function1, boolean z14) {
            super(0);
            this.f56680d = function1;
            this.f56681e = z14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f56680d.invoke(Boolean.valueOf(!this.f56681e));
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$c */
    public static final class c extends Lambda implements Function3<InterfaceC3327m0, InterfaceC3318j0, C42753b, InterfaceC3324l0> {

        /* renamed from: d */
        public final /* synthetic */ float f56682d;

        /* compiled from: EGDSMapPin.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.f0$c$a */
        public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC3298c1 f56683d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC3327m0 f56684e;

            /* renamed from: f */
            public final /* synthetic */ float f56685f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC3298c1 abstractC3298c1, InterfaceC3327m0 interfaceC3327m0, float f14) {
                super(1);
                this.f56683d = abstractC3298c1;
                this.f56684e = interfaceC3327m0;
                this.f56685f = f14;
            }

            /* renamed from: a */
            public final void m45899a(@NotNull AbstractC3298c1.a layout) {
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                AbstractC3298c1.a.m14004i(layout, this.f56683d, this.f56684e.mo6757S0(this.f56685f), 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m45899a(aVar);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f14) {
            super(3);
            this.f56682d = f14;
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC3324l0 m45898a(@NotNull InterfaceC3327m0 layout, @NotNull InterfaceC3318j0 measurable, long j14) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            Intrinsics.checkNotNullParameter(measurable, "measurable");
            AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(C42754c.m134754p(j14, layout.mo6757S0(C42759h.m134762p(-this.f56682d)), 0, 2, null));
            return InterfaceC3327m0.m14130T0(layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + layout.mo6757S0(this.f56682d), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC3298c1Mo14089Y0, layout, this.f56682d), 4, null);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3327m0 interfaceC3327m0, InterfaceC3318j0 interfaceC3318j0, C42753b c42753b) {
            return m45898a(interfaceC3327m0, interfaceC3318j0, c42753b.getValue());
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f56686d;

        /* renamed from: e */
        public final /* synthetic */ CharSequence f56687e;

        /* renamed from: f */
        public final /* synthetic */ CharSequence f56688f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC77646c f56689g;

        /* renamed from: h */
        public final /* synthetic */ boolean f56690h;

        /* renamed from: i */
        public final /* synthetic */ boolean f56691i;

        /* renamed from: j */
        public final /* synthetic */ String f56692j;

        /* renamed from: k */
        public final /* synthetic */ String f56693k;

        /* renamed from: l */
        public final /* synthetic */ Function1<Boolean, Unit> f56694l;

        /* renamed from: m */
        public final /* synthetic */ int f56695m;

        /* renamed from: n */
        public final /* synthetic */ int f56696n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Modifier modifier, CharSequence charSequence, CharSequence charSequence2, AbstractC77646c abstractC77646c, boolean z14, boolean z15, String str, String str2, Function1<? super Boolean, Unit> function1, int i14, int i15) {
            super(2);
            this.f56686d = modifier;
            this.f56687e = charSequence;
            this.f56688f = charSequence2;
            this.f56689g = abstractC77646c;
            this.f56690h = z14;
            this.f56691i = z15;
            this.f56692j = str;
            this.f56693k = str2;
            this.f56694l = function1;
            this.f56695m = i14;
            this.f56696n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C18425f0.m45876a(this.f56686d, this.f56687e, this.f56688f, this.f56689g, this.f56690h, this.f56691i, this.f56692j, this.f56693k, this.f56694l, interfaceC3048a, C53512x1.m167679a(this.f56695m | 1), this.f56696n);
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f56697d;

        /* renamed from: e */
        public final /* synthetic */ long f56698e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j14, long j15) {
            super(1);
            this.f56697d = j14;
            this.f56698e = j15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53926b c53926b = C53926b.f216185a;
            c53926b.m168943f(semantics, this.f56697d);
            c53926b.m168942e(semantics, this.f56698e);
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f56699d;

        /* renamed from: e */
        public final /* synthetic */ float f56700e;

        /* renamed from: f */
        public final /* synthetic */ int f56701f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Modifier modifier, float f14, int i14) {
            super(2);
            this.f56699d = modifier;
            this.f56700e = f14;
            this.f56701f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18425f0.m45877b(this.f56699d, this.f56700e, interfaceC3048a, C53512x1.m167679a(this.f56701f | 1));
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$g */
    public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f56702d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j14) {
            super(1);
            this.f56702d = j14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53926b.f216185a.m168941d(semantics, this.f56702d);
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f56703d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77647d f56704e;

        /* renamed from: f */
        public final /* synthetic */ int f56705f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z14, InterfaceC77647d interfaceC77647d, int i14) {
            super(2);
            this.f56703d = z14;
            this.f56704e = interfaceC77647d;
            this.f56705f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18425f0.m45878c(this.f56703d, this.f56704e, interfaceC3048a, C53512x1.m167679a(this.f56705f | 1));
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$i */
    public static final class i extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f56706d;

        /* renamed from: e */
        public final /* synthetic */ long f56707e;

        /* renamed from: f */
        public final /* synthetic */ float f56708f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(long j14, long j15, float f14) {
            super(1);
            this.f56706d = j14;
            this.f56707e = j15;
            this.f56708f = f14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53926b c53926b = C53926b.f216185a;
            c53926b.m168940c(semantics, this.f56706d);
            c53926b.m168938a(semantics, this.f56707e);
            c53926b.m168939b(semantics, this.f56708f);
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC77646c f56709d;

        /* renamed from: e */
        public final /* synthetic */ boolean f56710e;

        /* renamed from: f */
        public final /* synthetic */ String f56711f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(AbstractC77646c abstractC77646c, boolean z14, String str) {
            super(2);
            this.f56709d = abstractC77646c;
            this.f56710e = z14;
            this.f56711f = str;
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
                C3049b.m12472S(-1318986034, i14, -1, "com.expediagroup.egds.components.core.composables.PinIconWithSaved.<anonymous>.<anonymous> (EGDSMapPin.kt:235)");
            }
            AbstractC77646c abstractC77646c = this.f56709d;
            if (abstractC77646c instanceof InterfaceC77647d) {
                interfaceC3048a.mo12271u(-1477237551);
                C18425f0.m45878c(this.f56710e, (InterfaceC77647d) this.f56709d, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (abstractC77646c instanceof InterfaceC77658o) {
                interfaceC3048a.mo12271u(-1477235720);
                C18425f0.m45880e(this.f56711f, this.f56710e, this.f56709d, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1477233893);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC77646c f56712d;

        /* renamed from: e */
        public final /* synthetic */ String f56713e;

        /* renamed from: f */
        public final /* synthetic */ boolean f56714f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56715g;

        /* renamed from: h */
        public final /* synthetic */ int f56716h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(AbstractC77646c abstractC77646c, String str, boolean z14, boolean z15, int i14) {
            super(2);
            this.f56712d = abstractC77646c;
            this.f56713e = str;
            this.f56714f = z14;
            this.f56715g = z15;
            this.f56716h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18425f0.m45879d(this.f56712d, this.f56713e, this.f56714f, this.f56715g, interfaceC3048a, C53512x1.m167679a(this.f56716h | 1));
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56717d;

        /* renamed from: e */
        public final /* synthetic */ boolean f56718e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC77646c f56719f;

        /* renamed from: g */
        public final /* synthetic */ int f56720g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z14, AbstractC77646c abstractC77646c, int i14) {
            super(2);
            this.f56717d = str;
            this.f56718e = z14;
            this.f56719f = abstractC77646c;
            this.f56720g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18425f0.m45880e(this.f56717d, this.f56718e, this.f56719f, interfaceC3048a, C53512x1.m167679a(this.f56720g | 1));
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56721d;

        /* renamed from: e */
        public final /* synthetic */ boolean f56722e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC77646c f56723f;

        /* renamed from: g */
        public final /* synthetic */ int f56724g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, boolean z14, AbstractC77646c abstractC77646c, int i14) {
            super(2);
            this.f56721d = str;
            this.f56722e = z14;
            this.f56723f = abstractC77646c;
            this.f56724g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18425f0.m45880e(this.f56721d, this.f56722e, this.f56723f, interfaceC3048a, C53512x1.m167679a(this.f56724g | 1));
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f56725d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC77646c f56726e;

        /* renamed from: f */
        public final /* synthetic */ int f56727f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Modifier modifier, AbstractC77646c abstractC77646c, int i14) {
            super(2);
            this.f56725d = modifier;
            this.f56726e = abstractC77646c;
            this.f56727f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18425f0.m45881f(this.f56725d, this.f56726e, interfaceC3048a, C53512x1.m167679a(this.f56727f | 1));
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$o */
    public static final class o extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f56728d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(long j14) {
            super(1);
            this.f56728d = j14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53926b.f216185a.m168945h(semantics, this.f56728d);
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$p */
    public static final class p extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f56729d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(long j14) {
            super(1);
            this.f56729d = j14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53926b.f216185a.m168944g(semantics, this.f56729d);
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f56730d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC77646c f56731e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56732f;

        /* renamed from: g */
        public final /* synthetic */ int f56733g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(boolean z14, AbstractC77646c abstractC77646c, Modifier modifier, int i14) {
            super(2);
            this.f56730d = z14;
            this.f56731e = abstractC77646c;
            this.f56732f = modifier;
            this.f56733g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18425f0.m45882g(this.f56730d, this.f56731e, this.f56732f, interfaceC3048a, C53512x1.m167679a(this.f56733g | 1));
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f56734d;

        /* renamed from: e */
        public final /* synthetic */ String f56735e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC77646c f56736f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56737g;

        /* renamed from: h */
        public final /* synthetic */ int f56738h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(boolean z14, String str, AbstractC77646c abstractC77646c, boolean z15, int i14) {
            super(2);
            this.f56734d = z14;
            this.f56735e = str;
            this.f56736f = abstractC77646c;
            this.f56737g = z15;
            this.f56738h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18425f0.m45883h(this.f56734d, this.f56735e, this.f56736f, this.f56737g, interfaceC3048a, C53512x1.m167679a(this.f56738h | 1));
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$s */
    public static final class s extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56739d;

        /* renamed from: e */
        public final /* synthetic */ String f56740e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56741f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC77646c f56742g;

        /* renamed from: h */
        public final /* synthetic */ boolean f56743h;

        /* renamed from: i */
        public final /* synthetic */ int f56744i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(String str, String str2, Modifier modifier, AbstractC77646c abstractC77646c, boolean z14, int i14) {
            super(2);
            this.f56739d = str;
            this.f56740e = str2;
            this.f56741f = modifier;
            this.f56742g = abstractC77646c;
            this.f56743h = z14;
            this.f56744i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18425f0.m45884i(this.f56739d, this.f56740e, this.f56741f, this.f56742g, this.f56743h, interfaceC3048a, C53512x1.m167679a(this.f56744i | 1));
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$t */
    public static final class t extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C42759h f56745d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(C42759h c42759h) {
            super(1);
            this.f56745d = c42759h;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f drawBehind) {
            Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
            C42759h c42759h = this.f56745d;
            InterfaceC3162d0 interfaceC3162d0Mo77857b = drawBehind.getDrawContext().mo77857b();
            InterfaceC3187j1 interfaceC3187j1M13418a = C3189k.m13418a();
            Paint internalPaint = interfaceC3187j1M13418a.getInternalPaint();
            internalPaint.setColor(ColorKt.m279789toArgb8_81llA(Color.INSTANCE.m13137g()));
            internalPaint.setShadowLayer(drawBehind.mo6765w1(C42759h.m134762p(C18425f0.f56676b.getBlurRadius())), drawBehind.mo6765w1(C42759h.m134762p(C21061g.m61896m(C18425f0.f56676b.getOffset()))), drawBehind.mo6765w1(C42759h.m134762p(C21061g.m61897n(C18425f0.f56676b.getOffset()))), ColorKt.m279789toArgb8_81llA(C18425f0.f56676b.getColor()));
            if (c42759h != null) {
                interfaceC3162d0Mo77857b.mo13215z(0.0f, 0.0f, C21067m.m61968i(drawBehind.mo77893d()), C21067m.m61966g(drawBehind.mo77893d()), drawBehind.mo6765w1(c42759h.m134769v()), drawBehind.mo6765w1(c42759h.m134769v()), interfaceC3187j1M13418a);
                return;
            }
            InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
            interfaceC3195l1M13537a.mo13465b(C21067m.m61968i(drawBehind.mo77893d()), 0.0f);
            interfaceC3195l1M13537a.mo13465b(C21067m.m61968i(drawBehind.mo77893d()) / 2.0f, C21067m.m61966g(drawBehind.mo77893d()));
            interfaceC3195l1M13537a.mo13465b(0.0f, 0.0f);
            interfaceC3195l1M13537a.close();
            C3183i1.m13371b(interfaceC3162d0Mo77857b, new AbstractC3179h1.a(interfaceC3195l1M13537a), interfaceC3187j1M13418a);
        }
    }

    /* compiled from: EGDSMapPin.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/graphics/l1;", "Ld1/m;", "size", "Ll2/t;", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/l1;JLl2/t;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.f0$u */
    public static final class u extends Lambda implements Function3<InterfaceC3195l1, C21067m, EnumC42771t, Unit> {

        /* renamed from: d */
        public static final u f56746d = new u();

        public u() {
            super(3);
        }

        /* renamed from: a */
        public final void m45900a(@NotNull InterfaceC3195l1 $receiver, long j14, @NotNull EnumC42771t enumC42771t) {
            Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
            Intrinsics.checkNotNullParameter(enumC42771t, "<anonymous parameter 1>");
            $receiver.mo13465b(C21067m.m61968i(j14), 0.0f);
            $receiver.mo13465b(C21067m.m61968i(j14) / 2.0f, C21067m.m61966g(j14));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3195l1 interfaceC3195l1, C21067m c21067m, EnumC42771t enumC42771t) {
            m45900a(interfaceC3195l1, c21067m.getPackedValue(), enumC42771t);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0139  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45876a(androidx.compose.p019ui.Modifier r38, java.lang.CharSequence r39, java.lang.CharSequence r40, @org.jetbrains.annotations.NotNull vc3.AbstractC77646c r41, boolean r42, boolean r43, java.lang.String r44, java.lang.String r45, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, int r48, int r49) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1039
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18425f0.m45876a(androidx.compose.ui.Modifier, java.lang.CharSequence, java.lang.CharSequence, vc3.c, boolean, boolean, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m45877b(Modifier modifier, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(579895710);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(579895710, i15, -1, "com.expediagroup.egds.components.core.composables.ObfuscatedArea (EGDSMapPin.kt:174)");
            }
            C18516a c18516a = C18516a.f60310a;
            int i16 = C18516a.f60311b;
            long jM47090Nh = c18516a.m47090Nh(interfaceC3048aMo12172C, i16);
            long jM47064Mh = c18516a.m47064Mh(interfaceC3048aMo12172C, i16);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c18518c.m48205M2(interfaceC3048aMo12172C, i17));
            interfaceC3048aMo12172C.mo12271u(1825734912);
            float fM45894s = C42759h.m134764r(f14, C42759h.INSTANCE.m134772c()) ? m45894s(interfaceC3048aMo12172C, 0) : C42759h.m134762p(2 * f14);
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7348k = C1998d1.m7348k(C1882e.m6777c(BorderKt.m6643e(C2043r1.m7587v(modifier, fM45894s), C1962k.m7183a(c18518c.m48221O2(interfaceC3048aMo12172C, i17), jM47090Nh), roundedCornerShapeM8720d), jM47064Mh, roundedCornerShapeM8720d), c18518c.m48128C5(interfaceC3048aMo12172C, i17));
            interfaceC3048aMo12172C.mo12271u(1825751017);
            boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(jM47090Nh) | interfaceC3048aMo12172C.mo12286z(jM47064Mh);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new e(jM47090Nh, jM47064Mh);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            BoxKt.m7200a(C77028m.m241498f(modifierM7348k, false, (Function1) objMo12199O, 1, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(modifier, f14, i14));
        }
    }

    /* renamed from: c */
    public static final void m45878c(boolean z14, InterfaceC77647d interfaceC77647d, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        long jMo243593c;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-745812778);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC77647d) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-745812778, i15, -1, "com.expediagroup.egds.components.core.composables.PinIcon (EGDSMapPin.kt:260)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1424334169);
                jMo243593c = interfaceC77647d.mo243592a(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(1424335153);
                jMo243593c = interfaceC77647d.mo243593c(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            long j14 = jMo243593c;
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(interfaceC77647d.getIcon(), interfaceC3048aMo12172C, 0);
            C3186j0 c3186j0M13415c = C3186j0.Companion.m13415c(C3186j0.INSTANCE, j14, 0, 2, null);
            Modifier modifierM7580o = C2043r1.m7580o(C3519q2.m15206a(Modifier.INSTANCE, "mapPinIcon"), C18518c.f60317a.m48362g2(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12271u(1424344868);
            boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(j14);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new g(j14);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            ImageKt.m6659a(abstractC31158cM223049c, null, C77028m.m241498f(modifierM7580o, false, (Function1) objMo12199O, 1, null), null, null, 0.0f, c3186j0M13415c, interfaceC3048aMo12172C, 56, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(z14, interfaceC77647d, i14));
        }
    }

    /* renamed from: d */
    public static final void m45879d(AbstractC77646c abstractC77646c, String str, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        long jMo243577f;
        long jMo243584m;
        float fMo243585n;
        int i16;
        float fM134762p;
        long j14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1170708656);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC77646c) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1170708656, i15, -1, "com.expediagroup.egds.components.core.composables.PinIconWithSaved (EGDSMapPin.kt:205)");
            }
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(411556880);
                jMo243577f = abstractC77646c.mo243588q(interfaceC3048aMo12172C, i15 & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(411558056);
                jMo243577f = abstractC77646c.mo243577f(interfaceC3048aMo12172C, i15 & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(411559986);
                jMo243584m = abstractC77646c.mo243590s(interfaceC3048aMo12172C, i15 & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(411561226);
                jMo243584m = abstractC77646c.mo243584m(interfaceC3048aMo12172C, i15 & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(411563218);
                fMo243585n = abstractC77646c.mo243591t(interfaceC3048aMo12172C, i15 & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(411564458);
                fMo243585n = abstractC77646c.mo243585n(interfaceC3048aMo12172C, i15 & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = (!z14 || abstractC77646c.mo243586o()) ? 0 : 2;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, C42759h.m134762p(i17), 0.0f, 11, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c18518c.m48205M2(interfaceC3048aMo12172C, i18));
            BorderStroke borderStrokeM7183a = C1962k.m7183a(fMo243585n, jMo243584m);
            interfaceC3048aMo12172C.mo12271u(1346928536);
            if (abstractC77646c.getHasTail()) {
                fM134762p = c18518c.m48300Y2(interfaceC3048aMo12172C, i18);
                i16 = i15;
            } else {
                i16 = i15;
                fM134762p = C42759h.m134762p(0);
            }
            float f14 = fM134762p;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, f14, 7, null), "mapPinBackground");
            interfaceC3048aMo12172C.mo12271u(1346933396);
            boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(jMo243577f) | interfaceC3048aMo12172C.mo12286z(jMo243584m) | interfaceC3048aMo12172C.mo12277w(fMo243585n);
            float f15 = fMo243585n;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                j14 = jMo243577f;
                objMo12199O = new i(j14, jMo243584m, f15);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            } else {
                j14 = jMo243577f;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            int i19 = i16 & 14;
            C2774l3.m10993a(m45896u(C2043r1.m7566a(modifierM241498f, abstractC77646c.mo243587p(interfaceC3048aMo12172C, i19), abstractC77646c.mo243587p(interfaceC3048aMo12172C, i19)), C42759h.m134760k(c18518c.m48205M2(interfaceC3048aMo12172C, i18))), roundedCornerShapeM8720d, j14, 0L, borderStrokeM7183a, 0.0f, C76975c.m241308e(-1318986034, true, new j(abstractC77646c, z15, str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 40);
            interfaceC3048aMo12172C.mo12271u(1346951858);
            if (abstractC77646c.mo243578g() && z14) {
                m45881f(c2024l.mo7508d(C2043r1.m7587v(companion, c18518c.m48293X2(interfaceC3048aMo12172C, i18)), companion2.m12811n()), abstractC77646c, interfaceC3048aMo12172C, (i16 << 3) & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1346960080);
            if (abstractC77646c.getHasTail()) {
                m45882g(z15, abstractC77646c, c2024l.mo7508d(companion, companion2.m12799b()), interfaceC3048aMo12172C, ((i16 >> 9) & 14) | ((i16 << 3) & 112));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k(abstractC77646c, str, z14, z15, i14));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static final void m45880e(@NotNull String text, boolean z14, @NotNull AbstractC77646c pinType, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        long jMo243595d;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(pinType, "pinType");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(939143246);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pinType) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(939143246, i15, -1, "com.expediagroup.egds.components.core.composables.PinLabel (EGDSMapPin.kt:301)");
            }
            if (!(pinType instanceof InterfaceC77658o)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new l(text, z14, pinType, i14));
                    return;
                }
                return;
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-508304551);
                jMo243595d = ((InterfaceC77658o) pinType).mo243594b(interfaceC3048aMo12172C, 0);
            } else {
                interfaceC3048aMo12172C.mo12271u(-508303471);
                jMo243595d = ((InterfaceC77658o) pinType).mo243595d(interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            TextStyle textStyleMo243596e = ((InterfaceC77658o) pinType).mo243596e(interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "mapPinLabel");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(text, C2043r1.m7563G(C1998d1.m7349l(modifierM15206a, c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48517z5(interfaceC3048aMo12172C, i16)), null, false, 3, null), jMo243595d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleMo243596e, interfaceC3048a2, i15 & 14, 0, 65528);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new m(text, z14, pinType, i14));
        }
    }

    /* renamed from: f */
    public static final void m45881f(Modifier modifier, AbstractC77646c abstractC77646c, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Modifier modifier2 = modifier;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1995739632);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC77646c) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1995739632, i15, -1, "com.expediagroup.egds.components.core.composables.PinSavedIcon (EGDSMapPin.kt:277)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(!abstractC77646c.mo243586o() ? C2066z0.m7643d(modifier2, C42759h.m134762p(3), C42759h.m134762p(-2)) : modifier2, "pinSavedIcon");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C18426f1 c18426f1 = C18426f1.f56747a;
            AbstractC31158c abstractC31158cM45901a = c18426f1.m45901a(interfaceC3048aMo12172C, 8);
            C3186j0.Companion companion2 = C3186j0.INSTANCE;
            C18516a c18516a = C18516a.f60310a;
            int i16 = C18516a.f60311b;
            int i17 = ((i15 << 6) & 896) | 56;
            ImageKt.m6659a(abstractC31158cM45901a, null, modifier2, null, null, 0.0f, C3186j0.Companion.m13415c(companion2, c18516a.m47724li(interfaceC3048aMo12172C, i16), 0, 2, null), interfaceC3048aMo12172C, i17, 56);
            modifier2 = modifier;
            ImageKt.m6659a(c18426f1.m45902b(interfaceC3048aMo12172C, 8), null, modifier2, null, null, 0.0f, C3186j0.Companion.m13415c(companion2, c18516a.m47697ki(interfaceC3048aMo12172C, i16), 0, 2, null), interfaceC3048aMo12172C, i17, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new n(modifier2, abstractC77646c, i14));
        }
    }

    /* renamed from: g */
    public static final void m45882g(boolean z14, AbstractC77646c abstractC77646c, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        long jMo243584m;
        long jMo243577f;
        float fMo243585n;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2034733968);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC77646c) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2034733968, i15, -1, "com.expediagroup.egds.components.core.composables.PinTail (EGDSMapPin.kt:387)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1737354360);
                jMo243584m = abstractC77646c.mo243590s(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(1737355600);
                jMo243584m = abstractC77646c.mo243584m(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1737358006);
                jMo243577f = abstractC77646c.mo243588q(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(1737359182);
                jMo243577f = abstractC77646c.mo243577f(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1737361176);
                fMo243585n = abstractC77646c.mo243591t(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(1737362416);
                fMo243585n = abstractC77646c.mo243585n(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7644e = C2066z0.m7644e(modifier, 0.0f, C42759h.m134762p(-1.0f), 1, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            long j14 = jMo243577f;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7644e);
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
            C2327c c2327c = f56675a;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion3, "pinTailShadow");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM45897v = m45897v(C2043r1.m7557A(C2043r1.m7574i(modifierM15206a, c18518c.m48300Y2(interfaceC3048aMo12172C, i16)), c18518c.m48307Z2(interfaceC3048aMo12172C, i16)), null, 1, null);
            interfaceC3048aMo12172C.mo12271u(1987656934);
            boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(jMo243584m);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new o(jMo243584m);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM45897v, false, (Function1) objMo12199O, 1, null);
            C18411c c18411c = C18411c.f56449a;
            C2774l3.m10993a(modifierM241498f, c2327c, jMo243584m, 0L, null, 0.0f, c18411c.m45793a(), interfaceC3048aMo12172C, 1572912, 56);
            Modifier modifierM7644e2 = C2066z0.m7644e(C2043r1.m7557A(C2043r1.m7574i(c2024l.mo7508d(C3519q2.m15206a(companion3, "pinTail"), companion.m12810m()), c18518c.m48300Y2(interfaceC3048aMo12172C, i16)), c18518c.m48307Z2(interfaceC3048aMo12172C, i16)), 0.0f, C42759h.m134762p(C42759h.m134762p(-fMo243585n) * 2), 1, null);
            interfaceC3048aMo12172C.mo12271u(1987674298);
            boolean zMo12286z2 = interfaceC3048aMo12172C.mo12286z(j14);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new p(j14);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2774l3.m10993a(C77028m.m241498f(modifierM7644e2, false, (Function1) objMo12199O2, 1, null), c2327c, j14, 0L, null, 0.0f, c18411c.m45794b(), interfaceC3048aMo12172C, 1572912, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new q(z14, abstractC77646c, modifier, i14));
        }
    }

    /* renamed from: h */
    public static final void m45883h(boolean z14, String str, AbstractC77646c abstractC77646c, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        long jM47563fi;
        TextStyle textStyleM228507l0;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(655061506);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC77646c) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(655061506, i15, -1, "com.expediagroup.egds.components.core.composables.ProductLabelsText (EGDSMapPin.kt:351)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(195674079);
                if (z15) {
                    interfaceC3048aMo12172C.mo12271u(195674795);
                    jM47563fi = abstractC77646c.mo243589r(interfaceC3048aMo12172C, (i15 >> 6) & 14);
                } else {
                    interfaceC3048aMo12172C.mo12271u(195675939);
                    jM47563fi = abstractC77646c.mo243583l(interfaceC3048aMo12172C, (i15 >> 6) & 14);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(195677208);
                jM47563fi = C18516a.f60310a.m47563fi(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            }
            long j14 = jM47563fi;
            String str2 = z14 ? "mapFocalLabel" : "mapFocalSubLabel";
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(195682526);
                textStyleM228507l0 = abstractC77646c.mo243582k(interfaceC3048aMo12172C, (i15 >> 6) & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(195683507);
                textStyleM228507l0 = C72522f.f292892a.m228507l0(interfaceC3048aMo12172C, C72522f.f292893b);
            }
            interfaceC3048aMo12172C.mo12262r();
            TextStyle textStyleM257796c = TextStyle.m257796c(textStyleM228507l0, j14, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, C26248j.f95199a, 0, 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16236542, null);
            interfaceC3048aMo12172C.mo12271u(195689660);
            float fMo6765w1 = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6765w1(C18518c.f60317a.m48213N2(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12262r();
            float f14 = fMo6765w1 * 2;
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, str2), 0.0f, 0.0f, C42759h.m134762p(5), 0.0f, 11, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            int i16 = (i15 >> 3) & 14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m257796c(textStyleM257796c, C18516a.f60310a.m47012Kh(interfaceC3048aMo12172C, C18516a.f60311b), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, f56676b, new Stroke(f14, 0.0f, 0, 0, null, 30, null), 0, 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16228350, null), interfaceC3048a2, i16, 0, 65534);
            C2711a4.m10603b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM257796c, interfaceC3048a2, i16, 0, 65534);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new r(z14, str, abstractC77646c, z15, i14));
        }
    }

    /* renamed from: i */
    public static final void m45884i(String str, String str2, Modifier modifier, AbstractC77646c abstractC77646c, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1215305797);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC77646c) ? 2048 : 1024;
        }
        if ((57344 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((46811 & i15) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1215305797, i15, -1, "com.expediagroup.egds.components.core.composables.TextLabelAndSubLabel (EGDSMapPin.kt:324)");
            }
            if (abstractC77646c.mo243579h()) {
                Modifier modifierM7644e = C2066z0.m7644e(modifier, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7644e);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                int i16 = i15 >> 3;
                int i17 = i16 & 896;
                int i18 = i16 & 7168;
                m45883h(true, str, abstractC77646c, z14, interfaceC3048aMo12172C, ((i15 << 3) & 112) | 6 | i17 | i18);
                interfaceC3048aMo12172C.mo12271u(505037148);
                if (abstractC77646c.mo243580i() && str2.length() > 0) {
                    m45883h(false, str2, abstractC77646c, z14, interfaceC3048aMo12172C, (i15 & 112) | 6 | i17 | i18);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new s(str, str2, modifier, abstractC77646c, z14, i14));
        }
    }

    /* renamed from: r */
    public static final String m45893r(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-1076669931);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1076669931, i14, -1, "com.expediagroup.egds.components.core.composables.getDefaultContentDescription (EGDSMapPin.kt:489)");
        }
        String string = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getString(z14 ? C18376R.string.accessibility_cont_desc_role_map_pin_saved_description : C18376R.string.accessibility_cont_desc_role_map_pin_description);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return string;
    }

    @JvmName
    /* renamed from: s */
    public static final float m45894s(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2136904503);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2136904503, i14, -1, "com.expediagroup.egds.components.core.composables.<get-defaultRingDiameter> (EGDSMapPin.kt:501)");
        }
        float fM48484v4 = C18518c.f60317a.m48484v4(interfaceC3048a, C18518c.f60318b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48484v4;
    }

    @JvmName
    /* renamed from: t */
    public static final float m45895t(AbstractC77646c abstractC77646c, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(771585271);
        if (C3049b.m12463J()) {
            C3049b.m12472S(771585271, i14, -1, "com.expediagroup.egds.components.core.composables.<get-labelOffset> (EGDSMapPin.kt:496)");
        }
        C42759h c42759hM134760k = null;
        C77654k c77654k = abstractC77646c instanceof C77654k ? (C77654k) abstractC77646c : null;
        if (c77654k != null) {
            interfaceC3048a.mo12271u(1370441171);
            float fM134762p = C42759h.m134764r(c77654k.getRingRadius(), C42759h.INSTANCE.m134772c()) ? C42759h.m134762p(m45894s(interfaceC3048a, 0) / 2) : c77654k.getRingRadius();
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1370443977);
            float f14 = 2;
            float fM134762p2 = C42759h.m134761m(fM134762p, C42759h.m134762p(c77654k.mo243587p(interfaceC3048a, 0) / f14)) < 0 ? C42759h.m134762p(0) : C42759h.m134762p(-C42759h.m134762p(fM134762p - C42759h.m134762p(c77654k.mo243587p(interfaceC3048a, 0) / f14)));
            interfaceC3048a.mo12262r();
            c42759hM134760k = C42759h.m134760k(fM134762p2);
        }
        float fM134769v = c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.m134762p(0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134769v;
    }

    /* renamed from: u */
    public static final Modifier m45896u(Modifier modifier, C42759h c42759h) {
        return C3082j.m12847b(modifier, new t(c42759h));
    }

    /* renamed from: v */
    public static /* synthetic */ Modifier m45897v(Modifier modifier, C42759h c42759h, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c42759h = null;
        }
        return m45896u(modifier, c42759h);
    }
}
