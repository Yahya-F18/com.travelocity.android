package nm2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p188dt.ProductHeadlineQuery;
import sl2.C69265n;
import uz2.AbstractC76863d;
import vz2.AbstractC78634e;

/* compiled from: State.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010\t2\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lma/w0;", "Lmd0/w23;", "searchCriteria", "", "propertyId", "Lvz2/e;", "batching", "", "forceRefresh", "Ln0/d3;", "Luz2/d;", "Ldt/a$c;", "b", "(Lma/w0;Ljava/lang/String;Lvz2/e;ZLandroidx/compose/runtime/a;II)Ln0/d3;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nm2.y */
/* loaded from: classes2.dex */
public final class C55468y {
    /* renamed from: b */
    public static final InterfaceC53426d3<AbstractC76863d<ProductHeadlineQuery.Data>> m172728b(@NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, @NotNull String propertyId, AbstractC78634e abstractC78634e, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        interfaceC3048a.mo12271u(994747582);
        AbstractC78634e abstractC78634e2 = (i15 & 4) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        boolean z15 = (i15 & 8) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(994747582, i14, -1, "com.eg.shareduicomponents.product.headline.getProductHeadlineState (State.kt:17)");
        }
        interfaceC3048a.mo12271u(-1249352101);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function2() { // from class: nm2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55468y.m172729c((ProductIdentifierInput) obj, (ContextInput) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        int i16 = i14 << 3;
        InterfaceC53426d3<AbstractC76863d<ProductHeadlineQuery.Data>> interfaceC53426d3M216369a = C69265n.m216369a(searchCriteria, propertyId, null, abstractC78634e2, z15, (Function2) objMo12199O, interfaceC3048a, (i14 & 14) | 196608 | (i14 & 112) | (AbstractC78634e.f322198a << 9) | (i16 & 7168) | (i16 & 57344), 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M216369a;
    }

    /* renamed from: c */
    public static final InterfaceC46510y0 m172729c(ProductIdentifierInput productIdentifierInput, ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new ProductHeadlineQuery(contextInput, productIdentifierInput);
    }
}
