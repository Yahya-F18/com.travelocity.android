package com.expedia.bookings.androidcommon.location;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.utils.PermissionsUtils;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.Objects;
import ws3.AbstractC80849q;
import ws3.InterfaceC80851s;
import ws3.InterfaceC80852t;

/* loaded from: classes3.dex */
public final class CurrentLocationObservable {
    private CurrentLocationObservable() {
    }

    /* renamed from: a */
    public static /* synthetic */ void m40267a(InterfaceC80851s interfaceC80851s, Location location) {
        if (location != null) {
            interfaceC80851s.onNext(location);
        } else {
            sendError(interfaceC80851s);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m40268b(Context context, final InterfaceC80851s interfaceC80851s) {
        if (!PermissionsUtils.INSTANCE.havePermissionToAccessLocation(context)) {
            interfaceC80851s.onComplete();
            return;
        }
        Task<Location> taskAddOnSuccessListener = LocationServices.getFusedLocationProviderClient(context).getLastLocation().addOnSuccessListener(new OnSuccessListener() { // from class: com.expedia.bookings.androidcommon.location.b
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                CurrentLocationObservable.m40267a(interfaceC80851s, (Location) obj);
            }
        });
        Objects.requireNonNull(interfaceC80851s);
        taskAddOnSuccessListener.addOnFailureListener(new OnFailureListener() { // from class: com.expedia.bookings.androidcommon.location.c
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                interfaceC80851s.mo113999a(exc);
            }
        });
    }

    @SuppressLint({"MissingPermission"})
    public static AbstractC80849q<Location> create(final Context context) {
        return AbstractC80849q.create(new InterfaceC80852t() { // from class: com.expedia.bookings.androidcommon.location.a
            @Override // ws3.InterfaceC80852t
            /* renamed from: a */
            public final void mo40269a(InterfaceC80851s interfaceC80851s) {
                CurrentLocationObservable.m40268b(context, interfaceC80851s);
            }
        });
    }

    private static void sendError(InterfaceC80851s<Location> interfaceC80851s) {
        ApiError apiError = new ApiError(ApiError.Code.CURRENT_LOCATION_ERROR);
        ApiError.ErrorInfo errorInfo = new ApiError.ErrorInfo();
        errorInfo.cause = "Could not determine users current location.";
        apiError.errorInfo = errorInfo;
        interfaceC80851s.mo113999a(apiError);
    }
}
