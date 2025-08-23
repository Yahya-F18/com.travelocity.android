package tz2;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.EnumC72668w;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import vx3.C78546a;

/* compiled from: EmptyRumTrackableProvider.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JK\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00042\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ltz2/l;", "Ltj0/c0;", "<init>", "()V", "", "parentSpanName", "", "getParentContextHeaders", "(Ljava/lang/String;)Ljava/util/Map;", Element.JSON_PROPERTY_KEY, "", "value", "", "addAttribute", "(Ljava/lang/String;Ljava/lang/Object;)V", "Ltj0/x;", "event", "trackEvent", "(Ltj0/x;)V", "Ltj0/w;", "pageName", "eventContext", C20314k.a.f69536h, "(Ltj0/w;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.l */
/* loaded from: classes2.dex */
public final class C74580l implements InterfaceC72640c0 {
    @Override // tj0.InterfaceC72640c0
    public void addAttribute(@NotNull String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        C78546a.INSTANCE.mo246636a("Attribute added: " + key + " - " + value, new Object[0]);
    }

    @Override // tj0.InterfaceC72640c0
    @NotNull
    public Map<String, String> getParentContextHeaders(@NotNull String parentSpanName) {
        Intrinsics.checkNotNullParameter(parentSpanName, "parentSpanName");
        C78546a.INSTANCE.mo246636a("Parent context headers: " + parentSpanName, new Object[0]);
        return C41077t.m123590j();
    }

    @Override // tj0.InterfaceC72640c0
    public void trackEvent(@NotNull InterfaceC72669x event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C78546a.INSTANCE.mo246636a("Event tracked: " + event + ", with viewId: " + event.getViewId() + " and attributes: " + event.getAttributes(), new Object[0]);
    }

    @Override // tj0.InterfaceC72636a0
    public void trackEvent(@NotNull EnumC72668w event, @NotNull String pageName, @NotNull Map<String, ? extends Object> eventContext, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        C78546a.INSTANCE.mo246636a("***EType- " + event + ", PName- " + pageName + ", CName- " + eventContext.get("componentName") + ", Emitted at- " + System.currentTimeMillis(), new Object[0]);
    }
}
