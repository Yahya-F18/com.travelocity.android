package kotlin;

import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import nd3.AbstractC54976y;
import nd3.EGDSToolBarActionElement;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: LodgingSearchResultsToobar.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u001aR\u0010\n\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aS\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a5\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00102\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lkotlin/Function0;", "", "onNavigationItemClicked", "Lnd3/a;", "action", "Lkotlin/Function1;", "onActionItemClick", "Landroidx/compose/foundation/layout/o1;", "Lkotlin/ExtensionFunctionType;", "playbackContent", "d", "(Lkotlin/jvm/functions/Function0;Lnd3/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "Lnd3/t;", "navigationIcon", "", "navigationItemEnabled", "Lnd3/y;", "type", "", "navigationIconContentDescription", "navigationOnClickLabel", "onNavigationItemClick", PhoneLaunchActivity.TAG, "(Lnd3/t;ZLnd3/y;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "toolbarType", "h", "(Lnd3/a;Lnd3/y;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: th2.k, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C90445k {

    /* compiled from: LodgingSearchResultsToobar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: th2.k$a */
    public static final class a implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f293111d;

        public a(Function0<Unit> function0) {
            this.f293111d = function0;
        }

        /* renamed from: a */
        public final void m228693a(InterfaceC2035o1 SearchResultsToolbar, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(SearchResultsToolbar, "$this$SearchResultsToolbar");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2063962618, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.LodgingSearchResultsToolbar.<anonymous> (LodgingSearchResultsToobar.kt:30)");
            }
            C90445k.m228687f(null, false, null, null, null, this.f293111d, interfaceC3048a, 0, 31);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m228693a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingSearchResultsToobar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: th2.k$b */
    public static final class b implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarActionElement f293112d;

        /* renamed from: e */
        public final /* synthetic */ Function1<EGDSToolBarActionElement, Unit> f293113e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(EGDSToolBarActionElement eGDSToolBarActionElement, Function1<? super EGDSToolBarActionElement, Unit> function1) {
            this.f293112d = eGDSToolBarActionElement;
            this.f293113e = function1;
        }

        /* renamed from: a */
        public final void m228694a(InterfaceC2035o1 SearchResultsToolbar, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(SearchResultsToolbar, "$this$SearchResultsToolbar");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(713552508, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.LodgingSearchResultsToolbar.<anonymous> (LodgingSearchResultsToobar.kt:36)");
            }
            C90445k.m228689h(this.f293112d, null, this.f293113e, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m228694a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m228685d(@NotNull final Function0<Unit> onNavigationItemClicked, @NotNull final EGDSToolBarActionElement action, @NotNull final Function1<? super EGDSToolBarActionElement, Unit> onActionItemClick, @NotNull final Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> playbackContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onNavigationItemClicked, "onNavigationItemClicked");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onActionItemClick, "onActionItemClick");
        Intrinsics.checkNotNullParameter(playbackContent, "playbackContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(875668824);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onNavigationItemClicked) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(action) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onActionItemClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(playbackContent) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(875668824, i15, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.LodgingSearchResultsToolbar (LodgingSearchResultsToobar.kt:27)");
            }
            C90446m.m228696b(C76975c.m241308e(2063962618, true, new a(onNavigationItemClicked), interfaceC3048aMo12172C, 54), playbackContent, C76975c.m241308e(713552508, true, new b(action, onActionItemClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 >> 6) & 112) | 390);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: th2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90445k.m228686e(onNavigationItemClicked, action, onActionItemClick, playbackContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m228686e(Function0 function0, EGDSToolBarActionElement eGDSToolBarActionElement, Function1 function1, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m228685d(function0, eGDSToolBarActionElement, function1, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0113  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m228687f(nd3.EnumC54971t r18, boolean r19, nd3.AbstractC54976y r20, java.lang.String r21, java.lang.String r22, final kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90445k.m228687f(nd3.t, boolean, nd3.y, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m228688g(EnumC54971t enumC54971t, boolean z14, AbstractC54976y abstractC54976y, String str, String str2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m228687f(enumC54971t, z14, abstractC54976y, str, str2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m228689h(final nd3.EGDSToolBarActionElement r7, nd3.AbstractC54976y r8, final kotlin.jvm.functions.Function1<? super nd3.EGDSToolBarActionElement, kotlin.Unit> r9, androidx.compose.runtime.InterfaceC3048a r10, final int r11, final int r12) {
        /*
            r0 = -1735353539(0xffffffff98909b3d, float:-3.737988E-24)
            androidx.compose.runtime.a r10 = r10.mo12172C(r0)
            r1 = r12 & 1
            if (r1 == 0) goto Le
            r1 = r11 | 6
            goto L1e
        Le:
            r1 = r11 & 6
            if (r1 != 0) goto L1d
            boolean r1 = r10.mo12268t(r7)
            if (r1 == 0) goto L1a
            r1 = 4
            goto L1b
        L1a:
            r1 = 2
        L1b:
            r1 = r1 | r11
            goto L1e
        L1d:
            r1 = r11
        L1e:
            r2 = r11 & 48
            if (r2 != 0) goto L3b
            r2 = r12 & 2
            if (r2 != 0) goto L38
            r2 = r11 & 64
            if (r2 != 0) goto L2f
            boolean r2 = r10.mo12268t(r8)
            goto L33
        L2f:
            boolean r2 = r10.mo12203Q(r8)
        L33:
            if (r2 == 0) goto L38
            r2 = 32
            goto L3a
        L38:
            r2 = 16
        L3a:
            r1 = r1 | r2
        L3b:
            r2 = r12 & 4
            if (r2 == 0) goto L42
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L52
        L42:
            r2 = r11 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L52
            boolean r2 = r10.mo12203Q(r9)
            if (r2 == 0) goto L4f
            r2 = 256(0x100, float:3.59E-43)
            goto L51
        L4f:
            r2 = 128(0x80, float:1.794E-43)
        L51:
            r1 = r1 | r2
        L52:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L64
            boolean r2 = r10.mo12229d()
            if (r2 != 0) goto L5f
            goto L64
        L5f:
            r10.mo12256p()
        L62:
            r3 = r8
            goto Lb4
        L64:
            r10.mo12207S()
            r2 = r11 & 1
            if (r2 == 0) goto L7c
            boolean r2 = r10.mo12259q()
            if (r2 == 0) goto L72
            goto L7c
        L72:
            r10.mo12256p()
            r2 = r12 & 2
            if (r2 == 0) goto L8b
        L79:
            r1 = r1 & (-113(0xffffffffffffff8f, float:NaN))
            goto L8b
        L7c:
            r2 = r12 & 2
            if (r2 == 0) goto L8b
            nd3.y$a r8 = new nd3.y$a
            r2 = 0
            nd3.v r2 = uh2.C75657s.m237049c(r10, r2)
            r8.<init>(r2)
            goto L79
        L8b:
            r10.mo12189J()
            boolean r2 = androidx.compose.runtime.C3049b.m12463J()
            if (r2 == 0) goto L9a
            r2 = -1
            java.lang.String r3 = "com.eg.shareduicomponents.lodging.searchresultstoolbar.ToolbarActionButton (LodgingSearchResultsToobar.kt:68)"
            androidx.compose.runtime.C3049b.m12472S(r0, r1, r2, r3)
        L9a:
            r0 = r1 & 14
            int r2 = nd3.AbstractC54976y.f217504c
            int r2 = r2 << 3
            r0 = r0 | r2
            r2 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            r1 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            uh2.C75656r.m237042h(r7, r8, r9, r10, r0)
            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
            if (r0 == 0) goto L62
            androidx.compose.runtime.C3049b.m12471R()
            goto L62
        Lb4:
            n0.i2 r8 = r10.mo12181F()
            if (r8 == 0) goto Lc6
            th2.i r1 = new th2.i
            r2 = r7
            r4 = r9
            r5 = r11
            r6 = r12
            r1.<init>()
            r8.mo12535a(r1)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90445k.m228689h(nd3.a, nd3.y, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m228690i(EGDSToolBarActionElement eGDSToolBarActionElement, AbstractC54976y abstractC54976y, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m228689h(eGDSToolBarActionElement, abstractC54976y, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
