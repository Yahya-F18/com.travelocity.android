package p567r8;

import androidx.room.AbstractC4758x;
import androidx.work.InterfaceC4892b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p767y7.InterfaceC84911g;

/* compiled from: WorkDatabase.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lr8/d;", "Landroidx/room/x$b;", "Landroidx/work/b;", "clock", "<init>", "(Landroidx/work/b;)V", "Ly7/g;", "db", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ly7/g;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/work/b;", "getClock", "()Landroidx/work/b;", "", "e", "()Ljava/lang/String;", "pruneSQL", "", "d", "()J", "pruneDate", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: r8.d */
/* loaded from: classes12.dex */
public final class C63823d extends AbstractC4758x.b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4892b clock;

    public C63823d(@NotNull InterfaceC4892b clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = clock;
    }

    @Override // androidx.room.AbstractC4758x.b
    /* renamed from: c */
    public void mo22810c(@NotNull InterfaceC84911g db4) {
        Intrinsics.checkNotNullParameter(db4, "db");
        super.mo22810c(db4);
        db4.mo22686o();
        try {
            db4.mo22679R(m198585e());
            db4.mo22683d0();
        } finally {
            db4.mo22685h0();
        }
    }

    /* renamed from: d */
    public final long m198584d() {
        return this.clock.currentTimeMillis() - C63826e0.f254562a;
    }

    /* renamed from: e */
    public final String m198585e() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + m198584d() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }
}
