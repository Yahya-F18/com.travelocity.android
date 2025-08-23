package p401l7;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43192u;

/* compiled from: LoadStates.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c¨\u0006 "}, m122960d2 = {"Ll7/v;", "", "Ll7/u;", "refresh", "prepend", "append", "<init>", "(Ll7/u;Ll7/u;Ll7/u;)V", "Ll7/w;", "loadType", "newState", "g", "(Ll7/w;Ll7/u;)Ll7/v;", "b", "(Ll7/u;Ll7/u;Ll7/u;)Ll7/v;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/u;", PhoneLaunchActivity.TAG, "()Ll7/u;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.v, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class LoadStates {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    @NotNull
    public static final LoadStates f172655e;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC43192u refresh;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC43192u prepend;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC43192u append;

    /* compiled from: LoadStates.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ll7/v$a;", "", "<init>", "()V", "Ll7/v;", "IDLE", "Ll7/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll7/v;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.v$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LoadStates m136348a() {
            return LoadStates.f172655e;
        }

        public Companion() {
        }
    }

    /* compiled from: LoadStates.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.v$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f172659a;

        static {
            int[] iArr = new int[EnumC43196w.values().length];
            try {
                iArr[EnumC43196w.APPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC43196w.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC43196w.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f172659a = iArr;
        }
    }

    static {
        AbstractC43192u.NotLoading.Companion companion = AbstractC43192u.NotLoading.INSTANCE;
        f172655e = new LoadStates(companion.m136337b(), companion.m136337b(), companion.m136337b());
    }

    public LoadStates(@NotNull AbstractC43192u refresh, @NotNull AbstractC43192u prepend, @NotNull AbstractC43192u append) {
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(prepend, "prepend");
        Intrinsics.checkNotNullParameter(append, "append");
        this.refresh = refresh;
        this.prepend = prepend;
        this.append = append;
    }

    /* renamed from: c */
    public static /* synthetic */ LoadStates m136342c(LoadStates loadStates, AbstractC43192u abstractC43192u, AbstractC43192u abstractC43192u2, AbstractC43192u abstractC43192u3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC43192u = loadStates.refresh;
        }
        if ((i14 & 2) != 0) {
            abstractC43192u2 = loadStates.prepend;
        }
        if ((i14 & 4) != 0) {
            abstractC43192u3 = loadStates.append;
        }
        return loadStates.m136343b(abstractC43192u, abstractC43192u2, abstractC43192u3);
    }

    @NotNull
    /* renamed from: b */
    public final LoadStates m136343b(@NotNull AbstractC43192u refresh, @NotNull AbstractC43192u prepend, @NotNull AbstractC43192u append) {
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(prepend, "prepend");
        Intrinsics.checkNotNullParameter(append, "append");
        return new LoadStates(refresh, prepend, append);
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final AbstractC43192u getAppend() {
        return this.append;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final AbstractC43192u getPrepend() {
        return this.prepend;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadStates)) {
            return false;
        }
        LoadStates loadStates = (LoadStates) other;
        return Intrinsics.m123810e(this.refresh, loadStates.refresh) && Intrinsics.m123810e(this.prepend, loadStates.prepend) && Intrinsics.m123810e(this.append, loadStates.append);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final AbstractC43192u getRefresh() {
        return this.refresh;
    }

    @NotNull
    /* renamed from: g */
    public final LoadStates m136347g(@NotNull EnumC43196w loadType, @NotNull AbstractC43192u newState) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(newState, "newState");
        int i14 = b.f172659a[loadType.ordinal()];
        if (i14 == 1) {
            return m136342c(this, null, null, newState, 3, null);
        }
        if (i14 == 2) {
            return m136342c(this, null, newState, null, 5, null);
        }
        if (i14 == 3) {
            return m136342c(this, newState, null, null, 6, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    public int hashCode() {
        return (((this.refresh.hashCode() * 31) + this.prepend.hashCode()) * 31) + this.append.hashCode();
    }

    @NotNull
    public String toString() {
        return "LoadStates(refresh=" + this.refresh + ", prepend=" + this.prepend + ", append=" + this.append + ')';
    }
}
