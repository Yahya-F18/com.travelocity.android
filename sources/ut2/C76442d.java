package ut2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LocationRequesterHelper.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ;\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lut2/d;", "", "Landroid/content/Context;", "context", "Lcom/google/android/gms/common/GoogleApiAvailability;", "googleApiAvailability", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "fusedLocationClient", "<init>", "(Landroid/content/Context;Lcom/google/android/gms/common/GoogleApiAvailability;Lcom/google/android/gms/location/FusedLocationProviderClient;)V", "Lcom/google/android/gms/tasks/CancellationToken;", "cancellationToken", "Lkotlin/Function1;", "Landroid/location/Location;", "", "onSuccess", "Lkotlin/Function0;", "onFailure", "e", "(Lcom/google/android/gms/tasks/CancellationToken;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "d", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "b", "Lcom/google/android/gms/common/GoogleApiAvailability;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/google/android/gms/location/FusedLocationProviderClient;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ut2.d */
/* loaded from: classes2.dex */
public final class C76442d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final GoogleApiAvailability googleApiAvailability;

    /* renamed from: c, reason: from kotlin metadata */
    public final FusedLocationProviderClient fusedLocationClient;

    public C76442d(@NotNull Context context, @NotNull GoogleApiAvailability googleApiAvailability, FusedLocationProviderClient fusedLocationProviderClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(googleApiAvailability, "googleApiAvailability");
        this.context = context;
        this.googleApiAvailability = googleApiAvailability;
        this.fusedLocationClient = fusedLocationProviderClient;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static /* synthetic */ void m239491f(C76442d c76442d, CancellationToken cancellationToken, Function1 function1, Function0 function0, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            function0 = new Function0() { // from class: ut2.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C76442d.m239492g();
                }
            };
        }
        c76442d.m239496e(cancellationToken, function1, function0);
    }

    /* renamed from: g */
    public static final Unit m239492g() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m239493h(Function1 function1, Location location) {
        Intrinsics.m123812g(location);
        function1.invoke(location);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m239494i(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* renamed from: d */
    public final boolean m239495d() {
        return this.googleApiAvailability.isGooglePlayServicesAvailable(this.context) == 0;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: e */
    public final void m239496e(@NotNull CancellationToken cancellationToken, @NotNull final Function1<? super Location, Unit> onSuccess, @NotNull Function0<Unit> onFailure) {
        Task<Location> currentLocation;
        Intrinsics.checkNotNullParameter(cancellationToken, "cancellationToken");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        if (!m239495d()) {
            onFailure.invoke();
            return;
        }
        FusedLocationProviderClient fusedLocationProviderClient = this.fusedLocationClient;
        if (fusedLocationProviderClient == null || (currentLocation = fusedLocationProviderClient.getCurrentLocation(100, cancellationToken)) == null) {
            return;
        }
        final Function1 function1 = new Function1() { // from class: ut2.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C76442d.m239493h(onSuccess, (Location) obj);
            }
        };
        currentLocation.addOnSuccessListener(new OnSuccessListener() { // from class: ut2.c
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                C76442d.m239494i(function1, obj);
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C76442d(Context context, GoogleApiAvailability googleApiAvailability, FusedLocationProviderClient fusedLocationProviderClient, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        googleApiAvailability = (i14 & 2) != 0 ? GoogleApiAvailability.getInstance() : googleApiAvailability;
        if ((i14 & 4) != 0) {
            try {
                fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(context);
            } catch (Exception unused) {
                fusedLocationProviderClient = null;
            }
        }
        this(context, googleApiAvailability, fusedLocationProviderClient);
    }
}
