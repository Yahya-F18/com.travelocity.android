package bx1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsParagraph;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xc0;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import yw1.DealDiscoveryResultInput;

/* compiled from: NoDealResultData.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\u001f\u0010'R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\"\u0010*R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010)\u001a\u0004\b(\u0010*R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n8\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b+\u0010*¨\u0006,"}, m122960d2 = {"Lbx1/c;", "", "", "heading", "Lbx1/a;", "action", "Lmd0/xc0;", "errorStateId", "Lyw1/d;", "dealSearchCriteriaInput", "", "Lge/i6;", "description", "Llq/fi;", "graphics", "Lke/l;", "impression", "<init>", "(Ljava/lang/String;Lbx1/a;Lmd0/xc0;Lyw1/d;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Lbx1/a;", "()Lbx1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/xc0;", "d", "()Lmd0/xc0;", "Lyw1/d;", "()Lyw1/d;", "e", "Ljava/util/List;", "()Ljava/util/List;", "g", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bx1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class NoDealResultData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final NoDealAction action;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final xc0 errorStateId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DealDiscoveryResultInput dealSearchCriteriaInput;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<EgdsParagraph> description;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<UIGraphicFragment> graphics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ClientSideAnalytics> impression;

    public NoDealResultData(@NotNull String heading, NoDealAction noDealAction, @NotNull xc0 errorStateId, DealDiscoveryResultInput dealDiscoveryResultInput, List<EgdsParagraph> list, List<UIGraphicFragment> list2, @NotNull List<ClientSideAnalytics> impression) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(errorStateId, "errorStateId");
        Intrinsics.checkNotNullParameter(impression, "impression");
        this.heading = heading;
        this.action = noDealAction;
        this.errorStateId = errorStateId;
        this.dealSearchCriteriaInput = dealDiscoveryResultInput;
        this.description = list;
        this.graphics = list2;
        this.impression = impression;
    }

    /* renamed from: a, reason: from getter */
    public final NoDealAction getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final DealDiscoveryResultInput getDealSearchCriteriaInput() {
        return this.dealSearchCriteriaInput;
    }

    /* renamed from: c */
    public final List<EgdsParagraph> m30427c() {
        return this.description;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final xc0 getErrorStateId() {
        return this.errorStateId;
    }

    /* renamed from: e */
    public final List<UIGraphicFragment> m30429e() {
        return this.graphics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoDealResultData)) {
            return false;
        }
        NoDealResultData noDealResultData = (NoDealResultData) other;
        return Intrinsics.m123810e(this.heading, noDealResultData.heading) && Intrinsics.m123810e(this.action, noDealResultData.action) && this.errorStateId == noDealResultData.errorStateId && Intrinsics.m123810e(this.dealSearchCriteriaInput, noDealResultData.dealSearchCriteriaInput) && Intrinsics.m123810e(this.description, noDealResultData.description) && Intrinsics.m123810e(this.graphics, noDealResultData.graphics) && Intrinsics.m123810e(this.impression, noDealResultData.impression);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: g */
    public final List<ClientSideAnalytics> m30431g() {
        return this.impression;
    }

    public int hashCode() {
        int iHashCode = this.heading.hashCode() * 31;
        NoDealAction noDealAction = this.action;
        int iHashCode2 = (((iHashCode + (noDealAction == null ? 0 : noDealAction.hashCode())) * 31) + this.errorStateId.hashCode()) * 31;
        DealDiscoveryResultInput dealDiscoveryResultInput = this.dealSearchCriteriaInput;
        int iHashCode3 = (iHashCode2 + (dealDiscoveryResultInput == null ? 0 : dealDiscoveryResultInput.hashCode())) * 31;
        List<EgdsParagraph> list = this.description;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<UIGraphicFragment> list2 = this.graphics;
        return ((iHashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.impression.hashCode();
    }

    @NotNull
    public String toString() {
        return "NoDealResultData(heading=" + this.heading + ", action=" + this.action + ", errorStateId=" + this.errorStateId + ", dealSearchCriteriaInput=" + this.dealSearchCriteriaInput + ", description=" + this.description + ", graphics=" + this.graphics + ", impression=" + this.impression + ")";
    }
}
