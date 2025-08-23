package androidx.compose.foundation.gestures;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C76914j;
import kotlin.CubicBezierEasing;
import kotlin.InterfaceC53478p;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: BringIntoViewSpec.android.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\"&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0002\u0010\u0004\" \u0010\f\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u000b\u0010\u0006\u001a\u0004\b\b\u0010\n¨\u0006\r"}, m122960d2 = {"Ln0/u1;", "Landroidx/compose/foundation/gestures/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "()Ln0/u1;", "getLocalBringIntoViewSpec$annotations", "()V", "LocalBringIntoViewSpec", "b", "Landroidx/compose/foundation/gestures/h;", "()Landroidx/compose/foundation/gestures/h;", "getPivotBringIntoViewSpec$annotations", "PivotBringIntoViewSpec", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.i */
/* loaded from: classes.dex */
public final class C1917i {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<InterfaceC1915h> f9324a = C53482q.m167589e(a.f9326d);

    /* renamed from: b */
    @NotNull
    public static final InterfaceC1915h f9325b = new b();

    /* compiled from: BringIntoViewSpec.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/p;", "Landroidx/compose/foundation/gestures/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/p;)Landroidx/compose/foundation/gestures/h;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.i$a */
    public static final class a extends Lambda implements Function1<InterfaceC53478p, InterfaceC1915h> {

        /* renamed from: d */
        public static final a f9326d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1915h invoke(@NotNull InterfaceC53478p interfaceC53478p) {
            return !((Context) interfaceC53478p.mo167573i(AndroidCompositionLocals_androidKt.m14820g())).getPackageManager().hasSystemFeature("android.software.leanback") ? InterfaceC1915h.INSTANCE.m6886b() : C1917i.m6889b();
        }
    }

    /* compiled from: BringIntoViewSpec.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0006\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"androidx/compose/foundation/gestures/i$b", "Landroidx/compose/foundation/gestures/h;", "", "offset", "size", "containerSize", "b", "(FFF)F", "F", "getParentFraction", "()F", "parentFraction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getChildFraction", "childFraction", "Lv/i;", "d", "Lv/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv/i;", "scrollAnimationSpec", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.i$b */
    public static final class b implements InterfaceC1915h {

        /* renamed from: c, reason: from kotlin metadata */
        public final float childFraction;

        /* renamed from: b, reason: from kotlin metadata */
        public final float parentFraction = 0.3f;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC76910i<Float> scrollAnimationSpec = C76914j.m240974n(TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, 0, new CubicBezierEasing(0.25f, 0.1f, 0.25f, 1.0f), 2, null);

        @Override // androidx.compose.foundation.gestures.InterfaceC1915h
        @NotNull
        /* renamed from: a */
        public InterfaceC76910i<Float> mo6883a() {
            return this.scrollAnimationSpec;
        }

        @Override // androidx.compose.foundation.gestures.InterfaceC1915h
        /* renamed from: b */
        public float mo6884b(float offset, float size, float containerSize) {
            float fAbs = Math.abs((size + offset) - offset);
            boolean z14 = fAbs <= containerSize;
            float f14 = (this.parentFraction * containerSize) - (this.childFraction * fAbs);
            float f15 = containerSize - f14;
            if (z14 && f15 < fAbs) {
                f14 = containerSize - fAbs;
            }
            return offset - f14;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC53500u1<InterfaceC1915h> m6888a() {
        return f9324a;
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC1915h m6889b() {
        return f9325b;
    }
}
