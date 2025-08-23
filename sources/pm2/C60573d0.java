package pm2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import sl2.C69265n;
import tt.ProductHighlightsQuery;
import uz2.AbstractC76863d;
import vz2.AbstractC78634e;
import yn2.C85782f;

/* compiled from: ProductHighlights.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aI\u0010\f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\r\u001a;\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"", "propertyId", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Lvz2/e;", "batching", "", "forceRefresh", "Ln0/d3;", "Luz2/d;", "Ltt/a$b;", "g", "(Ljava/lang/String;Lma/w0;Lvz2/e;ZLandroidx/compose/runtime/a;II)Ln0/d3;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "isTabletMode", "Lyn2/f;", "highlightsViewModel", "", "d", "(Luz2/d;Landroidx/compose/ui/Modifier;ZLyn2/f;Landroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pm2.d0 */
/* loaded from: classes2.dex */
public final class C60573d0 {

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"pm2/d0$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pm2.d0$a */
    public static final class a implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ C85782f f240793a;

        public a(C85782f c85782f) {
            this.f240793a = c85782f;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f240793a.onClear();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0162  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m189163d(final uz2.AbstractC76863d<tt.ProductHighlightsQuery.Data> r12, androidx.compose.p019ui.Modifier r13, boolean r14, @org.jetbrains.annotations.NotNull final yn2.C85782f r15, androidx.compose.runtime.InterfaceC3048a r16, final int r17, final int r18) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pm2.C60573d0.m189163d(uz2.d, androidx.compose.ui.Modifier, boolean, yn2.f, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final InterfaceC53418c0 m189164e(C85782f c85782f, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new a(c85782f);
    }

    /* renamed from: f */
    public static final Unit m189165f(AbstractC76863d abstractC76863d, Modifier modifier, boolean z14, C85782f c85782f, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m189163d(abstractC76863d, modifier, z14, c85782f, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final InterfaceC53426d3<AbstractC76863d<ProductHighlightsQuery.Data>> m189166g(@NotNull String propertyId, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, AbstractC78634e abstractC78634e, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        interfaceC3048a.mo12271u(1694126079);
        AbstractC78634e abstractC78634e2 = (i15 & 4) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        boolean z15 = (i15 & 8) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1694126079, i14, -1, "com.eg.shareduicomponents.product.highlights.getProductHighlightsState (ProductHighlights.kt:26)");
        }
        interfaceC3048a.mo12271u(1713544381);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function2() { // from class: pm2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60573d0.m189167h((ProductIdentifierInput) obj, (ContextInput) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        int i16 = i14 << 3;
        InterfaceC53426d3<AbstractC76863d<ProductHighlightsQuery.Data>> interfaceC53426d3M216369a = C69265n.m216369a(searchCriteria, propertyId, null, abstractC78634e2, z15, (Function2) objMo12199O, interfaceC3048a, ((i14 >> 3) & 14) | 196608 | (i16 & 112) | (AbstractC78634e.f322198a << 9) | (i16 & 7168) | (i16 & 57344), 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M216369a;
    }

    /* renamed from: h */
    public static final InterfaceC46510y0 m189167h(ProductIdentifierInput productIdentifierInput, ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new ProductHighlightsQuery(contextInput, productIdentifierInput);
    }
}
