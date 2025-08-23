package androidx.compose.material;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3293b;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42765n;
import p396l2.C42769r;
import p396l2.C42770s;

/* compiled from: ListItem.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
/* loaded from: classes.dex */
final class ListItemKt$OffsetToBaselineOrCenter$1$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public final /* synthetic */ float f13850a;

    /* compiled from: ListItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.ListItemKt$OffsetToBaselineOrCenter$1$1$a */
    public static final class C2674a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f13851d;

        /* renamed from: e */
        public final /* synthetic */ int f13852e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2674a(AbstractC3298c1 abstractC3298c1, int i14) {
            super(1);
            this.f13851d = abstractC3298c1;
            this.f13852e = i14;
        }

        /* renamed from: a */
        public final void m10542a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14006m(aVar, this.f13851d, 0, this.f13852e, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m10542a(aVar);
            return Unit.f159932a;
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        int iMax;
        int iM134811k;
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = list.get(0).mo14089Y0(C42753b.m134719d(j14, 0, 0, 0, 0, 11, null));
        int iMo14137Z0 = abstractC3298c1Mo14089Y0.mo14137Z0(C3293b.m13969a());
        if (iMo14137Z0 != Integer.MIN_VALUE) {
            iM134811k = interfaceC3327m0.mo6757S0(this.f13850a) - iMo14137Z0;
            iMax = Math.max(C42753b.m134728m(j14), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + iM134811k);
        } else {
            iMax = Math.max(C42753b.m134728m(j14), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
            iM134811k = C42765n.m134811k(InterfaceC3070c.INSTANCE.m12802e().mo12797a(C42769r.INSTANCE.m134850a(), C42770s.m134851a(0, iMax - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()), interfaceC3327m0.getLayoutDirection()));
        }
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), iMax, null, new C2674a(abstractC3298c1Mo14089Y0, iM134811k), 4, null);
    }
}
