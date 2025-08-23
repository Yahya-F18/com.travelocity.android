package com.expedia.insurtech.performance.confirmation;

import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41080w;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechConfirmationKeyComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0006"}, m122960d2 = {"getInsurtechConfirmationComponentIds", "", "", "getInsurtechConfirmationKeyComponent", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "insurtech_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class InsurtechConfirmationKeyComponentKt {
    @NotNull
    public static final List<String> getInsurtechConfirmationComponentIds() {
        Set<KeyComponent> insurtechConfirmationKeyComponent = getInsurtechConfirmationKeyComponent();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(insurtechConfirmationKeyComponent, 10));
        Iterator<T> it = insurtechConfirmationKeyComponent.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }

    @NotNull
    public static final Set<KeyComponent> getInsurtechConfirmationKeyComponent() {
        return C41080w.m123628d(new KeyComponent(ScreenId.INSURTECH_CONFIRMATION_SCREEN, InsurtechConfirmationComponentId.INSURTECH_CONFIRMATION_DETAILS, C41062e.m123518e("ConfirmationDetails"), null, 8, null));
    }
}
