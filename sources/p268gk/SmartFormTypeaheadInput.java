package p268gk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTypeaheadInputField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmartFormTypeaheadInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lgk/t2;", "Lma/m0;", "", "__typename", "domainId", "inputId", "Lgk/t2$a;", "typeahead", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/t2$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "b", "g", "Lgk/t2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lgk/t2$a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gk.t2, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SmartFormTypeaheadInput implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String domainId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String inputId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Typeahead typeahead;

    /* compiled from: SmartFormTypeaheadInput.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgk/t2$a;", "", "", "__typename", "Lge/rb;", "egdsTypeaheadInputField", "<init>", "(Ljava/lang/String;Lge/rb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/rb;", "()Lge/rb;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gk.t2$a, reason: from toString */
    public static final /* data */ class Typeahead {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTypeaheadInputField egdsTypeaheadInputField;

        public Typeahead(@NotNull String __typename, @NotNull EgdsTypeaheadInputField egdsTypeaheadInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTypeaheadInputField, "egdsTypeaheadInputField");
            this.__typename = __typename;
            this.egdsTypeaheadInputField = egdsTypeaheadInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTypeaheadInputField getEgdsTypeaheadInputField() {
            return this.egdsTypeaheadInputField;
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
            if (!(other instanceof Typeahead)) {
                return false;
            }
            Typeahead typeahead = (Typeahead) other;
            return Intrinsics.m123810e(this.__typename, typeahead.__typename) && Intrinsics.m123810e(this.egdsTypeaheadInputField, typeahead.egdsTypeaheadInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTypeaheadInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "Typeahead(__typename=" + this.__typename + ", egdsTypeaheadInputField=" + this.egdsTypeaheadInputField + ")";
        }
    }

    public SmartFormTypeaheadInput(@NotNull String __typename, String str, @NotNull String inputId, @NotNull Typeahead typeahead) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(inputId, "inputId");
        Intrinsics.checkNotNullParameter(typeahead, "typeahead");
        this.__typename = __typename;
        this.domainId = str;
        this.inputId = inputId;
        this.typeahead = typeahead;
    }

    /* renamed from: a, reason: from getter */
    public final String getDomainId() {
        return this.domainId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getInputId() {
        return this.inputId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Typeahead getTypeahead() {
        return this.typeahead;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartFormTypeaheadInput)) {
            return false;
        }
        SmartFormTypeaheadInput smartFormTypeaheadInput = (SmartFormTypeaheadInput) other;
        return Intrinsics.m123810e(this.__typename, smartFormTypeaheadInput.__typename) && Intrinsics.m123810e(this.domainId, smartFormTypeaheadInput.domainId) && Intrinsics.m123810e(this.inputId, smartFormTypeaheadInput.inputId) && Intrinsics.m123810e(this.typeahead, smartFormTypeaheadInput.typeahead);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.domainId;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.inputId.hashCode()) * 31) + this.typeahead.hashCode();
    }

    @NotNull
    public String toString() {
        return "SmartFormTypeaheadInput(__typename=" + this.__typename + ", domainId=" + this.domainId + ", inputId=" + this.inputId + ", typeahead=" + this.typeahead + ")";
    }
}
