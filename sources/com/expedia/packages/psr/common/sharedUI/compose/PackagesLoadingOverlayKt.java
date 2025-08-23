package com.expedia.packages.psr.common.sharedUI.compose;

import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.AbstractC1844w;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.packages.psr.common.sharedUI.compose.PackagesLoadingOverlayKt;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.C76969y1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import p658v0.C76975c;
import sb3.AbstractC68185j;

/* compiled from: PackagesLoadingOverlay.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aC\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "isVisible", "", "loadingText", "isAnimated", "showLoader", "", "PackagesLoadingOverlay", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;ZZLandroidx/compose/runtime/a;II)V", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesLoadingOverlayKt {

    /* compiled from: PackagesLoadingOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.psr.common.sharedUI.compose.PackagesLoadingOverlayKt$PackagesLoadingOverlay$1 */
    public static final class C165801 implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ boolean $isAnimated;
        final /* synthetic */ boolean $isVisible;
        final /* synthetic */ String $loadingText;
        final /* synthetic */ boolean $showLoader;

        public C165801(boolean z14, boolean z15, boolean z16, String str) {
            this.$isAnimated = z14;
            this.$isVisible = z15;
            this.$showLoader = z16;
            this.$loadingText = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invoke$lambda$4$lambda$1$lambda$0(int i14) {
            return i14 / 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invoke$lambda$4$lambda$3$lambda$2(int i14) {
            return i14 / 2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            AbstractC1840u abstractC1840uM6606a;
            AbstractC1844w abstractC1844wM6616a;
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-305088551, i14, -1, "com.expedia.packages.psr.common.sharedUI.compose.PackagesLoadingOverlay.<anonymous> (PackagesLoadingOverlay.kt:43)");
            }
            boolean z14 = this.$isAnimated;
            boolean z15 = this.$isVisible;
            final boolean z16 = this.$showLoader;
            final String str = this.$loadingText;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            final C2024l c2024l = C2024l.f10204a;
            Modifier modifierMo7508d = c2024l.mo7508d(C3519q2.m15206a(companion, "PackagesLoadingOverlayRoot"), companion2.m12802e());
            interfaceC3048a.mo12271u(1457780834);
            if (z14) {
                C76969y1 c76969y1M240974n = C76914j.m240974n(100, 0, null, 6, null);
                interfaceC3048a.mo12271u(1457785904);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.packages.psr.common.sharedUI.compose.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(PackagesLoadingOverlayKt.C165801.invoke$lambda$4$lambda$1$lambda$0(((Integer) obj).intValue()));
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                abstractC1840uM6606a = C1836s.m6492F(c76969y1M240974n, (Function1) objMo12199O);
            } else {
                abstractC1840uM6606a = AbstractC1840u.INSTANCE.m6606a();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1457790721);
            if (z14) {
                C76969y1 c76969y1M240974n2 = C76914j.m240974n(400, 0, null, 6, null);
                interfaceC3048a.mo12271u(1457795792);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.packages.psr.common.sharedUI.compose.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(PackagesLoadingOverlayKt.C165801.invoke$lambda$4$lambda$3$lambda$2(((Integer) obj).intValue()));
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                abstractC1844wM6616a = C1836s.m6498L(c76969y1M240974n2, (Function1) objMo12199O2);
            } else {
                abstractC1844wM6616a = AbstractC1844w.INSTANCE.m6616a();
            }
            interfaceC3048a.mo12262r();
            AbstractC1840u abstractC1840u = abstractC1840uM6606a;
            C1811f.m6367g(z15, modifierMo7508d, abstractC1840u, abstractC1844wM6616a, null, C76975c.m241308e(1177770807, true, new Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.common.sharedUI.compose.PackagesLoadingOverlayKt$PackagesLoadingOverlay$1$1$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC1813g, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC1813g AnimatedVisibility2, InterfaceC3048a interfaceC3048a2, int i15) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility2, "$this$AnimatedVisibility");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1177770807, i15, -1, "com.expedia.packages.psr.common.sharedUI.compose.PackagesLoadingOverlay.<anonymous>.<anonymous>.<anonymous> (PackagesLoadingOverlay.kt:66)");
                    }
                    AbstractC68185j.c cVar = AbstractC68185j.c.f272777i;
                    InterfaceC2021k interfaceC2021k = c2024l;
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    C18422e0.m45865a(C3519q2.m15206a(interfaceC2021k.mo7508d(companion4, InterfaceC3070c.INSTANCE.m12802e()), "PackagesLoadingOverlayLoader"), cVar, z16, null, interfaceC3048a2, AbstractC68185j.c.f272778j << 3, 8);
                    String str2 = str;
                    if (str2 != null) {
                        C18465v0.m46468a(str2, new AbstractC52073a.c(null, EnumC52075c.f208141l, 0, null, 13, null), C3519q2.m15206a(companion4, "PackagesLoadingOverlayText"), 0, 0, null, interfaceC3048a2, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, 196608, 16);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PackagesLoadingOverlay(androidx.compose.p019ui.Modifier r20, boolean r21, java.lang.String r22, boolean r23, boolean r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.psr.common.sharedUI.compose.PackagesLoadingOverlayKt.PackagesLoadingOverlay(androidx.compose.ui.Modifier, boolean, java.lang.String, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesLoadingOverlay$lambda$0(Modifier modifier, boolean z14, String str, boolean z15, boolean z16, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PackagesLoadingOverlay(modifier, z14, str, z15, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
