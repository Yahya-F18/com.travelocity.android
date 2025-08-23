package xh3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReshopSharedHeadsUpKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lxh3/b;", "", "<init>", "()V", "Lcom/expedia/performance/tracker/model/ScreenId;", "screenId", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/expedia/performance/tracker/model/ScreenId;)Ljava/util/List;", "Lcom/expedia/performance/tracker/model/KeyComponent;", "b", "()Ljava/util/List;", "shared-heads-up_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xh3.b */
/* loaded from: classes7.dex */
public final class C83015b {
    @NotNull
    /* renamed from: a */
    public final List<String> m262061a(@NotNull ScreenId screenId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        List<KeyComponent> listM262062b = m262062b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM262062b) {
            if (((KeyComponent) obj).getScreenId() == screenId) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList2;
    }

    /* renamed from: b */
    public final List<KeyComponent> m262062b() {
        Set setM123634j = C41081x.m123634j(ScreenId.BOOKING_SERVICING_VOL_CHANGE_HUD, ScreenId.BOOKING_SERVICING_VOL_CANCEL_HUD, ScreenId.BOOKING_SERVICING_ASC_CANCEL_HUD, ScreenId.BOOKING_SERVICING_ASC_ACCEPT_HUD);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(setM123634j, 10));
        Iterator it = setM123634j.iterator();
        while (it.hasNext()) {
            arrayList.add(new KeyComponent((ScreenId) it.next(), EnumC83014a.f342598e, C41062e.m123518e("bookingServicingHeadsUpQuery"), null, 8, null));
        }
        return arrayList;
    }
}
