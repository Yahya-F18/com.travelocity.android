package aw2;

import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.view.AbstractC4086d1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;
import p396l2.C42769r;

/* compiled from: ComponentVisibilityManager.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000e\u0010\u0003R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, m122960d2 = {"Law2/b;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "itemId", "Landroidx/compose/ui/layout/w;", "itemCoordinates", "Lkotlin/Function0;", "", "block", "o3", "(ILandroidx/compose/ui/layout/w;Lkotlin/jvm/functions/Function0;)V", "p3", "onCleared", "", "", "d", "Ljava/util/Map;", "seenItems", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw2.b */
/* loaded from: classes2.dex */
public final class C5481b extends AbstractC4086d1 {

    /* renamed from: f */
    public static final int f29436f = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, Boolean> seenItems = new LinkedHashMap();

    /* renamed from: o3 */
    public final void m25243o3(int itemId, @NotNull InterfaceC3348w itemCoordinates, @NotNull Function0<Unit> block) {
        C21063i c21063iM14157b;
        Intrinsics.checkNotNullParameter(itemCoordinates, "itemCoordinates");
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC3348w interfaceC3348wMo14055k0 = itemCoordinates.mo14055k0();
        if (interfaceC3348wMo14055k0 == null || (c21063iM14157b = C3350x.m14157b(interfaceC3348wMo14055k0)) == null) {
            return;
        }
        float fM61897n = C21061g.m61897n(C3350x.m14161f(itemCoordinates));
        int iM134845f = C42769r.m134845f(itemCoordinates.mo14052b());
        int i14 = (iM134845f * 75) / 100;
        float f14 = iM134845f + fM61897n;
        float fM61924i = c21063iM14157b.m61924i() - fM61897n;
        float f15 = i14;
        boolean z14 = fM61924i >= f15;
        boolean z15 = c21063iM14157b.m61933r() < f14 - f15;
        if (z14 && z15 && !this.seenItems.getOrDefault(Integer.valueOf(itemId), Boolean.FALSE).booleanValue()) {
            block.invoke();
            this.seenItems.put(Integer.valueOf(itemId), Boolean.TRUE);
        }
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        m25244p3();
    }

    /* renamed from: p3 */
    public final void m25244p3() {
        this.seenItems.clear();
    }
}
