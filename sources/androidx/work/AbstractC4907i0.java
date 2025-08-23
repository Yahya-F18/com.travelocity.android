package androidx.work;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p731x8.C81815u;

/* compiled from: WorkRequest.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0010\b&\u0018\u0000 \u00102\u00020\u0001:\u0002\u000b\u000eB'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Landroidx/work/i0;", "", "Ljava/util/UUID;", "id", "Lx8/u;", "workSpec", "", "", C20314k.a.f69535g, "<init>", "(Ljava/util/UUID;Lx8/u;Ljava/util/Set;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/UUID;", "()Ljava/util/UUID;", "b", "Lx8/u;", "d", "()Lx8/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Set;", "()Ljava/util/Set;", "()Ljava/lang/String;", "stringId", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.work.i0 */
/* loaded from: classes12.dex */
public abstract class AbstractC4907i0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final UUID id;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C81815u workSpec;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Set<String> tags;

    /* compiled from: WorkRequest.kt */
    @Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\b\b&\u0018\u0000*\u0012\b\u0000\u0010\u0001*\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0000*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0019\b\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00028\u00002\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00028\u0001¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00028\u0001H ¢\u0006\u0004\b'\u0010&R\"\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010(\u001a\u0004\b)\u0010*R\"\u00101\u001a\u00020+8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010=\u001a\u0002078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R \u0010B\u001a\b\u0012\u0004\u0012\u00020\u001e0>8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010E\u001a\u00028\u00008 X \u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006F"}, m122960d2 = {"Landroidx/work/i0$a;", "B", "Landroidx/work/i0;", "W", "", "Ljava/lang/Class;", "Landroidx/work/u;", "workerClass", "<init>", "(Ljava/lang/Class;)V", "Ljava/util/UUID;", "id", "k", "(Ljava/util/UUID;)Landroidx/work/i0$a;", "Landroidx/work/a;", "backoffPolicy", "", "backoffDelay", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "i", "(Landroidx/work/a;JLjava/util/concurrent/TimeUnit;)Landroidx/work/i0$a;", "Landroidx/work/e;", "constraints", "j", "(Landroidx/work/e;)Landroidx/work/i0$a;", "Landroidx/work/g;", "inputData", "m", "(Landroidx/work/g;)Landroidx/work/i0$a;", "", "tag", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Landroidx/work/i0$a;", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "l", "(JLjava/util/concurrent/TimeUnit;)Landroidx/work/i0$a;", "b", "()Landroidx/work/i0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Class;", "getWorkerClass$work_runtime_release", "()Ljava/lang/Class;", "", "Z", "d", "()Z", "setBackoffCriteriaSet$work_runtime_release", "(Z)V", "backoffCriteriaSet", "Ljava/util/UUID;", "e", "()Ljava/util/UUID;", "setId$work_runtime_release", "(Ljava/util/UUID;)V", "Lx8/u;", "Lx8/u;", "h", "()Lx8/u;", "setWorkSpec$work_runtime_release", "(Lx8/u;)V", "workSpec", "", "Ljava/util/Set;", PhoneLaunchActivity.TAG, "()Ljava/util/Set;", C20314k.a.f69535g, "g", "()Landroidx/work/i0$a;", "thisObject", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.work.i0$a */
    public static abstract class a<B extends a<B, ?>, W extends AbstractC4907i0> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Class<? extends AbstractC4956u> workerClass;

        /* renamed from: b, reason: from kotlin metadata */
        public boolean backoffCriteriaSet;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public UUID id;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public C81815u workSpec;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final Set<String> tags;

        public a(@NotNull Class<? extends AbstractC4956u> workerClass) {
            Intrinsics.checkNotNullParameter(workerClass, "workerClass");
            this.workerClass = workerClass;
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
            this.id = uuidRandomUUID;
            String string = this.id.toString();
            Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
            String name = workerClass.getName();
            Intrinsics.checkNotNullExpressionValue(name, "workerClass.name");
            this.workSpec = new C81815u(string, name);
            String name2 = workerClass.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "workerClass.name");
            this.tags = C41081x.m123632h(name2);
        }

        @NotNull
        /* renamed from: a */
        public final B m23425a(@NotNull String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.tags.add(tag);
            return (B) mo23329g();
        }

        @NotNull
        /* renamed from: b */
        public final W m23426b() {
            W w14 = (W) mo23328c();
            C4898e c4898e = this.workSpec.constraints;
            boolean z14 = c4898e.m23372e() || c4898e.getRequiresBatteryNotLow() || c4898e.getRequiresCharging() || c4898e.getRequiresDeviceIdle();
            C81815u c81815u = this.workSpec;
            if (c81815u.expedited) {
                if (z14) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (c81815u.initialDelay > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
            m23433k(uuidRandomUUID);
            return w14;
        }

        @NotNull
        /* renamed from: c */
        public abstract W mo23328c();

        /* renamed from: d, reason: from getter */
        public final boolean getBackoffCriteriaSet() {
            return this.backoffCriteriaSet;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final UUID getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: f */
        public final Set<String> m23429f() {
            return this.tags;
        }

        @NotNull
        /* renamed from: g */
        public abstract B mo23329g();

        @NotNull
        /* renamed from: h, reason: from getter */
        public final C81815u getWorkSpec() {
            return this.workSpec;
        }

        @NotNull
        /* renamed from: i */
        public final B m23431i(@NotNull EnumC4890a backoffPolicy, long backoffDelay, @NotNull TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.backoffCriteriaSet = true;
            C81815u c81815u = this.workSpec;
            c81815u.backoffPolicy = backoffPolicy;
            c81815u.m259150n(timeUnit.toMillis(backoffDelay));
            return (B) mo23329g();
        }

        @NotNull
        /* renamed from: j */
        public final B m23432j(@NotNull C4898e constraints) {
            Intrinsics.checkNotNullParameter(constraints, "constraints");
            this.workSpec.constraints = constraints;
            return (B) mo23329g();
        }

        @NotNull
        /* renamed from: k */
        public final B m23433k(@NotNull UUID id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
            String string = id4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
            this.workSpec = new C81815u(string, this.workSpec);
            return (B) mo23329g();
        }

        @NotNull
        /* renamed from: l */
        public B m23434l(long duration, @NotNull TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.workSpec.initialDelay = timeUnit.toMillis(duration);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.workSpec.initialDelay) {
                return (B) mo23329g();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        @NotNull
        /* renamed from: m */
        public final B m23435m(@NotNull C4902g inputData) {
            Intrinsics.checkNotNullParameter(inputData, "inputData");
            this.workSpec.input = inputData;
            return (B) mo23329g();
        }
    }

    public AbstractC4907i0(@NotNull UUID id4, @NotNull C81815u workSpec, @NotNull Set<String> tags) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.id = id4;
        this.workSpec = workSpec;
        this.tags = tags;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public UUID getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: b */
    public final String m23422b() {
        String string = getId().toString();
        Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
        return string;
    }

    @NotNull
    /* renamed from: c */
    public final Set<String> m23423c() {
        return this.tags;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final C81815u getWorkSpec() {
        return this.workSpec;
    }
}
