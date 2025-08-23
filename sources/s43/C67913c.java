package s43;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p43.InterfaceViewOnClickListenerC59475d;

/* compiled from: StepIndicatorViewHolderVM.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0017\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\r\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Ls43/c;", "", "Lp43/d;", "data", "", "stepCount", "firstItemStartPadding", "lastItemEndPadding", "<init>", "(Lp43/d;III)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lp43/d;", "()Lp43/d;", "b", "I", "d", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s43.c */
/* loaded from: classes3.dex */
public class C67913c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceViewOnClickListenerC59475d data;

    /* renamed from: b, reason: from kotlin metadata */
    public final int stepCount;

    /* renamed from: c, reason: from kotlin metadata */
    public final int firstItemStartPadding;

    /* renamed from: d, reason: from kotlin metadata */
    public final int lastItemEndPadding;

    public C67913c(@NotNull InterfaceViewOnClickListenerC59475d data, int i14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.stepCount = i14;
        this.firstItemStartPadding = i15;
        this.lastItemEndPadding = i16;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceViewOnClickListenerC59475d getData() {
        return this.data;
    }

    /* renamed from: b, reason: from getter */
    public final int getFirstItemStartPadding() {
        return this.firstItemStartPadding;
    }

    /* renamed from: c, reason: from getter */
    public final int getLastItemEndPadding() {
        return this.lastItemEndPadding;
    }

    /* renamed from: d, reason: from getter */
    public final int getStepCount() {
        return this.stepCount;
    }
}
