package androidx.compose.material;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3293b;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: Badge.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
@SourceDebugExtension
/* loaded from: classes.dex */
final class BadgeKt$BadgedBox$2 implements InterfaceC3321k0 {

    /* renamed from: a */
    public static final BadgeKt$BadgedBox$2 f13840a = new BadgeKt$BadgedBox$2();

    /* compiled from: Badge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.BadgeKt$BadgedBox$2$a */
    public static final class C2671a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f13841d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3327m0 f13842e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC3298c1 f13843f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2671a(AbstractC3298c1 abstractC3298c1, InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1 abstractC3298c12) {
            super(1);
            this.f13841d = abstractC3298c1;
            this.f13842e = interfaceC3327m0;
            this.f13843f = abstractC3298c12;
        }

        /* renamed from: a */
        public final void m10540a(@NotNull AbstractC3298c1.a aVar) {
            float fM10845c = this.f13841d.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() > this.f13842e.mo6757S0(C2745h.m10844b()) * 2 ? C2745h.m10845c() : C2745h.m10843a();
            AbstractC3298c1.a.m14006m(aVar, this.f13843f, 0, 0, 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(aVar, this.f13841d, this.f13843f.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + this.f13842e.mo6757S0(fM10845c), (-this.f13841d.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m10540a(aVar);
            return Unit.f159932a;
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC3318j0 interfaceC3318j0 = list.get(i14);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j0), "badge")) {
                AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(j14, 0, 0, 0, 0, 11, null));
                int size2 = list.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    InterfaceC3318j0 interfaceC3318j02 = list.get(i15);
                    if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j02), "anchor")) {
                        AbstractC3298c1 abstractC3298c1Mo14089Y02 = interfaceC3318j02.mo14089Y0(j14);
                        return interfaceC3327m0.mo8221e1(abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), C41077t.m123594n(TuplesKt.m122991a(C3293b.m13969a(), Integer.valueOf(abstractC3298c1Mo14089Y02.mo14137Z0(C3293b.m13969a()))), TuplesKt.m122991a(C3293b.m13970b(), Integer.valueOf(abstractC3298c1Mo14089Y02.mo14137Z0(C3293b.m13970b())))), new C2671a(abstractC3298c1Mo14089Y0, interfaceC3327m0, abstractC3298c1Mo14089Y02));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
