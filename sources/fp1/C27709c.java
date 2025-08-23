package fp1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarConstants;
import dp1.C22873r;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import md0.xx1;
import p741xi.ProductSummaryQuery;

/* compiled from: ProductSummaryCard.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lxi/a$g;", "productSummary", "", "checkoutSessionId", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "b", "(Lxi/a$g;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd0/xx1;Landroidx/compose/runtime/a;II)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fp1.c */
/* loaded from: classes18.dex */
public final class C27709c {

    /* compiled from: ProductSummaryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp1.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductSummaryQuery.ProductSummary f102384d;

        /* renamed from: e */
        public final /* synthetic */ String f102385e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f102386f;

        public a(ProductSummaryQuery.ProductSummary productSummary, String str, xx1 xx1Var) {
            this.f102384d = productSummary;
            this.f102385e = str;
            this.f102386f = xx1Var;
        }

        /* renamed from: a */
        public final void m82595a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1148748342, i14, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.variant.standard.ProductSummaryCard.<anonymous> (ProductSummaryCard.kt:32)");
            }
            C22873r.m66978j(this.f102384d, this.f102385e, this.f102386f, false, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m82595a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82593b(@org.jetbrains.annotations.NotNull final p741xi.ProductSummaryQuery.ProductSummary r25, @org.jetbrains.annotations.NotNull final java.lang.String r26, androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final md0.xx1 r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fp1.C27709c.m82593b(xi.a$g, java.lang.String, androidx.compose.ui.Modifier, md0.xx1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m82594c(ProductSummaryQuery.ProductSummary productSummary, String str, Modifier modifier, xx1 xx1Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82593b(productSummary, str, modifier, xx1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
