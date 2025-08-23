package p268gk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmartFormSheet.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\"\u001f$BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b \u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u0012R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001e\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001b\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001c\u001a\u0004\b!\u0010\u0012¨\u0006-"}, m122960d2 = {"Lgk/a2;", "Lma/m0;", "", "__typename", "heading", "subFormId", "description", "", "Lgk/a2$a;", "elements", "Lgk/a2$c;", "sheet", "Lgk/a2$b;", "saveButton", "subHeading", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lgk/a2$c;Lgk/a2$b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "h", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "i", "Lgk/a2$c;", "()Lgk/a2$c;", "j", "Lgk/a2$b;", "()Lgk/a2$b;", "k", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gk.a2, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SmartFormSheet implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subFormId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Element> elements;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final Sheet sheet;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final SaveButton saveButton;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String subHeading;

    /* compiled from: SmartFormSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgk/a2$a;", "", "", "__typename", "Lgk/w;", "smartFormFieldSet", "<init>", "(Ljava/lang/String;Lgk/w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgk/w;", "()Lgk/w;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gk.a2$a, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SmartFormFieldSet smartFormFieldSet;

        public Element(@NotNull String __typename, SmartFormFieldSet c30293w) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.smartFormFieldSet = c30293w;
        }

        /* renamed from: a, reason: from getter */
        public final SmartFormFieldSet getSmartFormFieldSet() {
            return this.smartFormFieldSet;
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
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.smartFormFieldSet, element.smartFormFieldSet);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            SmartFormFieldSet c30293w = this.smartFormFieldSet;
            return iHashCode + (c30293w == null ? 0 : c30293w.hashCode());
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", smartFormFieldSet=" + this.smartFormFieldSet + ")";
        }
    }

    /* compiled from: SmartFormSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgk/a2$b;", "", "", "__typename", "Lgk/m1;", "smartFormSaveButton", "<init>", "(Ljava/lang/String;Lgk/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgk/m1;", "()Lgk/m1;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gk.a2$b, reason: from toString */
    public static final /* data */ class SaveButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SmartFormSaveButton smartFormSaveButton;

        public SaveButton(@NotNull String __typename, @NotNull SmartFormSaveButton smartFormSaveButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(smartFormSaveButton, "smartFormSaveButton");
            this.__typename = __typename;
            this.smartFormSaveButton = smartFormSaveButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SmartFormSaveButton getSmartFormSaveButton() {
            return this.smartFormSaveButton;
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
            if (!(other instanceof SaveButton)) {
                return false;
            }
            SaveButton saveButton = (SaveButton) other;
            return Intrinsics.m123810e(this.__typename, saveButton.__typename) && Intrinsics.m123810e(this.smartFormSaveButton, saveButton.smartFormSaveButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.smartFormSaveButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SaveButton(__typename=" + this.__typename + ", smartFormSaveButton=" + this.smartFormSaveButton + ")";
        }
    }

    /* compiled from: SmartFormSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgk/a2$c;", "", "", "__typename", "Lgk/t;", "smartFormEgdsSheetFragment", "<init>", "(Ljava/lang/String;Lgk/t;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgk/t;", "()Lgk/t;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gk.a2$c, reason: from toString */
    public static final /* data */ class Sheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SmartFormEgdsSheetFragment smartFormEgdsSheetFragment;

        public Sheet(@NotNull String __typename, @NotNull SmartFormEgdsSheetFragment smartFormEgdsSheetFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(smartFormEgdsSheetFragment, "smartFormEgdsSheetFragment");
            this.__typename = __typename;
            this.smartFormEgdsSheetFragment = smartFormEgdsSheetFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SmartFormEgdsSheetFragment getSmartFormEgdsSheetFragment() {
            return this.smartFormEgdsSheetFragment;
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
            if (!(other instanceof Sheet)) {
                return false;
            }
            Sheet sheet = (Sheet) other;
            return Intrinsics.m123810e(this.__typename, sheet.__typename) && Intrinsics.m123810e(this.smartFormEgdsSheetFragment, sheet.smartFormEgdsSheetFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.smartFormEgdsSheetFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Sheet(__typename=" + this.__typename + ", smartFormEgdsSheetFragment=" + this.smartFormEgdsSheetFragment + ")";
        }
    }

    public SmartFormSheet(@NotNull String __typename, @NotNull String heading, @NotNull String subFormId, String str, @NotNull List<Element> elements, @NotNull Sheet sheet, SaveButton saveButton, String str2) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(subFormId, "subFormId");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        this.__typename = __typename;
        this.heading = heading;
        this.subFormId = subFormId;
        this.description = str;
        this.elements = elements;
        this.sheet = sheet;
        this.saveButton = saveButton;
        this.subHeading = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: b */
    public final List<Element> m90213b() {
        return this.elements;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: d, reason: from getter */
    public final SaveButton getSaveButton() {
        return this.saveButton;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Sheet getSheet() {
        return this.sheet;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartFormSheet)) {
            return false;
        }
        SmartFormSheet smartFormSheet = (SmartFormSheet) other;
        return Intrinsics.m123810e(this.__typename, smartFormSheet.__typename) && Intrinsics.m123810e(this.heading, smartFormSheet.heading) && Intrinsics.m123810e(this.subFormId, smartFormSheet.subFormId) && Intrinsics.m123810e(this.description, smartFormSheet.description) && Intrinsics.m123810e(this.elements, smartFormSheet.elements) && Intrinsics.m123810e(this.sheet, smartFormSheet.sheet) && Intrinsics.m123810e(this.saveButton, smartFormSheet.saveButton) && Intrinsics.m123810e(this.subHeading, smartFormSheet.subHeading);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getSubFormId() {
        return this.subFormId;
    }

    /* renamed from: g, reason: from getter */
    public final String getSubHeading() {
        return this.subHeading;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((((this.__typename.hashCode() * 31) + this.heading.hashCode()) * 31) + this.subFormId.hashCode()) * 31;
        String str = this.description;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.elements.hashCode()) * 31) + this.sheet.hashCode()) * 31;
        SaveButton saveButton = this.saveButton;
        int iHashCode3 = (iHashCode2 + (saveButton == null ? 0 : saveButton.hashCode())) * 31;
        String str2 = this.subHeading;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SmartFormSheet(__typename=" + this.__typename + ", heading=" + this.heading + ", subFormId=" + this.subFormId + ", description=" + this.description + ", elements=" + this.elements + ", sheet=" + this.sheet + ", saveButton=" + this.saveButton + ", subHeading=" + this.subHeading + ")";
    }
}
