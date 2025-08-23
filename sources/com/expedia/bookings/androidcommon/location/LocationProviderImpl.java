package com.expedia.bookings.androidcommon.location;

import android.location.Location;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.google.android.gms.location.FusedLocationProviderClient;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.C84107p0;

/* compiled from: LocationProvider.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@¢\u0006\u0004\b\u000f\u0010\rR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/location/LocationProviderImpl;", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "locationClient", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "permissionsCheckSource", "<init>", "(Lcom/google/android/gms/location/FusedLocationProviderClient;Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;)V", "Lkotlin/Result;", "Landroid/location/Location;", "fetchLastLocation-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchLastLocation", "getCurrentLocation-IoAF18A", "getCurrentLocation", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "Law3/e0;", "_lastLocation", "Law3/e0;", "", "initialized", "Z", "Law3/s0;", "getLastLocation", "()Law3/s0;", "lastLocation", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class LocationProviderImpl implements LocationProvider {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Location> _lastLocation;

    @NotNull
    private final CoroutineContext coroutineContext;
    private boolean initialized;
    private final FusedLocationProviderClient locationClient;

    @NotNull
    private final PermissionsCheckSource permissionsCheckSource;

    public LocationProviderImpl(FusedLocationProviderClient fusedLocationProviderClient, @BexDispatcher(BexDispatchers.DEFAULT) @NotNull CoroutineContext coroutineContext, @NotNull PermissionsCheckSource permissionsCheckSource) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "permissionsCheckSource");
        this.locationClient = fusedLocationProviderClient;
        this.coroutineContext = coroutineContext;
        this.permissionsCheckSource = permissionsCheckSource;
        this._lastLocation = C5629u0.m25784a(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.androidcommon.location.LocationProvider
    /* renamed from: fetchLastLocation-IoAF18A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279861fetchLastLocationIoAF18A(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<? extends android.location.Location>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.expedia.bookings.androidcommon.location.LocationProviderImpl$fetchLastLocation$1
            if (r0 == 0) goto L13
            r0 = r5
            com.expedia.bookings.androidcommon.location.LocationProviderImpl$fetchLastLocation$1 r0 = (com.expedia.bookings.androidcommon.location.LocationProviderImpl$fetchLastLocation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.androidcommon.location.LocationProviderImpl$fetchLastLocation$1 r0 = new com.expedia.bookings.androidcommon.location.LocationProviderImpl$fetchLastLocation$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.expedia.bookings.androidcommon.location.LocationProviderImpl r4 = (com.expedia.bookings.androidcommon.location.LocationProviderImpl) r4
            kotlin.ResultKt.m122984b(r5)
            goto Lbd
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.m122984b(r5)
            com.google.android.gms.location.FusedLocationProviderClient r5 = r4.locationClient
            if (r5 != 0) goto L4f
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "FusedLocationProviderClient is null"
            r4.<init>(r5)
            java.lang.Object r4 = kotlin.ResultKt.m122983a(r4)
            java.lang.Object r4 = kotlin.Result.m122974b(r4)
            return r4
        L4f:
            r0.L$0 = r4
            r0.label = r3
            xv3.p r5 = new xv3.p
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.m123666d(r0)
            r5.<init>(r2, r3)
            r5.m264689B()
            com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource r2 = access$getPermissionsCheckSource$p(r4)
            boolean r2 = r2.checkLocationPermission()
            if (r2 == 0) goto L91
            com.google.android.gms.location.FusedLocationProviderClient r2 = access$getLocationClient$p(r4)
            com.google.android.gms.tasks.Task r2 = r2.getLastLocation()
            com.expedia.bookings.androidcommon.location.LocationProviderImpl$fetchLastLocation$2$1 r3 = new com.expedia.bookings.androidcommon.location.LocationProviderImpl$fetchLastLocation$2$1
            r3.<init>()
            com.expedia.bookings.androidcommon.location.LocationProviderImpl$sam$com_google_android_gms_tasks_OnSuccessListener$0 r4 = new com.expedia.bookings.androidcommon.location.LocationProviderImpl$sam$com_google_android_gms_tasks_OnSuccessListener$0
            r4.<init>(r3)
            com.google.android.gms.tasks.Task r4 = r2.addOnSuccessListener(r4)
            com.expedia.bookings.androidcommon.location.LocationProviderImpl$fetchLastLocation$2$2 r2 = new com.expedia.bookings.androidcommon.location.LocationProviderImpl$fetchLastLocation$2$2
            r2.<init>()
            com.google.android.gms.tasks.Task r4 = r4.addOnFailureListener(r2)
            com.expedia.bookings.androidcommon.location.LocationProviderImpl$fetchLastLocation$2$3 r2 = new com.expedia.bookings.androidcommon.location.LocationProviderImpl$fetchLastLocation$2$3
            r2.<init>()
            r4.addOnCanceledListener(r2)
            goto Lad
        L91:
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r2 = "Location permission not granted"
            r4.<init>(r2)
            java.lang.Object r4 = kotlin.ResultKt.m122983a(r4)
            java.lang.Object r4 = kotlin.Result.m122974b(r4)
            kotlin.Result r4 = kotlin.Result.m122973a(r4)
            java.lang.Object r4 = kotlin.Result.m122974b(r4)
            r5.resumeWith(r4)
        Lad:
            java.lang.Object r5 = r5.m264711u()
            java.lang.Object r4 = du3.C23268a.m68194g()
            if (r5 != r4) goto Lba
            kotlin.coroutines.jvm.internal.DebugProbesKt.c(r0)
        Lba:
            if (r5 != r1) goto Lbd
            return r1
        Lbd:
            kotlin.Result r5 = (kotlin.Result) r5
            java.lang.Object r4 = r5.getValue()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.location.LocationProviderImpl.mo279861fetchLastLocationIoAF18A(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.androidcommon.location.LocationProvider
    /* renamed from: getCurrentLocation-IoAF18A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279862getCurrentLocationIoAF18A(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<? extends android.location.Location>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.androidcommon.location.LocationProviderImpl$getCurrentLocation$1
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.androidcommon.location.LocationProviderImpl$getCurrentLocation$1 r0 = (com.expedia.bookings.androidcommon.location.LocationProviderImpl$getCurrentLocation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.androidcommon.location.LocationProviderImpl$getCurrentLocation$1 r0 = new com.expedia.bookings.androidcommon.location.LocationProviderImpl$getCurrentLocation$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            com.expedia.bookings.androidcommon.location.LocationProviderImpl r5 = (com.expedia.bookings.androidcommon.location.LocationProviderImpl) r5
            kotlin.ResultKt.m122984b(r6)
            goto Lc4
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.m122984b(r6)
            com.google.android.gms.location.FusedLocationProviderClient r6 = r5.locationClient
            if (r6 != 0) goto L4f
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "FusedLocationProviderClient is null"
            r5.<init>(r6)
            java.lang.Object r5 = kotlin.ResultKt.m122983a(r5)
            java.lang.Object r5 = kotlin.Result.m122974b(r5)
            return r5
        L4f:
            r0.L$0 = r5
            r0.label = r3
            xv3.p r6 = new xv3.p
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.m123666d(r0)
            r6.<init>(r2, r3)
            r6.m264689B()
            com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource r2 = access$getPermissionsCheckSource$p(r5)
            boolean r2 = r2.checkLocationPermission()
            if (r2 == 0) goto L98
            com.google.android.gms.location.FusedLocationProviderClient r2 = access$getLocationClient$p(r5)
            com.expedia.bookings.androidcommon.location.LocationProviderImpl$getCurrentLocation$2$1 r3 = new com.expedia.bookings.androidcommon.location.LocationProviderImpl$getCurrentLocation$2$1
            r3.<init>()
            r4 = 102(0x66, float:1.43E-43)
            com.google.android.gms.tasks.Task r2 = r2.getCurrentLocation(r4, r3)
            com.expedia.bookings.androidcommon.location.LocationProviderImpl$getCurrentLocation$2$2 r3 = new com.expedia.bookings.androidcommon.location.LocationProviderImpl$getCurrentLocation$2$2
            r3.<init>()
            com.expedia.bookings.androidcommon.location.LocationProviderImpl$sam$com_google_android_gms_tasks_OnSuccessListener$0 r5 = new com.expedia.bookings.androidcommon.location.LocationProviderImpl$sam$com_google_android_gms_tasks_OnSuccessListener$0
            r5.<init>(r3)
            com.google.android.gms.tasks.Task r5 = r2.addOnSuccessListener(r5)
            com.expedia.bookings.androidcommon.location.LocationProviderImpl$getCurrentLocation$2$3 r2 = new com.expedia.bookings.androidcommon.location.LocationProviderImpl$getCurrentLocation$2$3
            r2.<init>()
            com.google.android.gms.tasks.Task r5 = r5.addOnFailureListener(r2)
            com.expedia.bookings.androidcommon.location.LocationProviderImpl$getCurrentLocation$2$4 r2 = new com.expedia.bookings.androidcommon.location.LocationProviderImpl$getCurrentLocation$2$4
            r2.<init>()
            r5.addOnCanceledListener(r2)
            goto Lb4
        L98:
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r2 = "Location permission not granted"
            r5.<init>(r2)
            java.lang.Object r5 = kotlin.ResultKt.m122983a(r5)
            java.lang.Object r5 = kotlin.Result.m122974b(r5)
            kotlin.Result r5 = kotlin.Result.m122973a(r5)
            java.lang.Object r5 = kotlin.Result.m122974b(r5)
            r6.resumeWith(r5)
        Lb4:
            java.lang.Object r6 = r6.m264711u()
            java.lang.Object r5 = du3.C23268a.m68194g()
            if (r6 != r5) goto Lc1
            kotlin.coroutines.jvm.internal.DebugProbesKt.c(r0)
        Lc1:
            if (r6 != r1) goto Lc4
            return r1
        Lc4:
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r5 = r6.getValue()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.location.LocationProviderImpl.mo279862getCurrentLocationIoAF18A(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.androidcommon.location.LocationProvider
    @NotNull
    public InterfaceC5625s0<Location> getLastLocation() {
        if (!this.initialized) {
            this.initialized = true;
            C84086k.m264625d(C84107p0.m264714a(this.coroutineContext), null, null, new LocationProviderImpl$lastLocation$1(this, null), 3, null);
        }
        return this._lastLocation;
    }
}
