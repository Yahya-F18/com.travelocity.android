package androidx.work.impl;

import android.content.Context;
import androidx.room.AbstractC4758x;
import androidx.room.C4757w;
import androidx.work.InterfaceC4892b;
import androidx.work.impl.WorkDatabase;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p567r8.C63823d;
import p567r8.C63829g;
import p567r8.C63831h;
import p567r8.C63833i;
import p567r8.C63835j;
import p567r8.C63837k;
import p567r8.C63839l;
import p567r8.C63841m;
import p567r8.C63843n;
import p567r8.C63845o;
import p567r8.C63847p;
import p567r8.C63850q0;
import p567r8.C63859v;
import p731x8.InterfaceC81795b;
import p731x8.InterfaceC81799e;
import p731x8.InterfaceC81804j;
import p731x8.InterfaceC81809o;
import p731x8.InterfaceC81812r;
import p731x8.InterfaceC81816v;
import p731x8.InterfaceC81820z;
import p767y7.InterfaceC84912h;
import p802z7.C86901f;

/* compiled from: WorkDatabase.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Landroidx/work/impl/WorkDatabase;", "Landroidx/room/x;", "<init>", "()V", "Lx8/v;", PhoneLaunchActivity.TAG, "()Lx8/v;", "Lx8/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx8/b;", "Lx8/z;", "g", "()Lx8/z;", "Lx8/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lx8/j;", "Lx8/o;", "d", "()Lx8/o;", "Lx8/r;", "e", "()Lx8/r;", "Lx8/e;", "b", "()Lx8/e;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public abstract class WorkDatabase extends AbstractC4758x {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: WorkDatabase.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/work/impl/WorkDatabase$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "queryExecutor", "Landroidx/work/b;", "clock", "", "useTestDatabase", "Landroidx/work/impl/WorkDatabase;", "b", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/work/b;Z)Landroidx/work/impl/WorkDatabase;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.work.impl.WorkDatabase$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static final InterfaceC84912h m23444c(Context context, InterfaceC84912h.b configuration) {
            Intrinsics.checkNotNullParameter(context, "$context");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            InterfaceC84912h.b.a aVarM267144a = InterfaceC84912h.b.INSTANCE.m267144a(context);
            aVarM267144a.m267142d(configuration.name).m267141c(configuration.callback).m267143e(true).m267139a(true);
            return new C86901f().mo22714a(aVarM267144a.m267140b());
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final WorkDatabase m23445b(@NotNull final Context context, @NotNull Executor queryExecutor, @NotNull InterfaceC4892b clock, boolean useTestDatabase) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
            Intrinsics.checkNotNullParameter(clock, "clock");
            return (WorkDatabase) (useTestDatabase ? C4757w.m22799c(context, WorkDatabase.class).m22802c() : C4757w.m22797a(context, WorkDatabase.class, "androidx.work.workdb").m22806g(new InterfaceC84912h.c() { // from class: r8.d0
                @Override // p767y7.InterfaceC84912h.c
                /* renamed from: a */
                public final InterfaceC84912h mo22714a(InterfaceC84912h.b bVar) {
                    return WorkDatabase.Companion.m23444c(context, bVar);
                }
            })).m22807h(queryExecutor).m22800a(new C63823d(clock)).m22801b(C63837k.f254571a).m22801b(new C63859v(context, 2, 3)).m22801b(C63839l.f254572a).m22801b(C63841m.f254573a).m22801b(new C63859v(context, 5, 6)).m22801b(C63843n.f254575a).m22801b(C63845o.f254576a).m22801b(C63847p.f254579a).m22801b(new C63850q0(context)).m22801b(new C63859v(context, 10, 11)).m22801b(C63829g.f254564a).m22801b(C63831h.f254567a).m22801b(C63833i.f254568a).m22801b(C63835j.f254570a).m22804e().m22803d();
        }

        public Companion() {
        }
    }

    @NotNull
    /* renamed from: a */
    public abstract InterfaceC81795b mo23436a();

    @NotNull
    /* renamed from: b */
    public abstract InterfaceC81799e mo23437b();

    @NotNull
    /* renamed from: c */
    public abstract InterfaceC81804j mo23438c();

    @NotNull
    /* renamed from: d */
    public abstract InterfaceC81809o mo23439d();

    @NotNull
    /* renamed from: e */
    public abstract InterfaceC81812r mo23440e();

    @NotNull
    /* renamed from: f */
    public abstract InterfaceC81816v mo23441f();

    @NotNull
    /* renamed from: g */
    public abstract InterfaceC81820z mo23442g();
}
