package s43;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p43.AbstractC59473b;
import vt3.C78332b;

/* compiled from: StepIndicatorItemViewHolderVM.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\n\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\r\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ls43/b;", "Ls43/c;", "Lvt3/b;", "", "stepIndicatorItemClickedSubject", "Lp43/b$a;", "regularStep", "stepCount", "firstItemStartPadding", "lastItemEndPadding", "itemMargin", "<init>", "(Lvt3/b;Lp43/b$a;IIII)V", "e", "Lvt3/b;", PhoneLaunchActivity.TAG, "()Lvt3/b;", "Lp43/b$a;", "getRegularStep", "()Lp43/b$a;", "g", "I", "()I", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s43.b */
/* loaded from: classes3.dex */
public final class C67912b extends C67913c {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C78332b<Integer> stepIndicatorItemClickedSubject;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC59473b.a regularStep;

    /* renamed from: g, reason: from kotlin metadata */
    public final int itemMargin;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C67912b(@NotNull C78332b<Integer> stepIndicatorItemClickedSubject, @NotNull AbstractC59473b.a regularStep, int i14, int i15, int i16, int i17) {
        super(regularStep.getStepIndicatorItemData(), i14, i15, i16);
        Intrinsics.checkNotNullParameter(stepIndicatorItemClickedSubject, "stepIndicatorItemClickedSubject");
        Intrinsics.checkNotNullParameter(regularStep, "regularStep");
        this.stepIndicatorItemClickedSubject = stepIndicatorItemClickedSubject;
        this.regularStep = regularStep;
        this.itemMargin = i17;
    }

    /* renamed from: e, reason: from getter */
    public final int getItemMargin() {
        return this.itemMargin;
    }

    @NotNull
    /* renamed from: f */
    public final C78332b<Integer> m213189f() {
        return this.stepIndicatorItemClickedSubject;
    }
}
