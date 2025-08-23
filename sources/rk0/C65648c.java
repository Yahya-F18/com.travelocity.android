package rk0;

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
import kotlin.collections.C41080w;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutConfirmationKeyComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "b", "()Ljava/util/Set;", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rk0.c */
/* loaded from: classes17.dex */
public final class C65648c {
    @NotNull
    /* renamed from: a */
    public static final List<String> m205270a() {
        Set<KeyComponent> setM205271b = m205271b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(setM205271b, 10));
        Iterator<T> it = setM205271b.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final Set<KeyComponent> m205271b() {
        return C41080w.m123628d(new KeyComponent(ScreenId.CHECKOUT_NATIVE_CONFIRMATION, EnumC65647b.f262920e, C41062e.m123518e("confirmationSummary"), null, 8, null));
    }
}
