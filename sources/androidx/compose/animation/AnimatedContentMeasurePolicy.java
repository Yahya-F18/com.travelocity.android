package androidx.compose.animation;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42770s;
import p396l2.EnumC42771t;

/* compiled from: AnimatedContent.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J)\u0010\u0018\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/animation/AnimatedContentMeasurePolicy;", "Landroidx/compose/ui/layout/k0;", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "rootScope", "<init>", "(Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;)V", "Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_HEIGHT, "e", "(Landroidx/compose/ui/layout/s;Ljava/util/List;I)I", OTUXParamsKeys.OT_UX_WIDTH, "d", "h", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "()Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
final class AnimatedContentMeasurePolicy implements InterfaceC3321k0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AnimatedContentTransitionScopeImpl<?> rootScope;

    /* compiled from: AnimatedContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.animation.AnimatedContentMeasurePolicy$a */
    public static final class C1793a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1[] f8638d;

        /* renamed from: e */
        public final /* synthetic */ AnimatedContentMeasurePolicy f8639e;

        /* renamed from: f */
        public final /* synthetic */ int f8640f;

        /* renamed from: g */
        public final /* synthetic */ int f8641g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1793a(AbstractC3298c1[] abstractC3298c1Arr, AnimatedContentMeasurePolicy animatedContentMeasurePolicy, int i14, int i15) {
            super(1);
            this.f8638d = abstractC3298c1Arr;
            this.f8639e = animatedContentMeasurePolicy;
            this.f8640f = i14;
            this.f8641g = i15;
        }

        /* renamed from: a */
        public final void m6311a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a aVar2;
            AbstractC3298c1[] abstractC3298c1Arr = this.f8638d;
            AnimatedContentMeasurePolicy animatedContentMeasurePolicy = this.f8639e;
            int i14 = this.f8640f;
            int i15 = this.f8641g;
            int length = abstractC3298c1Arr.length;
            int i16 = 0;
            while (i16 < length) {
                AbstractC3298c1 abstractC3298c1 = abstractC3298c1Arr[i16];
                if (abstractC3298c1 != null) {
                    long jMo12797a = animatedContentMeasurePolicy.m6305a().getContentAlignment().mo12797a(C42770s.m134851a(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()), C42770s.m134851a(i14, i15), EnumC42771t.Ltr);
                    aVar2 = aVar;
                    AbstractC3298c1.a.m14004i(aVar2, abstractC3298c1, C42765n.m134810j(jMo12797a), C42765n.m134811k(jMo12797a), 0.0f, 4, null);
                } else {
                    aVar2 = aVar;
                }
                i16++;
                aVar = aVar2;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m6311a(aVar);
            return Unit.f159932a;
        }
    }

    public AnimatedContentMeasurePolicy(@NotNull AnimatedContentTransitionScopeImpl<?> animatedContentTransitionScopeImpl) {
        this.rootScope = animatedContentTransitionScopeImpl;
    }

    @NotNull
    /* renamed from: a */
    public final AnimatedContentTransitionScopeImpl<?> m6305a() {
        return this.rootScope;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0101  */
    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @org.jetbrains.annotations.NotNull
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.p019ui.layout.InterfaceC3324l0 mo6306c(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.layout.InterfaceC3327m0 r21, @org.jetbrains.annotations.NotNull java.util.List<? extends androidx.compose.p019ui.layout.InterfaceC3318j0> r22, long r23) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.AnimatedContentMeasurePolicy.mo6306c(androidx.compose.ui.layout.m0, java.util.List, long):androidx.compose.ui.layout.l0");
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: d */
    public int mo6307d(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        Integer numValueOf;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(list.get(0).mo14132I0(i14));
            int iM123529p = C41063f.m123529p(list);
            int i15 = 1;
            if (1 <= iM123529p) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i15).mo14132I0(i14));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i15 == iM123529p) {
                        break;
                    }
                    i15++;
                }
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: e */
    public int mo6308e(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        Integer numValueOf;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(list.get(0).mo14133R0(i14));
            int iM123529p = C41063f.m123529p(list);
            int i15 = 1;
            if (1 <= iM123529p) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i15).mo14133R0(i14));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i15 == iM123529p) {
                        break;
                    }
                    i15++;
                }
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: f */
    public int mo6309f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        Integer numValueOf;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(list.get(0).mo14136o0(i14));
            int iM123529p = C41063f.m123529p(list);
            int i15 = 1;
            if (1 <= iM123529p) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i15).mo14136o0(i14));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i15 == iM123529p) {
                        break;
                    }
                    i15++;
                }
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: h */
    public int mo6310h(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        Integer numValueOf;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(list.get(0).mo14134W0(i14));
            int iM123529p = C41063f.m123529p(list);
            int i15 = 1;
            if (1 <= iM123529p) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i15).mo14134W0(i14));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i15 == iM123529p) {
                        break;
                    }
                    i15++;
                }
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
