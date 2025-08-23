package androidx.compose.material.internal;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExposedDropdownMenuPopup.android.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
@SourceDebugExtension
/* loaded from: classes.dex */
public final class ExposedDropdownMenuPopup_androidKt$SimpleStack$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public static final ExposedDropdownMenuPopup_androidKt$SimpleStack$1 f14774a = new ExposedDropdownMenuPopup_androidKt$SimpleStack$1();

    /* compiled from: ExposedDropdownMenuPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$SimpleStack$1$b */
    public static final class C2758b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f14776d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2758b(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f14776d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m10882a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14006m(aVar, this.f14776d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m10882a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: ExposedDropdownMenuPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$SimpleStack$1$c */
    public static final class C2759c extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC3298c1> f14777d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2759c(List<? extends AbstractC3298c1> list) {
            super(1);
            this.f14777d = list;
        }

        /* renamed from: a */
        public final void m10883a(@NotNull AbstractC3298c1.a aVar) {
            int iM123529p = C41063f.m123529p(this.f14777d);
            if (iM123529p < 0) {
                return;
            }
            int i14 = 0;
            while (true) {
                AbstractC3298c1.a aVar2 = aVar;
                AbstractC3298c1.a.m14006m(aVar2, this.f14777d.get(i14), 0, 0, 0.0f, 4, null);
                if (i14 == iM123529p) {
                    return;
                }
                i14++;
                aVar = aVar2;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m10883a(aVar);
            return Unit.f159932a;
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        int i14;
        int i15;
        int size = list.size();
        if (size == 0) {
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, 0, 0, null, C2757a.f14775d, 4, null);
        }
        int i16 = 0;
        if (size == 1) {
            AbstractC3298c1 abstractC3298c1Mo14089Y0 = list.get(0).mo14089Y0(j14);
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new C2758b(abstractC3298c1Mo14089Y0), 4, null);
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        for (int i17 = 0; i17 < size2; i17++) {
            arrayList.add(list.get(i17).mo14089Y0(j14));
        }
        int iM123529p = C41063f.m123529p(arrayList);
        if (iM123529p >= 0) {
            int iMax = 0;
            int iMax2 = 0;
            while (true) {
                AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) arrayList.get(i16);
                iMax = Math.max(iMax, abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
                iMax2 = Math.max(iMax2, abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                if (i16 == iM123529p) {
                    break;
                }
                i16++;
            }
            i14 = iMax;
            i15 = iMax2;
        } else {
            i14 = 0;
            i15 = 0;
        }
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, i14, i15, null, new C2759c(arrayList), 4, null);
    }

    /* compiled from: ExposedDropdownMenuPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt$SimpleStack$1$a */
    public static final class C2757a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public static final C2757a f14775d = new C2757a();

        public C2757a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m10881a(aVar);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m10881a(@NotNull AbstractC3298c1.a aVar) {
        }
    }
}
