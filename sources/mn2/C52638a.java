package mn2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import i20.ProductTravelerSelectorQuery;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.kr2;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicOptionFragment;
import q10.EGDSOpenTravelerSelectorActionFragment;
import q10.EGDSRoomsTravelerSelectorFragment;
import q10.EGDSTravelerChildAgeSelectFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EgdsSearchFormTravelersField;

/* compiled from: ProductTravelerSelectorExt.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\u000b\u001a\u00020\u0007*\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0012*\u00020\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u0017*\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001d\u001a\u0004\u0018\u00010\r*\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lq10/k1;", "Lq10/s;", PhoneLaunchActivity.TAG, "(Lq10/k1;)Lq10/s;", "Li20/a$b;", "h", "(Li20/a$b;)Lq10/k1;", "", "Lmd0/kr2;", "g", "(I)Lmd0/kr2;", "e", "(Ljava/lang/Integer;)I", "Lq10/d0;", "d", "(Lq10/d0;)Ljava/lang/Integer;", "totalCount", "Lq10/d0$a;", "Lq10/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lq10/d0$a;)Lq10/f;", "firstOption", "Lq10/s$d;", "Lq10/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/s$d;)Lq10/w0;", "adults", "b", "(Lq10/s$d;)Lq10/d0;", "children", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mn2.a */
/* loaded from: classes2.dex */
public final class C52638a {
    /* renamed from: a */
    public static final EGDSTravelerStepInputFragment m165373a(@NotNull EGDSRoomsTravelerSelectorFragment.Room room) {
        Intrinsics.checkNotNullParameter(room, "<this>");
        return room.getEGDSTravelerSelectorRoomFragment().getAdults().getEGDSTravelerStepInputFragment();
    }

    /* renamed from: b */
    public static final EGDSTravelerChildrenFragment m165374b(@NotNull EGDSRoomsTravelerSelectorFragment.Room room) {
        Intrinsics.checkNotNullParameter(room, "<this>");
        return room.getEGDSTravelerSelectorRoomFragment().getChildren().getEGDSTravelerChildrenFragment();
    }

    /* renamed from: c */
    public static final EGDSBasicOptionFragment m165375c(@NotNull EGDSTravelerChildrenFragment.Age age) {
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        EGDSTravelerChildAgeSelectFragment.Option option;
        Intrinsics.checkNotNullParameter(age, "<this>");
        EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = age.getEGDSTravelerChildAgeSelectFragment();
        if (eGDSTravelerChildAgeSelectFragment == null || (listM192924e = eGDSTravelerChildAgeSelectFragment.m192924e()) == null || (option = (EGDSTravelerChildAgeSelectFragment.Option) CollectionsKt.m123365x0(listM192924e, 0)) == null) {
            return null;
        }
        return option.getEGDSBasicOptionFragment();
    }

    /* renamed from: d */
    public static final Integer m165376d(EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment) {
        EGDSTravelerChildrenFragment.Count count;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        if (eGDSTravelerChildrenFragment == null || (count = eGDSTravelerChildrenFragment.getCount()) == null || (eGDSTravelerStepInputFragment = count.getEGDSTravelerStepInputFragment()) == null) {
            return null;
        }
        return Integer.valueOf(eGDSTravelerStepInputFragment.getValue());
    }

    /* renamed from: e */
    public static final int m165377e(Integer num) {
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* renamed from: f */
    public static final EGDSRoomsTravelerSelectorFragment m165378f(EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        EgdsSearchFormTravelersField.Action action;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EGDSOpenTravelerSelectorActionFragment.TravelerSelector travelerSelector;
        if (egdsSearchFormTravelersField == null || (action = egdsSearchFormTravelersField.getAction()) == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null || (travelerSelector = eGDSOpenTravelerSelectorActionFragment.getTravelerSelector()) == null) {
            return null;
        }
        return travelerSelector.getEGDSRoomsTravelerSelectorFragment();
    }

    @NotNull
    /* renamed from: g */
    public static final kr2 m165379g(int i14) {
        return i14 != 0 ? i14 != 1 ? i14 != 2 ? kr2.f194518h : kr2.f194521k : kr2.f194519i : kr2.f194522l;
    }

    /* renamed from: h */
    public static final EgdsSearchFormTravelersField m165380h(ProductTravelerSelectorQuery.Data data) {
        ProductTravelerSelectorQuery.OffersTravelerSelector offersTravelerSelector;
        ProductTravelerSelectorQuery.Travelers travelers;
        if (data == null || (offersTravelerSelector = data.getOffersTravelerSelector()) == null || (travelers = offersTravelerSelector.getTravelers()) == null) {
            return null;
        }
        return travelers.getEgdsSearchFormTravelersField();
    }
}
