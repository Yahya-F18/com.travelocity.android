package uz2;

import bk0.ViewMetadata;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: QueryConfig.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB;\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u000f\u0010\u001bR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Luz2/j;", "", "Lvz2/e;", "batching", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "allowPartialSuccess", "enableAutoPersistedQueries", "Lbk0/d;", "viewMetadata", "<init>", "(Lvz2/e;Lwz2/a;Luz2/f;ZZLbk0/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvz2/e;", "b", "()Lvz2/e;", "Lwz2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwz2/a;", "Luz2/f;", "e", "()Luz2/f;", "d", "Z", "()Z", PhoneLaunchActivity.TAG, "Lbk0/d;", "()Lbk0/d;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uz2.j */
/* loaded from: classes2.dex */
public final class C76869j {

    /* renamed from: g */
    public static final int f311946g = ViewMetadata.f35027d;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC78634e batching;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC81214a cacheStrategy;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC76865f fetchStrategy;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean allowPartialSuccess;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean enableAutoPersistedQueries;

    /* renamed from: f, reason: from kotlin metadata */
    public final ViewMetadata viewMetadata;

    /* compiled from: QueryConfig.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010 R\u0016\u0010\u0014\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010!¨\u0006\""}, m122960d2 = {"Luz2/j$a;", "", "<init>", "()V", "Lvz2/e;", "batching", "b", "(Lvz2/e;)Luz2/j$a;", "Lwz2/a;", "cacheStrategy", "d", "(Lwz2/a;)Luz2/j$a;", "Luz2/f;", "fetchStrategy", PhoneLaunchActivity.TAG, "(Luz2/f;)Luz2/j$a;", "", "allowPartialSuccess", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Luz2/j$a;", "enableAutoPersistedQueries", "e", "Lbk0/d;", "viewMetadata", "g", "(Lbk0/d;)Luz2/j$a;", "Luz2/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Luz2/j;", "Lvz2/e;", "Lwz2/a;", "Luz2/f;", "Z", "Lbk0/d;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uz2.j$a */
    public static final class a {

        /* renamed from: d, reason: from kotlin metadata */
        public boolean allowPartialSuccess;

        /* renamed from: f, reason: from kotlin metadata */
        public ViewMetadata viewMetadata;

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public AbstractC78634e batching = AbstractC78634e.b.f322201b;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public EnumC81214a cacheStrategy = EnumC81214a.f335354d;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public EnumC76865f fetchStrategy = EnumC76865f.f311913e;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean enableAutoPersistedQueries = true;

        @NotNull
        /* renamed from: a */
        public final a m240779a(boolean allowPartialSuccess) {
            this.allowPartialSuccess = allowPartialSuccess;
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final a m240780b(@NotNull AbstractC78634e batching) {
            Intrinsics.checkNotNullParameter(batching, "batching");
            this.batching = batching;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final C76869j m240781c() {
            return new C76869j(this.batching, this.cacheStrategy, this.fetchStrategy, this.allowPartialSuccess, this.enableAutoPersistedQueries, this.viewMetadata, null);
        }

        @NotNull
        /* renamed from: d */
        public final a m240782d(@NotNull EnumC81214a cacheStrategy) {
            Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
            this.cacheStrategy = cacheStrategy;
            return this;
        }

        @NotNull
        /* renamed from: e */
        public final a m240783e(boolean enableAutoPersistedQueries) {
            this.enableAutoPersistedQueries = enableAutoPersistedQueries;
            return this;
        }

        @NotNull
        /* renamed from: f */
        public final a m240784f(@NotNull EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.fetchStrategy = fetchStrategy;
            return this;
        }

        @NotNull
        /* renamed from: g */
        public final a m240785g(ViewMetadata viewMetadata) {
            this.viewMetadata = viewMetadata;
            return this;
        }
    }

    public /* synthetic */ C76869j(AbstractC78634e abstractC78634e, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, boolean z15, ViewMetadata viewMetadata, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC78634e, enumC81214a, enumC76865f, z14, z15, viewMetadata);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAllowPartialSuccess() {
        return this.allowPartialSuccess;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC78634e getBatching() {
        return this.batching;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC81214a getCacheStrategy() {
        return this.cacheStrategy;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getEnableAutoPersistedQueries() {
        return this.enableAutoPersistedQueries;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EnumC76865f getFetchStrategy() {
        return this.fetchStrategy;
    }

    /* renamed from: f, reason: from getter */
    public final ViewMetadata getViewMetadata() {
        return this.viewMetadata;
    }

    public C76869j(AbstractC78634e abstractC78634e, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, boolean z15, ViewMetadata viewMetadata) {
        this.batching = abstractC78634e;
        this.cacheStrategy = enumC81214a;
        this.fetchStrategy = enumC76865f;
        this.allowPartialSuccess = z14;
        this.enableAutoPersistedQueries = z15;
        this.viewMetadata = viewMetadata;
    }
}
