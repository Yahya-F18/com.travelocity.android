package pj1;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import ck1.AffiliatesAddRemoveInputData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AffiliatesCollectionItemIdentifierInput;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesIconSwitch;
import p378kc.AffiliatesInitiateAddOrRemoveItemByCollectionsResponse;
import p378kc.AffiliatesSwitchAction;
import p378kc.AffiliatesToggleCard;
import p760y0.SnapshotStateList;

/* compiled from: AffiliateAddorRemoveByCollectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0003J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u001ej\b\u0012\u0004\u0012\u00020\u0017`\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u001ej\b\u0012\u0004\u0012\u00020\u0017`\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R$\u0010'\u001a\u0012\u0012\u0004\u0012\u00020%0\u001ej\b\u0012\u0004\u0012\u00020%`\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010!R$\u0010)\u001a\u0012\u0012\u0004\u0012\u00020%0\u001ej\b\u0012\u0004\u0012\u00020%`\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010!R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020+0/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0004058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0004098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0016\u0010A\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, m122960d2 = {"Lpj1/f;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "selected", "Lkc/dt;", "item", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "t3", "(ZLkc/dt;I)V", "Lck1/a;", "p3", "()Lck1/a;", "Lkc/vg;", ReqResponseLog.KEY_RESPONSE, "v3", "(Lkc/vg;)V", "o3", "w3", "(ZI)V", "", "collectionId", "s3", "(ZLjava/lang/String;)V", "itemId", "u3", "(ZLjava/lang/String;Ljava/lang/String;)V", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "d", "Ljava/util/HashSet;", "_collectionIdsForAdd", "e", "collectionIdsForAdd", "Lmd0/j8;", PhoneLaunchActivity.TAG, "_collectionItemsForRemove", "g", "collectionItemsForRemove", "Ly0/v;", "Lpj1/g;", "h", "Ly0/v;", "_collectionCardList", "", "i", "Ljava/util/List;", "q3", "()Ljava/util/List;", "collectionCardList", "Law3/e0;", "j", "Law3/e0;", "_itemCheckStateChange", "Law3/s0;", "k", "Law3/s0;", "r3", "()Law3/s0;", "itemCheckStateChange", "l", "Z", "dataTransformed", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pj1.f */
/* loaded from: classes18.dex */
public final class C60328f extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final HashSet<String> _collectionIdsForAdd;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final HashSet<String> collectionIdsForAdd;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final HashSet<AffiliatesCollectionItemIdentifierInput> _collectionItemsForRemove;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final HashSet<AffiliatesCollectionItemIdentifierInput> collectionItemsForRemove;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<CollectionCards> _collectionCardList;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<CollectionCards> collectionCardList;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _itemCheckStateChange;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> itemCheckStateChange;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean dataTransformed;

    public C60328f() {
        HashSet<String> hashSet = new HashSet<>(new HashSet());
        this._collectionIdsForAdd = hashSet;
        this.collectionIdsForAdd = hashSet;
        HashSet<AffiliatesCollectionItemIdentifierInput> hashSet2 = new HashSet<>(new HashSet());
        this._collectionItemsForRemove = hashSet2;
        this.collectionItemsForRemove = hashSet2;
        SnapshotStateList<CollectionCards> snapshotStateListM167619f = C53493s2.m167619f();
        this._collectionCardList = snapshotStateListM167619f;
        this.collectionCardList = snapshotStateListM167619f;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._itemCheckStateChange = interfaceC5597e0M25784a;
        this.itemCheckStateChange = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    /* renamed from: o3 */
    public final void m188257o3() {
        this._collectionIdsForAdd.clear();
        this._collectionItemsForRemove.clear();
        this._collectionCardList.clear();
        this._itemCheckStateChange.setValue(Boolean.FALSE);
        this.dataTransformed = false;
    }

    @NotNull
    /* renamed from: p3 */
    public final AffiliatesAddRemoveInputData m188258p3() {
        return new AffiliatesAddRemoveInputData("", AbstractC46506w0.INSTANCE.m146517a(), CollectionsKt.m123352q1(this.collectionIdsForAdd), CollectionsKt.m123352q1(this.collectionItemsForRemove));
    }

    @NotNull
    /* renamed from: q3 */
    public final List<CollectionCards> m188259q3() {
        return this.collectionCardList;
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC5625s0<Boolean> m188260r3() {
        return this.itemCheckStateChange;
    }

    /* renamed from: s3 */
    public final void m188261s3(boolean selected, String collectionId) {
        if (selected) {
            this._collectionIdsForAdd.add(collectionId);
        } else {
            this._collectionIdsForAdd.remove(collectionId);
        }
    }

    /* renamed from: t3 */
    public final void m188262t3(boolean selected, @NotNull AffiliatesToggleCard item, int index) {
        Intrinsics.checkNotNullParameter(item, "item");
        m188265w3(selected, index);
        AffiliatesIconSwitch affiliatesIconSwitch = item.getSwitch().getAffiliatesIconSwitch();
        AffiliatesSwitchAction.OnAffiliatesAddCollectionToListAction onAffiliatesAddCollectionToListAction = affiliatesIconSwitch.getOnAction().getAffiliatesSwitchAction().getOnAffiliatesAddCollectionToListAction();
        AffiliatesSwitchAction.OnAffiliatesAddCollectionItemToRemovalListAction onAffiliatesAddCollectionItemToRemovalListAction = affiliatesIconSwitch.getOffAction().getAffiliatesSwitchAction().getOnAffiliatesAddCollectionItemToRemovalListAction();
        if (onAffiliatesAddCollectionToListAction != null) {
            m188261s3(selected, onAffiliatesAddCollectionToListAction.getCollectionId());
        } else if (onAffiliatesAddCollectionItemToRemovalListAction != null) {
            m188263u3(selected, onAffiliatesAddCollectionItemToRemovalListAction.getCollectionId(), onAffiliatesAddCollectionItemToRemovalListAction.getItemId());
        }
    }

    /* renamed from: u3 */
    public final void m188263u3(boolean selected, String collectionId, String itemId) {
        AffiliatesCollectionItemIdentifierInput affiliatesCollectionItemIdentifierInput = new AffiliatesCollectionItemIdentifierInput(collectionId, itemId);
        if (selected) {
            this._collectionItemsForRemove.remove(affiliatesCollectionItemIdentifierInput);
        } else {
            this._collectionItemsForRemove.add(affiliatesCollectionItemIdentifierInput);
        }
    }

    /* renamed from: v3 */
    public final void m188264v3(AffiliatesInitiateAddOrRemoveItemByCollectionsResponse response) {
        List<AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.CollectionCard> listM119638b;
        if (this.dataTransformed) {
            return;
        }
        this.dataTransformed = true;
        if (response == null || (listM119638b = response.m119638b()) == null) {
            return;
        }
        List<AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.CollectionCard> list = listM119638b;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AffiliatesToggleCard affiliatesToggleCard = ((AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.CollectionCard) it.next()).getAffiliatesToggleCard();
            arrayList.add(new CollectionCards(affiliatesToggleCard, affiliatesToggleCard.getSwitch().getAffiliatesIconSwitch().getChecked(), affiliatesToggleCard.getSwitch().getAffiliatesIconSwitch().getChecked()));
        }
        this._collectionCardList.addAll(arrayList);
    }

    /* renamed from: w3 */
    public final void m188265w3(boolean selected, int index) {
        this._collectionCardList.set(index, CollectionCards.m188266b(this._collectionCardList.get(index), null, selected, false, 5, null));
        for (CollectionCards collectionCards : this.collectionCardList) {
            if (collectionCards.getInitialCheckState() != collectionCards.getCurrentCheckStatus()) {
                this._itemCheckStateChange.setValue(Boolean.TRUE);
                return;
            }
        }
        this._itemCheckStateChange.setValue(Boolean.FALSE);
    }
}
