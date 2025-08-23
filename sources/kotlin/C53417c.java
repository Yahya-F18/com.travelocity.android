package kotlin;

import androidx.compose.runtime.C3056i;
import androidx.compose.runtime.SlotWriter;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlotTable.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0005R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Ln0/c;", "", "", "loc", "<init>", "(I)V", "Landroidx/compose/runtime/i;", "slots", "d", "(Landroidx/compose/runtime/i;)I", "Landroidx/compose/runtime/j;", "writer", "e", "(Landroidx/compose/runtime/j;)I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "location", "", "b", "()Z", "valid", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.c */
/* loaded from: classes.dex */
public final class C53417c {

    /* renamed from: a, reason: from kotlin metadata */
    public int location;

    public C53417c(int i14) {
        this.location = i14;
    }

    /* renamed from: a, reason: from getter */
    public final int getLocation() {
        return this.location;
    }

    /* renamed from: b */
    public final boolean m167374b() {
        return this.location != Integer.MIN_VALUE;
    }

    /* renamed from: c */
    public final void m167375c(int i14) {
        this.location = i14;
    }

    /* renamed from: d */
    public final int m167376d(@NotNull C3056i slots) {
        return slots.m12621j(this);
    }

    /* renamed from: e */
    public final int m167377e(@NotNull SlotWriter writer) {
        return writer.m12670F(this);
    }

    @NotNull
    public String toString() {
        return super.toString() + "{ location = " + this.location + " }";
    }
}
