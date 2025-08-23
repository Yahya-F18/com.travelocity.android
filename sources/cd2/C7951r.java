package cd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;

/* compiled from: LodgingPropertyListingDataExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcd2/k;", "Loy/c1$j0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcd2/k;)Loy/c1$j0;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cd2.r */
/* loaded from: classes19.dex */
public final class C7951r {
    /* renamed from: a */
    public static final LodgingCard.OnShoppingNavigateToURI m32684a(@NotNull LodgingCardData lodgingCardData) {
        List<LodgingCard.Action> listM183125a;
        Object next;
        Intrinsics.checkNotNullParameter(lodgingCardData, "<this>");
        LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer = lodgingCardData.getShoppingJoinListContainer();
        if (shoppingJoinListContainer != null && (listM183125a = shoppingJoinListContainer.m183125a()) != null) {
            Iterator<T> it = listM183125a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                LodgingCard.OnShoppingNavigateToURI onShoppingNavigateToURI = ((LodgingCard.Action) next).getOnShoppingNavigateToURI();
                if (Intrinsics.m123810e(onShoppingNavigateToURI != null ? onShoppingNavigateToURI.getActionId() : null, lodgingCardData.getClickActionId())) {
                    break;
                }
            }
            LodgingCard.Action action = (LodgingCard.Action) next;
            if (action != null) {
                return action.getOnShoppingNavigateToURI();
            }
        }
        return null;
    }
}
