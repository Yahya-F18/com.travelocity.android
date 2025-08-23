package a02;

import a02.InterfaceC0049e;
import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jo.DiscoveryItemsGroup;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: DiscoveryCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R \u00103\u001a\b\u0012\u0004\u0012\u00020$0.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00064"}, m122960d2 = {"La02/v;", "Landroidx/lifecycle/d1;", "La02/u;", "<init>", "()V", "La02/e;", "event", "", "x1", "(La02/e;)V", "", "Ll2/h;", "heightDifferenceList", "cardWidth", "u3", "(Ljava/util/List;F)V", "Ljo/y5$a;", "newCards", "t3", "(Ljava/util/List;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "card", "r3", "(ILjo/y5$a;)V", "s3", "q3", "o3", "v3", "(Ljava/util/List;)Ljava/util/List;", "p3", "()Ljava/util/List;", "d", "Ljava/util/List;", "cachedCards", "Law3/e0;", "La02/t;", "e", "Law3/e0;", "_state", "", PhoneLaunchActivity.TAG, "Ljava/util/Map;", "cardsToDisplayWithIndexes", "g", "cardsToRemoveWithIndexes", "Law3/s0;", "h", "Law3/s0;", "getState", "()Law3/s0;", "state", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a02.v */
/* loaded from: classes19.dex */
public final class C0069v extends AbstractC4086d1 implements InterfaceC0068u {

    /* renamed from: d, reason: from kotlin metadata */
    public List<DiscoveryItemsGroup.Card> cachedCards;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<DiscoveryCarouselState> _state;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, DiscoveryItemsGroup.Card> cardsToDisplayWithIndexes;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, DiscoveryItemsGroup.Card> cardsToRemoveWithIndexes;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<DiscoveryCarouselState> state;

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: a02.v$a */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d((Integer) ((Map.Entry) t14).getKey(), (Integer) ((Map.Entry) t15).getKey());
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: a02.v$b */
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d((Integer) ((Map.Entry) t14).getKey(), (Integer) ((Map.Entry) t15).getKey());
        }
    }

    public C0069v() {
        InterfaceC5597e0<DiscoveryCarouselState> interfaceC5597e0M25784a = C5629u0.m25784a(new DiscoveryCarouselState(null, null, null, 7, null));
        this._state = interfaceC5597e0M25784a;
        this.cardsToDisplayWithIndexes = new LinkedHashMap();
        this.cardsToRemoveWithIndexes = new LinkedHashMap();
        this.state = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    @Override // a02.InterfaceC0068u
    @NotNull
    public InterfaceC5625s0<DiscoveryCarouselState> getState() {
        return this.state;
    }

    /* renamed from: o3 */
    public final void m202o3() {
        DiscoveryCarouselState value;
        List<DiscoveryItemsGroup.Card> list = this.cachedCards;
        if (list == null || this.cardsToDisplayWithIndexes.size() + this.cardsToRemoveWithIndexes.size() != list.size()) {
            return;
        }
        InterfaceC5597e0<DiscoveryCarouselState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, DiscoveryCarouselState.m196b(value, null, null, m203p3(), 3, null)));
    }

    /* renamed from: p3 */
    public final List<DiscoveryItemsGroup.Card> m203p3() {
        List listF1 = CollectionsKt.m123330f1(this.cardsToDisplayWithIndexes.entrySet(), new a());
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listF1, 10));
        Iterator it = listF1.iterator();
        while (it.hasNext()) {
            arrayList.add((DiscoveryItemsGroup.Card) ((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    /* renamed from: q3 */
    public final void m204q3(int index, DiscoveryItemsGroup.Card card) {
        if (this.cardsToRemoveWithIndexes.containsValue(card)) {
            return;
        }
        this.cardsToRemoveWithIndexes.put(Integer.valueOf(index), card);
        m202o3();
    }

    /* renamed from: r3 */
    public final void m205r3(int index, DiscoveryItemsGroup.Card card) {
        if (this.cardsToDisplayWithIndexes.containsValue(card)) {
            return;
        }
        this.cardsToDisplayWithIndexes.put(Integer.valueOf(index), card);
        m202o3();
    }

    /* renamed from: s3 */
    public final void m206s3(int index, DiscoveryItemsGroup.Card card) {
        if (this.cardsToDisplayWithIndexes.containsValue(card)) {
            return;
        }
        this.cardsToDisplayWithIndexes.put(Integer.valueOf(index), card);
        m202o3();
    }

    /* renamed from: t3 */
    public final void m207t3(List<DiscoveryItemsGroup.Card> newCards) {
        List<List<Object>> listM174x = C0060m.m174x(newCards);
        List<DiscoveryItemsGroup.Card> list = this.cachedCards;
        if (Intrinsics.m123810e(listM174x, list != null ? C0060m.m174x(list) : null)) {
            return;
        }
        this.cachedCards = newCards;
        this._state.setValue(new DiscoveryCarouselState(null, null, null, 7, null));
        this.cardsToDisplayWithIndexes.clear();
        this.cardsToRemoveWithIndexes.clear();
    }

    /* renamed from: u3 */
    public final void m208u3(List<C42759h> heightDifferenceList, float cardWidth) {
        DiscoveryCarouselState value;
        InterfaceC5597e0<DiscoveryCarouselState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, DiscoveryCarouselState.m196b(value, m209v3(heightDifferenceList), C42759h.m134760k(cardWidth), null, 4, null)));
    }

    /* renamed from: v3 */
    public final List<C42759h> m209v3(List<C42759h> heightDifferenceList) {
        if (this.cardsToRemoveWithIndexes.isEmpty() || heightDifferenceList.isEmpty()) {
            return heightDifferenceList;
        }
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : heightDifferenceList) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            ((C42759h) obj).m134769v();
            if (!this.cardsToRemoveWithIndexes.keySet().contains(Integer.valueOf(i14))) {
                arrayList.add(obj);
            }
            i14 = i15;
        }
        C42759h c42759h = (C42759h) CollectionsKt.m123312O0(arrayList);
        float fM134769v = c42759h != null ? c42759h.m134769v() : C42759h.m134762p(0);
        List listF1 = CollectionsKt.m123330f1(this.cardsToDisplayWithIndexes.entrySet(), new b());
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listF1, 10));
        Iterator it = listF1.iterator();
        while (it.hasNext()) {
            arrayList2.add(C42759h.m134760k(C42759h.m134762p(heightDifferenceList.get(((Number) ((Map.Entry) it.next()).getKey()).intValue()).m134769v() - fM134769v)));
        }
        return arrayList2;
    }

    @Override // a02.InterfaceC0068u
    /* renamed from: x1 */
    public void mo201x1(@NotNull InterfaceC0049e event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof InterfaceC0049e.NewCardsProvided) {
            m207t3(((InterfaceC0049e.NewCardsProvided) event).m138a());
            return;
        }
        if (event instanceof InterfaceC0049e.CardImageLoaded) {
            InterfaceC0049e.CardImageLoaded cardImageLoaded = (InterfaceC0049e.CardImageLoaded) event;
            m205r3(cardImageLoaded.getIndex(), cardImageLoaded.getCard());
            return;
        }
        if (event instanceof InterfaceC0049e.CardImageError) {
            InterfaceC0049e.CardImageError cardImageError = (InterfaceC0049e.CardImageError) event;
            m204q3(cardImageError.getIndex(), cardImageError.getCard());
        } else if (event instanceof InterfaceC0049e.LayoutRendered) {
            InterfaceC0049e.LayoutRendered layoutRendered = (InterfaceC0049e.LayoutRendered) event;
            m208u3(layoutRendered.m137b(), layoutRendered.getCardWidth());
        } else {
            if (!(event instanceof InterfaceC0049e.CardLoaded)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC0049e.CardLoaded cardLoaded = (InterfaceC0049e.CardLoaded) event;
            m206s3(cardLoaded.getIndex(), cardLoaded.getCard());
        }
    }
}
