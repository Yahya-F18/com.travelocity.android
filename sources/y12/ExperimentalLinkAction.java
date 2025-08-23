package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.uq4;
import org.jetbrains.annotations.NotNull;

/* compiled from: InfoSectionConfig.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\r¨\u0006#"}, m122960d2 = {"Ly12/q;", "", "Ly12/g;", "clickEvent", "Ly12/r;", "modal", "Lmd0/uq4;", "target", "", "url", "<init>", "(Ly12/g;Ly12/r;Lmd0/uq4;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly12/g;", "getClickEvent", "()Ly12/g;", "b", "Ly12/r;", "()Ly12/r;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/uq4;", "getTarget", "()Lmd0/uq4;", "d", "Ljava/lang/String;", "getUrl", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.q, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ExperimentalLinkAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clickEvent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ExperimentalModal modal;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final uq4 target;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String url;

    public ExperimentalLinkAction(ClientSideAnalytics c84624g, ExperimentalModal experimentalModal, uq4 uq4Var, String str) {
        this.clickEvent = c84624g;
        this.modal = experimentalModal;
        this.target = uq4Var;
        this.url = str;
    }

    /* renamed from: a, reason: from getter */
    public final ExperimentalModal getModal() {
        return this.modal;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperimentalLinkAction)) {
            return false;
        }
        ExperimentalLinkAction experimentalLinkAction = (ExperimentalLinkAction) other;
        return Intrinsics.m123810e(this.clickEvent, experimentalLinkAction.clickEvent) && Intrinsics.m123810e(this.modal, experimentalLinkAction.modal) && this.target == experimentalLinkAction.target && Intrinsics.m123810e(this.url, experimentalLinkAction.url);
    }

    public int hashCode() {
        ClientSideAnalytics c84624g = this.clickEvent;
        int iHashCode = (c84624g == null ? 0 : c84624g.hashCode()) * 31;
        ExperimentalModal experimentalModal = this.modal;
        int iHashCode2 = (iHashCode + (experimentalModal == null ? 0 : experimentalModal.hashCode())) * 31;
        uq4 uq4Var = this.target;
        int iHashCode3 = (iHashCode2 + (uq4Var == null ? 0 : uq4Var.hashCode())) * 31;
        String str = this.url;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperimentalLinkAction(clickEvent=" + this.clickEvent + ", modal=" + this.modal + ", target=" + this.target + ", url=" + this.url + ")";
    }
}
