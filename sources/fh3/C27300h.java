package fh3;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fh3.AbstractC27299g;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yg3.InterfaceC85419a;
import zz2.C89027h;

/* compiled from: MerchandisingTemplateLogger.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lfh3/h;", "", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "", "templateID", "urlString", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lyg3/a;", "result", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/result/EGResult;)V", "Lfh3/g;", "event", "b", "(Lfh3/g;)V", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "", "Ljava/lang/Long;", "loadingStart", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fh3.h */
/* loaded from: classes6.dex */
public final class C27300h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SystemEventLogger systemEventLogger;

    /* renamed from: b, reason: from kotlin metadata */
    public Long loadingStart;

    public C27300h(@NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.systemEventLogger = systemEventLogger;
    }

    /* renamed from: a */
    public final void m81171a(@NotNull String templateID, @NotNull String urlString, @NotNull EGResult<? extends List<? extends InterfaceC85419a>> result) {
        Intrinsics.checkNotNullParameter(templateID, "templateID");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof EGResult.Loading) {
            this.loadingStart = Long.valueOf(System.currentTimeMillis());
        } else if (result instanceof EGResult.Error) {
            m81172b(new AbstractC27299g.a(templateID, urlString, ((EGResult.Error) result).getThrowable()));
        } else {
            if (!(result instanceof EGResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            m81172b(new AbstractC27299g.b(templateID, urlString));
        }
    }

    /* renamed from: b */
    public final void m81172b(AbstractC27299g event) {
        Map mapM123589B = C41077t.m123589B(C89027h.m279694a(this.loadingStart));
        mapM123589B.put("templateID", event.getTemplateID());
        mapM123589B.put("urlString", event.getUrlString());
        this.loadingStart = null;
        if (event instanceof AbstractC27299g.a) {
            String message = ((AbstractC27299g.a) event).getError().getMessage();
            if (message == null) {
                message = "";
            }
            mapM123589B.put("error", message);
        }
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, event, C41077t.m123604x(mapM123589B), null, 4, null);
    }
}
