package ci1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.Offers;

/* compiled from: LXOfferComponentResult.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lci1/v;", "", "Lci1/b;", "onActivityTravelerSelectorDialog", "Lci1/a;", "onActivityRadioGroupDialog", "Lwk/cb$s;", "onActivityOfferSelectionGraphicText", "<init>", "(Lci1/b;Lci1/a;Lwk/cb$s;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lci1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lci1/b;", "b", "Lci1/a;", "()Lci1/a;", "Lwk/cb$s;", "()Lwk/cb$s;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ci1.v, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class Selection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ActivityTravelerSelectorDialog onActivityTravelerSelectorDialog;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityRadioGroupDialog onActivityRadioGroupDialog;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Offers.OnActivityOfferSelectionGraphicText onActivityOfferSelectionGraphicText;

    public Selection(ActivityTravelerSelectorDialog c8226b, ActivityRadioGroupDialog c8225a, Offers.OnActivityOfferSelectionGraphicText sVar) {
        this.onActivityTravelerSelectorDialog = c8226b;
        this.onActivityRadioGroupDialog = c8225a;
        this.onActivityOfferSelectionGraphicText = sVar;
    }

    /* renamed from: a, reason: from getter */
    public final Offers.OnActivityOfferSelectionGraphicText getOnActivityOfferSelectionGraphicText() {
        return this.onActivityOfferSelectionGraphicText;
    }

    /* renamed from: b, reason: from getter */
    public final ActivityRadioGroupDialog getOnActivityRadioGroupDialog() {
        return this.onActivityRadioGroupDialog;
    }

    /* renamed from: c, reason: from getter */
    public final ActivityTravelerSelectorDialog getOnActivityTravelerSelectorDialog() {
        return this.onActivityTravelerSelectorDialog;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Selection)) {
            return false;
        }
        Selection selection = (Selection) other;
        return Intrinsics.m123810e(this.onActivityTravelerSelectorDialog, selection.onActivityTravelerSelectorDialog) && Intrinsics.m123810e(this.onActivityRadioGroupDialog, selection.onActivityRadioGroupDialog) && Intrinsics.m123810e(this.onActivityOfferSelectionGraphicText, selection.onActivityOfferSelectionGraphicText);
    }

    public int hashCode() {
        ActivityTravelerSelectorDialog c8226b = this.onActivityTravelerSelectorDialog;
        int iHashCode = (c8226b == null ? 0 : c8226b.hashCode()) * 31;
        ActivityRadioGroupDialog c8225a = this.onActivityRadioGroupDialog;
        int iHashCode2 = (iHashCode + (c8225a == null ? 0 : c8225a.hashCode())) * 31;
        Offers.OnActivityOfferSelectionGraphicText sVar = this.onActivityOfferSelectionGraphicText;
        return iHashCode2 + (sVar != null ? sVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Selection(onActivityTravelerSelectorDialog=" + this.onActivityTravelerSelectorDialog + ", onActivityRadioGroupDialog=" + this.onActivityRadioGroupDialog + ", onActivityOfferSelectionGraphicText=" + this.onActivityOfferSelectionGraphicText + ")";
    }
}
