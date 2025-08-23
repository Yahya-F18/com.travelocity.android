package wq1;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.AbstractC18442m;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;

/* compiled from: AdaptiveHeightScrollable.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u001aÔ\u0001\u0010\u001f\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\u001a\b\u0002\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0015\u0012\u0004\u0012\u00020\u00050\u00142A\u0010\u001e\u001a=\u0012\u0004\u0012\u00020\u0018\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00050\u0017¢\u0006\u0002\b\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \u001aÀ\u0001\u0010$\u001a\u00020\u0005*\u00020\u00182\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010#\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0018\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0015\u0012\u0004\u0012\u00020\u00050\u00142A\u0010\u001e\u001a=\u0012\u0004\u0012\u00020\u0018\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00050\u0017¢\u0006\u0002\b\u001dH\u0003¢\u0006\u0004\b$\u0010%\u001a\u008a\u0001\u0010*\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\r26\u0010)\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00050'2!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00050\u0014H\u0003¢\u0006\u0004\b*\u0010+\u001a?\u00100\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b0\u00101¨\u00067²\u0006\u000e\u00102\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00103\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\f\u00105\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\u0012\u00106\u001a\b\u0012\u0004\u0012\u00020\r0\u00158\nX\u008a\u0084\u0002"}, m122960d2 = {"", C20312i.a.f69511n, "", "itemsCount", "Lkotlin/Function0;", "", "loadingPlaceholder", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Lcom/expediagroup/egds/components/core/composables/m;", "style", "Ll2/h;", CarouselElement.JSON_PROPERTY_PEEK_SIZE, "Landroidx/compose/foundation/layout/f1;", "contentPadding", "", "shouldSkipMeasurement", "shouldKeepLoading", "Lkotlin/Function1;", "", "missingHeightListConsumer", "Lkotlin/Function3;", "Landroidx/compose/foundation/layout/k;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "heightDifference", "Lkotlin/ExtensionFunctionType;", "itemContent", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Object;ILkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Lcom/expediagroup/egds/components/core/composables/m;FLandroidx/compose/foundation/layout/f1;ZZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/foundation/layout/g$f;", "horizontalArrangement", "itemWidth", "j", "(Landroidx/compose/foundation/layout/k;Ljava/lang/Object;ILkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g$f;Landroidx/compose/foundation/lazy/LazyListState;FLandroidx/compose/foundation/layout/f1;ZZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/g$e;", "Lkotlin/Function2;", OTUXParamsKeys.OT_UX_HEIGHT, "onItemPositioned", "A", "(Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/g$e;IFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "viewportSizeInPx", "withPeek", CarouselElement.JSON_PROPERTY_VISIBLE_ITEM_COUNT, CarouselElement.JSON_PROPERTY_ITEM_SPACING, "F", "(IZIFFLandroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;I)F", "viewportWidth", "shouldCalculateHeight", "itemsHeightList", "tallestItemHeightInPx", "missingHeightList", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wq1.j */
/* loaded from: classes18.dex */
public final class C80246j {

    /* compiled from: AdaptiveHeightScrollable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wq1.j$a */
    public static final class a implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function5<InterfaceC2021k, Integer, C42759h, InterfaceC3048a, Integer, Unit> f331788d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2021k f331789e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function5<? super InterfaceC2021k, ? super Integer, ? super C42759h, ? super InterfaceC3048a, ? super Integer, Unit> function5, InterfaceC2021k interfaceC2021k) {
            this.f331788d = function5;
            this.f331789e = interfaceC2021k;
        }

        /* renamed from: a */
        public final void m253603a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            if ((i15 & 6) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 4 : 2;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1945249524, i15, -1, "com.eg.shareduicomponents.common.composable.scrollable.AdaptiveHeightRow.<anonymous> (AdaptiveHeightScrollable.kt:162)");
            }
            this.f331788d.invoke(this.f331789e, Integer.valueOf(i14), C42759h.m134760k(C42759h.m134762p(0)), interfaceC3048a, Integer.valueOf(((i15 << 3) & 112) | 384));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m253603a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AdaptiveHeightScrollable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wq1.j$b */
    public static final class b implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f331790d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC42755d f331791e;

        /* renamed from: f */
        public final /* synthetic */ Function5<InterfaceC2021k, Integer, C42759h, InterfaceC3048a, Integer, Unit> f331792f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<Integer> f331793g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<List<Integer>> f331794h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(float f14, InterfaceC42755d interfaceC42755d, Function5<? super InterfaceC2021k, ? super Integer, ? super C42759h, ? super InterfaceC3048a, ? super Integer, Unit> function5, InterfaceC53426d3<Integer> interfaceC53426d3, InterfaceC53449i1<List<Integer>> interfaceC53449i1) {
            this.f331790d = f14;
            this.f331791e = interfaceC42755d;
            this.f331792f = function5;
            this.f331793g = interfaceC53426d3;
            this.f331794h = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m253604a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1711997721, i15, -1, "com.eg.shareduicomponents.common.composable.scrollable.AdaptiveHeightRow.<anonymous>.<anonymous>.<anonymous> (AdaptiveHeightScrollable.kt:174)");
            }
            Modifier modifierM7557A = C2043r1.m7557A(Modifier.INSTANCE, this.f331790d);
            InterfaceC42755d interfaceC42755d = this.f331791e;
            Function5<InterfaceC2021k, Integer, C42759h, InterfaceC3048a, Integer, Unit> function5 = this.f331792f;
            InterfaceC53426d3<Integer> interfaceC53426d3 = this.f331793g;
            InterfaceC53449i1<List<Integer>> interfaceC53449i1 = this.f331794h;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7557A);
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
            function5.invoke(C2024l.f10204a, Integer.valueOf(i14), C42759h.m134760k(interfaceC42755d.mo6764w(C80246j.m253590n(interfaceC53426d3) - ((Number) C80246j.m253587k(interfaceC53449i1).get(i14)).intValue())), interfaceC3048a, Integer.valueOf((i15 & 112) | 6));
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m253604a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m253571A(final InterfaceC2006f1 interfaceC2006f1, final C2008g.e eVar, final int i14, final float f14, final Function2<? super Integer, ? super Integer, Unit> function2, final Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(48717553);
        int i16 = (i15 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 4 : 2) | i15 : i15;
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(eVar) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(48717553, i16, -1, "com.eg.shareduicomponents.common.composable.scrollable.TransparentUnboundedRow (AdaptiveHeightScrollable.kt:193)");
            }
            float fMo7410b = interfaceC2006f1.mo7410b(EnumC42771t.Ltr);
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            Modifier modifierM12816a = C3073a.m12816a(C1998d1.m7350m(C2043r1.m7564H(companion, companion2.m12808k(), true), fMo7410b, 0.0f, 2, null), 0.0f);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVar, companion2.m12809l(), interfaceC3048aMo12172C, ((i16 & 112) >> 3) & 14);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM12816a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(749931795);
            for (final int i17 = 0; i17 < i14; i17++) {
                Modifier modifierM7557A = C2043r1.m7557A(Modifier.INSTANCE, f14);
                interfaceC3048aMo12172C.mo12271u(-2071976452);
                boolean zMo12283y = ((57344 & i16) == 16384) | interfaceC3048aMo12172C.mo12283y(i17);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: wq1.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C80246j.m253572B(function2, i17, (InterfaceC3348w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM14150a = C3343t0.m14150a(modifierM7557A, (Function1) objMo12199O);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM14150a);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2024l c2024l = C2024l.f10204a;
                function3.invoke(Integer.valueOf(i17), interfaceC3048aMo12172C, Integer.valueOf((i16 >> 12) & 112));
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wq1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C80246j.m253573C(interfaceC2006f1, eVar, i14, f14, function2, function3, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m253572B(Function2 function2, int i14, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        function2.invoke(Integer.valueOf(i14), Integer.valueOf(C42769r.m134845f(layoutCoordinates.mo14052b())));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m253573C(InterfaceC2006f1 interfaceC2006f1, C2008g.e eVar, int i14, float f14, Function2 function2, Function3 function3, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m253571A(interfaceC2006f1, eVar, i14, f14, function2, function3, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final float m253576F(int i14, boolean z14, int i15, float f14, float f15, InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, int i16) {
        interfaceC3048a.mo12271u(249309285);
        if (C3049b.m12463J()) {
            C3049b.m12472S(249309285, i16, -1, "com.eg.shareduicomponents.common.composable.scrollable.calculatePageWidth (AdaptiveHeightScrollable.kt:224)");
        }
        float fM134762p = z14 ? C42759h.m134762p(C42759h.m134762p(f14 * i15) + f15) : C42759h.m134762p(f14 * (i15 - 1));
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        float fMo6766x = interfaceC42755d.mo6766x(((i14 - interfaceC42755d.mo6765w1(fM134762p)) - interfaceC42755d.mo6765w1(C1998d1.m7346i(interfaceC2006f1, (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m())))) / i15);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fMo6766x;
    }

    /* renamed from: j */
    public static final void m253586j(final InterfaceC2021k interfaceC2021k, final Object obj, final int i14, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, final C2008g.f fVar, final LazyListState lazyListState, final float f14, final InterfaceC2006f1 interfaceC2006f1, final boolean z14, final boolean z15, final Function3<? super List<C42759h>, ? super InterfaceC3048a, ? super Integer, Unit> function3, final Function5<? super InterfaceC2021k, ? super Integer, ? super C42759h, ? super InterfaceC3048a, ? super Integer, Unit> function5, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1059520832);
        int i18 = (i15 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(interfaceC2021k) ? 4 : 2) | i15 : i15;
        if ((i15 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(obj) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(fVar) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 196608) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(lazyListState) ? 131072 : 65536;
        }
        if ((i15 & 1572864) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12277w(f14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 12582912) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 8388608 : 4194304;
        }
        if ((i15 & 100663296) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12274v(z14) ? 67108864 : 33554432;
        }
        if ((i15 & 805306368) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12274v(z15) ? 536870912 : 268435456;
        }
        int i19 = (i16 & 6) == 0 ? i16 | (interfaceC3048aMo12172C.mo12203Q(function3) ? 4 : 2) : i16;
        if ((i16 & 48) == 0) {
            i19 |= interfaceC3048aMo12172C.mo12203Q(function5) ? 32 : 16;
        }
        int i24 = i19;
        if ((i18 & 306783379) == 306783378 && (i24 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1059520832, i18, i24, "com.eg.shareduicomponents.common.composable.scrollable.AdaptiveHeightRow (AdaptiveHeightScrollable.kt:126)");
            }
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            interfaceC3048aMo12172C.mo12271u(-782843269);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(obj);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-782841107);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(obj);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                ArrayList arrayList = new ArrayList(i14);
                for (int i25 = 0; i25 < i14; i25++) {
                    arrayList.add(0);
                }
                objMo12199O2 = C53513x2.m167685f(arrayList, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-782838193);
            boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(obj);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = C53493s2.m167617d(new Function0() { // from class: wq1.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C80246j.m253589m(interfaceC53449i12));
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-782831055);
            boolean zMo12268t4 = interfaceC3048aMo12172C.mo12268t(obj);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = C53493s2.m167617d(new Function0() { // from class: wq1.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C80246j.m253591o(interfaceC42755d, interfaceC53449i12, interfaceC53426d3);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            InterfaceC53426d3 interfaceC53426d32 = (InterfaceC53426d3) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            if (z14 || !(m253596t(interfaceC53449i1) || z15)) {
                interfaceC3048aMo12172C.mo12271u(1503280856);
                function3.invoke(m253592p(interfaceC53426d32), interfaceC3048aMo12172C, Integer.valueOf((i24 << 3) & 112));
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(-782782760);
                boolean zMo12268t5 = ((i18 & 896) == 256) | ((3670016 & i18) == 1048576) | interfaceC3048aMo12172C.mo12268t(interfaceC42755d) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) | ((i24 & 112) == 32);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    i17 = i18;
                    Function1 function1 = new Function1() { // from class: wq1.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C80246j.m253594r(i14, f14, interfaceC42755d, function5, interfaceC53426d3, interfaceC53449i12, (InterfaceC2252x) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function1);
                    objMo12199O5 = function1;
                } else {
                    i17 = i18;
                }
                interfaceC3048aMo12172C.mo12262r();
                C2080b.m7740b(modifierM7573h, lazyListState, interfaceC2006f1, false, fVar, null, null, false, (Function1) objMo12199O5, interfaceC3048aMo12172C, ((i17 >> 12) & 112) | 6 | ((i17 >> 15) & 896) | (57344 & i17), 232);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1502333775);
                int i26 = i18 >> 9;
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf(i26 & 14));
                interfaceC3048aMo12172C.mo12271u(-782809268);
                int i27 = i18 & 896;
                boolean zMo12268t6 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) | (i27 == 256) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new Function2() { // from class: wq1.e
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return C80246j.m253593q(i14, interfaceC53449i12, interfaceC53449i1, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                m253571A(interfaceC2006f1, fVar, i14, f14, (Function2) objMo12199O6, C76975c.m241308e(-1945249524, true, new a(function5, interfaceC2021k), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i18 >> 21) & 14) | 196608 | (i26 & 112) | i27 | (i26 & 7168));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wq1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C80246j.m253595s(interfaceC2021k, obj, i14, function2, fVar, lazyListState, f14, interfaceC2006f1, z14, z15, function3, function5, i15, i16, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final List<Integer> m253587k(InterfaceC53449i1<List<Integer>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: l */
    public static final void m253588l(InterfaceC53449i1<List<Integer>> interfaceC53449i1, List<Integer> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: m */
    public static final int m253589m(InterfaceC53449i1 interfaceC53449i1) {
        return ((Number) CollectionsKt.m123310M0(m253587k(interfaceC53449i1))).intValue();
    }

    /* renamed from: n */
    public static final int m253590n(InterfaceC53426d3<Integer> interfaceC53426d3) {
        return interfaceC53426d3.getValue().intValue();
    }

    /* renamed from: o */
    public static final List m253591o(InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, InterfaceC53426d3 interfaceC53426d3) {
        List<Integer> listM253587k = m253587k(interfaceC53449i1);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM253587k, 10));
        Iterator<T> it = listM253587k.iterator();
        while (it.hasNext()) {
            arrayList.add(C42759h.m134760k(interfaceC42755d.mo6764w(m253590n(interfaceC53426d3) - ((Number) it.next()).intValue())));
        }
        return arrayList;
    }

    /* renamed from: p */
    public static final List<C42759h> m253592p(InterfaceC53426d3<? extends List<C42759h>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: q */
    public static final Unit m253593q(int i14, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, int i15, int i16) {
        List<Integer> listM253587k = m253587k(interfaceC53449i1);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM253587k, 10));
        int i17 = 0;
        for (Object obj : listM253587k) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                C41063f.m123537x();
            }
            int iIntValue = ((Number) obj).intValue();
            if (i17 == i15) {
                iIntValue = i16;
            }
            arrayList.add(Integer.valueOf(iIntValue));
            i17 = i18;
        }
        m253588l(interfaceC53449i1, arrayList);
        if (i15 == i14 - 1) {
            m253597u(interfaceC53449i12, false);
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m253594r(int i14, float f14, InterfaceC42755d interfaceC42755d, Function5 function5, InterfaceC53426d3 interfaceC53426d3, InterfaceC53449i1 interfaceC53449i1, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        InterfaceC2252x.m8446e(LazyRow, i14, null, null, C76975c.m241306c(1711997721, true, new b(f14, interfaceC42755d, function5, interfaceC53426d3, interfaceC53449i1)), 6, null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m253595s(InterfaceC2021k interfaceC2021k, Object obj, int i14, Function2 function2, C2008g.f fVar, LazyListState lazyListState, float f14, InterfaceC2006f1 interfaceC2006f1, boolean z14, boolean z15, Function3 function3, Function5 function5, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m253586j(interfaceC2021k, obj, i14, function2, fVar, lazyListState, f14, interfaceC2006f1, z14, z15, function3, function5, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final boolean m253596t(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: u */
    public static final void m253597u(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0123  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m253598v(final java.lang.Object r30, final int r31, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r32, androidx.compose.p019ui.Modifier r33, androidx.compose.foundation.lazy.LazyListState r34, com.expediagroup.egds.components.core.composables.AbstractC18442m r35, float r36, androidx.compose.foundation.layout.InterfaceC2006f1 r37, boolean r38, boolean r39, kotlin.jvm.functions.Function3<? super java.util.List<p396l2.C42759h>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function5<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super java.lang.Integer, ? super p396l2.C42759h, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wq1.C80246j.m253598v(java.lang.Object, int, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, com.expediagroup.egds.components.core.composables.m, float, androidx.compose.foundation.layout.f1, boolean, boolean, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function5, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: w */
    public static final int m253599w(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: x */
    public static final void m253600x(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: y */
    public static final Unit m253601y(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m253600x(interfaceC53449i1, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m253602z(Object obj, int i14, Function2 function2, Modifier modifier, LazyListState lazyListState, AbstractC18442m abstractC18442m, float f14, InterfaceC2006f1 interfaceC2006f1, boolean z14, boolean z15, Function3 function3, Function5 function5, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m253598v(obj, i14, function2, modifier, lazyListState, abstractC18442m, f14, interfaceC2006f1, z14, z15, function3, function5, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
