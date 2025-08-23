package dd2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19427e;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.CarRentalLocationInput;
import md0.DateInput;
import md0.DateTimeInput;
import md0.DateValueInput;
import md0.NumberValueInput;
import md0.PrimaryCarCriteriaInput;
import md0.PrimaryProductShoppingCriteriaInput;
import md0.ProductShoppingCriteriaInput;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;

/* compiled from: ProductShoppingCriteriaInputParser.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n\"\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"", TypeaheadConstants.RESPONSE_FORMAT, "Lmd0/ty2;", "g", "(Ljava/lang/String;)Lmd0/ty2;", "Lcom/google/gson/m;", "primarySearchCriteria", "Lmd0/jw2;", "e", "(Lcom/google/gson/m;)Lmd0/jw2;", "", "jsonObject", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([Lcom/google/gson/m;)Z", "dateTime", "Lmd0/oc0;", "b", "(Lcom/google/gson/m;)Lmd0/oc0;", "locationInput", "Lmd0/vx;", "d", "(Lcom/google/gson/m;)Lmd0/vx;", "secondaryCriteria", "Lmd0/ge3;", PhoneLaunchActivity.TAG, "(Lcom/google/gson/m;)Lmd0/ge3;", Element.JSON_PROPERTY_KEY, "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/google/gson/m;Ljava/lang/String;)Lcom/google/gson/k;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dd2.c */
/* loaded from: classes19.dex */
public final class C21629c {
    /* renamed from: a */
    public static final boolean m63525a(C19435m... c19435mArr) {
        for (C19435m c19435m : c19435mArr) {
            if (c19435m.m53959q()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static final DateTimeInput m63526b(C19435m c19435m) {
        return new DateTimeInput(c19435m.m53965D("day").mo53946i(), c19435m.m53965D("hour").mo53946i(), c19435m.m53965D("minute").mo53946i(), c19435m.m53965D("month").mo53946i(), c19435m.m53965D("second").mo53946i(), c19435m.m53965D("year").mo53946i());
    }

    /* renamed from: c */
    public static final AbstractC19433k m63527c(C19435m c19435m, String str) {
        if (c19435m.m53969H(str)) {
            return c19435m.m53965D(str);
        }
        return null;
    }

    /* renamed from: d */
    public static final CarRentalLocationInput m63528d(C19435m c19435m) {
        AbstractC19433k abstractC19433kM63527c = m63527c(c19435m, "searchTerm");
        String strMo53949o = abstractC19433kM63527c != null ? abstractC19433kM63527c.mo53949o() : null;
        AbstractC19433k abstractC19433kM63527c2 = m63527c(c19435m, "regionId");
        String strMo53949o2 = abstractC19433kM63527c2 != null ? abstractC19433kM63527c2.mo53949o() : null;
        AbstractC19433k abstractC19433kM63527c3 = m63527c(c19435m, "isExactLocationSearch");
        Boolean boolValueOf = abstractC19433kM63527c3 != null ? Boolean.valueOf(abstractC19433kM63527c3.mo53945b()) : null;
        AbstractC19433k abstractC19433kM63527c4 = m63527c(c19435m, "airportCode");
        String strMo53949o3 = abstractC19433kM63527c4 != null ? abstractC19433kM63527c4.mo53949o() : null;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(strMo53949o);
        return new CarRentalLocationInput(companion.m146519c(strMo53949o3), null, companion.m146519c(boolValueOf), null, companion.m146519c(strMo53949o2), abstractC46506w0M146519c, 10, null);
    }

    /* renamed from: e */
    public static final PrimaryProductShoppingCriteriaInput m63529e(C19435m c19435m) {
        C19435m c19435mM53967F = c19435m.m53967F("car");
        C19435m c19435mM53967F2 = c19435mM53967F.m53967F("pickUpDateTime");
        C19435m c19435mM53967F3 = c19435mM53967F.m53967F("dropOffDateTime");
        C19435m c19435mM53967F4 = c19435mM53967F.m53967F("pickUpLocation");
        C19435m c19435mM53967F5 = c19435mM53967F.m53967F("dropOffLocation");
        if (m63525a(c19435mM53967F, c19435mM53967F2, c19435mM53967F3, c19435mM53967F4)) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        Intrinsics.m123812g(c19435mM53967F2);
        DateTimeInput dateTimeInputM63526b = m63526b(c19435mM53967F2);
        Intrinsics.m123812g(c19435mM53967F3);
        DateTimeInput dateTimeInputM63526b2 = m63526b(c19435mM53967F3);
        Intrinsics.m123812g(c19435mM53967F4);
        CarRentalLocationInput carRentalLocationInputM63528d = m63528d(c19435mM53967F4);
        Intrinsics.m123812g(c19435mM53967F5);
        return new PrimaryProductShoppingCriteriaInput(companion.m146519c(new PrimaryCarCriteriaInput(dateTimeInputM63526b2, companion.m146519c(m63528d(c19435mM53967F5)), dateTimeInputM63526b, carRentalLocationInputM63528d)), null, null, null, null, 30, null);
    }

    /* renamed from: f */
    public static final ShoppingSearchCriteriaInput m63530f(C19435m c19435m) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        C19430h c19430hM53966E = c19435m.m53966E("booleans");
        ArrayList arrayList5 = null;
        if (c19430hM53966E != null) {
            arrayList = new ArrayList(C41064g.m123540y(c19430hM53966E, 10));
            for (AbstractC19433k abstractC19433k : c19430hM53966E) {
                String strMo53949o = abstractC19433k.m53956k().m53965D("id").mo53949o();
                boolean zMo53945b = abstractC19433k.m53956k().m53965D("value").mo53945b();
                Intrinsics.m123812g(strMo53949o);
                arrayList.add(new BooleanValueInput(strMo53949o, zMo53945b));
            }
        } else {
            arrayList = null;
        }
        C19430h c19430hM53966E2 = c19435m.m53966E("counts");
        if (c19430hM53966E2 != null) {
            arrayList2 = new ArrayList(C41064g.m123540y(c19430hM53966E2, 10));
            for (AbstractC19433k abstractC19433k2 : c19430hM53966E2) {
                String strMo53949o2 = abstractC19433k2.m53956k().m53965D("id").mo53949o();
                int iMo53946i = abstractC19433k2.m53956k().m53965D("value").mo53946i();
                Intrinsics.m123812g(strMo53949o2);
                arrayList2.add(new NumberValueInput(strMo53949o2, iMo53946i));
            }
        } else {
            arrayList2 = null;
        }
        C19430h c19430hM53966E3 = c19435m.m53966E("dates");
        if (c19430hM53966E3 != null) {
            arrayList3 = new ArrayList(C41064g.m123540y(c19430hM53966E3, 10));
            for (AbstractC19433k abstractC19433k3 : c19430hM53966E3) {
                String strMo53949o3 = abstractC19433k3.m53956k().m53965D("id").mo53949o();
                C19435m c19435mM53956k = abstractC19433k3.m53956k().m53965D("dateInput").m53956k();
                int iMo53946i2 = c19435mM53956k.m53965D("day").mo53946i();
                int iMo53946i3 = c19435mM53956k.m53965D("month").mo53946i();
                int iMo53946i4 = c19435mM53956k.m53965D("year").mo53946i();
                Intrinsics.m123812g(strMo53949o3);
                arrayList3.add(new DateValueInput(strMo53949o3, new DateInput(iMo53946i2, iMo53946i3, iMo53946i4)));
            }
        } else {
            arrayList3 = null;
        }
        C19430h c19430hM53966E4 = c19435m.m53966E("ranges");
        if (c19430hM53966E4 != null) {
            arrayList4 = new ArrayList(C41064g.m123540y(c19430hM53966E4, 10));
            for (AbstractC19433k abstractC19433k4 : c19430hM53966E4) {
                String strMo53949o4 = abstractC19433k4.m53956k().m53965D("id").mo53949o();
                int iMo53946i5 = abstractC19433k4.m53956k().m53965D("max").mo53946i();
                int iMo53946i6 = abstractC19433k4.m53956k().m53965D("min").mo53946i();
                Intrinsics.m123812g(strMo53949o4);
                arrayList4.add(new RangeValueInput(strMo53949o4, iMo53946i5, iMo53946i6));
            }
        } else {
            arrayList4 = null;
        }
        C19430h c19430hM53966E5 = c19435m.m53966E("selections");
        if (c19430hM53966E5 != null) {
            arrayList5 = new ArrayList(C41064g.m123540y(c19430hM53966E5, 10));
            for (AbstractC19433k abstractC19433k5 : c19430hM53966E5) {
                String strMo53949o5 = abstractC19433k5.m53956k().m53965D("id").mo53949o();
                String strMo53949o6 = abstractC19433k5.m53956k().m53965D("value").mo53949o();
                Intrinsics.m123812g(strMo53949o5);
                Intrinsics.m123812g(strMo53949o6);
                arrayList5.add(new SelectedValueInput(strMo53949o5, strMo53949o6));
            }
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new ShoppingSearchCriteriaInput(companion.m146519c(arrayList), companion.m146519c(arrayList2), companion.m146519c(arrayList3), companion.m146519c(arrayList4), companion.m146519c(arrayList5));
    }

    /* renamed from: g */
    public static final ProductShoppingCriteriaInput m63531g(String str) {
        try {
            C19435m c19435m = (C19435m) new C19427e().m53906l(str, C19435m.class);
            C19435m c19435mM53967F = c19435m != null ? c19435m.m53967F("primarySearchCriteria") : null;
            C19435m c19435mM53967F2 = c19435m != null ? c19435m.m53967F("secondaryCriteria") : null;
            PrimaryProductShoppingCriteriaInput primaryProductShoppingCriteriaInputM63529e = c19435mM53967F != null ? m63529e(c19435mM53967F) : null;
            if (primaryProductShoppingCriteriaInputM63529e == null) {
                return null;
            }
            return new ProductShoppingCriteriaInput(primaryProductShoppingCriteriaInputM63529e, c19435mM53967F2 != null ? AbstractC46506w0.INSTANCE.m146519c(m63530f(c19435mM53967F2)) : AbstractC46506w0.INSTANCE.m146517a());
        } catch (Exception unused) {
            return null;
        }
    }
}
