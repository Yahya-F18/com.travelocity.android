package p444n9;

import android.content.Context;
import android.net.ConnectivityManager;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p444n9.InterfaceC53867d;
import p615t9.C71906d;
import p615t9.C71912j;
import p615t9.InterfaceC71921s;

/* compiled from: NetworkObserver.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroid/content/Context;", "context", "Ln9/d$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lt9/s;", "logger", "Ln9/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ln9/d$a;Lt9/s;)Ln9/d;", "coil-base_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n9.e */
/* loaded from: classes12.dex */
public final class C53868e {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC53867d m168794a(@NotNull Context context, @NotNull InterfaceC53867d.a aVar, InterfaceC71921s interfaceC71921s) {
        ConnectivityManager connectivityManager = (ConnectivityManager) C0149a.getSystemService(context, ConnectivityManager.class);
        if (connectivityManager == null || !C71906d.m224438e(context, "android.permission.ACCESS_NETWORK_STATE")) {
            if (interfaceC71921s != null && interfaceC71921s.getLevel() <= 5) {
                interfaceC71921s.m224496a("NetworkObserver", 5, "Unable to register network observer.", null);
            }
            return new C53866c();
        }
        try {
            return new C53869f(connectivityManager, aVar);
        } catch (Exception e14) {
            if (interfaceC71921s != null) {
                C71912j.m224451a(interfaceC71921s, "NetworkObserver", new RuntimeException("Failed to register network observer.", e14));
            }
            return new C53866c();
        }
    }
}
