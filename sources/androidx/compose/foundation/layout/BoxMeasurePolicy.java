package androidx.compose.foundation.layout;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;

/* compiled from: Box.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\u000f\u001a\u00020\u000e*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/foundation/layout/BoxMeasurePolicy;", "Landroidx/compose/ui/layout/k0;", "Landroidx/compose/ui/c;", "alignment", "", "propagateMinConstraints", "<init>", "(Landroidx/compose/ui/c;Z)V", "Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/c;", "b", "Z", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
final /* data */ class BoxMeasurePolicy implements InterfaceC3321k0 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC3070c alignment;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean propagateMinConstraints;

    /* compiled from: Box.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.BoxMeasurePolicy$b */
    public static final class C1971b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f9928d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3318j0 f9929e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3327m0 f9930f;

        /* renamed from: g */
        public final /* synthetic */ int f9931g;

        /* renamed from: h */
        public final /* synthetic */ int f9932h;

        /* renamed from: i */
        public final /* synthetic */ BoxMeasurePolicy f9933i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1971b(AbstractC3298c1 abstractC3298c1, InterfaceC3318j0 interfaceC3318j0, InterfaceC3327m0 interfaceC3327m0, int i14, int i15, BoxMeasurePolicy boxMeasurePolicy) {
            super(1);
            this.f9928d = abstractC3298c1;
            this.f9929e = interfaceC3318j0;
            this.f9930f = interfaceC3327m0;
            this.f9931g = i14;
            this.f9932h = i15;
            this.f9933i = boxMeasurePolicy;
        }

        /* renamed from: a */
        public final void m7213a(@NotNull AbstractC3298c1.a aVar) {
            BoxKt.m7208i(aVar, this.f9928d, this.f9929e, this.f9930f.getLayoutDirection(), this.f9931g, this.f9932h, this.f9933i.alignment);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7213a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: Box.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.BoxMeasurePolicy$c */
    public static final class C1972c extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1[] f9934d;

        /* renamed from: e */
        public final /* synthetic */ List<InterfaceC3318j0> f9935e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3327m0 f9936f;

        /* renamed from: g */
        public final /* synthetic */ Ref.IntRef f9937g;

        /* renamed from: h */
        public final /* synthetic */ Ref.IntRef f9938h;

        /* renamed from: i */
        public final /* synthetic */ BoxMeasurePolicy f9939i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1972c(AbstractC3298c1[] abstractC3298c1Arr, List<? extends InterfaceC3318j0> list, InterfaceC3327m0 interfaceC3327m0, Ref.IntRef intRef, Ref.IntRef intRef2, BoxMeasurePolicy boxMeasurePolicy) {
            super(1);
            this.f9934d = abstractC3298c1Arr;
            this.f9935e = list;
            this.f9936f = interfaceC3327m0;
            this.f9937g = intRef;
            this.f9938h = intRef2;
            this.f9939i = boxMeasurePolicy;
        }

        /* renamed from: a */
        public final void m7214a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1[] abstractC3298c1Arr = this.f9934d;
            List<InterfaceC3318j0> list = this.f9935e;
            InterfaceC3327m0 interfaceC3327m0 = this.f9936f;
            Ref.IntRef intRef = this.f9937g;
            Ref.IntRef intRef2 = this.f9938h;
            BoxMeasurePolicy boxMeasurePolicy = this.f9939i;
            int length = abstractC3298c1Arr.length;
            int i14 = 0;
            int i15 = 0;
            while (i14 < length) {
                AbstractC3298c1 abstractC3298c1 = abstractC3298c1Arr[i14];
                Intrinsics.m123813h(abstractC3298c1, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                BoxKt.m7208i(aVar, abstractC3298c1, list.get(i15), interfaceC3327m0.getLayoutDirection(), intRef.f160326d, intRef2.f160326d, boxMeasurePolicy.alignment);
                i14++;
                i15++;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7214a(aVar);
            return Unit.f159932a;
        }
    }

    public BoxMeasurePolicy(@NotNull InterfaceC3070c interfaceC3070c, boolean z14) {
        this.alignment = interfaceC3070c;
        this.propagateMinConstraints = z14;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        long j15;
        int iM134729n;
        int iM134728m;
        AbstractC3298c1 abstractC3298c1Mo14089Y0;
        if (list.isEmpty()) {
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42753b.m134729n(j14), C42753b.m134728m(j14), null, C1970a.f9927d, 4, null);
        }
        if (this.propagateMinConstraints) {
            j15 = j14;
        } else {
            j15 = j14;
            j14 = C42753b.m134719d(j15, 0, 0, 0, 0, 10, null);
        }
        if (list.size() == 1) {
            InterfaceC3318j0 interfaceC3318j0 = list.get(0);
            if (BoxKt.m7206g(interfaceC3318j0)) {
                iM134729n = C42753b.m134729n(j15);
                iM134728m = C42753b.m134728m(j15);
                abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.INSTANCE.m134736c(C42753b.m134729n(j15), C42753b.m134728m(j15)));
            } else {
                abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
                iM134729n = Math.max(C42753b.m134729n(j15), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
                iM134728m = Math.max(C42753b.m134728m(j15), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
            }
            int i14 = iM134729n;
            int i15 = iM134728m;
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, i14, i15, null, new C1971b(abstractC3298c1Mo14089Y0, interfaceC3318j0, interfaceC3327m0, i14, i15, this), 4, null);
        }
        AbstractC3298c1[] abstractC3298c1Arr = new AbstractC3298c1[list.size()];
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.f160326d = C42753b.m134729n(j15);
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.f160326d = C42753b.m134728m(j15);
        int size = list.size();
        boolean z14 = false;
        for (int i16 = 0; i16 < size; i16++) {
            InterfaceC3318j0 interfaceC3318j02 = list.get(i16);
            if (BoxKt.m7206g(interfaceC3318j02)) {
                z14 = true;
            } else {
                AbstractC3298c1 abstractC3298c1Mo14089Y02 = interfaceC3318j02.mo14089Y0(j14);
                abstractC3298c1Arr[i16] = abstractC3298c1Mo14089Y02;
                intRef.f160326d = Math.max(intRef.f160326d, abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
                intRef2.f160326d = Math.max(intRef2.f160326d, abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
            }
        }
        if (z14) {
            int i17 = intRef.f160326d;
            int i18 = i17 != Integer.MAX_VALUE ? i17 : 0;
            int i19 = intRef2.f160326d;
            long jM134739a = C42754c.m134739a(i18, i17, i19 != Integer.MAX_VALUE ? i19 : 0, i19);
            int size2 = list.size();
            for (int i24 = 0; i24 < size2; i24++) {
                InterfaceC3318j0 interfaceC3318j03 = list.get(i24);
                if (BoxKt.m7206g(interfaceC3318j03)) {
                    abstractC3298c1Arr[i24] = interfaceC3318j03.mo14089Y0(jM134739a);
                }
            }
        }
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, intRef.f160326d, intRef2.f160326d, null, new C1972c(abstractC3298c1Arr, list, interfaceC3327m0, intRef, intRef2, this), 4, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoxMeasurePolicy)) {
            return false;
        }
        BoxMeasurePolicy boxMeasurePolicy = (BoxMeasurePolicy) other;
        return Intrinsics.m123810e(this.alignment, boxMeasurePolicy.alignment) && this.propagateMinConstraints == boxMeasurePolicy.propagateMinConstraints;
    }

    public int hashCode() {
        return (this.alignment.hashCode() * 31) + Boolean.hashCode(this.propagateMinConstraints);
    }

    @NotNull
    public String toString() {
        return "BoxMeasurePolicy(alignment=" + this.alignment + ", propagateMinConstraints=" + this.propagateMinConstraints + ')';
    }

    /* compiled from: Box.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.BoxMeasurePolicy$a */
    public static final class C1970a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public static final C1970a f9927d = new C1970a();

        public C1970a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7212a(aVar);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m7212a(@NotNull AbstractC3298c1.a aVar) {
        }
    }
}
