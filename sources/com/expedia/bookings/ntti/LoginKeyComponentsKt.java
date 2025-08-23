package com.expedia.bookings.ntti;

import com.expedia.bookings.enums.LoginComponentId;
import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoginKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001¨\u0006\u0005"}, m122960d2 = {"getLoginKeyComponentsIds", "", "", "getLoginKeyComponents", "Lcom/expedia/performance/tracker/model/KeyComponent;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class LoginKeyComponentsKt {
    @NotNull
    public static final List<KeyComponent> getLoginKeyComponents() {
        return C41062e.m123518e(new KeyComponent(ScreenId.APP_ACCOUNT_SIGNIN_UL, LoginComponentId.UNIVERSAL_LOGIN, C41062e.m123518e("UniversalLogin"), null, 8, null));
    }

    @NotNull
    public static final List<String> getLoginKeyComponentsIds() {
        List<KeyComponent> loginKeyComponents = getLoginKeyComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(loginKeyComponents, 10));
        Iterator<T> it = loginKeyComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }
}
