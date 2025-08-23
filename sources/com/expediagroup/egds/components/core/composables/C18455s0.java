package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2774l3;
import androidx.compose.material.C2790p;
import androidx.compose.material.C2801r1;
import androidx.compose.material.C2808s;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.expediagroup.egds.tokens.C18525j;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import db3.C21585p;
import db3.EGDSColorTheme;
import hd3.EGDSStepInputContentDescription;
import hd3.EnumC31864a;
import hd3.EnumC31866c;
import io.ably.lib.transport.Defaults;
import jb3.C36377f;
import jr3.C37921a;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57259a;
import ob3.C57260b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.C0009e;
import p002a0.C0015k;
import p002a0.C0019o;
import p002a0.InterfaceC0016l;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p396l2.C42773v;
import p396l2.C42774w;
import p607t1.C71327f;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.TextStyle;

/* compiled from: EGDSStepInput.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a»\u0001\u0010\u0018\u001a\u00020\u00132\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2:\b\u0002\u0010\u0014\u001a4\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a±\u0001\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f26\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a9\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010!\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\bH\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0003H\u0003¢\u0006\u0004\b#\u0010$\u001ah\u0010)\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0006\u0010%\u001a\u00020\f2#\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00110'¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b((\u0012\u0006\u0012\u0004\u0018\u00010\u00130&H\u0003¢\u0006\u0004\b)\u0010*\u001a=\u00100\u001a\u00020\u00132\u0006\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00032\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00130.H\u0003¢\u0006\u0004\b0\u00101\u001a\"\u00104\u001a\u00020\u00132\u0006\u0010+\u001a\u00020'2\u0006\u00103\u001a\u000202H\u0003ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a\u001f\u00106\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b6\u00107\u001a\u000f\u00109\u001a\u000208H\u0003¢\u0006\u0004\b9\u0010:\u001a\u0017\u0010<\u001a\u0002022\u0006\u0010;\u001a\u00020\bH\u0001¢\u0006\u0004\b<\u0010=\u001a\u000f\u0010>\u001a\u000202H\u0001¢\u0006\u0004\b>\u0010?\u001a\u000f\u0010@\u001a\u000202H\u0001¢\u0006\u0004\b@\u0010?\u001a\u000f\u0010A\u001a\u000202H\u0001¢\u0006\u0004\bA\u0010?\u001a\u000f\u0010B\u001a\u000202H\u0001¢\u0006\u0004\bB\u0010?\u001a\u0017\u0010E\u001a\u0002022\u0006\u0010D\u001a\u00020CH\u0001¢\u0006\u0004\bE\u0010F\u001a\u0017\u0010G\u001a\u0002022\u0006\u0010D\u001a\u00020CH\u0001¢\u0006\u0004\bG\u0010F\u001a\u0017\u0010I\u001a\u00020H2\u0006\u0010D\u001a\u00020CH\u0003¢\u0006\u0004\bI\u0010J\u001a'\u0010N\u001a\u00020C2\u0006\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020\b2\u0006\u0010M\u001a\u00020\bH\u0003¢\u0006\u0004\bN\u0010O\u001a\u0017\u0010P\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001H\u0002¢\u0006\u0004\bP\u0010Q\u001a\u0017\u0010R\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001H\u0002¢\u0006\u0004\bR\u0010Q\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006S²\u0006\u000e\u0010\u0002\u001a\u00020\u00018\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/i1;", "", "value", "", PillElement.JSON_PROPERTY_LABEL, "Landroidx/compose/ui/Modifier;", "modifier", "description", "", "labelRequired", "incrementEnabledUntilMax", "decrementEnabledUntilMin", "Lhd3/b;", "contentDescription", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "oldValue", "newValue", "", "onChangeValue", "min", "max", "stepValue", "b", "(Ln0/i1;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;ZZZLhd3/b;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/a;III)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILjava/lang/String;Lhd3/b;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Ljava/lang/String;ZZZIIILandroidx/compose/runtime/a;III)V", "inputValue", "A", "(ILjava/lang/String;Ljava/lang/String;Lhd3/b;ZLandroidx/compose/runtime/a;I)Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "required", "g", "(Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "contentDescriptionAttributes", "Lkotlin/Function1;", "Lhd3/a;", "buttonType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IIIZZLhd3/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "type", "enabled", "testTag", "Lkotlin/Function0;", "onChangeCallback", "d", "(Lhd3/a;ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/graphics/Color;", "color", "e", "(Lhd3/a;JLandroidx/compose/runtime/a;I)V", "h", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/shape/d;", "t", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/shape/d;", "pressed", "x", "(ZLandroidx/compose/runtime/a;I)J", "D", "(Landroidx/compose/runtime/a;I)J", "C", "B", "E", "Lhd3/c;", "state", "y", "(Lhd3/c;Landroidx/compose/runtime/a;I)J", "z", "Ll2/h;", "s", "(Lhd3/c;Landroidx/compose/runtime/a;I)F", "disabled", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "focused", "w", "(ZZZLandroidx/compose/runtime/a;I)Lhd3/c;", Defaults.ABLY_VERSION_PARAM, "(I)I", "u", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.s0 */
/* loaded from: classes7.dex */
public final class C18455s0 {

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "oldValue", "newValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$a */
    public static final class a extends Lambda implements Function2<Integer, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f58076d;

        /* renamed from: e */
        public final /* synthetic */ Function2<Integer, Integer, Unit> f58077e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53449i1<Integer> interfaceC53449i1, Function2<? super Integer, ? super Integer, Unit> function2) {
            super(2);
            this.f58076d = interfaceC53449i1;
            this.f58077e = function2;
        }

        /* renamed from: a */
        public final void m46386a(int i14, int i15) {
            this.f58076d.setValue(Integer.valueOf(i15));
            Function2<Integer, Integer, Unit> function2 = this.f58077e;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(i14), Integer.valueOf(i15));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            m46386a(num.intValue(), num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f58078d;

        /* renamed from: e */
        public final /* synthetic */ String f58079e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f58080f;

        /* renamed from: g */
        public final /* synthetic */ String f58081g;

        /* renamed from: h */
        public final /* synthetic */ boolean f58082h;

        /* renamed from: i */
        public final /* synthetic */ boolean f58083i;

        /* renamed from: j */
        public final /* synthetic */ boolean f58084j;

        /* renamed from: k */
        public final /* synthetic */ EGDSStepInputContentDescription f58085k;

        /* renamed from: l */
        public final /* synthetic */ Function2<Integer, Integer, Unit> f58086l;

        /* renamed from: m */
        public final /* synthetic */ int f58087m;

        /* renamed from: n */
        public final /* synthetic */ int f58088n;

        /* renamed from: o */
        public final /* synthetic */ int f58089o;

        /* renamed from: p */
        public final /* synthetic */ int f58090p;

        /* renamed from: q */
        public final /* synthetic */ int f58091q;

        /* renamed from: r */
        public final /* synthetic */ int f58092r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53449i1<Integer> interfaceC53449i1, String str, Modifier modifier, String str2, boolean z14, boolean z15, boolean z16, EGDSStepInputContentDescription eGDSStepInputContentDescription, Function2<? super Integer, ? super Integer, Unit> function2, int i14, int i15, int i16, int i17, int i18, int i19) {
            super(2);
            this.f58078d = interfaceC53449i1;
            this.f58079e = str;
            this.f58080f = modifier;
            this.f58081g = str2;
            this.f58082h = z14;
            this.f58083i = z15;
            this.f58084j = z16;
            this.f58085k = eGDSStepInputContentDescription;
            this.f58086l = function2;
            this.f58087m = i14;
            this.f58088n = i15;
            this.f58089o = i16;
            this.f58090p = i17;
            this.f58091q = i18;
            this.f58092r = i19;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18455s0.m46361b(this.f58078d, this.f58079e, this.f58080f, this.f58081g, this.f58082h, this.f58083i, this.f58084j, this.f58085k, this.f58086l, this.f58087m, this.f58088n, this.f58089o, interfaceC3048a, C53512x1.m167679a(this.f58090p | 1), C53512x1.m167679a(this.f58091q), this.f58092r);
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58093d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(1);
            this.f58093d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f58093d);
            C77035t.m241666u0(semantics, "EGDSStepInput");
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lhd3/a;", "buttonType", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lhd3/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$d */
    public static final class d extends Lambda implements Function1<EnumC31864a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f58094d;

        /* renamed from: e */
        public final /* synthetic */ int f58095e;

        /* renamed from: f */
        public final /* synthetic */ int f58096f;

        /* renamed from: g */
        public final /* synthetic */ Function2<Integer, Integer, Unit> f58097g;

        /* renamed from: h */
        public final /* synthetic */ int f58098h;

        /* renamed from: i */
        public final /* synthetic */ View f58099i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(int i14, int i15, int i16, Function2<? super Integer, ? super Integer, Unit> function2, int i17, View view) {
            super(1);
            this.f58094d = i14;
            this.f58095e = i15;
            this.f58096f = i16;
            this.f58097g = function2;
            this.f58098h = i17;
            this.f58099i = view;
        }

        /* renamed from: a */
        public final void m46387a(@NotNull EnumC31864a buttonType) {
            Intrinsics.checkNotNullParameter(buttonType, "buttonType");
            int i14 = this.f58094d;
            if (buttonType == EnumC31864a.f119786d) {
                if (i14 < C18455s0.m46380u(this.f58095e)) {
                    int i15 = this.f58094d;
                    i14 = this.f58096f + i15;
                    this.f58097g.invoke(Integer.valueOf(i15), Integer.valueOf(i14));
                }
            } else if (i14 > C18455s0.m46381v(this.f58098h)) {
                int i16 = this.f58094d;
                i14 = i16 - this.f58096f;
                this.f58097g.invoke(Integer.valueOf(i16), Integer.valueOf(i14));
            }
            this.f58099i.announceForAccessibility(String.valueOf(i14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC31864a enumC31864a) {
            m46387a(enumC31864a);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f58100d;

        /* renamed from: e */
        public final /* synthetic */ String f58101e;

        /* renamed from: f */
        public final /* synthetic */ EGDSStepInputContentDescription f58102f;

        /* renamed from: g */
        public final /* synthetic */ Function2<Integer, Integer, Unit> f58103g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f58104h;

        /* renamed from: i */
        public final /* synthetic */ String f58105i;

        /* renamed from: j */
        public final /* synthetic */ boolean f58106j;

        /* renamed from: k */
        public final /* synthetic */ boolean f58107k;

        /* renamed from: l */
        public final /* synthetic */ boolean f58108l;

        /* renamed from: m */
        public final /* synthetic */ int f58109m;

        /* renamed from: n */
        public final /* synthetic */ int f58110n;

        /* renamed from: o */
        public final /* synthetic */ int f58111o;

        /* renamed from: p */
        public final /* synthetic */ int f58112p;

        /* renamed from: q */
        public final /* synthetic */ int f58113q;

        /* renamed from: r */
        public final /* synthetic */ int f58114r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(int i14, String str, EGDSStepInputContentDescription eGDSStepInputContentDescription, Function2<? super Integer, ? super Integer, Unit> function2, Modifier modifier, String str2, boolean z14, boolean z15, boolean z16, int i15, int i16, int i17, int i18, int i19, int i24) {
            super(2);
            this.f58100d = i14;
            this.f58101e = str;
            this.f58102f = eGDSStepInputContentDescription;
            this.f58103g = function2;
            this.f58104h = modifier;
            this.f58105i = str2;
            this.f58106j = z14;
            this.f58107k = z15;
            this.f58108l = z16;
            this.f58109m = i15;
            this.f58110n = i16;
            this.f58111o = i17;
            this.f58112p = i18;
            this.f58113q = i19;
            this.f58114r = i24;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18455s0.m46360a(this.f58100d, this.f58101e, this.f58102f, this.f58103g, this.f58104h, this.f58105i, this.f58106j, this.f58107k, this.f58108l, this.f58109m, this.f58110n, this.f58111o, interfaceC3048a, C53512x1.m167679a(this.f58112p | 1), C53512x1.m167679a(this.f58113q), this.f58114r);
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$f */
    public static final class f extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<EnumC31864a, Unit> f58115d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super EnumC31864a, Unit> function1) {
            super(0);
            this.f58115d = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f58115d.invoke(EnumC31864a.f119787e);
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$g */
    public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final g f58116d = new g();

        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241666u0(clearAndSetSemantics, "stepInputValue");
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$h */
    public static final class h extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<EnumC31864a, Unit> f58117d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Function1<? super EnumC31864a, Unit> function1) {
            super(0);
            this.f58117d = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f58117d.invoke(EnumC31864a.f119786d);
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$i */
    public static final class i extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public final /* synthetic */ int f58118d;

        /* renamed from: e */
        public final /* synthetic */ int f58119e;

        /* renamed from: f */
        public final /* synthetic */ boolean f58120f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i14, int i15, boolean z14) {
            super(0);
            this.f58118d = i14;
            this.f58119e = i15;
            this.f58120f = z14;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.f58118d > C18455s0.m46381v(this.f58119e) && this.f58120f);
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$j */
    public static final class j extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public final /* synthetic */ int f58121d;

        /* renamed from: e */
        public final /* synthetic */ int f58122e;

        /* renamed from: f */
        public final /* synthetic */ boolean f58123f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i14, int i15, boolean z14) {
            super(0);
            this.f58121d = i14;
            this.f58122e = i15;
            this.f58123f = z14;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.f58121d < C18455s0.m46380u(this.f58122e) && this.f58123f);
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f58124d;

        /* renamed from: e */
        public final /* synthetic */ int f58125e;

        /* renamed from: f */
        public final /* synthetic */ int f58126f;

        /* renamed from: g */
        public final /* synthetic */ boolean f58127g;

        /* renamed from: h */
        public final /* synthetic */ boolean f58128h;

        /* renamed from: i */
        public final /* synthetic */ EGDSStepInputContentDescription f58129i;

        /* renamed from: j */
        public final /* synthetic */ Function1<EnumC31864a, Unit> f58130j;

        /* renamed from: k */
        public final /* synthetic */ int f58131k;

        /* renamed from: l */
        public final /* synthetic */ int f58132l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(int i14, int i15, int i16, boolean z14, boolean z15, EGDSStepInputContentDescription eGDSStepInputContentDescription, Function1<? super EnumC31864a, Unit> function1, int i17, int i18) {
            super(2);
            this.f58124d = i14;
            this.f58125e = i15;
            this.f58126f = i16;
            this.f58127g = z14;
            this.f58128h = z15;
            this.f58129i = eGDSStepInputContentDescription;
            this.f58130j = function1;
            this.f58131k = i17;
            this.f58132l = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18455s0.m46362c(this.f58124d, this.f58125e, this.f58126f, this.f58127g, this.f58128h, this.f58129i, this.f58130j, interfaceC3048a, C53512x1.m167679a(this.f58131k | 1), this.f58132l);
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$l */
    public static final class l extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58133d;

        /* renamed from: e */
        public final /* synthetic */ String f58134e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, String str2) {
            super(1);
            this.f58133d = str;
            this.f58134e = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f58133d);
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            C77035t.m241666u0(semantics, this.f58134e);
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC31866c f58135d;

        /* renamed from: e */
        public final /* synthetic */ boolean f58136e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f58137f;

        /* renamed from: g */
        public final /* synthetic */ boolean f58138g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC0016l f58139h;

        /* renamed from: i */
        public final /* synthetic */ EnumC31864a f58140i;

        /* renamed from: j */
        public final /* synthetic */ long f58141j;

        /* compiled from: EGDSStepInput.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.s0$m$a */
        public static final class a extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EnumC31864a f58142d;

            /* renamed from: e */
            public final /* synthetic */ long f58143e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EnumC31864a enumC31864a, long j14) {
                super(3);
                this.f58142d = enumC31864a;
                this.f58143e = j14;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2035o1 OutlinedButton, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
                if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1612834134, i14, -1, "com.expediagroup.egds.components.core.composables.StepButton.<anonymous>.<anonymous> (EGDSStepInput.kt:387)");
                }
                C18455s0.m46364e(this.f58142d, this.f58143e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(EnumC31866c enumC31866c, boolean z14, Function0<Unit> function0, boolean z15, InterfaceC0016l interfaceC0016l, EnumC31864a enumC31864a, long j14) {
            super(2);
            this.f58135d = enumC31866c;
            this.f58136e = z14;
            this.f58137f = function0;
            this.f58138g = z15;
            this.f58139h = interfaceC0016l;
            this.f58140i = enumC31864a;
            this.f58141j = j14;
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
                C3049b.m12472S(-79066872, i14, -1, "com.expediagroup.egds.components.core.composables.StepButton.<anonymous> (EGDSStepInput.kt:372)");
            }
            C2808s.m11169c(this.f58137f, C2043r1.m7580o(Modifier.INSTANCE, C18518c.f60317a.m48288W5(interfaceC3048a, C18518c.f60318b)), this.f58138g, this.f58139h, null, C18455s0.m46379t(interfaceC3048a, 0), C1962k.m7183a(C18455s0.m46378s(this.f58135d, interfaceC3048a, 0), C18455s0.m46384y(this.f58135d, interfaceC3048a, 0)), C2790p.f15262a.m11100h(C18455s0.m46383x(this.f58136e, interfaceC3048a, 0), C18455s0.m46383x(this.f58136e, interfaceC3048a, 0), 0L, interfaceC3048a, C2790p.f15273l << 9, 4), null, C76975c.m241308e(1612834134, true, new a(this.f58140i, this.f58141j), interfaceC3048a, 54), interfaceC3048a, 805309440, 272);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC31864a f58144d;

        /* renamed from: e */
        public final /* synthetic */ boolean f58145e;

        /* renamed from: f */
        public final /* synthetic */ String f58146f;

        /* renamed from: g */
        public final /* synthetic */ String f58147g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f58148h;

        /* renamed from: i */
        public final /* synthetic */ int f58149i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(EnumC31864a enumC31864a, boolean z14, String str, String str2, Function0<Unit> function0, int i14) {
            super(2);
            this.f58144d = enumC31864a;
            this.f58145e = z14;
            this.f58146f = str;
            this.f58147g = str2;
            this.f58148h = function0;
            this.f58149i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18455s0.m46363d(this.f58144d, this.f58145e, this.f58146f, this.f58147g, this.f58148h, interfaceC3048a, C53512x1.m167679a(this.f58149i | 1));
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC31864a f58150d;

        /* renamed from: e */
        public final /* synthetic */ long f58151e;

        /* renamed from: f */
        public final /* synthetic */ int f58152f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(EnumC31864a enumC31864a, long j14, int i14) {
            super(2);
            this.f58150d = enumC31864a;
            this.f58151e = j14;
            this.f58152f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18455s0.m46364e(this.f58150d, this.f58151e, interfaceC3048a, C53512x1.m167679a(this.f58152f | 1));
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$p */
    public static final class p extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final p f58153d = new p();

        public p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241666u0(clearAndSetSemantics, "stepInputDescription");
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58154d;

        /* renamed from: e */
        public final /* synthetic */ int f58155e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(String str, int i14) {
            super(2);
            this.f58154d = str;
            this.f58155e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18455s0.m46365f(this.f58154d, interfaceC3048a, C53512x1.m167679a(this.f58155e | 1));
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$r */
    public static final class r extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final r f58156d = new r();

        public r() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241666u0(clearAndSetSemantics, "stepInputLabel");
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$s */
    public static final class s extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58157d;

        /* renamed from: e */
        public final /* synthetic */ boolean f58158e;

        /* renamed from: f */
        public final /* synthetic */ int f58159f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(String str, boolean z14, int i14) {
            super(2);
            this.f58157d = str;
            this.f58158e = z14;
            this.f58159f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18455s0.m46366g(this.f58157d, this.f58158e, interfaceC3048a, C53512x1.m167679a(this.f58159f | 1));
        }
    }

    /* compiled from: EGDSStepInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.s0$t */
    public static final class t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f58160d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f58161e;

        /* renamed from: f */
        public final /* synthetic */ int f58162f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(int i14, Modifier modifier, int i15) {
            super(2);
            this.f58160d = i14;
            this.f58161e = modifier;
            this.f58162f = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18455s0.m46367h(this.f58160d, this.f58161e, interfaceC3048a, C53512x1.m167679a(this.f58162f | 1));
        }
    }

    /* renamed from: A */
    public static final String m46355A(int i14, String str, String str2, EGDSStepInputContentDescription eGDSStepInputContentDescription, boolean z14, InterfaceC3048a interfaceC3048a, int i15) {
        String string;
        interfaceC3048a.mo12271u(-1701913404);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1701913404, i15, -1, "com.expediagroup.egds.components.core.composables.stepInputContentDescription (EGDSStepInput.kt:219)");
        }
        if (eGDSStepInputContentDescription.getContentDescription() != null) {
            string = i14 + " " + eGDSStepInputContentDescription.getContentDescription();
        } else {
            interfaceC3048a.mo12271u(7425488);
            String strM223057b = z14 ? C71330i.m223057b(C18376R.string.required_content_description, interfaceC3048a, 0) : "";
            interfaceC3048a.mo12262r();
            C37921a c37921aM113662l = C37921a.m113651c((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), C18376R.string.step_input_content_description_TEMPLATE).m113662l("value", String.valueOf(i14)).m113662l(PillElement.JSON_PROPERTY_LABEL, str + " " + strM223057b);
            if (str2 == null) {
                str2 = "";
            }
            string = c37921aM113662l.m113662l("description", str2).m113657b().toString();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return string;
    }

    /* renamed from: B */
    public static final long m46356B(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2125273284);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2125273284, i14, -1, "com.expediagroup.egds.components.core.composables.stepInputDescriptionTextColor (EGDSStepInput.kt:445)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47569fo = colorM13116j == null ? C18516a.f60310a.m47569fo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47569fo;
    }

    /* renamed from: C */
    public static final long m46357C(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-131073484);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-131073484, i14, -1, "com.expediagroup.egds.components.core.composables.stepInputLabelTextColor (EGDSStepInput.kt:441)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47623ho = colorM13116j == null ? C18516a.f60310a.m47623ho(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47623ho;
    }

    /* renamed from: D */
    public static final long m46358D(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1723157539);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1723157539, i14, -1, "com.expediagroup.egds.components.core.composables.stepInputRequiredIndicatorColor (EGDSStepInput.kt:436)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getCritical()) : null;
        long jM47596go = colorM13116j == null ? C18516a.f60310a.m47596go(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47596go;
    }

    /* renamed from: E */
    public static final long m46359E(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(476722993);
        if (C3049b.m12463J()) {
            C3049b.m12472S(476722993, i14, -1, "com.expediagroup.egds.components.core.composables.stepInputValueTextColor (EGDSStepInput.kt:449)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47649io = colorM13116j == null ? C18516a.f60310a.m47649io(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47649io;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0133  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46360a(int r32, @org.jetbrains.annotations.NotNull java.lang.String r33, @org.jetbrains.annotations.NotNull hd3.EGDSStepInputContentDescription r34, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.p019ui.Modifier r36, java.lang.String r37, boolean r38, boolean r39, boolean r40, int r41, int r42, int r43, androidx.compose.runtime.InterfaceC3048a r44, int r45, int r46, int r47) {
        /*
            Method dump skipped, instructions count: 1152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18455s0.m46360a(int, java.lang.String, hd3.b, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, java.lang.String, boolean, boolean, boolean, int, int, int, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012d  */
    @kotlin.Deprecated
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46361b(@org.jetbrains.annotations.NotNull kotlin.InterfaceC53449i1<java.lang.Integer> r34, @org.jetbrains.annotations.NotNull java.lang.String r35, androidx.compose.p019ui.Modifier r36, java.lang.String r37, boolean r38, boolean r39, boolean r40, @org.jetbrains.annotations.NotNull hd3.EGDSStepInputContentDescription r41, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r42, int r43, int r44, int r45, androidx.compose.runtime.InterfaceC3048a r46, int r47, int r48, int r49) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18455s0.m46361b(n0.i1, java.lang.String, androidx.compose.ui.Modifier, java.lang.String, boolean, boolean, boolean, hd3.b, kotlin.jvm.functions.Function2, int, int, int, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013a  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46362c(int r23, int r24, int r25, boolean r26, boolean r27, hd3.EGDSStepInputContentDescription r28, kotlin.jvm.functions.Function1<? super hd3.EnumC31864a, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18455s0.m46362c(int, int, int, boolean, boolean, hd3.b, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final void m46363d(EnumC31864a enumC31864a, boolean z14, String str, String str2, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Function0<Unit> function02;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1319254476);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC31864a) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        if ((57344 & i14) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function02 = function0;
        }
        if ((46811 & i15) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1319254476, i15, -1, "com.expediagroup.egds.components.core.composables.StepButton (EGDSStepInput.kt:348)");
            }
            interfaceC3048aMo12172C.mo12271u(1601659915);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            boolean zBooleanValue = C0019o.m23a(interfaceC0016l, interfaceC3048aMo12172C, 6).getValue().booleanValue();
            EnumC31866c enumC31866cM46382w = m46382w(!z14, zBooleanValue, C0009e.m10a(interfaceC0016l, interfaceC3048aMo12172C, 6).getValue().booleanValue(), interfaceC3048aMo12172C, 0);
            long jM46385z = m46385z(enumC31866cM46382w, interfaceC3048aMo12172C, 0);
            int i16 = i15;
            Modifier modifierM178535h = C57260b.m178535h(C2258n.m8469b(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48310Z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC0016l, null, z14, null, null, function02, 24, null), z14, C18525j.f60330a.m48605m(interfaceC3048aMo12172C, C18525j.f60331b), interfaceC3048aMo12172C, i16 & 112, 0);
            interfaceC3048aMo12172C.mo12271u(1601683935);
            boolean z15 = ((i16 & 896) == 256) | ((i16 & 7168) == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new l(str, str2);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2774l3.m10993a(C77028m.m241497e(modifierM178535h, true, (Function1) objMo12199O2), null, Color.INSTANCE.m13137g(), 0L, null, 0.0f, C76975c.m241308e(-79066872, true, new m(enumC31866cM46382w, zBooleanValue, function0, z14, interfaceC0016l, enumC31864a, jM46385z), interfaceC3048aMo12172C, 54), interfaceC3048a2, 1573248, 58);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new n(enumC31864a, z14, str, str2, function0, i14));
        }
    }

    /* renamed from: e */
    public static final void m46364e(EnumC31864a enumC31864a, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        AbstractC31158c abstractC31158cM48542K;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1114160522);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC31864a) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1114160522, i15, -1, "com.expediagroup.egds.components.core.composables.StepIcon (EGDSStepInput.kt:393)");
            }
            if (enumC31864a == EnumC31864a.f119786d) {
                interfaceC3048aMo12172C.mo12271u(78963606);
                abstractC31158cM48542K = C18522g.f60324a.m48554b(interfaceC3048aMo12172C, C18522g.f60325b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(79002387);
                abstractC31158cM48542K = C18522g.f60324a.m48542K(interfaceC3048aMo12172C, C18522g.f60325b);
                interfaceC3048aMo12172C.mo12262r();
            }
            C2801r1.m11139a(abstractC31158cM48542K, "", C1882e.m6778d(C2043r1.m7580o(Modifier.INSTANCE, C18518c.f60317a.m48303Y5(interfaceC3048aMo12172C, C18518c.f60318b)), Color.INSTANCE.m13137g(), null, 2, null), j14, interfaceC3048aMo12172C, ((i15 << 6) & 7168) | 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new o(enumC31864a, j14, i14));
        }
    }

    /* renamed from: f */
    public static final void m46365f(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1893234716);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1893234716, i15, -1, "com.expediagroup.egds.components.core.composables.StepInputDescription (EGDSStepInput.kt:274)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C77028m.m241495c(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48296X5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), p.f58153d), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m257796c(C72522f.f292892a.m228447D0(interfaceC3048aMo12172C, C72522f.f292893b), m46356B(interfaceC3048aMo12172C, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, C33519j.INSTANCE.m99528d(), 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16220158, null), interfaceC3048a2, i15 & 14, 0, 65532);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new q(str, i14));
        }
    }

    /* renamed from: g */
    public static final void m46366g(String str, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-255804160);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-255804160, i15, -1, "com.expediagroup.egds.components.core.composables.StepInputLabel (EGDSStepInput.kt:239)");
            }
            long jM178521b = C57259a.m178521b(C18376R.dimen.step_input__label__required_indicator__spacing_between, interfaceC3048aMo12172C, 0);
            C72522f c72522f = C72522f.f292892a;
            int i16 = C72522f.f292893b;
            TextStyle textStyleM228449E0 = c72522f.m228449E0(interfaceC3048aMo12172C, i16);
            long jM46357C = m46357C(interfaceC3048aMo12172C, 0);
            C33519j.Companion companion = C33519j.INSTANCE;
            TextStyle textStyleM257796c = TextStyle.m257796c(textStyleM228449E0, jM46357C, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, companion.m99528d(), 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16220158, null);
            C81400d.a aVar = new C81400d.a(str);
            aVar.m257444c(textStyleM257796c.getSpanStyle(), 0, str.length());
            interfaceC3048aMo12172C.mo12271u(397543159);
            if (z14) {
                TextStyle textStyleM228449E02 = c72522f.m228449E0(interfaceC3048aMo12172C, i16);
                long jM46358D = m46358D(interfaceC3048aMo12172C, 0);
                int iM99528d = companion.m99528d();
                C42774w.m134872b(jM178521b);
                TextStyle textStyleM257796c2 = TextStyle.m257796c(textStyleM228449E02, jM46358D, 0L, null, null, null, null, null, C42774w.m134879i(C42773v.m134864f(jM178521b), (float) (C42773v.m134866h(jM178521b) * 1.5d)), null, null, null, 0L, null, null, null, iM99528d, 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16220030, null);
                aVar.m257448g("*");
                aVar.m257444c(textStyleM257796c2.getSpanStyle(), str.length(), aVar.m257451j());
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10604c(aVar.m257458q(), C77028m.m241495c(Modifier.INSTANCE, r.f58156d), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, interfaceC3048a2, 0, 0, 262140);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new s(str, z14, i14));
        }
    }

    /* renamed from: h */
    public static final void m46367h(int i14, Modifier modifier, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1164809388);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1164809388, i16, -1, "com.expediagroup.egds.components.core.composables.StepValue (EGDSStepInput.kt:411)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(String.valueOf(i14), C2043r1.m7567b(modifier, C18518c.f60317a.m48318a6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), m46359E(interfaceC3048aMo12172C, 0), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 1, 0, null, C7835a.m32277c(C72522f.f292892a.m228451F0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, 0, 3072, 56824);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new t(i14, modifier, i15));
        }
    }

    /* renamed from: s */
    public static final float m46378s(EnumC31866c enumC31866c, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(154047257);
        if (C3049b.m12463J()) {
            C3049b.m12472S(154047257, i14, -1, "com.expediagroup.egds.components.core.composables.borderWidth (EGDSStepInput.kt:465)");
        }
        float fM223050a = C71327f.m223050a(enumC31866c.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_BORDER_WIDTH java.lang.String(), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM223050a;
    }

    /* renamed from: t */
    public static final RoundedCornerShape m46379t(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(484404120);
        if (C3049b.m12463J()) {
            C3049b.m12472S(484404120, i14, -1, "com.expediagroup.egds.components.core.composables.circularShape (EGDSStepInput.kt:424)");
        }
        RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C18518c.f60317a.m48280V5(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8720d;
    }

    /* renamed from: u */
    public static final int m46380u(int i14) {
        if (i14 > 99) {
            return 99;
        }
        if (i14 < 0) {
            return 0;
        }
        return i14;
    }

    /* renamed from: v */
    public static final int m46381v(int i14) {
        if (i14 < 0) {
            return 0;
        }
        if (i14 > 99) {
            return 99;
        }
        return i14;
    }

    /* renamed from: w */
    public static final EnumC31866c m46382w(boolean z14, boolean z15, boolean z16, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1802793078);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1802793078, i14, -1, "com.expediagroup.egds.components.core.composables.state (EGDSStepInput.kt:468)");
        }
        EnumC31866c enumC31866c = z14 ? EnumC31866c.f119793g : z15 ? EnumC31866c.f119794h : z16 ? EnumC31866c.f119796j : EnumC31866c.f119795i;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return enumC31866c;
    }

    /* renamed from: x */
    public static final long m46383x(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        interfaceC3048a.mo12271u(-1426454703);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1426454703, i14, -1, "com.expediagroup.egds.components.core.composables.stepInputButtonBackgroundColor (EGDSStepInput.kt:427)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            colorM13116j = Color.m13116j(z14 ? eGDSColorTheme.getSecondaryContainer() : eGDSColorTheme.getSurfaceLowElevation());
        } else {
            colorM13116j = null;
        }
        long jM47542eo = colorM13116j == null ? C18516a.f60310a.m47542eo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47542eo;
    }

    /* renamed from: y */
    public static final long m46384y(@NotNull EnumC31866c state, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        Intrinsics.checkNotNullParameter(state, "state");
        interfaceC3048a.mo12271u(-224299403);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-224299403, i14, -1, "com.expediagroup.egds.components.core.composables.stepInputButtonBorderColor (EGDSStepInput.kt:452)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            colorM13116j = Color.m13116j(state == EnumC31866c.f119796j ? eGDSColorTheme.getOutlineFocus() : eGDSColorTheme.getOutline());
        } else {
            colorM13116j = null;
        }
        long jM108770a = colorM13116j == null ? C36377f.m108770a(state.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_BORDER_COLOR java.lang.String(), interfaceC3048a, 0) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }

    /* renamed from: z */
    public static final long m46385z(@NotNull EnumC31866c state, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(state, "state");
        interfaceC3048a.mo12271u(-647037182);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-647037182, i14, -1, "com.expediagroup.egds.components.core.composables.stepInputButtonIconColor (EGDSStepInput.kt:459)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM108770a = colorM13116j == null ? C36377f.m108770a(state.getIconColor(), interfaceC3048a, 0) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }
}
