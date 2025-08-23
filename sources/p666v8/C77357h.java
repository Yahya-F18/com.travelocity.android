package p666v8;

import androidx.work.impl.constraints.trackers.AbstractC4928g;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p731x8.C81815u;

/* compiled from: ContraintControllers.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lv8/h;", "Lv8/c;", "", "Landroidx/work/impl/constraints/trackers/g;", "tracker", "<init>", "(Landroidx/work/impl/constraints/trackers/g;)V", "Lx8/u;", "workSpec", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx8/u;)Z", "value", "g", "(Z)Z", "", "b", "I", "()I", "reason", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v8.h */
/* loaded from: classes12.dex */
public final class C77357h extends AbstractC77352c<Boolean> {

    /* renamed from: b, reason: from kotlin metadata */
    public final int reason;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C77357h(@NotNull AbstractC4928g<Boolean> tracker) {
        super(tracker);
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.reason = 9;
    }

    @Override // p666v8.AbstractC77352c
    /* renamed from: b, reason: from getter */
    public int getReason() {
        return this.reason;
    }

    @Override // p666v8.AbstractC77352c
    /* renamed from: c */
    public boolean mo242680c(@NotNull C81815u workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return workSpec.constraints.getRequiresStorageNotLow();
    }

    @Override // p666v8.AbstractC77352c
    /* renamed from: d */
    public /* bridge */ /* synthetic */ boolean mo242681d(Boolean bool) {
        return m242691g(bool.booleanValue());
    }

    /* renamed from: g */
    public boolean m242691g(boolean value) {
        return !value;
    }
}
