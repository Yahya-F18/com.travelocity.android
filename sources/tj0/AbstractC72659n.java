package tj0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72669x;

/* compiled from: RumEvents.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b&\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\"\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00050\u0005¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR<\u0010\b\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00050\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ltj0/n;", "Ltj0/o;", "", "viewId", "actionName", "", "Ltj0/x$a;", "", C20314k.a.f69536h, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "d", "Ljava/lang/String;", "getViewId", "()Ljava/lang/String;", "e", "getActionName", PhoneLaunchActivity.TAG, "Ljava/util/Map;", "getAttributes", "()Ljava/util/Map;", "setAttributes", "(Ljava/util/Map;)V", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.n */
/* loaded from: classes17.dex */
public abstract class AbstractC72659n extends AbstractC72660o {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String viewId;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String actionName;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC72659n(@NotNull String viewId, @NotNull String actionName, @NotNull Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes) {
        super(viewId, attributes);
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.viewId = viewId;
        this.actionName = actionName;
        this.attributes = attributes;
    }
}
