package tz2;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.EnumC72668w;
import tj0.InterfaceC72636a0;
import vx3.C78546a;

/* compiled from: EmptyRumTrackerProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ltz2/m;", "Ltj0/a0;", "<init>", "()V", "Ltj0/w;", "event", "", "pageName", "", "", "eventContext", C20314k.a.f69536h, "", "trackEvent", "(Ltj0/w;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.m */
/* loaded from: classes2.dex */
public final class C74581m implements InterfaceC72636a0 {
    @Override // tj0.InterfaceC72636a0
    public void trackEvent(@NotNull EnumC72668w event, @NotNull String pageName, @NotNull Map<String, ? extends Object> eventContext, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        C78546a.INSTANCE.mo246636a("***EType- " + event + ",PName- " + pageName + ",CName- " + eventContext.get("componentName") + ",Emitted at- " + System.currentTimeMillis(), new Object[0]);
    }
}
