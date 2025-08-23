package androidx.compose.material3;

import androidx.compose.material3.internal.C2962m;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.view.C1502b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.NoSuchElementException;
import ju3.C38171b;
import kotlin.C76878a;
import kotlin.C76926m;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p437n2.C53612b;

/* compiled from: SearchBar.android.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
@SourceDebugExtension
/* loaded from: classes.dex */
final class SearchBar_androidKt$SearchBarLayout$2$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public final /* synthetic */ C76878a<Float, C76926m> f16112a;

    /* renamed from: b */
    public final /* synthetic */ C2962m f16113b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC53449i1<C1502b> f16114c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC53429e1 f16115d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC53449i1<C1502b> f16116e;

    /* compiled from: SearchBar.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.SearchBar_androidKt$SearchBarLayout$2$1$a */
    public static final class C2868a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3327m0 f16117d;

        /* renamed from: e */
        public final /* synthetic */ long f16118e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<C1502b> f16119f;

        /* renamed from: g */
        public final /* synthetic */ float f16120g;

        /* renamed from: h */
        public final /* synthetic */ float f16121h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<C1502b> f16122i;

        /* renamed from: j */
        public final /* synthetic */ int f16123j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC3298c1 f16124k;

        /* renamed from: l */
        public final /* synthetic */ int f16125l;

        /* renamed from: m */
        public final /* synthetic */ AbstractC3298c1 f16126m;

        /* renamed from: n */
        public final /* synthetic */ int f16127n;

        /* renamed from: o */
        public final /* synthetic */ AbstractC3298c1 f16128o;

        /* renamed from: p */
        public final /* synthetic */ int f16129p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2868a(InterfaceC3327m0 interfaceC3327m0, long j14, InterfaceC53449i1<C1502b> interfaceC53449i1, float f14, float f15, InterfaceC53449i1<C1502b> interfaceC53449i12, int i14, AbstractC3298c1 abstractC3298c1, int i15, AbstractC3298c1 abstractC3298c12, int i16, AbstractC3298c1 abstractC3298c13, int i17) {
            super(1);
            this.f16117d = interfaceC3327m0;
            this.f16118e = j14;
            this.f16119f = interfaceC53449i1;
            this.f16120g = f14;
            this.f16121h = f15;
            this.f16122i = interfaceC53449i12;
            this.f16123j = i14;
            this.f16124k = abstractC3298c1;
            this.f16125l = i15;
            this.f16126m = abstractC3298c12;
            this.f16127n = i16;
            this.f16128o = abstractC3298c13;
            this.f16129p = i17;
        }

        /* renamed from: a */
        public final void m11434a(@NotNull AbstractC3298c1.a aVar) {
            int iMo6757S0 = this.f16117d.mo6757S0(C3002u0.f17486h);
            int iM12066g = C3002u0.m12066g(this.f16118e, iMo6757S0, this.f16119f.getValue(), this.f16117d.getLayoutDirection(), this.f16120g, this.f16121h);
            int iM12067h = C3002u0.m12067h(this.f16118e, iMo6757S0, this.f16119f.getValue(), this.f16122i.getValue(), this.f16123j, this.f16117d.mo6757S0(C3002u0.f17487i), this.f16121h);
            AbstractC3298c1.a.m14006m(aVar, this.f16124k, iM12066g, iM12067h + this.f16125l, 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(aVar, this.f16126m, iM12066g, iM12067h + this.f16127n, 0.0f, 4, null);
            AbstractC3298c1 abstractC3298c1 = this.f16128o;
            if (abstractC3298c1 != null) {
                AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, iM12066g, iM12067h + this.f16127n + this.f16126m.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + this.f16129p, 0.0f, 4, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11434a(aVar);
            return Unit.f159932a;
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        InterfaceC3318j0 interfaceC3318j0;
        AbstractC3298c1 abstractC3298c1Mo14089Y0;
        int i14;
        int iM134726k;
        InterfaceC3327m0 interfaceC3327m02 = interfaceC3327m0;
        long j15 = j14;
        float fFloatValue = this.f16112a.m240822n().floatValue();
        int size = list.size();
        int i15 = 0;
        while (i15 < size) {
            InterfaceC3318j0 interfaceC3318j02 = list.get(i15);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j02), "InputField")) {
                int size2 = list.size();
                int i16 = 0;
                while (i16 < size2) {
                    InterfaceC3318j0 interfaceC3318j03 = list.get(i16);
                    if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j03), "Surface")) {
                        int size3 = list.size();
                        int i17 = 0;
                        while (true) {
                            if (i17 >= size3) {
                                interfaceC3318j0 = null;
                                break;
                            }
                            interfaceC3318j0 = list.get(i17);
                            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j0), "Content")) {
                                break;
                            }
                            i17++;
                        }
                        InterfaceC3318j0 interfaceC3318j04 = interfaceC3318j0;
                        int iMo7244d = this.f16113b.mo7244d(interfaceC3327m02) + interfaceC3327m02.mo6757S0(C3002u0.m12068i());
                        int iMo6757S0 = interfaceC3327m02.mo6757S0(C3002u0.m12068i());
                        int iM134747i = C42754c.m134747i(j15, interfaceC3318j02.mo14134W0(C42753b.m134726k(j15)));
                        int iM134746h = C42754c.m134746h(j15, interfaceC3318j02.mo14132I0(C42753b.m134727l(j15)));
                        int iM114355d = C38171b.m114355d(C42753b.m134727l(j15) * 0.9f);
                        int iM114355d2 = C38171b.m114355d(C42753b.m134726k(j15) * 0.9f);
                        float fM12065f = C3002u0.m12065f(this.f16114c.getValue(), fFloatValue, this.f16115d.mo12771a());
                        int iM168074c = C53612b.m168074c(iM134747i, iM114355d, fM12065f);
                        int i18 = iMo7244d + iM134746h;
                        int iM168074c2 = C53612b.m168074c(i18, iM114355d2, fM12065f);
                        int iM134727l = C42753b.m134727l(j15);
                        int iM134726k2 = C42753b.m134726k(j15);
                        int iM168074c3 = C53612b.m168074c(iM168074c, iM134727l, fFloatValue);
                        int iM168074c4 = C53612b.m168074c(iM168074c2, iM134726k2, fFloatValue);
                        int iM168074c5 = C53612b.m168074c(iMo7244d, 0, fFloatValue);
                        int iM168074c6 = C53612b.m168074c(0, iMo6757S0, fFloatValue);
                        AbstractC3298c1 abstractC3298c1Mo14089Y02 = interfaceC3318j02.mo14089Y0(C42754c.m134739a(iM168074c3, iM134727l, iM134746h, iM134746h));
                        int i19 = abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                        AbstractC3298c1 abstractC3298c1Mo14089Y03 = interfaceC3318j03.mo14089Y0(C42753b.INSTANCE.m134736c(i19, iM168074c4 - iM168074c5));
                        if (interfaceC3318j04 != null) {
                            if (C42753b.m134722g(j15)) {
                                i14 = 0;
                                iM134726k = C41123b.m123969g(C42753b.m134726k(j15) - (i18 + iMo6757S0), 0);
                            } else {
                                i14 = 0;
                                iM134726k = C42753b.m134726k(j15);
                            }
                            abstractC3298c1Mo14089Y0 = interfaceC3318j04.mo14089Y0(C42754c.m134739a(i19, i19, i14, iM134726k));
                        } else {
                            abstractC3298c1Mo14089Y0 = null;
                        }
                        return InterfaceC3327m0.m14130T0(interfaceC3327m0, i19, iM168074c4, null, new C2868a(interfaceC3327m0, j14, this.f16114c, fFloatValue, fM12065f, this.f16116e, iM168074c4, abstractC3298c1Mo14089Y03, iM168074c5, abstractC3298c1Mo14089Y02, iMo7244d, abstractC3298c1Mo14089Y0, iM168074c6), 4, null);
                    }
                    i16++;
                    interfaceC3327m02 = interfaceC3327m0;
                    j15 = j14;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i15++;
            interfaceC3327m02 = interfaceC3327m0;
            j15 = j14;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
