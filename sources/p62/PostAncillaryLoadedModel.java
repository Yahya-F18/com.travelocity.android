package p62;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightsAncillaryCriteriaInput;
import org.jetbrains.annotations.NotNull;
import q22.AncillaryCardActions;

/* compiled from: PostAncillaryLoadedModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR.\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b \u0010+\"\u0004\b,\u0010-R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010*\u001a\u0004\b\u001a\u0010+\"\u0004\b.\u0010-R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010/\u001a\u0004\b)\u00100\"\u0004\b1\u00102R$\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010/\u001a\u0004\b#\u00100\"\u0004\b3\u00102¨\u00064"}, m122960d2 = {"Lp62/f;", "", "Lkotlin/Function0;", "", "titleBackButtonAction", "refreshMutationAction", "Lkotlin/Function1;", "", "urlLoadedErrorAction", "Lq22/f;", "ancillaryCardSeatActions", "ancillaryCardBagActions", "Lmd0/b01;", "flightsAncillaryCriteriaSeatInput", "flightsAncillaryCriteriaBagInput", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lq22/f;Lq22/f;Lmd0/b01;Lmd0/b01;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function0;", PhoneLaunchActivity.TAG, "()Lkotlin/jvm/functions/Function0;", "setTitleBackButtonAction", "(Lkotlin/jvm/functions/Function0;)V", "b", "e", "setRefreshMutationAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "setUrlLoadedErrorAction", "(Lkotlin/jvm/functions/Function1;)V", "d", "Lq22/f;", "()Lq22/f;", "setAncillaryCardSeatActions", "(Lq22/f;)V", "setAncillaryCardBagActions", "Lmd0/b01;", "()Lmd0/b01;", "setFlightsAncillaryCriteriaSeatInput", "(Lmd0/b01;)V", "setFlightsAncillaryCriteriaBagInput", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p62.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PostAncillaryLoadedModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public Function0<Unit> titleBackButtonAction;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public Function0<Unit> refreshMutationAction;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public Function1<? super String, Unit> urlLoadedErrorAction;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public AncillaryCardActions ancillaryCardSeatActions;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public AncillaryCardActions ancillaryCardBagActions;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public FlightsAncillaryCriteriaInput flightsAncillaryCriteriaSeatInput;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public FlightsAncillaryCriteriaInput flightsAncillaryCriteriaBagInput;

    public PostAncillaryLoadedModel(@NotNull Function0<Unit> titleBackButtonAction, @NotNull Function0<Unit> refreshMutationAction, @NotNull Function1<? super String, Unit> urlLoadedErrorAction, @NotNull AncillaryCardActions ancillaryCardSeatActions, @NotNull AncillaryCardActions ancillaryCardBagActions, FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput2) {
        Intrinsics.checkNotNullParameter(titleBackButtonAction, "titleBackButtonAction");
        Intrinsics.checkNotNullParameter(refreshMutationAction, "refreshMutationAction");
        Intrinsics.checkNotNullParameter(urlLoadedErrorAction, "urlLoadedErrorAction");
        Intrinsics.checkNotNullParameter(ancillaryCardSeatActions, "ancillaryCardSeatActions");
        Intrinsics.checkNotNullParameter(ancillaryCardBagActions, "ancillaryCardBagActions");
        this.titleBackButtonAction = titleBackButtonAction;
        this.refreshMutationAction = refreshMutationAction;
        this.urlLoadedErrorAction = urlLoadedErrorAction;
        this.ancillaryCardSeatActions = ancillaryCardSeatActions;
        this.ancillaryCardBagActions = ancillaryCardBagActions;
        this.flightsAncillaryCriteriaSeatInput = flightsAncillaryCriteriaInput;
        this.flightsAncillaryCriteriaBagInput = flightsAncillaryCriteriaInput2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AncillaryCardActions getAncillaryCardBagActions() {
        return this.ancillaryCardBagActions;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AncillaryCardActions getAncillaryCardSeatActions() {
        return this.ancillaryCardSeatActions;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsAncillaryCriteriaInput getFlightsAncillaryCriteriaBagInput() {
        return this.flightsAncillaryCriteriaBagInput;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsAncillaryCriteriaInput getFlightsAncillaryCriteriaSeatInput() {
        return this.flightsAncillaryCriteriaSeatInput;
    }

    @NotNull
    /* renamed from: e */
    public final Function0<Unit> m186574e() {
        return this.refreshMutationAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostAncillaryLoadedModel)) {
            return false;
        }
        PostAncillaryLoadedModel postAncillaryLoadedModel = (PostAncillaryLoadedModel) other;
        return Intrinsics.m123810e(this.titleBackButtonAction, postAncillaryLoadedModel.titleBackButtonAction) && Intrinsics.m123810e(this.refreshMutationAction, postAncillaryLoadedModel.refreshMutationAction) && Intrinsics.m123810e(this.urlLoadedErrorAction, postAncillaryLoadedModel.urlLoadedErrorAction) && Intrinsics.m123810e(this.ancillaryCardSeatActions, postAncillaryLoadedModel.ancillaryCardSeatActions) && Intrinsics.m123810e(this.ancillaryCardBagActions, postAncillaryLoadedModel.ancillaryCardBagActions) && Intrinsics.m123810e(this.flightsAncillaryCriteriaSeatInput, postAncillaryLoadedModel.flightsAncillaryCriteriaSeatInput) && Intrinsics.m123810e(this.flightsAncillaryCriteriaBagInput, postAncillaryLoadedModel.flightsAncillaryCriteriaBagInput);
    }

    @NotNull
    /* renamed from: f */
    public final Function0<Unit> m186575f() {
        return this.titleBackButtonAction;
    }

    @NotNull
    /* renamed from: g */
    public final Function1<String, Unit> m186576g() {
        return this.urlLoadedErrorAction;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.titleBackButtonAction.hashCode() * 31) + this.refreshMutationAction.hashCode()) * 31) + this.urlLoadedErrorAction.hashCode()) * 31) + this.ancillaryCardSeatActions.hashCode()) * 31) + this.ancillaryCardBagActions.hashCode()) * 31;
        FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput = this.flightsAncillaryCriteriaSeatInput;
        int iHashCode2 = (iHashCode + (flightsAncillaryCriteriaInput == null ? 0 : flightsAncillaryCriteriaInput.hashCode())) * 31;
        FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput2 = this.flightsAncillaryCriteriaBagInput;
        return iHashCode2 + (flightsAncillaryCriteriaInput2 != null ? flightsAncillaryCriteriaInput2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PostAncillaryLoadedModel(titleBackButtonAction=" + this.titleBackButtonAction + ", refreshMutationAction=" + this.refreshMutationAction + ", urlLoadedErrorAction=" + this.urlLoadedErrorAction + ", ancillaryCardSeatActions=" + this.ancillaryCardSeatActions + ", ancillaryCardBagActions=" + this.ancillaryCardBagActions + ", flightsAncillaryCriteriaSeatInput=" + this.flightsAncillaryCriteriaSeatInput + ", flightsAncillaryCriteriaBagInput=" + this.flightsAncillaryCriteriaBagInput + ")";
    }
}
