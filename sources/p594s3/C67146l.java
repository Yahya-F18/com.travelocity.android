package p594s3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.CancellationSignal;
import androidx.credentials.exceptions.ClearCredentialException;
import androidx.credentials.exceptions.ClearCredentialProviderConfigurationException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.exceptions.GetCredentialProviderConfigurationException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CredentialManagerImpl.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00150\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Ls3/l;", "Ls3/j;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ls3/o0;", ReqResponseLog.KEY_REQUEST, "Landroid/os/CancellationSignal;", "cancellationSignal", "Ljava/util/concurrent/Executor;", "executor", "Ls3/k;", "Ls3/p0;", "Landroidx/credentials/exceptions/GetCredentialException;", "callback", "", PhoneLaunchActivity.TAG, "(Landroid/content/Context;Ls3/o0;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Ls3/k;)V", "Ls3/a;", "Ljava/lang/Void;", "Landroidx/credentials/exceptions/ClearCredentialException;", "e", "(Ls3/a;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Ls3/k;)V", "b", "Landroid/content/Context;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "credentials_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SuppressLint({"ObsoleteSdkInt"})
/* renamed from: s3.l */
/* loaded from: classes.dex */
public final class C67146l implements InterfaceC67142j {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public C67146l(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // p594s3.InterfaceC67142j
    /* renamed from: e */
    public void mo210486e(@NotNull C67124a request, CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull InterfaceC67144k<Void, ClearCredentialException> callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC67150n interfaceC67150nM210513c = C67152o.m210513c(new C67152o(this.context), false, 1, null);
        if (interfaceC67150nM210513c == null) {
            callback.mo210489a(new ClearCredentialProviderConfigurationException("clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
        } else {
            interfaceC67150nM210513c.onClearCredential(request, cancellationSignal, executor, callback);
        }
    }

    @Override // p594s3.InterfaceC67142j
    /* renamed from: f */
    public void mo210487f(@NotNull Context context, @NotNull C67153o0 request, CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull InterfaceC67144k<C67155p0, GetCredentialException> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC67150n interfaceC67150nM210513c = C67152o.m210513c(new C67152o(context), false, 1, null);
        if (interfaceC67150nM210513c == null) {
            callback.mo210489a(new GetCredentialProviderConfigurationException("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
        } else {
            interfaceC67150nM210513c.onGetCredential(context, request, cancellationSignal, executor, callback);
        }
    }
}
