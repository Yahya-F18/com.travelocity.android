package com.expediagroup.egds.components.core.composables;

import ad3.C0673b;
import ad3.EGDSRadioButtonAttributes;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import cb3.C7835a;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import hb3.C31808e;
import io.ably.lib.transport.Defaults;
import java.util.List;
import jb3.C36378g;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;

/* compiled from: EGDSRadioButtonGroup.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aY\u0010\r\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aO\u0010\u000f\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\f\u001a\u00020\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a;\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a.\u0010\u001b\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001aj\u0010#\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b!H\u0003¢\u0006\u0004\b#\u0010$\u001a!\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b&\u0010'\u001a!\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b)\u0010'\u001a!\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b+\u0010'\u001a!\u0010,\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b,\u0010'\u001aR\u00101\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u001d2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010.2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u00100\u001a\u00020/H\u0003ø\u0001\u0000¢\u0006\u0004\b1\u00102\u001a\u001f\u00104\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u001dH\u0003¢\u0006\u0004\b4\u00105\u001a\u001d\u00106\u001a\u00020\u0003*\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b6\u00107\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006;²\u0006\f\u00108\u001a\u00020\u00178\nX\u008a\u0084\u0002²\u0006\f\u0010:\u001a\u0002098\nX\u008a\u0084\u0002"}, m122960d2 = {"", "Lad3/a;", "radioButtons", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "", "onClick", "", "groupError", "Ln0/i1;", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "d", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ln0/i1;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", C20314k.a.f69536h, LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "b", "(Lad3/a;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ll2/v;", "labelLineHeight", "Ll2/h;", "radioSizing", "Ll2/d;", "density", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;JFLl2/d;)Landroidx/compose/ui/Modifier;", "", "enabled", "contentDescription", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Lkotlin/ExtensionFunctionType;", "buttonContent", "g", "(IILkotlin/jvm/functions/Function1;ZLjava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", PillElement.JSON_PROPERTY_LABEL, "j", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "suffix", "k", "description", "h", "i", "selected", "Lkotlin/Function0;", "La0/l;", "interactionSource", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLa0/l;Landroidx/compose/runtime/a;II)V", "focused", "w", "(ZZLandroidx/compose/runtime/a;I)F", "x", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;", "dotRadius", "Landroidx/compose/ui/graphics/Color;", "radioColor", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.m0 */
/* loaded from: classes7.dex */
public final class C18443m0 {

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57339d;

        /* renamed from: e */
        public final /* synthetic */ float f57340e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<Color> f57341f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<C42759h> f57342g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, float f14, InterfaceC53426d3<Color> interfaceC53426d3, InterfaceC53426d3<C42759h> interfaceC53426d32) {
            super(2);
            this.f57339d = z14;
            this.f57340e = f14;
            this.f57341f = interfaceC53426d3;
            this.f57342g = interfaceC53426d32;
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
                C3049b.m12472S(823563597, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSRadio.<anonymous> (EGDSRadioButtonGroup.kt:372)");
            }
            if (this.f57339d) {
                BoxKt.m7200a(C2043r1.m7580o(C1882e.m6777c(C1998d1.m7348k(Modifier.INSTANCE, C42759h.m134762p(this.f57340e * 2)), C18443m0.m46091e(this.f57341f), C2329e.m8723g()), C18443m0.m46092f(this.f57342g)), interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f57343d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57344e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f57345f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f57346g;

        /* renamed from: h */
        public final /* synthetic */ boolean f57347h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC0016l f57348i;

        /* renamed from: j */
        public final /* synthetic */ int f57349j;

        /* renamed from: k */
        public final /* synthetic */ int f57350k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, boolean z14, Modifier modifier, Function0<Unit> function0, boolean z15, InterfaceC0016l interfaceC0016l, int i14, int i15) {
            super(2);
            this.f57343d = f14;
            this.f57344e = z14;
            this.f57345f = modifier;
            this.f57346g = function0;
            this.f57347h = z15;
            this.f57348i = interfaceC0016l;
            this.f57349j = i14;
            this.f57350k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18443m0.m46087a(this.f57343d, this.f57344e, this.f57345f, this.f57346g, this.f57347h, this.f57348i, interfaceC3048a, C53512x1.m167679a(this.f57349j | 1), this.f57350k);
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$c */
    public static final class c extends Lambda implements Function3<ConstraintLayoutScope, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f57351d;

        /* renamed from: e */
        public final /* synthetic */ int f57352e;

        /* renamed from: f */
        public final /* synthetic */ EGDSRadioButtonAttributes f57353f;

        /* compiled from: EGDSRadioButtonGroup.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.m0$c$a */
        public static final class a extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f57354d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3662g c3662g) {
                super(1);
                this.f57354d = c3662g;
            }

            /* renamed from: a */
            public final void m46112a(@NotNull C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f57354d.getTop(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m46112a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSRadioButtonGroup.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.m0$c$b */
        public static final class b extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f57355d;

            /* renamed from: e */
            public final /* synthetic */ C3662g f57356e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C3662g c3662g, C3662g c3662g2) {
                super(1);
                this.f57355d = c3662g;
                this.f57356e = c3662g2;
            }

            /* renamed from: a */
            public final void m46113a(@NotNull C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f57355d.getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f57356e.getBottom(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m46113a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSRadioButtonGroup.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.m0$c$c, reason: collision with other inner class name */
        public static final class C89581c extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f57357d;

            /* renamed from: e */
            public final /* synthetic */ C3662g f57358e;

            /* renamed from: f */
            public final /* synthetic */ C3662g f57359f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89581c(C3662g c3662g, C3662g c3662g2, C3662g c3662g3) {
                super(1);
                this.f57357d = c3662g;
                this.f57358e = c3662g2;
                this.f57359f = c3662g3;
            }

            /* renamed from: a */
            public final void m46114a(@NotNull C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f57357d.getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f57358e.getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f57359f.getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m46114a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSRadioButtonGroup.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.m0$c$d */
        public static final class d extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f57360d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C3662g c3662g) {
                super(1);
                this.f57360d = c3662g;
            }

            /* renamed from: a */
            public final void m46115a(@NotNull C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f57360d.getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f57360d.getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m46115a(c3660f);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i14, int i15, EGDSRadioButtonAttributes eGDSRadioButtonAttributes) {
            super(3);
            this.f57351d = i14;
            this.f57352e = i15;
            this.f57353f = eGDSRadioButtonAttributes;
        }

        /* renamed from: a */
        public final void m46111a(@NotNull ConstraintLayoutScope RadioButtonContainer, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(RadioButtonContainer, "$this$RadioButtonContainer");
            if ((i14 & 14) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(RadioButtonContainer) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-31772449, i15, -1, "com.expediagroup.egds.components.core.composables.EGDSRadioButton.<anonymous> (EGDSRadioButtonGroup.kt:148)");
            }
            ConstraintLayoutScope.C3648a c3648aM15582q = RadioButtonContainer.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            C3662g c3662gM15586d = c3648aM15582q.m15586d();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1985003750);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = RadioButtonContainer.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18453r0.m46349a(c18518c.m48469t5(interfaceC3048a, i16), modifierM15580o, interfaceC3048a, 0, 0);
            float fM134762p = C42759h.m134762p(c18518c.m48515z3(interfaceC3048a, i16) * C57260b.m178530c(interfaceC3048a, 0));
            boolean z14 = this.f57351d == this.f57352e;
            boolean isEnabled = this.f57353f.getIsEnabled();
            Modifier modifierM15206a = C3519q2.m15206a(C18443m0.m46108v(companion, C72522f.f292892a.m228441A0(interfaceC3048a, C72522f.f292893b).m257827s(), fM134762p, (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())), "radioButton");
            interfaceC3048a.mo12271u(-1984968802);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15585c) | interfaceC3048a.mo12268t(c3662gM15583a);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(c3662gM15585c, c3662gM15583a);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18443m0.m46087a(fM134762p, z14, RadioButtonContainer.m15580o(modifierM15206a, c3662gM15584b, (Function1) objMo12199O2), null, isEnabled, null, interfaceC3048a, 0, 40);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion2.m12809l();
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7424e = c2008g.m7424e();
            interfaceC3048a.mo12271u(-1984956545);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12268t(c3662gM15586d) | interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new C89581c(c3662gM15583a, c3662gM15586d, c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(RadioButtonContainer.m15580o(companion, c3662gM15585c, (Function1) objMo12199O3), 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048a, i16), 0.0f, 11, null);
            EGDSRadioButtonAttributes eGDSRadioButtonAttributes = this.f57353f;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, cVarM12809l, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18443m0.m46096j(eGDSRadioButtonAttributes.getLabel(), InterfaceC2035o1.m7538e(c2038p1, companion, 0.5f, false, 2, null), interfaceC3048a, 0, 0);
            String suffix = eGDSRadioButtonAttributes.getSuffix();
            interfaceC3048a.mo12271u(1198764047);
            if (suffix != null) {
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48517z5(interfaceC3048a, i16)), interfaceC3048a, 0);
                C18443m0.m46097k(suffix, InterfaceC2035o1.m7538e(c2038p1, companion, 0.5f, false, 2, null), interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            InterfaceC3070c.c cVarM12809l2 = companion2.m12809l();
            C2008g.f fVarM7424e2 = c2008g.m7424e();
            interfaceC3048a.mo12271u(-1984926839);
            boolean zMo12268t4 = interfaceC3048a.mo12268t(c3662gM15585c);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new d(c3662gM15585c);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7352o2 = C1998d1.m7352o(RadioButtonContainer.m15580o(companion, c3662gM15586d, (Function1) objMo12199O4), 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048a, i16), 0.0f, 11, null);
            EGDSRadioButtonAttributes eGDSRadioButtonAttributes2 = this.f57353f;
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(fVarM7424e2, cVarM12809l2, interfaceC3048a, 54);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7352o2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            String description = eGDSRadioButtonAttributes2.getDescription();
            interfaceC3048a.mo12271u(1198789798);
            if (description != null) {
                C18443m0.m46094h(description, null, interfaceC3048a, 0, 2);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ConstraintLayoutScope constraintLayoutScope, InterfaceC3048a interfaceC3048a, Integer num) {
            m46111a(constraintLayoutScope, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSRadioButtonAttributes f57361d;

        /* renamed from: e */
        public final /* synthetic */ int f57362e;

        /* renamed from: f */
        public final /* synthetic */ int f57363f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Integer, Unit> f57364g;

        /* renamed from: h */
        public final /* synthetic */ int f57365h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(EGDSRadioButtonAttributes eGDSRadioButtonAttributes, int i14, int i15, Function1<? super Integer, Unit> function1, int i16) {
            super(2);
            this.f57361d = eGDSRadioButtonAttributes;
            this.f57362e = i14;
            this.f57363f = i15;
            this.f57364g = function1;
            this.f57365h = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18443m0.m46088b(this.f57361d, this.f57362e, this.f57363f, this.f57364g, interfaceC3048a, C53512x1.m167679a(this.f57365h | 1));
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$f */
    public static final class f extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f57367d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f57368e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(InterfaceC53449i1<Integer> interfaceC53449i1, Function1<? super Integer, Unit> function1) {
            super(1);
            this.f57367d = interfaceC53449i1;
            this.f57368e = function1;
        }

        /* renamed from: a */
        public final void m46117a(int i14) {
            this.f57367d.setValue(Integer.valueOf(i14));
            this.f57368e.invoke(Integer.valueOf(i14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m46117a(num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSRadioButtonAttributes> f57369d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57370e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f57371f;

        /* renamed from: g */
        public final /* synthetic */ String f57372g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Integer> f57373h;

        /* renamed from: i */
        public final /* synthetic */ int f57374i;

        /* renamed from: j */
        public final /* synthetic */ int f57375j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(List<EGDSRadioButtonAttributes> list, Modifier modifier, Function1<? super Integer, Unit> function1, String str, InterfaceC53449i1<Integer> interfaceC53449i1, int i14, int i15) {
            super(2);
            this.f57369d = list;
            this.f57370e = modifier;
            this.f57371f = function1;
            this.f57372g = str;
            this.f57373h = interfaceC53449i1;
            this.f57374i = i14;
            this.f57375j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18443m0.m46090d(this.f57369d, this.f57370e, this.f57371f, this.f57372g, this.f57373h, interfaceC3048a, C53512x1.m167679a(this.f57374i | 1), this.f57375j);
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$h */
    public static final class h extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final h f57376d = new h();

        public h() {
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
            C77035t.m241666u0(semantics, "EGDSRadioButtonGroup");
            C77035t.m241624Z(semantics);
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSRadioButtonAttributes> f57377d;

        /* renamed from: e */
        public final /* synthetic */ int f57378e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f57379f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f57380g;

        /* renamed from: h */
        public final /* synthetic */ String f57381h;

        /* renamed from: i */
        public final /* synthetic */ int f57382i;

        /* renamed from: j */
        public final /* synthetic */ int f57383j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(List<EGDSRadioButtonAttributes> list, int i14, Function1<? super Integer, Unit> function1, Modifier modifier, String str, int i15, int i16) {
            super(2);
            this.f57377d = list;
            this.f57378e = i14;
            this.f57379f = function1;
            this.f57380g = modifier;
            this.f57381h = str;
            this.f57382i = i15;
            this.f57383j = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18443m0.m46089c(this.f57377d, this.f57378e, this.f57379f, this.f57380g, this.f57381h, interfaceC3048a, C53512x1.m167679a(this.f57382i | 1), this.f57383j);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$j */
    public static final class j extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f57384d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C3673l0 c3673l0) {
            super(1);
            this.f57384d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f57384d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f57385d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f57386e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f57387f;

        /* renamed from: g */
        public final /* synthetic */ Function3 f57388g;

        /* renamed from: h */
        public final /* synthetic */ int f57389h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, Function3 function3, int i15) {
            super(2);
            this.f57386e = constraintLayoutScope;
            this.f57387f = function0;
            this.f57388g = function3;
            this.f57389h = i15;
            this.f57385d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f57386e.getHelpersHashCode();
            this.f57386e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f57386e;
            interfaceC3048a.mo12271u(196901307);
            this.f57388g.invoke(constraintLayoutScope, interfaceC3048a, Integer.valueOf(ConstraintLayoutScope.f20191i | 8 | ((this.f57389h >> 15) & 112)));
            interfaceC3048a.mo12262r();
            if (this.f57386e.getHelpersHashCode() != helpersHashCode) {
                this.f57387f.invoke();
            }
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$l */
    public static final class l extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Unit> f57390d;

        /* renamed from: e */
        public final /* synthetic */ int f57391e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(Function1<? super Integer, Unit> function1, int i14) {
            super(0);
            this.f57390d = function1;
            this.f57391e = i14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f57390d.invoke(Integer.valueOf(this.f57391e));
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f57392d;

        /* renamed from: e */
        public final /* synthetic */ int f57393e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f57394f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57395g;

        /* renamed from: h */
        public final /* synthetic */ String f57396h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f57397i;

        /* renamed from: j */
        public final /* synthetic */ Function3<ConstraintLayoutScope, InterfaceC3048a, Integer, Unit> f57398j;

        /* renamed from: k */
        public final /* synthetic */ int f57399k;

        /* renamed from: l */
        public final /* synthetic */ int f57400l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(int i14, int i15, Function1<? super Integer, Unit> function1, boolean z14, String str, Modifier modifier, Function3<? super ConstraintLayoutScope, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i16, int i17) {
            super(2);
            this.f57392d = i14;
            this.f57393e = i15;
            this.f57394f = function1;
            this.f57395g = z14;
            this.f57396h = str;
            this.f57397i = modifier;
            this.f57398j = function3;
            this.f57399k = i16;
            this.f57400l = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18443m0.m46093g(this.f57392d, this.f57393e, this.f57394f, this.f57395g, this.f57396h, this.f57397i, this.f57398j, interfaceC3048a, C53512x1.m167679a(this.f57399k | 1), this.f57400l);
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57401d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57402e;

        /* renamed from: f */
        public final /* synthetic */ int f57403f;

        /* renamed from: g */
        public final /* synthetic */ int f57404g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str, Modifier modifier, int i14, int i15) {
            super(2);
            this.f57401d = str;
            this.f57402e = modifier;
            this.f57403f = i14;
            this.f57404g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18443m0.m46094h(this.f57401d, this.f57402e, interfaceC3048a, C53512x1.m167679a(this.f57403f | 1), this.f57404g);
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f57405d;

        /* renamed from: e */
        public final /* synthetic */ String f57406e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Modifier modifier, String str) {
            super(2);
            this.f57405d = modifier;
            this.f57406e = str;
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
                C3049b.m12472S(697160268, i14, -1, "com.expediagroup.egds.components.core.composables.RadioButtonGroupError.<anonymous> (EGDSRadioButtonGroup.kt:323)");
            }
            long jM2104e = C0673b.f3229a.m2104e(interfaceC3048a, 6);
            TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228535z0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0);
            int iM99530f = C33519j.INSTANCE.m99530f();
            C2711a4.m10603b(this.f57406e, C3519q2.m15206a(this.f57405d, "radioButtonGroupError"), jM2104e, 0L, null, null, null, 0L, null, C33519j.m99518h(iM99530f), 0L, 0, false, 0, 0, null, textStyleM32277c, interfaceC3048a, 0, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57407d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57408e;

        /* renamed from: f */
        public final /* synthetic */ int f57409f;

        /* renamed from: g */
        public final /* synthetic */ int f57410g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(String str, Modifier modifier, int i14, int i15) {
            super(2);
            this.f57407d = str;
            this.f57408e = modifier;
            this.f57409f = i14;
            this.f57410g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18443m0.m46095i(this.f57407d, this.f57408e, interfaceC3048a, C53512x1.m167679a(this.f57409f | 1), this.f57410g);
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57411d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57412e;

        /* renamed from: f */
        public final /* synthetic */ int f57413f;

        /* renamed from: g */
        public final /* synthetic */ int f57414g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(String str, Modifier modifier, int i14, int i15) {
            super(2);
            this.f57411d = str;
            this.f57412e = modifier;
            this.f57413f = i14;
            this.f57414g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18443m0.m46096j(this.f57411d, this.f57412e, interfaceC3048a, C53512x1.m167679a(this.f57413f | 1), this.f57414g);
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57415d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57416e;

        /* renamed from: f */
        public final /* synthetic */ int f57417f;

        /* renamed from: g */
        public final /* synthetic */ int f57418g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str, Modifier modifier, int i14, int i15) {
            super(2);
            this.f57415d = str;
            this.f57416e = modifier;
            this.f57417f = i14;
            this.f57418g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18443m0.m46097k(this.f57415d, this.f57416e, interfaceC3048a, C53512x1.m167679a(this.f57417f | 1), this.f57418g);
        }
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$s */
    public static final class s extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57419d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(String str) {
            super(1);
            this.f57419d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, this.f57419d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0246  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46087a(float r37, boolean r38, androidx.compose.p019ui.Modifier r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, boolean r41, p002a0.InterfaceC0016l r42, androidx.compose.runtime.InterfaceC3048a r43, int r44, int r45) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18443m0.m46087a(float, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, boolean, a0.l, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m46088b(EGDSRadioButtonAttributes eGDSRadioButtonAttributes, int i14, int i15, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i16) {
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-511511815);
        if ((i16 & 14) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(eGDSRadioButtonAttributes) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 896) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 256 : 128;
        }
        if ((i16 & 7168) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i17 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-511511815, i17, -1, "com.expediagroup.egds.components.core.composables.EGDSRadioButton (EGDSRadioButtonGroup.kt:139)");
            }
            int i18 = i17 >> 3;
            m46093g(i14, i15, function1, eGDSRadioButtonAttributes.getIsEnabled(), eGDSRadioButtonAttributes.getContentDescription(), eGDSRadioButtonAttributes.getModifier(), C76975c.m241308e(-31772449, true, new c(i14, i15, eGDSRadioButtonAttributes), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i18 & 14) | 1572864 | (i18 & 112) | (i18 & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(eGDSRadioButtonAttributes, i14, i15, function1, i16));
        }
    }

    /* renamed from: c */
    public static final void m46089c(@NotNull List<EGDSRadioButtonAttributes> radioButtons, int i14, @NotNull Function1<? super Integer, Unit> function1, Modifier modifier, String str, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        Intrinsics.checkNotNullParameter(radioButtons, "radioButtons");
        Function1<? super Integer, Unit> onClick = function1;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-514429844);
        Modifier modifier2 = (i16 & 8) != 0 ? Modifier.INSTANCE : modifier;
        String str2 = (i16 & 16) != 0 ? null : str;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-514429844, i15, -1, "com.expediagroup.egds.components.core.composables.EGDSRadioButtonGroup (EGDSRadioButtonGroup.kt:111)");
        }
        Modifier modifierM241498f = C77028m.m241498f(modifier2, false, h.f57376d, 1, null);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
        interfaceC3048aMo12172C.mo12271u(-742716576);
        if (str2 != null) {
            m46095i(str2, null, interfaceC3048aMo12172C, 0, 2);
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12271u(-742712901);
        int i17 = 0;
        for (Object obj : radioButtons) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                C41063f.m123537x();
            }
            m46088b((EGDSRadioButtonAttributes) obj, i17, i14, onClick, interfaceC3048aMo12172C, (i15 << 3) & 8064);
            onClick = function1;
            i17 = i18;
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(radioButtons, i14, function1, modifier2, str2, i15, i16));
        }
    }

    @Deprecated
    /* renamed from: d */
    public static final void m46090d(@NotNull List<EGDSRadioButtonAttributes> radioButtons, Modifier modifier, Function1<? super Integer, Unit> function1, String str, InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC53449i1<Integer> interfaceC53449i12;
        Intrinsics.checkNotNullParameter(radioButtons, "radioButtons");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-526734494);
        Modifier modifier2 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        Function1<? super Integer, Unit> function12 = (i15 & 4) != 0 ? e.f57366d : function1;
        String str2 = (i15 & 8) != 0 ? null : str;
        if ((i15 & 16) != 0) {
            interfaceC3048aMo12172C.mo12271u(-34158744);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(-1, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
        } else {
            interfaceC53449i12 = interfaceC53449i1;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-526734494, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSRadioButtonGroup (EGDSRadioButtonGroup.kt:91)");
        }
        int iIntValue = interfaceC53449i12.getValue().intValue();
        interfaceC3048aMo12172C.mo12271u(-34153519);
        boolean z14 = ((((i14 & 57344) ^ 24576) > 16384 && interfaceC3048aMo12172C.mo12268t(interfaceC53449i12)) || (i14 & 24576) == 16384) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048aMo12172C.mo12268t(function12)) || (i14 & 384) == 256);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new f(interfaceC53449i12, function12);
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12262r();
        m46089c(radioButtons, iIntValue, (Function1) objMo12199O2, modifier2, str2, interfaceC3048aMo12172C, ((i14 << 6) & 7168) | 8 | (57344 & (i14 << 3)), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(radioButtons, modifier2, function12, str2, interfaceC53449i12, i14, i15));
        }
    }

    /* renamed from: e */
    public static final long m46091e(InterfaceC53426d3<Color> interfaceC53426d3) {
        return interfaceC53426d3.getValue().getValue();
    }

    /* renamed from: f */
    public static final float m46092f(InterfaceC53426d3<C42759h> interfaceC53426d3) {
        return interfaceC53426d3.getValue().m134769v();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46093g(int r22, int r23, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r24, boolean r25, java.lang.String r26, androidx.compose.p019ui.Modifier r27, kotlin.jvm.functions.Function3<? super androidx.constraintlayout.compose.ConstraintLayoutScope, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18443m0.m46093g(int, int, kotlin.jvm.functions.Function1, boolean, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46094h(java.lang.String r26, androidx.compose.p019ui.Modifier r27, androidx.compose.runtime.InterfaceC3048a r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18443m0.m46094h(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final void m46095i(String str, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1278485153);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1278485153, i16, -1, "com.expediagroup.egds.components.core.composables.RadioButtonGroupError (EGDSRadioButtonGroup.kt:321)");
            }
            C31808e.m94417a(modifier, C76975c.m241308e(697160268, true, new o(modifier, str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new p(str, modifier, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46096j(java.lang.String r26, androidx.compose.p019ui.Modifier r27, androidx.compose.runtime.InterfaceC3048a r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18443m0.m46096j(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46097k(java.lang.String r26, androidx.compose.p019ui.Modifier r27, androidx.compose.runtime.InterfaceC3048a r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18443m0.m46097k(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Modifier m46108v(Modifier modifier, long j14, float f14, InterfaceC42755d interfaceC42755d) {
        return C2066z0.m7644e(modifier, 0.0f, C42759h.m134762p(C36378g.m108774a(j14, interfaceC42755d) - C42759h.m134762p(f14 / 2.0f)), 1, null);
    }

    /* renamed from: w */
    public static final float m46109w(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48110A3;
        interfaceC3048a.mo12271u(123641710);
        if (C3049b.m12463J()) {
            C3049b.m12472S(123641710, i14, -1, "com.expediagroup.egds.components.core.composables.radioBorderWidth (EGDSRadioButtonGroup.kt:384)");
        }
        if (z14 && z15) {
            interfaceC3048a.mo12271u(-114898488);
            fM48110A3 = C18518c.f60317a.m48507y3(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (z14) {
            interfaceC3048a.mo12271u(-114896342);
            fM48110A3 = C18518c.f60317a.m48499x3(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(-114894166);
            fM48110A3 = C18518c.f60317a.m48118B3(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-114892084);
            fM48110A3 = C18518c.f60317a.m48110A3(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48110A3;
    }

    /* renamed from: x */
    public static final Modifier m46110x(Modifier modifier, String str) {
        Modifier modifierM241495c;
        return (str == null || (modifierM241495c = C77028m.m241495c(modifier, new s(str))) == null) ? modifier : modifierM241495c;
    }

    /* compiled from: EGDSRadioButtonGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.m0$e */
    public static final class e extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public static final e f57366d = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m46116a(num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m46116a(int i14) {
        }
    }
}
