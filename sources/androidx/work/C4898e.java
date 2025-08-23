package androidx.work;

import android.annotation.SuppressLint;
import android.net.Uri;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Constraints.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00192\u00020\u0001:\u0003#')B1\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tB;\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u000bB_\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\b\u0010\u0012B\u0011\b\u0017\u0012\u0006\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u0016J\u001a\u0010\u001b\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0097\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b)\u0010(R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b%\u0010(R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010(R\u001a\u0010\r\u001a\u00020\f8GX\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010*\u001a\u0004\b'\u0010+R\u001a\u0010\u000e\u001a\u00020\f8GX\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010*\u001a\u0004\b#\u0010+R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8GX\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010,\u001a\u0004\b)\u0010-¨\u0006."}, m122960d2 = {"Landroidx/work/e;", "", "Landroidx/work/w;", "requiredNetworkType", "", "requiresCharging", "requiresBatteryNotLow", "requiresStorageNotLow", "<init>", "(Landroidx/work/w;ZZZ)V", "requiresDeviceIdle", "(Landroidx/work/w;ZZZZ)V", "", "contentTriggerUpdateDelayMillis", "contentTriggerMaxDelayMillis", "", "Landroidx/work/e$c;", "contentUriTriggers", "(Landroidx/work/w;ZZZZJJLjava/util/Set;)V", "other", "(Landroidx/work/e;)V", "g", "()Z", "h", PhoneLaunchActivity.TAG, "i", "e", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/work/w;", "d", "()Landroidx/work/w;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "()J", "Ljava/util/Set;", "()Ljava/util/Set;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.work.e */
/* loaded from: classes12.dex */
public final class C4898e {

    /* renamed from: j */
    @JvmField
    @NotNull
    public static final C4898e f26840j = new C4898e(null, false, false, false, 15, null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC4958w requiredNetworkType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean requiresCharging;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean requiresDeviceIdle;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean requiresBatteryNotLow;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean requiresStorageNotLow;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final long contentTriggerUpdateDelayMillis;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final long contentTriggerMaxDelayMillis;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Set<c> contentUriTriggers;

    /* compiled from: Constraints.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0016\u0010\f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Landroidx/work/e$a;", "", "<init>", "()V", "Landroidx/work/w;", "networkType", "b", "(Landroidx/work/w;)Landroidx/work/e$a;", "", "requiresBatteryNotLow", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)Landroidx/work/e$a;", "requiresStorageNotLow", "d", "Landroidx/work/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/work/e;", "Z", "requiresCharging", "requiresDeviceIdle", "Landroidx/work/w;", "requiredNetworkType", "e", "", PhoneLaunchActivity.TAG, "J", "triggerContentUpdateDelay", "g", "triggerContentMaxDelay", "", "Landroidx/work/e$c;", "h", "Ljava/util/Set;", "contentUriTriggers", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.work.e$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public boolean requiresCharging;

        /* renamed from: b, reason: from kotlin metadata */
        public boolean requiresDeviceIdle;

        /* renamed from: d, reason: from kotlin metadata */
        public boolean requiresBatteryNotLow;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean requiresStorageNotLow;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public EnumC4958w requiredNetworkType = EnumC4958w.NOT_REQUIRED;

        /* renamed from: f, reason: from kotlin metadata */
        public long triggerContentUpdateDelay = -1;

        /* renamed from: g, reason: from kotlin metadata */
        public long triggerContentMaxDelay = -1;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public Set<c> contentUriTriggers = new LinkedHashSet();

        @NotNull
        /* renamed from: a */
        public final C4898e m23377a() {
            Set setV1 = CollectionsKt.m123362v1(this.contentUriTriggers);
            long j14 = this.triggerContentUpdateDelay;
            long j15 = this.triggerContentMaxDelay;
            return new C4898e(this.requiredNetworkType, this.requiresCharging, this.requiresDeviceIdle, this.requiresBatteryNotLow, this.requiresStorageNotLow, j14, j15, setV1);
        }

        @NotNull
        /* renamed from: b */
        public final a m23378b(@NotNull EnumC4958w networkType) {
            Intrinsics.checkNotNullParameter(networkType, "networkType");
            this.requiredNetworkType = networkType;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m23379c(boolean requiresBatteryNotLow) {
            this.requiresBatteryNotLow = requiresBatteryNotLow;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m23380d(boolean requiresStorageNotLow) {
            this.requiresStorageNotLow = requiresStorageNotLow;
            return this;
        }
    }

    /* compiled from: Constraints.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/work/e$c;", "", "Landroid/net/Uri;", "uri", "", "isTriggeredForDescendants", "<init>", "(Landroid/net/Uri;Z)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/net/Uri;", "()Landroid/net/Uri;", "b", "Z", "()Z", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.work.e$c */
    public static final class c {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Uri uri;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isTriggeredForDescendants;

        public c(@NotNull Uri uri, boolean z14) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
            this.isTriggeredForDescendants = z14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsTriggeredForDescendants() {
            return this.isTriggeredForDescendants;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.m123810e(c.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.m123813h(other, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            c cVar = (c) other;
            return Intrinsics.m123810e(this.uri, cVar.uri) && this.isTriggeredForDescendants == cVar.isTriggeredForDescendants;
        }

        public int hashCode() {
            return (this.uri.hashCode() * 31) + Boolean.hashCode(this.isTriggeredForDescendants);
        }
    }

    public /* synthetic */ C4898e(EnumC4958w enumC4958w, boolean z14, boolean z15, boolean z16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? EnumC4958w.NOT_REQUIRED : enumC4958w, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? false : z15, (i14 & 8) != 0 ? false : z16);
    }

    /* renamed from: a, reason: from getter */
    public final long getContentTriggerMaxDelayMillis() {
        return this.contentTriggerMaxDelayMillis;
    }

    /* renamed from: b, reason: from getter */
    public final long getContentTriggerUpdateDelayMillis() {
        return this.contentTriggerUpdateDelayMillis;
    }

    @NotNull
    /* renamed from: c */
    public final Set<c> m23370c() {
        return this.contentUriTriggers;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC4958w getRequiredNetworkType() {
        return this.requiredNetworkType;
    }

    /* renamed from: e */
    public final boolean m23372e() {
        return !this.contentUriTriggers.isEmpty();
    }

    @SuppressLint({"NewApi"})
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.m123810e(C4898e.class, other.getClass())) {
            return false;
        }
        C4898e c4898e = (C4898e) other;
        if (this.requiresCharging == c4898e.requiresCharging && this.requiresDeviceIdle == c4898e.requiresDeviceIdle && this.requiresBatteryNotLow == c4898e.requiresBatteryNotLow && this.requiresStorageNotLow == c4898e.requiresStorageNotLow && this.contentTriggerUpdateDelayMillis == c4898e.contentTriggerUpdateDelayMillis && this.contentTriggerMaxDelayMillis == c4898e.contentTriggerMaxDelayMillis && this.requiredNetworkType == c4898e.requiredNetworkType) {
            return Intrinsics.m123810e(this.contentUriTriggers, c4898e.contentUriTriggers);
        }
        return false;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getRequiresBatteryNotLow() {
        return this.requiresBatteryNotLow;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getRequiresCharging() {
        return this.requiresCharging;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getRequiresDeviceIdle() {
        return this.requiresDeviceIdle;
    }

    @SuppressLint({"NewApi"})
    public int hashCode() {
        int iHashCode = ((((((((this.requiredNetworkType.hashCode() * 31) + (this.requiresCharging ? 1 : 0)) * 31) + (this.requiresDeviceIdle ? 1 : 0)) * 31) + (this.requiresBatteryNotLow ? 1 : 0)) * 31) + (this.requiresStorageNotLow ? 1 : 0)) * 31;
        long j14 = this.contentTriggerUpdateDelayMillis;
        int i14 = (iHashCode + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.contentTriggerMaxDelayMillis;
        return ((i14 + ((int) (j15 ^ (j15 >>> 32)))) * 31) + this.contentUriTriggers.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final boolean getRequiresStorageNotLow() {
        return this.requiresStorageNotLow;
    }

    @SuppressLint({"NewApi"})
    @NotNull
    public String toString() {
        return "Constraints{requiredNetworkType=" + this.requiredNetworkType + ", requiresCharging=" + this.requiresCharging + ", requiresDeviceIdle=" + this.requiresDeviceIdle + ", requiresBatteryNotLow=" + this.requiresBatteryNotLow + ", requiresStorageNotLow=" + this.requiresStorageNotLow + ", contentTriggerUpdateDelayMillis=" + this.contentTriggerUpdateDelayMillis + ", contentTriggerMaxDelayMillis=" + this.contentTriggerMaxDelayMillis + ", contentUriTriggers=" + this.contentUriTriggers + ", }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"NewApi"})
    public C4898e(@NotNull EnumC4958w requiredNetworkType, boolean z14, boolean z15, boolean z16) {
        this(requiredNetworkType, z14, false, z15, z16);
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"NewApi"})
    public C4898e(@NotNull EnumC4958w requiredNetworkType, boolean z14, boolean z15, boolean z16, boolean z17) {
        this(requiredNetworkType, z14, z15, z16, z17, -1L, 0L, null, 192, null);
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
    }

    public /* synthetic */ C4898e(EnumC4958w enumC4958w, boolean z14, boolean z15, boolean z16, boolean z17, long j14, long j15, Set set, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? EnumC4958w.NOT_REQUIRED : enumC4958w, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? false : z15, (i14 & 8) != 0 ? false : z16, (i14 & 16) != 0 ? false : z17, (i14 & 32) != 0 ? -1L : j14, (i14 & 64) != 0 ? -1L : j15, (i14 & 128) != 0 ? C41081x.m123629e() : set);
    }

    public C4898e(@NotNull EnumC4958w requiredNetworkType, boolean z14, boolean z15, boolean z16, boolean z17, long j14, long j15, @NotNull Set<c> contentUriTriggers) {
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
        Intrinsics.checkNotNullParameter(contentUriTriggers, "contentUriTriggers");
        this.requiredNetworkType = requiredNetworkType;
        this.requiresCharging = z14;
        this.requiresDeviceIdle = z15;
        this.requiresBatteryNotLow = z16;
        this.requiresStorageNotLow = z17;
        this.contentTriggerUpdateDelayMillis = j14;
        this.contentTriggerMaxDelayMillis = j15;
        this.contentUriTriggers = contentUriTriggers;
    }

    @SuppressLint({"NewApi"})
    public C4898e(@NotNull C4898e other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.requiresCharging = other.requiresCharging;
        this.requiresDeviceIdle = other.requiresDeviceIdle;
        this.requiredNetworkType = other.requiredNetworkType;
        this.requiresBatteryNotLow = other.requiresBatteryNotLow;
        this.requiresStorageNotLow = other.requiresStorageNotLow;
        this.contentUriTriggers = other.contentUriTriggers;
        this.contentTriggerUpdateDelayMillis = other.contentTriggerUpdateDelayMillis;
        this.contentTriggerMaxDelayMillis = other.contentTriggerMaxDelayMillis;
    }
}
