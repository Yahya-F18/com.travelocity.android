package aa2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import nu.InsurtechExperienceDialogTrigger;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechPriceSummary;
import p653uu.PostPurchaseInsurtechShoppingQuery;

/* compiled from: InsurtechPriceSummary.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001aG\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015²\u0006\f\u0010\u000e\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m122960d2 = {"Lku/i5;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "isButtonEnabled", "Luu/b$i;", "pageLevelInfo", "Lkotlin/Function1;", "Lku/p;", "", "onCompletePurchaseClicked", "d", "(Lku/i5;Landroidx/compose/ui/Modifier;ZLuu/b$i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "isLargeScreenSize", "g", "(Lku/i5;ZZLuu/b$i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lnu/b0;", "insurtechExperienceDialogTrigger", "i", "(Lnu/b0;Luu/b$i;Landroidx/compose/runtime/a;II)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aa2.d */
/* loaded from: classes19.dex */
public final class C0420d {

    /* compiled from: InsurtechPriceSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aa2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechPriceSummary f2023d;

        /* renamed from: e */
        public final /* synthetic */ boolean f2024e;

        /* renamed from: f */
        public final /* synthetic */ PostPurchaseInsurtechShoppingQuery.PageLevelInfo f2025f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InsurtechActionFragment, Unit> f2026g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f2027h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InsurtechPriceSummary insurtechPriceSummary, boolean z14, PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, Function1<? super InsurtechActionFragment, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f2023d = insurtechPriceSummary;
            this.f2024e = z14;
            this.f2025f = pageLevelInfo;
            this.f2026g = function1;
            this.f2027h = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m1227a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(544358669, i14, -1, "com.eg.shareduicomponents.insurtech.internal.priceSummary.InsurtechPriceSummary.<anonymous> (InsurtechPriceSummary.kt:74)");
            }
            C0420d.m1221g(this.f2023d, C0420d.m1219e(this.f2027h), this.f2024e, this.f2025f, this.f2026g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m1227a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1218d(@org.jetbrains.annotations.NotNull final p390ku.InsurtechPriceSummary r26, androidx.compose.p019ui.Modifier r27, boolean r28, p653uu.PostPurchaseInsurtechShoppingQuery.PageLevelInfo r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p390ku.InsurtechActionFragment, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aa2.C0420d.m1218d(ku.i5, androidx.compose.ui.Modifier, boolean, uu.b$i, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final boolean m1219e(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: f */
    public static final Unit m1220f(InsurtechPriceSummary insurtechPriceSummary, Modifier modifier, boolean z14, PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m1218d(insurtechPriceSummary, modifier, z14, pageLevelInfo, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019e  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1221g(final p390ku.InsurtechPriceSummary r29, final boolean r30, final boolean r31, p653uu.PostPurchaseInsurtechShoppingQuery.PageLevelInfo r32, final kotlin.jvm.functions.Function1<? super p390ku.InsurtechActionFragment, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 933
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aa2.C0420d.m1221g(ku.i5, boolean, boolean, uu.b$i, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m1222h(InsurtechPriceSummary insurtechPriceSummary, boolean z14, boolean z15, PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m1221g(insurtechPriceSummary, z14, z15, pageLevelInfo, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1223i(final nu.InsurtechExperienceDialogTrigger r20, p653uu.PostPurchaseInsurtechShoppingQuery.PageLevelInfo r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            r3 = r20
            r0 = 357774522(0x155334ba, float:4.2652705E-26)
            r1 = r22
            androidx.compose.runtime.a r15 = r1.mo12172C(r0)
            r1 = r24 & 1
            if (r1 == 0) goto L12
            r1 = r23 | 6
            goto L24
        L12:
            r1 = r23 & 6
            if (r1 != 0) goto L22
            boolean r1 = r15.mo12203Q(r3)
            if (r1 == 0) goto L1e
            r1 = 4
            goto L1f
        L1e:
            r1 = 2
        L1f:
            r1 = r23 | r1
            goto L24
        L22:
            r1 = r23
        L24:
            r2 = r24 & 2
            if (r2 == 0) goto L2d
            r1 = r1 | 48
        L2a:
            r4 = r21
            goto L3f
        L2d:
            r4 = r23 & 48
            if (r4 != 0) goto L2a
            r4 = r21
            boolean r5 = r15.mo12203Q(r4)
            if (r5 == 0) goto L3c
            r5 = 32
            goto L3e
        L3c:
            r5 = 16
        L3e:
            r1 = r1 | r5
        L3f:
            r5 = r1 & 19
            r6 = 18
            if (r5 != r6) goto L50
            boolean r5 = r15.mo12229d()
            if (r5 != 0) goto L4c
            goto L50
        L4c:
            r15.mo12256p()
            goto La7
        L50:
            if (r2 == 0) goto L54
            r2 = 0
            r4 = r2
        L54:
            boolean r2 = androidx.compose.runtime.C3049b.m12463J()
            if (r2 == 0) goto L60
            r2 = -1
            java.lang.String r5 = "com.eg.shareduicomponents.insurtech.internal.priceSummary.PriceSummaryDialogTrigger (InsurtechPriceSummary.kt:151)"
            androidx.compose.runtime.C3049b.m12472S(r0, r1, r2, r5)
        L60:
            java.lang.String r7 = r3.getInsurtechDialogId()
            int r0 = r1 >> 3
            r0 = r0 & 14
            r9 = r0 | 384(0x180, float:5.38E-43)
            r5 = 0
            java.lang.String r6 = "EGDSFullScreenDialog"
            r8 = r15
            ku.h1 r0 = ma2.C46530o.m146555b(r4, r5, r6, r7, r8, r9)
            r19 = r4
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.p019ui.Modifier.INSTANCE
            java.lang.String r4 = "Price Summary Dialog Trigger"
            androidx.compose.ui.Modifier r2 = androidx.compose.p019ui.platform.C3519q2.m15206a(r2, r4)
            wz2.a r5 = wz2.EnumC81214a.f335355e
            uz2.f r6 = uz2.EnumC76865f.f311914f
            l92.h r7 = l92.EnumC43317h.f173192d
            int r1 = r1 << 9
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r4 = 14352768(0xdb0180, float:2.0112512E-38)
            r16 = r1 | r4
            r17 = 0
            r18 = 32515(0x7f03, float:4.5563E-41)
            r4 = r0
            r0 = 0
            r1 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            q92.C62137j.m193553m(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
            if (r0 == 0) goto La5
            androidx.compose.runtime.C3049b.m12471R()
        La5:
            r4 = r19
        La7:
            n0.i2 r0 = r15.mo12181F()
            if (r0 == 0) goto Lb9
            aa2.c r1 = new aa2.c
            r2 = r23
            r5 = r24
            r1.<init>()
            r0.mo12535a(r1)
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: aa2.C0420d.m1223i(nu.b0, uu.b$i, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m1224j(InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger, PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m1223i(insurtechExperienceDialogTrigger, pageLevelInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
