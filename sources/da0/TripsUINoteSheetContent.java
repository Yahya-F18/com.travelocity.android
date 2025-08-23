package da0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicSelect;
import i50.TripsUIMessagingCard;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUINoteSheetContent.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001b\u001f#\u0019\u001dB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0019\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001d\u0010*¨\u0006+"}, m122960d2 = {"Lda0/n;", "Lma/m0;", "Lda0/n$a;", "date", "Lda0/n$b;", "disclaimer", "Lda0/n$c;", "note", "Lda0/n$d;", "submitButton", "Lda0/n$e;", "time", "<init>", "(Lda0/n$a;Lda0/n$b;Lda0/n$c;Lda0/n$d;Lda0/n$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lda0/n$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lda0/n$a;", "e", "Lda0/n$b;", "b", "()Lda0/n$b;", PhoneLaunchActivity.TAG, "Lda0/n$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lda0/n$c;", "g", "Lda0/n$d;", "()Lda0/n$d;", "h", "Lda0/n$e;", "()Lda0/n$e;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: da0.n, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUINoteSheetContent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Date date;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Disclaimer disclaimer;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Note note;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final SubmitButton submitButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Time time;

    /* compiled from: TripsUINoteSheetContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lda0/n$a;", "", "", "__typename", "Lge/v0;", "egdsBasicSelect", "<init>", "(Ljava/lang/String;Lge/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/v0;", "()Lge/v0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: da0.n$a, reason: from toString */
    public static final /* data */ class Date {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBasicSelect egdsBasicSelect;

        public Date(@NotNull String __typename, @NotNull EgdsBasicSelect egdsBasicSelect) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBasicSelect, "egdsBasicSelect");
            this.__typename = __typename;
            this.egdsBasicSelect = egdsBasicSelect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBasicSelect getEgdsBasicSelect() {
            return this.egdsBasicSelect;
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
            if (!(other instanceof Date)) {
                return false;
            }
            Date date = (Date) other;
            return Intrinsics.m123810e(this.__typename, date.__typename) && Intrinsics.m123810e(this.egdsBasicSelect, date.egdsBasicSelect);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBasicSelect.hashCode();
        }

        @NotNull
        public String toString() {
            return "Date(__typename=" + this.__typename + ", egdsBasicSelect=" + this.egdsBasicSelect + ")";
        }
    }

    /* compiled from: TripsUINoteSheetContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lda0/n$b;", "", "", "__typename", "Li50/h;", "tripsUIMessagingCard", "<init>", "(Ljava/lang/String;Li50/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Li50/h;", "()Li50/h;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: da0.n$b, reason: from toString */
    public static final /* data */ class Disclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIMessagingCard tripsUIMessagingCard;

        public Disclaimer(@NotNull String __typename, @NotNull TripsUIMessagingCard tripsUIMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIMessagingCard, "tripsUIMessagingCard");
            this.__typename = __typename;
            this.tripsUIMessagingCard = tripsUIMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIMessagingCard getTripsUIMessagingCard() {
            return this.tripsUIMessagingCard;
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
            if (!(other instanceof Disclaimer)) {
                return false;
            }
            Disclaimer disclaimer = (Disclaimer) other;
            return Intrinsics.m123810e(this.__typename, disclaimer.__typename) && Intrinsics.m123810e(this.tripsUIMessagingCard, disclaimer.tripsUIMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Disclaimer(__typename=" + this.__typename + ", tripsUIMessagingCard=" + this.tripsUIMessagingCard + ")";
        }
    }

    /* compiled from: TripsUINoteSheetContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lda0/n$c;", "", "", "__typename", "Lda0/h0;", "tripsUITextAreaInputField", "<init>", "(Ljava/lang/String;Lda0/h0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lda0/h0;", "()Lda0/h0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: da0.n$c, reason: from toString */
    public static final /* data */ class Note {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUITextAreaInputField tripsUITextAreaInputField;

        public Note(@NotNull String __typename, @NotNull TripsUITextAreaInputField tripsUITextAreaInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUITextAreaInputField, "tripsUITextAreaInputField");
            this.__typename = __typename;
            this.tripsUITextAreaInputField = tripsUITextAreaInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUITextAreaInputField getTripsUITextAreaInputField() {
            return this.tripsUITextAreaInputField;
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
            if (!(other instanceof Note)) {
                return false;
            }
            Note note = (Note) other;
            return Intrinsics.m123810e(this.__typename, note.__typename) && Intrinsics.m123810e(this.tripsUITextAreaInputField, note.tripsUITextAreaInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUITextAreaInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "Note(__typename=" + this.__typename + ", tripsUITextAreaInputField=" + this.tripsUITextAreaInputField + ")";
        }
    }

    /* compiled from: TripsUINoteSheetContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lda0/n$d;", "", "", "__typename", "Lda0/a0;", "tripsUINoteSheetSubmitButton", "<init>", "(Ljava/lang/String;Lda0/a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lda0/a0;", "()Lda0/a0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: da0.n$d, reason: from toString */
    public static final /* data */ class SubmitButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUINoteSheetSubmitButton tripsUINoteSheetSubmitButton;

        public SubmitButton(@NotNull String __typename, @NotNull TripsUINoteSheetSubmitButton tripsUINoteSheetSubmitButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUINoteSheetSubmitButton, "tripsUINoteSheetSubmitButton");
            this.__typename = __typename;
            this.tripsUINoteSheetSubmitButton = tripsUINoteSheetSubmitButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUINoteSheetSubmitButton getTripsUINoteSheetSubmitButton() {
            return this.tripsUINoteSheetSubmitButton;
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
            if (!(other instanceof SubmitButton)) {
                return false;
            }
            SubmitButton submitButton = (SubmitButton) other;
            return Intrinsics.m123810e(this.__typename, submitButton.__typename) && Intrinsics.m123810e(this.tripsUINoteSheetSubmitButton, submitButton.tripsUINoteSheetSubmitButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUINoteSheetSubmitButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubmitButton(__typename=" + this.__typename + ", tripsUINoteSheetSubmitButton=" + this.tripsUINoteSheetSubmitButton + ")";
        }
    }

    /* compiled from: TripsUINoteSheetContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lda0/n$e;", "", "", "__typename", "Lge/v0;", "egdsBasicSelect", "<init>", "(Ljava/lang/String;Lge/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/v0;", "()Lge/v0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: da0.n$e, reason: from toString */
    public static final /* data */ class Time {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBasicSelect egdsBasicSelect;

        public Time(@NotNull String __typename, @NotNull EgdsBasicSelect egdsBasicSelect) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBasicSelect, "egdsBasicSelect");
            this.__typename = __typename;
            this.egdsBasicSelect = egdsBasicSelect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBasicSelect getEgdsBasicSelect() {
            return this.egdsBasicSelect;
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
            if (!(other instanceof Time)) {
                return false;
            }
            Time time = (Time) other;
            return Intrinsics.m123810e(this.__typename, time.__typename) && Intrinsics.m123810e(this.egdsBasicSelect, time.egdsBasicSelect);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBasicSelect.hashCode();
        }

        @NotNull
        public String toString() {
            return "Time(__typename=" + this.__typename + ", egdsBasicSelect=" + this.egdsBasicSelect + ")";
        }
    }

    public TripsUINoteSheetContent(@NotNull Date date, Disclaimer disclaimer, @NotNull Note note, @NotNull SubmitButton submitButton, @NotNull Time time) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(submitButton, "submitButton");
        Intrinsics.checkNotNullParameter(time, "time");
        this.date = date;
        this.disclaimer = disclaimer;
        this.note = note;
        this.submitButton = submitButton;
        this.time = time;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Date getDate() {
        return this.date;
    }

    /* renamed from: b, reason: from getter */
    public final Disclaimer getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Note getNote() {
        return this.note;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SubmitButton getSubmitButton() {
        return this.submitButton;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Time getTime() {
        return this.time;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUINoteSheetContent)) {
            return false;
        }
        TripsUINoteSheetContent tripsUINoteSheetContent = (TripsUINoteSheetContent) other;
        return Intrinsics.m123810e(this.date, tripsUINoteSheetContent.date) && Intrinsics.m123810e(this.disclaimer, tripsUINoteSheetContent.disclaimer) && Intrinsics.m123810e(this.note, tripsUINoteSheetContent.note) && Intrinsics.m123810e(this.submitButton, tripsUINoteSheetContent.submitButton) && Intrinsics.m123810e(this.time, tripsUINoteSheetContent.time);
    }

    public int hashCode() {
        int iHashCode = this.date.hashCode() * 31;
        Disclaimer disclaimer = this.disclaimer;
        return ((((((iHashCode + (disclaimer == null ? 0 : disclaimer.hashCode())) * 31) + this.note.hashCode()) * 31) + this.submitButton.hashCode()) * 31) + this.time.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUINoteSheetContent(date=" + this.date + ", disclaimer=" + this.disclaimer + ", note=" + this.note + ", submitButton=" + this.submitButton + ", time=" + this.time + ")";
    }
}
