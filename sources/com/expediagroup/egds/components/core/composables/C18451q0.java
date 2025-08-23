package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import android.content.res.Resources;
import android.view.KeyEvent;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material3.C2927b1;
import androidx.compose.material3.C2933d1;
import androidx.compose.material3.C2939f1;
import androidx.compose.material3.C2973k0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.input.key.C3252b;
import androidx.compose.p019ui.input.key.C3253c;
import androidx.compose.p019ui.input.key.C3254d;
import androidx.compose.p019ui.input.key.C3255e;
import androidx.compose.p019ui.input.key.C3256f;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import ed3.AbstractC24603d;
import ed3.C24601b;
import ed3.EGDSRangeSliderContentDescription;
import ed3.EGDSSliderContentDescription;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jr3.C37921a;
import ju3.C38171b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.ClosedFloatingPointRange;
import lu3.C45420c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p165d1.C21056b;
import p165d1.C21061g;
import p165d1.C21068n;
import p226f1.InterfaceC26244f;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSSlider.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u001aø\u0001\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u001c\b\u0002\u0010\u0011\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00122\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a´\u0001\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u00072\u001a\u0010\u0011\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a'\u0010!\u001a\u00020\u000f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012H\u0003¢\u0006\u0004\b!\u0010\"\u001as\u0010'\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010#\u001a\u00020\t2\b\b\u0002\u0010$\u001a\u00020\u00072\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00122\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010&\u001a\u00020%H\u0003¢\u0006\u0004\b'\u0010(\u001a\u008e\u0001\u0010*\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u001a\u0010\u0011\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0002\u0010$\u001a\u00020\u00072\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0003ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a*\u0010/\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a*\u00101\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b1\u00100\u001a%\u00104\u001a\b\u0012\u0004\u0012\u00020\t032\u0006\u0010&\u001a\u00020%2\u0006\u00102\u001a\u00020\tH\u0003¢\u0006\u0004\b4\u00105\u001a%\u00108\u001a\u00020\t2\u0006\u00106\u001a\u00020\t2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\t03H\u0002¢\u0006\u0004\b8\u00109\u001a%\u0010:\u001a\u00020%2\u0006\u00106\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0000¢\u0006\u0004\b:\u0010;\u001a1\u0010?\u001a\u00020\u000f2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00042\b\u0010>\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b?\u0010@\u001a'\u0010C\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020A2\u0006\u0010$\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\bC\u0010D\u001a@\u0010N\u001a\u00020\u000f*\u00020E2\u0006\u0010F\u001a\u00020\t2\u0006\u0010G\u001a\u00020\t2\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020J2\b\b\u0002\u0010M\u001a\u00020LH\u0002ø\u0001\u0000¢\u0006\u0004\bN\u0010O\u001a'\u0010R\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020P2\u0006\u0010$\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\bR\u0010S\u001a!\u0010U\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0TH\u0001¢\u0006\u0004\bU\u0010V\u001a+\u0010Y\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020W2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\bY\u0010Z\u001a\u001f\u0010]\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\\\u001a\u00020[H\u0002¢\u0006\u0004\b]\u0010^\u001a)\u0010`\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\\\u001a\u00020[2\b\b\u0002\u0010_\u001a\u00020\u0007H\u0002¢\u0006\u0004\b`\u0010a\u001a5\u0010b\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\\\u001a\u00020[2\u0006\u0010#\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0002¢\u0006\u0004\bb\u0010c\u001a\u0017\u0010d\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bd\u0010e\u001a\u0017\u0010f\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bf\u0010e\u001a;\u0010g\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\\\u001a\u00020[2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0002¢\u0006\u0004\bg\u0010h\u001a\u000f\u0010i\u001a\u00020\u001aH\u0003¢\u0006\u0004\bi\u0010j\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006o²\u0006\u000e\u0010k\u001a\u00020\u001a8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010l\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010m\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010#\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Led3/d;", "type", "Landroidx/compose/ui/Modifier;", "modifier", "", "startLabel", "endLabel", "", "enabled", "", "sliderValue", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "rangeSliderValues", "Lkotlin/Function1;", "", "onValueChange", "onValueRangeChange", "Lkotlin/Function0;", "onValueChangeFinished", "onValueRangeChangeFinished", "Led3/c;", "sliderContentDescription", "sliderLabelsContentDescription", "Led3/a;", "rangeSliderContentDescription", "Ll2/h;", "minDistance", "l", "(Led3/d;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;ZFLkotlin/ranges/ClosedFloatingPointRange;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Led3/c;Ljava/lang/String;Led3/a;FLandroidx/compose/runtime/a;III)V", "m", "(Led3/d;Lkotlin/ranges/ClosedFloatingPointRange;Led3/c;FLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Led3/a;Lkotlin/ranges/ClosedFloatingPointRange;FLandroidx/compose/runtime/a;II)V", "sliderContent", "n", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "sliderPosition", "visibleTicks", "", "steps", "j", "(Lkotlin/ranges/ClosedFloatingPointRange;Led3/c;FZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZILandroidx/compose/runtime/a;II)V", "sliderRangePosition", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;ZLed3/a;ZIFLandroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/input/key/c;", "event", "isFocused", "Y", "(Landroid/view/KeyEvent;ZZ)Z", "X", "range", "", "N", "(IFLandroidx/compose/runtime/a;I)Ljava/util/List;", "value", "tickValues", "W", "(FLjava/util/List;)F", "O", "(FLkotlin/ranges/ClosedFloatingPointRange;)I", "startText", "endText", "contentDescription", "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/material3/f1;", "sliderState", "k", "(Landroidx/compose/material3/f1;ZZLandroidx/compose/runtime/a;I)V", "Lf1/f;", "tickWidth", "tickHeight", "Landroidx/compose/ui/graphics/Color;", "tickColor", "Ld1/a;", "cornerRadius", "Ld1/g;", "offset", "M", "(Lf1/f;FFJJJ)V", "Landroidx/compose/material3/k0;", "rangeSliderState", "i", "(Landroidx/compose/material3/k0;ZZLandroidx/compose/runtime/a;I)V", "Lkotlin/Triple;", "Z", "(Landroidx/compose/runtime/a;I)Lkotlin/Triple;", "La0/l;", "interactionSource", "h", "(La0/l;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "context", "T", "(Led3/c;Landroid/content/Context;)Ljava/lang/String;", "isEnabled", "P", "(Led3/a;Landroid/content/Context;Z)Ljava/lang/String;", "U", "(Led3/c;Landroid/content/Context;FLkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/String;", "R", "(Led3/a;)Ljava/lang/String;", "Q", "S", "(Led3/a;Landroid/content/Context;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/String;", "V", "(Landroidx/compose/runtime/a;I)F", "sliderWidth", "startTickValue", "endTickValue", "rangeSliderValue", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.q0 */
/* loaded from: classes7.dex */
public final class C18451q0 {

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "coordinates", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$a */
    public static final class a extends Lambda implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f57862d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f57863e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<C42759h> interfaceC53449i1) {
            super(1);
            this.f57862d = interfaceC42755d;
            this.f57863e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m46330a(@NotNull InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            if (C42759h.m134764r(C18451q0.m46309f(this.f57863e), C42759h.m134762p(0))) {
                C18451q0.m46310g(this.f57863e, this.f57862d.mo6764w(C42769r.m134846g(coordinates.mo14052b())));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m46330a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$a0 */
    public static final class a0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f57864d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f57865e;

        /* renamed from: f */
        public final /* synthetic */ int f57866f;

        /* renamed from: g */
        public final /* synthetic */ int f57867g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a0(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f57864d = modifier;
            this.f57865e = function2;
            this.f57866f = i14;
            this.f57867g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18451q0.m46317n(this.f57864d, this.f57865e, interfaceC3048a, C53512x1.m167679a(this.f57866f | 1), this.f57867g);
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSRangeSliderContentDescription f57868d;

        /* renamed from: e */
        public final /* synthetic */ String f57869e;

        /* renamed from: f */
        public final /* synthetic */ Context f57870f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57871g;

        /* renamed from: h */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f57872h;

        /* renamed from: i */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f57873i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription, String str, Context context, boolean z14, ClosedFloatingPointRange<Float> closedFloatingPointRange, ClosedFloatingPointRange<Float> closedFloatingPointRange2) {
            super(1);
            this.f57868d = eGDSRangeSliderContentDescription;
            this.f57869e = str;
            this.f57870f = context;
            this.f57871g = z14;
            this.f57872h = closedFloatingPointRange;
            this.f57873i = closedFloatingPointRange2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription = this.f57868d;
            if (eGDSRangeSliderContentDescription != null) {
                Context context = this.f57870f;
                boolean z14 = this.f57871g;
                ClosedFloatingPointRange<Float> closedFloatingPointRange = this.f57872h;
                ClosedFloatingPointRange<Float> closedFloatingPointRange2 = this.f57873i;
                C77035t.m241632d0(semantics, C18451q0.m46293P(eGDSRangeSliderContentDescription, context, z14));
                C77035t.m241664t0(semantics, C18451q0.m46296S(eGDSRangeSliderContentDescription, context, closedFloatingPointRange, closedFloatingPointRange2));
            }
            C77035t.m241666u0(semantics, this.f57869e);
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$b0 */
    public static final class b0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57874d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b0(String str) {
            super(1);
            this.f57874d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241666u0(clearAndSetSemantics, "labels");
            String str = this.f57874d;
            if (str != null) {
                C77035t.m241632d0(clearAndSetSemantics, str);
            }
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lkotlin/ranges/ClosedFloatingPointRange;", "", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/ranges/ClosedFloatingPointRange;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$c */
    public static final class c extends Lambda implements Function1<ClosedFloatingPointRange<Float>, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f57875d;

        /* renamed from: e */
        public final /* synthetic */ List<Float> f57876e;

        /* renamed from: f */
        public final /* synthetic */ Function1<ClosedFloatingPointRange<Float>, Unit> f57877f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53429e1 f57878g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53429e1 f57879h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(float f14, List<Float> list, Function1<? super ClosedFloatingPointRange<Float>, Unit> function1, InterfaceC53429e1 interfaceC53429e1, InterfaceC53429e1 interfaceC53429e12) {
            super(1);
            this.f57875d = f14;
            this.f57876e = list;
            this.f57877f = function1;
            this.f57878g = interfaceC53429e1;
            this.f57879h = interfaceC53429e12;
        }

        /* renamed from: a */
        public final void m46331a(@NotNull ClosedFloatingPointRange<Float> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (((float) Math.rint((value.mo123923k().floatValue() - value.getStart().floatValue()) * r1)) / 100 >= this.f57875d) {
                C18451q0.m46306c(this.f57878g, C18451q0.m46300W(value.getStart().floatValue(), this.f57876e));
                C18451q0.m46308e(this.f57879h, C18451q0.m46300W(value.mo123923k().floatValue(), this.f57876e));
                Function1<ClosedFloatingPointRange<Float>, Unit> function1 = this.f57877f;
                if (function1 != null) {
                    function1.invoke(value);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ClosedFloatingPointRange<Float> closedFloatingPointRange) {
            m46331a(closedFloatingPointRange);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$c0 */
    public static final class c0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57880d;

        /* renamed from: e */
        public final /* synthetic */ String f57881e;

        /* renamed from: f */
        public final /* synthetic */ String f57882f;

        /* renamed from: g */
        public final /* synthetic */ int f57883g;

        /* renamed from: h */
        public final /* synthetic */ int f57884h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(String str, String str2, String str3, int i14, int i15) {
            super(2);
            this.f57880d = str;
            this.f57881e = str2;
            this.f57882f = str3;
            this.f57883g = i14;
            this.f57884h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18451q0.m46318o(this.f57880d, this.f57881e, this.f57882f, interfaceC3048a, C53512x1.m167679a(this.f57883g | 1), this.f57884h);
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<ClosedFloatingPointRange<Float>, Unit> f57885d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f57886e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53429e1 f57887f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53429e1 f57888g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super ClosedFloatingPointRange<Float>, Unit> function1, Function0<Unit> function0, InterfaceC53429e1 interfaceC53429e1, InterfaceC53429e1 interfaceC53429e12) {
            super(0);
            this.f57885d = function1;
            this.f57886e = function0;
            this.f57887f = interfaceC53429e1;
            this.f57888g = interfaceC53429e12;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Function1<ClosedFloatingPointRange<Float>, Unit> function1 = this.f57885d;
            if (function1 != null) {
                function1.invoke(C45420c.m143229b(C18451q0.m46305b(this.f57887f), C18451q0.m46307d(this.f57888g)));
            }
            Function0<Unit> function0 = this.f57886e;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material3/k0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material3/k0;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$e */
    public static final class e extends Lambda implements Function3<C2973k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSRangeSliderContentDescription f57889d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0016l f57890e;

        /* renamed from: f */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f57891f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57892g;

        /* renamed from: h */
        public final /* synthetic */ boolean f57893h;

        /* renamed from: i */
        public final /* synthetic */ float f57894i;

        /* renamed from: j */
        public final /* synthetic */ float f57895j;

        /* renamed from: k */
        public final /* synthetic */ Function1<ClosedFloatingPointRange<Float>, Unit> f57896k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f57897l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53429e1 f57898m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53429e1 f57899n;

        /* compiled from: EGDSSlider.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.q0$e$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EGDSRangeSliderContentDescription f57900d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription) {
                super(1);
                this.f57900d = eGDSRangeSliderContentDescription;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription = this.f57900d;
                C77035t.m241664t0(semantics, String.valueOf(eGDSRangeSliderContentDescription != null ? C18451q0.m46295R(eGDSRangeSliderContentDescription) : null));
                C77035t.m241666u0(semantics, "rangeSlider_start_thumb");
            }
        }

        /* compiled from: EGDSSlider.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/input/key/c;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/KeyEvent;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.q0$e$b */
        public static final class b extends Lambda implements Function1<C3253c, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ ClosedFloatingPointRange<Float> f57901d;

            /* renamed from: e */
            public final /* synthetic */ boolean f57902e;

            /* renamed from: f */
            public final /* synthetic */ boolean f57903f;

            /* renamed from: g */
            public final /* synthetic */ float f57904g;

            /* renamed from: h */
            public final /* synthetic */ float f57905h;

            /* renamed from: i */
            public final /* synthetic */ Function1<ClosedFloatingPointRange<Float>, Unit> f57906i;

            /* renamed from: j */
            public final /* synthetic */ Function0<Unit> f57907j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC53429e1 f57908k;

            /* renamed from: l */
            public final /* synthetic */ InterfaceC53429e1 f57909l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(ClosedFloatingPointRange<Float> closedFloatingPointRange, boolean z14, boolean z15, float f14, float f15, Function1<? super ClosedFloatingPointRange<Float>, Unit> function1, Function0<Unit> function0, InterfaceC53429e1 interfaceC53429e1, InterfaceC53429e1 interfaceC53429e12) {
                super(1);
                this.f57901d = closedFloatingPointRange;
                this.f57902e = z14;
                this.f57903f = z15;
                this.f57904g = f14;
                this.f57905h = f15;
                this.f57906i = function1;
                this.f57907j = function0;
                this.f57908k = interfaceC53429e1;
                this.f57909l = interfaceC53429e12;
            }

            @NotNull
            /* renamed from: a */
            public final Boolean m46333a(@NotNull KeyEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                boolean z14 = false;
                boolean z15 = C18451q0.m46305b(this.f57908k) > this.f57901d.getStart().floatValue();
                boolean z16 = C18451q0.m46305b(this.f57908k) < this.f57901d.mo123923k().floatValue();
                if (!C18451q0.m46302Y(it, this.f57902e, this.f57903f) || !z16) {
                    if (C18451q0.m46301X(it, this.f57902e, this.f57903f) && z15) {
                        InterfaceC53429e1 interfaceC53429e1 = this.f57908k;
                        C18451q0.m46306c(interfaceC53429e1, Float.max(C18451q0.m46305b(interfaceC53429e1) - this.f57904g, this.f57901d.getStart().floatValue()));
                        Function1<ClosedFloatingPointRange<Float>, Unit> function1 = this.f57906i;
                        if (function1 != null) {
                            function1.invoke(C45420c.m143229b(C18451q0.m46305b(this.f57908k), C18451q0.m46307d(this.f57909l)));
                        }
                        Function0<Unit> function0 = this.f57907j;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                    return Boolean.valueOf(z14);
                }
                InterfaceC53429e1 interfaceC53429e12 = this.f57908k;
                C18451q0.m46306c(interfaceC53429e12, Math.min(C18451q0.m46305b(interfaceC53429e12) + this.f57904g, C18451q0.m46307d(this.f57909l) - this.f57905h));
                Function1<ClosedFloatingPointRange<Float>, Unit> function12 = this.f57906i;
                if (function12 != null) {
                    function12.invoke(C45420c.m143229b(C18451q0.m46305b(this.f57908k), C18451q0.m46307d(this.f57909l)));
                }
                Function0<Unit> function02 = this.f57907j;
                if (function02 != null) {
                    function02.invoke();
                }
                z14 = true;
                return Boolean.valueOf(z14);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(C3253c c3253c) {
                return m46333a(c3253c.getNativeKeyEvent());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription, InterfaceC0016l interfaceC0016l, ClosedFloatingPointRange<Float> closedFloatingPointRange, boolean z14, boolean z15, float f14, float f15, Function1<? super ClosedFloatingPointRange<Float>, Unit> function1, Function0<Unit> function0, InterfaceC53429e1 interfaceC53429e1, InterfaceC53429e1 interfaceC53429e12) {
            super(3);
            this.f57889d = eGDSRangeSliderContentDescription;
            this.f57890e = interfaceC0016l;
            this.f57891f = closedFloatingPointRange;
            this.f57892g = z14;
            this.f57893h = z15;
            this.f57894i = f14;
            this.f57895j = f15;
            this.f57896k = function1;
            this.f57897l = function0;
            this.f57898m = interfaceC53429e1;
            this.f57899n = interfaceC53429e12;
        }

        /* renamed from: a */
        public final void m46332a(@NotNull C2973k0 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(42472141, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSDualSlider.<anonymous> (EGDSSlider.kt:422)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1614796781);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f57889d);
            EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription = this.f57889d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(eGDSRangeSliderContentDescription);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM6657c = FocusableKt.m6657c(C77028m.m241497e(companion, true, (Function1) objMo12199O), false, this.f57890e, 1, null);
            interfaceC3048a.mo12271u(1614810118);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f57891f) | interfaceC3048a.mo12274v(this.f57892g) | interfaceC3048a.mo12274v(this.f57893h) | interfaceC3048a.mo12277w(this.f57894i) | interfaceC3048a.mo12277w(this.f57895j) | interfaceC3048a.mo12268t(this.f57896k) | interfaceC3048a.mo12268t(this.f57897l);
            ClosedFloatingPointRange<Float> closedFloatingPointRange = this.f57891f;
            boolean z14 = this.f57892g;
            boolean z15 = this.f57893h;
            float f14 = this.f57894i;
            float f15 = this.f57895j;
            Function1<ClosedFloatingPointRange<Float>, Unit> function1 = this.f57896k;
            Function0<Unit> function0 = this.f57897l;
            InterfaceC53429e1 interfaceC53429e1 = this.f57898m;
            InterfaceC53429e1 interfaceC53429e12 = this.f57899n;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(closedFloatingPointRange, z14, z15, f14, f15, function1, function0, interfaceC53429e1, interfaceC53429e12);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18451q0.m46311h(this.f57890e, C3256f.m13829a(modifierM6657c, (Function1) objMo12199O2), this.f57893h, interfaceC3048a, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m46332a(c2973k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material3/k0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material3/k0;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$f */
    public static final class f extends Lambda implements Function3<C2973k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSRangeSliderContentDescription f57910d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0016l f57911e;

        /* renamed from: f */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f57912f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57913g;

        /* renamed from: h */
        public final /* synthetic */ boolean f57914h;

        /* renamed from: i */
        public final /* synthetic */ float f57915i;

        /* renamed from: j */
        public final /* synthetic */ Function1<ClosedFloatingPointRange<Float>, Unit> f57916j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f57917k;

        /* renamed from: l */
        public final /* synthetic */ float f57918l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53429e1 f57919m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53429e1 f57920n;

        /* compiled from: EGDSSlider.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.q0$f$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EGDSRangeSliderContentDescription f57921d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription) {
                super(1);
                this.f57921d = eGDSRangeSliderContentDescription;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription = this.f57921d;
                C77035t.m241664t0(semantics, String.valueOf(eGDSRangeSliderContentDescription != null ? C18451q0.m46294Q(eGDSRangeSliderContentDescription) : null));
                C77035t.m241666u0(semantics, "rangeSlider_end_thumb");
            }
        }

        /* compiled from: EGDSSlider.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/input/key/c;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/KeyEvent;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.q0$f$b */
        public static final class b extends Lambda implements Function1<C3253c, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ ClosedFloatingPointRange<Float> f57922d;

            /* renamed from: e */
            public final /* synthetic */ boolean f57923e;

            /* renamed from: f */
            public final /* synthetic */ boolean f57924f;

            /* renamed from: g */
            public final /* synthetic */ float f57925g;

            /* renamed from: h */
            public final /* synthetic */ Function1<ClosedFloatingPointRange<Float>, Unit> f57926h;

            /* renamed from: i */
            public final /* synthetic */ Function0<Unit> f57927i;

            /* renamed from: j */
            public final /* synthetic */ float f57928j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC53429e1 f57929k;

            /* renamed from: l */
            public final /* synthetic */ InterfaceC53429e1 f57930l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(ClosedFloatingPointRange<Float> closedFloatingPointRange, boolean z14, boolean z15, float f14, Function1<? super ClosedFloatingPointRange<Float>, Unit> function1, Function0<Unit> function0, float f15, InterfaceC53429e1 interfaceC53429e1, InterfaceC53429e1 interfaceC53429e12) {
                super(1);
                this.f57922d = closedFloatingPointRange;
                this.f57923e = z14;
                this.f57924f = z15;
                this.f57925g = f14;
                this.f57926h = function1;
                this.f57927i = function0;
                this.f57928j = f15;
                this.f57929k = interfaceC53429e1;
                this.f57930l = interfaceC53429e12;
            }

            @NotNull
            /* renamed from: a */
            public final Boolean m46335a(@NotNull KeyEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                boolean z14 = false;
                boolean z15 = C18451q0.m46307d(this.f57929k) < this.f57922d.mo123923k().floatValue();
                boolean z16 = C18451q0.m46307d(this.f57929k) > this.f57922d.getStart().floatValue();
                if (!C18451q0.m46302Y(it, this.f57923e, this.f57924f) || !z15) {
                    if (C18451q0.m46301X(it, this.f57923e, this.f57924f) && z16) {
                        InterfaceC53429e1 interfaceC53429e1 = this.f57929k;
                        C18451q0.m46308e(interfaceC53429e1, Float.max(C18451q0.m46307d(interfaceC53429e1) - this.f57925g, C18451q0.m46305b(this.f57930l) + this.f57928j));
                        Function1<ClosedFloatingPointRange<Float>, Unit> function1 = this.f57926h;
                        if (function1 != null) {
                            function1.invoke(C45420c.m143229b(C18451q0.m46305b(this.f57930l), C18451q0.m46307d(this.f57929k)));
                        }
                        Function0<Unit> function0 = this.f57927i;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                    return Boolean.valueOf(z14);
                }
                InterfaceC53429e1 interfaceC53429e12 = this.f57929k;
                C18451q0.m46308e(interfaceC53429e12, Math.min(C18451q0.m46307d(interfaceC53429e12) + this.f57925g, this.f57922d.mo123923k().floatValue()));
                Function1<ClosedFloatingPointRange<Float>, Unit> function12 = this.f57926h;
                if (function12 != null) {
                    function12.invoke(C45420c.m143229b(C18451q0.m46305b(this.f57930l), C18451q0.m46307d(this.f57929k)));
                }
                Function0<Unit> function02 = this.f57927i;
                if (function02 != null) {
                    function02.invoke();
                }
                z14 = true;
                return Boolean.valueOf(z14);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(C3253c c3253c) {
                return m46335a(c3253c.getNativeKeyEvent());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription, InterfaceC0016l interfaceC0016l, ClosedFloatingPointRange<Float> closedFloatingPointRange, boolean z14, boolean z15, float f14, Function1<? super ClosedFloatingPointRange<Float>, Unit> function1, Function0<Unit> function0, float f15, InterfaceC53429e1 interfaceC53429e1, InterfaceC53429e1 interfaceC53429e12) {
            super(3);
            this.f57910d = eGDSRangeSliderContentDescription;
            this.f57911e = interfaceC0016l;
            this.f57912f = closedFloatingPointRange;
            this.f57913g = z14;
            this.f57914h = z15;
            this.f57915i = f14;
            this.f57916j = function1;
            this.f57917k = function0;
            this.f57918l = f15;
            this.f57919m = interfaceC53429e1;
            this.f57920n = interfaceC53429e12;
        }

        /* renamed from: a */
        public final void m46334a(@NotNull C2973k0 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(777485817, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSDualSlider.<anonymous> (EGDSSlider.kt:457)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1614853257);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f57910d);
            EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription = this.f57910d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(eGDSRangeSliderContentDescription);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM6657c = FocusableKt.m6657c(C77028m.m241497e(companion, true, (Function1) objMo12199O), false, this.f57911e, 1, null);
            interfaceC3048a.mo12271u(1614866399);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f57912f) | interfaceC3048a.mo12274v(this.f57913g) | interfaceC3048a.mo12274v(this.f57914h) | interfaceC3048a.mo12277w(this.f57915i) | interfaceC3048a.mo12268t(this.f57916j) | interfaceC3048a.mo12268t(this.f57917k) | interfaceC3048a.mo12277w(this.f57918l);
            ClosedFloatingPointRange<Float> closedFloatingPointRange = this.f57912f;
            boolean z14 = this.f57913g;
            boolean z15 = this.f57914h;
            float f14 = this.f57915i;
            Function1<ClosedFloatingPointRange<Float>, Unit> function1 = this.f57916j;
            Function0<Unit> function0 = this.f57917k;
            float f15 = this.f57918l;
            InterfaceC53429e1 interfaceC53429e1 = this.f57919m;
            InterfaceC53429e1 interfaceC53429e12 = this.f57920n;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(closedFloatingPointRange, z14, z15, f14, function1, function0, f15, interfaceC53429e1, interfaceC53429e12);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18451q0.m46311h(this.f57911e, C3256f.m13829a(modifierM6657c, (Function1) objMo12199O2), this.f57914h, interfaceC3048a, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m46334a(c2973k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material3/k0;", "rangeSliderState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material3/k0;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$g */
    public static final class g extends Lambda implements Function3<C2973k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57931d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57932e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z14, boolean z15) {
            super(3);
            this.f57931d = z14;
            this.f57932e = z15;
        }

        /* renamed from: a */
        public final void m46336a(@NotNull C2973k0 rangeSliderState, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(rangeSliderState, "rangeSliderState");
            if ((i14 & 14) == 0) {
                i14 |= interfaceC3048a.mo12268t(rangeSliderState) ? 4 : 2;
            }
            if ((i14 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1027587096, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSDualSlider.<anonymous> (EGDSSlider.kt:416)");
            }
            C18451q0.m46312i(rangeSliderState, this.f57931d, this.f57932e, interfaceC3048a, (i14 & 14) | C2973k0.f17092r);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m46336a(c2973k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f57933d;

        /* renamed from: e */
        public final /* synthetic */ Function1<ClosedFloatingPointRange<Float>, Unit> f57934e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f57935f;

        /* renamed from: g */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f57936g;

        /* renamed from: h */
        public final /* synthetic */ boolean f57937h;

        /* renamed from: i */
        public final /* synthetic */ EGDSRangeSliderContentDescription f57938i;

        /* renamed from: j */
        public final /* synthetic */ boolean f57939j;

        /* renamed from: k */
        public final /* synthetic */ int f57940k;

        /* renamed from: l */
        public final /* synthetic */ float f57941l;

        /* renamed from: m */
        public final /* synthetic */ int f57942m;

        /* renamed from: n */
        public final /* synthetic */ int f57943n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(ClosedFloatingPointRange<Float> closedFloatingPointRange, Function1<? super ClosedFloatingPointRange<Float>, Unit> function1, Function0<Unit> function0, ClosedFloatingPointRange<Float> closedFloatingPointRange2, boolean z14, EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription, boolean z15, int i14, float f14, int i15, int i16) {
            super(2);
            this.f57933d = closedFloatingPointRange;
            this.f57934e = function1;
            this.f57935f = function0;
            this.f57936g = closedFloatingPointRange2;
            this.f57937h = z14;
            this.f57938i = eGDSRangeSliderContentDescription;
            this.f57939j = z15;
            this.f57940k = i14;
            this.f57941l = f14;
            this.f57942m = i15;
            this.f57943n = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C18451q0.m46304a(this.f57933d, this.f57934e, this.f57935f, this.f57936g, this.f57937h, this.f57938i, this.f57939j, this.f57940k, this.f57941l, interfaceC3048a, C53512x1.m167679a(this.f57942m | 1), this.f57943n);
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$i */
    public static final class i extends Lambda implements Function3<InterfaceC3327m0, InterfaceC3318j0, C42753b, InterfaceC3324l0> {

        /* renamed from: d */
        public static final i f57944d = new i();

        /* compiled from: EGDSSlider.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.q0$i$a */
        public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC3298c1 f57945d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC3298c1 abstractC3298c1) {
                super(1);
                this.f57945d = abstractC3298c1;
            }

            /* renamed from: a */
            public final void m46338a(@NotNull AbstractC3298c1.a layout) {
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                AbstractC3298c1.a.m14004i(layout, this.f57945d, 0, 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m46338a(aVar);
                return Unit.f159932a;
            }
        }

        public i() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC3324l0 m46337a(@NotNull InterfaceC3327m0 layout, @NotNull InterfaceC3318j0 measurable, long j14) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            Intrinsics.checkNotNullParameter(measurable, "measurable");
            AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(j14);
            return InterfaceC3327m0.m14130T0(layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC3298c1Mo14089Y0), 4, null);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3327m0 interfaceC3327m0, InterfaceC3318j0 interfaceC3318j0, C42753b c42753b) {
            return m46337a(interfaceC3327m0, interfaceC3318j0, c42753b.getValue());
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0016l f57946d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57947e;

        /* renamed from: f */
        public final /* synthetic */ boolean f57948f;

        /* renamed from: g */
        public final /* synthetic */ int f57949g;

        /* renamed from: h */
        public final /* synthetic */ int f57950h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC0016l interfaceC0016l, Modifier modifier, boolean z14, int i14, int i15) {
            super(2);
            this.f57946d = interfaceC0016l;
            this.f57947e = modifier;
            this.f57948f = z14;
            this.f57949g = i14;
            this.f57950h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18451q0.m46311h(this.f57946d, this.f57947e, this.f57948f, interfaceC3048a, C53512x1.m167679a(this.f57949g | 1), this.f57950h);
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lf1/f;", "Ld1/g;", "<anonymous parameter 0>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/f;J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$k */
    public static final class k extends Lambda implements Function2<InterfaceC26244f, C21061g, Unit> {

        /* renamed from: d */
        public static final k f57951d = new k();

        public k() {
            super(2);
        }

        /* renamed from: a */
        public final void m46339a(@NotNull InterfaceC26244f Track, long j14) {
            Intrinsics.checkNotNullParameter(Track, "$this$Track");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f, C21061g c21061g) {
            m46339a(interfaceC26244f, c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Lf1/f;", "Ld1/g;", "offset", "Landroidx/compose/ui/graphics/Color;", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/f;JJ)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$l */
    public static final class l extends Lambda implements Function3<InterfaceC26244f, C21061g, Color, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f57952d;

        /* renamed from: e */
        public final /* synthetic */ float f57953e;

        /* renamed from: f */
        public final /* synthetic */ long f57954f;

        /* renamed from: g */
        public final /* synthetic */ float f57955g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(float f14, float f15, long j14, float f16) {
            super(3);
            this.f57952d = f14;
            this.f57953e = f15;
            this.f57954f = j14;
            this.f57955g = f16;
        }

        /* renamed from: a */
        public final void m46340a(@NotNull InterfaceC26244f Track, long j14, long j15) {
            Intrinsics.checkNotNullParameter(Track, "$this$Track");
            C18451q0.m46290M(Track, this.f57952d, this.f57953e, this.f57954f, C21056b.m61869b(this.f57955g, 0.0f, 2, null), j14);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f, C21061g c21061g, Color color) {
            m46340a(interfaceC26244f, c21061g.getPackedValue(), color.getValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2973k0 f57956d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57957e;

        /* renamed from: f */
        public final /* synthetic */ boolean f57958f;

        /* renamed from: g */
        public final /* synthetic */ int f57959g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(C2973k0 c2973k0, boolean z14, boolean z15, int i14) {
            super(2);
            this.f57956d = c2973k0;
            this.f57957e = z14;
            this.f57958f = z15;
            this.f57959g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18451q0.m46312i(this.f57956d, this.f57957e, this.f57958f, interfaceC3048a, C53512x1.m167679a(this.f57959g | 1));
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$n */
    public static final class n extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSSliderContentDescription f57960d;

        /* renamed from: e */
        public final /* synthetic */ String f57961e;

        /* renamed from: f */
        public final /* synthetic */ Context f57962f;

        /* renamed from: g */
        public final /* synthetic */ float f57963g;

        /* renamed from: h */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f57964h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(EGDSSliderContentDescription eGDSSliderContentDescription, String str, Context context, float f14, ClosedFloatingPointRange<Float> closedFloatingPointRange) {
            super(1);
            this.f57960d = eGDSSliderContentDescription;
            this.f57961e = str;
            this.f57962f = context;
            this.f57963g = f14;
            this.f57964h = closedFloatingPointRange;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            EGDSSliderContentDescription eGDSSliderContentDescription = this.f57960d;
            if (eGDSSliderContentDescription != null) {
                Context context = this.f57962f;
                float f14 = this.f57963g;
                ClosedFloatingPointRange<Float> closedFloatingPointRange = this.f57964h;
                C77035t.m241632d0(semantics, C18451q0.m46297T(eGDSSliderContentDescription, context));
                C77035t.m241664t0(semantics, C18451q0.m46298U(eGDSSliderContentDescription, context, f14, closedFloatingPointRange));
            }
            C77035t.m241666u0(semantics, this.f57961e);
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/input/key/c;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/KeyEvent;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$o */
    public static final class o extends Lambda implements Function1<C3253c, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57965d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57966e;

        /* renamed from: f */
        public final /* synthetic */ float f57967f;

        /* renamed from: g */
        public final /* synthetic */ float f57968g;

        /* renamed from: h */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f57969h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Float, Unit> f57970i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(boolean z14, boolean z15, float f14, float f15, ClosedFloatingPointRange<Float> closedFloatingPointRange, Function1<? super Float, Unit> function1) {
            super(1);
            this.f57965d = z14;
            this.f57966e = z15;
            this.f57967f = f14;
            this.f57968g = f15;
            this.f57969h = closedFloatingPointRange;
            this.f57970i = function1;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m46341a(@NotNull KeyEvent it) {
            Function1<Float, Unit> function1;
            Function1<Float, Unit> function12;
            Intrinsics.checkNotNullParameter(it, "it");
            boolean z14 = true;
            if (C18451q0.m46302Y(it, this.f57965d, this.f57966e)) {
                if (this.f57967f + this.f57968g <= this.f57969h.mo123923k().floatValue() && (function12 = this.f57970i) != null) {
                    function12.invoke(Float.valueOf(this.f57967f + this.f57968g));
                }
            } else if (!C18451q0.m46301X(it, this.f57965d, this.f57966e)) {
                z14 = false;
            } else if (this.f57967f - this.f57968g >= this.f57969h.getStart().floatValue() && (function1 = this.f57970i) != null) {
                function1.invoke(Float.valueOf(this.f57967f - this.f57968g));
            }
            return Boolean.valueOf(z14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(C3253c c3253c) {
            return m46341a(c3253c.getNativeKeyEvent());
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$p */
    public static final class p extends Lambda implements Function1<Float, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Float, Unit> f57971d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(Function1<? super Float, Unit> function1) {
            super(1);
            this.f57971d = function1;
        }

        /* renamed from: a */
        public final void m46342a(float f14) {
            Function1<Float, Unit> function1 = this.f57971d;
            if (function1 != null) {
                function1.invoke(Float.valueOf(f14));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
            m46342a(f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$q */
    public static final class q extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f57972d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Function0<Unit> function0) {
            super(0);
            this.f57972d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Function0<Unit> function0 = this.f57972d;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material3/f1;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material3/f1;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$r */
    public static final class r extends Lambda implements Function3<C2939f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0016l f57973d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57974e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(InterfaceC0016l interfaceC0016l, boolean z14) {
            super(3);
            this.f57973d = interfaceC0016l;
            this.f57974e = z14;
        }

        /* renamed from: a */
        public final void m46343a(@NotNull C2939f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2093730024, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSSingleSlider.<anonymous> (EGDSSlider.kt:300)");
            }
            C18451q0.m46311h(this.f57973d, C3519q2.m15206a(Modifier.INSTANCE, "slider_thumb"), this.f57974e, interfaceC3048a, 54, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2939f1 c2939f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m46343a(c2939f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material3/f1;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material3/f1;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$s */
    public static final class s extends Lambda implements Function3<C2939f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57975d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57976e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(boolean z14, boolean z15) {
            super(3);
            this.f57975d = z14;
            this.f57976e = z15;
        }

        /* renamed from: a */
        public final void m46344a(@NotNull C2939f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 14) == 0) {
                i14 |= interfaceC3048a.mo12268t(it) ? 4 : 2;
            }
            if ((i14 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1959147335, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSSingleSlider.<anonymous> (EGDSSlider.kt:307)");
            }
            C18451q0.m46314k(it, this.f57975d, this.f57976e, interfaceC3048a, (i14 & 14) | C2939f1.f16850q);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2939f1 c2939f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m46344a(c2939f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$t */
    public static final class t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f57977d;

        /* renamed from: e */
        public final /* synthetic */ EGDSSliderContentDescription f57978e;

        /* renamed from: f */
        public final /* synthetic */ float f57979f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57980g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Float, Unit> f57981h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f57982i;

        /* renamed from: j */
        public final /* synthetic */ boolean f57983j;

        /* renamed from: k */
        public final /* synthetic */ int f57984k;

        /* renamed from: l */
        public final /* synthetic */ int f57985l;

        /* renamed from: m */
        public final /* synthetic */ int f57986m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public t(ClosedFloatingPointRange<Float> closedFloatingPointRange, EGDSSliderContentDescription eGDSSliderContentDescription, float f14, boolean z14, Function1<? super Float, Unit> function1, Function0<Unit> function0, boolean z15, int i14, int i15, int i16) {
            super(2);
            this.f57977d = closedFloatingPointRange;
            this.f57978e = eGDSSliderContentDescription;
            this.f57979f = f14;
            this.f57980g = z14;
            this.f57981h = function1;
            this.f57982i = function0;
            this.f57983j = z15;
            this.f57984k = i14;
            this.f57985l = i15;
            this.f57986m = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18451q0.m46313j(this.f57977d, this.f57978e, this.f57979f, this.f57980g, this.f57981h, this.f57982i, this.f57983j, this.f57984k, interfaceC3048a, C53512x1.m167679a(this.f57985l | 1), this.f57986m);
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lf1/f;", "Ld1/g;", "<anonymous parameter 0>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/f;J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$u */
    public static final class u extends Lambda implements Function2<InterfaceC26244f, C21061g, Unit> {

        /* renamed from: d */
        public static final u f57987d = new u();

        public u() {
            super(2);
        }

        /* renamed from: a */
        public final void m46345a(@NotNull InterfaceC26244f Track, long j14) {
            Intrinsics.checkNotNullParameter(Track, "$this$Track");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f, C21061g c21061g) {
            m46345a(interfaceC26244f, c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Lf1/f;", "Ld1/g;", "offset", "Landroidx/compose/ui/graphics/Color;", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/f;JJ)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$v */
    public static final class v extends Lambda implements Function3<InterfaceC26244f, C21061g, Color, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f57988d;

        /* renamed from: e */
        public final /* synthetic */ float f57989e;

        /* renamed from: f */
        public final /* synthetic */ long f57990f;

        /* renamed from: g */
        public final /* synthetic */ float f57991g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(float f14, float f15, long j14, float f16) {
            super(3);
            this.f57988d = f14;
            this.f57989e = f15;
            this.f57990f = j14;
            this.f57991g = f16;
        }

        /* renamed from: a */
        public final void m46346a(@NotNull InterfaceC26244f Track, long j14, long j15) {
            Intrinsics.checkNotNullParameter(Track, "$this$Track");
            C18451q0.m46290M(Track, this.f57988d, this.f57989e, this.f57990f, C21056b.m61869b(this.f57991g, 0.0f, 2, null), j14);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f, C21061g c21061g, Color color) {
            m46346a(interfaceC26244f, c21061g.getPackedValue(), color.getValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$w */
    public static final class w extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2939f1 f57992d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57993e;

        /* renamed from: f */
        public final /* synthetic */ boolean f57994f;

        /* renamed from: g */
        public final /* synthetic */ int f57995g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(C2939f1 c2939f1, boolean z14, boolean z15, int i14) {
            super(2);
            this.f57992d = c2939f1;
            this.f57993e = z14;
            this.f57994f = z15;
            this.f57995g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18451q0.m46314k(this.f57992d, this.f57993e, this.f57994f, interfaceC3048a, C53512x1.m167679a(this.f57995g | 1));
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$x */
    public static final class x extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC24603d f57996d;

        /* renamed from: e */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f57997e;

        /* renamed from: f */
        public final /* synthetic */ EGDSSliderContentDescription f57998f;

        /* renamed from: g */
        public final /* synthetic */ float f57999g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Float, Unit> f58000h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f58001i;

        /* renamed from: j */
        public final /* synthetic */ boolean f58002j;

        /* renamed from: k */
        public final /* synthetic */ Function1<ClosedFloatingPointRange<Float>, Unit> f58003k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f58004l;

        /* renamed from: m */
        public final /* synthetic */ EGDSRangeSliderContentDescription f58005m;

        /* renamed from: n */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f58006n;

        /* renamed from: o */
        public final /* synthetic */ float f58007o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public x(AbstractC24603d abstractC24603d, ClosedFloatingPointRange<Float> closedFloatingPointRange, EGDSSliderContentDescription eGDSSliderContentDescription, float f14, Function1<? super Float, Unit> function1, Function0<Unit> function0, boolean z14, Function1<? super ClosedFloatingPointRange<Float>, Unit> function12, Function0<Unit> function02, EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription, ClosedFloatingPointRange<Float> closedFloatingPointRange2, float f15) {
            super(2);
            this.f57996d = abstractC24603d;
            this.f57997e = closedFloatingPointRange;
            this.f57998f = eGDSSliderContentDescription;
            this.f57999g = f14;
            this.f58000h = function1;
            this.f58001i = function0;
            this.f58002j = z14;
            this.f58003k = function12;
            this.f58004l = function02;
            this.f58005m = eGDSRangeSliderContentDescription;
            this.f58006n = closedFloatingPointRange2;
            this.f58007o = f15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1351912403, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSSlider.<anonymous>.<anonymous> (EGDSSlider.kt:177)");
            }
            C18451q0.m46316m(this.f57996d, this.f57997e, this.f57998f, this.f57999g, this.f58000h, this.f58001i, this.f58002j, this.f58003k, this.f58004l, this.f58005m, this.f58006n, this.f58007o, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$y */
    public static final class y extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC24603d f58008d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f58009e;

        /* renamed from: f */
        public final /* synthetic */ String f58010f;

        /* renamed from: g */
        public final /* synthetic */ String f58011g;

        /* renamed from: h */
        public final /* synthetic */ boolean f58012h;

        /* renamed from: i */
        public final /* synthetic */ float f58013i;

        /* renamed from: j */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f58014j;

        /* renamed from: k */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f58015k;

        /* renamed from: l */
        public final /* synthetic */ Function1<Float, Unit> f58016l;

        /* renamed from: m */
        public final /* synthetic */ Function1<ClosedFloatingPointRange<Float>, Unit> f58017m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f58018n;

        /* renamed from: o */
        public final /* synthetic */ Function0<Unit> f58019o;

        /* renamed from: p */
        public final /* synthetic */ EGDSSliderContentDescription f58020p;

        /* renamed from: q */
        public final /* synthetic */ String f58021q;

        /* renamed from: r */
        public final /* synthetic */ EGDSRangeSliderContentDescription f58022r;

        /* renamed from: s */
        public final /* synthetic */ float f58023s;

        /* renamed from: t */
        public final /* synthetic */ int f58024t;

        /* renamed from: u */
        public final /* synthetic */ int f58025u;

        /* renamed from: v */
        public final /* synthetic */ int f58026v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public y(AbstractC24603d abstractC24603d, Modifier modifier, String str, String str2, boolean z14, float f14, ClosedFloatingPointRange<Float> closedFloatingPointRange, ClosedFloatingPointRange<Float> closedFloatingPointRange2, Function1<? super Float, Unit> function1, Function1<? super ClosedFloatingPointRange<Float>, Unit> function12, Function0<Unit> function0, Function0<Unit> function02, EGDSSliderContentDescription eGDSSliderContentDescription, String str3, EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription, float f15, int i14, int i15, int i16) {
            super(2);
            this.f58008d = abstractC24603d;
            this.f58009e = modifier;
            this.f58010f = str;
            this.f58011g = str2;
            this.f58012h = z14;
            this.f58013i = f14;
            this.f58014j = closedFloatingPointRange;
            this.f58015k = closedFloatingPointRange2;
            this.f58016l = function1;
            this.f58017m = function12;
            this.f58018n = function0;
            this.f58019o = function02;
            this.f58020p = eGDSSliderContentDescription;
            this.f58021q = str3;
            this.f58022r = eGDSRangeSliderContentDescription;
            this.f58023s = f15;
            this.f58024t = i14;
            this.f58025u = i15;
            this.f58026v = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18451q0.m46315l(this.f58008d, this.f58009e, this.f58010f, this.f58011g, this.f58012h, this.f58013i, this.f58014j, this.f58015k, this.f58016l, this.f58017m, this.f58018n, this.f58019o, this.f58020p, this.f58021q, this.f58022r, this.f58023s, interfaceC3048a, C53512x1.m167679a(this.f58024t | 1), C53512x1.m167679a(this.f58025u), this.f58026v);
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q0$z */
    public static final class z extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC24603d f58027d;

        /* renamed from: e */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f58028e;

        /* renamed from: f */
        public final /* synthetic */ EGDSSliderContentDescription f58029f;

        /* renamed from: g */
        public final /* synthetic */ float f58030g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Float, Unit> f58031h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f58032i;

        /* renamed from: j */
        public final /* synthetic */ boolean f58033j;

        /* renamed from: k */
        public final /* synthetic */ Function1<ClosedFloatingPointRange<Float>, Unit> f58034k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f58035l;

        /* renamed from: m */
        public final /* synthetic */ EGDSRangeSliderContentDescription f58036m;

        /* renamed from: n */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f58037n;

        /* renamed from: o */
        public final /* synthetic */ float f58038o;

        /* renamed from: p */
        public final /* synthetic */ int f58039p;

        /* renamed from: q */
        public final /* synthetic */ int f58040q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public z(AbstractC24603d abstractC24603d, ClosedFloatingPointRange<Float> closedFloatingPointRange, EGDSSliderContentDescription eGDSSliderContentDescription, float f14, Function1<? super Float, Unit> function1, Function0<Unit> function0, boolean z14, Function1<? super ClosedFloatingPointRange<Float>, Unit> function12, Function0<Unit> function02, EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription, ClosedFloatingPointRange<Float> closedFloatingPointRange2, float f15, int i14, int i15) {
            super(2);
            this.f58027d = abstractC24603d;
            this.f58028e = closedFloatingPointRange;
            this.f58029f = eGDSSliderContentDescription;
            this.f58030g = f14;
            this.f58031h = function1;
            this.f58032i = function0;
            this.f58033j = z14;
            this.f58034k = function12;
            this.f58035l = function02;
            this.f58036m = eGDSRangeSliderContentDescription;
            this.f58037n = closedFloatingPointRange2;
            this.f58038o = f15;
            this.f58039p = i14;
            this.f58040q = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C18451q0.m46316m(this.f58027d, this.f58028e, this.f58029f, this.f58030g, this.f58031h, this.f58032i, this.f58033j, this.f58034k, this.f58035l, this.f58036m, this.f58037n, this.f58038o, interfaceC3048a, C53512x1.m167679a(this.f58039p | 1), C53512x1.m167679a(this.f58040q));
        }
    }

    /* renamed from: M */
    public static final void m46290M(InterfaceC26244f interfaceC26244f, float f14, float f15, long j14, long j15, long j16) {
        InterfaceC26244f.m77881P(interfaceC26244f, j14, C21061g.m61890g(j16, 0.0f, -2.5f, 1, null), C21068n.m61976a(f14, f15), j15, null, 0.0f, null, 0, 240, null);
    }

    /* renamed from: N */
    public static final List<Float> m46291N(int i14, float f14, InterfaceC3048a interfaceC3048a, int i15) {
        List<Float> listM123527n;
        interfaceC3048a.mo12271u(-1361195529);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1361195529, i15, -1, "com.expediagroup.egds.components.core.composables.getListOfTickValues (EGDSSlider.kt:504)");
        }
        if (i14 == 0) {
            listM123527n = C41063f.m123527n();
        } else {
            int i16 = i14 + 2;
            ArrayList arrayList = new ArrayList(i16);
            for (int i17 = 0; i17 < i16; i17++) {
                arrayList.add(Float.valueOf((i17 * f14) / (i14 + 1)));
            }
            listM123527n = arrayList;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return listM123527n;
    }

    /* renamed from: O */
    public static final int m46292O(float f14, @NotNull ClosedFloatingPointRange<Float> valueRange) {
        Intrinsics.checkNotNullParameter(valueRange, "valueRange");
        float fFloatValue = valueRange.mo123923k().floatValue() - valueRange.getStart().floatValue() == 0.0f ? 0.0f : (f14 - valueRange.getStart().floatValue()) / (valueRange.mo123923k().floatValue() - valueRange.getStart().floatValue());
        float fM123978p = C41123b.m123978p(fFloatValue, 0.0f, 1.0f);
        if (fM123978p == 0.0f) {
            return 0;
        }
        if (fM123978p == 1.0f) {
            return 100;
        }
        return C41123b.m123979q(C38171b.m114355d(fFloatValue * 100), 1, 99);
    }

    /* renamed from: P */
    public static final String m46293P(EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription, Context context, boolean z14) {
        String str;
        if (z14) {
            str = "";
        } else {
            str = ", " + C37921a.m113651c(context, C18376R.string.disabled_content_description);
        }
        return C37921a.m113651c(context, C18376R.string.range_slider_cont_desc_TEMPLATE).m113662l("slider_label", eGDSRangeSliderContentDescription.getSliderLabel()).m113662l("disabled_string", str).m113657b().toString();
    }

    /* renamed from: Q */
    public static final String m46294Q(EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription) {
        String endValueInString = eGDSRangeSliderContentDescription.getEndValueInString();
        if (endValueInString == null) {
            Float endValueInFloat = eGDSRangeSliderContentDescription.getEndValueInFloat();
            endValueInString = endValueInFloat != null ? endValueInFloat.toString() : null;
            if (endValueInString == null) {
                endValueInString = "";
            }
        }
        return endValueInString + ", " + eGDSRangeSliderContentDescription.getEndValueLabel();
    }

    /* renamed from: R */
    public static final String m46295R(EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription) {
        String startValueInString = eGDSRangeSliderContentDescription.getStartValueInString();
        if (startValueInString == null) {
            Float startValueInFloat = eGDSRangeSliderContentDescription.getStartValueInFloat();
            startValueInString = startValueInFloat != null ? startValueInFloat.toString() : null;
            if (startValueInString == null) {
                startValueInString = "";
            }
        }
        return startValueInString + ", " + eGDSRangeSliderContentDescription.getStartValueLabel();
    }

    /* renamed from: S */
    public static final String m46296S(EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription, Context context, ClosedFloatingPointRange<Float> closedFloatingPointRange, ClosedFloatingPointRange<Float> closedFloatingPointRange2) throws Resources.NotFoundException {
        String startValueInString = eGDSRangeSliderContentDescription.getStartValueInString();
        String str = "";
        if (startValueInString == null) {
            Float startValueInFloat = eGDSRangeSliderContentDescription.getStartValueInFloat();
            startValueInString = startValueInFloat != null ? startValueInFloat.toString() : null;
            if (startValueInString == null) {
                startValueInString = "";
            }
        }
        String endValueInString = eGDSRangeSliderContentDescription.getEndValueInString();
        if (endValueInString == null) {
            Float endValueInFloat = eGDSRangeSliderContentDescription.getEndValueInFloat();
            String string = endValueInFloat != null ? endValueInFloat.toString() : null;
            if (string != null) {
                str = string;
            }
        } else {
            str = endValueInString;
        }
        int iM46292O = m46292O(closedFloatingPointRange.getStart().floatValue(), closedFloatingPointRange2);
        int iM46292O2 = m46292O(closedFloatingPointRange.mo123923k().floatValue(), closedFloatingPointRange2);
        String string2 = context.getResources().getString(C18376R.string.template_percent, Integer.valueOf(iM46292O));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getResources().getString(C18376R.string.template_percent, Integer.valueOf(iM46292O2));
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return C37921a.m113651c(context, C18376R.string.range_slider_state_desc_TEMPLATE).m113662l("start_percentage", string2).m113662l("start_value", startValueInString).m113662l("start_value_label", eGDSRangeSliderContentDescription.getStartValueLabel()).m113662l("end_percentage", string3).m113662l("end_value", str).m113662l("end_value_label", eGDSRangeSliderContentDescription.getEndValueLabel()).m113657b().toString();
    }

    /* renamed from: T */
    public static final String m46297T(EGDSSliderContentDescription eGDSSliderContentDescription, Context context) {
        return C37921a.m113651c(context, C18376R.string.slider_cont_desc_TEMPLATE).m113662l("slider_label", eGDSSliderContentDescription.getSliderLabel()).m113657b().toString();
    }

    /* renamed from: U */
    public static final String m46298U(EGDSSliderContentDescription eGDSSliderContentDescription, Context context, float f14, ClosedFloatingPointRange<Float> closedFloatingPointRange) throws Resources.NotFoundException {
        String string = context.getResources().getString(C18376R.string.template_percent, Integer.valueOf(m46292O(f14, closedFloatingPointRange)));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String valueInString = eGDSSliderContentDescription.getValueInString();
        if (valueInString == null) {
            Float valueInFloat = eGDSSliderContentDescription.getValueInFloat();
            valueInString = valueInFloat != null ? valueInFloat.toString() : null;
            if (valueInString == null) {
                valueInString = "";
            }
        }
        return C37921a.m113651c(context, C18376R.string.slider_state_desc_TEMPLATE).m113662l("percentage_string", string).m113662l("value", valueInString).m113662l("value_label", eGDSSliderContentDescription.getValueLabel()).m113657b().toString();
    }

    /* renamed from: V */
    public static final float m46299V(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(813872597);
        if (C3049b.m12463J()) {
            C3049b.m12472S(813872597, i14, -1, "com.expediagroup.egds.components.core.composables.getSliderTrackHeight (EGDSSlider.kt:792)");
        }
        float fM134762p = C42759h.m134762p(C18518c.f60317a.m48437p5(interfaceC3048a, C18518c.f60318b) + C42759h.m134762p((float) 0.1d));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* renamed from: W */
    public static final float m46300W(float f14, List<Float> list) {
        Object obj;
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                float fAbs = Math.abs(((Number) next).floatValue() - f14);
                do {
                    Object next2 = it.next();
                    float fAbs2 = Math.abs(((Number) next2).floatValue() - f14);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        next = next2;
                        fAbs = fAbs2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Float f15 = (Float) obj;
        return f15 != null ? f15.floatValue() : f14;
    }

    /* renamed from: X */
    public static final boolean m46301X(KeyEvent keyEvent, boolean z14, boolean z15) {
        return C3252b.m13793p(C3255e.m13823a(keyEvent), C3252b.INSTANCE.m13799c()) && C3254d.m13819e(C3255e.m13824b(keyEvent), C3254d.INSTANCE.m13820a()) && z14 && z15;
    }

    /* renamed from: Y */
    public static final boolean m46302Y(KeyEvent keyEvent, boolean z14, boolean z15) {
        return C3252b.m13793p(C3255e.m13823a(keyEvent), C3252b.INSTANCE.m13802f()) && C3254d.m13819e(C3255e.m13824b(keyEvent), C3254d.INSTANCE.m13820a()) && z14 && z15;
    }

    @NotNull
    /* renamed from: Z */
    public static final Triple<Float, Float, Float> m46303Z(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1522386970);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1522386970, i14, -1, "com.expediagroup.egds.components.core.composables.sliderTickFloatValues (EGDSSlider.kt:640)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        Triple<Float, Float, Float> triple = new Triple<>(Float.valueOf(interfaceC42755d.mo6765w1(c18518c.m48421n5(interfaceC3048a, i15))), Float.valueOf(interfaceC42755d.mo6765w1(c18518c.m48429o5(interfaceC3048a, i15))), Float.valueOf(interfaceC42755d.mo6765w1(c18518c.m48413m5(interfaceC3048a, i15))));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return triple;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46304a(kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r34, kotlin.jvm.functions.Function1<? super kotlin.ranges.ClosedFloatingPointRange<java.lang.Float>, kotlin.Unit> r35, kotlin.jvm.functions.Function0<kotlin.Unit> r36, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r37, boolean r38, ed3.EGDSRangeSliderContentDescription r39, boolean r40, int r41, float r42, androidx.compose.runtime.InterfaceC3048a r43, int r44, int r45) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 987
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18451q0.m46304a(kotlin.ranges.ClosedFloatingPointRange, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.ranges.ClosedFloatingPointRange, boolean, ed3.a, boolean, int, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final float m46305b(InterfaceC53429e1 interfaceC53429e1) {
        return interfaceC53429e1.mo12771a();
    }

    /* renamed from: c */
    public static final void m46306c(InterfaceC53429e1 interfaceC53429e1, float f14) {
        interfaceC53429e1.mo12772k(f14);
    }

    /* renamed from: d */
    public static final float m46307d(InterfaceC53429e1 interfaceC53429e1) {
        return interfaceC53429e1.mo12771a();
    }

    /* renamed from: e */
    public static final void m46308e(InterfaceC53429e1 interfaceC53429e1, float f14) {
        interfaceC53429e1.mo12772k(f14);
    }

    /* renamed from: f */
    public static final float m46309f(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: g */
    public static final void m46310g(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46311h(@org.jetbrains.annotations.NotNull p002a0.InterfaceC0016l r16, androidx.compose.p019ui.Modifier r17, boolean r18, androidx.compose.runtime.InterfaceC3048a r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18451q0.m46311h(a0.l, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final void m46312i(C2973k0 c2973k0, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        C2973k0 c2973k02 = c2973k0;
        boolean z16 = z15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1104878075);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(c2973k02) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1104878075, i15, -1, "com.expediagroup.egds.components.core.composables.EGDSRangeSliderTrack (EGDSSlider.kt:615)");
            }
            Triple<Float, Float, Float> tripleM46303Z = m46303Z(interfaceC3048aMo12172C, 0);
            float fFloatValue = tripleM46303Z.m122985a().floatValue();
            float fFloatValue2 = tripleM46303Z.m122986b().floatValue();
            float fFloatValue3 = tripleM46303Z.m122987c().floatValue();
            C2927b1 c2927b1M72688e = C24601b.f87685a.m72688e(z14, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 48, 0);
            long activeTickColor = c2927b1M72688e.getActiveTickColor();
            C2933d1 c2933d1 = C2933d1.f16675a;
            float fM134762p = C42759h.m134762p(0);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7577l(Modifier.INSTANCE, m46299V(interfaceC3048aMo12172C, 0)), 0.0f, 1, null), "track");
            k kVar = k.f57951d;
            interfaceC3048aMo12172C.mo12271u(-1306988639);
            boolean zMo12277w = interfaceC3048aMo12172C.mo12277w(fFloatValue2) | interfaceC3048aMo12172C.mo12277w(fFloatValue) | interfaceC3048aMo12172C.mo12286z(activeTickColor) | interfaceC3048aMo12172C.mo12277w(fFloatValue3);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new l(fFloatValue2, fFloatValue, activeTickColor, fFloatValue3);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            z16 = z15;
            c2973k02 = c2973k0;
            c2933d1.m11630b(c2973k02, modifierM15206a, z16, c2927b1M72688e, kVar, (Function3) objMo12199O, fM134762p, 0.0f, interfaceC3048aMo12172C, (i15 & 896) | 102260736 | C2973k0.f17092r | (i15 & 14), 128);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m(c2973k02, z14, z16, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011f  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46313j(kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r29, ed3.EGDSSliderContentDescription r30, float r31, boolean r32, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, boolean r35, int r36, androidx.compose.runtime.InterfaceC3048a r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18451q0.m46313j(kotlin.ranges.ClosedFloatingPointRange, ed3.c, float, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final void m46314k(C2939f1 c2939f1, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(512142785);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(c2939f1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(512142785, i15, -1, "com.expediagroup.egds.components.core.composables.EGDSSingleSliderTrack (EGDSSlider.kt:572)");
            }
            Triple<Float, Float, Float> tripleM46303Z = m46303Z(interfaceC3048aMo12172C, 0);
            float fFloatValue = tripleM46303Z.m122985a().floatValue();
            float fFloatValue2 = tripleM46303Z.m122986b().floatValue();
            float fFloatValue3 = tripleM46303Z.m122987c().floatValue();
            C2927b1 c2927b1M72688e = C24601b.f87685a.m72688e(z14, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 48, 0);
            long activeTickColor = c2927b1M72688e.getActiveTickColor();
            C2933d1 c2933d1 = C2933d1.f16675a;
            float fM134762p = C42759h.m134762p(0);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7577l(Modifier.INSTANCE, m46299V(interfaceC3048aMo12172C, 0)), "track");
            u uVar = u.f57987d;
            interfaceC3048aMo12172C.mo12271u(665113832);
            boolean zMo12277w = interfaceC3048aMo12172C.mo12277w(fFloatValue2) | interfaceC3048aMo12172C.mo12277w(fFloatValue) | interfaceC3048aMo12172C.mo12286z(activeTickColor) | interfaceC3048aMo12172C.mo12277w(fFloatValue3);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                v vVar = new v(fFloatValue2, fFloatValue, activeTickColor, fFloatValue3);
                interfaceC3048aMo12172C.mo12187I(vVar);
                objMo12199O = vVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            c2933d1.m11631c(c2939f1, modifierM15206a, z15, c2927b1M72688e, uVar, (Function3) objMo12199O, fM134762p, 0.0f, interfaceC3048aMo12172C, (i15 & 896) | 102260736 | C2939f1.f16850q | (i15 & 14), 128);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new w(c2939f1, z14, z15, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0129  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46315l(@org.jetbrains.annotations.NotNull ed3.AbstractC24603d r39, androidx.compose.p019ui.Modifier r40, java.lang.String r41, java.lang.String r42, boolean r43, float r44, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r45, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r46, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r47, kotlin.jvm.functions.Function1<? super kotlin.ranges.ClosedFloatingPointRange<java.lang.Float>, kotlin.Unit> r48, kotlin.jvm.functions.Function0<kotlin.Unit> r49, kotlin.jvm.functions.Function0<kotlin.Unit> r50, ed3.EGDSSliderContentDescription r51, java.lang.String r52, ed3.EGDSRangeSliderContentDescription r53, float r54, androidx.compose.runtime.InterfaceC3048a r55, int r56, int r57, int r58) {
        /*
            Method dump skipped, instructions count: 1076
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18451q0.m46315l(ed3.d, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, boolean, float, kotlin.ranges.ClosedFloatingPointRange, kotlin.ranges.ClosedFloatingPointRange, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, ed3.c, java.lang.String, ed3.a, float, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: m */
    public static final void m46316m(AbstractC24603d abstractC24603d, ClosedFloatingPointRange<Float> closedFloatingPointRange, EGDSSliderContentDescription eGDSSliderContentDescription, float f14, Function1<? super Float, Unit> function1, Function0<Unit> function0, boolean z14, Function1<? super ClosedFloatingPointRange<Float>, Unit> function12, Function0<Unit> function02, EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription, ClosedFloatingPointRange<Float> closedFloatingPointRange2, float f15, InterfaceC3048a interfaceC3048a, int i14, int i15) throws Resources.NotFoundException {
        int i16;
        EGDSSliderContentDescription eGDSSliderContentDescription2;
        float f16;
        Function1<? super Float, Unit> function13;
        Function0<Unit> function03;
        int i17;
        int i18;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2093097352);
        if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(abstractC24603d) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(closedFloatingPointRange) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            eGDSSliderContentDescription2 = eGDSSliderContentDescription;
            i16 |= interfaceC3048aMo12172C.mo12268t(eGDSSliderContentDescription2) ? 256 : 128;
        } else {
            eGDSSliderContentDescription2 = eGDSSliderContentDescription;
        }
        if ((i14 & 7168) == 0) {
            f16 = f14;
            i16 |= interfaceC3048aMo12172C.mo12277w(f16) ? 2048 : 1024;
        } else {
            f16 = f14;
        }
        if ((i14 & 57344) == 0) {
            function13 = function1;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function13) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function13 = function1;
        }
        if ((i14 & 458752) == 0) {
            function03 = function0;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 131072 : 65536;
        } else {
            function03 = function0;
        }
        if ((i14 & 3670016) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 29360128) == 0) {
            i17 = 458752;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 8388608 : 4194304;
        } else {
            i17 = 458752;
        }
        if ((i14 & 234881024) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 67108864 : 33554432;
        }
        if ((i14 & 1879048192) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(eGDSRangeSliderContentDescription) ? 536870912 : 268435456;
        }
        if ((i15 & 14) == 0) {
            i18 = i15 | (interfaceC3048aMo12172C.mo12268t(closedFloatingPointRange2) ? 4 : 2);
        } else {
            i18 = i15;
        }
        if ((i15 & 112) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12277w(f15) ? 32 : 16;
        }
        if ((1533916891 & i16) == 306783378 && (i18 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2093097352, i16, i18, "com.expediagroup.egds.components.core.composables.Slider (EGDSSlider.kt:211)");
            }
            if (abstractC24603d instanceof AbstractC24603d.SingleTicked) {
                interfaceC3048aMo12172C.mo12271u(1872237378);
                AbstractC24603d.SingleTicked singleTicked = (AbstractC24603d.SingleTicked) abstractC24603d;
                m46313j(closedFloatingPointRange, eGDSSliderContentDescription2, f16, singleTicked.getVisibleTicks(), function13, function03, z14, singleTicked.getSteps(), interfaceC3048aMo12172C, (i16 & 3670016) | (57344 & i16) | ((i16 >> 3) & 1022) | (i16 & i17), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC24603d instanceof AbstractC24603d.DualTicked) {
                interfaceC3048aMo12172C.mo12271u(1873188272);
                AbstractC24603d.DualTicked dualTicked = (AbstractC24603d.DualTicked) abstractC24603d;
                int i19 = i16 >> 18;
                m46304a(closedFloatingPointRange, function12, function02, closedFloatingPointRange2, dualTicked.getVisibleTicks(), eGDSRangeSliderContentDescription, z14, dualTicked.getSteps(), f15, interfaceC3048aMo12172C, (i16 & 3670016) | ((i16 >> 3) & 14) | (i19 & 112) | (i19 & 896) | ((i18 << 9) & 7168) | ((i16 >> 12) & i17) | ((i18 << 21) & 234881024), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1873696827);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new z(abstractC24603d, closedFloatingPointRange, eGDSSliderContentDescription, f14, function1, function0, z14, function12, function02, eGDSRangeSliderContentDescription, closedFloatingPointRange2, f15, i14, i15));
        }
    }

    /* renamed from: n */
    public static final void m46317n(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1194102633);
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
                C3049b.m12472S(-1194102633, i16, -1, "com.expediagroup.egds.components.core.composables.SliderContainer (EGDSSlider.kt:266)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(modifier, C18518c.f60317a.m48405l5(interfaceC3048aMo12172C, C18518c.f60318b)), "slider_input_container");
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
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 3) & 14));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a0(modifier, function2, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46318o(java.lang.String r75, java.lang.String r76, java.lang.String r77, androidx.compose.runtime.InterfaceC3048a r78, int r79, int r80) {
        /*
            Method dump skipped, instructions count: 713
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18451q0.m46318o(java.lang.String, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }
}
