package kc2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PropertySearchCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertySearchCriteriaInputExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lmd0/w23;", "", "b", "(Lmd0/w23;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/w23;)Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kc2.b */
/* loaded from: classes19.dex */
public final class C40107b {
    /* renamed from: a */
    public static final boolean m120429a(@NotNull PropertySearchCriteriaInput propertySearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(propertySearchCriteriaInput, "<this>");
        return propertySearchCriteriaInput.getPrimary().m153515c().m146515a() != null;
    }

    /* renamed from: b */
    public static final boolean m120430b(@NotNull PropertySearchCriteriaInput propertySearchCriteriaInput) {
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        Intrinsics.checkNotNullParameter(propertySearchCriteriaInput, "<this>");
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = propertySearchCriteriaInput.m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a != null && (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a.m150482g()) != null && (listM146515a = abstractC46506w0M150482g.m146515a()) != null) {
            List<SelectedValueInput> list = listM146515a;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            for (SelectedValueInput selectedValueInput : list) {
                if (Intrinsics.m123810e(selectedValueInput.getId(), "useRewards") && Intrinsics.m123810e(selectedValueInput.getValue(), Constants.SHOP_WITH_POINTS)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public static final String m120431c(@NotNull PropertySearchCriteriaInput propertySearchCriteriaInput) {
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        Object next;
        Intrinsics.checkNotNullParameter(propertySearchCriteriaInput, "<this>");
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = propertySearchCriteriaInput.m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a != null && (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a.m150482g()) != null && (listM146515a = abstractC46506w0M150482g.m146515a()) != null) {
            Iterator<T> it = listM146515a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((SelectedValueInput) next).getId(), "searchId")) {
                    break;
                }
            }
            SelectedValueInput selectedValueInput = (SelectedValueInput) next;
            if (selectedValueInput != null) {
                return selectedValueInput.getValue();
            }
        }
        return null;
    }
}
