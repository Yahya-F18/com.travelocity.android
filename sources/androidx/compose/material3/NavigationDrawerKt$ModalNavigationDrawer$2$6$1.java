package androidx.compose.material3;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: NavigationDrawer.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
@SourceDebugExtension
/* loaded from: classes.dex */
final class NavigationDrawerKt$ModalNavigationDrawer$2$6$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC53449i1<Boolean> f16066a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC53429e1 f16067b;

    /* renamed from: c */
    public final /* synthetic */ float f16068c;

    /* compiled from: NavigationDrawer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$6$1$a */
    public static final class C2859a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f16069d;

        /* renamed from: e */
        public final /* synthetic */ List<AbstractC3298c1> f16070e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f16071f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53429e1 f16072g;

        /* renamed from: h */
        public final /* synthetic */ float f16073h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2859a(C2984o c2984o, int i14, List<? extends AbstractC3298c1> list, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53429e1 interfaceC53429e1, float f14) {
            super(1);
            this.f16069d = i14;
            this.f16070e = list;
            this.f16071f = interfaceC53449i1;
            this.f16072g = interfaceC53429e1;
            this.f16073h = f14;
        }

        /* renamed from: a */
        public final void m11407a(@NotNull AbstractC3298c1.a aVar) {
            throw null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11407a(aVar);
            return Unit.f159932a;
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        Integer numValueOf;
        long jM134719d = C42753b.m134719d(j14, 0, 0, 0, 0, 10, null);
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            arrayList.add(list.get(i14).mo14089Y0(jM134719d));
        }
        Integer num = null;
        int i15 = 1;
        if (arrayList.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(((AbstractC3298c1) arrayList.get(0)).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
            int iM123529p = C41063f.m123529p(arrayList);
            if (1 <= iM123529p) {
                int i16 = 1;
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((AbstractC3298c1) arrayList.get(i16)).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i16 == iM123529p) {
                        break;
                    }
                    i16++;
                }
            }
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        if (!arrayList.isEmpty()) {
            Integer numValueOf3 = Integer.valueOf(((AbstractC3298c1) arrayList.get(0)).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
            int iM123529p2 = C41063f.m123529p(arrayList);
            if (1 <= iM123529p2) {
                while (true) {
                    Integer numValueOf4 = Integer.valueOf(((AbstractC3298c1) arrayList.get(i15)).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                    if (numValueOf4.compareTo(numValueOf3) > 0) {
                        numValueOf3 = numValueOf4;
                    }
                    if (i15 == iM123529p2) {
                        break;
                    }
                    i15++;
                }
            }
            num = numValueOf3;
        }
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iIntValue, num != null ? num.intValue() : 0, null, new C2859a(null, iIntValue, arrayList, this.f16066a, this.f16067b, this.f16068c), 4, null);
    }
}
