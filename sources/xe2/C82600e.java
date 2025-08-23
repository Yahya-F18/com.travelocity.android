package xe2;

import a30.CriteriaUpdateAction;
import a30.SponsoredContentClickAction;
import cd2.AbstractC7918j1;
import cd2.C7963u;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import l10.ShoppingSearchCriteriaFragment;
import ma.AbstractC46506w0;
import md0.cm3;
import org.jetbrains.annotations.NotNull;
import vr2.SponsoredContentAdData;

/* compiled from: SponsoredContentClickHandler.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\u001aA\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\u0003*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0012\u001a\u00020\u0003*\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lmd0/cm3;", "productType", "Lkotlin/Function1;", "Lcd2/j1;", "", "onInteraction", "La30/d;", "clickAction", "Lvr2/a;", "adData", "b", "(Lmd0/cm3;Lkotlin/jvm/functions/Function1;La30/d;Lvr2/a;)V", "La30/a;", "d", "(La30/a;)Lcd2/j1;", "Lke/s3;", "e", "(Lke/s3;)Lcd2/j1;", PhoneLaunchActivity.TAG, "(Lvr2/a;)Lcd2/j1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La30/d;)Ljava/lang/Object;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xe2.e */
/* loaded from: classes19.dex */
public final class C82600e {

    /* compiled from: SponsoredContentClickHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe2.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f340960a;

        static {
            int[] iArr = new int[cm3.values().length];
            try {
                iArr[cm3.f189269i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[cm3.f189272l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[cm3.f189274n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[cm3.f189275o.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f340960a = iArr;
        }
    }

    /* renamed from: a */
    public static final Object m260910a(SponsoredContentClickAction sponsoredContentClickAction) {
        SponsoredContentClickAction.OnUILinkAction onUILinkAction;
        SponsoredContentClickAction.OnCriteriaUpdateAction onCriteriaUpdateAction;
        CriteriaUpdateAction criteriaUpdateAction;
        if (sponsoredContentClickAction != null && (onCriteriaUpdateAction = sponsoredContentClickAction.getOnCriteriaUpdateAction()) != null && (criteriaUpdateAction = onCriteriaUpdateAction.getCriteriaUpdateAction()) != null) {
            return criteriaUpdateAction;
        }
        if (sponsoredContentClickAction == null || (onUILinkAction = sponsoredContentClickAction.getOnUILinkAction()) == null) {
            return null;
        }
        return onUILinkAction.getUiLinkAction();
    }

    /* renamed from: b */
    public static final void m260911b(@NotNull cm3 productType, @NotNull Function1<? super AbstractC7918j1, Unit> onInteraction, SponsoredContentClickAction sponsoredContentClickAction, SponsoredContentAdData sponsoredContentAdData) {
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(onInteraction, "onInteraction");
        int i14 = a.f340960a[productType.ordinal()];
        AbstractC7918j1 abstractC7918j1M260914e = null;
        if (i14 == 1) {
            Object objM260910a = m260910a(sponsoredContentClickAction);
            if (objM260910a instanceof CriteriaUpdateAction) {
                abstractC7918j1M260914e = m260913d((CriteriaUpdateAction) objM260910a);
            } else if (objM260910a instanceof UiLinkAction) {
                abstractC7918j1M260914e = m260914e((UiLinkAction) objM260910a);
            }
        } else if ((i14 == 2 || i14 == 3 || i14 == 4) && sponsoredContentAdData != null) {
            abstractC7918j1M260914e = m260915f(sponsoredContentAdData);
        }
        if (abstractC7918j1M260914e != null) {
            onInteraction.invoke(abstractC7918j1M260914e);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m260912c(cm3 cm3Var, Function1 function1, SponsoredContentClickAction sponsoredContentClickAction, SponsoredContentAdData sponsoredContentAdData, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            sponsoredContentClickAction = null;
        }
        if ((i14 & 8) != 0) {
            sponsoredContentAdData = null;
        }
        m260911b(cm3Var, function1, sponsoredContentClickAction, sponsoredContentAdData);
    }

    /* renamed from: d */
    public static final AbstractC7918j1 m260913d(CriteriaUpdateAction criteriaUpdateAction) {
        ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment;
        CriteriaUpdateAction.SecondaryCriteria secondaryCriteria = criteriaUpdateAction.getSecondaryCriteria();
        if (secondaryCriteria == null || (shoppingSearchCriteriaFragment = secondaryCriteria.getShoppingSearchCriteriaFragment()) == null) {
            return null;
        }
        return new AbstractC7918j1.f0(AbstractC46506w0.INSTANCE.m146518b(C7963u.m32763H(shoppingSearchCriteriaFragment)));
    }

    /* renamed from: e */
    public static final AbstractC7918j1 m260914e(UiLinkAction uiLinkAction) {
        return new AbstractC7918j1.r(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(uiLinkAction.getResource().getUri().getValue()), null, 2, null));
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC7918j1 m260915f(@NotNull SponsoredContentAdData sponsoredContentAdData) {
        Intrinsics.checkNotNullParameter(sponsoredContentAdData, "<this>");
        return new AbstractC7918j1.a(sponsoredContentAdData);
    }
}
