package androidx.compose.material;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42762k;
import p501p1.C59263f;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59308x;

/* compiled from: InteractiveComponentSize.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u000e\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/material/c2;", "Landroidx/compose/ui/Modifier$a;", "Lp1/e;", "Lp1/x;", "<init>", "()V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.c2 */
/* loaded from: classes.dex */
public final class C2721c2 extends Modifier.AbstractC3066a implements InterfaceC59260e, InterfaceC59308x {

    /* compiled from: InteractiveComponentSize.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.c2$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f14245d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC3298c1 f14246e;

        /* renamed from: f */
        public final /* synthetic */ int f14247f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, AbstractC3298c1 abstractC3298c1, int i15) {
            super(1);
            this.f14245d = i14;
            this.f14246e = abstractC3298c1;
            this.f14247f = i15;
        }

        /* renamed from: a */
        public final void m10696a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14004i(aVar, this.f14246e, C38171b.m114355d((this.f14245d - this.f14246e.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2.0f), C38171b.m114355d((this.f14247f - this.f14246e.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2.0f), 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m10696a(aVar);
            return Unit.f159932a;
        }
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        boolean z14 = getIsAttached() && ((Boolean) C59263f.m185257a(this, C2815t1.m11189b())).booleanValue();
        long j15 = C2815t1.f15497c;
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
        int iMax = z14 ? Math.max(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), interfaceC3327m0.mo6757S0(C42762k.m134793j(j15))) : abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
        int iMax2 = z14 ? Math.max(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), interfaceC3327m0.mo6757S0(C42762k.m134792i(j15))) : abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iMax, iMax2, null, new a(iMax, abstractC3298c1Mo14089Y0, iMax2), 4, null);
    }
}
