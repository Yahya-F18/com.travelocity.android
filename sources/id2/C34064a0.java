package id2;

import android.content.res.Resources;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import id2.C34064a0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld2.BottomSheetImageDataM2;
import ld2.BottomSheetStateM2;
import ld2.LodgingCompareActionSheetItemTemplate;
import ld2.ToolbarTemplate;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import vq1.C78233p;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: CompareBottomSheetM2.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a)\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\b\u0010\t\u001aC\u0010\u0010\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a3\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u009f\u0001\u0010-\u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020\f2\b\b\u0002\u0010#\u001a\u00020\f2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020'0&2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020$0&2\u0006\u0010\u0007\u001a\u00020\u00002\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030&H\u0003¢\u0006\u0004\b-\u0010.\u001aC\u0010/\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00002\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b/\u00100\u001aa\u00103\u001a\u00020\u00032\b\b\u0002\u00102\u001a\u0002012\b\u0010%\u001a\u0004\u0018\u00010$2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020'0&2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020$0&2\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030&H\u0003¢\u0006\u0004\b3\u00104\u001a?\u00107\u001a\u00020\u00032\b\b\u0002\u00102\u001a\u0002012\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u00106\u001a\u00020\fH\u0003¢\u0006\u0004\b7\u00108\u001a-\u00109\u001a\u00020\u00032\u0006\u00102\u001a\u0002012\u0006\u0010\u0007\u001a\u00020\u00002\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b9\u0010:¨\u0006=²\u0006\f\u0010<\u001a\u00020;8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lid2/g0;", "viewModelM2", "Lkotlin/Function0;", "", "triggerTable", "G", "(Lid2/g0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "viewModel", "x", "(Lid2/g0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lld2/f;", "toolbarTemplate", "", "isExpanded", "actionOnCollapse", "actionOnExpand", "Y", "(Lld2/f;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "navigationIcon", "", MJExtensionShareKt.SHARE_TRIP_ICON_DESCRIPTION, "title", "titleDescription", "navigationAction", "f0", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "c0", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/focus/y;", "focusRequester", "P", "(Ljava/lang/String;Landroidx/compose/ui/focus/y;Landroidx/compose/runtime/a;I)V", "compareBtnEnabled", "compareBtnVisible", "carouselVisible", "Lld2/e;", "lodgingCompareActionSheetItemTemplate", "Lkotlin/Function1;", "Lld2/b;", "fetchMediaItem", "fetchAccessibilityData", "actionCompare", "actionCancel", "actionRemoveItem", "T", "(ZZZLld2/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lid2/g0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "R", "(ZZLid2/g0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "M", "(Landroidx/compose/ui/Modifier;Lld2/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "isAttached", "isEnabled", "I", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;II)V", "D", "(Landroidx/compose/ui/Modifier;Lid2/g0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lld2/c;", "uiState", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: id2.a0 */
/* loaded from: classes19.dex */
public final class C34064a0 {

    /* compiled from: CompareBottomSheetM2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: id2.a0$a */
    public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C34076g0 f129340d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f129341e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<BottomSheetStateM2> f129342f;

        public a(C34076g0 c34076g0, Function0<Unit> function0, InterfaceC53426d3<BottomSheetStateM2> interfaceC53426d3) {
            this.f129340d = c34076g0;
            this.f129341e = function0;
            this.f129342f = interfaceC53426d3;
        }

        /* renamed from: k */
        public static final Unit m101484k(Function0 function0, C34076g0 c34076g0) {
            function0.invoke();
            c34076g0.m101517r3();
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m101485m(C34076g0 c34076g0) {
            c34076g0.m101515p3();
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m101486n(C34076g0 c34076g0, int i14) {
            c34076g0.m101519t3(i14);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m101487i(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-96474571, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.m2.BottomSheetContent.<anonymous> (CompareBottomSheetM2.kt:120)");
            }
            boolean stateCompareBtnEnabled = C34064a0.m101479y(this.f129342f).getStateCompareBtnEnabled();
            boolean stateCompareBtnVisible = C34064a0.m101479y(this.f129342f).getStateCompareBtnVisible();
            boolean stateCarouselVisible = C34064a0.m101479y(this.f129342f).getStateCarouselVisible();
            LodgingCompareActionSheetItemTemplate lodgingCompareActionSheetItemTemplate = this.f129340d.getLodgingCompareActionSheetItemTemplate();
            Function1<Integer, BottomSheetImageDataM2> function1M101525z3 = this.f129340d.m101525z3();
            Function1<Integer, LodgingCompareActionSheetItemTemplate> function1M101524y3 = this.f129340d.m101524y3();
            C34076g0 c34076g0 = this.f129340d;
            interfaceC3048a.mo12271u(208788199);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f129341e) | interfaceC3048a.mo12203Q(this.f129340d);
            final Function0<Unit> function0 = this.f129341e;
            final C34076g0 c34076g02 = this.f129340d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: id2.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34064a0.a.m101484k(function0, c34076g02);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(208792038);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f129340d);
            final C34076g0 c34076g03 = this.f129340d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: id2.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34064a0.a.m101485m(c34076g03);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function0 function03 = (Function0) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(208793992);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f129340d);
            final C34076g0 c34076g04 = this.f129340d;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: id2.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34064a0.a.m101486n(c34076g04, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C34064a0.m101434T(stateCompareBtnEnabled, stateCompareBtnVisible, stateCarouselVisible, lodgingCompareActionSheetItemTemplate, function1M101525z3, function1M101524y3, c34076g0, function02, function03, (Function1) objMo12199O3, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m101487i(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CompareBottomSheetM2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: id2.a0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f129343d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f129343d = function2;
        }

        /* renamed from: a */
        public final void m101488a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-685354869, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.m2.CompareBottomSheetM2.<anonymous>.<anonymous> (CompareBottomSheetM2.kt:100)");
            }
            this.f129343d.invoke(interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m101488a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CompareBottomSheetM2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: id2.a0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C34076g0 f129344d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f129345e;

        public c(C34076g0 c34076g0, Function0<Unit> function0) {
            this.f129344d = c34076g0;
            this.f129345e = function0;
        }

        /* renamed from: h */
        public static final Unit m101490h(C34076g0 c34076g0) {
            c34076g0.m101503B3();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m101491g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1886386406, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.m2.CompareBottomSheetM2.<anonymous>.<anonymous> (CompareBottomSheetM2.kt:72)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1627090350);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f129344d);
            final C34076g0 c34076g0 = this.f129344d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: id2.b0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34064a0.c.m101490h(c34076g0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(companion, "compare_sheet.presented", null, true, false, false, null, (Function0) objMo12199O, 34, null);
            C34076g0 c34076g02 = this.f129344d;
            Function0<Unit> function0 = this.f129345e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM245735z);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C34064a0.m101478x(c34076g02, function0, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m101491g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CompareBottomSheetM2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.comparable.m2.CompareBottomSheetM2Kt$RequestToolbarFocus$1$1", m123675f = "CompareBottomSheetM2.kt", m123676l = {264}, m123677m = "invokeSuspend")
    /* renamed from: id2.a0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f129346d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3127m f129347e;

        /* renamed from: f */
        public final /* synthetic */ C3143y f129348f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f129349g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC3127m interfaceC3127m, C3143y c3143y, InterfaceC74589u interfaceC74589u, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f129347e = interfaceC3127m;
            this.f129348f = c3143y;
            this.f129349g = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f129347e, this.f129348f, this.f129349g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f129346d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC3127m.m13023e(this.f129347e, false, 1, null);
                    this.f129346d = 1;
                    if (C84143y0.m264760b(1000L, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                this.f129348f.m13095g();
            } catch (Exception e14) {
                InterfaceC74589u interfaceC74589u = this.f129349g;
                SystemEvent systemEvent = new SystemEvent("COMPARE_BOTTOM_SHEET_LOGGING", EnumC86408b.f356602g);
                e14.printStackTrace();
                InterfaceC74589u.a.m234665b(interfaceC74589u, systemEvent, C41076s.m123584f(new Pair("error", Unit.f159932a)), null, null, 12, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CompareBottomSheetM2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: id2.a0$e */
    public static final class e implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f129350d;

        /* renamed from: e */
        public final /* synthetic */ C34076g0 f129351e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f129352f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f129353g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f129354h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f129355i;

        public e(boolean z14, C34076g0 c34076g0, Function0<Unit> function0, Function0<Unit> function02, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f129350d = z14;
            this.f129351e = c34076g0;
            this.f129352f = function0;
            this.f129353g = function02;
            this.f129354h = interfaceC53449i1;
            this.f129355i = interfaceC53449i12;
        }

        /* renamed from: i */
        public static final Unit m101494i(boolean z14, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            if (!z14 && coordinates.isAttached()) {
                interfaceC53449i1.setValue(Boolean.TRUE);
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m101495k(InterfaceC53449i1 interfaceC53449i1) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m101496h(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(495769078, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.m2.SheetButtons.<anonymous> (CompareBottomSheetM2.kt:329)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7351n(companion, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48136D5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15)), 0.0f, 1, null);
            C2008g.f fVarM7425f = C2008g.f10113a.m7425f();
            final boolean z14 = this.f129350d;
            C34076g0 c34076g0 = this.f129351e;
            Function0<Unit> function0 = this.f129352f;
            Function0<Unit> function02 = this.f129353g;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f129354h;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f129355i;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7425f, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null), "Cancel");
            interfaceC3048a.mo12271u(651596810);
            boolean zMo12274v = interfaceC3048a.mo12274v(z14);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: id2.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34064a0.e.m101494i(z14, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C34064a0.m101418D(C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O), c34076g0, function0, interfaceC3048a, 0);
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null), "Compare Btn");
            interfaceC3048a.mo12271u(651617258);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: id2.d0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34064a0.e.m101495k(interfaceC53449i12);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C34064a0.m101423I(modifierM15206a2, function02, (Function0) objMo12199O2, z14, interfaceC3048a, 384, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m101496h(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CompareBottomSheetM2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: id2.a0$f */
    public static final class f implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingCompareActionSheetItemTemplate f129356d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, BottomSheetImageDataM2> f129357e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, LodgingCompareActionSheetItemTemplate> f129358f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Integer, Unit> f129359g;

        /* JADX WARN: Multi-variable type inference failed */
        public f(LodgingCompareActionSheetItemTemplate lodgingCompareActionSheetItemTemplate, Function1<? super Integer, BottomSheetImageDataM2> function1, Function1<? super Integer, LodgingCompareActionSheetItemTemplate> function12, Function1<? super Integer, Unit> function13) {
            this.f129356d = lodgingCompareActionSheetItemTemplate;
            this.f129357e = function1;
            this.f129358f = function12;
            this.f129359g = function13;
        }

        /* renamed from: a */
        public final void m101497a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1415191964, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.m2.SheetContent.<anonymous>.<anonymous> (CompareBottomSheetM2.kt:292)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C34064a0.m101427M(C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48112A5(interfaceC3048a, i15), c18518c.m48136D5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 8, null), "Carousel Image Bottom Sheet"), this.f129356d, this.f129357e, this.f129358f, this.f129359g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m101497a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CompareBottomSheetM2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: id2.a0$g */
    public static final class g implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f129360d;

        /* renamed from: e */
        public final /* synthetic */ String f129361e;

        /* renamed from: f */
        public final /* synthetic */ String f129362f;

        /* renamed from: g */
        public final /* synthetic */ String f129363g;

        public g(int i14, String str, String str2, String str3) {
            this.f129360d = i14;
            this.f129361e = str;
            this.f129362f = str2;
            this.f129363g = str3;
        }

        /* renamed from: a */
        public final void m101498a(InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1190751191, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.m2.UsabilityToolbar.<anonymous>.<anonymous> (CompareBottomSheetM2.kt:204)");
            }
            C34064a0.m101446c0(this.f129360d, this.f129361e, this.f129362f, this.f129363g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m101498a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m101415A(C34076g0 c34076g0) {
        c34076g0.m101516q3(true);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m101416B(C34076g0 c34076g0) {
        c34076g0.m101518s3();
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m101417C(C34076g0 c34076g0, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m101478x(c34076g0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m101418D(final Modifier modifier, final C34076g0 c34076g0, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1790541221);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c34076g0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1790541221, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.m2.CancelButton (CompareBottomSheetM2.kt:417)");
            }
            final String strM101523x3 = c34076g0.m101523x3();
            String strM101521v3 = c34076g0.m101521v3();
            interfaceC3048aMo12172C.mo12271u(-584365828);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM101523x3);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: id2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34064a0.m101419E(strM101523x3, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340254h), null, strM101521v3, false, false, false, null, 122, null), function0, C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), null, interfaceC3048aMo12172C, (i15 >> 3) & 112, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: id2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34064a0.m101420F(modifier, c34076g0, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m101419E(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m101420F(Modifier modifier, C34076g0 c34076g0, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m101418D(modifier, c34076g0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m101421G(C34076g0 c34076g0, @NotNull final Function0<Unit> triggerTable, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        C34076g0 c34076g02;
        int i16;
        final C34076g0 c34076g03;
        Intrinsics.checkNotNullParameter(triggerTable, "triggerTable");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1510661636);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            c34076g02 = c34076g0;
        } else if ((i14 & 6) == 0) {
            c34076g02 = c34076g0;
            i16 = (interfaceC3048aMo12172C.mo12203Q(c34076g02) ? 4 : 2) | i14;
        } else {
            c34076g02 = c34076g0;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(triggerTable) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c34076g03 = c34076g02;
        } else {
            C34076g0 c34076g04 = i17 != 0 ? null : c34076g02;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1510661636, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.m2.CompareBottomSheetM2 (CompareBottomSheetM2.kt:69)");
            }
            if (c34076g04 == null) {
                c34076g03 = c34076g04;
            } else {
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1886386406, true, new c(c34076g04, triggerTable), interfaceC3048aMo12172C, 54);
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                RoundedCornerShape roundedCornerShapeM8722f = C2329e.m8722f(c18518c.m48294X3(interfaceC3048aMo12172C, i18), c18518c.m48294X3(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 12, null);
                Modifier modifierM15206a = C3519q2.m15206a(C3080h.m12843a(C3091s.m12877b(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C42759h.m134762p(25), roundedCornerShapeM8722f, false, 0L, 0L, 24, null), roundedCornerShapeM8722f), "Sheet Surface");
                InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(-685354869, true, new b(interfaceC76973aM241308e), interfaceC3048aMo12172C, 54);
                c34076g03 = c34076g04;
                C2774l3.m10993a(modifierM15206a, null, 0L, 0L, null, 0.0f, interfaceC76973aM241308e2, interfaceC3048aMo12172C, 1572864, 62);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: id2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34064a0.m101422H(c34076g03, triggerTable, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m101422H(C34076g0 c34076g0, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m101421G(c34076g0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m101423I(androidx.compose.p019ui.Modifier r21, final kotlin.jvm.functions.Function0<kotlin.Unit> r22, final kotlin.jvm.functions.Function0<kotlin.Unit> r23, boolean r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: id2.C34064a0.m101423I(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J */
    public static final Unit m101424J(boolean z14, Function0 function0, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        if (z14 && coordinates.isAttached()) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m101425K(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m101426L(Modifier modifier, Function0 function0, Function0 function02, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m101423I(modifier, function0, function02, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m101427M(androidx.compose.p019ui.Modifier r24, final ld2.LodgingCompareActionSheetItemTemplate r25, final kotlin.jvm.functions.Function1<? super java.lang.Integer, ld2.BottomSheetImageDataM2> r26, final kotlin.jvm.functions.Function1<? super java.lang.Integer, ld2.LodgingCompareActionSheetItemTemplate> r27, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: id2.C34064a0.m101427M(androidx.compose.ui.Modifier, ld2.e, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final Unit m101428N(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m101429O(Modifier modifier, LodgingCompareActionSheetItemTemplate lodgingCompareActionSheetItemTemplate, Function1 function1, Function1 function12, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m101427M(modifier, lodgingCompareActionSheetItemTemplate, function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m101430P(final String str, final C3143y c3143y, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(930408369);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3143y) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(930408369, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.m2.RequestToolbarFocus (CompareBottomSheetM2.kt:257)");
            }
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
            interfaceC3048aMo12172C.mo12271u(-1233643392);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC3127m) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new d(interfaceC3127m, c3143y, interfaceC74589u, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(str, (Function2) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: id2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34064a0.m101431Q(str, c3143y, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m101431Q(String str, C3143y c3143y, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m101430P(str, c3143y, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m101432R(final boolean z14, final boolean z15, final C34076g0 c34076g0, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C34076g0 c34076g02;
        Function0<Unit> function03;
        Function0<Unit> function04;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1227656654);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            c34076g02 = c34076g0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(c34076g02) ? 256 : 128;
        } else {
            c34076g02 = c34076g0;
        }
        if ((i14 & 3072) == 0) {
            function03 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 2048 : 1024;
        } else {
            function03 = function0;
        }
        if ((i14 & 24576) == 0) {
            function04 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function04) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function04 = function02;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1227656654, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.m2.SheetButtons (CompareBottomSheetM2.kt:324)");
            }
            interfaceC3048aMo12172C.mo12271u(-555201878);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-555199958);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C1811f.m6367g(z15, null, null, null, null, C76975c.m241308e(495769078, true, new e(z14, c34076g02, function04, function03, (InterfaceC53449i1) objMo12199O2, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 196608, 30);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: id2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34064a0.m101433S(z14, z15, c34076g0, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m101433S(boolean z14, boolean z15, C34076g0 c34076g0, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m101432R(z14, z15, c34076g0, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fd  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m101434T(boolean r25, boolean r26, boolean r27, ld2.LodgingCompareActionSheetItemTemplate r28, final kotlin.jvm.functions.Function1<? super java.lang.Integer, ld2.BottomSheetImageDataM2> r29, final kotlin.jvm.functions.Function1<? super java.lang.Integer, ld2.LodgingCompareActionSheetItemTemplate> r30, final id2.C34076g0 r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: id2.C34064a0.m101434T(boolean, boolean, boolean, ld2.e, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, id2.g0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: U */
    public static final Unit m101435U() {
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m101436V() {
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m101437W(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m101438X(boolean z14, boolean z15, boolean z16, LodgingCompareActionSheetItemTemplate lodgingCompareActionSheetItemTemplate, Function1 function1, Function1 function12, C34076g0 c34076g0, Function0 function0, Function0 function02, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m101434T(z14, z15, z16, lodgingCompareActionSheetItemTemplate, function1, function12, c34076g0, function0, function02, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m101439Y(final ld2.ToolbarTemplate r14, boolean r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: id2.C34064a0.m101439Y(ld2.f, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Z */
    public static final Unit m101440Z() {
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m101442a0() {
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m101444b0(ToolbarTemplate toolbarTemplate, boolean z14, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m101439Y(toolbarTemplate, z14, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m101446c0(final int r26, final java.lang.String r27, java.lang.String r28, final java.lang.String r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: id2.C34064a0.m101446c0(int, java.lang.String, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d0 */
    public static final Unit m101448d0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str != null) {
            C77035t.m241632d0(semantics, str);
        }
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m101450e0(int i14, String str, String str2, String str3, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m101446c0(i14, str, str2, str3, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m101452f0(final int r28, final java.lang.String r29, final java.lang.String r30, java.lang.String r31, final kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: id2.C34064a0.m101452f0(int, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g0 */
    public static final Unit m101454g0(int i14, String str, String str2, String str3, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m101452f0(i14, str, str2, str3, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m101478x(final C34076g0 c34076g0, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-963117555);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c34076g0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-963117555, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.m2.BottomSheetContent (CompareBottomSheetM2.kt:109)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c34076g0.m101520u3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            ToolbarTemplate toolbarTemplateM101480z = m101480z(C77246a.m242495c(c34076g0.m101502A3(), null, null, null, interfaceC3048aMo12172C, 0, 7));
            boolean stateContentExpanded = m101479y(interfaceC53426d3M242495c).getStateContentExpanded();
            interfaceC3048aMo12172C.mo12271u(959299132);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c34076g0);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: id2.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34064a0.m101415A(c34076g0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(959301543);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c34076g0);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: id2.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34064a0.m101416B(c34076g0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m101439Y(toolbarTemplateM101480z, stateContentExpanded, function02, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
            C1811f.m6367g(m101479y(interfaceC53426d3M242495c).getStateContentExpanded(), null, null, null, null, C76975c.m241308e(-96474571, true, new a(c34076g0, function0, interfaceC53426d3M242495c), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 196608, 30);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: id2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34064a0.m101417C(c34076g0, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final BottomSheetStateM2 m101479y(InterfaceC53426d3<BottomSheetStateM2> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: z */
    public static final ToolbarTemplate m101480z(InterfaceC53426d3<ToolbarTemplate> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }
}
