package ex1;

import bx1.NoDealAction;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsParagraph;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import yw1.DealDiscoveryResultInput;

/* compiled from: NoDealsContainer.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b \u0010\"R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b#\u0010\"R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lex1/m1;", "", "", "heading", "Lbx1/a;", "action", "", "Lge/i6;", "description", "Llq/fi;", "graphics", "Lke/l;", "impression", "Lyw1/d;", "dealSearchCriteriaInput", "<init>", "(Ljava/lang/String;Lbx1/a;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lyw1/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lbx1/a;", "()Lbx1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "e", PhoneLaunchActivity.TAG, "Lyw1/d;", "getDealSearchCriteriaInput", "()Lyw1/d;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ex1.m1, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class NoDealContent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final NoDealAction action;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<EgdsParagraph> description;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<UIGraphicFragment> graphics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<ClientSideAnalytics> impression;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final DealDiscoveryResultInput dealSearchCriteriaInput;

    public NoDealContent(@NotNull String heading, NoDealAction noDealAction, List<EgdsParagraph> list, List<UIGraphicFragment> list2, List<ClientSideAnalytics> list3, DealDiscoveryResultInput dealDiscoveryResultInput) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        this.heading = heading;
        this.action = noDealAction;
        this.description = list;
        this.graphics = list2;
        this.impression = list3;
        this.dealSearchCriteriaInput = dealDiscoveryResultInput;
    }

    /* renamed from: a, reason: from getter */
    public final NoDealAction getAction() {
        return this.action;
    }

    /* renamed from: b */
    public final List<EgdsParagraph> m76769b() {
        return this.description;
    }

    /* renamed from: c */
    public final List<UIGraphicFragment> m76770c() {
        return this.graphics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: e */
    public final List<ClientSideAnalytics> m76772e() {
        return this.impression;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoDealContent)) {
            return false;
        }
        NoDealContent noDealContent = (NoDealContent) other;
        return Intrinsics.m123810e(this.heading, noDealContent.heading) && Intrinsics.m123810e(this.action, noDealContent.action) && Intrinsics.m123810e(this.description, noDealContent.description) && Intrinsics.m123810e(this.graphics, noDealContent.graphics) && Intrinsics.m123810e(this.impression, noDealContent.impression) && Intrinsics.m123810e(this.dealSearchCriteriaInput, noDealContent.dealSearchCriteriaInput);
    }

    public int hashCode() {
        int iHashCode = this.heading.hashCode() * 31;
        NoDealAction noDealAction = this.action;
        int iHashCode2 = (iHashCode + (noDealAction == null ? 0 : noDealAction.hashCode())) * 31;
        List<EgdsParagraph> list = this.description;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<UIGraphicFragment> list2 = this.graphics;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ClientSideAnalytics> list3 = this.impression;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        DealDiscoveryResultInput dealDiscoveryResultInput = this.dealSearchCriteriaInput;
        return iHashCode5 + (dealDiscoveryResultInput != null ? dealDiscoveryResultInput.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NoDealContent(heading=" + this.heading + ", action=" + this.action + ", description=" + this.description + ", graphics=" + this.graphics + ", impression=" + this.impression + ", dealSearchCriteriaInput=" + this.dealSearchCriteriaInput + ")";
    }
}
