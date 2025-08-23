package md2;

import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p254fz.PropertyExploreDestinationQuery;
import p325iv.PropertySearchQuery;
import p497oy.PropertySearchListingPlaceholder;

/* compiled from: DestinationExploreViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\tR#\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b*\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lmd2/b;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "Liv/b$f0;", "data", "", "o3", "(Ljava/util/List;)V", "clear", "Lfz/a$e;", "destination", "r3", "(Lfz/a$e;)V", "Law3/e0;", "d", "Law3/e0;", "_exploreDestinationState", "Loy/hd$a;", "e", "Ljava/util/List;", "p3", "()Ljava/util/List;", "setExploreCard", "exploreCard", "q3", "()Law3/e0;", "getExploreDestinationState$lodging_productionRelease$delegate", "(Lmd2/b;)Ljava/lang/Object;", "exploreDestinationState", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: md2.b */
/* loaded from: classes19.dex */
public final class C52041b extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<PropertyExploreDestinationQuery.ExploreDestination> _exploreDestinationState = C5629u0.m25784a(null);

    /* renamed from: e, reason: from kotlin metadata */
    public List<PropertySearchListingPlaceholder.PlaceholderMetadatum> exploreCard;

    public final void clear() {
        this.exploreCard = null;
        this._exploreDestinationState.setValue(null);
    }

    /* renamed from: o3 */
    public final void m163726o3(@NotNull List<PropertySearchQuery.PropertySearchListing> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (((PropertySearchQuery.PropertySearchListing) obj).getOnPropertySearchListingPlaceholder() != null) {
                arrayList.add(obj);
            }
        }
        List<PropertySearchListingPlaceholder.PlaceholderMetadatum> listM163741f = C52045d.m163741f(arrayList);
        if (listM163741f != null) {
            this.exploreCard = listM163741f;
        }
    }

    /* renamed from: p3 */
    public final List<PropertySearchListingPlaceholder.PlaceholderMetadatum> m163727p3() {
        return this.exploreCard;
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC5597e0<PropertyExploreDestinationQuery.ExploreDestination> m163728q3() {
        return this._exploreDestinationState;
    }

    /* renamed from: r3 */
    public final void m163729r3(PropertyExploreDestinationQuery.ExploreDestination destination) {
        this._exploreDestinationState.setValue(destination);
    }
}
