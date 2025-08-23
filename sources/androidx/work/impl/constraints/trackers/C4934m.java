package androidx.work.impl.constraints.trackers;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p011a9.InterfaceC0345b;
import p635u8.NetworkState;

/* compiled from: Trackers.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001BS\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0016\u0010\u0012R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0017\u0010\u0012¨\u0006\u0018"}, m122960d2 = {"Landroidx/work/impl/constraints/trackers/m;", "", "Landroid/content/Context;", "context", "La9/b;", "taskExecutor", "Landroidx/work/impl/constraints/trackers/g;", "", "batteryChargingTracker", "Landroidx/work/impl/constraints/trackers/c;", "batteryNotLowTracker", "Lu8/c;", "networkStateTracker", "storageNotLowTracker", "<init>", "(Landroid/content/Context;La9/b;Landroidx/work/impl/constraints/trackers/g;Landroidx/work/impl/constraints/trackers/c;Landroidx/work/impl/constraints/trackers/g;Landroidx/work/impl/constraints/trackers/g;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/work/impl/constraints/trackers/g;", "()Landroidx/work/impl/constraints/trackers/g;", "b", "Landroidx/work/impl/constraints/trackers/c;", "()Landroidx/work/impl/constraints/trackers/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.work.impl.constraints.trackers.m */
/* loaded from: classes12.dex */
public final class C4934m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4928g<Boolean> batteryChargingTracker;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C4924c batteryNotLowTracker;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4928g<NetworkState> networkStateTracker;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4928g<Boolean> storageNotLowTracker;

    @JvmOverloads
    public C4934m(@NotNull Context context, @NotNull InterfaceC0345b taskExecutor, @NotNull AbstractC4928g<Boolean> batteryChargingTracker, @NotNull C4924c batteryNotLowTracker, @NotNull AbstractC4928g<NetworkState> networkStateTracker, @NotNull AbstractC4928g<Boolean> storageNotLowTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Intrinsics.checkNotNullParameter(batteryChargingTracker, "batteryChargingTracker");
        Intrinsics.checkNotNullParameter(batteryNotLowTracker, "batteryNotLowTracker");
        Intrinsics.checkNotNullParameter(networkStateTracker, "networkStateTracker");
        Intrinsics.checkNotNullParameter(storageNotLowTracker, "storageNotLowTracker");
        this.batteryChargingTracker = batteryChargingTracker;
        this.batteryNotLowTracker = batteryNotLowTracker;
        this.networkStateTracker = networkStateTracker;
        this.storageNotLowTracker = storageNotLowTracker;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC4928g<Boolean> m23541a() {
        return this.batteryChargingTracker;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C4924c getBatteryNotLowTracker() {
        return this.batteryNotLowTracker;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC4928g<NetworkState> m23543c() {
        return this.networkStateTracker;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC4928g<Boolean> m23544d() {
        return this.storageNotLowTracker;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ C4934m(android.content.Context r8, p011a9.InterfaceC0345b r9, androidx.work.impl.constraints.trackers.AbstractC4928g r10, androidx.work.impl.constraints.trackers.C4924c r11, androidx.work.impl.constraints.trackers.AbstractC4928g r12, androidx.work.impl.constraints.trackers.AbstractC4928g r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r7 = this;
            r0 = r14 & 4
            java.lang.String r1 = "context.applicationContext"
            if (r0 == 0) goto L14
            androidx.work.impl.constraints.trackers.a r0 = new androidx.work.impl.constraints.trackers.a
            android.content.Context r3 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            r0.<init>(r3, r9)
            r3 = r0
            goto L15
        L14:
            r3 = r10
        L15:
            r0 = r14 & 8
            if (r0 == 0) goto L27
            androidx.work.impl.constraints.trackers.c r0 = new androidx.work.impl.constraints.trackers.c
            android.content.Context r4 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            r0.<init>(r4, r9)
            r4 = r0
            goto L28
        L27:
            r4 = r11
        L28:
            r0 = r14 & 16
            if (r0 == 0) goto L39
            android.content.Context r0 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            androidx.work.impl.constraints.trackers.g r0 = androidx.work.impl.constraints.trackers.C4931j.m23535a(r0, r9)
            r5 = r0
            goto L3a
        L39:
            r5 = r12
        L3a:
            r0 = r14 & 32
            if (r0 == 0) goto L4f
            androidx.work.impl.constraints.trackers.k r0 = new androidx.work.impl.constraints.trackers.k
            android.content.Context r6 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)
            r0.<init>(r6, r9)
            r6 = r0
            r1 = r8
            r2 = r9
            r0 = r7
            goto L53
        L4f:
            r6 = r13
            r0 = r7
            r1 = r8
            r2 = r9
        L53:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.constraints.trackers.C4934m.<init>(android.content.Context, a9.b, androidx.work.impl.constraints.trackers.g, androidx.work.impl.constraints.trackers.c, androidx.work.impl.constraints.trackers.g, androidx.work.impl.constraints.trackers.g, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
