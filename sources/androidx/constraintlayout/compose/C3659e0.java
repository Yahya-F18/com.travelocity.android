package androidx.constraintlayout.compose;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;

/* compiled from: ConstraintSetParser.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Landroidx/constraintlayout/compose/e0;", "Landroidx/constraintlayout/compose/d0;", "", "start", "incrementBy", "<init>", "(FF)V", "value", "()F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "b", "current", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "stop", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.e0 */
/* loaded from: classes.dex */
public final class C3659e0 implements InterfaceC3657d0 {

    /* renamed from: a, reason: from kotlin metadata */
    public float incrementBy;

    /* renamed from: b, reason: from kotlin metadata */
    public float current;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean stop;

    public C3659e0(float f14, float f15) {
        this.incrementBy = f15;
        this.current = f14;
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3657d0
    public float value() {
        if (!this.stop) {
            this.current += this.incrementBy;
        }
        return this.current;
    }
}
