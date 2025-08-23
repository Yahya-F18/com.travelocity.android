package yn1;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.checkout.common.ModuleErrorEvent;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37256n;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p671vh.NewMessageModuleQuery;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import uz2.EGError;

/* compiled from: NewMessageModuleLogging.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aA\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ltz2/u;", "telemetryProvider", "", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "isFallbackErrorComponent", "Luz2/d$a;", "Lvh/b$b;", "messageModuleUi", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/u;Ljava/lang/String;Lmd0/xx1;ZLuz2/d$a;)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yn1.a */
/* loaded from: classes18.dex */
public final class C85768a {
    /* renamed from: a */
    public static final void m269310a(@NotNull InterfaceC74589u telemetryProvider, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, boolean z14, AbstractC76863d.Error<NewMessageModuleQuery.Data> error) {
        List listM123527n;
        String message;
        Throwable throwable;
        List<EGError> listM240754c;
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        if (!z14) {
            C37256n.f143137a.m111428d(telemetryProvider, new ModulePresentedEvent("NEW_MESSAGE_MODULE_", null, null, checkoutSessionId, null, lineOfBusiness, 22, null));
            return;
        }
        C37256n c37256n = C37256n.f143137a;
        if (error == null || (listM240754c = error.m240754c()) == null) {
            listM123527n = C41063f.m123527n();
        } else {
            List<EGError> list = listM240754c;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(((EGError) it.next()).getMessage());
            }
        }
        List list2 = listM123527n;
        if (error == null || (throwable = error.getThrowable()) == null || (message = throwable.getMessage()) == null) {
            message = "unknown_error";
        }
        c37256n.m111428d(telemetryProvider, new ModuleErrorEvent("NEW_MESSAGE_MODULE_", null, null, checkoutSessionId, lineOfBusiness, null, list2, message, 0, null, false, 1830, null));
    }

    /* renamed from: b */
    public static /* synthetic */ void m269311b(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, boolean z14, AbstractC76863d.Error error, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            error = null;
        }
        m269310a(interfaceC74589u, str, xx1Var, z14, error);
    }
}
