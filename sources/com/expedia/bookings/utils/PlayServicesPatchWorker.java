package com.expedia.bookings.utils;

import android.content.Context;
import android.content.res.Resources;
import androidx.work.AbstractC4956u;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.expedia.bookings.services.NonFatalLogger;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.security.ProviderInstaller;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlayServicesPatchWorker.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\rR.\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/utils/PlayServicesPatchWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "Lcom/expedia/bookings/services/NonFatalLogger;", "logger", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/expedia/bookings/services/NonFatalLogger;)V", "Landroidx/work/u$a;", "doWork", "()Landroidx/work/u$a;", "Lcom/expedia/bookings/services/NonFatalLogger;", "Lkotlin/Function0;", "", "providerInstaller", "Lkotlin/jvm/functions/Function0;", "getProviderInstaller", "()Lkotlin/jvm/functions/Function0;", "setProviderInstaller", "(Lkotlin/jvm/functions/Function0;)V", "getProviderInstaller$annotations", "()V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PlayServicesPatchWorker extends Worker {
    public static final int $stable = 8;

    @NotNull
    private final NonFatalLogger logger;

    @NotNull
    private Function0<Unit> providerInstaller;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayServicesPatchWorker(@NotNull final Context appContext, @NotNull WorkerParameters workerParams, @NotNull NonFatalLogger logger) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
        this.providerInstaller = new Function0() { // from class: com.expedia.bookings.utils.e0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PlayServicesPatchWorker.providerInstaller$lambda$0(appContext);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit providerInstaller$lambda$0(Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        ProviderInstaller.installIfNeeded(context);
        return Unit.f159932a;
    }

    @Override // androidx.work.Worker
    @NotNull
    public AbstractC4956u.a doWork() throws Resources.NotFoundException {
        try {
            this.providerInstaller.invoke();
            return AbstractC4956u.a.m23594c();
        } catch (GooglePlayServicesRepairableException e14) {
            GoogleApiAvailability.getInstance().showErrorNotification(this.getApplicationContext(), e14.getConnectionStatusCode());
            return AbstractC4956u.a.m23592a();
        } catch (Exception unused) {
            this.logger.log("ProviderInstaller cannot install up-to-date Provider");
            return AbstractC4956u.a.m23592a();
        }
    }

    @NotNull
    public final Function0<Unit> getProviderInstaller() {
        return this.providerInstaller;
    }

    public final void setProviderInstaller(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.providerInstaller = function0;
    }

    public static /* synthetic */ void getProviderInstaller$annotations() {
    }
}
