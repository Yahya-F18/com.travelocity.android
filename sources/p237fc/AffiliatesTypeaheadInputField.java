package p237fc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTypeaheadInputField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesTypeaheadInputField.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001b\u001f#\u0019\u001dB5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0019\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001d\u0010*¨\u0006+"}, m122960d2 = {"Lfc/l4;", "Lma/m0;", "Lfc/l4$a;", "clientSideSearchableSource", "Lfc/l4$b;", "input", "Lfc/l4$c;", "multiSelect", "Lfc/l4$d;", "selectionAction", "Lfc/l4$e;", "suggestionOverlay", "<init>", "(Lfc/l4$a;Lfc/l4$b;Lfc/l4$c;Lfc/l4$d;Lfc/l4$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lfc/l4$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfc/l4$a;", "e", "Lfc/l4$b;", "b", "()Lfc/l4$b;", PhoneLaunchActivity.TAG, "Lfc/l4$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lfc/l4$c;", "g", "Lfc/l4$d;", "()Lfc/l4$d;", "h", "Lfc/l4$e;", "()Lfc/l4$e;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.l4, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesTypeaheadInputField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideSearchableSource clientSideSearchableSource;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Input input;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final MultiSelect multiSelect;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final SelectionAction selectionAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final SuggestionOverlay suggestionOverlay;

    /* compiled from: AffiliatesTypeaheadInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/l4$a;", "", "", "__typename", "Lfc/i4;", "affiliatesTypeaheadClientSideSearchableSource", "<init>", "(Ljava/lang/String;Lfc/i4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/i4;", "()Lfc/i4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.l4$a, reason: from toString */
    public static final /* data */ class ClientSideSearchableSource {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesTypeaheadClientSideSearchableSource affiliatesTypeaheadClientSideSearchableSource;

        public ClientSideSearchableSource(@NotNull String __typename, @NotNull AffiliatesTypeaheadClientSideSearchableSource affiliatesTypeaheadClientSideSearchableSource) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesTypeaheadClientSideSearchableSource, "affiliatesTypeaheadClientSideSearchableSource");
            this.__typename = __typename;
            this.affiliatesTypeaheadClientSideSearchableSource = affiliatesTypeaheadClientSideSearchableSource;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesTypeaheadClientSideSearchableSource getAffiliatesTypeaheadClientSideSearchableSource() {
            return this.affiliatesTypeaheadClientSideSearchableSource;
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
            if (!(other instanceof ClientSideSearchableSource)) {
                return false;
            }
            ClientSideSearchableSource clientSideSearchableSource = (ClientSideSearchableSource) other;
            return Intrinsics.m123810e(this.__typename, clientSideSearchableSource.__typename) && Intrinsics.m123810e(this.affiliatesTypeaheadClientSideSearchableSource, clientSideSearchableSource.affiliatesTypeaheadClientSideSearchableSource);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesTypeaheadClientSideSearchableSource.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideSearchableSource(__typename=" + this.__typename + ", affiliatesTypeaheadClientSideSearchableSource=" + this.affiliatesTypeaheadClientSideSearchableSource + ")";
        }
    }

    /* compiled from: AffiliatesTypeaheadInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/l4$b;", "", "", "__typename", "Lge/rb;", "egdsTypeaheadInputField", "<init>", "(Ljava/lang/String;Lge/rb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/rb;", "()Lge/rb;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.l4$b, reason: from toString */
    public static final /* data */ class Input {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTypeaheadInputField egdsTypeaheadInputField;

        public Input(@NotNull String __typename, @NotNull EgdsTypeaheadInputField egdsTypeaheadInputField) {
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
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.m123810e(this.__typename, input.__typename) && Intrinsics.m123810e(this.egdsTypeaheadInputField, input.egdsTypeaheadInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTypeaheadInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "Input(__typename=" + this.__typename + ", egdsTypeaheadInputField=" + this.egdsTypeaheadInputField + ")";
        }
    }

    /* compiled from: AffiliatesTypeaheadInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/l4$c;", "", "", "__typename", "Lfc/u4;", "affiliatesTypeaheadMultiSelect", "<init>", "(Ljava/lang/String;Lfc/u4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/u4;", "()Lfc/u4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.l4$c, reason: from toString */
    public static final /* data */ class MultiSelect {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesTypeaheadMultiSelect affiliatesTypeaheadMultiSelect;

        public MultiSelect(@NotNull String __typename, @NotNull AffiliatesTypeaheadMultiSelect affiliatesTypeaheadMultiSelect) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesTypeaheadMultiSelect, "affiliatesTypeaheadMultiSelect");
            this.__typename = __typename;
            this.affiliatesTypeaheadMultiSelect = affiliatesTypeaheadMultiSelect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesTypeaheadMultiSelect getAffiliatesTypeaheadMultiSelect() {
            return this.affiliatesTypeaheadMultiSelect;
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
            if (!(other instanceof MultiSelect)) {
                return false;
            }
            MultiSelect multiSelect = (MultiSelect) other;
            return Intrinsics.m123810e(this.__typename, multiSelect.__typename) && Intrinsics.m123810e(this.affiliatesTypeaheadMultiSelect, multiSelect.affiliatesTypeaheadMultiSelect);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesTypeaheadMultiSelect.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiSelect(__typename=" + this.__typename + ", affiliatesTypeaheadMultiSelect=" + this.affiliatesTypeaheadMultiSelect + ")";
        }
    }

    /* compiled from: AffiliatesTypeaheadInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/l4$d;", "", "", "__typename", "Lfc/s4;", "affiliatesTypeaheadInputFieldSelectionAction", "<init>", "(Ljava/lang/String;Lfc/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/s4;", "()Lfc/s4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.l4$d, reason: from toString */
    public static final /* data */ class SelectionAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesTypeaheadInputFieldSelectionAction affiliatesTypeaheadInputFieldSelectionAction;

        public SelectionAction(@NotNull String __typename, @NotNull AffiliatesTypeaheadInputFieldSelectionAction affiliatesTypeaheadInputFieldSelectionAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesTypeaheadInputFieldSelectionAction, "affiliatesTypeaheadInputFieldSelectionAction");
            this.__typename = __typename;
            this.affiliatesTypeaheadInputFieldSelectionAction = affiliatesTypeaheadInputFieldSelectionAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesTypeaheadInputFieldSelectionAction getAffiliatesTypeaheadInputFieldSelectionAction() {
            return this.affiliatesTypeaheadInputFieldSelectionAction;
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
            if (!(other instanceof SelectionAction)) {
                return false;
            }
            SelectionAction selectionAction = (SelectionAction) other;
            return Intrinsics.m123810e(this.__typename, selectionAction.__typename) && Intrinsics.m123810e(this.affiliatesTypeaheadInputFieldSelectionAction, selectionAction.affiliatesTypeaheadInputFieldSelectionAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesTypeaheadInputFieldSelectionAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectionAction(__typename=" + this.__typename + ", affiliatesTypeaheadInputFieldSelectionAction=" + this.affiliatesTypeaheadInputFieldSelectionAction + ")";
        }
    }

    /* compiled from: AffiliatesTypeaheadInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/l4$e;", "", "", "__typename", "Lfc/j5;", "affiliatesTypeaheadSuggestionOverlayFragment", "<init>", "(Ljava/lang/String;Lfc/j5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/j5;", "()Lfc/j5;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.l4$e, reason: from toString */
    public static final /* data */ class SuggestionOverlay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesTypeaheadSuggestionOverlayFragment affiliatesTypeaheadSuggestionOverlayFragment;

        public SuggestionOverlay(@NotNull String __typename, @NotNull AffiliatesTypeaheadSuggestionOverlayFragment affiliatesTypeaheadSuggestionOverlayFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesTypeaheadSuggestionOverlayFragment, "affiliatesTypeaheadSuggestionOverlayFragment");
            this.__typename = __typename;
            this.affiliatesTypeaheadSuggestionOverlayFragment = affiliatesTypeaheadSuggestionOverlayFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesTypeaheadSuggestionOverlayFragment getAffiliatesTypeaheadSuggestionOverlayFragment() {
            return this.affiliatesTypeaheadSuggestionOverlayFragment;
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
            if (!(other instanceof SuggestionOverlay)) {
                return false;
            }
            SuggestionOverlay suggestionOverlay = (SuggestionOverlay) other;
            return Intrinsics.m123810e(this.__typename, suggestionOverlay.__typename) && Intrinsics.m123810e(this.affiliatesTypeaheadSuggestionOverlayFragment, suggestionOverlay.affiliatesTypeaheadSuggestionOverlayFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesTypeaheadSuggestionOverlayFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SuggestionOverlay(__typename=" + this.__typename + ", affiliatesTypeaheadSuggestionOverlayFragment=" + this.affiliatesTypeaheadSuggestionOverlayFragment + ")";
        }
    }

    public AffiliatesTypeaheadInputField(ClientSideSearchableSource clientSideSearchableSource, @NotNull Input input, MultiSelect multiSelect, @NotNull SelectionAction selectionAction, SuggestionOverlay suggestionOverlay) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(selectionAction, "selectionAction");
        this.clientSideSearchableSource = clientSideSearchableSource;
        this.input = input;
        this.multiSelect = multiSelect;
        this.selectionAction = selectionAction;
        this.suggestionOverlay = suggestionOverlay;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideSearchableSource getClientSideSearchableSource() {
        return this.clientSideSearchableSource;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Input getInput() {
        return this.input;
    }

    /* renamed from: c, reason: from getter */
    public final MultiSelect getMultiSelect() {
        return this.multiSelect;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SelectionAction getSelectionAction() {
        return this.selectionAction;
    }

    /* renamed from: e, reason: from getter */
    public final SuggestionOverlay getSuggestionOverlay() {
        return this.suggestionOverlay;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesTypeaheadInputField)) {
            return false;
        }
        AffiliatesTypeaheadInputField affiliatesTypeaheadInputField = (AffiliatesTypeaheadInputField) other;
        return Intrinsics.m123810e(this.clientSideSearchableSource, affiliatesTypeaheadInputField.clientSideSearchableSource) && Intrinsics.m123810e(this.input, affiliatesTypeaheadInputField.input) && Intrinsics.m123810e(this.multiSelect, affiliatesTypeaheadInputField.multiSelect) && Intrinsics.m123810e(this.selectionAction, affiliatesTypeaheadInputField.selectionAction) && Intrinsics.m123810e(this.suggestionOverlay, affiliatesTypeaheadInputField.suggestionOverlay);
    }

    public int hashCode() {
        ClientSideSearchableSource clientSideSearchableSource = this.clientSideSearchableSource;
        int iHashCode = (((clientSideSearchableSource == null ? 0 : clientSideSearchableSource.hashCode()) * 31) + this.input.hashCode()) * 31;
        MultiSelect multiSelect = this.multiSelect;
        int iHashCode2 = (((iHashCode + (multiSelect == null ? 0 : multiSelect.hashCode())) * 31) + this.selectionAction.hashCode()) * 31;
        SuggestionOverlay suggestionOverlay = this.suggestionOverlay;
        return iHashCode2 + (suggestionOverlay != null ? suggestionOverlay.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AffiliatesTypeaheadInputField(clientSideSearchableSource=" + this.clientSideSearchableSource + ", input=" + this.input + ", multiSelect=" + this.multiSelect + ", selectionAction=" + this.selectionAction + ", suggestionOverlay=" + this.suggestionOverlay + ")";
    }
}
