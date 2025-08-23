package androidx.compose.foundation.layout;

import androidx.collection.C1747d0;
import androidx.collection.C1750e0;
import androidx.collection.C1763l;
import androidx.collection.C1771p;
import androidx.compose.foundation.layout.AbstractC2001e0;
import androidx.compose.foundation.layout.AbstractC2050u;
import androidx.compose.foundation.layout.C1989b0;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3337q0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p500p0.C59138b;

/* compiled from: FlowLayout.kt */
@Metadata(m122959d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u001ad\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001aZ\u0010\u001f\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182#\u0010\u001c\u001a\u001f\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b\u000e2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0097\u0001\u0010#\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182#\u0010\u001c\u001a\u001f\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b\u000e2#\u0010!\u001a\u001f\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b\u000e2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0013H\u0002¢\u0006\u0004\b#\u0010$\u001a]\u0010*\u001a\u00020)2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0013H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0097\u0001\u0010,\u001a\u00020)2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182#\u0010\u001c\u001a\u001f\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b\u000e2#\u0010!\u001a\u001f\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b\u000e2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0013H\u0002¢\u0006\u0004\b,\u0010-\u001a\\\u0010:\u001a\u000209*\u00020.2\u0006\u00100\u001a\u00020/2\f\u00103\u001a\b\u0012\u0004\u0012\u000202012\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002042\u0006\u00108\u001a\u0002072\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0013H\u0000ø\u0001\u0000¢\u0006\u0004\b:\u0010;\u001a%\u0010>\u001a\u0004\u0018\u000102*\b\u0012\u0004\u0012\u000202012\b\u0010=\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0004\b>\u0010?\u001a#\u0010B\u001a\u00020\u0006*\u00020\u00192\u0006\u0010A\u001a\u00020@2\u0006\u0010!\u001a\u00020\u0006H\u0000¢\u0006\u0004\bB\u0010C\u001a#\u0010D\u001a\u00020\u0006*\u00020\u00192\u0006\u0010A\u001a\u00020@2\u0006\u0010\u001c\u001a\u00020\u0006H\u0000¢\u0006\u0004\bD\u0010C\u001a<\u0010H\u001a\u00020)*\u0002022\u0006\u00100\u001a\u00020/2\u0006\u00108\u001a\u00020E2\u0014\u0010G\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010F\u0012\u0004\u0012\u00020\r0\u000bH\u0000ø\u0001\u0000¢\u0006\u0004\bH\u0010I\u001aT\u0010P\u001a\u000209*\u00020.2\u0006\u00108\u001a\u0002072\u0006\u0010J\u001a\u00020\u00062\u0006\u0010K\u001a\u00020\u00062\u0006\u0010'\u001a\u00020%2\f\u0010M\u001a\b\u0012\u0004\u0012\u0002090L2\u0006\u0010N\u001a\u00020/2\u0006\u0010O\u001a\u00020%H\u0000ø\u0001\u0000¢\u0006\u0004\bP\u0010Q\"\u001a\u0010V\u001a\u00020R8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010S\u001a\u0004\bT\u0010U\"\u001a\u0010Y\u001a\u00020R8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bW\u0010S\u001a\u0004\bX\u0010U\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006Z"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "", "maxItemsInEachRow", "maxLines", "Landroidx/compose/foundation/layout/j0;", HeadingElement.JSON_PROPERTY_OVERFLOW, "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/k0;", "", "Lkotlin/ExtensionFunctionType;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/g$e;Landroidx/compose/foundation/layout/g$m;IILandroidx/compose/foundation/layout/j0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "maxItemsInMainAxis", "Landroidx/compose/foundation/layout/f0;", "overflowState", "Landroidx/compose/ui/layout/q0;", "n", "(Landroidx/compose/foundation/layout/g$e;Landroidx/compose/foundation/layout/g$m;IILandroidx/compose/foundation/layout/f0;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/layout/q0;", "", "Landroidx/compose/ui/layout/r;", "children", "Lkotlin/Function3;", "mainAxisSize", "crossAxisAvailable", "mainAxisSpacing", "j", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;III)I", "crossAxisSize", "crossAxisSpacing", "l", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IIIIILandroidx/compose/foundation/layout/f0;)I", "", "mainAxisSizes", "crossAxisSizes", "mainAxisAvailable", "Landroidx/collection/l;", "h", "(Ljava/util/List;[I[IIIIIILandroidx/compose/foundation/layout/f0;)J", "g", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IIIIILandroidx/compose/foundation/layout/f0;)J", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/foundation/layout/h0;", "measurePolicy", "", "Landroidx/compose/ui/layout/j0;", "measurablesIterator", "Ll2/h;", "mainAxisSpacingDp", "crossAxisSpacingDp", "Landroidx/compose/foundation/layout/c1;", "constraints", "Landroidx/compose/ui/layout/l0;", "e", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/foundation/layout/h0;Ljava/util/Iterator;FFJIILandroidx/compose/foundation/layout/f0;)Landroidx/compose/ui/layout/l0;", "Landroidx/compose/foundation/layout/g0;", "info", "o", "(Ljava/util/Iterator;Landroidx/compose/foundation/layout/g0;)Landroidx/compose/ui/layout/j0;", "", "isHorizontal", "i", "(Landroidx/compose/ui/layout/r;ZI)I", PhoneLaunchActivity.TAG, "Ll2/b;", "Landroidx/compose/ui/layout/c1;", "storePlaceable", "k", "(Landroidx/compose/ui/layout/j0;Landroidx/compose/foundation/layout/h0;JLkotlin/jvm/functions/Function1;)J", "mainAxisTotalSize", "crossAxisTotalSize", "Lp0/b;", "items", "measureHelper", "outPosition", "m", "(Landroidx/compose/ui/layout/m0;JII[ILp0/b;Landroidx/compose/foundation/layout/h0;[I)Landroidx/compose/ui/layout/l0;", "Landroidx/compose/foundation/layout/u;", "Landroidx/compose/foundation/layout/u;", "getCROSS_AXIS_ALIGNMENT_TOP", "()Landroidx/compose/foundation/layout/u;", "CROSS_AXIS_ALIGNMENT_TOP", "b", "getCROSS_AXIS_ALIGNMENT_START", "CROSS_AXIS_ALIGNMENT_START", "foundation-layout_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.d0 */
/* loaded from: classes.dex */
public final class C1997d0 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC2050u f10025a;

    /* renamed from: b */
    @NotNull
    public static final AbstractC2050u f10026b;

    /* compiled from: FlowLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.d0$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f10027d;

        /* renamed from: e */
        public final /* synthetic */ C2008g.e f10028e;

        /* renamed from: f */
        public final /* synthetic */ C2008g.m f10029f;

        /* renamed from: g */
        public final /* synthetic */ int f10030g;

        /* renamed from: h */
        public final /* synthetic */ int f10031h;

        /* renamed from: i */
        public final /* synthetic */ C2019j0 f10032i;

        /* renamed from: j */
        public final /* synthetic */ Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> f10033j;

        /* renamed from: k */
        public final /* synthetic */ int f10034k;

        /* renamed from: l */
        public final /* synthetic */ int f10035l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, C2008g.e eVar, C2008g.m mVar, int i14, int i15, C2019j0 c2019j0, Function3<? super InterfaceC2022k0, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i16, int i17) {
            super(2);
            this.f10027d = modifier;
            this.f10028e = eVar;
            this.f10029f = mVar;
            this.f10030g = i14;
            this.f10031h = i15;
            this.f10032i = c2019j0;
            this.f10033j = function3;
            this.f10034k = i16;
            this.f10035l = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C1997d0.m7318a(this.f10027d, this.f10028e, this.f10029f, this.f10030g, this.f10031h, this.f10032i, this.f10033j, interfaceC3048a, C53512x1.m167679a(this.f10034k | 1), this.f10035l);
        }
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.d0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> f10036d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function3<? super InterfaceC2022k0, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f10036d = function3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-139531073, i14, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
            }
            this.f10036d.invoke(C2025l0.f10206b, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/c1;", "placeable", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.d0$c */
    public static final class c extends Lambda implements Function1<AbstractC3298c1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<AbstractC3298c1> f10037d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.ObjectRef<AbstractC3298c1> objectRef) {
            super(1);
            this.f10037d = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final void m7333a(AbstractC3298c1 abstractC3298c1) {
            this.f10037d.f160328d = abstractC3298c1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1 abstractC3298c1) {
            m7333a(abstractC3298c1);
            return Unit.f159932a;
        }
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/c1;", "placeable", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.d0$d */
    public static final class d extends Lambda implements Function1<AbstractC3298c1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<AbstractC3298c1> f10038d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.ObjectRef<AbstractC3298c1> objectRef) {
            super(1);
            this.f10038d = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final void m7334a(AbstractC3298c1 abstractC3298c1) {
            this.f10038d.f160328d = abstractC3298c1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1 abstractC3298c1) {
            m7334a(abstractC3298c1);
            return Unit.f159932a;
        }
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<anonymous parameter 1>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;II)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.d0$e */
    public static final class e extends Lambda implements Function3<InterfaceC3338r, Integer, Integer, Integer> {

        /* renamed from: d */
        public final /* synthetic */ int[] f10039d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int[] iArr) {
            super(3);
            this.f10039d = iArr;
        }

        @NotNull
        /* renamed from: a */
        public final Integer m7335a(@NotNull InterfaceC3338r interfaceC3338r, int i14, int i15) {
            return Integer.valueOf(this.f10039d[i14]);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num, Integer num2) {
            return m7335a(interfaceC3338r, num.intValue(), num2.intValue());
        }
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<anonymous parameter 1>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;II)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.d0$f */
    public static final class f extends Lambda implements Function3<InterfaceC3338r, Integer, Integer, Integer> {

        /* renamed from: d */
        public final /* synthetic */ int[] f10040d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int[] iArr) {
            super(3);
            this.f10040d = iArr;
        }

        @NotNull
        /* renamed from: a */
        public final Integer m7336a(@NotNull InterfaceC3338r interfaceC3338r, int i14, int i15) {
            return Integer.valueOf(this.f10040d[i14]);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num, Integer num2) {
            return m7336a(interfaceC3338r, num.intValue(), num2.intValue());
        }
    }

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.d0$g */
    public static final class g extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C59138b<InterfaceC3324l0> f10041d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C59138b<InterfaceC3324l0> c59138b) {
            super(1);
            this.f10041d = c59138b;
        }

        /* renamed from: a */
        public final void m7337a(@NotNull AbstractC3298c1.a aVar) {
            C59138b<InterfaceC3324l0> c59138b = this.f10041d;
            int size = c59138b.getSize();
            if (size > 0) {
                InterfaceC3324l0[] interfaceC3324l0ArrM185078p = c59138b.m185078p();
                int i14 = 0;
                do {
                    interfaceC3324l0ArrM185078p[i14].mo7686x();
                    i14++;
                } while (i14 < size);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7337a(aVar);
            return Unit.f159932a;
        }
    }

    static {
        AbstractC2050u.Companion companion = AbstractC2050u.INSTANCE;
        InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
        f10025a = companion.m7618c(companion2.m12809l());
        f10026b = companion.m7617b(companion2.m12808k());
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0114  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m7318a(androidx.compose.p019ui.Modifier r18, androidx.compose.foundation.layout.C2008g.e r19, androidx.compose.foundation.layout.C2008g.m r20, int r21, int r22, androidx.compose.foundation.layout.C2019j0 r23, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2022k0, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.C1997d0.m7318a(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.g$e, androidx.compose.foundation.layout.g$m, int, int, androidx.compose.foundation.layout.j0, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: e */
    public static final InterfaceC3324l0 m7322e(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC2013h0 interfaceC2013h0, @NotNull Iterator<? extends InterfaceC3318j0> it, float f14, float f15, long j14, int i14, int i15, @NotNull FlowLayoutOverflowState flowLayoutOverflowState) {
        int i16;
        C1989b0.a aVarM7270a;
        C1750e0 c1750e0;
        ArrayList arrayList;
        int i17;
        int i18;
        InterfaceC3327m0 interfaceC3327m02;
        InterfaceC2013h0 interfaceC2013h02;
        int[] iArr;
        int[] iArr2;
        long j15;
        int f19147b;
        int f19146a;
        int i19;
        C1750e0 c1750e02;
        ArrayList arrayList2;
        int i24;
        C1747d0 c1747d0;
        C1747d0 c1747d02;
        int i25;
        int i26;
        C1989b0.a aVar;
        int i27;
        int i28;
        int iM123969g;
        int iM123969g2;
        InterfaceC3327m0 interfaceC3327m03 = interfaceC3327m0;
        InterfaceC2013h0 interfaceC2013h03 = interfaceC2013h0;
        C59138b c59138b = new C59138b(new InterfaceC3324l0[16], 0);
        int iM134727l = C42753b.m134727l(j14);
        int iM134729n = C42753b.m134729n(j14);
        int iM134726k = C42753b.m134726k(j14);
        C1750e0 c1750e0M6206b = C1771p.m6206b();
        ArrayList arrayList3 = new ArrayList();
        int iCeil = (int) Math.ceil(interfaceC3327m03.mo6765w1(f14));
        int iCeil2 = (int) Math.ceil(interfaceC3327m03.mo6765w1(f15));
        long jM7297a = C1994c1.m7297a(0, iM134727l, 0, iM134726k);
        long jM7302f = C1994c1.m7302f(C1994c1.m7301e(jM7297a, 0, 0, 0, 0, 14, null), interfaceC2013h03.getIsHorizontal() ? EnumC2057w0.Horizontal : EnumC2057w0.Vertical);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C2009g0 c2009g0 = it instanceof C2047t ? new C2009g0(0, 0, interfaceC3327m03.mo6764w(iM134727l), interfaceC3327m03.mo6764w(iM134726k), null) : null;
        InterfaceC3318j0 interfaceC3318j0M7332o = !it.hasNext() ? null : m7332o(it, c2009g0);
        C1763l c1763lM6135a = interfaceC3318j0M7332o != null ? C1763l.m6135a(m7328k(interfaceC3318j0M7332o, interfaceC2013h03, jM7302f, new d(objectRef))) : null;
        Integer numValueOf = c1763lM6135a != null ? Integer.valueOf(C1763l.m6139e(c1763lM6135a.getPackedValue())) : null;
        Integer numValueOf2 = c1763lM6135a != null ? Integer.valueOf(C1763l.m6140f(c1763lM6135a.getPackedValue())) : null;
        Integer num = numValueOf;
        InterfaceC3318j0 interfaceC3318j0 = interfaceC3318j0M7332o;
        C1747d0 c1747d03 = new C1747d0(0, 1, null);
        C1747d0 c1747d04 = new C1747d0(0, 1, null);
        C2009g0 c2009g02 = c2009g0;
        C1989b0 c1989b0 = new C1989b0(i14, flowLayoutOverflowState, j14, i15, iCeil, iCeil2, null);
        C1989b0.b bVarM7271b = c1989b0.m7271b(it.hasNext(), 0, C1763l.m6136b(iM134727l, iM134726k), c1763lM6135a, 0, 0, 0, false, false);
        if (bVarM7271b.getIsLastItemInContainer()) {
            aVarM7270a = c1989b0.m7270a(bVarM7271b, c1763lM6135a != null, -1, 0, iM134727l, 0);
            i16 = iM134727l;
        } else {
            i16 = iM134727l;
            aVarM7270a = null;
        }
        Integer numValueOf3 = num;
        C1989b0.a aVar2 = aVarM7270a;
        int i29 = iCeil;
        C1989b0.b bVar = bVarM7271b;
        int i34 = 0;
        int i35 = iM134729n;
        InterfaceC3318j0 interfaceC3318j0M7332o2 = interfaceC3318j0;
        int i36 = 0;
        int i37 = 0;
        int i38 = 0;
        int i39 = 0;
        C1747d0 c1747d05 = c1747d03;
        int i44 = iM134726k;
        int i45 = i16;
        int i46 = 0;
        while (!bVar.getIsLastItemInContainer() && interfaceC3318j0M7332o2 != null) {
            Intrinsics.m123812g(numValueOf3);
            int iIntValue = numValueOf3.intValue();
            Intrinsics.m123812g(numValueOf2);
            C1747d0 c1747d06 = c1747d04;
            int i47 = i16;
            int i48 = i38 + iIntValue;
            int iMax = Math.max(i46, numValueOf2.intValue());
            int i49 = i45 - iIntValue;
            int i54 = i36 + 1;
            int i55 = i35;
            flowLayoutOverflowState.m7404k(i54);
            arrayList3.add(interfaceC3318j0M7332o2);
            c1750e0M6206b.m6050t(i36, objectRef.f160328d);
            int i56 = i54 - i37;
            boolean z14 = i56 < i14;
            if (c2009g02 != null) {
                if (z14) {
                    i19 = i56;
                    i27 = i34;
                } else {
                    i19 = i56;
                    i27 = i34 + 1;
                }
                int i57 = z14 ? i19 : 0;
                if (z14) {
                    c1750e02 = c1750e0M6206b;
                    i28 = 0;
                    iM123969g = C41123b.m123969g(i49 - i29, 0);
                } else {
                    c1750e02 = c1750e0M6206b;
                    i28 = 0;
                    iM123969g = i47;
                }
                float fMo6764w = interfaceC3327m03.mo6764w(iM123969g);
                if (z14) {
                    arrayList2 = arrayList3;
                    iM123969g2 = i44;
                } else {
                    arrayList2 = arrayList3;
                    iM123969g2 = C41123b.m123969g((i44 - iMax) - iCeil2, i28);
                }
                c2009g02.m7448a(i27, i57, fMo6764w, interfaceC3327m03.mo6764w(iM123969g2));
            } else {
                i19 = i56;
                c1750e02 = c1750e0M6206b;
                arrayList2 = arrayList3;
            }
            interfaceC3318j0M7332o2 = !it.hasNext() ? null : m7332o(it, c2009g02);
            C1763l c1763lM6135a2 = null;
            objectRef.f160328d = null;
            C1763l c1763lM6135a3 = interfaceC3318j0M7332o2 != null ? C1763l.m6135a(m7328k(interfaceC3318j0M7332o2, interfaceC2013h03, jM7302f, new c(objectRef))) : null;
            Integer numValueOf4 = c1763lM6135a3 != null ? Integer.valueOf(C1763l.m6139e(c1763lM6135a3.getPackedValue()) + i29) : null;
            numValueOf2 = c1763lM6135a3 != null ? Integer.valueOf(C1763l.m6140f(c1763lM6135a3.getPackedValue())) : null;
            boolean zHasNext = it.hasNext();
            int i58 = i34;
            long jM6136b = C1763l.m6136b(i49, i44);
            if (c1763lM6135a3 != null) {
                Intrinsics.m123812g(numValueOf4);
                int iIntValue2 = numValueOf4.intValue();
                Intrinsics.m123812g(numValueOf2);
                c1763lM6135a2 = C1763l.m6135a(C1763l.m6136b(iIntValue2, numValueOf2.intValue()));
            }
            C1989b0.b bVarM7271b2 = c1989b0.m7271b(zHasNext, i19, jM6136b, c1763lM6135a2, i58, i39, iMax, false, false);
            if (bVarM7271b2.getIsLastItemInLine()) {
                int iMin = Math.min(Math.max(i55, i48), i47);
                int i59 = i39 + iMax;
                C1989b0.a aVarM7270a2 = c1989b0.m7270a(bVarM7271b2, c1763lM6135a3 != null, i58, i59, i49, i19);
                c1747d0 = c1747d06;
                c1747d0.m6024i(iMax);
                i26 = (iM134726k - i59) - iCeil2;
                C1747d0 c1747d07 = c1747d05;
                c1747d07.m6024i(i54);
                i34 = i58 + 1;
                numValueOf3 = numValueOf4 != null ? Integer.valueOf(numValueOf4.intValue() - i29) : null;
                i45 = i47;
                i47 = i45;
                i37 = i54;
                i39 = i59 + iCeil2;
                i25 = 0;
                i24 = iMin;
                aVar = aVarM7270a2;
                c1747d02 = c1747d07;
                i48 = 0;
            } else {
                i24 = i55;
                c1747d0 = c1747d06;
                c1747d02 = c1747d05;
                numValueOf3 = numValueOf4;
                i25 = iMax;
                i45 = i49;
                i34 = i58;
                i26 = i44;
                aVar = aVar2;
            }
            aVar2 = aVar;
            c1747d05 = c1747d02;
            i46 = i25;
            i44 = i26;
            i35 = i24;
            i36 = i54;
            arrayList3 = arrayList2;
            bVar = bVarM7271b2;
            c1747d04 = c1747d0;
            c1750e0M6206b = c1750e02;
            i38 = i48;
            i16 = i47;
        }
        C1750e0 c1750e03 = c1750e0M6206b;
        ArrayList arrayList4 = arrayList3;
        int iMax2 = i35;
        C1747d0 c1747d08 = c1747d04;
        C1747d0 c1747d09 = c1747d05;
        if (aVar2 != null) {
            arrayList = arrayList4;
            arrayList.add(aVar2.getEllipsis());
            c1750e0 = c1750e03;
            c1750e0.m6050t(arrayList.size() - 1, aVar2.getPlaceable());
            int i64 = c1747d09._size - 1;
            if (aVar2.getPlaceEllipsisOnLastContentLine()) {
                int i65 = c1747d09.get_size() - 1;
                c1747d08.m6030o(i64, Math.max(c1747d08.m6150a(i64), C1763l.m6140f(aVar2.getEllipsisSize())));
                c1747d09.m6030o(i65, c1747d09.m6155g() + 1);
            } else {
                c1747d08.m6024i(C1763l.m6140f(aVar2.getEllipsisSize()));
                c1747d09.m6024i(c1747d09.m6155g() + 1);
            }
        } else {
            c1750e0 = c1750e03;
            arrayList = arrayList4;
        }
        int size = arrayList.size();
        AbstractC3298c1[] abstractC3298c1Arr = new AbstractC3298c1[size];
        for (int i66 = 0; i66 < size; i66++) {
            abstractC3298c1Arr[i66] = c1750e0.m6180c(i66);
        }
        int i67 = c1747d09.get_size();
        int[] iArr3 = new int[i67];
        for (int i68 = 0; i68 < i67; i68++) {
            iArr3[i68] = 0;
        }
        int i69 = c1747d09.get_size();
        int[] iArr4 = new int[i69];
        for (int i74 = 0; i74 < i69; i74++) {
            iArr4[i74] = 0;
        }
        int[] iArr5 = c1747d09.content;
        int i75 = c1747d09._size;
        int i76 = 0;
        int i77 = 0;
        int i78 = 0;
        while (i77 < i75) {
            int i79 = iArr5[i77];
            C1747d0 c1747d010 = c1747d08;
            int i84 = iMax2;
            int i85 = i76;
            InterfaceC2013h0 interfaceC2013h04 = interfaceC2013h03;
            ArrayList arrayList5 = arrayList;
            int i86 = i29;
            InterfaceC3324l0 interfaceC3324l0M7515a = C2026l1.m7515a(interfaceC2013h04, i84, C42753b.m134728m(jM7297a), C42753b.m134727l(jM7297a), c1747d010.m6150a(i77), i86, interfaceC3327m03, arrayList5, abstractC3298c1Arr, i85, i79, iArr3, i77);
            if (interfaceC2013h0.getIsHorizontal()) {
                f19147b = interfaceC3324l0M7515a.getWidth();
                f19146a = interfaceC3324l0M7515a.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            } else {
                f19147b = interfaceC3324l0M7515a.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                f19146a = interfaceC3324l0M7515a.getWidth();
            }
            iArr4[i77] = f19146a;
            i78 += f19146a;
            iMax2 = Math.max(i84, f19147b);
            c59138b.m185067c(interfaceC3324l0M7515a);
            i77++;
            arrayList = arrayList5;
            i76 = i79;
            c1747d08 = c1747d010;
            i29 = i86;
            interfaceC3327m03 = interfaceC3327m0;
            interfaceC2013h03 = interfaceC2013h0;
        }
        int i87 = iMax2;
        if (c59138b.m185081s()) {
            i17 = 0;
            i18 = 0;
            interfaceC3327m02 = interfaceC3327m0;
            interfaceC2013h02 = interfaceC2013h0;
            j15 = j14;
            iArr = iArr3;
            iArr2 = iArr4;
        } else {
            i17 = i87;
            i18 = i78;
            interfaceC3327m02 = interfaceC3327m0;
            interfaceC2013h02 = interfaceC2013h0;
            iArr = iArr3;
            iArr2 = iArr4;
            j15 = j14;
        }
        return m7330m(interfaceC3327m02, j15, i17, i18, iArr2, c59138b, interfaceC2013h02, iArr);
    }

    /* renamed from: f */
    public static final int m7323f(@NotNull InterfaceC3338r interfaceC3338r, boolean z14, int i14) {
        return z14 ? interfaceC3338r.mo14132I0(i14) : interfaceC3338r.mo14133R0(i14);
    }

    /* renamed from: g */
    public static final long m7324g(List<? extends InterfaceC3338r> list, Function3<? super InterfaceC3338r, ? super Integer, ? super Integer, Integer> function3, Function3<? super InterfaceC3338r, ? super Integer, ? super Integer, Integer> function32, int i14, int i15, int i16, int i17, int i18, FlowLayoutOverflowState flowLayoutOverflowState) {
        int i19;
        if (list.isEmpty()) {
            return C1763l.m6136b(0, 0);
        }
        C1989b0 c1989b0 = new C1989b0(i17, flowLayoutOverflowState, C1994c1.m7297a(0, i14, 0, Integer.MAX_VALUE), i18, i15, i16, null);
        InterfaceC3338r interfaceC3338r = (InterfaceC3338r) CollectionsKt.m123365x0(list, 0);
        int iIntValue = interfaceC3338r != null ? function32.invoke(interfaceC3338r, 0, Integer.valueOf(i14)).intValue() : 0;
        int iIntValue2 = interfaceC3338r != null ? function3.invoke(interfaceC3338r, 0, Integer.valueOf(iIntValue)).intValue() : 0;
        int i24 = 0;
        int iMax = 0;
        if (c1989b0.m7271b(list.size() > 1, 0, C1763l.m6136b(i14, Integer.MAX_VALUE), interfaceC3338r == null ? null : C1763l.m6135a(C1763l.m6136b(iIntValue2, iIntValue)), 0, 0, 0, false, false).getIsLastItemInContainer()) {
            C1763l c1763lM7399f = flowLayoutOverflowState.m7399f(interfaceC3338r != null, 0, 0);
            return C1763l.m6136b(c1763lM7399f != null ? C1763l.m6140f(c1763lM7399f.getPackedValue()) : 0, 0);
        }
        int size = list.size();
        int i25 = i14;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        while (true) {
            int i34 = iMax;
            if (i26 >= size) {
                i19 = i27;
                break;
            }
            int i35 = i25 - iIntValue2;
            int i36 = i26 + 1;
            iMax = Math.max(i34, iIntValue);
            InterfaceC3338r interfaceC3338r2 = (InterfaceC3338r) CollectionsKt.m123365x0(list, i36);
            int iIntValue3 = interfaceC3338r2 != null ? function32.invoke(interfaceC3338r2, Integer.valueOf(i36), Integer.valueOf(i14)).intValue() : 0;
            int iIntValue4 = interfaceC3338r2 != null ? function3.invoke(interfaceC3338r2, Integer.valueOf(i36), Integer.valueOf(iIntValue3)).intValue() + i15 : 0;
            int i37 = i36 - i28;
            i19 = i36;
            int i38 = i29;
            C1989b0.b bVarM7271b = c1989b0.m7271b(i26 + 2 < list.size(), i37, C1763l.m6136b(i35, Integer.MAX_VALUE), interfaceC3338r2 == null ? null : C1763l.m6135a(C1763l.m6136b(iIntValue4, iIntValue3)), i38, i24, iMax, false, false);
            if (bVarM7271b.getIsLastItemInLine()) {
                int iM6140f = i24 + iMax + i16;
                C1989b0.a aVarM7270a = c1989b0.m7270a(bVarM7271b, interfaceC3338r2 != null, i38, iM6140f, i35, i37);
                iIntValue4 -= i15;
                i29 = i38 + 1;
                if (bVarM7271b.getIsLastItemInContainer()) {
                    if (aVarM7270a != null) {
                        long ellipsisSize = aVarM7270a.getEllipsisSize();
                        if (!aVarM7270a.getPlaceEllipsisOnLastContentLine()) {
                            iM6140f += C1763l.m6140f(ellipsisSize) + i16;
                        }
                    }
                    i24 = iM6140f;
                } else {
                    i25 = i14;
                    i28 = i19;
                    i24 = iM6140f;
                    iMax = 0;
                }
            } else {
                i25 = i35;
                i29 = i38;
            }
            iIntValue2 = iIntValue4;
            iIntValue = iIntValue3;
            i26 = i19;
            i27 = i26;
        }
        return C1763l.m6136b(i24 - i16, i19);
    }

    /* renamed from: h */
    public static final long m7325h(List<? extends InterfaceC3338r> list, int[] iArr, int[] iArr2, int i14, int i15, int i16, int i17, int i18, FlowLayoutOverflowState flowLayoutOverflowState) {
        return m7324g(list, new e(iArr), new f(iArr2), i14, i15, i16, i17, i18, flowLayoutOverflowState);
    }

    /* renamed from: i */
    public static final int m7326i(@NotNull InterfaceC3338r interfaceC3338r, boolean z14, int i14) {
        return z14 ? interfaceC3338r.mo14133R0(i14) : interfaceC3338r.mo14132I0(i14);
    }

    /* renamed from: j */
    public static final int m7327j(List<? extends InterfaceC3338r> list, Function3<? super InterfaceC3338r, ? super Integer, ? super Integer, Integer> function3, int i14, int i15, int i16) {
        int size = list.size();
        int i17 = 0;
        int iMax = 0;
        int i18 = 0;
        int i19 = 0;
        while (i17 < size) {
            int iIntValue = function3.invoke(list.get(i17), Integer.valueOf(i17), Integer.valueOf(i14)).intValue() + i15;
            int i24 = i17 + 1;
            if (i24 - i18 == i16 || i24 == list.size()) {
                iMax = Math.max(iMax, (i19 + iIntValue) - i15);
                i19 = 0;
                i18 = i17;
            } else {
                i19 += iIntValue;
            }
            i17 = i24;
        }
        return iMax;
    }

    /* renamed from: k */
    public static final long m7328k(@NotNull InterfaceC3318j0 interfaceC3318j0, @NotNull InterfaceC2013h0 interfaceC2013h0, long j14, @NotNull Function1<? super AbstractC3298c1, Unit> function1) {
        FlowLayoutData flowLayoutData;
        if (C2020j1.m7506e(C2020j1.m7504c(interfaceC3318j0)) == 0.0f) {
            RowColumnParentData rowColumnParentDataM7504c = C2020j1.m7504c(interfaceC3318j0);
            if (((rowColumnParentDataM7504c == null || (flowLayoutData = rowColumnParentDataM7504c.getFlowLayoutData()) == null) ? null : Float.valueOf(flowLayoutData.getFillCrossAxisFraction())) == null) {
                AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
                function1.invoke(abstractC3298c1Mo14089Y0);
                return C1763l.m6136b(interfaceC2013h0.mo7220j(abstractC3298c1Mo14089Y0), interfaceC2013h0.mo7218g(abstractC3298c1Mo14089Y0));
            }
        }
        int iM7326i = m7326i(interfaceC3318j0, interfaceC2013h0.getIsHorizontal(), Integer.MAX_VALUE);
        return C1763l.m6136b(iM7326i, m7323f(interfaceC3318j0, interfaceC2013h0.getIsHorizontal(), iM7326i));
    }

    /* renamed from: l */
    public static final int m7329l(List<? extends InterfaceC3338r> list, Function3<? super InterfaceC3338r, ? super Integer, ? super Integer, Integer> function3, Function3<? super InterfaceC3338r, ? super Integer, ? super Integer, Integer> function32, int i14, int i15, int i16, int i17, int i18, FlowLayoutOverflowState flowLayoutOverflowState) {
        int i19 = i17;
        int i24 = i18;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int[] iArr = new int[size];
        for (int i25 = 0; i25 < size; i25++) {
            iArr[i25] = 0;
        }
        int size2 = list.size();
        int[] iArr2 = new int[size2];
        for (int i26 = 0; i26 < size2; i26++) {
            iArr2[i26] = 0;
        }
        int size3 = list.size();
        for (int i27 = 0; i27 < size3; i27++) {
            InterfaceC3338r interfaceC3338r = list.get(i27);
            int iIntValue = function3.invoke(interfaceC3338r, Integer.valueOf(i27), Integer.valueOf(i14)).intValue();
            iArr[i27] = iIntValue;
            iArr2[i27] = function32.invoke(interfaceC3338r, Integer.valueOf(i27), Integer.valueOf(iIntValue)).intValue();
        }
        List<? extends InterfaceC3338r> list2 = list;
        int i28 = Integer.MAX_VALUE;
        if (i24 != Integer.MAX_VALUE && i19 != Integer.MAX_VALUE) {
            i28 = i19 * i24;
        }
        int iMin = Math.min(i28 - (((i28 >= list2.size() || !(flowLayoutOverflowState.getType() == AbstractC2001e0.a.ExpandIndicator || flowLayoutOverflowState.getType() == AbstractC2001e0.a.ExpandOrCollapseIndicator)) && (i28 < list2.size() || i24 < flowLayoutOverflowState.getMinLinesToShowCollapse() || flowLayoutOverflowState.getType() != AbstractC2001e0.a.ExpandOrCollapseIndicator)) ? 0 : 1), list2.size());
        int iM123228R0 = ArraysKt___ArraysKt.m123228R0(iArr) + ((list2.size() - 1) * i15);
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int i29 = iArr2[0];
        IntIterator it = new IntRange(1, ArraysKt___ArraysKt.m123247b0(iArr2)).iterator();
        while (it.hasNext()) {
            int i34 = iArr2[it.nextInt()];
            if (i29 < i34) {
                i29 = i34;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i35 = iArr[0];
        IntIterator it4 = new IntRange(1, ArraysKt___ArraysKt.m123247b0(iArr)).iterator();
        while (it4.hasNext()) {
            int i36 = iArr[it4.nextInt()];
            if (i35 < i36) {
                i35 = i36;
            }
        }
        int i37 = i35;
        int i38 = iM123228R0;
        while (i37 <= i38 && i29 != i14) {
            int i39 = (i37 + i38) / 2;
            long jM7325h = m7325h(list2, iArr, iArr2, i39, i15, i16, i19, i24, flowLayoutOverflowState);
            int iM6139e = C1763l.m6139e(jM7325h);
            int iM6140f = C1763l.m6140f(jM7325h);
            if (iM6139e > i14 || iM6140f < iMin) {
                i37 = i39 + 1;
                if (i37 > i38) {
                    return i37;
                }
            } else {
                if (iM6139e >= i14) {
                    return i39;
                }
                i38 = i39 - 1;
            }
            list2 = list;
            i19 = i17;
            i24 = i18;
            iM123228R0 = i39;
            i29 = iM6139e;
        }
        return iM123228R0;
    }

    @NotNull
    /* renamed from: m */
    public static final InterfaceC3324l0 m7330m(@NotNull InterfaceC3327m0 interfaceC3327m0, long j14, int i14, int i15, @NotNull int[] iArr, @NotNull C59138b<InterfaceC3324l0> c59138b, @NotNull InterfaceC2013h0 interfaceC2013h0, @NotNull int[] iArr2) {
        int iM123979q;
        int i16;
        int i17;
        boolean zMo7459p = interfaceC2013h0.getIsHorizontal();
        C2008g.m mVarMo7458o = interfaceC2013h0.getVerticalArrangement();
        C2008g.e eVarMo7460s = interfaceC2013h0.getHorizontalArrangement();
        if (zMo7459p) {
            if (mVarMo7458o == null) {
                throw new IllegalArgumentException("null verticalArrangement");
            }
            iM123979q = C41123b.m123979q(i15 + (interfaceC3327m0.mo6757S0(mVarMo7458o.getSpacing()) * (c59138b.getSize() - 1)), C42753b.m134728m(j14), C42753b.m134726k(j14));
            mVarMo7458o.mo7443c(interfaceC3327m0, iM123979q, iArr, iArr2);
        } else {
            if (eVarMo7460s == null) {
                throw new IllegalArgumentException("null horizontalArrangement");
            }
            int iM123979q2 = C41123b.m123979q(i15 + (interfaceC3327m0.mo6757S0(eVarMo7460s.getSpacing()) * (c59138b.getSize() - 1)), C42753b.m134728m(j14), C42753b.m134726k(j14));
            eVarMo7460s.mo7442b(interfaceC3327m0, iM123979q2, iArr, interfaceC3327m0.getLayoutDirection(), iArr2);
            iM123979q = iM123979q2;
        }
        int iM123979q3 = C41123b.m123979q(i14, C42753b.m134729n(j14), C42753b.m134727l(j14));
        if (zMo7459p) {
            i17 = iM123979q3;
            i16 = iM123979q;
        } else {
            i16 = iM123979q3;
            i17 = iM123979q;
        }
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, i17, i16, null, new g(c59138b), 4, null);
    }

    @NotNull
    /* renamed from: n */
    public static final InterfaceC3337q0 m7331n(@NotNull C2008g.e eVar, @NotNull C2008g.m mVar, int i14, int i15, @NotNull FlowLayoutOverflowState flowLayoutOverflowState, InterfaceC3048a interfaceC3048a, int i16) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2134502475, i16, -1, "androidx.compose.foundation.layout.rowMeasurementMultiContentHelper (FlowLayout.kt:413)");
        }
        boolean zMo12268t = ((((i16 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(eVar)) || (i16 & 6) == 4) | ((((i16 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(mVar)) || (i16 & 48) == 32) | ((((i16 & 896) ^ 384) > 256 && interfaceC3048a.mo12283y(i14)) || (i16 & 384) == 256) | ((((i16 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12283y(i15)) || (i16 & 3072) == 2048) | interfaceC3048a.mo12268t(flowLayoutOverflowState);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            FlowMeasurePolicy c2016i0 = new FlowMeasurePolicy(true, eVar, mVar, eVar.getSpacing(), f10025a, mVar.getSpacing(), i14, i15, flowLayoutOverflowState, null);
            interfaceC3048a.mo12187I(c2016i0);
            objMo12199O = c2016i0;
        }
        FlowMeasurePolicy c2016i02 = (FlowMeasurePolicy) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2016i02;
    }

    /* renamed from: o */
    public static final InterfaceC3318j0 m7332o(Iterator<? extends InterfaceC3318j0> it, C2009g0 c2009g0) {
        try {
            if (!(it instanceof C2047t)) {
                return it.next();
            }
            Intrinsics.m123812g(c2009g0);
            return ((C2047t) it).m7609d(c2009g0);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }
}
