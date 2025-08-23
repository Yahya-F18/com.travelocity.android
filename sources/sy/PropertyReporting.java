package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p813zj.DirectFeedbackCallToAction;

/* compiled from: PropertyReporting.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0015\u0013B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lsy/pn;", "Lma/m0;", "Lsy/pn$b;", "directFeedback", "<init>", "(Lsy/pn$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsy/pn$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsy/pn$b;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.pn, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertyReporting implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DirectFeedback directFeedback;

    /* compiled from: PropertyReporting.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/pn$a;", "", "", "__typename", "Lzj/w;", "directFeedbackCallToAction", "<init>", "(Ljava/lang/String;Lzj/w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/w;", "()Lzj/w;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.pn$a, reason: from toString */
    public static final /* data */ class CallToAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DirectFeedbackCallToAction directFeedbackCallToAction;

        public CallToAction(@NotNull String __typename, @NotNull DirectFeedbackCallToAction directFeedbackCallToAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(directFeedbackCallToAction, "directFeedbackCallToAction");
            this.__typename = __typename;
            this.directFeedbackCallToAction = directFeedbackCallToAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DirectFeedbackCallToAction getDirectFeedbackCallToAction() {
            return this.directFeedbackCallToAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CallToAction)) {
                return false;
            }
            CallToAction callToAction = (CallToAction) other;
            return Intrinsics.m123810e(this.__typename, callToAction.__typename) && Intrinsics.m123810e(this.directFeedbackCallToAction, callToAction.directFeedbackCallToAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.directFeedbackCallToAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "CallToAction(__typename=" + this.__typename + ", directFeedbackCallToAction=" + this.directFeedbackCallToAction + ")";
        }
    }

    /* compiled from: PropertyReporting.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/pn$b;", "", "", "__typename", "Lsy/pn$a;", "callToAction", "<init>", "(Ljava/lang/String;Lsy/pn$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/pn$a;", "()Lsy/pn$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.pn$b, reason: from toString */
    public static final /* data */ class DirectFeedback {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CallToAction callToAction;

        public DirectFeedback(@NotNull String __typename, @NotNull CallToAction callToAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(callToAction, "callToAction");
            this.__typename = __typename;
            this.callToAction = callToAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CallToAction getCallToAction() {
            return this.callToAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DirectFeedback)) {
                return false;
            }
            DirectFeedback directFeedback = (DirectFeedback) other;
            return Intrinsics.m123810e(this.__typename, directFeedback.__typename) && Intrinsics.m123810e(this.callToAction, directFeedback.callToAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.callToAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "DirectFeedback(__typename=" + this.__typename + ", callToAction=" + this.callToAction + ")";
        }
    }

    public PropertyReporting(DirectFeedback directFeedback) {
        this.directFeedback = directFeedback;
    }

    /* renamed from: a, reason: from getter */
    public final DirectFeedback getDirectFeedback() {
        return this.directFeedback;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PropertyReporting) && Intrinsics.m123810e(this.directFeedback, ((PropertyReporting) other).directFeedback);
    }

    public int hashCode() {
        DirectFeedback directFeedback = this.directFeedback;
        if (directFeedback == null) {
            return 0;
        }
        return directFeedback.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyReporting(directFeedback=" + this.directFeedback + ")";
    }
}
