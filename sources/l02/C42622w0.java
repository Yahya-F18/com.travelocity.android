package l02;

import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import db3.EGDSColorTheme;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;

/* compiled from: PaginationDots.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a)\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a7\u0010\r\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u000f\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001c\u0010\u001b\u001a\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0003¢\u0006\u0004\b \u0010!\u001a\u000f\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b#\u0010$\u001a!\u0010&\u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010%\u001a\u00020\u0013H\u0003¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "currentIndex", "pageCount", "", "h", "(Landroidx/compose/ui/Modifier;IILandroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/lazy/LazyListState;", "dotListState", "Ll2/h;", "dotTouchTargetWidthInDp", "dotTouchTargetHeightInDp", "e", "(IILandroidx/compose/foundation/lazy/LazyListState;FFLandroidx/compose/runtime/a;I)V", "indexOfThisDot", "itemCountInPager", "currentIndexInPager", "centerDotIndexInWindow", "", "t", "(IIII)Z", "s", Defaults.ABLY_VERSION_PARAM, "(I)I", "", "o", "(Landroidx/compose/runtime/a;I)F", "r", "Ldb3/c;", "theme", "Landroidx/compose/ui/graphics/Color;", "q", "(Ldb3/c;Landroidx/compose/runtime/a;I)J", "Landroidx/compose/foundation/shape/d;", "u", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/shape/d;", "isFocused", "p", "(Ldb3/c;ZLandroidx/compose/runtime/a;I)J", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l02.w0 */
/* loaded from: classes19.dex */
public final class C42622w0 {

    /* compiled from: PaginationDots.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l02.w0$a */
    public static final class a implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f169911d;

        /* renamed from: e */
        public final /* synthetic */ int f169912e;

        /* renamed from: f */
        public final /* synthetic */ int f169913f;

        /* renamed from: g */
        public final /* synthetic */ float f169914g;

        /* renamed from: h */
        public final /* synthetic */ float f169915h;

        /* renamed from: i */
        public final /* synthetic */ EGDSColorTheme f169916i;

        public a(int i14, int i15, int i16, float f14, float f15, EGDSColorTheme eGDSColorTheme) {
            this.f169911d = i14;
            this.f169912e = i15;
            this.f169913f = i16;
            this.f169914g = f14;
            this.f169915h = f15;
            this.f169916i = eGDSColorTheme;
        }

        /* renamed from: a */
        public final void m134297a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            float fM48243R0;
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-992486501, i15, -1, "com.eg.shareduicomponents.discovery.mediaItem.Dots.<anonymous>.<anonymous>.<anonymous> (PaginationDots.kt:100)");
            }
            int i16 = this.f169911d;
            boolean z14 = i14 == i16;
            int i17 = this.f169912e / 2;
            boolean zM134294t = C42622w0.m134294t(i14, this.f169913f, i16, i17);
            boolean zM134293s = C42622w0.m134293s(i14, this.f169913f, this.f169911d, i17);
            if (z14) {
                interfaceC3048a.mo12271u(346459389);
                fM48243R0 = C18518c.f60317a.m48211N0(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else if (zM134293s || zM134294t) {
                interfaceC3048a.mo12271u(346462784);
                fM48243R0 = C18518c.f60317a.m48243R0(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(346465087);
                fM48243R0 = C18518c.f60317a.m48203M0(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            float fM134762p = C42759h.m134762p(fM48243R0 * C42622w0.m134289o(interfaceC3048a, 0));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7557A(companion, this.f169914g), this.f169915h);
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            EGDSColorTheme eGDSColorTheme = this.f169916i;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7574i);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            BoxKt.m7200a(C1882e.m6778d(C2043r1.m7587v(C3080h.m12843a(C3519q2.m15206a(companion, "Discovery Media Gallery Dot " + i14), C2329e.m8723g()), fM134762p), C42622w0.m134290p(eGDSColorTheme, z14, interfaceC3048a, 0), null, 2, null), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m134297a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.mediaItem.PaginationDotsKt$PaginationDots$2$1", m123675f = "PaginationDots.kt", m123676l = {54}, m123677m = "invokeSuspend")
    /* renamed from: l02.w0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f169917d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f169918e;

        /* renamed from: f */
        public final /* synthetic */ int f169919f;

        /* renamed from: g */
        public final /* synthetic */ float f169920g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LazyListState lazyListState, int i14, float f14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f169918e = lazyListState;
            this.f169919f = i14;
            this.f169920g = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f169918e, this.f169919f, this.f169920g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f169917d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                long jMo7667b = this.f169918e.m7718t().mo7667b();
                LazyListState lazyListState = this.f169918e;
                int i15 = this.f169919f;
                int iM134846g = (int) ((this.f169920g / 2) - (C42769r.m134846g(jMo7667b) / 2));
                this.f169917d = 1;
                if (lazyListState.m7707g(i15, iM134846g, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: e */
    public static final void m134279e(final int i14, final int i15, final LazyListState lazyListState, final float f14, final float f15, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        int i18;
        float f16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1128524304);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i18 = i15;
            i17 |= interfaceC3048aMo12172C.mo12283y(i18) ? 32 : 16;
        } else {
            i18 = i15;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(lazyListState) ? 256 : 128;
        }
        if ((i16 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12277w(f14) ? 2048 : 1024;
        }
        if ((i16 & 24576) == 0) {
            f16 = f15;
            i17 |= interfaceC3048aMo12172C.mo12277w(f16) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            f16 = f15;
        }
        int i19 = i17;
        if ((i19 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1128524304, i19, -1, "com.eg.shareduicomponents.discovery.mediaItem.Dots (PaginationDots.kt:80)");
            }
            final EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d());
            final int iM134296v = m134296v(i18);
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            float fM134762p = C42759h.m134762p(c18518c.m48219O0(interfaceC3048aMo12172C, i24) * m134289o(interfaceC3048aMo12172C, 0));
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7557A(C1998d1.m7350m(C1882e.m6777c(Modifier.INSTANCE, m134291q(eGDSColorTheme, interfaceC3048aMo12172C, 0), m134295u(interfaceC3048aMo12172C, 0)), c18518c.m48112A5(interfaceC3048aMo12172C, i24), 0.0f, 2, null), C42759h.m134762p(iM134296v * f14)), c18518c.m48227P0(interfaceC3048aMo12172C, i24)), "pagingDots");
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(fM134762p);
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            interfaceC3048aMo12172C.mo12271u(1529402051);
            boolean zMo12283y = ((i19 & 112) == 32) | ((i19 & 14) == 4) | interfaceC3048aMo12172C.mo12283y(iM134296v) | ((i19 & 7168) == 2048) | ((57344 & i19) == 16384) | interfaceC3048aMo12172C.mo12268t(eGDSColorTheme);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final float f17 = f16;
                Function1 function1 = new Function1() { // from class: l02.u0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42622w0.m134280f(i15, i14, iM134296v, f14, f17, eGDSColorTheme, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2080b.m7740b(modifierM15206a, lazyListState, null, false, fVarM7434o, cVarM12806i, null, false, (Function1) objMo12199O, interfaceC3048a2, ((i19 >> 3) & 112) | 12779520, 76);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l02.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42622w0.m134281g(i14, i15, lazyListState, f14, f15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m134280f(int i14, int i15, int i16, float f14, float f15, EGDSColorTheme eGDSColorTheme, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        InterfaceC2252x.m8446e(LazyRow, i14, null, null, C76975c.m241306c(-992486501, true, new a(i15, i16, i14, f14, f15, eGDSColorTheme)), 6, null);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m134281g(int i14, int i15, LazyListState lazyListState, float f14, float f15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m134279e(i14, i15, lazyListState, f14, f15, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m134282h(Modifier modifier, final int i14, final int i15, InterfaceC3048a interfaceC3048a, final int i16, final int i17) {
        Modifier modifier2;
        int i18;
        int i19;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-552973394);
        int i24 = i17 & 1;
        if (i24 != 0) {
            i18 = i16 | 6;
            modifier2 = modifier;
        } else if ((i16 & 6) == 0) {
            modifier2 = modifier;
            i18 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i16;
        } else {
            modifier2 = modifier;
            i18 = i16;
        }
        if ((i17 & 2) != 0) {
            i18 |= 48;
        } else if ((i16 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i17 & 4) != 0) {
            i18 |= 384;
        } else if ((i16 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i15) ? 256 : 128;
        }
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            i19 = i14;
        } else {
            final Modifier modifier4 = i24 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-552973394, i18, -1, "com.eg.shareduicomponents.discovery.mediaItem.PaginationDots (PaginationDots.kt:37)");
            }
            if (i15 < 2) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l02.s0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C42622w0.m134283i(modifier4, i14, i15, i16, i17, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i19 = i14;
            C18518c c18518c = C18518c.f60317a;
            int i25 = C18518c.f60318b;
            float fM134762p = C42759h.m134762p(c18518c.m48235Q0(interfaceC3048aMo12172C, i25) * m134289o(interfaceC3048aMo12172C, 0));
            float fM134762p2 = C42759h.m134762p(c18518c.m48227P0(interfaceC3048aMo12172C, i25) * m134289o(interfaceC3048aMo12172C, 0));
            float fMo6765w1 = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6765w1(fM134762p);
            int iM123979q = C41123b.m123979q(i19, 0, i15 - 1);
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            Integer numValueOf = Integer.valueOf(iM123979q);
            interfaceC3048aMo12172C.mo12271u(-1370268423);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(lazyListStateM7737c) | interfaceC3048aMo12172C.mo12283y(iM123979q) | interfaceC3048aMo12172C.mo12277w(fMo6765w1);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(lazyListStateM7737c, iM123979q, fMo6765w1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(numValueOf, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            Modifier modifier5 = modifier4;
            Modifier modifierM7352o = C1998d1.m7352o(modifier5, 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i25), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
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
            m134279e(iM123979q, i15, lazyListStateM7737c, fM134762p, fM134762p2, interfaceC3048aMo12172C, (i18 >> 3) & 112);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final int i26 = i19;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: l02.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42622w0.m134284j(modifier3, i26, i15, i16, i17, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m134283i(Modifier modifier, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m134282h(modifier, i14, i15, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m134284j(Modifier modifier, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m134282h(modifier, i14, i15, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final float m134289o(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-853541296);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-853541296, i14, -1, "com.eg.shareduicomponents.discovery.mediaItem.cappedFontScaleForDots (PaginationDots.kt:175)");
        }
        float fM123973k = C41123b.m123973k(m134292r(interfaceC3048a, 0), 1.5f);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123973k;
    }

    /* renamed from: p */
    public static final long m134290p(EGDSColorTheme eGDSColorTheme, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1943660475);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1943660475, i14, -1, "com.eg.shareduicomponents.discovery.mediaItem.dotColor (PaginationDots.kt:202)");
        }
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(Color.m13120n(eGDSColorTheme.getOnOverlay(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null)) : null;
        interfaceC3048a.mo12271u(-1366632172);
        long jM47576g4 = colorM13116j == null ? C18516a.f60310a.m47576g4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        interfaceC3048a.mo12262r();
        Color colorM13116j2 = eGDSColorTheme != null ? Color.m13116j(Color.m13120n(eGDSColorTheme.getOverlay(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null)) : null;
        long jM47549f4 = colorM13116j2 == null ? C18516a.f60310a.m47549f4(interfaceC3048a, C18516a.f60311b) : colorM13116j2.getValue();
        if (!z14) {
            jM47576g4 = jM47549f4;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47576g4;
    }

    /* renamed from: q */
    public static final long m134291q(EGDSColorTheme eGDSColorTheme, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1830410541);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1830410541, i14, -1, "com.eg.shareduicomponents.discovery.mediaItem.dotsPillBackgroundColor (PaginationDots.kt:191)");
        }
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(Color.m13120n(eGDSColorTheme.getOverlay(), 0.64f, 0.0f, 0.0f, 0.0f, 14, null)) : null;
        long jM47995w2 = colorM13116j == null ? C18516a.f60310a.m47995w2(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47995w2;
    }

    /* renamed from: r */
    public static final float m134292r(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-110812719);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-110812719, i14, -1, "com.eg.shareduicomponents.discovery.mediaItem.getSystemFontScale (PaginationDots.kt:178)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }

    /* renamed from: s */
    public static final boolean m134293s(int i14, int i15, int i16, int i17) {
        return (i15 > 5) && (i16 > i17) && (i14 <= Math.min(i16 - i17, i15 - 5));
    }

    /* renamed from: t */
    public static final boolean m134294t(int i14, int i15, int i16, int i17) {
        return (i15 > 5) && (i16 < (i15 - i17) - 1) && (i14 >= Math.max(i16 + i17, 4));
    }

    /* renamed from: u */
    public static final RoundedCornerShape m134295u(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1580000910);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1580000910, i14, -1, "com.eg.shareduicomponents.discovery.mediaItem.pillShape (PaginationDots.kt:196)");
        }
        RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C18518c.f60317a.m48379i3(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8720d;
    }

    /* renamed from: v */
    public static final int m134296v(int i14) {
        return C41123b.m123974l(i14, 5);
    }
}
