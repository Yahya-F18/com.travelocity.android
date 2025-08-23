package p724x1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextPainter.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lx1/s0;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/d0;", "canvas", "Lx1/o0;", "textLayoutResult", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/d0;Lx1/o0;)V", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.s0 */
/* loaded from: classes.dex */
public final class C81431s0 {

    /* renamed from: a */
    @NotNull
    public static final C81431s0 f336546a = new C81431s0();

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m257751a(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.graphics.InterfaceC3162d0 r13, @org.jetbrains.annotations.NotNull p724x1.TextLayoutResult r14) throws java.lang.Throwable {
        /*
            r12 = this;
            boolean r12 = r14.m257698i()
            r0 = 0
            if (r12 == 0) goto L1d
            x1.n0 r12 = r14.getLayoutInput()
            int r12 = r12.getOverflow()
            i2.t$a r1 = p307i2.C33529t.INSTANCE
            int r1 = r1.m99605c()
            boolean r12 = p307i2.C33529t.m99599g(r12, r1)
            if (r12 != 0) goto L1d
            r12 = 1
            goto L1e
        L1d:
            r12 = r0
        L1e:
            if (r12 == 0) goto L48
            long r1 = r14.getSize()
            int r1 = p396l2.C42769r.m134846g(r1)
            float r1 = (float) r1
            long r2 = r14.getSize()
            int r2 = p396l2.C42769r.m134845f(r2)
            float r2 = (float) r2
            d1.g$a r3 = p165d1.C21061g.INSTANCE
            long r3 = r3.m61908c()
            long r1 = p165d1.C21068n.m61976a(r1, r2)
            d1.i r1 = p165d1.C21064j.m61944b(r3, r1)
            r13.mo13211v()
            r2 = 2
            r3 = 0
            androidx.compose.p019ui.graphics.InterfaceC3162d0.m13261p(r13, r1, r0, r2, r3)
        L48:
            x1.n0 r0 = r14.getLayoutInput()
            x1.v0 r0 = r0.getStyle()
            x1.e0 r0 = r0.m257833y()
            i2.k r1 = r0.getTextDecoration()
            if (r1 != 0) goto L60
            i2.k$a r1 = p307i2.C33520k.INSTANCE
            i2.k r1 = r1.m99540c()
        L60:
            r7 = r1
            androidx.compose.ui.graphics.d2 r1 = r0.getShadow()
            if (r1 != 0) goto L6d
            androidx.compose.ui.graphics.d2$a r1 = androidx.compose.p019ui.graphics.Shadow.INSTANCE
            androidx.compose.ui.graphics.d2 r1 = r1.m13271a()
        L6d:
            r6 = r1
            f1.g r1 = r0.getDrawStyle()
            if (r1 != 0) goto L76
            f1.j r1 = p226f1.C26248j.f95199a
        L76:
            r8 = r1
            androidx.compose.ui.graphics.b0 r4 = r0.m257560f()     // Catch: java.lang.Throwable -> La6
            if (r4 == 0) goto La9
            i2.n r1 = r0.getTextForegroundStyle()     // Catch: java.lang.Throwable -> La6
            i2.n$b r2 = p307i2.InterfaceC33523n.b.f126637b     // Catch: java.lang.Throwable -> La6
            if (r1 == r2) goto L93
            i2.n r0 = r0.getTextForegroundStyle()     // Catch: java.lang.Throwable -> L8f
            float r0 = r0.getAlpha()     // Catch: java.lang.Throwable -> L8f
        L8d:
            r5 = r0
            goto L96
        L8f:
            r0 = move-exception
            r14 = r0
            r3 = r13
            goto Ld4
        L93:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L8d
        L96:
            x1.k r2 = r14.getMultiParagraph()     // Catch: java.lang.Throwable -> La6
            r10 = 64
            r11 = 0
            r9 = 0
            r3 = r13
            p724x1.C81414k.m257617G(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> La3
            goto Lce
        La3:
            r0 = move-exception
        La4:
            r14 = r0
            goto Ld4
        La6:
            r0 = move-exception
            r3 = r13
            goto La4
        La9:
            r3 = r13
            i2.n r13 = r0.getTextForegroundStyle()     // Catch: java.lang.Throwable -> La3
            i2.n$b r1 = p307i2.InterfaceC33523n.b.f126637b     // Catch: java.lang.Throwable -> La3
            if (r13 == r1) goto Lbc
            i2.n r13 = r0.getTextForegroundStyle()     // Catch: java.lang.Throwable -> La3
            long r0 = r13.getValue()     // Catch: java.lang.Throwable -> La3
        Lba:
            r4 = r0
            goto Lc3
        Lbc:
            androidx.compose.ui.graphics.Color$a r13 = androidx.compose.p019ui.graphics.Color.INSTANCE     // Catch: java.lang.Throwable -> La3
            long r0 = r13.m13131a()     // Catch: java.lang.Throwable -> La3
            goto Lba
        Lc3:
            x1.k r2 = r14.getMultiParagraph()     // Catch: java.lang.Throwable -> La3
            r10 = 32
            r11 = 0
            r9 = 0
            p724x1.C81414k.m257616E(r2, r3, r4, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> La3
        Lce:
            if (r12 == 0) goto Ld3
            r3.mo13207n()
        Ld3:
            return
        Ld4:
            if (r12 == 0) goto Ld9
            r3.mo13207n()
        Ld9:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: p724x1.C81431s0.m257751a(androidx.compose.ui.graphics.d0, x1.o0):void");
    }
}
